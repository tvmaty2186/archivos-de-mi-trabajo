package defpackage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultDoubleDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultIntegerDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultLongDeserializer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qc4 {
    public static final Gson a = new GsonBuilder().addSerializationExclusionStrategy(new xg3(1)).addDeserializationExclusionStrategy(new xg3(0)).registerTypeAdapter(Integer.class, new GsonUtil$DefaultIntegerDeserializer()).registerTypeAdapter(Integer.TYPE, new GsonUtil$DefaultIntegerDeserializer()).registerTypeAdapter(Double.class, new GsonUtil$DefaultDoubleDeserializer()).registerTypeAdapter(Double.TYPE, new GsonUtil$DefaultDoubleDeserializer()).registerTypeAdapter(Long.class, new GsonUtil$DefaultLongDeserializer()).registerTypeAdapter(Long.TYPE, new GsonUtil$DefaultLongDeserializer()).disableHtmlEscaping().create();
}
