package com.newleaf.app.android.victor.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class GsonUtil$DefaultDoubleDeserializer implements JsonDeserializer<Double> {
    @Override // com.google.gson.JsonDeserializer
    public final Double deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        double d = -1.0d;
        Double dValueOf = Double.valueOf(-1.0d);
        if (!jsonElement.isJsonPrimitive()) {
            return dValueOf;
        }
        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
        if (asJsonPrimitive.isNumber()) {
            return Double.valueOf(asJsonPrimitive.getAsDouble());
        }
        if (!asJsonPrimitive.isString()) {
            return dValueOf;
        }
        String asString = asJsonPrimitive.getAsString();
        try {
            if (!asString.isEmpty()) {
                d = Double.parseDouble(asString);
            }
            return Double.valueOf(d);
        } catch (NumberFormatException unused) {
            return dValueOf;
        }
    }
}
