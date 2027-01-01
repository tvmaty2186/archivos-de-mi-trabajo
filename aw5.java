package defpackage;

import com.newleaf.app.android.victor.cmsrn.manifest.ManifestEntry;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class aw5 implements bw5 {
    public final ManifestEntry a;

    public aw5(ManifestEntry manifestEntry) {
        manifestEntry.getClass();
        this.a = manifestEntry;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aw5) && Intrinsics.b(this.a, ((aw5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SyncDownload(target=" + this.a + ")";
    }
}
