package dev.coder2195.stellarity.item;

import dev.coder2195.stellarity.mixin.accessor.ProjectileUtilAccessor;
import dev.coder2195.stellarity.networking.ClientboundDragonbladePunchPayload;
import dev.coder2195.stellarity.registry.*;
import dev.coder2195.stellarity.tags.StellarityEntityTypeTags;
import dev.coder2195.stellarity.util.DragonStacks;
import dev.coder2195.stellarity.util.NetworkingUtil;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Unit;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;

public class Dragonblade extends Item {
	public static final Properties PROPERTIES = new Properties().sword(StellarityToolMaterials.DRAGONBLADE, 3, -2.9f).component(DataComponents.UNBREAKABLE, Unit.INSTANCE).delayedComponent(
		DataComponents.DAMAGE_RESISTANT, provider -> new DamageResistant(HolderSet.direct(provider::getOrThrow,
			DamageTypes.IN_FIRE, DamageTypes.ON_FIRE, DamageTypes.LAVA, DamageTypes.LAVA, DamageTypes.CAMPFIRE,
			DamageTypes.CACTUS, DamageTypes.FALLING_ANVIL, DamageTypes.LIGHTNING_BOLT, DamageTypes.FIREBALL, DamageTypes.UNATTRIBUTED_FIREBALL,
			DamageTypes.EXPLOSION, DamageTypes.PLAYER_EXPLOSION, DamageTypes.WITHER, DamageTypes.WITHER_SKULL
		))
	).rarity(Rarity.EPIC);
	public static final int STACK_DURATION = 16 * 20;
	public static final int PUNCH_COOLDOWN = 8 * 20;

	public Dragonblade(Properties properties) {
		super(properties);
	}

	public static final ParticleOptions[] PARTICLES = {
		new DustParticleOptions(0x2d004b, 1.5f), new DustParticleOptions(0x6500a9, 1.5f), new DustParticleOptions(0x9a00100, 1.5f)
	};

	@Override
	public void stellarity$clientHeldTick(ItemStack itemStack, Level level, Player player, EquipmentSlot equipmentSlot) {
		var nearbyEntities = level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(20), e -> e.hasAttached(StellarityDataAttachments.DRAGON_STACKS));
		for (var nearbyEntity : nearbyEntities) {
			var dragonStacks = nearbyEntity.getAttached(StellarityDataAttachments.DRAGON_STACKS);
			if (dragonStacks == null) continue;
			short stacks = dragonStacks.stacks();

			var position = nearbyEntity.position();
			var topHeadPos = position.y + nearbyEntity.getBbHeight() + 0.2;


			if (dragonStacks.punched()) {
				level.addAlwaysVisibleParticle(ParticleTypes.SMOKE, position.x, topHeadPos, position.z, 0, 0, 0);
			} else {
				for (int i = 0; i < Dragonblade.PARTICLES.length; i++) {
					if (stacks <= i) break;
					level.addAlwaysVisibleParticle(Dragonblade.PARTICLES[i], position.x, topHeadPos + 0.25 * i, position.z, 0, 0, 0);
				}
			}
		}
	}

	@Override
	public void postHurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
		super.postHurtEnemy(itemStack, mob, attacker);

		var dragonStacks = mob.getAttachedOrElse(StellarityDataAttachments.DRAGON_STACKS, DragonStacks.EMPTY);
		var player = attacker instanceof ServerPlayer p ? p : null;

		if ((player != null ? player.isShiftKeyDown() : attacker.isCrouching()) && dragonStacks.stacks() >= 3) {
			dragonBladePunch(itemStack, mob, attacker);
			return;
		}
		if (player != null && dragonStacks.stacks() == 2) player.connection.send(new ClientboundSoundPacket(Holder.direct(StellaritySoundEvents.DRAGONBLADE_PREPARE), SoundSource.PLAYERS, attacker.getX(), attacker.getY(), attacker.getZ(), 1f, 1f, player.level().getRandom().nextLong()));
		addDragonStack(mob);


	}

	public static void addDragonStack(LivingEntity mob) {
		var level = mob.level();
		if (level.isClientSide() || mob.is(StellarityEntityTypeTags.IMMUNE_TO_DRAGONBLADE)) return;

		var gameTime = level.getGameTime();

		var currentStack = mob.getAttachedOrElse(StellarityDataAttachments.DRAGON_STACKS, DragonStacks.EMPTY);
		if (currentStack.punched()) return;
		mob.setAttached(StellarityDataAttachments.DRAGON_STACKS, new DragonStacks(currentStack.stacks() < 3 ? (short) (currentStack.stacks() + 1) : currentStack.stacks(), false, gameTime + STACK_DURATION));
	}

	public static void dragonBladePunch(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
		var level = mob.level();
		if (!(level instanceof ServerLevel serverLevel) || mob.is(StellarityEntityTypeTags.IMMUNE_TO_DRAGONBLADE)) return;
		var knockback = itemStack.getEnchantments().getLevel(level.registryAccess().getOrThrow(Enchantments.KNOCKBACK));
		mob.addEffect(new MobEffectInstance(StellarityMobEffects.VOIDED, 10 * 20), attacker);
		var damageSource = level.damageSources().source(StellarityDamageTypes.DRAGONBLADE_PUNCH, attacker);

		float damage = 7 + knockback * 1.5f;

		var mobPos = mob.position();
		var directionVector = mobPos.subtract(attacker.position()).with(Direction.Axis.Y, 0);
		directionVector = directionVector.scale((8 + knockback * 1.4) / directionVector.length()).with(Direction.Axis.Y, 0.5);

		var hitResult = ProjectileUtilAccessor.getHitResult(mobPos, mob, _ -> false, directionVector, level, 0.1f, ClipContext.Block.COLLIDER);

		boolean hitBlock = hitResult.getType() == HitResult.Type.BLOCK;
		ArrayList<Vec3> secondaryPositions = new ArrayList<>();
		if (hitBlock) {
			damage += 24;
			for (var nearbyEntity : level.getEntitiesOfClass(LivingEntity.class, mob.getBoundingBox().inflate(4), entity -> !entity.equals(mob) && !entity.isInvulnerableTo(serverLevel, damageSource) && !entity.is(StellarityEntityTypeTags.IMMUNE_TO_DRAGONBLADE))) {
				nearbyEntity.hurtServer(serverLevel, damageSource, 4);
				mob.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 3 * 20));
				secondaryPositions.add(nearbyEntity.position());
			}
		}

		mob.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, (7 + (hitBlock ? 4 : 0)) * 20), attacker);
		mob.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20 * (hitBlock ? 2 : 1), 255), attacker);

		var finalPos = hitResult.getLocation();
		mob.hurtServer(serverLevel, damageSource, damage);
		mob.setPos(finalPos.x, finalPos.y, finalPos.z);
		mob.setDeltaMovement(directionVector.scale(0.1));
		mob.setAttached(StellarityDataAttachments.DRAGON_STACKS, new DragonStacks((short) 0, true, level.getGameTime() + PUNCH_COOLDOWN));

		NetworkingUtil.sendTrackingPlayers(serverLevel, mob, new ClientboundDragonbladePunchPayload(mobPos, finalPos, secondaryPositions, hitBlock));
	}


}
