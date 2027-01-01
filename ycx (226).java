package com.bytedance.adsdk.ugeno.zb.ycx;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.tapjoy.TJAdUnitConstants;
import io.bidmachine.protobuf.sdk.ErrorReasonAnalytics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private int dj;
    private int fby;
    private zb jw;
    private float lt;
    private com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx lud;
    private int sya;
    private float ul;
    private com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx ycx;
    private com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx zb;

    public void dj() {
        zb zbVar = this.jw;
        if (zbVar != null) {
            zbVar.zb();
        }
    }

    public void sya() {
        zb zbVar = this.jw;
        if (zbVar == null || !zbVar.sya()) {
            return;
        }
        this.jw.ycx();
    }

    public void ycx(View view, Drawable drawable, float f, float[] fArr) {
        int[] iArr;
        float[] fArr2;
        int[] iArr2;
        float[] fArr3;
        boolean z = ycx() && f > 0.0f;
        com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx c0048ycx = this.lud;
        boolean z2 = c0048ycx != null;
        if (!z && !z2) {
            this.jw = null;
            view.setBackground(drawable);
            return;
        }
        if (z) {
            com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx c0048ycx2 = this.zb;
            if (c0048ycx2 != null) {
                iArr2 = c0048ycx2.zb;
                fArr3 = c0048ycx2.sya;
            } else {
                com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx c0048ycx3 = this.ycx;
                iArr2 = c0048ycx3.zb;
                fArr3 = c0048ycx3.sya;
            }
            fArr2 = fArr3;
            iArr = iArr2;
        } else {
            iArr = null;
            fArr2 = null;
        }
        zb zbVar = new zb(drawable, iArr, fArr2, f, fArr, this.zb != null, this.sya, this.dj, z2, this.lt, this.ul, this.fby, z2 ? c0048ycx.zb : null, z2 ? c0048ycx.sya : null);
        this.jw = zbVar;
        view.setBackground(zbVar);
    }

    public void zb(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("gradient", null);
            if (strOptString == null || !com.bytedance.adsdk.ugeno.fby.ycx.sya(strOptString)) {
                return;
            }
            this.zb = com.bytedance.adsdk.ugeno.fby.ycx.zb(strOptString);
            this.sya = jSONObject.optInt("duration", ErrorReasonAnalytics.ERROR_REASON_ANALYTICS_READER_UNDEFINED_VALUE);
            this.dj = jSONObject.optInt("playCount", -1);
        } catch (JSONException unused) {
        }
    }

    public boolean zb() {
        return (this.ycx == null && this.zb == null && this.lud == null) ? false : true;
    }

    public void ycx(String str, Context context) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("gradient", null);
            if (strOptString == null || !com.bytedance.adsdk.ugeno.fby.ycx.sya(strOptString)) {
                return;
            }
            this.lud = com.bytedance.adsdk.ugeno.fby.ycx.zb(strOptString);
            this.lt = fby.ycx(context, (float) jSONObject.optDouble(TJAdUnitConstants.String.WIDTH, 76.0d));
            this.ul = (float) jSONObject.optDouble("opacity", 0.9d);
            this.fby = jSONObject.optInt("steps", 24);
        } catch (JSONException unused) {
        }
    }

    public boolean ycx() {
        return (this.ycx == null && this.zb == null) ? false : true;
    }

    public void ycx(String str) {
        if (com.bytedance.adsdk.ugeno.fby.ycx.sya(str)) {
            this.ycx = com.bytedance.adsdk.ugeno.fby.ycx.zb(str);
        }
    }
}
