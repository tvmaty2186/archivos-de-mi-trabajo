package com.bytedance.adsdk.ugeno.ycx.ycx;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx {
    private String sya;
    protected JSONObject ycx;
    protected com.bytedance.adsdk.ugeno.zb.sya zb;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ycx.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0054ycx {
        public static ycx ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, JSONObject jSONObject) {
            if (syaVar == null || jSONObject == null) {
                return null;
            }
            String strOptString = jSONObject.optString("type");
            strOptString.getClass();
            switch (strOptString) {
                case "stretch":
                    return new lud(syaVar, jSONObject);
                case "ripple":
                    return new zb(syaVar, jSONObject);
                case "rub_in":
                    return new sya(syaVar, jSONObject);
                case "shine":
                    return new dj(syaVar, jSONObject);
                default:
                    return null;
            }
        }
    }

    public ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, JSONObject jSONObject) {
        this.ycx = jSONObject;
        this.zb = syaVar;
        ycx();
    }

    public String dj() {
        return this.sya;
    }

    public abstract List<PropertyValuesHolder> sya();

    public void ycx() {
        this.sya = this.ycx.optString("type");
        zb();
    }

    public abstract void ycx(int i2, int i3);

    public abstract void ycx(Canvas canvas);

    public abstract void zb();

    public abstract void zb(Canvas canvas);
}
