package com.newleaf.app.android.victor.rewards.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/H5AdsTask;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "h5_ad_id", "", NotificationCompat.CATEGORY_STATUS, "", "groupId", "channelId", TJKeyValueStorageKt.KEY, "rewardType", "rewardValue", "url", "time_zone", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getH5_ad_id", "()Ljava/lang/String;", "getStatus", "()I", "getGroupId", "getChannelId", "getKey", "getRewardType", "getRewardValue", "getUrl", "getTime_zone", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class H5AdsTask extends BaseBean {

    @SerializedName("channel_id")
    @Nullable
    private final String channelId;

    @SerializedName("group_id")
    @Nullable
    private final String groupId;

    @NotNull
    private final String h5_ad_id;

    @Nullable
    private final String key;

    @SerializedName("reward_type")
    private final int rewardType;

    @SerializedName("reward_value")
    private final int rewardValue;
    private final int status;

    @NotNull
    private final String time_zone;

    @NotNull
    private final String url;

    public H5AdsTask(@NotNull String str, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i3, int i4, @NotNull String str5, @NotNull String str6) {
        qub.D(str, str5, str6);
        this.h5_ad_id = str;
        this.status = i2;
        this.groupId = str2;
        this.channelId = str3;
        this.key = str4;
        this.rewardType = i3;
        this.rewardValue = i4;
        this.url = str5;
        this.time_zone = str6;
    }

    public static /* synthetic */ H5AdsTask copy$default(H5AdsTask h5AdsTask, String str, int i2, String str2, String str3, String str4, int i3, int i4, String str5, String str6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = h5AdsTask.h5_ad_id;
        }
        if ((i5 & 2) != 0) {
            i2 = h5AdsTask.status;
        }
        if ((i5 & 4) != 0) {
            str2 = h5AdsTask.groupId;
        }
        if ((i5 & 8) != 0) {
            str3 = h5AdsTask.channelId;
        }
        if ((i5 & 16) != 0) {
            str4 = h5AdsTask.key;
        }
        if ((i5 & 32) != 0) {
            i3 = h5AdsTask.rewardType;
        }
        if ((i5 & 64) != 0) {
            i4 = h5AdsTask.rewardValue;
        }
        if ((i5 & 128) != 0) {
            str5 = h5AdsTask.url;
        }
        if ((i5 & 256) != 0) {
            str6 = h5AdsTask.time_zone;
        }
        String str7 = str5;
        String str8 = str6;
        int i6 = i3;
        int i7 = i4;
        String str9 = str4;
        String str10 = str2;
        return h5AdsTask.copy(str, i2, str10, str3, str9, i6, i7, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getH5_ad_id() {
        return this.h5_ad_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRewardType() {
        return this.rewardType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRewardValue() {
        return this.rewardValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTime_zone() {
        return this.time_zone;
    }

    @NotNull
    public final H5AdsTask copy(@NotNull String h5_ad_id, int status, @Nullable String groupId, @Nullable String channelId, @Nullable String key, int rewardType, int rewardValue, @NotNull String url, @NotNull String time_zone) {
        h5_ad_id.getClass();
        url.getClass();
        time_zone.getClass();
        return new H5AdsTask(h5_ad_id, status, groupId, channelId, key, rewardType, rewardValue, url, time_zone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5AdsTask)) {
            return false;
        }
        H5AdsTask h5AdsTask = (H5AdsTask) other;
        return Intrinsics.b(this.h5_ad_id, h5AdsTask.h5_ad_id) && this.status == h5AdsTask.status && Intrinsics.b(this.groupId, h5AdsTask.groupId) && Intrinsics.b(this.channelId, h5AdsTask.channelId) && Intrinsics.b(this.key, h5AdsTask.key) && this.rewardType == h5AdsTask.rewardType && this.rewardValue == h5AdsTask.rewardValue && Intrinsics.b(this.url, h5AdsTask.url) && Intrinsics.b(this.time_zone, h5AdsTask.time_zone);
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final String getGroupId() {
        return this.groupId;
    }

    @NotNull
    public final String getH5_ad_id() {
        return this.h5_ad_id;
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    public final int getRewardType() {
        return this.rewardType;
    }

    public final int getRewardValue() {
        return this.rewardValue;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getTime_zone() {
        return this.time_zone;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iD = ij6.d(this.status, this.h5_ad_id.hashCode() * 31, 31);
        String str = this.groupId;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.channelId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.key;
        return this.time_zone.hashCode() + y02.d(ij6.d(this.rewardValue, ij6.d(this.rewardType, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31), 31), 31, this.url);
    }

    @NotNull
    public String toString() {
        String str = this.h5_ad_id;
        int i2 = this.status;
        String str2 = this.groupId;
        String str3 = this.channelId;
        String str4 = this.key;
        int i3 = this.rewardType;
        int i4 = this.rewardValue;
        String str5 = this.url;
        String str6 = this.time_zone;
        StringBuilder sbL = v10.l(i2, "H5AdsTask(h5_ad_id=", str, ", status=", ", groupId=");
        dv9.x(sbL, str2, ", channelId=", str3, ", key=");
        yz0.l(i3, str4, ", rewardType=", ", rewardValue=", sbL);
        y02.p(i4, ", url=", str5, ", time_zone=", sbL);
        return dv9.l(sbL, str6, ")");
    }
}
