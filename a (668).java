package com.mbridge.msdk.foundation.same.report.campaignreport;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.h;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.tracker.e;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    protected Context a;
    protected h b;

    public a(h hVar) {
        this.b = hVar;
        Context contextD = c.n().d();
        this.a = contextD;
        if (this.b == null || contextD == null) {
            return;
        }
        int iS = m0.s(contextD);
        this.b.c(iS);
        this.b.a(m0.a(this.a, iS));
    }

    public void a() {
        if (this.b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("time", this.b.f());
                jSONObject.put(CampaignEx.JSON_KEY_HB, this.b.i());
                jSONObject.put("fb", this.b.b());
                jSONObject.put("num", this.b.e());
                jSONObject.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, this.b.a());
                jSONObject.put("timeout", this.b.g());
                jSONObject.put("unit_id", this.b.h());
                if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", this.b.d());
                    jSONObject.put("network_str", this.b.c());
                }
                e eVar = new e("2000006");
                eVar.a(0);
                eVar.b(0);
                eVar.a(jSONObject);
                eVar.a(com.mbridge.msdk.foundation.same.report.c.d());
                d.b().e().d(eVar);
            } catch (Throwable unused) {
            }
        }
    }

    public void b(int i2) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.a(i2);
        }
    }

    public void c(int i2) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.b(i2);
        }
    }

    public void b(String str) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.c(str);
        }
    }

    public void a(int i2) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.d(i2);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.b(str);
    }
}
