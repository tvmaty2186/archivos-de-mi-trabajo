package defpackage;

import androidx.compose.ui.text.style.a;
import com.cicada.player.utils.webVtt.VttCssStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wq9 {
    public final a a;
    public final long b;
    public final pv3 c;
    public final mv3 d;
    public final ov3 e;
    public final uu3 f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vh0 f4515i;
    public final z9a j;
    public final qx5 k;
    public final long l;
    public final i9a m;
    public final ug9 n;

    /* JADX WARN: Illegal instructions before constructor call */
    public wq9(long j, long j2, pv3 pv3Var, mv3 mv3Var, ov3 ov3Var, uu3 uu3Var, String str, long j3, vh0 vh0Var, z9a z9aVar, qx5 qx5Var, long j4, i9a i9aVar, ug9 ug9Var, int i2) {
        long j5 = (i2 & 1) != 0 ? kd1.f3479i : j;
        this(j5 != kd1.f3479i ? new be1(j5) : o9a.a, (i2 & 2) != 0 ? cba.c : j2, (i2 & 4) != 0 ? null : pv3Var, (i2 & 8) != 0 ? null : mv3Var, (i2 & 16) != 0 ? null : ov3Var, (i2 & 32) != 0 ? null : uu3Var, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? cba.c : j3, (i2 & 256) != 0 ? null : vh0Var, (i2 & 512) != 0 ? null : z9aVar, (i2 & 1024) != 0 ? null : qx5Var, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? kd1.f3479i : j4, (i2 & 4096) != 0 ? null : i9aVar, (i2 & 8192) != 0 ? null : ug9Var);
    }

    public final boolean a(wq9 wq9Var) {
        wq9Var.getClass();
        if (this == wq9Var) {
            return true;
        }
        return cba.a(this.b, wq9Var.b) && Intrinsics.b(this.c, wq9Var.c) && Intrinsics.b(this.d, wq9Var.d) && Intrinsics.b(this.e, wq9Var.e) && Intrinsics.b(this.f, wq9Var.f) && Intrinsics.b(this.g, wq9Var.g) && cba.a(this.f4514h, wq9Var.f4514h) && Intrinsics.b(this.f4515i, wq9Var.f4515i) && Intrinsics.b(this.j, wq9Var.j) && Intrinsics.b(this.k, wq9Var.k) && kd1.b(this.l, wq9Var.l);
    }

    public final wq9 b(wq9 wq9Var) {
        if (wq9Var == null) {
            return this;
        }
        long j = wq9Var.f4514h;
        long j2 = wq9Var.b;
        a aVarB = this.a.b(wq9Var.a);
        uu3 uu3Var = wq9Var.f;
        if (uu3Var == null) {
            uu3Var = this.f;
        }
        uu3 uu3Var2 = uu3Var;
        if (ju1.E(j2)) {
            j2 = this.b;
        }
        long j3 = j2;
        pv3 pv3Var = wq9Var.c;
        if (pv3Var == null) {
            pv3Var = this.c;
        }
        pv3 pv3Var2 = pv3Var;
        mv3 mv3Var = wq9Var.d;
        if (mv3Var == null) {
            mv3Var = this.d;
        }
        mv3 mv3Var2 = mv3Var;
        ov3 ov3Var = wq9Var.e;
        if (ov3Var == null) {
            ov3Var = this.e;
        }
        ov3 ov3Var2 = ov3Var;
        String str = wq9Var.g;
        if (str == null) {
            str = this.g;
        }
        String str2 = str;
        if (ju1.E(j)) {
            j = this.f4514h;
        }
        long j4 = j;
        vh0 vh0Var = wq9Var.f4515i;
        if (vh0Var == null) {
            vh0Var = this.f4515i;
        }
        vh0 vh0Var2 = vh0Var;
        z9a z9aVar = wq9Var.j;
        if (z9aVar == null) {
            z9aVar = this.j;
        }
        z9a z9aVar2 = z9aVar;
        qx5 qx5Var = wq9Var.k;
        if (qx5Var == null) {
            qx5Var = this.k;
        }
        qx5 qx5Var2 = qx5Var;
        long j5 = wq9Var.l;
        if (j5 == kd1.f3479i) {
            j5 = this.l;
        }
        long j6 = j5;
        i9a i9aVar = wq9Var.m;
        if (i9aVar == null) {
            i9aVar = this.m;
        }
        i9a i9aVar2 = i9aVar;
        ug9 ug9Var = wq9Var.n;
        if (ug9Var == null) {
            ug9Var = this.n;
        }
        return new wq9(aVarB, j3, pv3Var2, mv3Var2, ov3Var2, uu3Var2, str2, j4, vh0Var2, z9aVar2, qx5Var2, j6, i9aVar2, ug9Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq9)) {
            return false;
        }
        wq9 wq9Var = (wq9) obj;
        return a(wq9Var) && Intrinsics.b(this.a, wq9Var.a) && Intrinsics.b(this.m, wq9Var.m) && Intrinsics.b(this.n, wq9Var.n);
    }

    public final int hashCode() {
        long jA = this.a.a();
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        int iHashCode = Long.hashCode(jA) * 961;
        dba[] dbaVarArr = cba.b;
        int iC = y02.c(iHashCode, 31, this.b);
        pv3 pv3Var = this.c;
        int i3 = (iC + (pv3Var != null ? pv3Var.a : 0)) * 31;
        mv3 mv3Var = this.d;
        int iHashCode2 = (i3 + (mv3Var != null ? Integer.hashCode(mv3Var.a) : 0)) * 31;
        ov3 ov3Var = this.e;
        int iHashCode3 = (iHashCode2 + (ov3Var != null ? Integer.hashCode(ov3Var.a) : 0)) * 31;
        uu3 uu3Var = this.f;
        int iHashCode4 = (iHashCode3 + (uu3Var != null ? uu3Var.hashCode() : 0)) * 31;
        String str = this.g;
        int iC2 = y02.c((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f4514h);
        vh0 vh0Var = this.f4515i;
        int iHashCode5 = (iC2 + (vh0Var != null ? Float.hashCode(vh0Var.a) : 0)) * 31;
        z9a z9aVar = this.j;
        int iHashCode6 = (iHashCode5 + (z9aVar != null ? z9aVar.hashCode() : 0)) * 31;
        qx5 qx5Var = this.k;
        int iC3 = y02.c((iHashCode6 + (qx5Var != null ? qx5Var.a.hashCode() : 0)) * 31, 31, this.l);
        i9a i9aVar = this.m;
        int i4 = (iC3 + (i9aVar != null ? i9aVar.a : 0)) * 31;
        ug9 ug9Var = this.n;
        return (i4 + (ug9Var != null ? ug9Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "SpanStyle(color=" + ((Object) kd1.h(this.a.a())) + ", brush=null, fontSize=" + ((Object) cba.d(this.b)) + ", fontWeight=" + this.c + ", fontStyle=" + this.d + ", fontSynthesis=" + this.e + ", fontFamily=" + this.f + ", fontFeatureSettings=" + this.g + ", letterSpacing=" + ((Object) cba.d(this.f4514h)) + ", baselineShift=" + this.f4515i + ", textGeometricTransform=" + this.j + ", localeList=" + this.k + ", background=" + ((Object) kd1.h(this.l)) + ", textDecoration=" + this.m + ", shadow=" + this.n + ", platformStyle=null)";
    }

    public wq9(a aVar, long j, pv3 pv3Var, mv3 mv3Var, ov3 ov3Var, uu3 uu3Var, String str, long j2, vh0 vh0Var, z9a z9aVar, qx5 qx5Var, long j3, i9a i9aVar, ug9 ug9Var) {
        this.a = aVar;
        this.b = j;
        this.c = pv3Var;
        this.d = mv3Var;
        this.e = ov3Var;
        this.f = uu3Var;
        this.g = str;
        this.f4514h = j2;
        this.f4515i = vh0Var;
        this.j = z9aVar;
        this.k = qx5Var;
        this.l = j3;
        this.m = i9aVar;
        this.n = ug9Var;
    }
}
