package com.newleaf.app.android.victor.webReward;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006)"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/StarMobiAdsTaskParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "name", "rewardCoins", "tipsContent", "groupId", "channelId", TJKeyValueStorageKt.KEY, "timezone", "starMobiUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getRewardCoins", "getTipsContent", "getGroupId", "getChannelId", "getKey", "getTimezone", "getStarMobiUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StarMobiAdsTaskParams extends BaseBean {

    @SerializedName("channel_id")
    @Nullable
    private final String channelId;

    @SerializedName("group_id")
    @Nullable
    private final String groupId;

    @SerializedName("h5_ad_id")
    @Nullable
    private final String id;

    @Nullable
    private final String key;

    @Nullable
    private final String name;

    @SerializedName("reward_value")
    @Nullable
    private final String rewardCoins;

    @SerializedName("url")
    @Nullable
    private final String starMobiUrl;

    @SerializedName("time_zone")
    @Nullable
    private final String timezone;

    @Nullable
    private final String tipsContent;

    public StarMobiAdsTaskParams(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this.id = str;
        this.name = str2;
        this.rewardCoins = str3;
        this.tipsContent = str4;
        this.groupId = str5;
        this.channelId = str6;
        this.key = str7;
        this.timezone = str8;
        this.starMobiUrl = str9;
    }

    public static /* synthetic */ StarMobiAdsTaskParams copy$default(StarMobiAdsTaskParams starMobiAdsTaskParams, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = starMobiAdsTaskParams.id;
        }
        if ((i2 & 2) != 0) {
            str2 = starMobiAdsTaskParams.name;
        }
        if ((i2 & 4) != 0) {
            str3 = starMobiAdsTaskParams.rewardCoins;
        }
        if ((i2 & 8) != 0) {
            str4 = starMobiAdsTaskParams.tipsContent;
        }
        if ((i2 & 16) != 0) {
            str5 = starMobiAdsTaskParams.groupId;
        }
        if ((i2 & 32) != 0) {
            str6 = starMobiAdsTaskParams.channelId;
        }
        if ((i2 & 64) != 0) {
            str7 = starMobiAdsTaskParams.key;
        }
        if ((i2 & 128) != 0) {
            str8 = starMobiAdsTaskParams.timezone;
        }
        if ((i2 & 256) != 0) {
            str9 = starMobiAdsTaskParams.starMobiUrl;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return starMobiAdsTaskParams.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRewardCoins() {
        return this.rewardCoins;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTipsContent() {
        return this.tipsContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTimezone() {
        return this.timezone;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStarMobiUrl() {
        return this.starMobiUrl;
    }

    @NotNull
    public final StarMobiAdsTaskParams copy(@Nullable String id, @Nullable String name, @Nullable String rewardCoins, @Nullable String tipsContent, @Nullable String groupId, @Nullable String channelId, @Nullable String key, @Nullable String timezone, @Nullable String starMobiUrl) {
        return new StarMobiAdsTaskParams(id, name, rewardCoins, tipsContent, groupId, channelId, key, timezone, starMobiUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StarMobiAdsTaskParams)) {
            return false;
        }
        StarMobiAdsTaskParams starMobiAdsTaskParams = (StarMobiAdsTaskParams) other;
        return Intrinsics.b(this.id, starMobiAdsTaskParams.id) && Intrinsics.b(this.name, starMobiAdsTaskParams.name) && Intrinsics.b(this.rewardCoins, starMobiAdsTaskParams.rewardCoins) && Intrinsics.b(this.tipsContent, starMobiAdsTaskParams.tipsContent) && Intrinsics.b(this.groupId, starMobiAdsTaskParams.groupId) && Intrinsics.b(this.channelId, starMobiAdsTaskParams.channelId) && Intrinsics.b(this.key, starMobiAdsTaskParams.key) && Intrinsics.b(this.timezone, starMobiAdsTaskParams.timezone) && Intrinsics.b(this.starMobiUrl, starMobiAdsTaskParams.starMobiUrl);
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final String getGroupId() {
        return this.groupId;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getRewardCoins() {
        return this.rewardCoins;
    }

    @Nullable
    public final String getStarMobiUrl() {
        return this.starMobiUrl;
    }

    @Nullable
    public final String getTimezone() {
        return this.timezone;
    }

    @Nullable
    public final String getTipsContent() {
        return this.tipsContent;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rewardCoins;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tipsContent;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.channelId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.key;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.timezone;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.starMobiUrl;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.rewardCoins;
        String str4 = this.tipsContent;
        String str5 = this.groupId;
        String str6 = this.channelId;
        String str7 = this.key;
        String str8 = this.timezone;
        String str9 = this.starMobiUrl;
        StringBuilder sbO = dv9.o("StarMobiAdsTaskParams(id=", str, ", name=", str2, ", rewardCoins=");
        dv9.x(sbO, str3, ", tipsContent=", str4, ", groupId=");
        dv9.x(sbO, str5, ", channelId=", str6, ", key=");
        dv9.x(sbO, str7, ", timezone=", str8, ", starMobiUrl=");
        return dv9.l(sbO, str9, ")");
    }
}
