package com.bytedance.adsdk.ugeno.core.zb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.core.jc;
import com.bytedance.adsdk.ugeno.core.ry;
import com.bytedance.adsdk.ugeno.core.syc;
import com.bytedance.adsdk.ugeno.fby.jw;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements jw.ycx {
    private ry dj;
    private Handler lt = new jw(Looper.getMainLooper(), this);
    private com.bytedance.adsdk.ugeno.zb.sya lud;
    private Context sya;
    private int ycx;
    private syc zb;

    public zb(Context context, ry ryVar, com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        this.sya = context;
        this.dj = ryVar;
        this.lud = syaVar;
    }

    @Override // com.bytedance.adsdk.ugeno.fby.jw.ycx
    public void ycx(Message message) {
        if (message.what != 1001) {
            return;
        }
        JSONObject jSONObjectSya = this.dj.sya();
        if (TextUtils.equals(jSONObjectSya.optString("type"), "onAnimation")) {
            String strOptString = jSONObjectSya.optString("nodeId");
            com.bytedance.adsdk.ugeno.zb.sya syaVar = this.lud;
            com.bytedance.adsdk.ugeno.zb.sya syaVarLud = syaVar.zb(syaVar).lud(strOptString);
            new jc(syaVarLud.ea(), com.bytedance.adsdk.ugeno.core.ycx.ycx(jSONObjectSya.optJSONObject("animatorSet"), syaVarLud)).ycx();
        } else {
            syc sycVar = this.zb;
            if (sycVar != null) {
                ry ryVar = this.dj;
                com.bytedance.adsdk.ugeno.zb.sya syaVar2 = this.lud;
                sycVar.ycx(ryVar, syaVar2, syaVar2);
            }
        }
        this.lt.removeMessages(1001);
    }

    public void ycx() {
        ry ryVar = this.dj;
        if (ryVar == null) {
            return;
        }
        try {
            int i2 = Integer.parseInt(com.bytedance.adsdk.ugeno.dj.zb.ycx(ryVar.sya().optString("delay"), this.lud.ok()));
            this.ycx = i2;
            this.lt.sendEmptyMessageDelayed(1001, i2);
        } catch (NumberFormatException unused) {
        }
    }

    public void ycx(syc sycVar) {
        this.zb = sycVar;
    }
}
