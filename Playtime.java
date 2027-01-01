package io.adjoe.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJAdUnitConstants;
import defpackage.ff2;
import io.adjoe.core.net.aa;
import io.adjoe.core.net.b9;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.k9;
import io.adjoe.core.net.q9;
import io.adjoe.core.net.r9;
import io.adjoe.core.net.w;
import io.adjoe.core.net.y9;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.core.net.z9;
import io.adjoe.foundation.C3007a;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.monitoring.MetricName;
import io.adjoe.monitoring.SDKMonitor;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001WB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0015\u0010\u0019J'\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u0015\u0010\u001cJ/\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0015\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001f\u0010 J!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b\u001f\u0010$J)\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0018\u001a\u00020%H\u0007¢\u0006\u0004\b\u001f\u0010&J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b)\u0010*J'\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020+H\u0007¢\u0006\u0004\b)\u0010,J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00100\u001a\u00020\"H\u0007¢\u0006\u0004\b1\u00102J)\u00106\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b6\u00107J3\u00106\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00112\u0006\u00104\u001a\u0002032\b\u00105\u001a\u0004\u0018\u00010\u00132\b\u00100\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b6\u00108J\u000f\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u0002092\u0006\u0010!\u001a\u00020\u0011H\u0007¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u0002092\u0006\u0010!\u001a\u00020\u0011H\u0007¢\u0006\u0004\b>\u0010=J\u0019\u0010?\u001a\u0004\u0018\u00010\u00132\u0006\u0010!\u001a\u00020\u0011H\u0007¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0007¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00042\u0006\u0010D\u001a\u000209H\u0007¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u0002038\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010KR\u001a\u0010O\u001a\u0002038FX\u0087\u0004¢\u0006\f\u0012\u0004\bN\u0010\u0003\u001a\u0004\bL\u0010MR\u001a\u0010R\u001a\u0002038FX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010\u0003\u001a\u0004\bP\u0010MR\u001a\u0010V\u001a\u00020\u00138FX\u0087\u0004¢\u0006\f\u0012\u0004\bU\u0010\u0003\u001a\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lio/adjoe/sdk/Playtime;", "", "<init>", "()V", "", "removeEventListener", "Lio/adjoe/sdk/PlaytimeEventListener;", "eventListener", "addEventListener", "(Lio/adjoe/sdk/PlaytimeEventListener;)V", "removeCatalogListener", "Lio/adjoe/sdk/PlaytimeCatalogListener;", "catalogListener", "setCatalogListener", "(Lio/adjoe/sdk/PlaytimeCatalogListener;)V", "getCatalogListener", "()Lio/adjoe/sdk/PlaytimeCatalogListener;", "Landroid/content/Context;", "context", "", "sdkHash", "init", "(Landroid/content/Context;Ljava/lang/String;)V", "Lio/adjoe/sdk/PlaytimeInitialisationListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/sdk/PlaytimeInitialisationListener;)V", "Lio/adjoe/sdk/PlaytimeOptions;", "options", "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/sdk/PlaytimeOptions;)V", "(Landroid/content/Context;Ljava/lang/String;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/PlaytimeInitialisationListener;)V", "Landroid/content/Intent;", "getCatalogIntent", "(Landroid/content/Context;)Landroid/content/Intent;", "ctx", "Lio/adjoe/sdk/PlaytimeParams;", "playtimeParams", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;)Landroid/content/Intent;", "Lio/adjoe/sdk/PlaytimeCatalogIntentListener;", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/PlaytimeCatalogIntentListener;)V", "Landroid/app/Activity;", "activity", "showCatalog", "(Landroid/app/Activity;Lio/adjoe/sdk/PlaytimeOptions;)V", "Lio/adjoe/sdk/PlaytimeCatalogLaunchListener;", "(Landroid/app/Activity;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/PlaytimeCatalogLaunchListener;)V", "Lio/adjoe/sdk/PlaytimeOptionsListener;", "setPlaytimeOptions", "(Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/PlaytimeOptionsListener;)V", TJAdUnitConstants.String.BEACON_PARAMS, "setUAParams", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;)V", "", NotificationCompat.CATEGORY_EVENT, "extra", "sendUserEvent", "(Landroid/content/Context;ILjava/lang/String;)V", "(Landroid/content/Context;ILjava/lang/String;Lio/adjoe/sdk/PlaytimeParams;)V", "", "isInitialized", "()Z", "hasAcceptedTOS", "(Landroid/content/Context;)Z", "hasAcceptedUsagePermission", "getUserId", "(Landroid/content/Context;)Ljava/lang/String;", "Lio/adjoe/sdk/PlaytimeStatus;", "getStatus", "()Lio/adjoe/sdk/PlaytimeStatus;", "a", "(Z)V", "teardown", "(Landroid/content/Context;)V", "TAG", "Ljava/lang/String;", "EVENT_TEASER_SHOWN", "I", "getVersion", "()I", "getVersion$annotations", "version", "getPreReleaseVersion", "getPreReleaseVersion$annotations", "preReleaseVersion", "getVersionName", "()Ljava/lang/String;", "getVersionName$annotations", "versionName", "CampaignType", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Playtime {
    public static final int EVENT_TEASER_SHOWN = 14;

    @NotNull
    public static final String TAG = "Playtime";

    @NotNull
    public static final Playtime INSTANCE = new Playtime();
    public static final q9 a = (q9) z3.D.getValue();

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.sdk.Playtime$CampaignType[], still in use, count: 1, list:
      (r0v1 io.adjoe.sdk.Playtime$CampaignType[]) from 0x0038: INVOKE (r0v1 io.adjoe.sdk.Playtime$CampaignType[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:57)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/sdk/Playtime$CampaignType;", "", "ORGANIC", "AFFILIATE", "INCENT", "NETWORK", "NONE", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class CampaignType {
        ORGANIC,
        AFFILIATE,
        INCENT,
        NETWORK,
        NONE;

        public static final /* synthetic */ EnumEntries b;

        static {
            b = kotlin.enums.a.a(campaignTypeArr);
        }

        public CampaignType() {
            super(str, i);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static CampaignType valueOf(String str) {
            return (CampaignType) Enum.valueOf(CampaignType.class, str);
        }

        public static CampaignType[] values() {
            return (CampaignType[]) a.clone();
        }
    }

    private Playtime() {
    }

    public static final void a(boolean a2) {
        ((aa) a).a = a2;
    }

    public static final void addEventListener(@NotNull PlaytimeEventListener eventListener) {
        eventListener.getClass();
        ((aa) a).getClass();
        eventListener.getClass();
        ((z4) z3.G.getValue()).b = eventListener;
    }

    public static final void getCatalogIntent(@NotNull Context ctx, @Nullable PlaytimeParams playtimeParams, @NotNull PlaytimeCatalogIntentListener listener) {
        ctx.getClass();
        listener.getClass();
        aa aaVar = (aa) a;
        aaVar.getClass();
        ctx.getClass();
        listener.getClass();
        try {
            ctx.getClass();
            Intent intent = (Intent) ((SDKMonitor) aaVar.d.getValue()).measure(MetricName.PLAYTIME_SHOW_CATALOG, new r9(aaVar, ctx, playtimeParams));
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Playtime Catalog Intent created successfully.");
            logInfo.withTag(f7.a);
            logInfo.log();
            listener.onCatalogIntentReady(intent);
        } catch (PlaytimeException e) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("An error occurred while creating the catalog intent.");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            listener.onError(e);
        }
    }

    @Nullable
    public static final PlaytimeCatalogListener getCatalogListener() {
        return ((aa) a).c;
    }

    public static final int getPreReleaseVersion() {
        return 0;
    }

    @NotNull
    public static final PlaytimeStatus getStatus() {
        ((aa) a).getClass();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        EmptySet emptySet = EmptySet.INSTANCE;
        emptySet.getClass();
        Set<String> set = cfVar.a.get("CampaignsState", CollectionsKt.t0(emptySet));
        boolean z = d6.b.get();
        Integer num = (Integer) cfVar.a("tg", Integer.TYPE, null);
        if (num != null && num.intValue() == -1) {
            num = null;
        }
        Boolean bool = (Boolean) cfVar.a("PermanentFraudStatus", Boolean.TYPE, null);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        PlaytimeCampaignsStateUtil playtimeCampaignsStateUtil = PlaytimeCampaignsStateUtil.INSTANCE;
        return new PlaytimeStatus(z, new PlaytimeStatusDetails(zBooleanValue, playtimeCampaignsStateUtil.isCampaignsAvailable(set), playtimeCampaignsStateUtil.getCampaignState(set), num));
    }

    @Nullable
    public static final String getUserId(@NotNull Context ctx) {
        ctx.getClass();
        ((aa) a).getClass();
        ctx.getClass();
        if (io.adjoe.sdk.internal.o.x(ctx) != null) {
            cf cfVar = (cf) z3.Z.getValue();
            cfVar.getClass();
            return cfVar.a.get("g", "");
        }
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot retrieve user because the context is null.");
        logInfo.withTag(f7.a);
        logInfo.log();
        return null;
    }

    public static final int getVersion() {
        return 40502200;
    }

    @NotNull
    public static final String getVersionName() {
        return "4.5.2";
    }

    public static final boolean hasAcceptedTOS(@NotNull Context ctx) {
        ctx.getClass();
        ((aa) a).getClass();
        ctx.getClass();
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        return cfVar.a.get("i", false);
    }

    public static final boolean hasAcceptedUsagePermission(@NotNull Context ctx) {
        ctx.getClass();
        ((aa) a).getClass();
        ctx.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(ctx);
        if (contextX == null) {
            return false;
        }
        return io.adjoe.sdk.internal.o.t(contextX);
    }

    @ff2
    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeOptions options, @NotNull PlaytimeInitialisationListener listener) {
        context.getClass();
        sdkHash.getClass();
        options.getClass();
        listener.getClass();
        ((aa) a).getClass();
        context.getClass();
        sdkHash.getClass();
        options.getClass();
        listener.getClass();
        LogTag logTag = k9.a;
        k9.a(context, sdkHash, options, InitType.EXPLICIT, listener, 32);
    }

    public static final boolean isInitialized() {
        ((aa) a).getClass();
        return d6.b.get();
    }

    public static final void removeCatalogListener() {
        ((aa) a).c = null;
    }

    public static final void removeEventListener() {
        ((aa) a).getClass();
        ((z4) z3.G.getValue()).b = null;
    }

    public static final void sendUserEvent(@NotNull Context ctx, int event, @Nullable String extra, @Nullable PlaytimeParams params) throws PlaytimeNotInitializedException {
        String str;
        ctx.getClass();
        ((aa) a).getClass();
        ctx.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(ctx);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot send a user event because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            throw PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable();
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot send a user event because the context is null.");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            return;
        }
        if (!io.adjoe.sdk.internal.o.q(contextX) && 14 != event && 12 != event) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Cannot send a user event. Please check with Adjoe team about custom integration.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            return;
        }
        w.a(params);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            switch (event) {
                case 1:
                    str = "agb_shown";
                    break;
                case 2:
                    str = "agb_accepted";
                    break;
                case 3:
                    str = "agb_declined";
                    break;
                case 4:
                    str = "usage_permission_accepted";
                    break;
                case 5:
                    str = "usage_permission_denied";
                    break;
                case 6:
                case 11:
                default:
                    return;
                case 7:
                    str = "video_play";
                    if (extra != null) {
                        linkedHashMap.put("VideoAppId", extra);
                    }
                    break;
                case 8:
                    str = "video_pause";
                    if (extra != null) {
                        linkedHashMap.put("VideoAppId", extra);
                    }
                    break;
                case 9:
                    str = "video_ended";
                    if (extra != null) {
                        linkedHashMap.put("VideoAppId", extra);
                    }
                    break;
                case 10:
                    str = "campaigns_screen_shown";
                    break;
                case 12:
                    str = "app_open";
                    break;
                case 13:
                    str = "first_impression";
                    break;
                case 14:
                    str = "teaser_shown";
                    break;
            }
            String str2 = str;
            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Sending user event \"" + str2 + "\".");
            logInfo4.withTag(f7.a);
            logInfo4.log();
            c9 c9Var = new c9(str2, (d9) null, kotlin.collections.b.d(), linkedHashMap, params, 34);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            z4Var.a(contextX, c9Var, null);
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Error sending user event");
            LogTag logTag = f7.a;
            logWarn.withTag(logTag);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo5 = ((JoeLogger) lazy.getValue()).info("An error occurred while sending a user event.");
            logInfo5.withTag(logTag);
            logInfo5.log();
        }
    }

    public static final void setCatalogListener(@NotNull PlaytimeCatalogListener catalogListener) {
        catalogListener.getClass();
        aa aaVar = (aa) a;
        aaVar.getClass();
        catalogListener.getClass();
        aaVar.c = catalogListener;
    }

    public static final void setPlaytimeOptions(@NotNull PlaytimeOptions options, @NotNull PlaytimeOptionsListener listener) {
        options.getClass();
        listener.getClass();
        ((aa) a).getClass();
        options.getClass();
        listener.getClass();
        k9.a(options, InitType.EXPLICIT, new y9(listener), new z9(listener));
    }

    public static final void setUAParams(@NotNull Context context, @NotNull PlaytimeParams params) {
        context.getClass();
        params.getClass();
        ((aa) a).getClass();
        context.getClass();
        params.getClass();
        w.a(params);
    }

    public static final void showCatalog(@NotNull Activity activity, @NotNull PlaytimeOptions options, @NotNull PlaytimeCatalogLaunchListener listener) {
        activity.getClass();
        options.getClass();
        listener.getClass();
        aa aaVar = (aa) a;
        aaVar.getClass();
        try {
            AsyncTimer asyncTimerStartAsyncTimer = ((SDKMonitor) aaVar.d.getValue()).startAsyncTimer(MetricName.PLAYTIME_SHOW_CATALOG);
            try {
                aaVar.a(activity, options);
                AsyncTimer.DefaultImpls.finish$default(asyncTimerStartAsyncTimer, false, 1, null);
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Playtime Catalog launched successfully.");
                logInfo.withTag(f7.a);
                logInfo.log();
                listener.onCatalogLaunched();
            } catch (PlaytimeException e) {
                ((C3007a) asyncTimerStartAsyncTimer).finish(true);
                throw e;
            }
        } catch (PlaytimeException e2) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("An error occurred while launching the catalog.");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            listener.onError(e2);
        }
    }

    public static final void teardown(@NotNull Context context) {
        context.getClass();
        ((aa) a).getClass();
        context.getClass();
        b9 b9Var = b9.a;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        applicationContext.getClass();
        synchronized (b9Var) {
            if (b9.b) {
                JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("deinit already in progress, ignoring reentrant call");
                logTrace.withTag(f7.a);
                logTrace.log();
                return;
            }
            if (!d6.b.get() && !d6.d.get()) {
                JoeLogger.Log logTrace2 = ((JoeLogger) e7.a.getValue()).trace("deinit called but SDK is not initialized; nothing to do");
                logTrace2.withTag(f7.a);
                logTrace2.log();
                return;
            }
            b9.b = true;
            Unit unit = Unit.a;
            try {
                Lazy lazy = e7.a;
                JoeLogger.Log logTrace3 = ((JoeLogger) lazy.getValue()).trace("Playtime SDK de-initialization started");
                LogTag logTag = f7.a;
                logTrace3.withTag(logTag);
                logTrace3.log();
                b9.a();
                b9.a(applicationContext);
                b9.b(applicationContext);
                b9.g();
                b9.b();
                b9.d();
                b9.e();
                b9.f();
                b9.c();
                JoeLogger.Log logTrace4 = ((JoeLogger) lazy.getValue()).trace("Playtime SDK de-initialization complete");
                logTrace4.withTag(logTag);
                logTrace4.log();
            } finally {
                b9.b = false;
            }
        }
    }

    public static /* synthetic */ void getPreReleaseVersion$annotations() {
    }

    public static /* synthetic */ void getVersion$annotations() {
    }

    public static /* synthetic */ void getVersionName$annotations() {
    }

    @ff2
    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeInitialisationListener listener) {
        context.getClass();
        sdkHash.getClass();
        listener.getClass();
        ((aa) a).getClass();
        context.getClass();
        sdkHash.getClass();
        listener.getClass();
        LogTag logTag = k9.a;
        k9.a(context, sdkHash, (PlaytimeOptions) null, InitType.EXPLICIT, listener, 36);
    }

    @ff2
    public static final void init(@NotNull Context context, @NotNull String sdkHash, @NotNull PlaytimeOptions options) {
        context.getClass();
        sdkHash.getClass();
        options.getClass();
        ((aa) a).getClass();
        context.getClass();
        sdkHash.getClass();
        options.getClass();
        LogTag logTag = k9.a;
        k9.a(context, sdkHash, options, InitType.EXPLICIT, (PlaytimeInitialisationListener) null, 48);
    }

    @ff2
    public static final void init(@NotNull Context context, @NotNull String sdkHash) {
        context.getClass();
        sdkHash.getClass();
        ((aa) a).getClass();
        context.getClass();
        sdkHash.getClass();
        LogTag logTag = k9.a;
        k9.a(context, sdkHash, (PlaytimeOptions) null, InitType.EXPLICIT, (PlaytimeInitialisationListener) null, 52);
    }

    @NotNull
    public static final Intent getCatalogIntent(@NotNull Context ctx, @Nullable PlaytimeParams playtimeParams) throws PlaytimeException {
        ctx.getClass();
        aa aaVar = (aa) a;
        aaVar.getClass();
        ctx.getClass();
        return (Intent) ((SDKMonitor) aaVar.d.getValue()).measure(MetricName.PLAYTIME_SHOW_CATALOG, new r9(aaVar, ctx, playtimeParams));
    }

    @NotNull
    public static final Intent getCatalogIntent(@NotNull Context context) throws PlaytimeException {
        context.getClass();
        ((aa) a).getClass();
        context.getClass();
        return getCatalogIntent(context, null);
    }

    public static final void showCatalog(@NotNull Activity activity, @NotNull PlaytimeOptions options) throws PlaytimeException {
        activity.getClass();
        options.getClass();
        aa aaVar = (aa) a;
        aaVar.getClass();
        activity.getClass();
        options.getClass();
        AsyncTimer asyncTimerStartAsyncTimer = ((SDKMonitor) aaVar.d.getValue()).startAsyncTimer(MetricName.PLAYTIME_SHOW_CATALOG);
        try {
            aaVar.a(activity, options);
            AsyncTimer.DefaultImpls.finish$default(asyncTimerStartAsyncTimer, false, 1, null);
        } catch (PlaytimeException e) {
            ((C3007a) asyncTimerStartAsyncTimer).finish(true);
            throw e;
        }
    }

    public static final void sendUserEvent(@NotNull Context context, int event, @Nullable String extra) throws PlaytimeNotInitializedException {
        context.getClass();
        ((aa) a).getClass();
        context.getClass();
        sendUserEvent(context, event, extra, null);
    }
}
