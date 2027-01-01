package io.adjoe.sdk.custom;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.qub;
import io.adjoe.core.net.ff;
import io.adjoe.core.net.l6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0004HÀ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019Jb\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0010J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010\u0019¨\u00067"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig;", "", "", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "", "isEnabled", "", "exchangeRate", "maxLimitPerCampaignUSD", "maxLimitPerCampaignCoins", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "completedRewards", "pendingRewards", "<init>", "(Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;)V", "component1", "()Ljava/lang/String;", "component2$playtime_productionRelease", "()Z", "component2", "component3", "()Ljava/lang/Float;", "component4", "component5", "component6", "()Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "component7", "copy", "(Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;)Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getDescription", "b", "Z", "isEnabled$playtime_productionRelease", "c", "Ljava/lang/Float;", "getExchangeRate", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMaxLimitPerCampaignUSD", "e", "getMaxLimitPerCampaignCoins", "f", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseReward;", "getCompletedRewards", "g", "getPendingRewards", "Companion", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeInAppPurchaseRewardConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Float exchangeRate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Float maxLimitPerCampaignUSD;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Float maxLimitPerCampaignCoins;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PlaytimeInAppPurchaseReward completedRewards;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final PlaytimeInAppPurchaseReward pendingRewards;

    public PlaytimeInAppPurchaseRewardConfig(@Nullable String str, boolean z, @Nullable Float f, @Nullable Float f2, @Nullable Float f3, @Nullable PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward, @Nullable PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward2) {
        this.description = str;
        this.isEnabled = z;
        this.exchangeRate = f;
        this.maxLimitPerCampaignUSD = f2;
        this.maxLimitPerCampaignCoins = f3;
        this.completedRewards = playtimeInAppPurchaseReward;
        this.pendingRewards = playtimeInAppPurchaseReward2;
    }

    public static PlaytimeInAppPurchaseRewardConfig copy$default(PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig, String str, boolean z, Float f, Float f2, Float f3, PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward, PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = playtimeInAppPurchaseRewardConfig.description;
        }
        if ((i2 & 2) != 0) {
            z = playtimeInAppPurchaseRewardConfig.isEnabled;
        }
        if ((i2 & 4) != 0) {
            f = playtimeInAppPurchaseRewardConfig.exchangeRate;
        }
        if ((i2 & 8) != 0) {
            f2 = playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignUSD;
        }
        if ((i2 & 16) != 0) {
            f3 = playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignCoins;
        }
        if ((i2 & 32) != 0) {
            playtimeInAppPurchaseReward = playtimeInAppPurchaseRewardConfig.completedRewards;
        }
        if ((i2 & 64) != 0) {
            playtimeInAppPurchaseReward2 = playtimeInAppPurchaseRewardConfig.pendingRewards;
        }
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward3 = playtimeInAppPurchaseReward2;
        playtimeInAppPurchaseRewardConfig.getClass();
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward4 = playtimeInAppPurchaseReward;
        Float f4 = f3;
        Float f5 = f;
        return new PlaytimeInAppPurchaseRewardConfig(str, z, f5, f2, f4, playtimeInAppPurchaseReward4, playtimeInAppPurchaseReward3);
    }

    @Nullable
    public static final PlaytimeInAppPurchaseRewardConfig fromJson(@Nullable JSONObject jSONObject) {
        return INSTANCE.fromJson(jSONObject);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2$playtime_productionRelease, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getExchangeRate() {
        return this.exchangeRate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getMaxLimitPerCampaignUSD() {
        return this.maxLimitPerCampaignUSD;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getMaxLimitPerCampaignCoins() {
        return this.maxLimitPerCampaignCoins;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PlaytimeInAppPurchaseReward getCompletedRewards() {
        return this.completedRewards;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PlaytimeInAppPurchaseReward getPendingRewards() {
        return this.pendingRewards;
    }

    @NotNull
    public final PlaytimeInAppPurchaseRewardConfig copy(@Nullable String description, boolean isEnabled, @Nullable Float exchangeRate, @Nullable Float maxLimitPerCampaignUSD, @Nullable Float maxLimitPerCampaignCoins, @Nullable PlaytimeInAppPurchaseReward completedRewards, @Nullable PlaytimeInAppPurchaseReward pendingRewards) {
        return new PlaytimeInAppPurchaseRewardConfig(description, isEnabled, exchangeRate, maxLimitPerCampaignUSD, maxLimitPerCampaignCoins, completedRewards, pendingRewards);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeInAppPurchaseRewardConfig)) {
            return false;
        }
        PlaytimeInAppPurchaseRewardConfig playtimeInAppPurchaseRewardConfig = (PlaytimeInAppPurchaseRewardConfig) other;
        return Intrinsics.b(this.description, playtimeInAppPurchaseRewardConfig.description) && this.isEnabled == playtimeInAppPurchaseRewardConfig.isEnabled && Intrinsics.b(this.exchangeRate, playtimeInAppPurchaseRewardConfig.exchangeRate) && Intrinsics.b(this.maxLimitPerCampaignUSD, playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignUSD) && Intrinsics.b(this.maxLimitPerCampaignCoins, playtimeInAppPurchaseRewardConfig.maxLimitPerCampaignCoins) && Intrinsics.b(this.completedRewards, playtimeInAppPurchaseRewardConfig.completedRewards) && Intrinsics.b(this.pendingRewards, playtimeInAppPurchaseRewardConfig.pendingRewards);
    }

    @Nullable
    public final PlaytimeInAppPurchaseReward getCompletedRewards() {
        return this.completedRewards;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Float getExchangeRate() {
        return this.exchangeRate;
    }

    @Nullable
    public final Float getMaxLimitPerCampaignCoins() {
        return this.maxLimitPerCampaignCoins;
    }

    @Nullable
    public final Float getMaxLimitPerCampaignUSD() {
        return this.maxLimitPerCampaignUSD;
    }

    @Nullable
    public final PlaytimeInAppPurchaseReward getPendingRewards() {
        return this.pendingRewards;
    }

    public final int hashCode() {
        String str = this.description;
        int iA = qub.a((str == null ? 0 : str.hashCode()) * 31, 31, this.isEnabled);
        Float f = this.exchangeRate;
        int iHashCode = (iA + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.maxLimitPerCampaignUSD;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.maxLimitPerCampaignCoins;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward = this.completedRewards;
        int iHashCode4 = (iHashCode3 + (playtimeInAppPurchaseReward == null ? 0 : playtimeInAppPurchaseReward.hashCode())) * 31;
        PlaytimeInAppPurchaseReward playtimeInAppPurchaseReward2 = this.pendingRewards;
        return iHashCode4 + (playtimeInAppPurchaseReward2 != null ? playtimeInAppPurchaseReward2.hashCode() : 0);
    }

    public final boolean isEnabled$playtime_productionRelease() {
        return this.isEnabled;
    }

    @NotNull
    public final String toString() {
        return "PlaytimeInAppPurchaseRewardConfig(description=" + this.description + ", isEnabled=" + this.isEnabled + ", exchangeRate=" + this.exchangeRate + ", maxLimitPerCampaignUSD=" + this.maxLimitPerCampaignUSD + ", maxLimitPerCampaignCoins=" + this.maxLimitPerCampaignCoins + ", completedRewards=" + this.completedRewards + ", pendingRewards=" + this.pendingRewards + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig$Companion;", "", "()V", "fromJson", "Lio/adjoe/sdk/custom/PlaytimeInAppPurchaseRewardConfig;", "json", "Lorg/json/JSONObject;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final PlaytimeInAppPurchaseRewardConfig fromJson(@Nullable JSONObject json) {
            Float fValueOf = null;
            if (json == null) {
                return null;
            }
            Float fA = l6.a(json, "MaxLimitPerCampaignCoins");
            Float fA2 = l6.a(json, "ExchangeRate");
            Float fA3 = l6.a(json, "MaxLimitPerCampaignUSD");
            if (fA == null && fA3 != null && fA2 != null) {
                fValueOf = Float.valueOf(fA2.floatValue() * fA3.floatValue());
            }
            boolean zOptBoolean = json.optBoolean("IsEnabled", false);
            Float f = fA == null ? fValueOf : fA;
            String strA = ff.a(json.optString("Description"));
            PlaytimeInAppPurchaseReward.Companion companion = PlaytimeInAppPurchaseReward.INSTANCE;
            return new PlaytimeInAppPurchaseRewardConfig(strA, zOptBoolean, fA2, fA3, f, companion.fromJson(json.optJSONObject("CompletedRewards")), companion.fromJson(json.optJSONObject("PendingRewards")));
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
