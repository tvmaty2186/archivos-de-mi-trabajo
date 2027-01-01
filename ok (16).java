package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok {
    private final float dj;
    private final String dy;
    private final int ea;
    private final long fby;
    private final int jc;
    private final int jw;
    private final float lt;
    private final float lud;
    private final int ok;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> ry;
    private final float sya;
    private final JSONObject syc;
    private final long ul;
    private final JSONObject wie;
    private final int xkz;
    private final int[] ycx;
    private final int[] zb;

    private ok(@NonNull ycx ycxVar) {
        this.ycx = ycxVar.jc;
        this.zb = ycxVar.ea;
        this.sya = ycxVar.jw;
        this.dj = ycxVar.fby;
        this.lud = ycxVar.ul;
        this.lt = ycxVar.lt;
        this.ul = ycxVar.lud;
        this.fby = ycxVar.dj;
        this.jw = ycxVar.ok;
        this.jc = ycxVar.ry;
        this.ea = ycxVar.xkz;
        this.ok = ycxVar.dy;
        this.ry = ycxVar.syc;
        this.dy = ycxVar.wie;
        this.xkz = ycxVar.pmi;
        this.syc = ycxVar.uh;
        this.wie = ycxVar.htf;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00fb A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000b, B:15:0x0033, B:17:0x003a, B:19:0x003d, B:20:0x0056, B:22:0x005a, B:24:0x005d, B:25:0x0076, B:27:0x00fb, B:28:0x0104, B:30:0x0108, B:12:0x002c, B:5:0x000f, B:6:0x0013, B:8:0x0019), top: B:34:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0108 A[Catch: Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:3:0x000b, B:15:0x0033, B:17:0x003a, B:19:0x003d, B:20:0x0056, B:22:0x005a, B:24:0x005d, B:25:0x0076, B:27:0x00fb, B:28:0x0104, B:30:0x0108, B:12:0x002c, B:5:0x000f, B:6:0x0013, B:8:0x0019), top: B:34:0x000b, inners: #1 }] */
    public JSONObject ycx() {
        int[] iArr;
        int[] iArr2;
        int i2;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = this.wie;
            if (jSONObject3 != null) {
                try {
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.putOpt(next, this.wie.opt(next));
                    }
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "eOIklgiZf8KOXvpSiBSs", "XvY5hwK/feqPTtJRuB6KO1Tg", 76);
                }
                iArr = this.ycx;
                if (iArr != null && iArr.length == 2) {
                    jSONObject2.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.ycx[1]));
                }
                iArr2 = this.zb;
                if (iArr2 != null && iArr2.length == 2) {
                    jSONObject2.putOpt(TJAdUnitConstants.String.WIDTH, Integer.valueOf(iArr2[0])).putOpt(TJAdUnitConstants.String.HEIGHT, Integer.valueOf(this.zb[1]));
                }
                jSONObject2.putOpt("down_x", Float.toString(this.sya)).putOpt("down_y", Float.toString(this.dj)).putOpt("up_x", Float.toString(this.lud)).putOpt("up_y", Float.toString(this.lt)).putOpt("down_time", Long.valueOf(this.ul)).putOpt("up_time", Long.valueOf(this.fby)).putOpt("toolType", Integer.valueOf(this.jw)).putOpt("deviceId", Integer.valueOf(this.jc)).putOpt("source", Integer.valueOf(this.ea)).putOpt("ft", ycx(this.ry, this.ok)).putOpt("click_area_type", this.dy);
                i2 = this.xkz;
                if (i2 > 0) {
                    jSONObject2.putOpt("areaType", Integer.valueOf(i2));
                }
                jSONObject = this.syc;
                if (jSONObject != null) {
                    jSONObject2.putOpt("rectInfo", jSONObject);
                }
            } else {
                iArr = this.ycx;
                if (iArr != null) {
                    jSONObject2.putOpt("ad_x", Integer.valueOf(iArr[0])).putOpt("ad_y", Integer.valueOf(this.ycx[1]));
                }
                iArr2 = this.zb;
                if (iArr2 != null) {
                    jSONObject2.putOpt(TJAdUnitConstants.String.WIDTH, Integer.valueOf(iArr2[0])).putOpt(TJAdUnitConstants.String.HEIGHT, Integer.valueOf(this.zb[1]));
                }
                jSONObject2.putOpt("down_x", Float.toString(this.sya)).putOpt("down_y", Float.toString(this.dj)).putOpt("up_x", Float.toString(this.lud)).putOpt("up_y", Float.toString(this.lt)).putOpt("down_time", Long.valueOf(this.ul)).putOpt("up_time", Long.valueOf(this.fby)).putOpt("toolType", Integer.valueOf(this.jw)).putOpt("deviceId", Integer.valueOf(this.jc)).putOpt("source", Integer.valueOf(this.ea)).putOpt("ft", ycx(this.ry, this.ok)).putOpt("click_area_type", this.dy);
                i2 = this.xkz;
                if (i2 > 0) {
                    jSONObject2.putOpt("areaType", Integer.valueOf(i2));
                }
                jSONObject = this.syc;
                if (jSONObject != null) {
                    jSONObject2.putOpt("rectInfo", jSONObject);
                }
            }
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "eOIklgiZf8KOXvpSiBSs", "XvY5hwK/feqPTtJRuB6KO1Tg", 104);
        }
        return jSONObject2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private long dj;
        private int dy;
        private int[] ea;
        private float fby;
        private JSONObject htf;
        private int[] jc;
        private float jw;
        private float lt;
        private long lud;
        private int ok;
        private int pmi;
        private int ry;
        float sya;
        private SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> syc;
        private JSONObject uh;
        private float ul;
        private String wie;
        private int xkz;
        float ycx;
        int zb;

        public ok ycx() {
            return new ok(this);
        }

        public ycx dj(float f) {
            this.ul = f;
            return this;
        }

        public ycx lt(float f) {
            this.jw = f;
            return this;
        }

        public ycx lud(float f) {
            this.fby = f;
            return this;
        }

        public ycx sya(int i2) {
            this.zb = i2;
            return this;
        }

        public ycx zb(JSONObject jSONObject) {
            this.htf = jSONObject;
            return this;
        }

        public ycx dj(int i2) {
            this.ok = i2;
            return this;
        }

        public ycx lt(int i2) {
            this.xkz = i2;
            return this;
        }

        public ycx lud(int i2) {
            this.ry = i2;
            return this;
        }

        public ycx sya(float f) {
            this.lt = f;
            return this;
        }

        public ycx zb(int i2) {
            this.dy = i2;
            return this;
        }

        public ycx zb(float f) {
            this.sya = f;
            return this;
        }

        public ycx zb(long j) {
            this.lud = j;
            return this;
        }

        public ycx ycx(int i2) {
            this.pmi = i2;
            return this;
        }

        public ycx zb(int[] iArr) {
            this.ea = iArr;
            return this;
        }

        public ycx ycx(JSONObject jSONObject) {
            this.uh = jSONObject;
            return this;
        }

        public ycx ycx(SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray) {
            this.syc = sparseArray;
            return this;
        }

        public ycx ycx(float f) {
            this.ycx = f;
            return this;
        }

        public ycx ycx(long j) {
            this.dj = j;
            return this;
        }

        public ycx ycx(int[] iArr) {
            this.jc = iArr;
            return this;
        }

        public ycx ycx(String str) {
            this.wie = str;
            return this;
        }
    }

    public static JSONObject ycx(SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    com.bytedance.sdk.openadsdk.core.sya.sya.ycx ycxVarValueAt = sparseArray.valueAt(i3);
                    if (ycxVarValueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(ycxVarValueAt.sya)).putOpt("mr", Double.valueOf(ycxVarValueAt.zb)).putOpt("phase", Integer.valueOf(ycxVarValueAt.ycx)).putOpt(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(ycxVarValueAt.dj));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i2)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4yKRBrA=", "eOIklgiZf8KOXvpSiBSs", "XOs5oQypas+wS8VcgQ==", Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE);
            return null;
        }
    }
}
