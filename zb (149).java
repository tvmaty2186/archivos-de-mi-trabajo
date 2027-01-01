package com.bytedance.sdk.component.lud.zb.zb;

import android.text.TextUtils;
import com.bytedance.sdk.component.lud.uh;
import com.bytedance.sdk.component.utils.dy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements lt {
    @Override // com.bytedance.sdk.component.lud.zb.zb.lt
    public boolean ycx(com.bytedance.sdk.component.lud.zb.sya.sya syaVar, uh uhVar, com.bytedance.sdk.component.lud.zb.sya.ycx ycxVar) {
        if (TextUtils.isEmpty(syaVar.fby())) {
            String strYcx = ycx(syaVar);
            syaVar.zb(strYcx);
            syaVar.ycx(strYcx);
        }
        syaVar.ycx();
        return true;
    }

    @Override // com.bytedance.sdk.component.lud.zb.zb.lt
    public String ycx() {
        return "generate_key";
    }

    private String ycx(com.bytedance.sdk.component.lud.zb.sya.sya syaVar) {
        return dy.ycx(syaVar.ycx());
    }
}
