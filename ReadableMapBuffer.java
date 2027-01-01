package com.facebook.react.common.mapbuffer;

import com.facebook.jni.HybridClassBase;
import defpackage.d12;
import defpackage.dv9;
import defpackage.gd7;
import defpackage.gha;
import defpackage.h56;
import defpackage.j56;
import defpackage.l57;
import defpackage.ox2;
import defpackage.rpa;
import defpackage.spa;
import defpackage.wm8;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0019\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "Lj56;", "Ljava/nio/ByteBuffer;", "buffer", "", "offsetToMapBuffer", "<init>", "(Ljava/nio/ByteBuffer;I)V", "um8", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadableMapBuffer extends HybridClassBase implements j56 {
    public static final MapBuffer$DataType[] d = MapBuffer$DataType.values();
    public final ByteBuffer a;
    public final int b;
    public final int c;

    @ox2
    private ReadableMapBuffer(ByteBuffer byteBuffer, int i2) {
        this.a = byteBuffer;
        this.b = i2;
        if (byteBuffer.getShort() != 254) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.c = j(byteBuffer.position()) & 65535;
    }

    public final int b(int i2) {
        j56.k9.getClass();
        IntRange intRange = h56.b;
        int i3 = intRange.a;
        if (i2 <= intRange.b && i3 <= i2) {
            short s = (short) i2;
            rpa rpaVar = spa.b;
            int i4 = this.c - 1;
            int i5 = 0;
            while (i5 <= i4) {
                int i6 = (i5 + i4) >>> 1;
                int iJ = j(c(i6)) & 65535;
                int i7 = 65535 & s;
                if (Intrinsics.c(iJ, i7) < 0) {
                    i5 = i6 + 1;
                } else {
                    if (Intrinsics.c(iJ, i7) <= 0) {
                        return i6;
                    }
                    i4 = i6 - 1;
                }
            }
        }
        return -1;
    }

    public final int c(int i2) {
        return (i2 * 12) + this.b + 8;
    }

    @Override // defpackage.j56
    public final j56 d(int i2) {
        return f(e(i2, MapBuffer$DataType.MAP));
    }

    public final int e(int i2, MapBuffer$DataType mapBuffer$DataType) {
        int iB = b(i2);
        if (iB == -1) {
            gha.i(dv9.h("Key not found: ", i2));
            return 0;
        }
        int iJ = j(c(iB) + 2) & 65535;
        MapBuffer$DataType mapBuffer$DataType2 = d12.c.enableAndroidTextMeasurementOptimizations() ? d[iJ] : MapBuffer$DataType.values()[iJ];
        if (mapBuffer$DataType2 == mapBuffer$DataType) {
            return c(iB) + 4;
        }
        l57.o(mapBuffer$DataType, i2, ", found ", mapBuffer$DataType2);
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = ((ReadableMapBuffer) obj).a;
        ByteBuffer byteBuffer2 = this.a;
        if (byteBuffer2 == byteBuffer) {
            return true;
        }
        byteBuffer2.rewind();
        byteBuffer.rewind();
        return byteBuffer2.equals(byteBuffer);
    }

    public final ReadableMapBuffer f(int i2) {
        int iC = c(this.c);
        ByteBuffer byteBuffer = this.a;
        int i3 = byteBuffer.getInt(i2) + iC + 4;
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i3);
        return new ReadableMapBuffer(byteBufferDuplicate, i3);
    }

    @Override // defpackage.j56
    public final boolean getBoolean(int i2) {
        return this.a.getInt(e(i2, MapBuffer$DataType.BOOL)) == 1;
    }

    @Override // defpackage.j56
    /* JADX INFO: renamed from: getCount, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @Override // defpackage.j56
    public final double getDouble(int i2) {
        return this.a.getDouble(e(i2, MapBuffer$DataType.DOUBLE));
    }

    @Override // defpackage.j56
    public final int getInt(int i2) {
        return this.a.getInt(e(i2, MapBuffer$DataType.INT));
    }

    @Override // defpackage.j56
    public final String getString(int i2) {
        return i(e(i2, MapBuffer$DataType.STRING));
    }

    @Override // defpackage.j56
    public final boolean h(int i2) {
        return b(i2) != -1;
    }

    public final int hashCode() {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.rewind();
        return byteBuffer.hashCode();
    }

    public final String i(int i2) {
        int iC = c(this.c);
        ByteBuffer byteBuffer = this.a;
        int i3 = byteBuffer.getInt(i2) + iC;
        int i4 = byteBuffer.getInt(i3);
        byte[] bArr = new byte[i4];
        byteBuffer.position(i3 + 4);
        byteBuffer.get(bArr, 0, i4);
        return new String(bArr, Charsets.UTF_8);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wm8(this);
    }

    public final short j(int i2) {
        short s = this.a.getShort(i2);
        rpa rpaVar = spa.b;
        return s;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        CollectionsKt.T(this, sb, null, new gd7(28), 62);
        sb.append('}');
        return sb.toString();
    }
}
