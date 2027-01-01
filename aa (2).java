package io.adjoe.core.net;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeCatalogListener;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeNotInitializedException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.AdjoeActivity;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class aa implements q9 {
    public boolean a;
    public PlaytimeCatalogListener c;
    public final Lazy b = kotlin.a.b(w9.a);
    public final Lazy d = kotlin.a.b(x9.a);

    public final void a(Activity activity, PlaytimeOptions playtimeOptions) {
        Context contextX = io.adjoe.sdk.internal.o.x(activity);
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
        w.a(playtimeOptions.getParams());
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.getClass();
        if (Cif.a(cfVar.a.get("c", ""), cfVar.a.get("h", ""))) {
            throw PlaytimeException.Errors.DEVICE_ERROR.m669getThrowable();
        }
        boolean z = cfVar.a.get("ba", false);
        boolean z2 = cfVar.a.get("config_UseHostedBundle", false);
        a(contextX, playtimeOptions.getParams());
        if (!new File((contextX.getFilesDir().getAbsolutePath() + "/adjoe/ow").concat("/index.html")).exists() && !z && !z2) {
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Cannot show the catalog because it is not available.");
            logInfo3.withTag(f7.a);
            logInfo3.log();
            throw PlaytimeException.Errors.CATALOG_NOT_AVAILABLE.m669getThrowable();
        }
        try {
            LogTag logTag = m1.a;
            l1.a(contextX);
            z3.b().a = playtimeOptions;
            Intent intent = new Intent(contextX, (Class<?>) AdjoeActivity.class);
            intent.putExtra("suppress-campaign-cutoff", this.a);
            activity.startActivity(intent);
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Error launching catalog");
            LogTag logTag2 = f7.a;
            logWarn.withTag(logTag2);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo4 = ((JoeLogger) lazy.getValue()).info("Could not create catalog Intent.");
            logInfo4.withTag(logTag2);
            logInfo4.log();
            throw new PlaytimeException(e);
        }
    }

    public static void a(Context context, PlaytimeParams playtimeParams) {
        try {
            ((z4) z3.G.getValue()).a(context, new c9("first_impression", (d9) null, (Map) null, (HashMap) null, playtimeParams, 46), new r5(q5.BASIC));
        } catch (Exception unused) {
        }
    }
}
