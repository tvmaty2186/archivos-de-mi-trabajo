package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fr {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2789i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final Long n;
    public final String o;
    public final String p;
    public final long q;
    public final String r;

    public fr(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9, String str10, String str11, String str12, Long l, String str13, String str14, long j, String str15) {
        do3.r(str, str2, str3, str6, str7);
        str8.getClass();
        str9.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.f2788h = i2;
        this.f2789i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = str12;
        this.n = l;
        this.o = str13;
        this.p = str14;
        this.q = j;
        this.r = str15;
    }

    public static fr a(fr frVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Long l, String str10, String str11, long j, String str12, int i2) {
        String str13 = (i2 & 1) != 0 ? frVar.a : str;
        String str14 = (i2 & 2) != 0 ? frVar.b : str2;
        String str15 = (i2 & 4) != 0 ? frVar.c : str3;
        String str16 = (i2 & 8) != 0 ? frVar.d : str4;
        String str17 = (i2 & 16) != 0 ? frVar.e : str5;
        String str18 = frVar.f;
        String str19 = frVar.g;
        int i3 = (i2 & 128) != 0 ? frVar.f2788h : 0;
        String str20 = (i2 & 256) != 0 ? frVar.f2789i : str6;
        String str21 = frVar.j;
        String str22 = (i2 & 1024) != 0 ? frVar.k : str7;
        String str23 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? frVar.l : str8;
        Long l2 = (i2 & 8192) != 0 ? frVar.n : l;
        String str24 = (i2 & 16384) != 0 ? frVar.o : str10;
        String str25 = (32768 & i2) != 0 ? frVar.p : str11;
        String str26 = str13;
        String str27 = str14;
        long j2 = (i2 & 65536) != 0 ? frVar.q : j;
        String str28 = (i2 & 131072) != 0 ? frVar.r : str12;
        frVar.getClass();
        str26.getClass();
        str27.getClass();
        str15.getClass();
        str16.getClass();
        do3.r(str17, str18, str19, str20, str21);
        do3.r(str22, str23, str9, str24, str25);
        str28.getClass();
        return new fr(str26, str27, str15, str16, str17, str18, str19, i3, str20, str21, str22, str23, str9, l2, str24, str25, j2, str28);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr)) {
            return false;
        }
        fr frVar = (fr) obj;
        return Intrinsics.b(this.a, frVar.a) && Intrinsics.b(this.b, frVar.b) && Intrinsics.b(this.c, frVar.c) && this.d.equals(frVar.d) && this.e.equals(frVar.e) && Intrinsics.b(this.f, frVar.f) && Intrinsics.b(this.g, frVar.g) && this.f2788h == frVar.f2788h && Intrinsics.b(this.f2789i, frVar.f2789i) && Intrinsics.b(this.j, frVar.j) && this.k.equals(frVar.k) && this.l.equals(frVar.l) && this.m.equals(frVar.m) && Intrinsics.b(this.n, frVar.n) && this.o.equals(frVar.o) && this.p.equals(frVar.p) && this.q == frVar.q && this.r.equals(frVar.r);
    }

    public final int hashCode() {
        int iD = y02.d(y02.d(y02.d(y02.d(y02.d(ij6.d(this.f2788h, y02.d(y02.d(y02.d(y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31), 31, this.f2789i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
        Long l = this.n;
        return this.r.hashCode() + y02.c(y02.d(y02.d((iD + (l == null ? 0 : l.hashCode())) * 31, 31, this.o), 31, this.p), 31, this.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ApmEventMetadata(installId=");
        sb.append(this.a);
        sb.append(", appVersion=");
        sb.append(this.b);
        sb.append(", channelId=");
        sb.append(this.c);
        sb.append(", userId=");
        sb.append(this.d);
        sb.append(", deviceId=");
        sb.append(this.e);
        sb.append(", deviceBrand=");
        sb.append(this.f);
        sb.append(", deviceModel=");
        sb.append(this.g);
        sb.append(", networkType=");
        sb.append(this.f2788h);
        sb.append(", osVersion=");
        sb.append(this.f2789i);
        sb.append(", packageName=");
        sb.append(this.j);
        sb.append(", language=");
        sb.append(this.k);
        sb.append(", timezoneOffset=");
        sb.append(this.l);
        sb.append(", page=");
        sb.append(this.m);
        sb.append(", buildId=");
        sb.append(this.n);
        sb.append(", activateId=");
        sb.append(this.o);
        sb.append(", adId=");
        sb.append(this.p);
        sb.append(", identifier=");
        sb.append(this.q);
        sb.append(", hostInstallId=");
        return ij6.i(')', this.r, sb);
    }
}
