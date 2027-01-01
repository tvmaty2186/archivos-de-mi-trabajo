package com.bytedance.sdk.component.adexpress.dj;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wwx;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul {
    private static float dj(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static String sya(@NonNull Context context) {
        String language = "";
        try {
            Locale locale = wwx.zb(context).getConfiguration().getLocales().get(0);
            language = locale.getLanguage();
            if (locale.getCountry().equals("TW")) {
                language = "zhHant";
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ804lGxA==", "aO0/kAayXNOJRsQ=", "XOs5uQKybtKBTdI=", 126);
        }
        return ycx(language);
    }

    private static String ycx(String str) {
        str.getClass();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }

    public static int zb(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int zb(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb();
        }
        float fDj = dj(context);
        if (fDj <= 0.0f) {
            fDj = 1.0f;
        }
        return (int) ((f / fDj) + 0.5f);
    }

    public static float sya(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb();
        }
        return f * dj(context);
    }

    public static float ycx(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb();
        }
        return (f * dj(context)) + 0.5f;
    }

    public static int ycx(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().sya().zb();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int ycx(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }
}
