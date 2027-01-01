package defpackage;

import com.newleaf.app.android.victor.player.ad.VideoCardConfigItem;
import com.newleaf.app.android.victor.player.ad.VideoCardData;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u3b {
    public VideoCardData a;
    public final VideoCardConfigItem b;
    public boolean c;
    public final Lazy d;
    public int e;
    public BaseVideoCardView f;

    public u3b(VideoCardData videoCardData, VideoCardConfigItem videoCardConfigItem, boolean z) {
        videoCardConfigItem.getClass();
        this.a = videoCardData;
        this.b = videoCardConfigItem;
        this.c = z;
        this.d = a.b(new tka(18));
    }

    public final List a() {
        return (List) this.d.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3b)) {
            return false;
        }
        u3b u3bVar = (u3b) obj;
        return Intrinsics.b(this.a, u3bVar.a) && Intrinsics.b(this.b, u3bVar.b) && this.c == u3bVar.c;
    }

    public final int hashCode() {
        VideoCardData videoCardData = this.a;
        int iHashCode = videoCardData == null ? 0 : videoCardData.hashCode();
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        VideoCardData videoCardData = this.a;
        boolean z = this.c;
        StringBuilder sb = new StringBuilder("CacheData(cardData=");
        sb.append(videoCardData);
        sb.append(", configItem=");
        sb.append(this.b);
        sb.append(", isRequestFailedPlaceholder=");
        return js1.l(sb, z, ")");
    }
}
