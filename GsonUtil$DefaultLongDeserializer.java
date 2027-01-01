package com.newleaf.app.android.victor.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class GsonUtil$DefaultLongDeserializer implements JsonDeserializer<Long> {
    @Override // com.google.gson.JsonDeserializer
    public final Long deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        long j = -1;
        long j2 = -1L;
        if (!jsonElement.isJsonPrimitive()) {
            return j2;
        }
        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
        if (asJsonPrimitive.isNumber()) {
            return Long.valueOf(asJsonPrimitive.getAsLong());
        }
        if (!asJsonPrimitive.isString()) {
            return j2;
        }
        String asString = asJsonPrimitive.getAsString();
        try {
            if (!asString.isEmpty()) {
                j = Long.parseLong(asString);
            }
            return Long.valueOf(j);
        } catch (NumberFormatException unused) {
            return j2;
        }
    }
}
