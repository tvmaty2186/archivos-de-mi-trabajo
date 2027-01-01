package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class i4c {
    public final IntRange a;
    public final int b;
    public final int c;
    public final IntRange d;
    public final float e;
    public final float f;
    public final float g;

    public i4c() {
        IntRange intRange = new IntRange(200, 512, 1);
        IntRange intRange2 = new IntRange(1, 8, 1);
        this.a = intRange;
        this.b = 5;
        this.c = 25;
        this.d = intRange2;
        this.e = 0.01f;
        this.f = 0.02f;
        this.g = 0.04f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4c)) {
            return false;
        }
        i4c i4cVar = (i4c) obj;
        return Intrinsics.b(this.a, i4cVar.a) && this.b == i4cVar.b && this.c == i4cVar.c && Intrinsics.b(this.d, i4cVar.d) && Float.compare(this.e, i4cVar.e) == 0 && Float.compare(this.f, i4cVar.f) == 0 && Float.compare(this.g, i4cVar.g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + js1.a(this.f, js1.a(this.e, (this.d.hashCode() + ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(dimensionsRangePx=");
        sb.append(this.a);
        sb.append(", maxOffsetPx=");
        sb.append(this.b);
        sb.append(", maxSampleSizePx=");
        sb.append(this.c);
        sb.append(", sampleStepRangePx=");
        sb.append(this.d);
        sb.append(", detectorAlphaThreshold=");
        sb.append(this.e);
        sb.append(", detectorTolerance=");
        sb.append(this.f);
        sb.append(", detectorBrightnessThreshold=");
        return ij6.p(sb, this.g, ')');
    }
}
