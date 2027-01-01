package com.facebook.react.devsupport.inspector;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.y02;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class FrameTimingSequence {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final byte[] e;

    public FrameTimingSequence(int i2, int i3, long j, long j2, byte[] bArr) {
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameTimingSequence)) {
            return false;
        }
        FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
        return this.a == frameTimingSequence.a && this.b == frameTimingSequence.b && this.c == frameTimingSequence.c && this.d == frameTimingSequence.d && Intrinsics.b(this.e, frameTimingSequence.e);
    }

    public final int hashCode() {
        int iC = y02.c(y02.c(ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
        byte[] bArr = this.e;
        return iC + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public final String toString() {
        String string = Arrays.toString(this.e);
        StringBuilder sbM = jl5.m(this.a, this.b, "FrameTimingSequence(id=", ", threadId=", ", beginTimestamp=");
        sbM.append(this.c);
        ij6.y(sbM, this.d, ", endTimestamp=", ", screenshot=");
        return dv9.l(sbM, string, ")");
    }
}
