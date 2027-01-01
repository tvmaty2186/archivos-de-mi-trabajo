package io.adjoe.sdk;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.logger.JoeLogger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0007J\u0017\u0010 \u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010%\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010$R(\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010%\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010$R(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010%\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010%\u001a\u0004\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R$\u00106\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010'\u001a\u0004\b4\u0010$\"\u0004\b5\u0010\"R(\u0010\u001e\u001a\u0004\u0018\u00010\u00042\b\u0010%\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b8\u0010$¨\u00069"}, d2 = {"Lio/adjoe/sdk/PlaytimeOptions;", "", "<init>", "()V", "", "userId", "setUserId", "(Ljava/lang/String;)Lio/adjoe/sdk/PlaytimeOptions;", "Lio/adjoe/sdk/PlaytimeUserProfile;", "userProfile", "setUserProfile", "(Lio/adjoe/sdk/PlaytimeUserProfile;)Lio/adjoe/sdk/PlaytimeOptions;", "Lio/adjoe/sdk/Playtime$CampaignType;", "campaignType", "setCampaignType", "(Lio/adjoe/sdk/Playtime$CampaignType;)Lio/adjoe/sdk/PlaytimeOptions;", "applicationProcessName", "setApplicationProcessName", "Lio/adjoe/sdk/PlaytimeParams;", "getParams", "()Lio/adjoe/sdk/PlaytimeParams;", TJAdUnitConstants.String.BEACON_PARAMS, "setParams", "(Lio/adjoe/sdk/PlaytimeParams;)Lio/adjoe/sdk/PlaytimeOptions;", "Lio/adjoe/sdk/PlaytimeExtensions;", "getExtensions", "()Lio/adjoe/sdk/PlaytimeExtensions;", "extensions", "setExtensions", "(Lio/adjoe/sdk/PlaytimeExtensions;)Lio/adjoe/sdk/PlaytimeOptions;", "sdkHash", "setSDKHash", "w", "", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "<set-?>", "a", "Ljava/lang/String;", "getUserId", "b", "getApplicationProcessName", "c", "Lio/adjoe/sdk/Playtime$CampaignType;", "getCampaignType", "()Lio/adjoe/sdk/Playtime$CampaignType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/adjoe/sdk/PlaytimeUserProfile;", "getUserProfile", "()Lio/adjoe/sdk/PlaytimeUserProfile;", "g", "getWrapper", "setWrapper", "wrapper", "h", "getSdkHash", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeOptions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String applicationProcessName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Playtime.CampaignType campaignType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlaytimeUserProfile userProfile;
    public PlaytimeParams e;
    public PlaytimeExtensions f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String wrapper = "java";

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public String sdkHash;

    @Nullable
    public final String getApplicationProcessName() {
        return this.applicationProcessName;
    }

    @Nullable
    public final Playtime.CampaignType getCampaignType() {
        return this.campaignType;
    }

    @NotNull
    public final PlaytimeExtensions getExtensions() {
        PlaytimeExtensions playtimeExtensions = this.f;
        if (playtimeExtensions != null) {
            return playtimeExtensions;
        }
        PlaytimeExtensions.INSTANCE.getClass();
        return PlaytimeExtensions.f;
    }

    @NotNull
    public final PlaytimeParams getParams() {
        PlaytimeParams playtimeParams = this.e;
        return playtimeParams == null ? PlaytimeParams.EMPTY : playtimeParams;
    }

    @Nullable
    public final String getSdkHash() {
        return this.sdkHash;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    public final PlaytimeUserProfile getUserProfile() {
        return this.userProfile;
    }

    @Nullable
    public final String getWrapper() {
        return this.wrapper;
    }

    @NotNull
    public final PlaytimeOptions setApplicationProcessName(@Nullable String applicationProcessName) {
        this.applicationProcessName = applicationProcessName;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setCampaignType(@NotNull Playtime.CampaignType campaignType) {
        campaignType.getClass();
        this.campaignType = campaignType;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setExtensions(@NotNull PlaytimeExtensions extensions) {
        extensions.getClass();
        this.f = extensions;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setParams(@Nullable PlaytimeParams params) {
        this.e = params;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setSDKHash(@NotNull String sdkHash) {
        sdkHash.getClass();
        this.sdkHash = sdkHash;
        return this;
    }

    @NotNull
    public final PlaytimeOptions setUserId(@Nullable String userId) {
        if (userId != null && userId.length() != 0) {
            this.userId = userId;
            return this;
        }
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Please make sure, user id is not an empty string in Adjoe.Options.setUserId.");
        logInfo.withTag(f7.a);
        logInfo.log();
        return this;
    }

    @NotNull
    public final PlaytimeOptions setUserProfile(@Nullable PlaytimeUserProfile userProfile) {
        this.userProfile = userProfile;
        return this;
    }

    public final void setWrapper(@Nullable String str) {
        this.wrapper = str;
    }

    @NotNull
    public final String toString() {
        return "PlaytimeOptions(userId=" + this.userId + ", userProfile=" + this.userProfile + ", params=" + this.e + ", extensions=" + this.f + ')';
    }

    public final void w(@Nullable String w) {
        this.wrapper = w;
    }
}
