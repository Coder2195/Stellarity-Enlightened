package dev.coder2195.stellarity.item;

import dev.coder2195.stellarity.Stellarity;
import dev.coder2195.stellarity.entity.StrikerStar;
import dev.coder2195.stellarity.registry.StellarityDataComponents;
import dev.coder2195.stellarity.util.RaycastUtil;
import net.minecraft.core.particles.DustColorTransitionOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class StellarStriker extends Item {
	public static final int TOTAL_CHARGE_TIME = 167 * 20;
	public static final int HIT_CHARGE_TIME = (int) (TOTAL_CHARGE_TIME * 0.03f);
	public static final int DISABLE_TIME = 6 * 20;
	public static final double[] STAR_PERCENTAGES = {
		0.1, 0.2, 0.45, 0.7, 1
	};

	public static final Vec3[] STAR_POSITIONS = {
		new Vec3(0, 2.5, 0), new Vec3(-1, 2, 0), new Vec3(1, 2, 0), new Vec3(1.2, 1.1, 0), new Vec3(-1.2, 1.1, 0),
	};

	public static final Properties PROPERTIES = new Properties().stacksTo(1).sword(new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2031, 9, 6, 15, ItemTags.NETHERITE_TOOL_MATERIALS) {
		@Override
		public ItemAttributeModifiers createSwordAttributes(float attackDamageBaseline, float attackSpeedBaseline) {
			return super.createSwordAttributes(attackDamageBaseline, attackSpeedBaseline)
				.withModifierAdded(Attributes.ENTITY_INTERACTION_RANGE, new AttributeModifier(Stellarity.id("weapon_reach"), 0.3, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND);
		}
	}, 3, -3.1f);


	public StellarStriker(Properties properties) {
		super(properties);
	}

	@Override
	public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
		super.inventoryTick(itemStack, level, owner, slot);

		if (itemStack.get(StellarityDataComponents.RECHARGES_AT) == null)
			itemStack.set(StellarityDataComponents.RECHARGES_AT, level.getGameTime() + TOTAL_CHARGE_TIME);
	}

	public static double chargePercent(long rechargesAt, long gameTime) {
		return Math.clamp((TOTAL_CHARGE_TIME - (rechargesAt - gameTime)) / (double) TOTAL_CHARGE_TIME, 0, 1);
	}

	public static int stars(double chargePercent) {
		int stars = 0;
		for (double percentage : STAR_PERCENTAGES) {
			if (chargePercent < percentage) break;
			stars++;
		}
		return stars;
	}

	@Override
	public void stellarity$clientHeldTick(ItemStack itemStack, Level level, Entity entity, EquipmentSlot equipmentSlot) {
		var gameTime = level.getGameTime();

		if (itemStack.getOrDefault(StellarityDataComponents.ABILITY_DISABLED_UNTIL, 0L) > gameTime) return;
		var rechargesAt = itemStack.get(StellarityDataComponents.RECHARGES_AT);
		if (rechargesAt == null) return;
		double chargePercent = (StellarStriker.TOTAL_CHARGE_TIME - (rechargesAt - gameTime)) / (double) StellarStriker.TOTAL_CHARGE_TIME;

		int stars = StellarStriker.stars(chargePercent);

		var position = entity.position();
		var rotation = -Math.toRadians(entity.getYHeadRot());

		stars = Math.min(stars, StellarStriker.STAR_POSITIONS.length);

		for (int i=0; i<stars; i++) {
			var starPosition = position.add(StellarStriker.STAR_POSITIONS[i].yRot((float) rotation));
			level.addParticle(new DustColorTransitionOptions(0xffffa8, 0xec9a00, 0.7f), starPosition.x, starPosition.y, starPosition.z, 0, 0, 0);
		}
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		if (!(player.isShiftKeyDown() && player.isCrouching())) return InteractionResult.FAIL;
		var itemStack = player.getItemInHand(hand);

		long gameTime = level.getGameTime();
		long rechargesAt = itemStack.getOrDefault(StellarityDataComponents.RECHARGES_AT, gameTime + StellarStriker.TOTAL_CHARGE_TIME);
		double percentageCharged = StellarStriker.chargePercent(rechargesAt, gameTime);

		if (percentageCharged < StellarStriker.STAR_PERCENTAGES[0]) return InteractionResult.FAIL;

		if (!(level instanceof ServerLevel serverLevel)) return InteractionResult.SUCCESS;

		itemStack.set(StellarityDataComponents.RECHARGES_AT, gameTime + StellarStriker.DISABLE_TIME + StellarStriker.TOTAL_CHARGE_TIME);
		itemStack.set(StellarityDataComponents.ABILITY_DISABLED_UNTIL, gameTime + StellarStriker.DISABLE_TIME);

		int stars = StellarStriker.stars(percentageCharged);

		var raycastOrigin = player.getEyePosition();
		var targetPosition = raycastOrigin.add(player.getLookAngle().normalize().scale(100));
	  var result = RaycastUtil.raycastLine(level, raycastOrigin, targetPosition, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity->!player.equals(entity) && entity instanceof LivingEntity);
		if (!result.getType().equals(HitResult.Type.MISS)) targetPosition = result.getLocation();

		for (int i=0; i<stars; i++) {
			Vec3 startPos = player.position().add(STAR_POSITIONS[i].yRot((float) -Math.toRadians(player.getYRot())));

			Vec3 velocity = targetPosition.subtract(startPos).normalize().scale(0.8);

			StrikerStar star = new StrikerStar(serverLevel, player);
			star.setPos(startPos);
			star.setDeltaMovement(velocity);
			serverLevel.addFreshEntity(star);
		}

		return InteractionResult.SUCCESS_SERVER;
	}

	@Override
	public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
		super.hurtEnemy(itemStack, mob, attacker);

		if (!(attacker.level() instanceof ServerLevel level) || !attacker.getMainHandItem().equals(itemStack)) return;

		long gameTime = level.getGameTime();
		long rechargesAt = itemStack.getOrDefault(StellarityDataComponents.RECHARGES_AT, gameTime + TOTAL_CHARGE_TIME);

		if (itemStack.getOrDefault(StellarityDataComponents.ABILITY_DISABLED_UNTIL, 0L) > gameTime || !mob.isDeadOrDying()) return;
		itemStack.set(StellarityDataComponents.RECHARGES_AT, rechargesAt - HIT_CHARGE_TIME);
	}
}
