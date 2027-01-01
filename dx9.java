package defpackage;

import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dx9 {
    public final int a;
    public final String b;
    public final EnterStoreBookData c;
    public final int d;
    public final String e;
    public final String f;
    public final int g;

    public dx9(int i2, String str, EnterStoreBookData enterStoreBookData, int i3, String str2, String str3, int i4) {
        this.a = i2;
        this.b = str;
        this.c = enterStoreBookData;
        this.d = i3;
        this.e = str2;
        this.f = str3;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx9)) {
            return false;
        }
        dx9 dx9Var = (dx9) obj;
        return this.a == dx9Var.a && this.b.equals(dx9Var.b) && Intrinsics.b(this.c, dx9Var.c) && this.d == dx9Var.d && Intrinsics.b(this.e, dx9Var.e) && Intrinsics.b(this.f, dx9Var.f) && this.g == dx9Var.g;
    }

    public final int hashCode() {
        int iD = y02.d(((Integer.hashCode(this.a) * 31) - 985752863) * 31, 31, this.b);
        EnterStoreBookData enterStoreBookData = this.c;
        int iD2 = ij6.d(this.d, (iD + (enterStoreBookData == null ? 0 : enterStoreBookData.hashCode())) * 31, 31);
        String str = this.e;
        int iHashCode = (iD2 + (str == null ? 0 : str.hashCode())) * 923521;
        String str2 = this.f;
        return Integer.hashCode(this.g) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "StoreJumpParams(requestCode=", ", prePage=player, orderSrc=", this.b, ", bookData=");
        sbN.append(this.c);
        sbN.append(", unlockFlow=");
        sbN.append(this.d);
        sbN.append(", playTraceId=");
        dv9.x(sbN, this.e, ", from=, clickClipId=, clipId=, reportInfo=", this.f, ", payMode=");
        return js1.k(sbN, ")", this.g);
    }
}
