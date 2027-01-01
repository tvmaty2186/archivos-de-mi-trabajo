package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.ok;
import com.bytedance.adsdk.ugeno.fby.fby;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class dj extends com.bytedance.adsdk.ugeno.zb.ycx<com.bytedance.adsdk.ugeno.ul.zb> {
    private String ci;
    private com.bytedance.adsdk.ugeno.zb.sya ff;
    private float kh;
    private int liq;
    private float mue;
    private boolean nc;
    private float pg;
    private String qt;
    private boolean sp;
    private boolean te;
    private int tpg;
    private float vbt;
    private float vy;
    private JSONArray yw;
    private float yyc;

    public dj(Context context) {
        super(context);
        this.te = true;
        this.nc = true;
        this.vbt = 0.0f;
        this.pg = 2000.0f;
        this.ci = "normal";
        this.sp = true;
        this.tpg = Color.parseColor("#666666");
        this.liq = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "delayStart":
                this.vbt = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "indicatorColor":
                this.tpg = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "nextMargin":
                this.kh = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "effect":
                this.ci = str2;
                break;
            case "direction":
                this.qt = str2;
                break;
            case "indicator":
                this.sp = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case "previousMargin":
                this.mue = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "loop":
                this.te = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case "speed":
                this.pg = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 500.0f);
                break;
            case "pageCount":
                this.vy = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                break;
            case "pageMargin":
                this.yyc = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.liq = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "autoplay":
                this.nc = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case "dataList":
                this.yw = com.bytedance.adsdk.ugeno.fby.zb.ycx(this.dj, str2, null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        JSONArray jSONArray = this.yw;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).fby((int) this.yyc).jw((int) this.mue).jc((int) this.kh).sya(this.sp).lt(this.liq).ul(this.tpg).sya(this.ci).dj(this.te).lud(this.vy).ycx(this.nc).dj((int) this.pg).sya(this.sp);
        for (int i2 = 0; i2 < this.yw.length(); i2++) {
            ok okVar = new ok(this.zb);
            okVar.ycx(this.py);
            com.bytedance.adsdk.ugeno.zb.sya<View> syaVarZb = okVar.zb(this.ff.rmf(), (com.bytedance.adsdk.ugeno.zb.sya<View>) null);
            okVar.zb(this.yw.optJSONObject(i2));
            ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).ycx(syaVarZb);
        }
        if (this.nc) {
            ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).sya();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public View ycx() {
        com.bytedance.adsdk.ugeno.ul.zb zbVar = new com.bytedance.adsdk.ugeno.ul.zb(this.zb);
        this.lud = zbVar;
        zbVar.ycx((lud) this);
        return this.lud;
    }

    public void ycx(com.bytedance.adsdk.ugeno.ul.sya syaVar) {
        T t = this.lud;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.ul.zb) t).setOnPageChangeListener(syaVar);
        }
    }

    public void ycx(int i2) {
        T t = this.lud;
        if (t != 0) {
            ((com.bytedance.adsdk.ugeno.ul.zb) t).xkz(i2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        this.ff = syaVar;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(JSONObject jSONObject) {
    }
}
