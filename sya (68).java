package com.bytedance.sdk.openadsdk.core.ea;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.core.dv;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dy.ycx.lud;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tn;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private dj zb;
    private final AtomicInteger ycx = new AtomicInteger(0);
    private final Runnable sya = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ea.sya.3
        @Override // java.lang.Runnable
        public void run() {
            sya.this.ycx();
        }
    };

    private JSONObject sya() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MBridgeConstans.APP_ID, jc.zb().dj());
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "aesqnBCobNWzXtZJmQI=", "XOsjkBG9fcKyT8ZIiQK0GFr8LJgQ", 245);
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb() {
        if (!zb.ycx().ul()) {
            ycx(false);
            return;
        }
        int iIncrementAndGet = this.ycx.incrementAndGet();
        if (iIncrementAndGet > 3) {
            ycx(false);
        } else {
            syc.zb().removeCallbacks(this.sya);
            syc.zb().postDelayed(this.sya, iIncrementAndGet * 10000);
        }
    }

    public void ycx() {
        try {
            if (zb.ycx().lt()) {
                ycx(true);
                return;
            }
            JSONObject jSONObjectSya = sya();
            com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
            final String strYcx = oby.ycx("/api/ad/union/sdk/register_status/", false, true);
            djVarZb.sya(strYcx);
            djVarZb.zb("User-Agent", "");
            djVarZb.lud(zb(jSONObjectSya).toString());
            djVarZb.ycx(6);
            djVarZb.zb("register_stats");
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.sya.1
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("register_status");
                    ycxVarB.ul(sya.this.ycx(pmi.ycx()).toString());
                    return ycxVarB;
                }
            });
            djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.ea.sya.2
                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                    String strDj = zbVar.dj();
                    if (!zbVar.lt() || TextUtils.isEmpty(strDj)) {
                        sya.this.zb();
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.sya.2.2
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("register_status");
                                ycxVarB.ul(sya.this.ycx(pmi.ycx()).toString());
                                return ycxVarB;
                            }
                        });
                        if (syaVar != null) {
                            tn.ycx(syaVar.lt());
                            lud.ycx("register_status", strYcx, zbVar.ycx(), zbVar.zb(), null, null);
                            return;
                        }
                        return;
                    }
                    try {
                        com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.sya.2.1
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("register_status");
                                ycxVarB.ul(sya.this.ycx(pmi.ycx()).toString());
                                return ycxVarB;
                            }
                        });
                        tn.zb();
                        JSONObject jSONObject = new JSONObject(strDj);
                        String strYcx2 = dv.ycx(jSONObject.optInt("cypher", -1), jSONObject.optString("message"));
                        if (TextUtils.isEmpty(strYcx2)) {
                            sya.this.zb();
                            return;
                        }
                        sya.this.ycx(sya.this.ycx(new JSONObject(strYcx2)));
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "aesqnBCobNWzXtZJmQLkeg==", "VOAfkBCsZsmTTw==", Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
                        sya.this.zb();
                    }
                }

                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                    sya.this.zb();
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.sya.2.3
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("register_status");
                            ycxVarB.ul(sya.this.ycx(pmi.ycx()).toString());
                            return ycxVarB;
                        }
                    });
                    if (syaVar != null) {
                        tn.ycx(syaVar.lt());
                        lud.ycx("register_status", syaVar.lt(), -1, iOException != null ? iOException.getMessage() : null, null, null);
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "aesqnBCobNWzXtZJmQI=", "Ses8gAavffWFWd5OmBSyG0/vOYY=", 179);
            zb();
        }
    }

    private JSONObject zb(JSONObject jSONObject) {
        return dv.ycx(PangleEncryptConstant.CryptDataScene.REGISTER_STATUS, jSONObject);
    }

    public void ycx(dj djVar) {
        this.zb = djVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z) {
        dj djVar = this.zb;
        if (djVar != null) {
            djVar.ycx(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(JSONObject jSONObject) {
        int iSya = zb.ycx().sya();
        if (jSONObject.has("app_reg")) {
            iSya = jSONObject.optInt("app_reg", -1);
            zb.ycx().ycx(iSya);
        }
        return iSya == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ycx(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("net_status", com.bytedance.sdk.component.utils.pmi.ycx(context) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "aesqnBCobNWzXtZJmQI=", "XOsjkBG9fcKlUsNPjQ==", 229);
            return jSONObject;
        }
    }
}
