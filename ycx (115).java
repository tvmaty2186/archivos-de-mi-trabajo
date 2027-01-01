package com.bytedance.sdk.openadsdk.core.ea;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.openadsdk.core.dv;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dy.ycx.lud;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tn;
import com.facebook.imageutils.TiffUtil;
import defpackage.do3;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private boolean sya;
    private final AtomicInteger ycx = new AtomicInteger(0);
    private dj zb = null;
    private final Runnable dj = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ea.ycx.3
        @Override // java.lang.Runnable
        public void run() {
            ycx.this.ycx();
        }
    };

    public ycx(boolean z) {
        this.sya = false;
        this.sya = z;
    }

    private JSONObject sya() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tcstring", ea.zb(pmi.ycx()));
            jSONObject.put("tcf_gdpr", ea.ycx(pmi.ycx()));
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "eOEghQ+1aMmDT+RJjQW1Ow==", "XOsjkBG9fcKyT8ZIiQK0GFr8LJgQ", TiffUtil.TIFF_TAG_ORIENTATION);
            return jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb() {
        if (!zb.ycx().jc()) {
            ycx(false);
            return;
        }
        int iIncrementAndGet = this.ycx.incrementAndGet();
        if (iIncrementAndGet > 3) {
            ycx(false);
        } else {
            syc.zb().removeCallbacks(this.dj);
            syc.zb().postDelayed(this.dj, iIncrementAndGet * 10000);
        }
    }

    public void ycx() {
        try {
            if (!this.sya) {
                String strZb = ea.zb(pmi.ycx());
                int iYcx = ea.ycx(pmi.ycx());
                if (TextUtils.equals(strZb, ea.dj) && iYcx == ea.lud && zb.ycx().jw()) {
                    ycx(true);
                    return;
                }
            }
            JSONObject jSONObjectSya = sya();
            com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
            final String strYcx = oby.ycx("/api/ad/union/sdk/compliance_status/", false, true);
            djVarZb.sya(strYcx);
            djVarZb.zb("User-Agent", "");
            djVarZb.lud(zb(jSONObjectSya).toString());
            djVarZb.ycx(6);
            djVarZb.zb("compliance_stats");
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.ycx.1
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("compliance_status");
                    ycxVarB.ul(ycx.this.ycx(pmi.ycx()).toString());
                    return ycxVarB;
                }
            });
            djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.ea.ycx.2
                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                    String strDj = zbVar.dj();
                    if (!zbVar.lt() || TextUtils.isEmpty(strDj)) {
                        ycx.this.zb();
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.ycx.2.2
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("compliance_status");
                                ycxVarB.ul(ycx.this.ycx(pmi.ycx()).toString());
                                return ycxVarB;
                            }
                        });
                        if (syaVar != null) {
                            tn.ycx(syaVar.lt());
                            lud.ycx("compliance_status", strYcx, zbVar.ycx(), zbVar.zb(), null, null);
                            return;
                        }
                        return;
                    }
                    try {
                        com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.ycx.2.1
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("compliance_status");
                                ycxVarB.ul(ycx.this.ycx(pmi.ycx()).toString());
                                return ycxVarB;
                            }
                        });
                        tn.zb();
                        JSONObject jSONObject = new JSONObject(strDj);
                        String strYcx2 = dv.ycx(jSONObject.optInt("cypher", -1), jSONObject.optString("message"));
                        if (TextUtils.isEmpty(strYcx2)) {
                            ycx.this.zb();
                            return;
                        }
                        boolean zYcx = ycx.this.ycx(new JSONObject(strYcx2));
                        ycx ycxVar = ycx.this;
                        if (!zYcx) {
                            ycxVar.ycx(false);
                        } else if (!ycxVar.sya || TextUtils.isEmpty(ea.zb().rl())) {
                            ycx.this.ycx(true);
                        } else {
                            ycx.this.ycx(false);
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "eOEghQ+1aMmDT+RJjQW1Ox+8", "VOAfkBCsZsmTTw==", 148);
                        ycx.this.zb();
                    }
                }

                @Override // com.bytedance.sdk.component.ul.ycx.ycx
                public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                    ycx.this.zb();
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.ea.ycx.2.3
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("compliance_status");
                            ycxVarB.ul(ycx.this.ycx(pmi.ycx()).toString());
                            return ycxVarB;
                        }
                    });
                    if (syaVar != null) {
                        tn.ycx(syaVar.lt());
                        lud.ycx("compliance_status", syaVar.lt(), -1, iOException != null ? iOException.getMessage() : null, null, null);
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "eOEghQ+1aMmDT+RJjQW1Ow==", "Ses8gAavfeSPR8dRhRCuK17dOZQXqXo=", 196);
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
        int iFby = zb.ycx().fby();
        if (jSONObject.has("user_compliance_status")) {
            iFby = jSONObject.optInt("user_compliance_status", -1);
            zb.ycx().zb(iFby);
        }
        if (jSONObject.has("user_compliance_status_reason")) {
            zb.ycx().ycx(jSONObject.optString("user_compliance_status_reason", ""));
        }
        if (jSONObject.has("allow_req_time")) {
            zb.ycx().ycx(jSONObject.optLong("allow_req_time", zb.ycx.longValue()));
        }
        return iFby == 1 || iFby == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ycx(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("net_status", com.bytedance.sdk.component.utils.pmi.ycx(context) ? 1 : 0);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/j+QALRsxIs=", "eOEghQ+1aMmDT+RJjQW1Ow==", "XOsjkBG9fcKlUsNPjQ==", 255);
            return jSONObject;
        }
    }
}
