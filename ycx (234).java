package com.bytedance.adsdk.ugeno.lud.zb;

import android.text.TextUtils;
import com.crazymaple.im.core.IMMessage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("convert", "dislike", "openAppPermission", "openAppPolicy", "openPrivacy", "openAppFunction", "close", "skip", "videoControl", "pauseVideo", "resumeVideo", "muteVideo", "preventEvent"));
    protected String dj;
    protected String fby;
    protected Map<String, Object> lt;
    protected String lud;
    protected com.bytedance.adsdk.ugeno.zb.sya sya;
    protected String ul;
    protected com.bytedance.adsdk.ugeno.lud.lt.ycx zb;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.lud.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0052ycx {
        public static ycx ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
            if (ycxVar == null) {
                return null;
            }
            com.bytedance.adsdk.ugeno.lud.zb zbVarYcx = com.bytedance.adsdk.ugeno.lud.dj.ycx(ycxVar.zb());
            if (zbVarYcx == null && (TextUtils.isEmpty(ycxVar.ycx()) || !TextUtils.equals(ycxVar.ycx(), IMMessage.ROUTE_GLOBAL))) {
                zbVarYcx = com.bytedance.adsdk.ugeno.lud.dj.ycx(ycxVar.lud());
            }
            if (zbVarYcx == null) {
                return new sya(syaVar, str, ycxVar);
            }
            ycx ycxVarYcx = zbVarYcx.ycx(syaVar, str, ycxVar);
            return ycxVarYcx == null ? new sya(syaVar, str, ycxVar) : ycxVarYcx;
        }
    }

    public ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
        this.sya = syaVar;
        this.zb = ycxVar;
        this.ul = str;
        lud();
    }

    private void lud() {
        com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar = this.zb;
        if (ycxVar == null) {
            return;
        }
        this.dj = ycxVar.ycx();
        this.lud = this.zb.zb();
        Map<String, Object> mapSya = this.zb.sya();
        this.lt = mapSya;
        if (mapSya == null || mapSya.isEmpty() || !this.lt.containsKey("emitCustomEvent") || !(this.lt.get("emitCustomEvent") instanceof String)) {
            return;
        }
        this.fby = (String) this.lt.get("emitCustomEvent");
    }

    public boolean dj() {
        return !TextUtils.isEmpty(this.fby);
    }

    public void sya() {
        if (dj()) {
            com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar = new com.bytedance.adsdk.ugeno.lud.lt.ycx();
            ycxVar.ycx("custom");
            ycxVar.zb("emit");
            HashMap map = new HashMap();
            map.put("name", this.fby);
            ycxVar.ycx(map);
            new zb(this.sya, this.lud, ycxVar).ycx();
        }
    }

    public abstract void ycx();

    public void zb() {
        sya();
    }
}
