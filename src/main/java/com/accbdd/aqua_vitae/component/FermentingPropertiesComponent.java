package com.accbdd.aqua_vitae.component;

import com.accbdd.aqua_vitae.api.BrewingIngredient;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record FermentingPropertiesComponent(BrewingIngredient.BrewingProperties properties) {
    public static final FermentingPropertiesComponent EMPTY = new FermentingPropertiesComponent(BrewingIngredient.BrewingProperties.DEFAULT);

    public static final Codec<FermentingPropertiesComponent> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BrewingIngredient.BrewingProperties.CODEC.fieldOf("properties").forGetter(FermentingPropertiesComponent::properties)
            ).apply(instance, FermentingPropertiesComponent::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, FermentingPropertiesComponent> STREAM_CODEC = StreamCodec.composite(
            BrewingIngredient.BrewingProperties.STREAM_CODEC, FermentingPropertiesComponent::properties,
            FermentingPropertiesComponent::new
    );
}
