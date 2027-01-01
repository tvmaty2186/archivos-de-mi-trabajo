package io.adjoe.sdk.studio;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import io.adjoe.core.net.ac;
import io.adjoe.core.net.bc;
import io.adjoe.core.net.cc;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.db;
import io.adjoe.core.net.dc;
import io.adjoe.core.net.eb;
import io.adjoe.core.net.ec;
import io.adjoe.core.net.fb;
import io.adjoe.core.net.fc;
import io.adjoe.core.net.gb;
import io.adjoe.core.net.gc;
import io.adjoe.core.net.hb;
import io.adjoe.core.net.hc;
import io.adjoe.core.net.ib;
import io.adjoe.core.net.jb;
import io.adjoe.core.net.kb;
import io.adjoe.core.net.l9;
import io.adjoe.core.net.lb;
import io.adjoe.core.net.m9;
import io.adjoe.core.net.mb;
import io.adjoe.core.net.n9;
import io.adjoe.core.net.nb;
import io.adjoe.core.net.o9;
import io.adjoe.core.net.ob;
import io.adjoe.core.net.pb;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.qb;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.rb;
import io.adjoe.core.net.sb;
import io.adjoe.core.net.tb;
import io.adjoe.core.net.ub;
import io.adjoe.core.net.vb;
import io.adjoe.core.net.xb;
import io.adjoe.core.net.yb;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.zb;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import io.adjoe.sdk.connect.RewardsConnectResetListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\u0018J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J)\u0010\"\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\t\u001a\u00020!H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020$H\u0007¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010\t\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010+J/\u0010*\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020)H\u0007¢\u0006\u0004\b*\u0010-J\u001f\u0010/\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020.H\u0007¢\u0006\u0004\b/\u00100J'\u00101\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020!H\u0007¢\u0006\u0004\b1\u0010#J/\u00101\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020!H\u0007¢\u0006\u0004\b1\u00103J\u001f\u00104\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020!H\u0007¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u00020\nH\u0000¢\u0006\u0004\b6\u0010\u0003¨\u00068"}, d2 = {"Lio/adjoe/sdk/studio/PlaytimeStudio;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/adjoe/sdk/PlaytimeOptions;", "options", "Lio/adjoe/sdk/studio/PlaytimeCampaignsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "getCampaigns", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/studio/PlaytimeCampaignsListener;)V", "getInstalledCampaigns", "Lio/adjoe/sdk/studio/PlaytimePermissionsListener;", "getPermissions", "(Landroid/content/Context;Lio/adjoe/sdk/studio/PlaytimePermissionsListener;)V", "Landroid/app/Activity;", "activity", "showPermissionsPrompt", "(Landroid/app/Activity;Lio/adjoe/sdk/studio/PlaytimePermissionsListener;)V", "", "", BidResponsed.KEY_TOKEN, "(Landroid/content/Context;Ljava/util/List;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/studio/PlaytimeCampaignsListener;)V", "Lio/adjoe/sdk/studio/PlaytimeCampaign;", "campaign", "Lio/adjoe/sdk/studio/PlaytimeOpenStoreListener;", "openInStore", "(Landroid/content/Context;Lio/adjoe/sdk/studio/PlaytimeCampaign;Lio/adjoe/sdk/studio/PlaytimeOpenStoreListener;)V", "Lio/adjoe/sdk/studio/PlaytimeOpenInstalledCampaignListener;", "openInstalledCampaign", "(Landroid/content/Context;Lio/adjoe/sdk/studio/PlaytimeCampaign;Lio/adjoe/sdk/studio/PlaytimeOpenInstalledCampaignListener;)V", "Lio/adjoe/sdk/studio/PlaytimeDeeplinkListener;", "openChatbot", "(Landroid/app/Activity;Lio/adjoe/sdk/studio/PlaytimeCampaign;Lio/adjoe/sdk/studio/PlaytimeDeeplinkListener;)V", "Lio/adjoe/sdk/connect/RewardsConnectResetListener;", "resetRewardsConnect", "(Landroid/content/Context;Lio/adjoe/sdk/connect/RewardsConnectResetListener;)V", "Lio/adjoe/sdk/studio/PlaytimeEngagementType;", "engagementType", "Lio/adjoe/sdk/studio/PlaytimeExecuteEngagementListener;", "executeEngagement", "(Landroid/content/Context;Lio/adjoe/sdk/studio/PlaytimeCampaign;Lio/adjoe/sdk/studio/PlaytimeEngagementType;Lio/adjoe/sdk/studio/PlaytimeExecuteEngagementListener;)V", "appID", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeExecuteEngagementListener;)V", "Lio/adjoe/sdk/connect/RewardsConnectRegistrationListener;", "registerRewardsConnect", "(Landroid/app/Activity;Lio/adjoe/sdk/connect/RewardsConnectRegistrationListener;)V", "showAppDetails", "campaignAppId", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lio/adjoe/sdk/studio/PlaytimeDeeplinkListener;)V", "showInstalledApps", "(Landroid/app/Activity;Lio/adjoe/sdk/studio/PlaytimeDeeplinkListener;)V", "resetInternal$playtime_productionRelease", "resetInternal", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeStudio {

    @NotNull
    public static final PlaytimeStudio INSTANCE = new PlaytimeStudio();
    public static final io.adjoe.sdk.internal.j a = new io.adjoe.sdk.internal.j();
    public static final r5 b = new r5(q5.STUDIO);

    private PlaytimeStudio() {
    }

    public static void a(Context context, boolean z, Function0 function0, Function1 function1) {
        if (z && !d6.b.get()) {
            PlaytimeNotInitializedException.Errors errors = PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED;
            String message = errors.getMessage();
            if (message != null) {
                a.a(message);
            }
            function1.invoke(errors.m672getThrowable());
            return;
        }
        io.adjoe.sdk.internal.j jVar = a;
        jVar.getClass();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        if (cfVar.a.get("PlaytimeStudioIntegration", false)) {
            function0.invoke();
            return;
        }
        PlaytimeStudioException.Errors errors2 = PlaytimeStudioException.Errors.DISABLED_STUDIO_INTEGRATION;
        String message2 = errors2.getMessage();
        if (message2 != null) {
            jVar.a(message2);
        }
        function1.invoke(errors2.m678getThrowable());
    }

    public static final void executeEngagement(@NotNull Context context, @NotNull PlaytimeCampaign campaign, @NotNull PlaytimeEngagementType engagementType, @NotNull PlaytimeExecuteEngagementListener listener) {
        context.getClass();
        campaign.getClass();
        engagementType.getClass();
        listener.getClass();
        a(INSTANCE, context, new db(context, campaign, engagementType, listener), new eb(listener), 6);
    }

    public static final void getCampaigns(@NotNull Context context, @NotNull List<String> token, @Nullable PlaytimeOptions options, @NotNull PlaytimeCampaignsListener listener) {
        context.getClass();
        token.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS;
        metricName.getClass();
        listener.getClass();
        l9 l9Var = new l9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        PlaytimeStudio playtimeStudio = INSTANCE;
        jb jbVar = new jb(context, token, options, l9Var);
        kb kbVar = new kb(l9Var);
        playtimeStudio.getClass();
        a(context, false, jbVar, kbVar);
    }

    public static final void getInstalledCampaigns(@NotNull Context context, @Nullable PlaytimeOptions options, @NotNull PlaytimeCampaignsListener listener) {
        context.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_GET_INSTALLED_CAMPAIGNS;
        metricName.getClass();
        listener.getClass();
        l9 l9Var = new l9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        a(INSTANCE, context, new lb(context, options, l9Var), new mb(l9Var), 2);
    }

    public static final void getPermissions(@NotNull Context context, @NotNull PlaytimePermissionsListener listener) {
        context.getClass();
        listener.getClass();
        a(INSTANCE, context, new nb(context, listener), new ob(listener), 6);
    }

    public static final void openChatbot(@NotNull Activity activity, @Nullable PlaytimeCampaign campaign, @NotNull PlaytimeDeeplinkListener listener) {
        activity.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_OPEN_CHATBOT;
        metricName.getClass();
        listener.getClass();
        m9 m9Var = new m9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        a(INSTANCE, activity, new pb(activity, campaign, m9Var), new qb(m9Var), 6);
    }

    public static final void openInStore(@NotNull Context context, @NotNull PlaytimeCampaign campaign, @NotNull PlaytimeOpenStoreListener listener) {
        context.getClass();
        campaign.getClass();
        listener.getClass();
        listener.getClass();
        n9 n9Var = new n9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_OPEN_IN_STORE));
        a(INSTANCE, context, new rb(context, campaign, n9Var), new sb(n9Var), 6);
    }

    public static final void openInstalledCampaign(@NotNull Context context, @NotNull PlaytimeCampaign campaign, @NotNull PlaytimeOpenInstalledCampaignListener listener) {
        context.getClass();
        campaign.getClass();
        listener.getClass();
        listener.getClass();
        o9 o9Var = new o9(((SDKMonitor) z3.N.getValue()).startAsyncTimer(MetricName.PLAYTIME_OPEN_INSTALLED_CAMPAIGN), listener);
        a(INSTANCE, context, new tb(context, campaign, o9Var), new ub(o9Var), 6);
    }

    public static final void registerRewardsConnect(@NotNull Activity activity, @NotNull RewardsConnectRegistrationListener listener) {
        activity.getClass();
        listener.getClass();
        a(INSTANCE, activity, new vb(activity, listener), new xb(listener), 6);
    }

    public static final void resetRewardsConnect(@NotNull Context context, @NotNull RewardsConnectResetListener listener) {
        context.getClass();
        listener.getClass();
        a(INSTANCE, context, new yb(listener), new zb(listener), 6);
    }

    public static final void showAppDetails(@NotNull Activity activity, @NotNull String token, @NotNull String campaignAppId, @NotNull PlaytimeDeeplinkListener listener) {
        activity.getClass();
        token.getClass();
        campaignAppId.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_SHOW_APP_DETAILS;
        metricName.getClass();
        listener.getClass();
        m9 m9Var = new m9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        a(INSTANCE, activity, new cc(activity, token, campaignAppId, m9Var), new dc(m9Var), 6);
    }

    public static final void showInstalledApps(@NotNull Activity activity, @NotNull PlaytimeDeeplinkListener listener) {
        activity.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_SHOW_INSTALLED_APPS;
        metricName.getClass();
        listener.getClass();
        m9 m9Var = new m9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        a(INSTANCE, activity, new ec(activity, m9Var), new fc(m9Var), 6);
    }

    public static final void showPermissionsPrompt(@NotNull Activity activity, @NotNull PlaytimePermissionsListener listener) {
        activity.getClass();
        listener.getClass();
        a(INSTANCE, activity, new gc(activity, listener), new hc(listener), 6);
    }

    public final void resetInternal$playtime_productionRelease() {
        io.adjoe.sdk.internal.j jVar = a;
        jVar.b.clear();
        jVar.d.set(false);
    }

    public static final void executeEngagement(@NotNull Context context, @NotNull String appID, @NotNull String token, @NotNull PlaytimeExecuteEngagementListener listener) {
        context.getClass();
        appID.getClass();
        token.getClass();
        listener.getClass();
        a(INSTANCE, context, new fb(context, appID, token, listener), new gb(listener), 6);
    }

    public static final void getCampaigns(@NotNull Context context, @Nullable PlaytimeOptions options, @NotNull PlaytimeCampaignsListener listener) {
        context.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_GET_CAMPAIGNS;
        metricName.getClass();
        listener.getClass();
        l9 l9Var = new l9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        PlaytimeStudio playtimeStudio = INSTANCE;
        hb hbVar = new hb(context, options, l9Var);
        ib ibVar = new ib(l9Var);
        playtimeStudio.getClass();
        a(context, false, hbVar, ibVar);
    }

    public static final void showAppDetails(@NotNull Activity activity, @NotNull PlaytimeCampaign campaign, @NotNull PlaytimeDeeplinkListener listener) {
        activity.getClass();
        campaign.getClass();
        listener.getClass();
        MetricName metricName = MetricName.PLAYTIME_SHOW_APP_DETAILS;
        metricName.getClass();
        listener.getClass();
        m9 m9Var = new m9(listener, ((SDKMonitor) z3.N.getValue()).startAsyncTimer(metricName));
        a(INSTANCE, activity, new ac(activity, campaign, m9Var), new bc(m9Var), 6);
    }

    public static /* synthetic */ void a(PlaytimeStudio playtimeStudio, Context context, Function0 function0, Function1 function1, int i2) {
        boolean z = (i2 & 4) != 0;
        playtimeStudio.getClass();
        a(context, z, function0, function1);
    }
}
