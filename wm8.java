package defpackage;

import com.facebook.react.common.mapbuffer.MapBuffer$DataType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wm8 implements Iterator, bl5 {
    public int a;
    public final int b;
    public final /* synthetic */ ReadableMapBuffer c;

    public wm8(ReadableMapBuffer readableMapBuffer) {
        this.c = readableMapBuffer;
        this.b = readableMapBuffer.c - 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a <= this.b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        this.a = i2 + 1;
        MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
        ReadableMapBuffer readableMapBuffer = this.c;
        return new um8(readableMapBuffer, readableMapBuffer.c(i2));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
