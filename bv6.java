package defpackage;

import com.google.android.gms.ads.AdLoader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bv6 {
    public final AdLoader a;
    public int b;
    public av6 c;

    public bv6(AdLoader adLoader) {
        adLoader.getClass();
        this.a = adLoader;
        this.b = 0;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bv6)) {
            return false;
        }
        bv6 bv6Var = (bv6) obj;
        return Intrinsics.b(this.a, bv6Var.a) && this.b == bv6Var.b && Intrinsics.b(this.c, bv6Var.c);
    }

    public final int hashCode() {
        int iD = ij6.d(this.b, this.a.hashCode() * 31, 31);
        av6 av6Var = this.c;
        return iD + (av6Var == null ? 0 : av6Var.hashCode());
    }

    public final String toString() {
        return "RsAdLoader(adLoader=" + this.a + ", retryCount=" + this.b + ", task=" + this.c + ")";
    }
}
