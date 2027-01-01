package com.bytedance.adsdk.ugeno.lud.dj;

import android.content.Context;
import android.text.TextUtils;
import com.crazymaple.im.core.IMMessage;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya {
    protected com.bytedance.adsdk.ugeno.lud.lt.ycx dj;
    protected String fby;
    protected Context jc;
    protected String jw;
    protected String lt;
    protected Map<String, Object> lud;
    protected com.bytedance.adsdk.ugeno.lud.lt sya;
    protected String ul;
    protected com.bytedance.adsdk.ugeno.lud.ea ycx;
    protected com.bytedance.adsdk.ugeno.zb.sya zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public static sya ycx(Context context, com.bytedance.adsdk.ugeno.zb.sya syaVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.lud.lt ltVarYcx;
            com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVarYcx;
            if (syaVar == null || jSONObject == null || (ltVarYcx = com.bytedance.adsdk.ugeno.lud.lt.ycx(jSONObject, jSONObject2)) == null || (ycxVarYcx = ltVarYcx.ycx()) == null) {
                return null;
            }
            String strYcx = ycxVarYcx.ycx();
            if (TextUtils.equals(strYcx, "custom")) {
                dj djVar = new dj(context);
                djVar.ycx(syaVar);
                djVar.ycx(ltVarYcx);
                djVar.sya();
                return djVar;
            }
            com.bytedance.adsdk.ugeno.lud.ul ulVarYcx = (TextUtils.isEmpty(strYcx) || TextUtils.equals(strYcx, IMMessage.ROUTE_GLOBAL)) ? com.bytedance.adsdk.ugeno.lud.jc.ycx(ycxVarYcx.zb()) : com.bytedance.adsdk.ugeno.lud.jc.ycx(ycxVarYcx.lud());
            if (ulVarYcx == null) {
                return null;
            }
            sya syaVarYcx = ulVarYcx.ycx(context);
            syaVarYcx.ycx(syaVar);
            syaVarYcx.ycx(ltVarYcx);
            syaVarYcx.sya();
            return syaVarYcx;
        }
    }

    public sya(Context context) {
        this.jc = context;
    }

    public String dj() {
        return this.lt;
    }

    public String lt() {
        return this.jw;
    }

    public String lud() {
        return this.fby;
    }

    public void sya() {
        this.dj = this.sya.ycx();
        com.bytedance.adsdk.ugeno.lud.lt ltVar = this.sya;
        if (ltVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVarYcx = ltVar.ycx();
        this.dj = ycxVarYcx;
        if (ycxVarYcx == null) {
            return;
        }
        this.lud = ycxVarYcx.sya();
        this.lt = this.dj.zb();
        this.ul = this.dj.ycx();
        this.fby = this.dj.dj();
        this.jw = this.dj.lud();
    }

    public com.bytedance.adsdk.ugeno.lud.lt ul() {
        return this.sya;
    }

    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        this.zb = syaVar;
    }

    public abstract boolean ycx(Object... objArr);

    public void ycx(com.bytedance.adsdk.ugeno.lud.lt ltVar) {
        this.sya = ltVar;
    }

    public void ycx(com.bytedance.adsdk.ugeno.lud.ea eaVar) {
        this.ycx = eaVar;
    }
}
