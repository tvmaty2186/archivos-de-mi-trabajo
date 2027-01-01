package com.newleaf.app.android.victor.profile.ugcPlayList.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/UgcPlaylistPrecheckResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "hasPublished", "", "<init>", "(Z)V", "getHasPublished", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UgcPlaylistPrecheckResp extends BaseBean {

    @SerializedName("has_published")
    private final boolean hasPublished;

    public /* synthetic */ UgcPlaylistPrecheckResp(boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z);
    }

    public static /* synthetic */ UgcPlaylistPrecheckResp copy$default(UgcPlaylistPrecheckResp ugcPlaylistPrecheckResp, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = ugcPlaylistPrecheckResp.hasPublished;
        }
        return ugcPlaylistPrecheckResp.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasPublished() {
        return this.hasPublished;
    }

    @NotNull
    public final UgcPlaylistPrecheckResp copy(boolean hasPublished) {
        return new UgcPlaylistPrecheckResp(hasPublished);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UgcPlaylistPrecheckResp) && this.hasPublished == ((UgcPlaylistPrecheckResp) other).hasPublished;
    }

    public final boolean getHasPublished() {
        return this.hasPublished;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasPublished);
    }

    @NotNull
    public String toString() {
        return "UgcPlaylistPrecheckResp(hasPublished=" + this.hasPublished + ")";
    }

    public UgcPlaylistPrecheckResp(boolean z) {
        this.hasPublished = z;
    }

    public UgcPlaylistPrecheckResp() {
        this(false, 1, null);
    }
}
