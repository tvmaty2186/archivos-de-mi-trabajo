package io.adjoe.core.net;

import android.content.Context;
import android.content.Intent;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r9 extends Lambda implements Function0 {
    public final /* synthetic */ aa a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimeParams c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(aa aaVar, Context context, PlaytimeParams playtimeParams) {
        super(0);
        this.a = aaVar;
        this.b = context;
        this.c = playtimeParams;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PlaytimeException {
        aa aaVar = this.a;
        Context context = this.b;
        PlaytimeParams playtimeParams = this.c;
        aaVar.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(context);
        if (!d6.b.get()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot show catalog because the SDK is not initialized.");
            logInfo.withTag(f7.a);
            logInfo.log();
            throw PlaytimeNotInitializedException.Errors.SDK_NOT_INITIALIZED.m672getThrowable();
        }
        if (contextX == null) {
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Cannot retrieve the catalog intent because the context is null.");
            logInfo2.withTag(f7.a);
            logInfo2.log();
            throw PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable();
        }
        if (!bd.a()) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Cannot request catalog intent on the non-main process.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            throw PlaytimeException.Errors.GET_CATALOG_INTENT_NOT_RUN_IN_MAIN.m669getThrowable();
        }
        w.a(playtimeParams);
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        if (Cif.a(cfVar.a.get("c", ""), cfVar.a.get("f", ""), cfVar.a.get("h", ""))) {
            throw PlaytimeException.Errors.DEVICE_ERROR.m669getThrowable();
        }
        boolean z = cfVar.a.get("ba", false);
        boolean z2 = cfVar.a.get("config_UseHostedBundle", false);
        aa.a(contextX, playtimeParams);
        if (!new File((contextX.getFilesDir().getAbsolutePath() + "/adjoe/ow").concat("/index.html")).exists() && !z && !z2) {
            JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Cannot show the catalog because it is not available.");
            logInfo4.withTag(f7.a);
            logInfo4.log();
            throw PlaytimeException.Errors.CATALOG_NOT_AVAILABLE.m669getThrowable();
        }
        try {
            LogTag logTag = m1.a;
            l1.a(contextX);
            c9 c9Var = new c9("offerwall_show_successful", d9.PUBLISHER, (Map) null, (HashMap) null, playtimeParams, 44);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            z4Var.a(contextX, c9Var, null);
            Intent intent = new Intent(contextX, (Class<?>) AdjoeActivity.class);
            intent.putExtra("suppress-campaign-cutoff", aaVar.a);
            return intent;
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Error creating catalog intent");
            LogTag logTag2 = f7.a;
            logWarn.withTag(logTag2);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo5 = ((JoeLogger) lazy.getValue()).info("Could not create catalog Intent.");
            logInfo5.withTag(logTag2);
            logInfo5.log();
            throw new PlaytimeException(e);
        }
    }
}
