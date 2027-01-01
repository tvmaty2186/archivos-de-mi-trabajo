package com.bytedance.adsdk.ugeno.zb.zb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zb {
    private final sya ycx;
    private final List<dj> zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class dj {
        public final float dj;
        public final float ea;
        public final float fby;
        public final float jc;
        public final float jw;
        public final float lt;
        public final float lud;
        public final ycx ok;
        public final float sya;
        public final float ul;
        public final String ycx;
        public final float zb;

        private dj(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, ycx ycxVar) {
            this.ycx = str;
            this.zb = f;
            this.sya = f2;
            this.dj = f3;
            this.lud = f4;
            this.lt = f5;
            this.ul = f6;
            this.fby = f7;
            this.jw = f8;
            this.jc = f9;
            this.ea = f10;
            this.ok = ycxVar;
        }

        public static dj ycx(Context context, JSONObject jSONObject) {
            return new dj(jSONObject.optString("name", ""), (float) jSONObject.optDouble("birthRate", 1.0d), (float) jSONObject.optDouble("lifetime", 1.0d), (float) jSONObject.optDouble("lifetimeRange", 0.0d), (float) jSONObject.optDouble("scale", 1.0d), (float) jSONObject.optDouble("scaleRange", 0.0d), (float) jSONObject.optDouble("velocity", 0.0d), (float) jSONObject.optDouble("velocityRange", 0.0d), (float) jSONObject.optDouble("emissionRange", 0.0d), (float) jSONObject.optDouble("alphaRange", 0.0d), (float) jSONObject.optDouble("alphaSpeed", 0.0d), ycx.ycx(context, jSONObject.optJSONObject("content")));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        public final float dj;
        public final int lud;
        public final float sya;
        public final String ycx;
        public final int zb;

        private ycx(String str, float f, float f2, int i2) {
            this.ycx = str;
            this.zb = zb.sya(str);
            this.sya = f;
            this.dj = f2;
            this.lud = i2;
        }

        public static ycx ycx(Context context, JSONObject jSONObject) {
            return jSONObject == null ? new ycx("circle", fby.ycx(context, 6.0f), fby.ycx(context, 6.0f), -1) : new ycx(jSONObject.optString("shape", "circle"), fby.ycx(context, (float) jSONObject.optDouble(TJAdUnitConstants.String.WIDTH, 6.0d)), fby.ycx(context, (float) jSONObject.optDouble(TJAdUnitConstants.String.HEIGHT, 6.0d)), com.bytedance.adsdk.ugeno.fby.ycx.ycx(jSONObject.optString(TtmlNode.ATTR_TTS_COLOR, "#FFFFFF"), -1));
        }
    }

    private zb(sya syaVar, List<dj> list) {
        this.ycx = syaVar;
        this.zb = list;
    }

    public static int dj(String str) {
        if ("additive".equals(str)) {
            return 1;
        }
        if ("backToFront".equals(str) || "oldestFirst".equals(str)) {
            return 3;
        }
        return "oldestLast".equals(str) ? 4 : 0;
    }

    public static int sya(String str) {
        if ("rect".equals(str)) {
            return 1;
        }
        return "star".equals(str) ? 2 : 0;
    }

    private static List<dj> ycx(Context context, JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(dj.ycx(context, jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static int zb(String str) {
        if ("outline".equals(str)) {
            return 1;
        }
        return "surface".equals(str) ? 2 : 0;
    }

    public boolean sya() {
        List<dj> list = this.zb;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public List<dj> zb() {
        return this.zb;
    }

    public sya ycx() {
        return this.ycx;
    }

    public static zb ycx(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return ycx(context, new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static zb ycx(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        sya syaVarYcx = sya.ycx(jSONObject.optJSONObject("layer"));
        List<dj> listYcx = ycx(context, jSONObject.optJSONArray("particles"));
        if (listYcx.isEmpty()) {
            return null;
        }
        return new zb(syaVarYcx, listYcx);
    }

    public static int ycx(String str) {
        if ("line".equals(str)) {
            return 1;
        }
        if ("rectangle".equals(str)) {
            return 2;
        }
        if ("circle".equals(str)) {
            return 3;
        }
        return "sphere".equals(str) ? 4 : 0;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.zb.zb.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0058zb {
        public final float ycx;
        public final boolean zb;

        public C0058zb(float f, boolean z) {
            this.ycx = f;
            this.zb = z;
        }

        public static C0058zb ycx(Object obj, C0058zb c0058zb) {
            if (obj != null) {
                if (obj instanceof Number) {
                    return new C0058zb(((Number) obj).floatValue(), false);
                }
                String strTrim = obj.toString().trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    try {
                        return strTrim.endsWith("%") ? new C0058zb(Float.parseFloat(strTrim.substring(0, strTrim.length() - 1)) / 100.0f, true) : new C0058zb(Float.parseFloat(strTrim), false);
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return c0058zb;
        }

        public float ycx(float f) {
            boolean z = this.zb;
            float f2 = this.ycx;
            return z ? f * f2 : f2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class sya {
        public final int dj;
        public final C0058zb fby;
        public final C0058zb jc;
        public final C0058zb jw;
        public final int lt;
        public final int lud;
        public final String sya;
        public final C0058zb ul;
        public final String ycx;
        public final String zb;

        private sya(String str, String str2, String str3, C0058zb c0058zb, C0058zb c0058zb2, C0058zb c0058zb3, C0058zb c0058zb4) {
            this.ycx = str;
            this.zb = str2;
            this.sya = str3;
            this.dj = zb.ycx(str);
            this.lud = zb.zb(str2);
            this.lt = zb.dj(str3);
            this.ul = c0058zb;
            this.fby = c0058zb2;
            this.jw = c0058zb3;
            this.jc = c0058zb4;
        }

        public static sya ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return ycx();
            }
            String strOptString = jSONObject.optString("emitterShape", "point");
            String strOptString2 = jSONObject.optString("emitterMode", "points");
            String strOptString3 = jSONObject.optString("renderMode", "unordered");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("emitterPosition");
            C0058zb c0058zbYcx = C0058zb.ycx(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("x") : null, new C0058zb(0.5f, true));
            C0058zb c0058zbYcx2 = C0058zb.ycx(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.opt("y") : null, new C0058zb(0.0f, true));
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("emitterSize");
            return new sya(strOptString, strOptString2, strOptString3, c0058zbYcx, c0058zbYcx2, C0058zb.ycx(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.opt("w") : null, new C0058zb(1.0f, true)), C0058zb.ycx(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.opt("h") : null, new C0058zb(1.0f, true)));
        }

        private static sya ycx() {
            return new sya("point", "points", "unordered", new C0058zb(0.5f, true), new C0058zb(0.0f, true), new C0058zb(1.0f, true), new C0058zb(1.0f, true));
        }
    }
}
