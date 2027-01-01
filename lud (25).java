package com.bytedance.sdk.openadsdk.pmi;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.syc;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class lud implements dj {
    private int dj;
    private int lud;
    private int sya;
    private int ycx;
    private dj zb;

    public lud(dj djVar, int i2, int i3, int i4) {
        this.ycx = Integer.MIN_VALUE;
        this.zb = djVar;
        this.sya = i2;
        this.dj = i3;
        this.lud = i4;
        Context contextYcx = ycx.ycx();
        if (contextYcx != null) {
            this.ycx = pmi.sya(contextYcx);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pmi.dj
    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
        com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarYcx = this.zb.ycx();
        ycxVarYcx.ycx(BuildConfig.VERSION_NAME);
        ycxVarYcx.ycx(this.sya);
        ycxVarYcx.zb(this.dj);
        ycxVarYcx.sya(this.lud);
        ycxVarYcx.lt(jc.zb().ul());
        ycxVarYcx.dj(syc.dj());
        String strSya = ycxVarYcx.sya();
        if (this.ycx != Integer.MIN_VALUE && ("get_ad".equals(strSya) || "dislike".equals(strSya) || "settings_fetch".equals(strSya) || "reward".equals(strSya) || "strategy_fetch".equals(strSya))) {
            try {
                String strRy = ycxVarYcx.ry();
                JSONObject jSONObject = TextUtils.isEmpty(strRy) ? new JSONObject() : new JSONObject(strRy);
                jSONObject.put("nt", this.ycx);
                ycxVarYcx.ul(jSONObject.toString());
                return ycxVarYcx;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EeriFP4T8=", "duEjnBeze+qPTtJRqxSuLUnvOZoRi3vGkFrSTw==", "XOsjkBG9fciSZ9hZiR0=", 68);
            }
        }
        return ycxVarYcx;
    }
}
