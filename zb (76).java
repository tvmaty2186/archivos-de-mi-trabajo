package com.bytedance.sdk.openadsdk.core.ry.zb;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends com.bytedance.adsdk.ugeno.jc.lt.zb {
    private String nc;
    private String vbt;

    public zb(Context context) {
        super(context);
    }

    public int dj() {
        return this.iq;
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb
    public void xkz(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            str = "";
        }
        if (TextUtils.isEmpty(this.vbt) || TextUtils.equals(this.vbt, "null")) {
            this.vbt = "";
        }
        if (TextUtils.isEmpty(this.nc) || TextUtils.equals(this.nc, "null")) {
            this.nc = "";
        }
        String str2 = this.nc + str + this.vbt;
        ((com.bytedance.adsdk.ugeno.jc.lt.zb) this).ycx = str2;
        ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setText(str2);
        try {
            float f = this.xz ? this.tru : this.hf;
            float f2 = this.rmy ? this.bhi : this.hf;
            float fMeasureText = ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).getPaint().measureText(((com.bytedance.adsdk.ugeno.jc.lt.zb) this).ycx);
            if (fMeasureText >= 0.0f) {
                lud((int) (f + fMeasureText + f2));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJqyI1a2FOJH7Q=", "bskOmhayfcOPXdlqhRWnLU8=", "SOs5oQakfQ==", 57);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb, com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        if (str.equals("before")) {
            this.nc = str2;
        } else if (str.equals("after")) {
            this.vbt = str2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jc.lt.zb, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        if (TextUtils.isEmpty(this.vbt) || TextUtils.equals(this.vbt, "null")) {
            this.vbt = "";
        }
        if (TextUtils.isEmpty(this.nc) || TextUtils.equals(this.nc, "null")) {
            this.nc = "";
        }
        String str = this.nc + this.vbt;
        ((com.bytedance.adsdk.ugeno.jc.lt.zb) this).ycx = str;
        ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setText(str);
        ((com.bytedance.adsdk.ugeno.jc.lt.ycx) this.lud).setGravity(17);
    }
}
