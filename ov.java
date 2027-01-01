package defpackage;

import com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ov implements BaseBannerInfo {
    public final String a;

    public ov(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ov) && Intrinsics.b(this.a, ((ov) obj).a);
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    public final String getXBannerTitle() {
        return "";
    }

    @Override // com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo
    public final Object getXBannerUrl() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yz0.h("AppDetailImageInfo(imageUrl=", this.a, ")");
    }
}
