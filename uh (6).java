package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class uh {
    private static boolean sya(Activity activity, int i2) {
        try {
            if (i2 != 1) {
                return (i2 == 3 && com.bytedance.sdk.openadsdk.core.jc.zb.ycx.ycx(activity)) ? false : true;
            }
            return !com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(activity);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "Uv0elgaybPePRt5elTCsJFT5C5oRv2zokkPSU5gQtCFU4A==", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
            return false;
        }
    }

    public static int ycx(Activity activity, View view, Configuration configuration, int i2, boolean z) {
        int i3;
        FrameLayout.LayoutParams layoutParams;
        if (activity != null && view != null && com.bytedance.sdk.openadsdk.core.jc.zb.ycx.ycx(activity)) {
            if (configuration == null) {
                Resources resources = activity.getResources();
                configuration = resources != null ? resources.getConfiguration() : null;
            }
            if (configuration != null && (((i3 = configuration.orientation) == 2 || i3 == 1) && (!z || i2 != i3))) {
                try {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        layoutParams = (FrameLayout.LayoutParams) layoutParams2;
                    } else {
                        layoutParams = layoutParams2 != null ? new FrameLayout.LayoutParams(layoutParams2) : new FrameLayout.LayoutParams(-1, -1);
                    }
                    if (i3 == 2) {
                        float[] fArrYcx = ok.ycx(activity, 2, false);
                        int i4 = fArrYcx.length > 0 ? (int) fArrYcx[0] : 0;
                        if (i4 > 0) {
                            layoutParams.width = i4;
                            layoutParams.height = i4;
                            layoutParams.gravity = 17;
                        }
                    } else {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        layoutParams.gravity = 0;
                    }
                    view.setLayoutParams(layoutParams);
                    return i3;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "Tv4plBe5RcaOTt5TiyGhL17cIpoXkGjej1/De4MDjClJ6SimAK5swo5j0XOJFKQtXw==", 204);
                }
            }
        }
        return i2;
    }

    public static int zb(Activity activity, int i2) {
        return ycx(activity, 1, i2);
    }

    public static boolean ycx(Activity activity, int i2) {
        try {
            return ycx(activity) && sya(activity, i2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "WO8jswyuasKvWN5YggWhPFLhIw==", 45);
            return false;
        }
    }

    public static int ycx(Activity activity, int i2, boolean z, int i3) {
        return ycx(activity, ycx(i2, z), i3);
    }

    public static int ycx(Activity activity, int i2, int i3) {
        if (!ycx(activity, i3)) {
            Objects.toString(activity);
            return 0;
        }
        try {
            if (activity.getRequestedOrientation() == i2) {
                return 2;
            }
            activity.toString();
            activity.setRequestedOrientation(i2);
            return 1;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aO0/kAayRtWJT9lJjQWpJ1XGKJkTuXs=", "SOs5pwatfMKTXtJZowOpLVX6LIEKs2f0gUzSUZU=", 93);
            return 3;
        }
    }

    private static boolean ycx(Activity activity) {
        return (activity == null || Build.VERSION.SDK_INT == 26) ? false : true;
    }

    public static int ycx(int i2, boolean z) {
        if (i2 == 2) {
            return z ? 8 : 0;
        }
        return 1;
    }
}
