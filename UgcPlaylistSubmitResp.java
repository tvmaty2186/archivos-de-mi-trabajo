package com.newleaf.app.android.victor.profile.ugcPlayList.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/bean/UgcPlaylistSubmitResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playlistId", "", "auditStatus", "", "<init>", "(Ljava/lang/String;I)V", "getPlaylistId", "()Ljava/lang/String;", "getAuditStatus", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UgcPlaylistSubmitResp extends BaseBean {

    @SerializedName("audit_status")
    private final int auditStatus;

    @SerializedName("playlist_id")
    @Nullable
    private final String playlistId;

    public /* synthetic */ UgcPlaylistSubmitResp(String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? 1 : i2);
    }

    public static /* synthetic */ UgcPlaylistSubmitResp copy$default(UgcPlaylistSubmitResp ugcPlaylistSubmitResp, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = ugcPlaylistSubmitResp.playlistId;
        }
        if ((i3 & 2) != 0) {
            i2 = ugcPlaylistSubmitResp.auditStatus;
        }
        return ugcPlaylistSubmitResp.copy(str, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaylistId() {
        return this.playlistId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAuditStatus() {
        return this.auditStatus;
    }

    @NotNull
    public final UgcPlaylistSubmitResp copy(@Nullable String playlistId, int auditStatus) {
        return new UgcPlaylistSubmitResp(playlistId, auditStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UgcPlaylistSubmitResp)) {
            return false;
        }
        UgcPlaylistSubmitResp ugcPlaylistSubmitResp = (UgcPlaylistSubmitResp) other;
        return Intrinsics.b(this.playlistId, ugcPlaylistSubmitResp.playlistId) && this.auditStatus == ugcPlaylistSubmitResp.auditStatus;
    }

    public final int getAuditStatus() {
        return this.auditStatus;
    }

    @Nullable
    public final String getPlaylistId() {
        return this.playlistId;
    }

    public int hashCode() {
        String str = this.playlistId;
        return Integer.hashCode(this.auditStatus) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return k5c.h(this.auditStatus, "UgcPlaylistSubmitResp(playlistId=", this.playlistId, ", auditStatus=", ")");
    }

    public UgcPlaylistSubmitResp(@Nullable String str, int i2) {
        this.playlistId = str;
        this.auditStatus = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UgcPlaylistSubmitResp() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }
}
