package defpackage;

import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rp6 {
    public String a;
    public AdMediaInfo b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rp6)) {
            return false;
        }
        rp6 rp6Var = (rp6) obj;
        return Intrinsics.b(this.a, rp6Var.a) && this.b.equals(rp6Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "MultiAdMediaInfo(cachePath=" + this.a + ", adMediaInfo=" + this.b + ")";
    }
}
