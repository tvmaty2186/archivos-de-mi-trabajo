package io.adjoe.sdk.custom;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.js1;
import io.adjoe.sdk.internal.o;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010!\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0017\u0010$\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\u000eR\u0017\u0010(\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\bR\u0017\u0010+\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b*\u0010\u001aR\u0017\u0010.\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010\u001aR\u0017\u00101\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b/\u0010\u0018\u001a\u0004\b0\u0010\u001aR\u0017\u00105\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u00108\u001a\u0002028\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0017\u0010;\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u0010\u0010\u001a\u0004\b:\u0010\u000eR\u0017\u0010>\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010\u0010\u001a\u0004\b=\u0010\u000e¨\u0006?"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeAdvancePlusEvent;", "", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "", "getTimedCoinsDurationInMillis", "()J", "", "installedAt", "calculateBoosterExpiresAt", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getName", "name", "b", "getDescription", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "", "c", "I", "getCoins", "()I", "coins", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCoinsWithoutPromotion", "coinsWithoutPromotion", "e", "getType", "type", "f", "getRewardedAt", "rewardedAt", "g", "J", "getTimedCoinsDuration", "timedCoinsDuration", "h", "getTimedCoins", "timedCoins", "i", "getRewardsCount", "rewardsCount", "j", "getCompletedRewards", "completedRewards", "", CampaignEx.JSON_KEY_AD_K, "Z", "isRewardedForPromotion", "()Z", "l", "isTimed", "m", "getProcessAt", "processAt", "n", "getReceivedAt", "receivedAt", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeAdvancePlusEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int coins;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int coinsWithoutPromotion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String rewardedAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long timedCoinsDuration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int timedCoins;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int rewardsCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int completedRewards;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean isRewardedForPromotion;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final boolean isTimed;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String processAt;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final String receivedAt;

    public PlaytimeAdvancePlusEvent(@NotNull JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        String string = jSONObject.getString("Name");
        string.getClass();
        this.name = string;
        String string2 = jSONObject.getString("Description");
        string2.getClass();
        this.description = string2;
        int i2 = jSONObject.getInt("Coins");
        this.coins = i2;
        this.coinsWithoutPromotion = jSONObject.optInt("CoinsWithoutPromotion", i2);
        this.type = jSONObject.optInt("Type");
        String strOptString = jSONObject.optString("RewardedAt");
        strOptString.getClass();
        this.rewardedAt = strOptString;
        this.timedCoinsDuration = jSONObject.optLong("TimedCoinsDuration");
        this.timedCoins = jSONObject.optInt("TimedCoins");
        this.rewardsCount = jSONObject.optInt("RewardsCount");
        this.completedRewards = jSONObject.optInt("CompletedRewards");
        this.isRewardedForPromotion = jSONObject.optBoolean("IsRewardedForPromotion");
        this.isTimed = jSONObject.optBoolean("IsTimed");
        String strOptString2 = jSONObject.optString("ProcessAt");
        strOptString2.getClass();
        this.processAt = strOptString2;
        String strOptString3 = jSONObject.optString("ReceivedAt");
        strOptString3.getClass();
        this.receivedAt = strOptString3;
    }

    @Nullable
    public final String calculateBoosterExpiresAt(@Nullable String installedAt) {
        Date dateG;
        if (installedAt == null || (dateG = o.g(installedAt)) == null || this.timedCoinsDuration == 0) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateG);
        calendar.add(12, (int) this.timedCoinsDuration);
        return o.a(calendar.getTime());
    }

    public final int getCoins() {
        return this.coins;
    }

    public final int getCoinsWithoutPromotion() {
        return this.coinsWithoutPromotion;
    }

    public final int getCompletedRewards() {
        return this.completedRewards;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getProcessAt() {
        return this.processAt;
    }

    @NotNull
    public final String getReceivedAt() {
        return this.receivedAt;
    }

    @NotNull
    public final String getRewardedAt() {
        return this.rewardedAt;
    }

    public final int getRewardsCount() {
        return this.rewardsCount;
    }

    public final int getTimedCoins() {
        return this.timedCoins;
    }

    public final long getTimedCoinsDuration() {
        return this.timedCoinsDuration;
    }

    public final long getTimedCoinsDurationInMillis() {
        return this.timedCoinsDuration * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
    }

    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isRewardedForPromotion, reason: from getter */
    public final boolean getIsRewardedForPromotion() {
        return this.isRewardedForPromotion;
    }

    /* JADX INFO: renamed from: isTimed, reason: from getter */
    public final boolean getIsTimed() {
        return this.isTimed;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeAdvancePlusEvent{name='");
        sb.append(this.name);
        sb.append("', description='");
        sb.append(this.description);
        sb.append("', coins=");
        sb.append(this.coins);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", rewardedAt='");
        sb.append(this.rewardedAt);
        sb.append("', timedCoinsDuration='");
        sb.append(this.timedCoinsDuration);
        sb.append("', timedCoins='");
        sb.append(this.timedCoins);
        sb.append("'rewardsCount='");
        sb.append(this.rewardsCount);
        sb.append("', completedRewards='");
        sb.append(this.completedRewards);
        sb.append("', isRewardedForPromotion='");
        sb.append(this.isRewardedForPromotion);
        sb.append("', isTimed='");
        sb.append(this.isTimed);
        sb.append("', processAt='");
        sb.append(this.processAt);
        sb.append("', receivedAt='");
        sb.append(this.receivedAt);
        sb.append("', coinsWithoutPromotion='");
        return js1.k(sb, "'}", this.coinsWithoutPromotion);
    }
}
