package defpackage;

import com.facebook.react.common.mapbuffer.MapBuffer$DataType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class um8 implements i56 {
    public final int a;
    public final /* synthetic */ ReadableMapBuffer b;

    public um8(ReadableMapBuffer readableMapBuffer, int i2) {
        this.b = readableMapBuffer;
        this.a = i2;
    }

    @Override // defpackage.i56
    public final boolean a() {
        c(MapBuffer$DataType.BOOL);
        int i2 = this.a + 4;
        MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
        return this.b.a.getInt(i2) == 1;
    }

    @Override // defpackage.i56
    public final j56 b() {
        c(MapBuffer$DataType.MAP);
        int i2 = this.a + 4;
        MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
        return this.b.f(i2);
    }

    public final void c(MapBuffer$DataType mapBuffer$DataType) {
        MapBuffer$DataType type = getType();
        if (mapBuffer$DataType == type) {
            return;
        }
        l57.o(mapBuffer$DataType, getKey(), " found ", type);
    }

    @Override // defpackage.i56
    public final double getDoubleValue() {
        c(MapBuffer$DataType.DOUBLE);
        return this.b.a.getDouble(this.a + 4);
    }

    @Override // defpackage.i56
    public final int getIntValue() {
        c(MapBuffer$DataType.INT);
        return this.b.a.getInt(this.a + 4);
    }

    @Override // defpackage.i56
    public final int getKey() {
        MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
        return this.b.j(this.a) & 65535;
    }

    @Override // defpackage.i56
    public final long getLongValue() {
        c(MapBuffer$DataType.LONG);
        return this.b.a.getLong(this.a + 4);
    }

    @Override // defpackage.i56
    public final String getStringValue() {
        c(MapBuffer$DataType.STRING);
        int i2 = this.a + 4;
        MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
        return this.b.i(i2);
    }

    @Override // defpackage.i56
    public final MapBuffer$DataType getType() {
        boolean zEnableAndroidTextMeasurementOptimizations = d12.c.enableAndroidTextMeasurementOptimizations();
        int i2 = this.a;
        ReadableMapBuffer readableMapBuffer = this.b;
        if (zEnableAndroidTextMeasurementOptimizations) {
            return ReadableMapBuffer.d[readableMapBuffer.j(i2 + 2) & 65535];
        }
        MapBuffer$DataType[] mapBuffer$DataTypeArrValues = MapBuffer$DataType.values();
        MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
        return mapBuffer$DataTypeArrValues[readableMapBuffer.j(i2 + 2) & 65535];
    }
}
