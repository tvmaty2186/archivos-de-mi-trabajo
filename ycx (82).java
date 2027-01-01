package com.bytedance.sdk.openadsdk.dj.lud.zb;

import com.bytedance.sdk.openadsdk.core.model.tn;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private JSONObject dj;
    private boolean lt = false;
    private sya lud;
    private JSONObject sya;
    private tn ycx;
    private String zb;

    public ycx(tn tnVar, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this.ycx = tnVar;
        this.zb = str;
        this.sya = jSONObject;
        this.dj = jSONObject2;
    }

    public JSONObject dj() {
        if (this.dj == null) {
            this.dj = new JSONObject();
        }
        return this.dj;
    }

    public boolean lt() {
        return this.lt;
    }

    public sya lud() {
        return this.lud;
    }

    public JSONObject sya() {
        if (this.sya == null) {
            this.sya = new JSONObject();
        }
        return this.sya;
    }

    public void ul() {
        sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.ycx(this);
        }
    }

    public tn ycx() {
        return this.ycx;
    }

    public String zb() {
        return this.zb;
    }

    public void ycx(sya syaVar) {
        this.lud = syaVar;
    }

    public void ycx(boolean z) {
        this.lt = z;
    }
}
