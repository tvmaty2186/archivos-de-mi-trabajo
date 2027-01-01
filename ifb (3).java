package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ifb {
    private static int sya(View view, int i2) {
        if (i2 == 3) {
            return dc.lt(view.getContext().getApplicationContext()) / 2;
        }
        return 20;
    }

    public static float ycx(View view) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null) {
                    Rect rect = new Rect();
                    if (!view.getGlobalVisibleRect(rect)) {
                        return -1.0f;
                    }
                    long jHeight = ((long) rect.height()) * ((long) rect.width());
                    long height = ((long) view.getHeight()) * ((long) view.getWidth());
                    if (height <= 0) {
                        return -1.0f;
                    }
                    return jHeight / height;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "bec+nAG1Zc6UU/RViRKrLUk=", "XOs5owqvYMWMT/ZPiRA=", 64);
            }
        }
        return -1.0f;
    }

    private static int zb(View view, int i2, int i3, boolean z) throws Throwable {
        if (view.getWindowVisibility() != 0) {
            return 4;
        }
        if (!zb(view)) {
            return 1;
        }
        if (ycx(view, i3, z)) {
            return !ycx(view, i2) ? 3 : 0;
        }
        return 6;
    }

    private static int zb(View view, int i2) {
        if (i2 == 3) {
            return (int) (((double) dc.dj(view.getContext().getApplicationContext())) * 0.7d);
        }
        return 20;
    }

    private static boolean zb(View view) {
        return view != null && view.isShown();
    }

    private static boolean ycx(View view, int i2) {
        float fYcx = ycx(view);
        return fYcx > 0.0f && fYcx >= ((float) i2) / 100.0f;
    }

    private static boolean ycx(View view, int i2, boolean z) {
        int iZb = zb(view, i2);
        int iSya = sya(view, i2);
        if (i2 == 1 && z) {
            return view.getWidth() > 0 && view.getHeight() > 0;
        }
        return view.getWidth() >= iZb && view.getHeight() >= iSya;
    }

    public static boolean ycx(View view, int i2, int i3, boolean z) {
        if (i3 == 1) {
            while (view != null) {
                try {
                    if (view.getVisibility() != 0) {
                        return false;
                    }
                    if ((view instanceof com.bytedance.sdk.openadsdk.core.jc.thx) || (view instanceof com.bytedance.sdk.openadsdk.core.dj.dj)) {
                        break;
                    }
                    view = (View) view.getParent();
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "bec+nAG1Zc6UU/RViRKrLUk=", "Uv0enQyr", 147);
                    return false;
                }
            }
            if (z) {
                i2 = 0;
            }
        }
        return zb(view, i2, i3, z) == 0;
    }
}
