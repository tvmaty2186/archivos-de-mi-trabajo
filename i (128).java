package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import com.appsflyer.AppsFlyerProperties;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.tapjoy.TJKeyValueStorageKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class i {
    public static void a(Context context, int i2, int i3, String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TJKeyValueStorageKt.KEY, "2000058");
            jSONObject.put(AppsFlyerProperties.APP_ID, com.mbridge.msdk.foundation.controller.c.n().b());
            jSONObject.put("dl_type", String.valueOf(i2));
            jSONObject.put("dl_link_type", String.valueOf(i3));
            jSONObject.put("rid", str);
            jSONObject.put("rid_n", str2);
            jSONObject.put(BidResponsedEx.KEY_CID, str3);
            jSONObject.put("tgt_v", m0.x(context));
            jSONObject.put("app_v_n", m0.C(context));
            jSONObject.put("app_v_c", m0.B(context));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a(jSONObject);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                q0.b("ReportControllerDiff", e.getMessage());
            }
        }
    }
}
