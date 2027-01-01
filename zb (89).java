package com.bytedance.sdk.openadsdk.core.ry.dj;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.dy;
import com.bytedance.adsdk.ugeno.core.ry;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.dj.sya;
import com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb implements dy, ycx.InterfaceC0108ycx {
    protected static int ycx = 8;
    private final tn dj;
    private float dy;
    private com.bytedance.sdk.openadsdk.core.ry.ul.ycx ea;
    private String fby;
    private boolean htf = true;
    private final com.bytedance.sdk.openadsdk.core.ry.ul.zb jc;
    private JSONObject jw;
    private String lt;
    private final com.bytedance.sdk.openadsdk.core.ry.fby.ycx lud;
    private String ok;
    private long pmi;
    private View ry;
    private final Activity sya;
    private float syc;
    private long uh;
    private String ul;
    private float wie;
    private float xkz;
    private ycx zb;

    public zb(Activity activity, tn tnVar, com.bytedance.sdk.openadsdk.core.ry.fby.ycx ycxVar, String str, com.bytedance.sdk.openadsdk.core.ry.ul.zb zbVar) {
        this.sya = activity;
        this.ok = str;
        this.dj = tnVar;
        this.jc = zbVar;
        this.lud = ycxVar;
    }

    private void ycx(ry ryVar, tn tnVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", this.xkz);
            jSONObject.put("down_y", this.syc);
            jSONObject.put("down_time", this.pmi);
            jSONObject.put("up_x", this.dy);
            jSONObject.put("up_y", this.wie);
            jSONObject.put("up_time", this.uh);
            View viewEa = ryVar.ycx().ea();
            int i2 = 1;
            if (viewEa != null) {
                JSONObject jSONObject2 = new JSONObject();
                int[] iArr = new int[2];
                float width = viewEa.getWidth();
                float height = viewEa.getHeight();
                viewEa.getLocationOnScreen(iArr);
                float f = iArr[0];
                float f2 = iArr[1];
                jSONObject2.put(TJAdUnitConstants.String.WIDTH, width);
                jSONObject2.put(TJAdUnitConstants.String.HEIGHT, height);
                jSONObject2.put(TtmlNode.LEFT, f);
                jSONObject2.put("top", f2);
                jSONObject.put("rectInfo", jSONObject2);
            }
            View view = this.ry;
            if (view != null) {
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jSONObject.put("button_x", iArr2[0]);
                jSONObject.put("button_y", iArr2[1]);
                jSONObject.put("button_width", this.ry.getWidth());
                jSONObject.put("button_height", this.ry.getHeight());
            }
            View viewFindViewById = this.sya.findViewById(R.id.content);
            if (viewFindViewById != null) {
                int[] iArr3 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr3);
                jSONObject.put("ad_x", iArr3[0]);
                jSONObject.put("ad_y", iArr3[1]);
                jSONObject.put(TJAdUnitConstants.String.WIDTH, viewFindViewById.getWidth());
                jSONObject.put(TJAdUnitConstants.String.HEIGHT, viewFindViewById.getHeight());
            }
            jSONObject.put("click_area_type", ryVar.ycx().kgy());
            jSONObject.put("brick_id", ryVar.ycx().rmy());
            jSONObject.put("endcard_id", this.lt);
            jSONObject.put("click_scence", 2);
            if (!this.htf) {
                i2 = 2;
            }
            jSONObject.put("user_behavior_type", i2);
            com.bytedance.sdk.openadsdk.core.ry.ul.ycx ycxVar = this.ea;
            if (ycxVar != null) {
                jSONObject.put("endcard_type", ycxVar.ycx());
            }
            sya.ycx(tnVar, this.ok, "click", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJsyYRJ1k+I", "bskomyaybcSBWNN0ghesKU/rPw==", "SOsjkSCwYMSLb8FYggU=", 238);
        }
    }

    private void zb() {
        int iLiq = this.dj.liq();
        if (iLiq != 2 && iLiq != 3) {
            if (iLiq == 4) {
                dj.ycx(this.sya, this.ok).ycx(this.dj);
                return;
            } else {
                if (iLiq != 5) {
                    return;
                }
                oby.zb(this.sya, this.dj.pyn());
                return;
            }
        }
        if (iLiq == 3) {
            String strKh = this.dj.kh();
            if (!TextUtils.isEmpty(strKh) && strKh.contains("play.google.com/store")) {
                if (com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb.ycx(this.sya, strKh, strKh.substring(strKh.indexOf("?id=") + 4), this.ok, this.dj)) {
                    return;
                }
            }
        }
        Activity activity = this.sya;
        tn tnVar = this.dj;
        int iYcx = oby.ycx(this.ok);
        String str = this.ok;
        yzp.ycx(activity, tnVar, iYcx, null, null, str, dj.ycx(this.sya, str), true, 0);
    }

    public void ycx() {
        if (this.dj == null) {
            this.jc.ycx(1, "material is null", "net");
            return;
        }
        if (this.lud == null) {
            this.jc.ycx(1, "material ugen template is null", "net");
            return;
        }
        this.zb = new ycx(this.sya);
        this.fby = this.lud.sya();
        this.lt = this.lud.ycx();
        this.ul = this.lud.zb();
        this.jw = this.dj.ry(true);
        this.jc.ycx(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
        com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx().ycx(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.fby, this.lt, this.ul, "", new com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.ry.dj.zb.1
            @Override // com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx
            public void ycx(JSONObject jSONObject, String str) {
                zb zbVar = zb.this;
                zbVar.ycx(jSONObject, zbVar.jw);
                zb.this.jc.zb(str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ycx.zb.ycx
            public void ycx(int i2, String str, String str2) {
                zb.this.jc.ycx(i2, str, str2);
            }
        });
    }

    public void ycx(View view) {
        this.ry = view;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.ry.ul.ycx ycxVar) {
        this.ea = ycxVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONObject jSONObject, JSONObject jSONObject2) {
        this.zb.ycx((ycx.InterfaceC0108ycx) this);
        this.zb.ycx((dy) this);
        this.jc.ycx();
        this.zb.ycx(jSONObject, jSONObject2, new com.bytedance.sdk.openadsdk.core.ry.ul.dj() { // from class: com.bytedance.sdk.openadsdk.core.ry.dj.zb.2
            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.dj
            public void ycx(int i2, String str) {
                if (zb.this.jc != null) {
                    zb.this.jc.ycx(i2, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.dj
            public void ycx(com.bytedance.adsdk.ugeno.zb.sya<View> syaVar) {
                if (zb.this.jc != null) {
                    zb.this.jc.ycx(syaVar);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.dj.ycx.InterfaceC0108ycx
    public void ycx(ry ryVar) {
        String strOptString = ryVar.sya().optString("type");
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                if (this.sya != null && !TextUtils.isEmpty(pmi.dj().dc())) {
                    if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                        IABLandingPageActivity.ycx(this.sya, this.dj, this.ok);
                        break;
                    } else {
                        TTWebsiteActivity.ycx(this.sya, this.dj, this.ok);
                        break;
                    }
                }
                break;
            case "close":
                com.bytedance.sdk.openadsdk.core.ry.ul.ycx ycxVar = this.ea;
                if (ycxVar != null) {
                    ycxVar.zb();
                    break;
                }
                break;
            case "creative":
                if (this.sya != null && this.dj != null) {
                    zb();
                    ComponentCallbacks2 componentCallbacks2 = this.sya;
                    if (componentCallbacks2 instanceof com.bytedance.sdk.openadsdk.core.syc.dj.zb) {
                        ((com.bytedance.sdk.openadsdk.core.syc.dj.zb) componentCallbacks2).ui();
                    }
                    ycx(ryVar, this.dj);
                    break;
                }
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.dy
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.pmi = System.currentTimeMillis();
            this.xkz = motionEvent.getRawX();
            this.syc = motionEvent.getRawY();
            this.htf = true;
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            if (Math.abs(motionEvent.getRawX() - this.xkz) >= ycx || Math.abs(motionEvent.getRawY() - this.syc) >= ycx) {
                this.htf = false;
                return;
            }
            return;
        }
        this.dy = motionEvent.getRawX();
        this.wie = motionEvent.getRawY();
        if (Math.abs(this.dy - this.xkz) >= ycx || Math.abs(this.wie - this.syc) >= ycx) {
            this.htf = false;
        }
        this.uh = System.currentTimeMillis();
    }
}
