package defpackage;

import com.newleaf.app.android.victor.view.SeriesCombineCoverAlignment;
import com.newleaf.app.android.victor.view.SeriesCombineCoverDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ld9 {
    public final int a;
    public final int b;
    public final float c;
    public final int d;
    public final int e;
    public final int f;
    public final SeriesCombineCoverDirection g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SeriesCombineCoverAlignment f3556h;

    public ld9(int i2, int i3, float f, int i4, int i5, int i6, SeriesCombineCoverDirection seriesCombineCoverDirection, SeriesCombineCoverAlignment seriesCombineCoverAlignment) {
        seriesCombineCoverDirection.getClass();
        seriesCombineCoverAlignment.getClass();
        this.a = i2;
        this.b = i3;
        this.c = f;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = seriesCombineCoverDirection;
        this.f3556h = seriesCombineCoverAlignment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld9)) {
            return false;
        }
        ld9 ld9Var = (ld9) obj;
        return this.a == ld9Var.a && this.b == ld9Var.b && Float.compare(this.c, ld9Var.c) == 0 && this.d == ld9Var.d && this.e == ld9Var.e && this.f == ld9Var.f && this.g == ld9Var.g && this.f3556h == ld9Var.f3556h;
    }

    public final int hashCode() {
        return this.f3556h.hashCode() + ((this.g.hashCode() + ij6.d(this.f, ij6.d(this.e, ij6.d(this.d, js1.a(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "SeriesCombineCoverImageV2Config(coverWidth=", ", coverHeight=", ", scaleRatio=");
        sbM.append(this.c);
        sbM.append(", maxCount=");
        sbM.append(this.d);
        sbM.append(", visibleWidth=");
        dv9.r(this.e, this.f, ", cornerRadius=", ", direction=", sbM);
        sbM.append(this.g);
        sbM.append(", alignment=");
        sbM.append(this.f3556h);
        sbM.append(")");
        return sbM.toString();
    }
}
