package defpackage;

import com.google.android.gms.ads.appopen.AppOpenAd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lf {
    public final AppOpenAd a;
    public final long b;

    public lf(AppOpenAd appOpenAd, long j) {
        appOpenAd.getClass();
        this.a = appOpenAd;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lf)) {
            return false;
        }
        lf lfVar = (lf) obj;
        return Intrinsics.b(this.a, lfVar.a) && this.b == lfVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AdWrapper(ad=" + this.a + ", loadTimestamp=" + this.b + ")";
    }
}
