package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private long dj;
    private String lt;
    private long lud;
    private List<C0046ycx> sya;
    private String ycx;
    private float zb;

    public static ycx ycx(JSONObject jSONObject, JSONObject jSONObject2, com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        if (jSONObject == null) {
            return null;
        }
        ycx ycxVar = new ycx();
        ycxVar.ycx(jSONObject.optString("ordering"));
        String strOptString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", strOptString)) {
            ycxVar.ycx(-1.0f);
        } else {
            try {
                ycxVar.ycx(Float.parseFloat(strOptString));
            } catch (NumberFormatException unused) {
                ycxVar.ycx(0.0f);
            }
        }
        ycxVar.ycx(jSONObject.optLong("duration", 0L));
        ycxVar.zb(com.bytedance.adsdk.ugeno.fby.sya.ycx(com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("startDelay"), syaVar.ok()), 0L));
        ycxVar.zb(jSONObject.optString("loopMode"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("animators");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.fby.zb.ycx(jSONObject2, jSONObjectOptJSONObject);
                }
                arrayList.add(C0046ycx.ycx(jSONObjectOptJSONObject, syaVar));
            }
            ycxVar.ycx(arrayList);
        }
        return ycxVar;
    }

    public long dj() {
        return this.dj;
    }

    public String lt() {
        return this.lt;
    }

    public long lud() {
        return this.lud;
    }

    public List<C0046ycx> sya() {
        return this.sya;
    }

    public float zb() {
        return this.zb;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0046ycx {
        private long dj;
        private float[] fby;
        private String jc;
        private String jw;
        private float lt;
        private String lud;
        private String sya;
        private float ul;
        private long ycx;
        private float zb;

        public static C0046ycx ycx(JSONObject jSONObject, com.bytedance.adsdk.ugeno.zb.sya syaVar) {
            if (jSONObject == null) {
                return null;
            }
            C0046ycx c0046ycx = new C0046ycx();
            c0046ycx.ycx(jSONObject.optLong("duration"));
            String strOptString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", strOptString)) {
                c0046ycx.ycx(-1.0f);
            } else {
                try {
                    c0046ycx.ycx(Float.parseFloat(strOptString));
                } catch (NumberFormatException unused) {
                    c0046ycx.ycx(0.0f);
                }
            }
            c0046ycx.ycx(jSONObject.optString("loopMode"));
            c0046ycx.zb(jSONObject.optString("type"));
            if (TextUtils.equals(c0046ycx.lud(), "ripple")) {
                c0046ycx.sya(jSONObject.optString("rippleColor"));
            }
            View viewEa = syaVar.ea();
            Context context = viewEa != null ? viewEa.getContext() : null;
            if (TextUtils.equals(c0046ycx.lud(), "backgroundColor")) {
                String strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("valueTo"), syaVar.ok());
                int iYcx = com.bytedance.adsdk.ugeno.fby.ycx.ycx(jSONObject.optString("valueFrom"));
                int iYcx2 = com.bytedance.adsdk.ugeno.fby.ycx.ycx(strYcx);
                c0046ycx.zb(iYcx);
                c0046ycx.sya(iYcx2);
            } else if ((TextUtils.equals(c0046ycx.lud(), "translateX") || TextUtils.equals(c0046ycx.lud(), "translateY")) && context != null) {
                try {
                    float fYcx = com.bytedance.adsdk.ugeno.fby.fby.ycx(context, (float) jSONObject.optDouble("valueFrom"));
                    float fYcx2 = com.bytedance.adsdk.ugeno.fby.fby.ycx(context, (float) jSONObject.optDouble("valueTo"));
                    c0046ycx.zb(fYcx);
                    c0046ycx.sya(fYcx2);
                } catch (Exception unused2) {
                    Log.e(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION, "animation ");
                }
            } else {
                c0046ycx.zb((float) jSONObject.optDouble("valueFrom"));
                c0046ycx.sya((float) jSONObject.optDouble("valueTo"));
            }
            c0046ycx.dj(jSONObject.optString("interpolator"));
            c0046ycx.zb(com.bytedance.adsdk.ugeno.fby.sya.ycx(com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("startDelay"), syaVar.ok()), 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("values");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                float[] fArr = new float[jSONArrayOptJSONArray.length()];
                int i2 = 0;
                if ((TextUtils.equals(c0046ycx.lud(), "translateX") || TextUtils.equals(c0046ycx.lud(), "translateY")) && context != null) {
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        fArr[i2] = com.bytedance.adsdk.ugeno.fby.fby.ycx(context, (float) ycx.ycx(jSONArrayOptJSONArray.optString(i2), syaVar.ok()));
                        i2++;
                    }
                } else {
                    while (i2 < jSONArrayOptJSONArray.length()) {
                        fArr[i2] = (float) ycx.ycx(jSONArrayOptJSONArray.optString(i2), syaVar.ok());
                        i2++;
                    }
                }
                c0046ycx.ycx(fArr);
            }
            return c0046ycx;
        }

        public long dj() {
            return this.dj;
        }

        public float[] fby() {
            return this.fby;
        }

        public String jc() {
            return this.jc;
        }

        public String jw() {
            return this.jw;
        }

        public float lt() {
            return this.lt;
        }

        public String lud() {
            return this.lud;
        }

        public String sya() {
            return this.sya;
        }

        public float ul() {
            return this.ul;
        }

        public float zb() {
            return this.zb;
        }

        public void dj(String str) {
            this.jw = str;
        }

        public void sya(float f) {
            this.ul = f;
        }

        public void zb(long j) {
            this.dj = j;
        }

        public void sya(String str) {
            this.jc = str;
        }

        public void zb(String str) {
            this.lud = str;
        }

        public void zb(float f) {
            this.lt = f;
        }

        public void ycx(long j) {
            this.ycx = j;
        }

        public void ycx(float f) {
            this.zb = f;
        }

        public void ycx(String str) {
            this.sya = str;
        }

        public void ycx(float[] fArr) {
            this.fby = fArr;
        }

        public long ycx() {
            return this.ycx;
        }
    }

    public void zb(long j) {
        this.lud = j;
    }

    public void zb(String str) {
        this.lt = str;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(float f) {
        this.zb = f;
    }

    public void ycx(List<C0046ycx> list) {
        this.sya = list;
    }

    public void ycx(long j) {
        this.dj = j;
    }

    public static ycx ycx(String str, com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ycx(new JSONObject(str), syaVar);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static ycx ycx(JSONObject jSONObject, com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        return ycx(jSONObject, null, syaVar);
    }

    public String ycx() {
        return this.ycx;
    }

    public static double ycx(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.fby.sya.ycx(com.bytedance.adsdk.ugeno.dj.zb.ycx((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
