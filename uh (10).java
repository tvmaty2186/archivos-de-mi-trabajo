package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.tru;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.utils.oby;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class uh implements com.bytedance.sdk.openadsdk.core.jc.dy, com.bytedance.sdk.openadsdk.core.ry.sya.dj.ycx, com.bytedance.sdk.openadsdk.core.ry.sya.ycx, tru {
    private final com.bytedance.sdk.openadsdk.core.lt.sya dj;
    private boolean ea;
    private int fby;
    private boolean jc;
    private kgy lt;
    private final com.bytedance.sdk.openadsdk.core.sya.ycx lud;
    private final com.bytedance.sdk.openadsdk.core.ry.sya.zb sya;
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;
    private final ycx zb;
    private int ul = 0;
    private int jw = 1;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        int dj();

        void lt();

        void lud();

        void sya();

        void ycx();

        void zb();
    }

    public uh(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, ycx ycxVar) {
        this.ycx = zbVar;
        this.zb = ycxVar;
        this.dj = new com.bytedance.sdk.openadsdk.core.lt.sya(zbVar.yzp) { // from class: com.bytedance.sdk.openadsdk.core.widget.uh.1
            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                uh.this.ycx(z);
            }
        };
        com.bytedance.sdk.openadsdk.core.ry.sya.zb zbVar2 = new com.bytedance.sdk.openadsdk.core.ry.sya.zb(zbVar.oby, zbVar.zb, true);
        this.sya = zbVar2;
        zbVar2.ycx((com.bytedance.sdk.openadsdk.core.jc.dy) this);
        zbVar2.ycx((com.bytedance.sdk.openadsdk.core.ry.sya.ycx) this);
        com.bytedance.sdk.openadsdk.core.ry.sya.sya syaVarYcx = zbVar2.ycx();
        if (syaVarYcx instanceof com.bytedance.sdk.openadsdk.core.ry.sya.dj) {
            com.bytedance.sdk.openadsdk.core.ry.sya.dj djVar = (com.bytedance.sdk.openadsdk.core.ry.sya.dj) syaVarYcx;
            djVar.ycx((com.bytedance.sdk.openadsdk.core.ry.sya.dj.ycx) this);
            kgy kgyVarLud = djVar.lud();
            this.lt = kgyVarLud;
            if (kgyVarLud != null) {
                kgyVarLud.ycx((tru) this);
                this.lt.zb(zbVar.zb.lud());
            }
        }
        Context context = zbVar.oby;
        tn tnVar = zbVar.zb;
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar2 = new com.bytedance.sdk.openadsdk.core.sya.ycx(context, tnVar, tnVar.lud(), oby.zb(zbVar.zb));
        this.lud = ycxVar2;
        ycxVar2.ycx(com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), zbVar.zb.lud()));
        HashMap map = new HashMap();
        if (av.zb(zbVar.zb)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 2);
        }
        ycxVar2.ycx(map);
    }

    private boolean ea() {
        return this.dj.isAttachedToWindow() && this.dj.getVisibility() == 0;
    }

    private void jc() {
        this.ul++;
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.sya();
        }
        ycx(true);
        kgy kgyVar = this.lt;
        if (kgyVar != null) {
            kgyVar.ycx("popupDidShow", (JSONObject) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            ycx ycxVar2 = this.zb;
            if (ycxVar2 != null) {
                jSONObject2.put("click_countdown_remaining", Math.max(ycxVar2.dj(), 0));
            }
            jSONObject2.put("popup_sequence", this.ul);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9", "bv0ohyq4ZcKhWdx5hRCsJ1w=", "VOAenQyr", 327);
            com.bytedance.sdk.component.utils.htf.sya("UserIdleAskDialog", e.getMessage());
        }
        tn tnVar = this.ycx.zb;
        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, tnVar.lud(), "show_popup", jSONObject);
    }

    private void ok() {
        this.dj.setVisibility(8);
    }

    private boolean zb(Activity activity) {
        if (!this.dj.isAttachedToWindow()) {
            Window window = activity.getWindow();
            if (window == null) {
                this.ea = false;
                return false;
            }
            this.ea = true;
            window.addContentView(this.dj, new WindowManager.LayoutParams(-1, -1));
        }
        this.dj.setVisibility(0);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public long dj() {
        return 0L;
    }

    public void fby() {
        this.jc = true;
        ViewParent parent = this.dj.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.dj);
        }
        com.bytedance.sdk.openadsdk.core.ry.sya.zb zbVar = this.sya;
        if (zbVar != null) {
            zbVar.dj();
        }
    }

    public boolean jw() {
        if (this.jc || !ea()) {
            return false;
        }
        p_();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public int lud() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tru
    public void p_() {
        if (this.jc || !ea()) {
            return;
        }
        ok();
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.zb();
        }
        ycx(false);
        kgy kgyVar = this.lt;
        if (kgyVar != null) {
            kgyVar.ycx("popupDidDismiss", (JSONObject) null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tru
    public int q_() {
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            return ycxVar.dj();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tru
    public void r_() {
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.lud();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.tru
    public void s_() {
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            ycxVar.lt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public long sya() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tru
    public void t_() {
        this.jw = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.dj.ycx
    public void ul() {
        if (this.fby != 1) {
            return;
        }
        this.fby = 3;
        View viewSya = this.sya.sya();
        if (viewSya != null) {
            ViewGroup viewGroup = (ViewGroup) viewSya.getParent();
            if (viewGroup != null) {
                if (viewGroup == this.dj) {
                    return;
                } else {
                    viewGroup.removeView(viewSya);
                }
            }
            if (this.dj != null) {
                viewSya.setVisibility(0);
                this.dj.addView(viewSya, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public boolean ycx(Activity activity) {
        if (!this.jc && activity != null && !activity.isFinishing()) {
            if (this.fby == 3 && this.jw == 2) {
                if (this.dj.isAttachedToWindow() && this.dj.getVisibility() == 0) {
                    return true;
                }
                if (zb(activity)) {
                    jc();
                    return true;
                }
            }
            try {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("webview_status", this.fby);
                jSONObject.put("js_finish", this.jw);
                jSONObject.put("has_window", this.ea ? 1 : 0);
                map.put("pag_json_data", jSONObject.toString());
                tn tnVar = this.ycx.zb;
                com.bytedance.sdk.openadsdk.dj.sya.ycx("show_popup_fail", tnVar, tnVar.lud(), map);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9", "bv0ohyq4ZcKhWdx5hRCsJ1w=", "T/w0pguzfg==", 444);
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void lt() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.tru
    public void o_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void zb(int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public boolean zb(JSONObject jSONObject) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void zb() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(boolean z, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public boolean ycx(JSONObject jSONObject) {
        return false;
    }

    public void ycx(ViewGroup viewGroup) {
        View viewSya = this.sya.sya();
        if (viewSya == null) {
            return;
        }
        viewSya.setVisibility(4);
        viewGroup.addView(viewSya, new ViewGroup.LayoutParams(-1, -1));
        this.sya.zb();
        this.fby = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z) {
        com.bytedance.sdk.openadsdk.core.ry.sya.sya syaVarYcx = this.sya.ycx();
        if (syaVarYcx instanceof com.bytedance.sdk.openadsdk.core.ry.sya.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.sya.dj) syaVarYcx).ycx(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(String str, JSONObject jSONObject) {
        ycx ycxVar;
        if (!"skipToNextAd".equals(str) || (ycxVar = this.zb) == null) {
            return;
        }
        ycxVar.ycx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.ycx
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        if (i2 == 2) {
            com.bytedance.sdk.openadsdk.core.model.dy dyVar = (com.bytedance.sdk.openadsdk.core.model.dy) syaVar;
            String str = dyVar.ul;
            if (dyVar.ok > 0) {
                yzp.ycx(true);
            }
            this.lud.ycx(str);
            this.lud.ycx(view, dyVar.ycx, dyVar.zb, dyVar.sya, dyVar.dj, dyVar.jc, dyVar.ea);
            this.ycx.dwi.ui();
            yzp.ycx(false);
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.ycx.zb, 9);
        }
    }
}
