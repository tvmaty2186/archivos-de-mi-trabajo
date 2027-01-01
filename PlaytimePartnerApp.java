package io.adjoe.sdk.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.qub;
import io.adjoe.core.net.Cif;
import io.adjoe.core.net.bd;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.fe;
import io.adjoe.core.net.g7;
import io.adjoe.core.net.gd;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.td;
import io.adjoe.core.net.x4;
import io.adjoe.core.net.z3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.AppDetails;
import io.adjoe.sdk.custom.CampaignEngagementType;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusConfig;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusEvent;
import io.adjoe.sdk.custom.PlaytimeCPAConfig;
import io.adjoe.sdk.custom.PlaytimeInAppPurchaseRewardConfig;
import io.adjoe.sdk.custom.PlaytimeStreakInfo;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class PlaytimePartnerApp extends g {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ClickListener {
        void onAlreadyClicking();

        void onError(@Nullable Exception exc);

        void onFinished();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Promotion {
        public final String a;
        public final String b;

        public Promotion(@NonNull JSONObject jSONObject) {
            this.a = jSONObject.optString("Name");
            this.b = jSONObject.optString("Description");
        }

        public final String getDescription() {
            return this.b;
        }

        public final String getName() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class RewardLevel implements Comparable<RewardLevel> {
        public final int a;
        public final long b;
        public final long c;
        public final long d;
        public final String e;
        public final Date f;

        public RewardLevel(int i2, long j, long j2, long j3, String str, Date date) {
            this.a = i2;
            this.b = j;
            this.c = j2;
            this.d = j3;
            this.e = str;
            this.f = date;
        }

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull RewardLevel rewardLevel) {
            int i2 = this.a;
            int i3 = rewardLevel.a;
            LogTag logTag = o.a;
            if (i2 < i3) {
                return -1;
            }
            return i2 == i3 ? 0 : 1;
        }

        public final long getCoinsWithoutPromotion() {
            return this.d;
        }

        public final int getLevel() {
            return this.a;
        }

        public final Date getRewardedAt() {
            return this.f;
        }

        public final long getSeconds() {
            return this.b;
        }

        public final long getValue() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ViewListener {
        void onAlreadyViewing();

        void onError();

        void onFinished();
    }

    public PlaytimePartnerApp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Date date, Date date2, Date date3, Date date4, int i2, List list, x4 x4Var, Promotion promotion, boolean z, String str9, String str10, boolean z2, Date date5, double d, String str11, String str12, String str13, int i3, int i4, int i5, int i6, int i7, float f, String str14, boolean z3, AppDetails appDetails) {
        super(str, str2, str3, str4, str5, str6, str7, str8, date, date2, date3, date4, i2, list, x4Var, promotion, z, str9, str10, z2, date5, d, str11, str12, str13, i3, i4, i5, i6, i7, f, str14, z3, appDetails);
    }

    @SuppressLint({"SyntheticAccessor"})
    @Deprecated
    public final void executeClick(Context context, FrameLayout frameLayout, String str, String str2, ClickListener clickListener) {
        PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
        builder.uaNetwork = str;
        builder.uaChannel = str2;
        super.executeClick(context, frameLayout, new PlaytimeParams(builder), clickListener);
    }

    public final void executeEngagementClick(@NonNull Context context, ClickListener clickListener) {
        Context contextX = o.x(context);
        if (contextX == null) {
            Exception exc = new Exception(dv9.l(new StringBuilder("Could not execute engagement click for "), this.b, " because the context is null."));
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(exc.getMessage());
            logInfo.withTag(f7.a);
            logInfo.log();
            if (clickListener != null) {
                clickListener.onError(exc);
                return;
            }
            return;
        }
        if (!bd.a()) {
            Exception exc2 = new Exception(dv9.l(new StringBuilder("Could not execute engagement click for "), this.b, " because API was not called on the main process"));
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info(exc2.getMessage());
            logInfo2.withTag(f7.a);
            logInfo2.log();
            if (clickListener != null) {
                clickListener.onError(exc2);
                return;
            }
            return;
        }
        if (this.a + 1200000 < System.currentTimeMillis()) {
            Exception exc3 = new Exception(dv9.l(new StringBuilder("Could not execute engagement click for "), this.b, " because the campaign list is stale."));
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info(exc3.getMessage());
            logInfo3.withTag(f7.a);
            logInfo3.log();
            if (clickListener != null) {
                clickListener.onError(exc3);
                return;
            }
            return;
        }
        try {
            if (!this.E.getAndSet(true)) {
                if (!Cif.a(this.K)) {
                    PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
                    builder.uaNetwork = null;
                    builder.uaChannel = null;
                    a(contextX, new PlaytimeParams(builder), CampaignEngagementType.Engage.INSTANCE, clickListener);
                }
                this.E.set(false);
                return;
            }
            if (clickListener != null) {
                clickListener.onAlreadyClicking();
                return;
            }
            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Engagement click is still being executed");
            logInfo4.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
            logInfo4.withTag(f7.a);
            logInfo4.log();
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unexpected error");
            logWarn.withTag(g.b0);
            logWarn.withError(e);
            logWarn.log();
            Exception exc4 = new Exception(dv9.l(new StringBuilder("An error occurred while executing click for "), this.b, " (5)."));
            JoeLogger.Log logInfo5 = ((JoeLogger) lazy.getValue()).info(exc4.getMessage());
            logInfo5.withTag(f7.a);
            logInfo5.log();
            if (clickListener != null) {
                clickListener.onError(exc4);
            }
            this.E.set(false);
        }
    }

    public final void executeShowCampaignDetailClick(Context context, ClickListener clickListener) {
        PlaytimePartnerApp playtimePartnerApp;
        Context contextX = o.x(context);
        if (contextX == null) {
            Exception exc = new Exception(dv9.l(new StringBuilder("Could not show detail for "), this.b, " because the context is null."));
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(exc.getMessage());
            logInfo.withTag(f7.a);
            logInfo.log();
            if (clickListener != null) {
                clickListener.onError(exc);
                return;
            }
            return;
        }
        if (this.G.getAndSet(true)) {
            if (clickListener != null) {
                clickListener.onAlreadyClicking();
                return;
            }
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Showing detail is still being executed");
            logInfo2.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
            logInfo2.withTag(f7.a);
            logInfo2.log();
            return;
        }
        try {
            playtimePartnerApp = this;
            try {
                z3.b().a(contextX, playtimePartnerApp, CampaignEngagementType.Engage.INSTANCE, new r5(q5.ADVANCED), new c(this, clickListener));
            } catch (Exception unused) {
                clickListener.onError(null);
                playtimePartnerApp.G.set(false);
            }
        } catch (Exception unused2) {
            playtimePartnerApp = this;
        }
    }

    public final void executeView(@NonNull Context context, boolean z, ViewListener viewListener) {
        if (z) {
            this.D.set(false);
            this.F.set(false);
        }
        super.executeView(context.getApplicationContext(), null, new PlaytimeParams(new PlaytimeParams.Builder()), viewListener);
    }

    public final int getAdvanceDailyLimit() {
        return this.O;
    }

    public final String getAdvancePlusActionDescription() {
        return this.S;
    }

    public final int getAdvancePlusCoins() {
        return this.Q;
    }

    @Nullable
    public final PlaytimeAdvancePlusConfig getAdvancePlusConfig() {
        return this.T;
    }

    public final String getAdvancePlusRewardedAction() {
        return this.R;
    }

    public final int getAdvanceRewardCoins() {
        return this.y;
    }

    public final int getAdvanceTotalLimit() {
        return this.P;
    }

    @Nullable
    public final String getAppCategory() {
        return this.u;
    }

    @Nullable
    public final AppDetails getAppDetails() {
        return this.C;
    }

    @Nullable
    public final PlaytimeCPAConfig getCPAConfig() {
        x4 x4Var = this.n;
        if (x4Var != null) {
            return x4Var.d;
        }
        return null;
    }

    public final String getCampaignType() {
        return this.M;
    }

    public final String getCampaignUUID() {
        return this.c;
    }

    @Nullable
    public final String getClickRedirectWebURL() {
        return this.x;
    }

    public final int getCoinStreakMaxCoinAmount() {
        return this.V;
    }

    public final int getCoinsCollected() {
        return this.z;
    }

    public final Date getCreatedAt() {
        return this.s;
    }

    public final String getDescription() {
        return this.e;
    }

    public final PlaytimePromoEvent getEvent() {
        return this.N;
    }

    @Nullable
    public final Date getExpiresAt() {
        return this.l;
    }

    public final String getIconURL() {
        return this.f;
    }

    @Nullable
    public final PlaytimeInAppPurchaseRewardConfig getInAppPurchaseRewardConfig() {
        x4 x4Var = this.n;
        if (x4Var != null) {
            return x4Var.b;
        }
        return null;
    }

    @Nullable
    public final Date getInstallDate() {
        return this.f3099i;
    }

    public final String getLandscapeImageURL() {
        return this.g;
    }

    public final double getMultiplier() {
        return this.t;
    }

    public final String getName() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040 A[Catch: Exception -> 0x004d, TRY_LEAVE, TryCatch #0 {Exception -> 0x004d, blocks: (B:3:0x0001, B:7:0x000c, B:17:0x0034, B:18:0x003a, B:20:0x0040, B:10:0x0013, B:13:0x0021, B:16:0x0032), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x004c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:? A[LOOP:0: B:18:0x003a->B:33:?, LOOP_END, SYNTHETIC] */
    @Nullable
    public final RewardLevel getNextRewardLevel(@NonNull Context context) {
        int i2;
        try {
            Context applicationContext = context.getApplicationContext();
            if (this.m != null && applicationContext != null) {
                String str = this.b;
                LogTag logTag = o.a;
                if (str != null) {
                    td tdVar = fe.b;
                    g7 g7VarC = tdVar.a(applicationContext).c(str);
                    if (g7VarC != null) {
                        gd gdVarA = tdVar.a(applicationContext).a(str, g7VarC.m / 1000);
                        i2 = gdVarA == null ? 0 : gdVarA.a;
                    }
                    for (RewardLevel rewardLevel : this.m) {
                        if (rewardLevel.a == i2 + 1) {
                            return rewardLevel;
                        }
                    }
                    return null;
                }
                i2 = -1;
                while (r6.hasNext()) {
                    if (rewardLevel.a == i2 + 1) {
                        return rewardLevel;
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{g.b0}, e);
        }
    }

    @Nullable
    public final Date getOfferExpiresAt() {
        return this.k;
    }

    public final int getOriginalTotalRewardCoins() {
        return this.B;
    }

    @Override // io.adjoe.sdk.internal.g
    public final String getPackageName() {
        return this.b;
    }

    @Nullable
    public final String getPortraitImageURL() {
        return this.v;
    }

    @Nullable
    public final String getPortraitVideoURL() {
        return this.w;
    }

    public final int getPosition() {
        return this.H;
    }

    @Deprecated
    public final int getPostInstallEventRewardCoins() {
        return this.y;
    }

    @Nullable
    public final Promotion getPromotion() {
        return this.Z;
    }

    @Nullable
    public final String getPromotionTargetingType() {
        return this.a0;
    }

    public final long getRemainingUntilNextReward(@NonNull Context context) {
        try {
            long jA = o.a(context.getApplicationContext(), this.b);
            if (jA < 0) {
                return -1L;
            }
            return jA;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{g.b0}, e);
            return -1L;
        }
    }

    public final List getRewardConfig() {
        return this.m;
    }

    public final int getRewardingExpiresAfter() {
        return this.X;
    }

    public final float getScore() {
        return this.I;
    }

    @Nullable
    public final Integer getSecondsToNextLevel() {
        x4 x4Var = this.n;
        if (x4Var != null) {
            return x4Var.c;
        }
        return null;
    }

    public final String getStatus() {
        return this.J;
    }

    public final PlaytimeStreakInfo getStreakInfo() {
        return this.W;
    }

    @Nullable
    public final TimedRewardMultiplierConfig getTimedRewardMultiplierConfig() {
        x4 x4Var = this.n;
        if (x4Var != null) {
            return x4Var.a;
        }
        return null;
    }

    public final int getTotalRewardCoins() {
        return this.A;
    }

    @Nullable
    public final Date getUninstallDate() {
        return this.j;
    }

    @Nullable
    public final String getVideoURL() {
        return this.f3098h;
    }

    public final boolean isBoostedEvent(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent) {
        return playtimeAdvancePlusEvent.timedCoins > 0 && playtimeAdvancePlusEvent.timedCoinsDuration > 0;
    }

    public final boolean isBoostedEventExpired(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent) {
        if (isBoostedEvent(playtimeAdvancePlusEvent)) {
            return this.f3099i != null && System.currentTimeMillis() - this.f3099i.getTime() > playtimeAdvancePlusEvent.getTimedCoinsDurationInMillis();
        }
        return true;
    }

    public final boolean isCompleted() {
        return this.Y;
    }

    public final boolean isInAppPurchaseEnabled() {
        return this.r;
    }

    public final boolean isInCoinStreakExperiment() {
        return this.U;
    }

    public final void launchApp(@NonNull Context context) throws PlaytimeException {
        o.b(context, this.b);
    }

    public final void setPromotionTargetingType(String str) {
        this.a0 = str;
    }

    public final long timeToExpireBoostedEventInSeconds(PlaytimeAdvancePlusEvent playtimeAdvancePlusEvent) {
        if (!isBoostedEvent(playtimeAdvancePlusEvent)) {
            return 0L;
        }
        if (this.f3099i == null) {
            return playtimeAdvancePlusEvent.getTimedCoinsDurationInMillis() / 1000;
        }
        long timedCoinsDurationInMillis = playtimeAdvancePlusEvent.getTimedCoinsDurationInMillis() - (System.currentTimeMillis() - this.f3099i.getTime());
        if (timedCoinsDurationInMillis <= 0) {
            return 0L;
        }
        return timedCoinsDurationInMillis / 1000;
    }

    @Override // io.adjoe.sdk.internal.g
    @SuppressLint({"SyntheticAccessor"})
    public final /* bridge */ /* synthetic */ void executeClick(Context context, FrameLayout frameLayout, PlaytimeParams playtimeParams, ClickListener clickListener) {
        super.executeClick(context, frameLayout, playtimeParams, clickListener);
    }

    public final void executeClick(@NonNull Context context, FrameLayout frameLayout, ClickListener clickListener) {
        executeClick(context, frameLayout, null, null, clickListener);
    }

    @Deprecated
    public final void executeView(Context context, FrameLayout frameLayout, String str, String str2, ViewListener viewListener) {
        PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
        builder.uaNetwork = str;
        builder.uaChannel = str2;
        super.executeView(context.getApplicationContext(), frameLayout, new PlaytimeParams(builder), viewListener);
    }

    public final void executeView(@NonNull Context context, FrameLayout frameLayout, ViewListener viewListener) {
        super.executeView(context.getApplicationContext(), frameLayout, new PlaytimeParams(new PlaytimeParams.Builder()), viewListener);
    }

    @Override // io.adjoe.sdk.internal.g
    public final /* bridge */ /* synthetic */ void executeView(Context context, FrameLayout frameLayout, PlaytimeParams playtimeParams, ViewListener viewListener) {
        super.executeView(context, frameLayout, playtimeParams, viewListener);
    }
}
