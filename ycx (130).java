package com.bytedance.sdk.openadsdk.core.jc.zb;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ycx {
    public static boolean sya(Activity activity) {
        try {
            return dc.ycx(activity) && (ycx() & 2) != 0;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "SOYigA+4TMmBSNtYoBCyL17dLocGuWfhj1j2TZw+sC1V", 55);
            return false;
        }
    }

    public static float[] ycx(Context context, int i2, int i3) {
        float fYcx = ycx(context);
        float fZb = zb(context);
        if ((i3 == 1) != (fYcx > fZb)) {
            float f = fYcx + fZb;
            fZb = f - fZb;
            fYcx = f - fZb;
        }
        if (i3 == 1) {
            fYcx -= i2;
        } else {
            fZb -= i2;
        }
        return new float[]{fZb, fYcx};
    }

    public static boolean zb(Activity activity) {
        try {
            return dc.ycx(activity) && (ycx() & 1) != 0;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "SOYigA+4TMmBSNtYoBCyL17dLocGuWfhj1jlWJsQsix9+yGZML97woVE", 42);
            return false;
        }
    }

    public static int zb() {
        try {
            return lud.ycx("min_edge_bounding_box", 0);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "XOs5uAqyTMOHT/VSmR+kIVXpD5obj2rCjk8=", 98);
            return 0;
        }
    }

    public static float zb(Context context) {
        return dc.sya(context, dc.xkz(context));
    }

    public static boolean ycx(Activity activity) {
        try {
            return dc.ycx(activity) && (ycx() & 4) != 0;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAu49T+chhg==", "f/cjlA61avGJT8BomBisOw==", "SOYigA+4TMmBSNtYoBCyL17dLocGuWfhj1j7XIIVqSZc3iySBg==", 29);
            return false;
        }
    }

    public static int ycx() {
        int iZb = zb();
        if (ycx(iZb)) {
            return iZb;
        }
        return 0;
    }

    private static boolean ycx(int i2) {
        return i2 >= 0 && (i2 & (-8)) == 0;
    }

    public static float ycx(Context context) {
        return dc.sya(context, dc.ry(context));
    }
}
