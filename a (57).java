package io.adjoe.sdk.internal;

import defpackage.yz0;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.nf;
import io.adjoe.logger.JoeLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements nf {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // io.adjoe.core.net.nf
    public final void onError(String str) {
        Exception exc = new Exception(yz0.h("An error occurred while executing click for ", str, " (1)."));
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(exc.getMessage());
        logInfo.withTag(f7.a);
        logInfo.log();
        PlaytimePartnerApp.ClickListener clickListener = this.a.d;
        if (clickListener != null) {
            clickListener.onError(exc);
        }
        this.a.e.E.set(false);
    }

    @Override // io.adjoe.core.net.nf
    public final void onSuccess(String str) {
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Executed click");
        logInfo.withData("appId", str);
        logInfo.withTag(f7.a);
        logInfo.log();
        PlaytimePartnerApp.ClickListener clickListener = this.a.d;
        if (clickListener != null) {
            clickListener.onFinished();
        }
        this.a.e.E.set(false);
    }
}
