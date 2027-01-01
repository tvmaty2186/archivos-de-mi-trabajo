package defpackage;

import android.view.ViewGroup;
import com.google.android.gms.ads.nativead.NativeAdView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zu6 {
    public Object a;
    public kbb b;
    public final NativeAdView c;
    public long d;
    public ViewGroup e;

    public zu6(Object obj, kbb kbbVar, NativeAdView nativeAdView, long j) {
        obj.getClass();
        this.a = obj;
        this.b = kbbVar;
        this.c = nativeAdView;
        this.d = j;
        this.e = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu6)) {
            return false;
        }
        zu6 zu6Var = (zu6) obj;
        return Intrinsics.b(this.a, zu6Var.a) && Intrinsics.b(this.b, zu6Var.b) && Intrinsics.b(this.c, zu6Var.c) && this.d == zu6Var.d && Intrinsics.b(this.e, zu6Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kbb kbbVar = this.b;
        int iHashCode2 = (iHashCode + (kbbVar == null ? 0 : kbbVar.hashCode())) * 31;
        NativeAdView nativeAdView = this.c;
        int iC = y02.c((iHashCode2 + (nativeAdView == null ? 0 : nativeAdView.hashCode())) * 31, 31, this.d);
        ViewGroup viewGroup = this.e;
        return iC + (viewGroup != null ? viewGroup.hashCode() : 0);
    }

    public final String toString() {
        return "AdCacheData(nativeAd=" + this.a + ", dataBinding=" + this.b + ", adView=" + this.c + ", expiredTime=" + this.d + ", viewGroup=" + this.e + ")";
    }
}
