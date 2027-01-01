package com.bytedance.sdk.openadsdk.core.ry.lt;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.ry;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.uh;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private com.bytedance.adsdk.ugeno.zb.sya dj;
    private JSONArray dy;
    private JSONObject ea;
    private final tn fby;
    private com.bytedance.sdk.openadsdk.core.widget.lt jc;
    private final String jw;
    private com.bytedance.adsdk.ugeno.zb.sya lud;
    private final JSONObject ok;
    private boolean ry;
    private com.bytedance.adsdk.ugeno.zb.sya sya;
    private boolean syc;
    private final Context ul;
    private boolean xkz;
    private int ycx = -1;
    private int zb = -1;
    private final String lt = "UGenSwiperEvent";

    public lud(Context context, tn tnVar, String str, JSONObject jSONObject) {
        this.ul = context;
        this.fby = tnVar;
        this.jw = str;
        this.ok = jSONObject;
    }

    public JSONObject dj() {
        return this.ea;
    }

    public void sya() {
        int i2;
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.lud;
        if (!(syaVar instanceof com.bytedance.adsdk.ugeno.dj) || (i2 = this.ycx) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.dj) syaVar).ycx(i2 + 1);
    }

    public boolean ycx(ry ryVar) {
        JSONObject jSONObjectOptJSONObject;
        this.ea = null;
        int i2 = this.zb;
        if (i2 != -1 && i2 != 0) {
            try {
                JSONObject jSONObjectSya = ryVar.sya();
                if (jSONObjectSya != null && (jSONObjectOptJSONObject = jSONObjectSya.optJSONObject("related_dpa_click")) != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableOpenExternalUrl");
                    int iOptInt = jSONObjectOptJSONObject.optInt("landingStyle");
                    if (zOptBoolean && iOptInt != -1) {
                        if (this.dy != null) {
                            String strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObjectOptJSONObject.optString("url"), this.dy.optJSONObject(this.zb));
                            String strYcx2 = com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObjectOptJSONObject.optString("fallback_url"), this.dy.optJSONObject(this.zb));
                            jSONObjectOptJSONObject.put("url", strYcx);
                            jSONObjectOptJSONObject.put("fallback_url", strYcx2);
                            ycx(jSONObjectOptJSONObject, this.dy.optJSONObject(this.zb));
                        }
                        ycx(jSONObjectOptJSONObject, ryVar.ycx().ea());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzCrYNeFWPJLiR+0", "VOAhjDCrYNeFWPRRhRKrDU3rI4E=", 215);
                htf.sya("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    public void zb() {
        int i2;
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.lud;
        if (!(syaVar instanceof com.bytedance.adsdk.ugeno.dj) || (i2 = this.ycx) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.dj) syaVar).ycx(i2 - 1);
    }

    public void ycx(com.bytedance.adsdk.ugeno.zb.sya<View> syaVar) {
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud = syaVar.lud("swiperLayout");
        this.lud = syaVarLud;
        if (syaVarLud instanceof com.bytedance.adsdk.ugeno.dj) {
            this.dy = this.ok.optJSONArray("dpa_data");
            this.sya = syaVar.lud("swiperLeftArrow");
            this.dj = syaVar.lud("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.dj) this.lud).ycx(new com.bytedance.adsdk.ugeno.ul.sya() { // from class: com.bytedance.sdk.openadsdk.core.ry.lt.lud.1
                @Override // com.bytedance.adsdk.ugeno.ul.sya
                public void ycx(boolean z, int i2, int i3, boolean z2, boolean z3) {
                    lud.this.zb = i2;
                    lud.this.ycx = i3;
                    lud.this.ry = z;
                    lud.this.xkz = z2;
                    lud.this.syc = z3;
                    lud.this.ycx(z, z2, z3);
                    lud.this.ycx(i2);
                }

                @Override // com.bytedance.adsdk.ugeno.ul.sya
                public void ycx(boolean z, int i2, float f, int i3) {
                }

                @Override // com.bytedance.adsdk.ugeno.ul.sya
                public void ycx(boolean z, int i2) {
                }
            });
        }
    }

    public void ycx() {
        ycx(this.ry, this.xkz, this.syc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z, boolean z2, boolean z3) {
        com.bytedance.adsdk.ugeno.zb.sya syaVar = this.sya;
        if (syaVar == null || this.dj == null) {
            return;
        }
        View viewEa = syaVar.ea();
        View viewEa2 = this.dj.ea();
        JSONArray jSONArray = this.dy;
        if (jSONArray != null && jSONArray.length() == 1) {
            viewEa.setVisibility(8);
            viewEa2.setVisibility(8);
            return;
        }
        if (z) {
            return;
        }
        if (z2) {
            if (viewEa instanceof TextView) {
                ycx((TextView) viewEa, 90);
            }
            if (viewEa2 instanceof TextView) {
                ycx((TextView) viewEa2, 255);
                return;
            }
            return;
        }
        if (z3) {
            if (viewEa instanceof TextView) {
                ycx((TextView) viewEa, 255);
            }
            if (viewEa2 instanceof TextView) {
                ycx((TextView) viewEa2, 90);
                return;
            }
            return;
        }
        if (viewEa instanceof TextView) {
            ycx((TextView) viewEa, 255);
        }
        if (viewEa2 instanceof TextView) {
            ycx((TextView) viewEa2, 255);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzCrYNeFWPJLiR+0", "SOsjkSC9e8iVWdJRvxmvPw==", 145);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.fby, this.jw, "carousel_show", jSONObject);
    }

    private void ycx(TextView textView, int i2) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i2, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.widget.lt ltVar) {
        this.jc = ltVar;
    }

    private void ycx(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
        this.ea = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.ea.putOpt(next, com.bytedance.adsdk.ugeno.dj.zb.ycx((String) this.ea.opt(next), jSONObject2));
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzCrYNeFWPJLiR+0", "S+8/hgafZc6DQf5Tih4=", 235);
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.ea);
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzCrYNeFWPJLiR+0", "S+8/hgafZc6DQf5Tih4=", PsExtractor.VIDEO_STREAM_MASK);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[RETURN] */
    private boolean ycx(int i2, String str, String str2) {
        if (i2 == 1) {
            if (!pmi.ycx(str)) {
                return false;
            }
        } else if (i2 != 2) {
            if (i2 == 3) {
                if (!pmi.ycx(str)) {
                    return false;
                }
            }
        } else if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || !pmi.ycx(str2)) {
            return false;
        }
        return true;
    }

    private void ycx(JSONObject jSONObject, View view) {
        if (ycx(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            uh.ycx(ycx(view), this.ul instanceof Activity, jSONObject, this.fby, this.jw, oby.ycx(this.jw), null, this.jc);
        }
    }

    private Context ycx(View view) {
        Activity activityYcx = view != null ? com.bytedance.sdk.component.utils.zb.ycx(view) : null;
        return activityYcx == null ? this.ul : activityYcx;
    }
}
