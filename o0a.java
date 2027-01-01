package defpackage;

import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.vip.VipInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o0a {
    public final VipInfo a;
    public final Account b;
    public final String c;
    public final boolean d;

    public o0a(VipInfo vipInfo, Account account, String str, boolean z) {
        this.a = vipInfo;
        this.b = account;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0a)) {
            return false;
        }
        o0a o0aVar = (o0a) obj;
        return Intrinsics.b(this.a, o0aVar.a) && Intrinsics.b(this.b, o0aVar.b) && Intrinsics.b(this.c, o0aVar.c) && this.d == o0aVar.d;
    }

    public final int hashCode() {
        VipInfo vipInfo = this.a;
        int iHashCode = (vipInfo == null ? 0 : vipInfo.hashCode()) * 31;
        Account account = this.b;
        int iHashCode2 = (iHashCode + (account == null ? 0 : account.hashCode())) * 31;
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SubscribeInfo(vipInfo=" + this.a + ", account=" + this.b + ", expiresTitle=" + this.c + ", isPausedSubscription=" + this.d + ")";
    }
}
