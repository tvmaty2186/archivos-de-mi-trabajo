package defpackage;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class af4 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f60h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f61i;
    public final boolean j;
    public final int k;
    public final String l;
    public final Object m;
    public final String n;
    public final Object o;

    public af4(String str, int i2, String str2, String str3, String str4, String str5, long j, long j2, int i3, boolean z, int i4, String str6, BookMarkInfo bookMarkInfo, String str7, StartPlay startPlay) {
        this.a = str;
        this.b = i2;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = j;
        this.f60h = j2;
        this.f61i = i3;
        this.j = z;
        this.k = i4;
        this.l = str6;
        this.m = bookMarkInfo;
        this.n = str7;
        this.o = startPlay;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af4)) {
            return false;
        }
        af4 af4Var = (af4) obj;
        return Intrinsics.b(this.a, af4Var.a) && this.b == af4Var.b && Intrinsics.b(this.c, af4Var.c) && Intrinsics.b(this.d, af4Var.d) && Intrinsics.b(this.e, af4Var.e) && Intrinsics.b(this.f, af4Var.f) && this.g == af4Var.g && this.f60h == af4Var.f60h && this.f61i == af4Var.f61i && this.j == af4Var.j && this.k == af4Var.k && Intrinsics.b(this.l, af4Var.l) && Intrinsics.b(this.m, af4Var.m) && Intrinsics.b(this.n, af4Var.n) && Intrinsics.b(this.o, af4Var.o);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = ij6.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.c;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iD2 = ij6.d(this.k, qub.a(ij6.d(this.f61i, y02.c(y02.c((iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.g), 31, this.f60h), 31), 31, this.j), 31);
        String str6 = this.l;
        int iHashCode4 = (iD2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.m;
        int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str7 = this.n;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Object obj2 = this.o;
        return iHashCode6 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbL = v10.l(this.b, "HallBookSeriesItemUiContent(bookId=", this.a, ", sort=", ", name=");
        dv9.x(sbL, this.c, ", type=", this.d, ", bookPic=");
        dv9.x(sbL, this.e, ", bookTitle=", this.f, ", readCount=");
        sbL.append(this.g);
        ij6.y(sbL, this.f60h, ", score=", ", isPreview=");
        sbL.append(this.f61i);
        sbL.append(", haveTrailer=");
        sbL.append(this.j);
        sbL.append(", bookType=");
        y02.p(this.k, ", tBookId=", this.l, ", bookMark=", sbL);
        sbL.append(this.m);
        sbL.append(", report=");
        sbL.append(this.n);
        sbL.append(", startPlay=");
        return v10.f(this.o, ")", sbL);
    }
}
