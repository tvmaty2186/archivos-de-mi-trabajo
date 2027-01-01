package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends n1 {
    public static final /* synthetic */ int o = 0;
    public boolean n;

    public static void g(q qVar) {
        super.cancel();
    }

    @Override // com.facebook.internal.n1
    public final Bundle c(String str) {
        Bundle bundleE = g1.E(Uri.parse(str).getQuery());
        String string = bundleE.getString("bridge_args");
        bundleE.remove("bridge_args");
        if (!g1.y(string)) {
            try {
                bundleE.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", f.a(new JSONObject(string)));
            } catch (JSONException unused) {
                com.facebook.j0 j0Var = com.facebook.j0.a;
            }
        }
        String string2 = bundleE.getString("method_results");
        bundleE.remove("method_results");
        if (!g1.y(string2)) {
            try {
                bundleE.putBundle("com.facebook.platform.protocol.RESULT_ARGS", f.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                com.facebook.j0 j0Var2 = com.facebook.j0.a;
            }
        }
        bundleE.remove("version");
        bundleE.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", z0.l());
        return bundleE;
    }

    @Override // com.facebook.internal.n1, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        WebDialog$setUpWebView$1 webDialog$setUpWebView$1 = this.d;
        if (!this.k || this.f918i || webDialog$setUpWebView$1 == null || !webDialog$setUpWebView$1.isShown()) {
            super.cancel();
        } else {
            if (this.n) {
                return;
            }
            this.n = true;
            webDialog$setUpWebView$1.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
            new Handler(Looper.getMainLooper()).postDelayed(new com.appsflyer.a(this, 4), 1500L);
        }
    }
}
