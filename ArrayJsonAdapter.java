package io.adjoe.joshi;

import defpackage.cd1;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u0011B\u001f\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lio/adjoe/joshi/ArrayJsonAdapter;", "Lio/adjoe/joshi/JsonAdapter;", "", "elementClass", "Ljava/lang/Class;", "elementAdapter", "(Ljava/lang/Class;Lio/adjoe/joshi/JsonAdapter;)V", "fromJson", "reader", "Lio/adjoe/joshi/JsonReader;", "toJson", "", "writer", "Lio/adjoe/joshi/JsonWriter;", "value", "toString", "", "Factory", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ArrayJsonAdapter extends JsonAdapter<Object> {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final JsonAdapter<Object> elementAdapter;

    @NotNull
    private final Class<?> elementClass;

    public ArrayJsonAdapter(@NotNull Class<?> cls, @NotNull JsonAdapter<Object> jsonAdapter) {
        cls.getClass();
        jsonAdapter.getClass();
        this.elementClass = cls;
        this.elementAdapter = jsonAdapter;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    @NotNull
    public final Object fromJson(@NotNull JsonReader reader) throws IOException {
        reader.getClass();
        ListBuilder listBuilderA = a.a();
        reader.beginArray();
        while (reader.hasNext()) {
            listBuilderA.add(this.elementAdapter.fromJson(reader));
        }
        reader.endArray();
        List listBuild = listBuilderA.build();
        Object objNewInstance = Array.newInstance(this.elementClass, listBuild.size());
        int i2 = 0;
        for (Object obj : listBuild) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            Array.set(objNewInstance, i2, obj);
            i2 = i3;
        }
        objNewInstance.getClass();
        return objNewInstance;
    }

    @Override // io.adjoe.joshi.JsonAdapter
    public final void toJson(@NotNull JsonWriter writer, @Nullable Object value) throws IOException {
        writer.getClass();
        writer.beginArray();
        int i2 = 0;
        if (value instanceof boolean[]) {
            boolean[] zArr = (boolean[]) value;
            int length = zArr.length;
            while (i2 < length) {
                this.elementAdapter.toJson(writer, Boolean.valueOf(zArr[i2]));
                i2++;
            }
        } else if (value instanceof byte[]) {
            byte[] bArr = (byte[]) value;
            int length2 = bArr.length;
            while (i2 < length2) {
                this.elementAdapter.toJson(writer, Byte.valueOf(bArr[i2]));
                i2++;
            }
        } else if (value instanceof char[]) {
            char[] cArr = (char[]) value;
            int length3 = cArr.length;
            while (i2 < length3) {
                this.elementAdapter.toJson(writer, Character.valueOf(cArr[i2]));
                i2++;
            }
        } else if (value instanceof double[]) {
            double[] dArr = (double[]) value;
            int length4 = dArr.length;
            while (i2 < length4) {
                this.elementAdapter.toJson(writer, Double.valueOf(dArr[i2]));
                i2++;
            }
        } else if (value instanceof float[]) {
            float[] fArr = (float[]) value;
            int length5 = fArr.length;
            while (i2 < length5) {
                this.elementAdapter.toJson(writer, Float.valueOf(fArr[i2]));
                i2++;
            }
        } else if (value instanceof int[]) {
            int[] iArr = (int[]) value;
            int length6 = iArr.length;
            while (i2 < length6) {
                this.elementAdapter.toJson(writer, Integer.valueOf(iArr[i2]));
                i2++;
            }
        } else if (value instanceof long[]) {
            long[] jArr = (long[]) value;
            int length7 = jArr.length;
            while (i2 < length7) {
                this.elementAdapter.toJson(writer, Long.valueOf(jArr[i2]));
                i2++;
            }
        } else if (value instanceof short[]) {
            short[] sArr = (short[]) value;
            int length8 = sArr.length;
            while (i2 < length8) {
                this.elementAdapter.toJson(writer, Short.valueOf(sArr[i2]));
                i2++;
            }
        } else if (value instanceof Object[]) {
            Object[] objArr = (Object[]) value;
            int length9 = objArr.length;
            while (i2 < length9) {
                this.elementAdapter.toJson(writer, objArr[i2]);
                i2++;
            }
        }
        writer.endArray();
    }

    @NotNull
    public final String toString() {
        return this.elementAdapter + ".array()";
    }

    /* JADX INFO: renamed from: io.adjoe.joshi.ArrayJsonAdapter$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lio/adjoe/joshi/ArrayJsonAdapter$Factory;", "Lio/adjoe/joshi/JsonAdapter$Factory;", "()V", "create", "Lio/adjoe/joshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "joshi", "Lio/adjoe/joshi/Joshi;", "core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements JsonAdapter.Factory {
        private Companion() {
        }

        @Override // io.adjoe.joshi.JsonAdapter.Factory
        @Nullable
        public final JsonAdapter<?> create(@NotNull Type type, @NotNull Joshi joshi) {
            type.getClass();
            joshi.getClass();
            Type typeArrayComponentType = Types.arrayComponentType(type);
            if (typeArrayComponentType == null) {
                return null;
            }
            return new ArrayJsonAdapter(Types.getRawType(typeArrayComponentType), joshi.adapter(typeArrayComponentType, null)).nullSafe();
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
