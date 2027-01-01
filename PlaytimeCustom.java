package io.adjoe.sdk.custom;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.core.net.a9;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.d6;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.k9;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.q8;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.r8;
import io.adjoe.core.net.s8;
import io.adjoe.core.net.w;
import io.adjoe.core.net.y8;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.core.net.z8;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.protection.AdjoeProtectionLibrary;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.o;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002>?B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0012J3\u0010\u0018\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u0018\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u001aJ)\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001eJ)\u0010 \u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010\"J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001fH\u0007¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\b2\u0006\u0010%\u001a\u00020$2\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010)\u001a\u00020,H\u0007¢\u0006\u0004\b-\u0010.J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b0\u00101R\u0014\u00102\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00104\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u00103R\u0014\u00105\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u00106\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u00103R\u0014\u00107\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00103R\u0014\u00108\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u00103R\u0014\u00109\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u00103R\u0014\u0010:\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00103R\u0014\u0010;\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u00103R\u0014\u0010<\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u00103R\u0014\u0010=\u001a\u00020/8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u00103¨\u0006@"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCustom;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/adjoe/sdk/custom/PlaytimeRewardListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "requestRewards", "(Landroid/content/Context;Lio/adjoe/sdk/custom/PlaytimeRewardListener;)V", "ctx", "Lio/adjoe/sdk/PlaytimeParams;", TJAdUnitConstants.String.BEACON_PARAMS, "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/custom/PlaytimeRewardListener;)V", "Lio/adjoe/sdk/custom/PlaytimePayoutListener;", "doPayout", "(Landroid/content/Context;Lio/adjoe/sdk/custom/PlaytimePayoutListener;)V", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/custom/PlaytimePayoutListener;)V", "Landroid/widget/FrameLayout;", "container", "Lio/adjoe/sdk/PlaytimeOptions;", "options", "Lio/adjoe/sdk/custom/PlaytimeCampaignListener;", "requestPartnerApps", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lio/adjoe/sdk/PlaytimeOptions;Lio/adjoe/sdk/custom/PlaytimeCampaignListener;)V", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/custom/PlaytimeCampaignListener;)V", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lio/adjoe/sdk/custom/PlaytimeCampaignListener;)V", "requestInstalledPartnerApps", "(Landroid/content/Context;Lio/adjoe/sdk/custom/PlaytimeCampaignListener;)V", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/custom/PlaytimeCampaignListener;)V", "Lio/adjoe/sdk/PlaytimeInitialisationListener;", "setTosAccepted", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeParams;Lio/adjoe/sdk/PlaytimeInitialisationListener;)V", "(Landroid/content/Context;Lio/adjoe/sdk/PlaytimeInitialisationListener;)V", "setUsagePermissionAccepted", "Landroid/app/Activity;", "activity", "showUsagePermissionScreen", "(Landroid/app/Activity;)V", "Lio/adjoe/sdk/custom/PlaytimeCustom$FaceVerificationCallback;", "callback", "faceVerification", "(Landroid/app/Activity;Lio/adjoe/sdk/custom/PlaytimeCustom$FaceVerificationCallback;)V", "Lio/adjoe/sdk/custom/PlaytimeCustom$FaceVerificationStatusCallback;", "faceVerificationStatus", "(Landroid/content/Context;Lio/adjoe/sdk/custom/PlaytimeCustom$FaceVerificationStatusCallback;)V", "", "getTestGroup", "(Landroid/content/Context;)Ljava/lang/Integer;", "EVENT_AGB_SHOWN", "I", "EVENT_AGB_ACCEPTED", "EVENT_AGB_DECLINED", "EVENT_USAGE_PERMISSION_ACCEPTED", "EVENT_USAGE_PERMISSION_DENIED", "EVENT_VIDEO_PLAY", "EVENT_VIDEO_PAUSE", "EVENT_VIDEO_ENDED", "EVENT_CAMPAIGNS_SHOWN", "EVENT_APP_OPEN", "EVENT_FIRST_IMPRESSION", "FaceVerificationCallback", "FaceVerificationStatusCallback", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlaytimeCustom {
    public static final int EVENT_AGB_ACCEPTED = 2;
    public static final int EVENT_AGB_DECLINED = 3;
    public static final int EVENT_AGB_SHOWN = 1;
    public static final int EVENT_APP_OPEN = 12;
    public static final int EVENT_CAMPAIGNS_SHOWN = 10;
    public static final int EVENT_FIRST_IMPRESSION = 13;
    public static final int EVENT_USAGE_PERMISSION_ACCEPTED = 4;
    public static final int EVENT_USAGE_PERMISSION_DENIED = 5;
    public static final int EVENT_VIDEO_ENDED = 9;
    public static final int EVENT_VIDEO_PAUSE = 8;
    public static final int EVENT_VIDEO_PLAY = 7;

    @NotNull
    public static final PlaytimeCustom INSTANCE = new PlaytimeCustom();
    public static final a9 a = new a9(false);
    public static final r5 b = new r5(q5.ADVANCED);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000e"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCustom$FaceVerificationCallback;", "", "onAlreadyVerified", "", "onCancel", "onError", "exception", "Ljava/lang/Exception;", "onLivenessCheckFailed", "onMaxAttemptsReached", "onNotInitialized", "onPendingReview", "onSuccess", "onTosIsNotAccepted", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface FaceVerificationCallback {
        void onAlreadyVerified();

        void onCancel();

        void onError(@Nullable Exception exception);

        void onLivenessCheckFailed();

        void onMaxAttemptsReached();

        void onNotInitialized();

        void onPendingReview();

        void onSuccess();

        void onTosIsNotAccepted();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lio/adjoe/sdk/custom/PlaytimeCustom$FaceVerificationStatusCallback;", "", "onError", "", "exception", "Ljava/lang/Exception;", "onMaxAttemptsReached", "onNotInitialized", "onNotVerified", "onPendingReview", "onTosIsNotAccepted", "onVerified", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface FaceVerificationStatusCallback {
        void onError(@Nullable Exception exception);

        void onMaxAttemptsReached();

        void onNotInitialized();

        void onNotVerified();

        void onPendingReview();

        void onTosIsNotAccepted();

        void onVerified();
    }

    private PlaytimeCustom() {
    }

    public static final void doPayout(@NotNull Context ctx, @Nullable PlaytimeParams params, @NotNull PlaytimePayoutListener listener) {
        ctx.getClass();
        listener.getClass();
        ctx.getClass();
        listener.getClass();
        Context contextX = o.x(ctx);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot execute the payout because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            listener.onPayoutError(new PlaytimePayoutError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable()));
            return;
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot execute payout because the context is null");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            listener.onPayoutError(new PlaytimePayoutError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable()));
            return;
        }
        w.a(params);
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        char c = cfVar.a.get("m", 0) == 1 ? (char) 2 : (char) 1;
        try {
            c9 c9Var = new c9("do_payout", d9.PUBLISHER, (Map) null, (HashMap) null, params, 44);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            z4Var.a(contextX, c9Var, null);
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Paying out.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            if (c == 2) {
                listener.onPayoutExecuted(0);
            } else {
                z3.b().a(contextX, listener);
            }
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unexpected error");
            LogTag logTag = f7.a;
            logWarn.withTag(logTag);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo4 = ((JoeLogger) lazy.getValue()).info("Could not pay out");
            logInfo4.withTag(logTag);
            logInfo4.withData("reason", e.getMessage());
            logInfo4.log();
            listener.onPayoutError(new PlaytimePayoutError(new q8(e, "Failed to execute payout")));
        }
    }

    public static final void faceVerification(@NotNull Activity activity, @NotNull FaceVerificationCallback callback) {
        activity.getClass();
        callback.getClass();
        activity.getClass();
        callback.getClass();
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot start face verification because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            callback.onError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable());
            return;
        }
        try {
            AdjoeProtectionLibrary.faceVerification(activity, new r8(callback));
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unexpected error");
            logWarn.withTag(f7.a);
            logWarn.withError(e);
            logWarn.log();
            callback.onError(e);
        }
    }

    public static final void faceVerificationStatus(@NotNull Context ctx, @NotNull FaceVerificationStatusCallback callback) throws PlaytimeNotInitializedException {
        ctx.getClass();
        callback.getClass();
        ctx.getClass();
        callback.getClass();
        Context contextX = o.x(ctx);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot check face verification status because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            callback.onError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable());
            return;
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Could not check face verification status because the context is null.");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            callback.onError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable());
            return;
        }
        try {
            AdjoeProtectionLibrary.faceVerificationStatus(o.x(contextX), new s8(callback));
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unexpected error");
            logWarn.withTag(f7.a);
            logWarn.withError(e);
            logWarn.log();
            callback.onError(e);
        }
    }

    @Nullable
    public static final Integer getTestGroup(@NotNull Context context) {
        context.getClass();
        context.getClass();
        if (o.x(context) == null) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot get test group because the context is null");
            logInfo.withTag(f7.a);
            logInfo.log();
            return null;
        }
        Integer num = (Integer) ((cf) z3.Z.getValue()).a("tg", Integer.TYPE, null);
        if (num != null && num.intValue() == -1) {
            return null;
        }
        return num;
    }

    public static final void requestInstalledPartnerApps(@NotNull Context ctx, @Nullable PlaytimeParams params, @NotNull PlaytimeCampaignListener listener) {
        ctx.getClass();
        listener.getClass();
        a.a(ctx, b, params, listener);
    }

    public static final void requestPartnerApps(@Nullable Context ctx, @Nullable FrameLayout container, @NotNull PlaytimeOptions options, @NotNull PlaytimeCampaignListener listener) {
        options.getClass();
        listener.getClass();
        a9 a9Var = a;
        r5 r5Var = b;
        listener.getClass();
        Context contextX = o.x(ctx);
        if (contextX != null) {
            k9.a(options, InitType.IMPLICIT, new y8(a9Var, contextX, container, true, options, listener, r5Var), new z8(listener));
            return;
        }
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns because the context is null");
        logInfo.withTag(f7.a);
        logInfo.log();
        listener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable()));
    }

    public static final void requestRewards(@NotNull Context ctx, @Nullable PlaytimeParams params, @NotNull PlaytimeRewardListener listener) {
        ctx.getClass();
        listener.getClass();
        ctx.getClass();
        listener.getClass();
        Context contextX = o.x(ctx);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot request the rewards because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            listener.onUserReceivesRewardError(new PlaytimeRewardResponseError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable()));
            return;
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot request rewards because the context is null");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            listener.onUserReceivesRewardError(new PlaytimeRewardResponseError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable()));
            return;
        }
        w.a(params);
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        char c = cfVar.a.get("m", 0) == 1 ? (char) 2 : (char) 1;
        try {
            c9 c9Var = new c9("request_rewards", d9.PUBLISHER, (Map) null, (HashMap) null, params, 44);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            z4Var.a(contextX, c9Var, null);
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Requesting rewards.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            if (c != 2) {
                z3.b().a(contextX, listener);
            } else {
                PlaytimeRewardResponse.INSTANCE.getClass();
                listener.onUserReceivesReward(PlaytimeRewardResponse.a);
            }
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unexpected error");
            LogTag logTag = f7.a;
            logWarn.withTag(logTag);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo4 = ((JoeLogger) lazy.getValue()).info("Could not request rewards");
            logInfo4.withTag(logTag);
            logInfo4.withData("reason", e.getMessage());
            logInfo4.log();
            listener.onUserReceivesRewardError(new PlaytimeRewardResponseError(new PlaytimeException("Failed to request rewards", e, null, false, null, 28, null)));
        }
    }

    public static final void setTosAccepted(@NotNull Context ctx, @Nullable PlaytimeParams params, @NotNull PlaytimeInitialisationListener listener) {
        ctx.getClass();
        listener.getClass();
        ctx.getClass();
        listener.getClass();
        Context contextX = o.x(ctx);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot set the TOS accepted because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            listener.onInitialisationError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable());
            return;
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot set the TOS accepted because the context is null.");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            listener.onInitialisationError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable());
            return;
        }
        if (!o.q(contextX)) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Cannot set the TOS accepted. Please check with Adjoe team about custom integration.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            listener.onInitialisationError(PlaytimeCustomException.Errors.CUSTOM_INTEGRATION_NOT_ALLOWED.m675getThrowable());
            return;
        }
        JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Accepting the TOS.");
        logInfo4.withTag(f7.a);
        logInfo4.log();
        w.a(params);
        o.a(ctx, params, listener);
    }

    public static final void setUsagePermissionAccepted(@NotNull Context ctx, @NotNull PlaytimeInitialisationListener listener) {
        ctx.getClass();
        listener.getClass();
        ctx.getClass();
        listener.getClass();
        Context contextX = o.x(ctx);
        if (!d6.b.get()) {
            PlaytimeNotInitializedException.Errors errors = PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED;
            String message = errors.getMessage();
            if (message != null) {
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(message);
                logInfo.withTag(f7.a);
                logInfo.log();
            }
            listener.onInitialisationError(errors.m672getThrowable());
            return;
        }
        if (contextX == null) {
            PlaytimeException.Errors errors2 = PlaytimeException.Errors.CONTEXT_IS_NULL;
            String message2 = errors2.getMessage();
            if (message2 != null) {
                JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info(message2);
                logInfo2.withTag(f7.a);
                logInfo2.log();
            }
            listener.onInitialisationError(errors2.m669getThrowable());
            return;
        }
        if (o.q(contextX)) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Accepting the usage permission.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            o.b(contextX, listener);
            return;
        }
        PlaytimeCustomException.Errors errors3 = PlaytimeCustomException.Errors.CUSTOM_INTEGRATION_NOT_ALLOWED;
        String message3 = errors3.getMessage();
        if (message3 != null) {
            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info(message3);
            logInfo4.withTag(f7.a);
            logInfo4.log();
        }
        listener.onInitialisationError(errors3.m675getThrowable());
    }

    public static final void showUsagePermissionScreen(@NotNull Activity activity) throws PlaytimeNotInitializedException {
        activity.getClass();
        a.a(activity, null, null);
    }

    public static final void requestInstalledPartnerApps(@NotNull Context context, @NotNull PlaytimeCampaignListener listener) {
        context.getClass();
        listener.getClass();
        requestInstalledPartnerApps(context, null, listener);
    }

    public static final void requestPartnerApps(@Nullable Context ctx, @Nullable FrameLayout container, @Nullable PlaytimeParams params, @NotNull PlaytimeCampaignListener listener) {
        listener.getClass();
        a.a(ctx, container, b, params, listener, true);
    }

    public static final void requestPartnerApps(@NotNull Context context, @Nullable FrameLayout container, @NotNull PlaytimeCampaignListener listener) {
        context.getClass();
        listener.getClass();
        requestPartnerApps(context, container, (PlaytimeParams) null, listener);
    }

    public static final void setTosAccepted(@NotNull Context context, @NotNull PlaytimeInitialisationListener listener) {
        context.getClass();
        listener.getClass();
        setTosAccepted(context, null, listener);
    }

    public static final void doPayout(@NotNull Context context, @NotNull PlaytimePayoutListener listener) {
        context.getClass();
        listener.getClass();
        doPayout(context, PlaytimeParams.EMPTY, listener);
    }

    public static final void requestRewards(@NotNull Context context, @NotNull PlaytimeRewardListener listener) {
        context.getClass();
        listener.getClass();
        requestRewards(context, null, listener);
    }
}
