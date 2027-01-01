package defpackage;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ze4 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;
    public final String f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4725i;

    public ze4(String str, String str2, String str3, long j, int i2, String str4, BookMarkInfo bookMarkInfo, String str5, StartPlay startPlay) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = i2;
        this.f = str4;
        this.g = bookMarkInfo;
        this.f4724h = str5;
        this.f4725i = startPlay;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ze4)) {
            return false;
        }
        ze4 ze4Var = (ze4) obj;
        return Intrinsics.b(this.a, ze4Var.a) && Intrinsics.b(this.b, ze4Var.b) && Intrinsics.b(this.c, ze4Var.c) && this.d == ze4Var.d && this.e == ze4Var.e && Intrinsics.b(this.f, ze4Var.f) && Intrinsics.b(this.g, ze4Var.g) && Intrinsics.b(this.f4724h, ze4Var.f4724h) && Intrinsics.b(this.f4725i, ze4Var.f4725i);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iD = ij6.d(this.e, y02.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.d), 31);
        String str4 = this.f;
        int iHashCode3 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        Object obj = this.g;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str5 = this.f4724h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Object obj2 = this.f4725i;
        return iHashCode5 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("HallBookRankListItemUiContent(bookId=", this.a, ", bookPic=", this.b, ", bookTitle=");
        qub.y(sbO, this.c, ", score=", this.d);
        v10.r(this.e, ", bookType=", ", tBookId=", this.f, sbO);
        sbO.append(", bookMark=");
        sbO.append(this.g);
        sbO.append(", report=");
        sbO.append(this.f4724h);
        sbO.append(", startPlay=");
        sbO.append(this.f4725i);
        sbO.append(")");
        return sbO.toString();
    }
}
