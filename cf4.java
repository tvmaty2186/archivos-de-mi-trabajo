package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.RankTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cf4 {
    public final Object A;
    public final Object B;
    public final String C;
    public final int D;
    public final int E;
    public final List F;
    public final Integer G;
    public final Integer H;
    public final zxa I;
    public final bf4 J;
    public final dr7 K;
    public final pl9 L;
    public final List M;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f436i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final long o;
    public final long p;
    public final int q;
    public final int r;
    public final int s;
    public final long t;
    public final String u;
    public final int v;
    public final int w;
    public final String x;
    public final int y;
    public final String z;

    public cf4(String str, String str2, String str3, String str4, String str5, String str6, List list, BookMarkInfo bookMarkInfo, long j, long j2, int i2, int i3, int i4, int i5, long j3, long j4, int i6, int i7, int i8, long j5, String str7, int i9, int i10, String str8, int i11, String str9, List list2, RankTag rankTag, String str10, int i12, int i13, List list3, Integer num, Integer num2, zxa zxaVar, bf4 bf4Var, dr7 dr7Var, pl9 pl9Var, List list4) {
        list4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = list;
        this.f435h = bookMarkInfo;
        this.f436i = j;
        this.j = j2;
        this.k = i2;
        this.l = i3;
        this.m = i4;
        this.n = i5;
        this.o = j3;
        this.p = j4;
        this.q = i6;
        this.r = i7;
        this.s = i8;
        this.t = j5;
        this.u = str7;
        this.v = i9;
        this.w = i10;
        this.x = str8;
        this.y = i11;
        this.z = str9;
        this.A = list2;
        this.B = rankTag;
        this.C = str10;
        this.D = i12;
        this.E = i13;
        this.F = list3;
        this.G = num;
        this.H = num2;
        this.I = zxaVar;
        this.J = bf4Var;
        this.K = dr7Var;
        this.L = pl9Var;
        this.M = list4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cf4)) {
            return false;
        }
        cf4 cf4Var = (cf4) obj;
        return Intrinsics.b(this.a, cf4Var.a) && Intrinsics.b(this.b, cf4Var.b) && Intrinsics.b(this.c, cf4Var.c) && Intrinsics.b(this.d, cf4Var.d) && Intrinsics.b(this.e, cf4Var.e) && Intrinsics.b(this.f, cf4Var.f) && Intrinsics.b(this.g, cf4Var.g) && Intrinsics.b(this.f435h, cf4Var.f435h) && this.f436i == cf4Var.f436i && this.j == cf4Var.j && this.k == cf4Var.k && this.l == cf4Var.l && this.m == cf4Var.m && this.n == cf4Var.n && this.o == cf4Var.o && this.p == cf4Var.p && this.q == cf4Var.q && this.r == cf4Var.r && this.s == cf4Var.s && this.t == cf4Var.t && Intrinsics.b(this.u, cf4Var.u) && this.v == cf4Var.v && this.w == cf4Var.w && Intrinsics.b(this.x, cf4Var.x) && this.y == cf4Var.y && Intrinsics.b(this.z, cf4Var.z) && Intrinsics.b(this.A, cf4Var.A) && Intrinsics.b(this.B, cf4Var.B) && Intrinsics.b(this.C, cf4Var.C) && this.D == cf4Var.D && this.E == cf4Var.E && Intrinsics.b(this.F, cf4Var.F) && Intrinsics.b(this.G, cf4Var.G) && Intrinsics.b(this.H, cf4Var.H) && Intrinsics.b(this.I, cf4Var.I) && Intrinsics.b(this.J, cf4Var.J) && Intrinsics.b(this.K, cf4Var.K) && Intrinsics.b(this.L, cf4Var.L) && Intrinsics.b(this.M, cf4Var.M);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List list = this.g;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.f435h;
        int iC = y02.c(ij6.d(this.s, ij6.d(this.r, ij6.d(this.q, y02.c(y02.c(ij6.d(this.n, ij6.d(this.m, ij6.d(this.l, ij6.d(this.k, y02.c(y02.c((iHashCode7 + (obj == null ? 0 : obj.hashCode())) * 31, 31, this.f436i), 31, this.j), 31), 31), 31), 31), 31, this.o), 31, this.p), 31), 31), 31), 31, this.t);
        String str7 = this.u;
        int iD = ij6.d(this.w, ij6.d(this.v, (iC + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31);
        String str8 = this.x;
        int iD2 = ij6.d(this.y, (iD + (str8 == null ? 0 : str8.hashCode())) * 31, 31);
        String str9 = this.z;
        int iHashCode8 = (iD2 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Object obj2 = this.A;
        int iHashCode9 = (iHashCode8 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.B;
        int iHashCode10 = (iHashCode9 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        String str10 = this.C;
        int iD3 = ij6.d(this.E, ij6.d(this.D, (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31, 31), 31);
        List list2 = this.F;
        int iHashCode11 = (iD3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.G;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.H;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        zxa zxaVar = this.I;
        int iHashCode14 = (iHashCode13 + (zxaVar == null ? 0 : zxaVar.hashCode())) * 31;
        bf4 bf4Var = this.J;
        int iHashCode15 = (iHashCode14 + (bf4Var == null ? 0 : bf4Var.hashCode())) * 31;
        dr7 dr7Var = this.K;
        int iHashCode16 = (iHashCode15 + (dr7Var == null ? 0 : dr7Var.hashCode())) * 31;
        pl9 pl9Var = this.L;
        return this.M.hashCode() + ((iHashCode16 + (pl9Var != null ? pl9Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("HallBookUiContent(bookPic=", this.a, ", staticPic=", this.b, ", gifPic=");
        dv9.x(sbO, this.c, ", title=", this.d, ", bookTitle=");
        dv9.x(sbO, this.e, ", specialDesc=", this.f, ", theme=");
        sbO.append(this.g);
        sbO.append(", bookMark=");
        sbO.append(this.f435h);
        sbO.append(", readCount=");
        sbO.append(this.f436i);
        ij6.y(sbO, this.j, ", score=", ", chapterIndex=");
        dv9.r(this.k, this.l, ", chapterCount=", ", readEpisode=", sbO);
        dv9.r(this.m, this.n, ", readProgress=", ", readSec=", sbO);
        sbO.append(this.o);
        ij6.y(sbO, this.p, ", duration=", ", displayType=");
        dv9.r(this.q, this.r, ", displayContinue=", ", isPreview=", sbO);
        sbO.append(this.s);
        sbO.append(", onlineAt=");
        sbO.append(this.t);
        do3.p(this.v, ", onlineAtTimelineText=", this.u, ", setRemind=", sbO);
        v10.r(this.w, ", freeStatus=", ", freeDate=", this.x, sbO);
        v10.r(this.y, ", getCouponStatus=", ", trailerBookshelfColor=", this.z, sbO);
        sbO.append(", tagList=");
        sbO.append(this.A);
        sbO.append(", rankTag=");
        sbO.append(this.B);
        do3.p(this.D, ", copywriting=", this.C, ", bookType=", sbO);
        sbO.append(", itemType=");
        sbO.append(this.E);
        sbO.append(", actorRankList=");
        sbO.append(this.F);
        sbO.append(", actorRankingRule=");
        sbO.append(this.G);
        sbO.append(", actorRankingPeriod=");
        sbO.append(this.H);
        sbO.append(", userPreference=");
        sbO.append(this.I);
        sbO.append(", series=");
        sbO.append(this.J);
        sbO.append(", plantGrassImage=");
        sbO.append(this.K);
        sbO.append(", simpleImage=");
        sbO.append(this.L);
        sbO.append(", rankListItems=");
        sbO.append(this.M);
        sbO.append(")");
        return sbO.toString();
    }
}
