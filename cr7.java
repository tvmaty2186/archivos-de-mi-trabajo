package defpackage;

import com.newleaf.app.android.victor.bean.StartPlay;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cr7 {
    public final String a;
    public final int b;
    public final boolean c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2567i;
    public final String j;
    public final Integer k;

    public cr7(String str, int i2, boolean z, String str2, Integer num, Integer num2, Boolean bool, StartPlay startPlay, String str3, String str4, Integer num3) {
        this.a = str;
        this.b = i2;
        this.c = z;
        this.d = str2;
        this.e = num;
        this.f = num2;
        this.g = bool;
        this.f2566h = startPlay;
        this.f2567i = str3;
        this.j = str4;
        this.k = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr7)) {
            return false;
        }
        cr7 cr7Var = (cr7) obj;
        return Intrinsics.b(this.a, cr7Var.a) && this.b == cr7Var.b && this.c == cr7Var.c && Intrinsics.b(this.d, cr7Var.d) && Intrinsics.b(this.e, cr7Var.e) && Intrinsics.b(this.f, cr7Var.f) && Intrinsics.b(this.g, cr7Var.g) && Intrinsics.b(this.f2566h, cr7Var.f2566h) && Intrinsics.b(this.f2567i, cr7Var.f2567i) && Intrinsics.b(this.j, cr7Var.j) && Intrinsics.b(this.k, cr7Var.k);
    }

    public final int hashCode() {
        String str = this.a;
        int iA = qub.a(ij6.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c);
        String str2 = this.d;
        int iHashCode = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Object obj = this.f2566h;
        int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str3 = this.f2567i;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.k;
        return iHashCode7 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbL = v10.l(this.b, "PlantGrassImageBookContent(bookId=", this.a, ", bookStatus=", ", hasBookInfo=");
        sbL.append(this.c);
        sbL.append(", bookPic=");
        sbL.append(this.d);
        sbL.append(", bookType=");
        k5c.u(sbL, this.e, ", isPreview=", this.f, ", haveTrailer=");
        sbL.append(this.g);
        sbL.append(", startPlay=");
        sbL.append(this.f2566h);
        sbL.append(", report=");
        dv9.x(sbL, this.f2567i, ", tBookId=", this.j, ", bookMarkId=");
        sbL.append(this.k);
        sbL.append(")");
        return sbL.toString();
    }
}
