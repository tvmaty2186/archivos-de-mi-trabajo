package defpackage;

import com.newleaf.app.android.victor.bean.BannerJumpParam;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pl9 {
    public final String a;
    public final int b;
    public final int c;
    public final BannerJumpParam d;

    public pl9(String str, int i2, int i3, BannerJumpParam bannerJumpParam) {
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = bannerJumpParam;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pl9)) {
            return false;
        }
        pl9 pl9Var = (pl9) obj;
        return Intrinsics.b(this.a, pl9Var.a) && this.b == pl9Var.b && this.c == pl9Var.c && Intrinsics.b(this.d, pl9Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = ij6.d(this.c, ij6.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
        BannerJumpParam bannerJumpParam = this.d;
        return iD + (bannerJumpParam != null ? bannerJumpParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbL = v10.l(this.b, "SimpleImageUiContent(pic=", this.a, ", jumpType=", ", appPage=");
        sbL.append(this.c);
        sbL.append(", jumpParam=");
        sbL.append(this.d);
        sbL.append(")");
        return sbL.toString();
    }
}
