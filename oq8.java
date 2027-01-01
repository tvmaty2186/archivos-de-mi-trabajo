package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class oq8 {
    public long a;
    public float b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3833h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3834i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public long o;
    public int p;
    public String q;
    public final String r;
    public int s;
    public String t;
    public int u;
    public String v;
    public String w;
    public boolean x;
    public boolean y;
    public boolean z;

    public oq8(long j, float f, int i2, int i3, int i4, int i5, int i6, String str, int i7, boolean z, int i8, int i9, int i10, boolean z2, long j2, int i11, String str2, String str3, int i12, String str4, int i13, String str5, String str6, boolean z3, boolean z4, boolean z5) {
        this.a = j;
        this.b = f;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.f3833h = str;
        this.f3834i = i7;
        this.j = z;
        this.k = i8;
        this.l = i9;
        this.m = i10;
        this.n = z2;
        this.o = j2;
        this.p = i11;
        this.q = str2;
        this.r = str3;
        this.s = i12;
        this.t = str4;
        this.u = i13;
        this.v = str5;
        this.w = str6;
        this.x = z3;
        this.y = z4;
        this.z = z5;
    }

    public static oq8 a(oq8 oq8Var) {
        long j = oq8Var.a;
        float f = oq8Var.b;
        int i2 = oq8Var.c;
        int i3 = oq8Var.d;
        int i4 = oq8Var.e;
        int i5 = oq8Var.f;
        int i6 = oq8Var.g;
        String str = oq8Var.f3833h;
        int i7 = oq8Var.f3834i;
        boolean z = oq8Var.j;
        int i8 = oq8Var.k;
        int i9 = oq8Var.l;
        int i10 = oq8Var.m;
        boolean z2 = oq8Var.n;
        long j2 = oq8Var.o;
        int i11 = oq8Var.p;
        String str2 = oq8Var.q;
        String str3 = oq8Var.r;
        int i12 = oq8Var.s;
        String str4 = oq8Var.t;
        int i13 = oq8Var.u;
        String str5 = oq8Var.v;
        String str6 = oq8Var.w;
        boolean z3 = oq8Var.x;
        boolean z4 = oq8Var.y;
        boolean z5 = oq8Var.z;
        oq8Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new oq8(j, f, i2, i3, i4, i5, i6, str, i7, z, i8, i9, i10, z2, j2, i11, str2, str3, i12, str4, i13, str5, str6, z3, z4, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq8)) {
            return false;
        }
        oq8 oq8Var = (oq8) obj;
        return this.a == oq8Var.a && Float.compare(this.b, oq8Var.b) == 0 && this.c == oq8Var.c && this.d == oq8Var.d && this.e == oq8Var.e && this.f == oq8Var.f && this.g == oq8Var.g && Intrinsics.b(this.f3833h, oq8Var.f3833h) && this.f3834i == oq8Var.f3834i && this.j == oq8Var.j && this.k == oq8Var.k && this.l == oq8Var.l && this.m == oq8Var.m && this.n == oq8Var.n && this.o == oq8Var.o && this.p == oq8Var.p && Intrinsics.b(this.q, oq8Var.q) && Intrinsics.b(this.r, oq8Var.r) && this.s == oq8Var.s && Intrinsics.b(this.t, oq8Var.t) && this.u == oq8Var.u && Intrinsics.b(this.v, oq8Var.v) && Intrinsics.b(this.w, oq8Var.w) && this.x == oq8Var.x && this.y == oq8Var.y && this.z == oq8Var.z;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.z) + qub.a(qub.a(y02.d(y02.d(ij6.d(this.u, y02.d(ij6.d(this.s, y02.d(y02.d(ij6.d(this.p, y02.c(qub.a(ij6.d(this.m, ij6.d(this.l, ij6.d(this.k, qub.a(ij6.d(this.f3834i, y02.d(ij6.d(this.g, ij6.d(this.f, ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, js1.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31, this.f3833h), 31), 31, this.j), 31), 31), 31), 31, this.n), 31, this.o), 31), 31, this.q), 31, this.r), 31), 31, this.t), 31), 31, this.v), 31, this.w), 31, this.x), 31, this.y);
    }

    public final String toString() {
        long j = this.a;
        float f = this.b;
        int i2 = this.c;
        int i3 = this.d;
        int i4 = this.e;
        int i5 = this.f;
        int i6 = this.g;
        String str = this.f3833h;
        int i7 = this.f3834i;
        boolean z = this.j;
        int i8 = this.k;
        int i9 = this.l;
        int i10 = this.m;
        boolean z2 = this.n;
        long j2 = this.o;
        int i11 = this.p;
        String str2 = this.q;
        int i12 = this.s;
        String str3 = this.t;
        int i13 = this.u;
        String str4 = this.v;
        String str5 = this.w;
        boolean z3 = this.x;
        boolean z4 = this.y;
        boolean z5 = this.z;
        StringBuilder sb = new StringBuilder("ReelPlayProperty(mChapSessionId=");
        sb.append(j);
        sb.append(", curSpeed=");
        sb.append(f);
        v10.p(i2, i3, ", width=", ", height=", sb);
        v10.p(i4, i5, ", defaultQualityWidth=", ", defaultQualityHeight=", sb);
        v10.r(i6, ", defaultQualityDpi=", ", defaultSubtitleLang=", str, sb);
        sb.append(", defaultUrlType=");
        sb.append(i7);
        sb.append(", isUseBackupX264Url=");
        sb.append(z);
        v10.p(i8, i9, ", curQualityType=", ", curAutoQuality=", sb);
        sb.append(", preQuality=");
        sb.append(i10);
        sb.append(", mIsHardDecoder=");
        sb.append(z2);
        ij6.y(sb, j2, ", mCacheStartStatus=", ", mLoadReason=");
        y02.p(i11, ", mCurrentSubtitleLang=", str2, ", mCurrentAudioLang=", sb);
        yz0.l(i12, this.r, ", playerType=", ", cdnPrd=", sb);
        yz0.l(i13, str3, ", cdnCst=", ", cdnAds=", sb);
        dv9.x(sb, str4, ", vps=", str5, ", isShouldChangeResolution=");
        sb.append(z3);
        sb.append(", isHitReusablePlayer=");
        sb.append(z4);
        sb.append(", isDelayInitPlayer=");
        return js1.l(sb, z5, ")");
    }

    public /* synthetic */ oq8() {
        this(0L, 1.0f, 0, 0, 0, 0, 0, "", 0, false, 540, 540, 540, true, 0L, Integer.MIN_VALUE, "", "", -1, "", 0, "", "", false, false, false);
    }
}
