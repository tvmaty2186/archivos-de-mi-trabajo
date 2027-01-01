package defpackage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultDoubleDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultIntegerDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultLongDeserializer;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bx0 {
    public static final Gson a;

    static {
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter = new GsonBuilder().registerTypeHierarchyAdapter(Integer.class, new GsonUtil$DefaultIntegerDeserializer());
        Class<?> cls = Integer.TYPE;
        cls.getClass();
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter2 = gsonBuilderRegisterTypeHierarchyAdapter.registerTypeHierarchyAdapter(cls, new GsonUtil$DefaultIntegerDeserializer());
        GsonUtil$DefaultDoubleDeserializer gsonUtil$DefaultDoubleDeserializer = new GsonUtil$DefaultDoubleDeserializer();
        Class<?> cls2 = Double.TYPE;
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter3 = gsonBuilderRegisterTypeHierarchyAdapter2.registerTypeHierarchyAdapter(cls2, gsonUtil$DefaultDoubleDeserializer);
        cls2.getClass();
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter4 = gsonBuilderRegisterTypeHierarchyAdapter3.registerTypeHierarchyAdapter(cls2, new GsonUtil$DefaultDoubleDeserializer());
        GsonUtil$DefaultLongDeserializer gsonUtil$DefaultLongDeserializer = new GsonUtil$DefaultLongDeserializer();
        Class<?> cls3 = Long.TYPE;
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter5 = gsonBuilderRegisterTypeHierarchyAdapter4.registerTypeHierarchyAdapter(cls3, gsonUtil$DefaultLongDeserializer);
        cls3.getClass();
        Gson gsonCreate = gsonBuilderRegisterTypeHierarchyAdapter5.registerTypeHierarchyAdapter(cls3, new GsonUtil$DefaultLongDeserializer()).create();
        gsonCreate.getClass();
        a = gsonCreate;
    }

    public static JsonElement a(JsonElement jsonElement) {
        if (jsonElement.isJsonNull() || jsonElement.isJsonPrimitive()) {
            return jsonElement;
        }
        if (jsonElement.isJsonArray()) {
            JsonArray jsonArray = new JsonArray();
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            asJsonArray.getClass();
            for (JsonElement jsonElement2 : asJsonArray) {
                jsonElement2.getClass();
                jsonArray.add(a(jsonElement2));
            }
            return jsonArray;
        }
        JsonObject jsonObject = new JsonObject();
        Set<String> setKeySet = jsonElement.getAsJsonObject().keySet();
        setKeySet.getClass();
        for (String str : CollectionsKt.h0(setKeySet)) {
            JsonElement jsonElement3 = jsonElement.getAsJsonObject().get(str);
            jsonElement3.getClass();
            jsonObject.add(str, a(jsonElement3));
        }
        return jsonObject;
    }
}
