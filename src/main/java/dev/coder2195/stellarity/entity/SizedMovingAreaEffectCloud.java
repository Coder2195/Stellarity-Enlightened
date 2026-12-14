package dev.coder2195.stellarity.entity;

import com.mojang.serialization.Codec;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class SizedMovingAreaEffectCloud extends AreaEffectCloud {
	private static final EntityDataAccessor<List<ParticleOptions>> DATA_PARTICLES = SynchedEntityData.defineId(SizedMovingAreaEffectCloud.class, EntityDataSerializers.PARTICLES);
	private static final EntityDataAccessor<Float> DATA_PARTICLE_DENSITY = SynchedEntityData.defineId(SizedMovingAreaEffectCloud.class, EntityDataSerializers.FLOAT);
	private static final EntityDataAccessor<Float> DATA_WIDTH = SynchedEntityData.defineId(SizedMovingAreaEffectCloud.class, EntityDataSerializers.FLOAT);
	private static final EntityDataAccessor<Float> DATA_HEIGHT = SynchedEntityData.defineId(SizedMovingAreaEffectCloud.class, EntityDataSerializers.FLOAT);

	public SizedMovingAreaEffectCloud(EntityType<? extends SizedMovingAreaEffectCloud> type, Level level) {
		super(type, level);

		setCustomParticle(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.AIR.defaultBlockState()));
		setDuration(20 * 2);
		setWaitTime(0);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder entityData) {
		super.defineSynchedData(entityData);
		entityData.define(DATA_PARTICLES, List.of());
		entityData.define(DATA_PARTICLE_DENSITY, 20f);
		entityData.define(DATA_WIDTH, 2f);
		entityData.define(DATA_HEIGHT, 2f);
	}

	public List<ParticleOptions> getParticles() {
		return entityData.get(DATA_PARTICLES);
	}

	public void setParticles(List<ParticleOptions> particles) {
		entityData.set(DATA_PARTICLES, particles);
	}

	public void setParticles(ParticleOptions... particles) {
		entityData.set(DATA_PARTICLES, List.of(particles));
	}

	public float getParticleDensity() {
		return entityData.get(DATA_PARTICLE_DENSITY);
	}

	public void setParticleDensity(float density) {
		entityData.set(DATA_PARTICLE_DENSITY, density);
	}

	public float getWidth() {
		return entityData.get(DATA_WIDTH);

	}

	public void setWidth(float width) {
		entityData.set(DATA_WIDTH, width);
		setRadius(Math.max(width, getRadius()));
		this.setBoundingBox(this.makeBoundingBox());
	}

	public float getHeight() {
		return entityData.get(DATA_HEIGHT);
	}

	public void setHeight(float height) {
		entityData.set(DATA_HEIGHT, height);
		setRadius(Math.max(height, getRadius()));

		this.setBoundingBox(this.makeBoundingBox());
	}

	@Override
	public void tick() {
		super.tick();

		this.move(MoverType.SELF, this.getDeltaMovement());
	}

	@Override
	public void clientTick() {

		var level = level();
		var box = getBoundingBox();
		double particles = box.getXsize() * box.getYsize() * box.getZsize() * getParticleDensity();
		int particlesListCount = getParticles().size();
		if (particlesListCount == 0) return;
		for (int i = 0; i < particles; i++) {
			level.addAlwaysVisibleParticle(getParticles().get(random.nextInt(particlesListCount)),
				box.minX + random.nextDouble() * box.getXsize(),
				box.minY + random.nextDouble() * box.getYsize(),
				box.minZ + random.nextDouble() * box.getZsize(),
				0, 0, 0
			);
		}
	}

	private EntityDimensions getDimensions() {
		return EntityDimensions.scalable(this.getWidth(), this.getHeight());
	}

	@Override
	public EntityDimensions getDimensions(final Pose pose) {
		return this.getDimensions();
	}

	@Override
	protected AABB makeBoundingBox(final Vec3 position) {
		return this.getDimensions().makeBoundingBox(position);
	}

	@Override
	protected void readAdditionalSaveData(ValueInput input) {
		input.read("particles", ParticleTypes.CODEC.listOf()).ifPresent(this::setParticles);
		input.read("particle_density", Codec.FLOAT).ifPresent(this::setParticleDensity);
		input.read("width", Codec.FLOAT).ifPresent(this::setWidth);
		input.read("height", Codec.FLOAT).ifPresent(this::setHeight);
	}

	@Override
	protected void addAdditionalSaveData(ValueOutput output) {
		output.store("particles", ParticleTypes.CODEC.listOf(), getParticles());
		output.store("particle_density", Codec.FLOAT, getParticleDensity());
		output.store("width", Codec.FLOAT, getWidth());
		output.store("height", Codec.FLOAT, getHeight());
	}
}
