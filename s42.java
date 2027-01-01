package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s42 {
    public String a;
    public final int b;
    public String c;
    public int d;
    public String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f4091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f4092i;
    public boolean j;
    public final String k;
    public String l;
    public long m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;

    public s42(String str, int i2, String str2, int i3, String str3, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i4) {
        String str19 = (i4 & 1) != 0 ? "" : str;
        int i5 = (i4 & 2) != 0 ? 0 : i2;
        String str20 = (i4 & 4) != 0 ? "" : str2;
        int i6 = (i4 & 8) != 0 ? 0 : i3;
        String str21 = (i4 & 16) != 0 ? "" : str3;
        String str22 = (i4 & 32) != 0 ? "" : str4;
        String str23 = (i4 & 64) != 0 ? "" : str5;
        String str24 = (i4 & 128) != 0 ? "" : str6;
        String str25 = (i4 & 256) != 0 ? "" : str7;
        boolean z2 = (i4 & 512) == 0 ? z : false;
        String str26 = (i4 & 1024) != 0 ? "" : str8;
        String str27 = (i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str9;
        String str28 = (i4 & 8192) != 0 ? MBridgeConstans.ENDCARD_URL_TYPE_PL : str10;
        String str29 = (i4 & 16384) != 0 ? "" : str11;
        String str30 = (i4 & 32768) != 0 ? "" : str12;
        String str31 = (i4 & 65536) != 0 ? "" : str13;
        String str32 = (i4 & 131072) != 0 ? "" : str14;
        String str33 = (i4 & 262144) != 0 ? "" : str15;
        String str34 = (i4 & 524288) != 0 ? "" : str16;
        String str35 = (i4 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? "" : str17;
        String str36 = (i4 & 2097152) != 0 ? "" : str18;
        this.a = str19;
        this.b = i5;
        this.c = str20;
        this.d = i6;
        this.e = str21;
        this.f = str22;
        this.g = str23;
        this.f4091h = str24;
        this.f4092i = str25;
        this.j = z2;
        this.k = str26;
        this.l = str27;
        this.m = -1L;
        this.n = str28;
        this.o = str29;
        this.p = str30;
        this.q = str31;
        this.r = str32;
        this.s = str33;
        this.t = str34;
        this.u = str35;
        this.v = str36;
    }

    public final void A(String str) {
        this.a = str;
    }

    public final String a() {
        return this.j ? "deferred" : "normal";
    }

    public final String b() {
        return this.p;
    }

    public final String c() {
        return this.k;
    }

    public final String d() {
        return this.q;
    }

    public final String e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s42)) {
            return false;
        }
        s42 s42Var = (s42) obj;
        return Intrinsics.b(this.a, s42Var.a) && this.b == s42Var.b && Intrinsics.b(this.c, s42Var.c) && this.d == s42Var.d && Intrinsics.b(this.e, s42Var.e) && Intrinsics.b(this.f, s42Var.f) && Intrinsics.b(this.g, s42Var.g) && Intrinsics.b(this.f4091h, s42Var.f4091h) && Intrinsics.b(this.f4092i, s42Var.f4092i) && this.j == s42Var.j && Intrinsics.b(this.k, s42Var.k) && Intrinsics.b(this.l, s42Var.l) && this.m == s42Var.m && this.n.equals(s42Var.n) && Intrinsics.b(this.o, s42Var.o) && Intrinsics.b(this.p, s42Var.p) && Intrinsics.b(this.q, s42Var.q) && Intrinsics.b(this.r, s42Var.r) && Intrinsics.b(this.s, s42Var.s) && Intrinsics.b(this.t, s42Var.t) && Intrinsics.b(this.u, s42Var.u) && Intrinsics.b(this.v, s42Var.v);
    }

    public final int f() {
        return this.d;
    }

    public final String g() {
        return this.v;
    }

    public final String h() {
        return this.u;
    }

    public final int hashCode() {
        String str = this.a;
        int iD = ij6.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.c;
        int iD2 = ij6.d(this.d, (iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.e;
        int iHashCode = (iD2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode2 = (iHashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int iHashCode3 = (iHashCode2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f4091h;
        int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f4092i;
        int iA = qub.a((iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.j);
        String str8 = this.k;
        int iHashCode5 = (iA + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.l;
        int iD3 = y02.d(y02.c((iHashCode5 + (str9 == null ? 0 : str9.hashCode())) * 31, 31, this.m), 31, this.n);
        String str10 = this.o;
        int iHashCode6 = (iD3 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.p;
        int iHashCode7 = (iHashCode6 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.q;
        int iHashCode8 = (iHashCode7 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.r;
        int iHashCode9 = (iHashCode8 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.s;
        int iHashCode10 = (iHashCode9 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.t;
        int iHashCode11 = (iHashCode10 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.u;
        int iHashCode12 = (iHashCode11 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.v;
        return iHashCode12 + (str17 != null ? str17.hashCode() : 0);
    }

    public final String i() {
        return this.e;
    }

    public final long j() {
        return this.m;
    }

    public final String k() {
        return this.f4092i;
    }

    public final String l() {
        return this.f4091h;
    }

    public final String m() {
        return this.c;
    }

    public final String n() {
        return this.n;
    }

    public final String o() {
        return this.o;
    }

    public final String p() {
        return this.a;
    }

    public final String q() {
        return this.s;
    }

    public final boolean r() {
        return this.j;
    }

    public final void s(String str) {
        this.l = str;
    }

    public final void t(int i2) {
        this.d = i2;
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.c;
        int i2 = this.d;
        String str3 = this.e;
        String str4 = this.f4091h;
        String str5 = this.f4092i;
        boolean z = this.j;
        String str6 = this.l;
        long j = this.m;
        StringBuilder sbL = v10.l(this.b, "DeepLinkParams(type=", str, ", fromType=", ", param1=");
        yz0.l(i2, str2, ", book_type=", ", chapterId=", sbL);
        dv9.x(sbL, str3, ", channel=", this.f, ", contentType=");
        dv9.x(sbL, this.g, ", originUri=", str4, ", linkChannel=");
        dv9.y(sbL, str5, ", isDeferred=", z, ", activityUrl=");
        dv9.x(sbL, this.k, ", adType=", str6, ", duration=");
        qub.w(sbL, j, ", purpose=", this.n);
        dv9.x(sbL, ", tag=", this.o, ", activityId=", this.p);
        dv9.x(sbL, ", activityVersion=", this.q, ", h5_identifier=", this.r);
        dv9.x(sbL, ", vote_id=", this.s, ", jump_param=", this.t);
        dv9.x(sbL, ", cdkey=", this.u, ", businessId=", this.v);
        sbL.append(")");
        return sbL.toString();
    }

    public final void u(String str) {
        this.e = str;
    }

    public final void v() {
        this.j = true;
    }

    public final void w(long j) {
        this.m = j;
    }

    public final void x(String str) {
        this.f4092i = str;
    }

    public final void y(String str) {
        this.f4091h = str;
    }

    public final void z(String str) {
        this.c = str;
    }
}
