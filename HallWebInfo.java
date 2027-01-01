package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/HallWebInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "jumpType", "", "jumpUrl", "", "app_page", "vote_id", "<init>", "(ILjava/lang/String;ILjava/lang/String;)V", "getJumpType", "()I", "getJumpUrl", "()Ljava/lang/String;", "getApp_page", "getVote_id", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HallWebInfo extends BaseBean {
    private final int app_page;

    @SerializedName("jump_type")
    private final int jumpType;

    @SerializedName("jump_url")
    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String vote_id;

    public HallWebInfo(int i2, @Nullable String str, int i3, @Nullable String str2) {
        this.jumpType = i2;
        this.jumpUrl = str;
        this.app_page = i3;
        this.vote_id = str2;
    }

    public static /* synthetic */ HallWebInfo copy$default(HallWebInfo hallWebInfo, int i2, String str, int i3, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = hallWebInfo.jumpType;
        }
        if ((i4 & 2) != 0) {
            str = hallWebInfo.jumpUrl;
        }
        if ((i4 & 4) != 0) {
            i3 = hallWebInfo.app_page;
        }
        if ((i4 & 8) != 0) {
            str2 = hallWebInfo.vote_id;
        }
        return hallWebInfo.copy(i2, str, i3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getApp_page() {
        return this.app_page;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @NotNull
    public final HallWebInfo copy(int jumpType, @Nullable String jumpUrl, int app_page, @Nullable String vote_id) {
        return new HallWebInfo(jumpType, jumpUrl, app_page, vote_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HallWebInfo)) {
            return false;
        }
        HallWebInfo hallWebInfo = (HallWebInfo) other;
        return this.jumpType == hallWebInfo.jumpType && Intrinsics.b(this.jumpUrl, hallWebInfo.jumpUrl) && this.app_page == hallWebInfo.app_page && Intrinsics.b(this.vote_id, hallWebInfo.vote_id);
    }

    public final int getApp_page() {
        return this.app_page;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.jumpType) * 31;
        String str = this.jumpUrl;
        int iD = ij6.d(this.app_page, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.vote_id;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.jumpType;
        String str = this.jumpUrl;
        int i3 = this.app_page;
        String str2 = this.vote_id;
        StringBuilder sbN = dv9.n(i2, "HallWebInfo(jumpType=", ", jumpUrl=", str, ", app_page=");
        sbN.append(i3);
        sbN.append(", vote_id=");
        sbN.append(str2);
        sbN.append(")");
        return sbN.toString();
    }
}
