package com.newleaf.app.android.victor.ad.cmsAd;

import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"com/newleaf/app/android/victor/ad/cmsAd/RsAdManager$PlayerAdPreloadRequest", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "bookId", "", "Lcom/cms/ad/sdk/api/Const$AdType;", "adTypes", "<init>", "(Ljava/lang/String;Ljava/util/Set;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Set;", "Lcom/newleaf/app/android/victor/ad/cmsAd/RsAdManager$PlayerAdPreloadRequest;", "copy", "(Ljava/lang/String;Ljava/util/Set;)Lcom/newleaf/app/android/victor/ad/cmsAd/RsAdManager$PlayerAdPreloadRequest;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBookId", "Ljava/util/Set;", "getAdTypes", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class RsAdManager$PlayerAdPreloadRequest extends BaseBean {

    @NotNull
    private final Set<Const.AdType> adTypes;

    @NotNull
    private final String bookId;

    /* JADX WARN: Multi-variable type inference failed */
    public RsAdManager$PlayerAdPreloadRequest(@NotNull String str, @NotNull Set<? extends Const.AdType> set) {
        str.getClass();
        set.getClass();
        this.bookId = str;
        this.adTypes = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RsAdManager$PlayerAdPreloadRequest copy$default(RsAdManager$PlayerAdPreloadRequest rsAdManager$PlayerAdPreloadRequest, String str, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rsAdManager$PlayerAdPreloadRequest.bookId;
        }
        if ((i2 & 2) != 0) {
            set = rsAdManager$PlayerAdPreloadRequest.adTypes;
        }
        return rsAdManager$PlayerAdPreloadRequest.copy(str, set);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final Set<Const.AdType> component2() {
        return this.adTypes;
    }

    @NotNull
    public final RsAdManager$PlayerAdPreloadRequest copy(@NotNull String bookId, @NotNull Set<? extends Const.AdType> adTypes) {
        bookId.getClass();
        adTypes.getClass();
        return new RsAdManager$PlayerAdPreloadRequest(bookId, adTypes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RsAdManager$PlayerAdPreloadRequest)) {
            return false;
        }
        RsAdManager$PlayerAdPreloadRequest rsAdManager$PlayerAdPreloadRequest = (RsAdManager$PlayerAdPreloadRequest) other;
        return Intrinsics.b(this.bookId, rsAdManager$PlayerAdPreloadRequest.bookId) && Intrinsics.b(this.adTypes, rsAdManager$PlayerAdPreloadRequest.adTypes);
    }

    @NotNull
    public final Set<Const.AdType> getAdTypes() {
        return this.adTypes;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    public int hashCode() {
        return this.adTypes.hashCode() + (this.bookId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PlayerAdPreloadRequest(bookId=" + this.bookId + ", adTypes=" + this.adTypes + ")";
    }
}
