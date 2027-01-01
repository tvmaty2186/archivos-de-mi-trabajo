package com.bytedance.sdk.openadsdk.oty.ycx;

import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    public static String sya = "engaged_view";
    public static boolean ycx = false;
    public static int zb = 6;

    private static zb sya(tn tnVar) {
        if (tnVar == null || !tnVar.cwg()) {
            return null;
        }
        return tnVar.ccj();
    }

    public static void ycx(tn tnVar, boolean z) {
        zb zbVarSya = sya(tnVar);
        if (zbVarSya == null || zbVarSya.sya()) {
            return;
        }
        zbVarSya.ycx(z);
        zbVarSya.ycx(z ? 4 : 8);
    }

    public static void zb(tn tnVar) {
        zb zbVarSya = sya(tnVar);
        if (zbVarSya == null) {
            return;
        }
        zbVarSya.zb();
    }

    public static void ycx(tn tnVar, int i2) {
        zb zbVarSya = sya(tnVar);
        if (zbVarSya == null || zbVarSya.sya()) {
            return;
        }
        zbVarSya.ycx(i2);
    }

    public static void ycx(tn tnVar) {
        zb zbVarSya = sya(tnVar);
        if (zbVarSya == null) {
            return;
        }
        zbVarSya.ycx();
    }
}
