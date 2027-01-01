package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/RewardWebFloatingInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "h5Id", "", TJAdUnitConstants.String.WIDTH, "", TJAdUnitConstants.String.HEIGHT, "url", "closeLimit", "showClose", "version", "<init>", "(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;)V", "getH5Id", "()Ljava/lang/String;", "getWidth", "()I", "getHeight", "getUrl", "getCloseLimit", "getShowClose", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardWebFloatingInfo extends BaseBean {

    @SerializedName("max_close_count")
    private final int closeLimit;

    @SerializedName("activity_id")
    @NotNull
    private final String h5Id;

    @SerializedName("float_height")
    private final int height;

    @SerializedName("show_close")
    private final int showClose;

    @SerializedName("float_url")
    @NotNull
    private final String url;

    @NotNull
    private final String version;

    @SerializedName("float_width")
    private final int width;

    public RewardWebFloatingInfo(@NotNull String str, int i2, int i3, @NotNull String str2, int i4, int i5, @NotNull String str3) {
        qub.D(str, str2, str3);
        this.h5Id = str;
        this.width = i2;
        this.height = i3;
        this.url = str2;
        this.closeLimit = i4;
        this.showClose = i5;
        this.version = str3;
    }

    public static /* synthetic */ RewardWebFloatingInfo copy$default(RewardWebFloatingInfo rewardWebFloatingInfo, String str, int i2, int i3, String str2, int i4, int i5, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = rewardWebFloatingInfo.h5Id;
        }
        if ((i6 & 2) != 0) {
            i2 = rewardWebFloatingInfo.width;
        }
        if ((i6 & 4) != 0) {
            i3 = rewardWebFloatingInfo.height;
        }
        if ((i6 & 8) != 0) {
            str2 = rewardWebFloatingInfo.url;
        }
        if ((i6 & 16) != 0) {
            i4 = rewardWebFloatingInfo.closeLimit;
        }
        if ((i6 & 32) != 0) {
            i5 = rewardWebFloatingInfo.showClose;
        }
        if ((i6 & 64) != 0) {
            str3 = rewardWebFloatingInfo.version;
        }
        int i7 = i5;
        String str4 = str3;
        int i8 = i4;
        int i9 = i3;
        return rewardWebFloatingInfo.copy(str, i2, i9, str2, i8, i7, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getH5Id() {
        return this.h5Id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCloseLimit() {
        return this.closeLimit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getShowClose() {
        return this.showClose;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final RewardWebFloatingInfo copy(@NotNull String h5Id, int width, int height, @NotNull String url, int closeLimit, int showClose, @NotNull String version) {
        h5Id.getClass();
        url.getClass();
        version.getClass();
        return new RewardWebFloatingInfo(h5Id, width, height, url, closeLimit, showClose, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardWebFloatingInfo)) {
            return false;
        }
        RewardWebFloatingInfo rewardWebFloatingInfo = (RewardWebFloatingInfo) other;
        return Intrinsics.b(this.h5Id, rewardWebFloatingInfo.h5Id) && this.width == rewardWebFloatingInfo.width && this.height == rewardWebFloatingInfo.height && Intrinsics.b(this.url, rewardWebFloatingInfo.url) && this.closeLimit == rewardWebFloatingInfo.closeLimit && this.showClose == rewardWebFloatingInfo.showClose && Intrinsics.b(this.version, rewardWebFloatingInfo.version);
    }

    public final int getCloseLimit() {
        return this.closeLimit;
    }

    @NotNull
    public final String getH5Id() {
        return this.h5Id;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getShowClose() {
        return this.showClose;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return this.version.hashCode() + ij6.d(this.showClose, ij6.d(this.closeLimit, y02.d(ij6.d(this.height, ij6.d(this.width, this.h5Id.hashCode() * 31, 31), 31), 31, this.url), 31), 31);
    }

    @NotNull
    public String toString() {
        String str = this.h5Id;
        int i2 = this.width;
        int i3 = this.height;
        String str2 = this.url;
        int i4 = this.closeLimit;
        int i5 = this.showClose;
        String str3 = this.version;
        StringBuilder sbL = v10.l(i2, "RewardWebFloatingInfo(h5Id=", str, ", width=", ", height=");
        y02.p(i3, ", url=", str2, ", closeLimit=", sbL);
        dv9.r(i4, i5, ", showClose=", ", version=", sbL);
        return dv9.l(sbL, str3, ")");
    }
}
