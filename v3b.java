package defpackage;

import com.newleaf.app.android.victor.player.ad.VideoCardConfigItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v3b {
    public final String a;
    public final VideoCardConfigItem b;

    public v3b(String str, VideoCardConfigItem videoCardConfigItem) {
        videoCardConfigItem.getClass();
        this.a = str;
        this.b = videoCardConfigItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3b)) {
            return false;
        }
        v3b v3bVar = (v3b) obj;
        return this.a.equals(v3bVar.a) && Intrinsics.b(this.b, v3bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsertCardItem(key=" + this.a + ", configItem=" + this.b + ")";
    }
}
