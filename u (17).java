package com.tapjoy;

import defpackage.js1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u {
    public final /* synthetic */ TJAdUnitJSBridge a;

    public u(TJAdUnitJSBridge tJAdUnitJSBridge) {
        this.a = tJAdUnitJSBridge;
    }

    @com.tapjoy.internal.a0
    public void execute(String str, JSONObject jSONObject) {
        StringBuilder sbO = js1.o("ExternalEventHandler -- name=", str, "; data=");
        sbO.append(jSONObject.toString());
        TapjoyLog.d(sbO.toString());
        this.a.invokeJSAdunitMethod(str, jSONObject);
    }
}
