package com.bytedance.sdk.openadsdk.core.ry.zb.lt;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.ok;
import com.bytedance.adsdk.ugeno.lud;
import com.bytedance.adsdk.ugeno.zb.sya;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends com.bytedance.adsdk.ugeno.zb.ycx<ycx> {
    private int nc;
    private int qt;
    private JSONArray te;

    public zb(Context context) {
        super(context);
        this.qt = 0;
        this.nc = 0;
    }

    private void dj() {
        for (int i2 = 0; i2 < ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.size(); i2++) {
            sya<View> syaVar = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.get(i2);
            if (syaVar != null) {
                ok okVar = new ok(this.zb);
                okVar.ycx(this.py);
                ((ycx) this.lud).ycx(okVar.ycx(syaVar.rmf(), this.dj, (JSONObject) null));
            }
        }
    }

    private void sya() {
        List<sya<View>> list = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx;
        if (list == null || list.isEmpty()) {
            return;
        }
        sya<View> syaVar = ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.get(0);
        if (this.te == null) {
            return;
        }
        for (int i2 = 0; i2 < this.te.length(); i2++) {
            ok okVar = new ok(this.zb);
            okVar.ycx(this.py);
            try {
                JSONObject jSONObjectOptJSONObject = this.te.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    boolean zHas = jSONObjectOptJSONObject.has("$chunk");
                    JSONObject jSONObject = this.dj;
                    if (zHas) {
                        jSONObject.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        jSONObject.put("$item", jSONObjectOptJSONObject);
                    }
                    ((ycx) this.lud).ycx(okVar.ycx(syaVar.rmf(), this.dj, (JSONObject) null));
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqyI1a2FOJH7RmSOIkkQY=", "bskemQq4bPGJT8BqhRWnLU8=", "SesjkQauT8iSbtZJjTWyIU3r", 159);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        switch (str) {
            case "driveMode":
                this.nc = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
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
            case "dataList":
                this.te = com.bytedance.adsdk.ugeno.fby.zb.ycx(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        T t = this.lud;
        if (t instanceof ycx) {
            ((ycx) t).setOrientation(this.qt);
            ((ycx) this.lud).ycx(this);
            if (this.nc == 1) {
                dj();
            } else {
                sya();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T extends android.view.View, android.view.View] */
    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public View ycx() {
        try {
            ycx ycxVar = new ycx(this.zb);
            this.lud = ycxVar;
            ycxVar.ycx((lud) this);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqyI1a2FOJH7RmSOIkkQY=", "bskemQq4bPGJT8BqhRWnLU8=", "WPwolBe5X86FXQ==", 59);
            this.lud = new View(this.zb);
        }
        return this.lud;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(sya syaVar) {
        if (syaVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.add(syaVar);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(sya syaVar, ViewGroup.LayoutParams layoutParams) {
        if (syaVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.add(syaVar);
    }
}
