package defpackage;

import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class se {
    public final AdChapterFreeConfig a;
    public final re b;
    public final boolean c;

    public se(AdChapterFreeConfig adChapterFreeConfig, re reVar, boolean z) {
        this.a = adChapterFreeConfig;
        this.b = reVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof se)) {
            return false;
        }
        se seVar = (se) obj;
        return this.a.equals(seVar.a) && this.b.equals(seVar.b) && this.c == seVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InterstitialExposureContext(config=");
        sb.append(this.a);
        sb.append(", countContext=");
        sb.append(this.b);
        sb.append(", useOriginalAdType=");
        return js1.l(sb, this.c, ")");
    }
}
