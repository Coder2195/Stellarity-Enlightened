package dev.coder2195.stellarity.registry;

import dev.coder2195.stellarity.Stellarity;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.timeline.Timeline;

public interface StellarityTimeline {
	ResourceKey<Timeline> END = id("end");

	static void bootstrap(BootstrapContext<Timeline> context) {
		var worldClocks = context.lookup(Registries.WORLD_CLOCK);
		context.register(END, Timeline.builder(worldClocks.getOrThrow(WorldClocks.OVERWORLD))
			.setPeriodTicks(24000)
			.addTrack(EnvironmentAttributes.SKY_LIGHT_LEVEL, builder -> {
				builder.addKeyframe(0, 0f);
				builder.addKeyframe(23999, 0f);
			})
			.addTrack(EnvironmentAttributes.BABY_VILLAGER_ACTIVITY, builder -> {
				builder.addKeyframe(10, Activity.IDLE);
				builder.addKeyframe(3000, Activity.PLAY);
				builder.addKeyframe(6000, Activity.IDLE);
				builder.addKeyframe(10000, Activity.PLAY);
				builder.addKeyframe(12000, Activity.REST);
			})
			.addTrack(EnvironmentAttributes.VILLAGER_ACTIVITY, builder -> {
				builder.addKeyframe(10, Activity.IDLE);
				builder.addKeyframe(2000, Activity.WORK);
				builder.addKeyframe(9000, Activity.MEET);
				builder.addKeyframe(11000, Activity.IDLE);
				builder.addKeyframe(12000, Activity.REST);
			})
			.build());
	}

	private static ResourceKey<Timeline> id(String id) {
		return Stellarity.key(Registries.TIMELINE, id);
	}
}
