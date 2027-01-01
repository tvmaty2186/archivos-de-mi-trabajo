package com.bytedance.sdk.openadsdk.core.xkz.zb;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static final Map<String, zb> ycx = new ConcurrentHashMap();
    private static final AtomicBoolean zb = new AtomicBoolean(false);
    private final boolean dj;
    private boolean lt;
    private EnumC0125sya lud;
    private final String sya;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.xkz.zb.sya$sya, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum EnumC0125sya {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    static {
        hf.ycx(new hf.ycx() { // from class: com.bytedance.sdk.openadsdk.core.xkz.zb.sya.1
            @Override // com.bytedance.sdk.component.utils.hf.ycx
            public void ycx(Context context, Intent intent, boolean z, int i2) {
                if (i2 == 0 || sya.ycx.size() <= 0) {
                    return;
                }
                sya.ul();
            }
        }, pmi.ycx());
    }

    public sya(String str, EnumC0125sya enumC0125sya, Boolean bool) {
        this.sya = str;
        this.lud = enumC0125sya;
        this.dj = bool.booleanValue();
    }

    public static List<com.bytedance.sdk.openadsdk.core.xkz.zb.ycx> sya(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.ycx.C0126ycx(jSONObjectOptJSONObject.optString("content"), jSONObjectOptJSONObject.optLong("trackingMilliseconds", 0L)).ycx());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ul() {
        if (zb.compareAndSet(false, true)) {
            Map<String, zb> map = ycx;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    ycx((String) entry.getKey(), (zb) entry.getValue(), true);
                }
            }
            zb.set(false);
        }
    }

    public static List<String> ycx(tn tnVar, @NonNull List<sya> list, @Nullable com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar, @Nullable long j, @Nullable String str, String str2) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (sya syaVar : list) {
            if (syaVar != null && (!syaVar.dj() || syaVar.sya())) {
                arrayList.add(syaVar.zb());
                syaVar.n_();
            }
        }
        return arrayList.isEmpty() ? arrayList : new com.bytedance.sdk.openadsdk.core.xkz.sya.sya(arrayList, tnVar).ycx(ycxVar).ycx(j).zb(str).ycx(str2).ycx();
    }

    public static List<com.bytedance.sdk.openadsdk.core.xkz.zb.zb> zb(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new com.bytedance.sdk.openadsdk.core.xkz.zb.zb.ycx(jSONObjectOptJSONObject.optString("content"), (float) jSONObjectOptJSONObject.optDouble("trackingFraction", 0.0d)).ycx());
                }
            }
        }
        return arrayList;
    }

    public boolean dj() {
        return this.lt;
    }

    public void n_() {
        this.lt = true;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        float sya;
        final tn ycx;
        String zb;

        public zb(String str, tn tnVar, float f) {
            this.zb = str;
            this.ycx = tnVar;
            this.sya = f;
        }

        public String toString() {
            return super.toString();
        }

        public zb(String str, tn tnVar) {
            this(str, tnVar, -1.0f);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private final String ycx;
        private EnumC0125sya zb = EnumC0125sya.TRACKING_URL;
        private boolean sya = false;

        public ycx(String str) {
            this.ycx = str;
        }

        public sya ycx() {
            return new sya(this.ycx, this.zb, Boolean.valueOf(this.sya));
        }

        public ycx ycx(boolean z) {
            this.sya = z;
            return this;
        }
    }

    public boolean sya() {
        return this.dj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(final boolean z, final String str, final String str2, final zb zbVar, final String str3, final boolean z2) {
        tn tnVar;
        if (zbVar == null || (tnVar = zbVar.ycx) == null) {
            return;
        }
        final boolean zWnd = tnVar.wnd();
        final String str4 = zWnd ? "dsp_track_link_result" : "track_link_result";
        com.bytedance.sdk.openadsdk.dj.sya.ycx(new com.bytedance.sdk.component.fby.zb.sya(str4) { // from class: com.bytedance.sdk.openadsdk.core.xkz.zb.sya.3
            @Override // java.lang.Runnable
            public void run() {
                final JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", zbVar.zb);
                    jSONObject.put("success", z);
                    jSONObject.put("url", str3);
                    if (zWnd) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, str);
                        }
                        float f = zbVar.sya;
                        if (f >= 0.0f) {
                            jSONObject.put("progress", ((double) Math.round(f * 100.0f)) / 100.0d);
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J91YFJ3Fie", "be8+gTeuaMSLT8UZ3w==", "Sfsj", 225);
                }
                com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), zbVar.ycx, str2, str4, new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.xkz.zb.sya.3.1
                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject sya() {
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject ycx() {
                        if (!z2) {
                            return null;
                        }
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("retry", true);
                            return jSONObject2;
                        } catch (Throwable th2) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+CyGF/J91YFJ3Fie", "be8+gTeuaMSLT8UZ31Xx", "XOs5pQK7Q9SPRPNcmBA=", 243);
                            return null;
                        }
                    }
                });
            }
        });
    }

    public static void zb(tn tnVar, @NonNull List<sya> list, @Nullable com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar, @Nullable long j, @Nullable String str, String str2) {
        ycx(tnVar, list, ycxVar, j, str, null, str2);
    }

    public String zb() {
        return this.sya;
    }

    public static boolean ycx(tn tnVar, @NonNull List<sya> list, @Nullable com.bytedance.sdk.openadsdk.core.xkz.ycx.ycx ycxVar, @Nullable long j, @Nullable String str, zb zbVar, @Nullable String str2) {
        List<String> listYcx = ycx(tnVar, list, ycxVar, j, str, str2);
        ycx(listYcx, zbVar);
        return !listYcx.isEmpty();
    }

    public static void ycx(List<String> list, zb zbVar) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            if (!TextUtils.isEmpty(str)) {
                ycx(str, zbVar, false);
            }
        }
    }

    private static void ycx(final String str, final zb zbVar, final boolean z) {
        com.bytedance.sdk.component.ul.zb.zb zbVarSya = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().sya();
        if (zbVarSya == null) {
            return;
        }
        zbVarSya.ycx(true);
        zbVarSya.sya(str);
        zbVarSya.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.xkz.zb.sya.2
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar2) {
                String str2;
                boolean z2;
                zb zbVar3 = zbVar;
                if (zbVar3 == null || zbVar3.ycx == null) {
                    return;
                }
                String str3 = null;
                if (zbVar2 == null || !zbVar2.lt()) {
                    if (zbVar2 != null) {
                        str3 = zbVar2.ycx() + ":" + zbVar2.zb();
                        if (!z && (zbVar2.ycx() <= 300 || zbVar2.ycx() >= 400)) {
                            sya.ycx.put(str, zbVar);
                        }
                    }
                    str2 = str3;
                    z2 = false;
                } else {
                    str2 = null;
                    z2 = true;
                }
                sya.zb(z2, str2, oby.sya(zbVar.ycx.an()), zbVar, str, z);
                if (!z2 || sya.ycx.isEmpty()) {
                    return;
                }
                sya.ul();
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                tn tnVar;
                zb zbVar2 = zbVar;
                if (zbVar2 != null && (tnVar = zbVar2.ycx) != null) {
                    sya.zb(false, iOException != null ? iOException.getMessage() : null, oby.sya(tnVar.an()), zbVar, str, z);
                }
                if (z || zbVar == null) {
                    return;
                }
                sya.ycx.put(str, zbVar);
            }
        });
    }

    public static List<sya> ycx(JSONArray jSONArray) {
        return ycx(jSONArray, false);
    }

    public static List<sya> ycx(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String strOptString = jSONArray.optString(i2);
                if (!TextUtils.isEmpty(strOptString)) {
                    arrayList.add(new ycx(strOptString).ycx(z).ycx());
                }
            }
        }
        return arrayList;
    }
}
