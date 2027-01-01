package io.adjoe.sdk.internal;

import android.content.Context;
import android.widget.FrameLayout;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.fe;
import io.adjoe.core.net.g1;
import io.adjoe.core.net.g7;
import io.adjoe.core.net.pf;
import io.adjoe.core.net.td;
import io.adjoe.core.net.x5;
import io.adjoe.core.net.xf;
import io.adjoe.logger.JoeLogger;
import java.util.Collections;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimePartnerApp.ViewListener c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ g e;

    public e(g gVar, Context context, PlaytimePartnerApp.ViewListener viewListener, FrameLayout frameLayout) {
        this.e = gVar;
        this.b = context;
        this.c = viewListener;
        this.d = frameLayout;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("JSONObject");
        logDebug.withData("response", jSONObject);
        logDebug.withTag(g.b0);
        logDebug.log();
        String strOptString = jSONObject.optString("ViewUUID", null);
        String strOptString2 = jSONObject.optString("TrackingLink", null);
        if (strOptString != null) {
            Context context = this.b;
            td tdVar = fe.b;
            g7 g7VarC = tdVar.a(context).c(this.e.b);
            if (g7VarC == null) {
                g7VarC = new g7();
                g7VarC.a = this.e.b;
            }
            g7VarC.g = strOptString;
            tdVar.a(this.b).b(Collections.singleton(g7VarC));
            this.e.D.set(true);
            JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info("Executed view");
            logInfo.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.e.b);
            logInfo.withTag(f7.a);
            logInfo.log();
            PlaytimePartnerApp.ViewListener viewListener = this.c;
            if (viewListener != null) {
                viewListener.onFinished();
            }
        } else {
            JoeLogger.Log logInfo2 = ((JoeLogger) lazy.getValue()).info("An error occurred while executing the view (1)");
            logInfo2.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.e.b);
            logInfo2.withTag(f7.a);
            logInfo2.log();
            PlaytimePartnerApp.ViewListener viewListener2 = this.c;
            if (viewListener2 != null) {
                viewListener2.onError();
            }
        }
        this.e.F.set(false);
        if (strOptString2 != null) {
            xf.a(strOptString2, this.d, this.e.b, null, null, null, pf.VIEW, false, null);
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(String str) {
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Received string response for view");
        logDebug.withData("response", str);
        logDebug.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.e.b);
        logDebug.withTag(g.b0);
        logDebug.log();
        this.e.D.set(true);
        JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info("Executed view");
        logInfo.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.e.b);
        logInfo.withTag(f7.a);
        logInfo.log();
        PlaytimePartnerApp.ViewListener viewListener = this.c;
        if (viewListener != null) {
            viewListener.onFinished();
        }
        this.e.F.set(false);
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        try {
            try {
                super.a(x5Var);
                throw null;
            } catch (Exception unused) {
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("An error occurred while executing the view (3)");
                logInfo.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.e.b);
                logInfo.withTag(f7.a);
                logInfo.log();
                PlaytimePartnerApp.ViewListener viewListener = this.c;
                if (viewListener != null) {
                    viewListener.onError();
                }
                this.e.F.set(false);
            }
        } catch (Throwable th) {
            this.e.F.set(false);
            throw th;
        }
    }
}
