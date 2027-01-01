package com.bytedance.sdk.openadsdk.core.ry.zb.lud;

import android.content.Context;
import com.bytedance.adsdk.ugeno.lud.ea;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends com.bytedance.adsdk.ugeno.lud.dj.sya {
    private float ea;
    private boolean ok;

    public zb(Context context) {
        super(context);
        this.ea = 100.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        if (objArr != null && objArr.length >= 2) {
            if (com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(objArr[1]), 0.0f) <= 0.0f) {
                ea eaVar = this.ycx;
                if (eaVar != null && !this.ok) {
                    this.ok = true;
                    eaVar.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                }
                return true;
            }
            Object obj = this.lud.get("rate");
            if (obj != null) {
                this.ea = com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj), 100);
            }
            if (com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(objArr[0]), 100.0f) >= this.ea) {
                ea eaVar2 = this.ycx;
                if (eaVar2 != null && !this.ok) {
                    this.ok = true;
                    eaVar2.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                }
                return true;
            }
        }
        return false;
    }
}
