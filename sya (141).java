package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.ok;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.lud.jw;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya extends com.bytedance.adsdk.ugeno.zb.ycx<com.bytedance.adsdk.ugeno.ul.zb> implements com.bytedance.adsdk.ugeno.ul.sya {
    private int bah;
    private float ci;
    private String cu;
    private float ff;
    private float hfd;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private boolean f1if;
    private int kh;
    private boolean ko;
    private float liq;
    private int mue;
    private boolean nc;
    private float nq;
    private float pg;
    private float pyn;
    private int qt;
    private boolean rzo;
    private JSONArray skm;
    private String sp;
    private float spv;
    private boolean te;
    private String tpg;
    private float vbt;
    private float vy;
    private int xh;
    private boolean yl;
    private float yw;
    private boolean yyc;
    private int znc;

    public sya(Context context) {
        super(context);
        this.qt = 0;
        this.te = true;
        this.nc = true;
        this.vbt = 500.0f;
        this.pg = -1.0f;
        this.ci = 2000.0f;
        this.sp = "slide";
        this.tpg = "dot";
        this.liq = 8.0f;
        this.vy = 8.0f;
        this.yw = 50.0f;
        this.ff = 90.0f;
        this.yyc = false;
        this.mue = Color.parseColor("#666666");
        this.kh = Color.parseColor("#ffffff");
        this.cu = "row";
        this.pyn = 1.0f;
        this.hfd = 0.0f;
        this.nq = 0.0f;
        this.spv = 0.0f;
        this.xh = 0;
        this.bah = 0;
        this.rzo = true;
        this.f1if = false;
        this.ko = true;
        float fYcx = fby.ycx(this.zb, 8.0f);
        this.liq = fYcx;
        this.vy = fYcx;
    }

    private void fby(int i2) {
        jw jwVar = this.ag;
        if (jwVar == null) {
            return;
        }
        jwVar.ycx("SwiperView://slide", Integer.valueOf(this.znc), Integer.valueOf(i2), Integer.valueOf(!this.yl ? 1 : 0));
    }

    private void lv() {
        for (int i2 = 0; i2 < ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.size(); i2++) {
            com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.get(i2);
            if (syaVar != null) {
                ok okVar = new ok(this.zb);
                ycx(okVar);
                okVar.ycx(this.py);
                ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).ycx(okVar.ycx(syaVar.rmf(), this.dj, (JSONObject) null));
            }
        }
    }

    private int ui() {
        if (this.xh == 1) {
            List<com.bytedance.adsdk.ugeno.zb.sya<View>> list = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.skm;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void ul(int i2) {
        if (this.ag == null) {
            return;
        }
        if (this.znc == 0 && i2 == ui() - 1) {
            this.ag.ycx("SwiperView://reloop", 1);
        }
        if (this.znc == ui() - 1 && i2 == 0) {
            this.ag.ycx("SwiperView://reloop", 0);
        }
    }

    private void uz() {
        List<com.bytedance.adsdk.ugeno.zb.sya<View>> list = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.get(0);
        if (this.skm == null) {
            return;
        }
        for (int i2 = 0; i2 < this.skm.length(); i2++) {
            ok okVar = new ok(this.zb);
            ycx(okVar);
            okVar.ycx(this.py);
            try {
                JSONObject jSONObjectOptJSONObject = this.skm.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    boolean zHas = jSONObjectOptJSONObject.has("$chunk");
                    JSONObject jSONObject = this.dj;
                    if (zHas) {
                        jSONObject.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        jSONObject.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).ycx(okVar.ycx(syaVar.rmf(), this.dj, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void dj() {
        ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).xkz(((com.bytedance.adsdk.ugeno.ul.zb) this.lud).getCurrentItem() - 1);
    }

    public void sya() {
        ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).xkz(((com.bytedance.adsdk.ugeno.ul.zb) this.lud).getCurrentItem() + 1);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "startDelay":
                this.pg = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                break;
            case "startIndex":
                this.bah = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                break;
            case "indicatorColor":
                this.mue = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2, this.mue);
                break;
            case "indicatorStyle":
                this.tpg = str2;
                break;
            case "indicatorWidth":
                this.liq = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.vy = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 8.0f));
                break;
            case "nextMargin":
                this.spv = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "driveMode":
                this.xh = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                break;
            case "effect":
                this.sp = str2;
                break;
            case "direction":
                if (!TextUtils.equals(str2, "vertical")) {
                    this.qt = 0;
                    break;
                } else {
                    this.qt = 1;
                    break;
                }
                break;
            case "disableOnInteraction":
                this.f1if = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                break;
            case "indicator":
                this.yyc = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                break;
            case "indicatorX":
                this.yw = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 50.0f);
                break;
            case "indicatorY":
                this.ff = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 90.0f);
                break;
            case "previousMargin":
                this.nq = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "loop":
                this.te = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case "delay":
                this.ci = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 2000.0f);
                break;
            case "speed":
                this.vbt = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.cu = str2;
                break;
            case "allowTouchMove":
                this.rzo = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case "pageCount":
                this.pyn = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                break;
            case "pageMargin":
                this.hfd = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.kh = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2, this.kh);
                break;
            case "autoplay":
                this.nc = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case "dataList":
                this.skm = com.bytedance.adsdk.ugeno.fby.zb.ycx(this.dj, str2, null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).sya((int) this.vbt).lud(this.f1if).ycx(this.tpg).ycx(this.liq).zb(this.vy).sya(this.yw).dj(this.ff).zb(this.cu).ycx(this.qt).zb().dj(this.te).ycx(this.nc).zb((int) this.vbt).dj((int) this.ci).lud((int) this.pg).zb(this.rzo).sya(this.yyc).ul(this.mue).lt(this.kh).jw((int) this.nq).jc((int) this.spv).fby((int) this.hfd).lud(this.pyn).sya(this.sp).xkz(this.bah);
        ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).setOnPageChangeListener(this);
        if (this.xh == 1) {
            lv();
        } else {
            uz();
        }
        ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).sya();
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public View ycx() {
        com.bytedance.adsdk.ugeno.ul.zb zbVar = new com.bytedance.adsdk.ugeno.ul.zb(this.zb);
        this.lud = zbVar;
        zbVar.ycx((lud) this);
        return this.lud;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        if (syaVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.add(syaVar);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, ViewGroup.LayoutParams layoutParams) {
        if (syaVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.add(syaVar);
    }

    public void ycx(int i2) {
        if (((com.bytedance.adsdk.ugeno.ul.zb) this.lud).getCurrentItem() != i2) {
            ((com.bytedance.adsdk.ugeno.ul.zb) this.lud).xkz(i2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ul.sya
    public void ycx(boolean z, int i2, float f, int i3) {
        ycx(z, i2, f);
    }

    @Override // com.bytedance.adsdk.ugeno.ul.sya
    public void ycx(boolean z, int i2, int i3, boolean z2, boolean z3) {
        if (this.znc != i2) {
            ul(i2);
            fby(i2);
            this.znc = i2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.ul.sya
    public void ycx(boolean z, int i2) {
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            this.yl = true;
        } else {
            if (!z) {
                this.ko = true;
            }
            this.yl = false;
        }
    }

    private void ycx(boolean z, int i2, float f) {
        if (this.ag != null && !z && i2 == ui() - 1 && f == 0.0f && this.ko) {
            this.ag.ycx("SwiperView://finish", new Object[0]);
            this.ko = false;
        }
    }

    private void ycx(ok okVar) {
        if (this.f1if) {
            okVar.ycx(new com.bytedance.adsdk.ugeno.core.lud() { // from class: com.bytedance.adsdk.ugeno.sya.1
                @Override // com.bytedance.adsdk.ugeno.core.lud
                public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, List<com.bytedance.adsdk.ugeno.lud.lt.ycx> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).lud != null) {
                        ((com.bytedance.adsdk.ugeno.ul.zb) ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).lud).lt();
                    }
                }
            });
        }
    }
}
