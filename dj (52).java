package com.bytedance.sdk.openadsdk.core.ry.lud.zb;

import android.content.Context;
import com.bytedance.adsdk.ugeno.lud.ea;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends com.bytedance.adsdk.ugeno.lud.dj.sya {
    private boolean ea;

    public dj(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.lud.dj.sya
    public boolean ycx(Object... objArr) {
        Map<String, Object> map = this.lud;
        if (map == null || map.isEmpty()) {
            return false;
        }
        long jLongValue = ((Long) objArr[0]).longValue() / 1000;
        long jLongValue2 = ((Long) objArr[1]).longValue() / 1000;
        if (jLongValue <= 0) {
            this.ea = false;
        }
        boolean zContainsKey = this.lud.containsKey("percent");
        Map<String, Object> map2 = this.lud;
        if (zContainsKey) {
            Object obj = map2.get("percent");
            float fYcx = obj != null ? com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj), -1.0f) : -1.0f;
            if (fYcx >= 0.0f && jLongValue >= (fYcx / 100.0f) * jLongValue2 && !this.ea) {
                this.ea = true;
                ea eaVar = this.ycx;
                if (eaVar != null) {
                    eaVar.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                }
            }
        } else {
            boolean zContainsKey2 = map2.containsKey("remainingSeconds");
            Map<String, Object> map3 = this.lud;
            if (zContainsKey2) {
                Object obj2 = map3.get("remainingSeconds");
                int iYcx = obj2 != null ? com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj2), -1) : -1;
                long j = jLongValue2 - jLongValue;
                if (iYcx >= 0 && j <= iYcx && !this.ea) {
                    this.ea = true;
                    ea eaVar2 = this.ycx;
                    if (eaVar2 != null) {
                        eaVar2.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                    }
                }
            } else {
                Object obj3 = map3.get("interval");
                if (jLongValue >= (obj3 != null ? com.bytedance.adsdk.ugeno.fby.sya.ycx(String.valueOf(obj3), -1) : -1) && !this.ea) {
                    this.ea = true;
                    ea eaVar3 = this.ycx;
                    if (eaVar3 != null) {
                        eaVar3.ycx(this.zb, this.lt, this.sya.zb(), this.sya);
                    }
                }
            }
        }
        return true;
    }
}
