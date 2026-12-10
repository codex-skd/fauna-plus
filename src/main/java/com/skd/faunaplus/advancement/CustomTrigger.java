package com.skd.faunaplus.advancement;

import com.google.gson.JsonObject;
import com.skd.faunaplus.FaunaPlus;
import net.minecraft.advancements.critereon.AbstractCriterionTriggerInstance;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.DeserializationContext;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.advancements.critereon.SerializationContext;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;

public class CustomTrigger extends SimpleCriterionTrigger<CustomTrigger.TriggerInstance> {

    private static final ResourceLocation ID = new ResourceLocation(FaunaPlus.MODID, "custom");

    @Override
    public ResourceLocation getId() {
        return ID;
    }

    @Override
    public TriggerInstance createInstance(JsonObject json, ContextAwarePredicate predicate, DeserializationContext ctx) {
        String id = GsonHelper.getAsString(json, "id");
        return new TriggerInstance(this.getId(), predicate, id);
    }

    public void trigger(ServerPlayer player, String id) {
        this.trigger(player, inst -> inst.id().equals(id));
    }

    public static class TriggerInstance extends AbstractCriterionTriggerInstance {

        private final String id;

        public TriggerInstance(ResourceLocation criterion, ContextAwarePredicate player, String id) {
            super(criterion, player);
            this.id = id;
        }

        public String id() {
            return this.id;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext ctx) {
            JsonObject json = super.serializeToJson(ctx);
            json.addProperty("id", this.id);
            return json;
        }
    }
}
