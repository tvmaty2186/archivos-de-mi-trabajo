package io.adjoe.core.net;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import defpackage.vya;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponse;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import io.adjoe.sdk.custom.PlaytimeCustomException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a9 {
    public final boolean a;

    public a9(boolean z) {
        this.a = z;
    }

    public final void a(Context context, FrameLayout frameLayout, r5 r5Var, PlaytimeParams playtimeParams, PlaytimeCampaignListener playtimeCampaignListener, boolean z) {
        playtimeCampaignListener.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(context);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns, because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable()));
            return;
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns because the context is null");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable()));
            return;
        }
        if (frameLayout == null && z) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns, because the container is null.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeException.Errors.CONTAINER_IS_NULL.m669getThrowable()));
            return;
        }
        if (!bd.a()) {
            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns on the non-main process.");
            logInfo4.withTag(f7.a);
            logInfo4.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeCustomException.Errors.REQUEST_PARTNER_APPS_NOT_IN_MAIN.m675getThrowable()));
            return;
        }
        if (!this.a && !io.adjoe.sdk.internal.o.q(contextX)) {
            JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns. Please check with adjoe team about custom integration.");
            logInfo5.withTag(f7.a);
            logInfo5.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeCustomException.Errors.CUSTOM_INTEGRATION_NOT_ALLOWED.m675getThrowable()));
            return;
        }
        w.a(playtimeParams);
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        if (cfVar.a.get("m", 0) == 1) {
            PlaytimeCampaignResponse.INSTANCE.getClass();
            playtimeCampaignListener.onCampaignsReceived(PlaytimeCampaignResponse.b);
        } else {
            ((JoExecutorScope) g9.a.getValue()).io(new x8(contextX, frameLayout, r5Var, playtimeParams, playtimeCampaignListener, z));
        }
    }

    public final void a(Context context, r5 r5Var, PlaytimeParams playtimeParams, PlaytimeCampaignListener playtimeCampaignListener) {
        context.getClass();
        playtimeCampaignListener.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(context);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot get installed campaigns because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable()));
            return;
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot get installed campaigns because the context is null");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable()));
            return;
        }
        if (!this.a && !io.adjoe.sdk.internal.o.q(contextX)) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Cannot get installed campaigns. Please check with Adjoe team about custom integration.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            playtimeCampaignListener.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeCustomException.Errors.CUSTOM_INTEGRATION_NOT_ALLOWED.m675getThrowable()));
            return;
        }
        w.a(playtimeParams);
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        if (cfVar.a.get("m", 0) == 1) {
            PlaytimeCampaignResponse.INSTANCE.getClass();
            playtimeCampaignListener.onCampaignsReceived(PlaytimeCampaignResponse.b);
        } else {
            ((JoExecutorScope) g9.a.getValue()).io(new t8(contextX, r5Var, playtimeParams, playtimeCampaignListener));
        }
    }

    public final void a(Activity activity, yc ycVar, zc zcVar) throws PlaytimeNotInitializedException {
        activity.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(activity);
        if (contextX == null) {
            PlaytimeException.Errors errors = PlaytimeException.Errors.CONTEXT_IS_NULL;
            String message = errors.getMessage();
            if (message != null) {
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(message);
                logInfo.withTag(f7.a);
                logInfo.log();
            }
            if (zcVar != null) {
                zcVar.invoke(errors.m669getThrowable());
                return;
            }
            return;
        }
        if (!d6.b.get()) {
            PlaytimeNotInitializedException.Errors errors2 = PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED;
            String message2 = errors2.getMessage();
            if (message2 != null) {
                JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info(message2);
                logInfo2.withTag(f7.a);
                logInfo2.log();
            }
            if (zcVar != null) {
                zcVar.invoke(errors2.m672getThrowable());
            }
            throw errors2.m672getThrowable();
        }
        if (!this.a && !io.adjoe.sdk.internal.o.q(contextX)) {
            PlaytimeCustomException.Errors errors3 = PlaytimeCustomException.Errors.CUSTOM_INTEGRATION_NOT_ALLOWED;
            String message3 = errors3.getMessage();
            if (message3 != null) {
                JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info(message3);
                logInfo3.withTag(f7.a);
                logInfo3.log();
            }
            if (zcVar != null) {
                zcVar.invoke(errors3.m675getThrowable());
                return;
            }
            return;
        }
        if (io.adjoe.sdk.internal.o.t(contextX)) {
            PlaytimeException.Errors errors4 = PlaytimeException.Errors.USAGE_PERMISSION_ALREADY_GIVEN;
            String message4 = errors4.getMessage();
            if (message4 != null) {
                JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info(message4);
                logInfo4.withTag(f7.a);
                logInfo4.log();
            }
            if (zcVar != null) {
                zcVar.invoke(errors4.m669getThrowable());
                return;
            }
            return;
        }
        JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("Showing the usage permission screen.");
        logInfo5.withTag(f7.a);
        logInfo5.log();
        new cg().a(activity, new vya(6, ycVar));
    }

    public static final void a(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }
}
