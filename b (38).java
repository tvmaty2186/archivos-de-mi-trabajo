package io.adjoe.sdk.internal;

import android.content.Context;
import android.widget.FrameLayout;
import defpackage.dv9;
import io.adjoe.core.net.Cif;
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
import io.adjoe.logger.LogTag;
import java.util.Collections;
import kotlin.Lazy;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends g1 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ PlaytimePartnerApp.ClickListener d;
    public final /* synthetic */ g e;

    public b(g gVar, Context context, FrameLayout frameLayout, PlaytimePartnerApp.ClickListener clickListener) {
        this.e = gVar;
        this.b = context;
        this.c = frameLayout;
        this.d = clickListener;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        Lazy lazy = e7.a;
        JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("JSONObject");
        logDebug.withData("response", jSONObject);
        logDebug.withTag(g.b0);
        logDebug.log();
        String strOptString = jSONObject.optString("TrackingLink", null);
        String strOptString2 = jSONObject.optString("ClickUUID", null);
        boolean zOptBoolean = jSONObject.optBoolean("OpenInBrowser", false);
        if (Cif.a(strOptString, strOptString2)) {
            Exception exc = new Exception(dv9.l(new StringBuilder("An error occurred while executing click for "), this.e.b, " (2)."));
            JoeLogger.Log logInfo = ((JoeLogger) lazy.getValue()).info(exc.getMessage());
            logInfo.withTag(f7.a);
            logInfo.log();
            PlaytimePartnerApp.ClickListener clickListener = this.d;
            if (clickListener != null) {
                clickListener.onError(exc);
            }
            this.e.E.set(false);
            return;
        }
        Context context = this.b;
        td tdVar = fe.b;
        g7 g7VarC = tdVar.a(context).c(this.e.b);
        if (g7VarC == null) {
            g7VarC = new g7();
            g7VarC.a = this.e.b;
        }
        LogTag logTag = o.a;
        g7VarC.d = System.currentTimeMillis();
        g7VarC.f = strOptString2;
        tdVar.a(this.b).b(Collections.singleton(g7VarC));
        xf.a(strOptString, this.c, this.e.b, g7VarC.f3052i, strOptString2, g7VarC.l, pf.CLICK, zOptBoolean, new a(this));
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        try {
            try {
                super.a(x5Var);
                throw null;
            } catch (Exception unused) {
                Exception exc = new Exception("An error occurred while executing the click for " + this.e.b + " (4).");
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(exc.getMessage());
                logInfo.withTag(f7.a);
                logInfo.log();
                PlaytimePartnerApp.ClickListener clickListener = this.d;
                if (clickListener != null) {
                    clickListener.onError(exc);
                }
                this.e.E.set(false);
            }
        } catch (Throwable th) {
            this.e.E.set(false);
            throw th;
        }
    }
}
