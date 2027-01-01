package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p53 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final qk9 e;
    public final qk9 f;
    public final qk9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qk9 f3857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qk9 f3858i;
    public final qk9 j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final int q;

    public /* synthetic */ p53(qk9 qk9Var, qk9 qk9Var2, int i2) {
        this((i2 & 1) != 0 ? 0.0f : 30.0f, (i2 & 2) != 0 ? 0.0f : 30.0f, 0.0f, 0.0f, null, (i2 & 32) != 0 ? null : qk9Var, (i2 & 64) != 0 ? null : qk9Var2, null, null, null, 0.0f, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0.0f : 10.0f, (i2 & 4096) == 0 ? -10.0f : 0.0f, 0.0f, 0.0f, 0.0f, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p53)) {
            return false;
        }
        p53 p53Var = (p53) obj;
        return Float.compare(this.a, p53Var.a) == 0 && Float.compare(this.b, p53Var.b) == 0 && Float.compare(this.c, p53Var.c) == 0 && Float.compare(this.d, p53Var.d) == 0 && Intrinsics.b(this.e, p53Var.e) && Intrinsics.b(this.f, p53Var.f) && Intrinsics.b(this.g, p53Var.g) && Intrinsics.b(this.f3857h, p53Var.f3857h) && Intrinsics.b(this.f3858i, p53Var.f3858i) && Intrinsics.b(this.j, p53Var.j) && Float.compare(this.k, p53Var.k) == 0 && Float.compare(this.l, p53Var.l) == 0 && Float.compare(this.m, p53Var.m) == 0 && Float.compare(this.n, p53Var.n) == 0 && Float.compare(this.o, p53Var.o) == 0 && Float.compare(this.p, p53Var.p) == 0 && this.q == p53Var.q;
    }

    public final int hashCode() {
        int iA = js1.a(this.d, js1.a(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        qk9 qk9Var = this.e;
        int iHashCode = (iA + (qk9Var == null ? 0 : qk9Var.hashCode())) * 31;
        qk9 qk9Var2 = this.f;
        int iHashCode2 = (iHashCode + (qk9Var2 == null ? 0 : qk9Var2.hashCode())) * 31;
        qk9 qk9Var3 = this.g;
        int iHashCode3 = (iHashCode2 + (qk9Var3 == null ? 0 : qk9Var3.hashCode())) * 31;
        qk9 qk9Var4 = this.f3857h;
        int iHashCode4 = (iHashCode3 + (qk9Var4 == null ? 0 : qk9Var4.hashCode())) * 31;
        qk9 qk9Var5 = this.f3858i;
        int iHashCode5 = (iHashCode4 + (qk9Var5 == null ? 0 : qk9Var5.hashCode())) * 31;
        qk9 qk9Var6 = this.j;
        return Integer.hashCode(this.q) + js1.a(this.p, js1.a(this.o, js1.a(this.n, js1.a(this.m, js1.a(this.l, js1.a(this.k, (iHashCode5 + (qk9Var6 != null ? qk9Var6.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ElementLayoutParams(width=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", widthPercent=");
        sb.append(this.c);
        sb.append(", heightPercent=");
        sb.append(this.d);
        sb.append(", leftSideBindParams=");
        sb.append(this.e);
        sb.append(", topSideBindParams=");
        sb.append(this.f);
        sb.append(", rightSideBindParams=");
        sb.append(this.g);
        sb.append(", bottomSideBindParams=");
        sb.append(this.f3857h);
        sb.append(", centerXSideBindParams=");
        sb.append(this.f3858i);
        sb.append(", centerYSideBindParams=");
        sb.append(this.j);
        sb.append(", marginLeft=");
        sb.append(this.k);
        sb.append(", marginTop=");
        sb.append(this.l);
        sb.append(", marginRight=");
        sb.append(this.m);
        sb.append(", marginBottom=");
        sb.append(this.n);
        sb.append(", translationX=");
        sb.append(this.o);
        sb.append(", translationY=");
        sb.append(this.p);
        sb.append(", zIndex=");
        return v10.g(sb, this.q, ')');
    }

    public p53(float f, float f2, float f3, float f4, qk9 qk9Var, qk9 qk9Var2, qk9 qk9Var3, qk9 qk9Var4, qk9 qk9Var5, qk9 qk9Var6, float f5, float f6, float f7, float f8, float f9, float f10, int i2) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = qk9Var;
        this.f = qk9Var2;
        this.g = qk9Var3;
        this.f3857h = qk9Var4;
        this.f3858i = qk9Var5;
        this.j = qk9Var6;
        this.k = f5;
        this.l = f6;
        this.m = f7;
        this.n = f8;
        this.o = f9;
        this.p = f10;
        this.q = i2;
    }
}
