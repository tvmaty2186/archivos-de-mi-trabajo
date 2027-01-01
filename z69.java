package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z69 {
    public static boolean a = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static wy4 f4703h;
    public static final int b = j();
    public static boolean c = false;
    public static int d = 0;
    public static int e = 0;
    public static float f = -1.0f;
    public static float g = -1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f4704i = 0;

    public static int a(float f2) {
        AppConfig appConfig = AppConfig.INSTANCE;
        return appConfig.getDensity() != 0.0f ? (int) ((appConfig.getDensity() * f2) + 0.5f) : (int) ((f2 * appConfig.getApplication().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static float b(float f2) {
        AppConfig appConfig = AppConfig.INSTANCE;
        return appConfig.getDensity() != 0.0f ? (appConfig.getDensity() * f2) + 0.5f : (f2 * appConfig.getApplication().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float c() {
        float f2 = g;
        if (f2 != -1.0f) {
            return f2;
        }
        AppConfig appConfig = AppConfig.INSTANCE;
        int identifier = appConfig.getApplication().getResources().getIdentifier("config_pictureInPictureMaxAspectRatio", "dimen", "android");
        float f3 = identifier > 0 ? appConfig.getApplication().getResources().getFloat(identifier) : 0.0f;
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            f3 = appConfig.getApplication().getResources().getFloat(Integer.parseInt(cls.getField("config_pictureInPictureMaxAspectRatio").get(cls.newInstance()).toString()));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (InstantiationException e4) {
            e4.printStackTrace();
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
        }
        g = f3;
        return f3;
    }

    public static float d() {
        float f2 = f;
        if (f2 != -1.0f) {
            return f2;
        }
        AppConfig appConfig = AppConfig.INSTANCE;
        int identifier = appConfig.getApplication().getResources().getIdentifier("config_pictureInPictureMinAspectRatio", "dimen", "android");
        float f3 = identifier > 0 ? appConfig.getApplication().getResources().getFloat(identifier) : 0.0f;
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            f3 = appConfig.getApplication().getResources().getFloat(Integer.parseInt(cls.getField("config_pictureInPictureMinAspectRatio").get(cls.newInstance()).toString()));
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        } catch (InstantiationException e4) {
            e4.printStackTrace();
        } catch (NoSuchFieldException e5) {
            e5.printStackTrace();
        }
        f = f3;
        return f3;
    }

    public static int e() {
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getApplication().getResources().getIdentifier("config_showNavigationBar", "bool", "android") == 0) {
            return 0;
        }
        return appConfig.getApplication().getResources().getDimensionPixelSize(appConfig.getApplication().getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    public static int f() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) AppConfig.INSTANCE.getApplication().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static float g() {
        p();
        int iF = f();
        h();
        return ((iF - e()) - a(58.0f)) / i();
    }

    public static int h() {
        if (e == 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) AppConfig.INSTANCE.getApplication().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            e = displayMetrics.heightPixels;
        }
        return e;
    }

    public static int i() {
        if (d == 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) AppConfig.INSTANCE.getApplication().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            d = displayMetrics.widthPixels;
        }
        return d;
    }

    public static int j() {
        AppConfig appConfig = AppConfig.INSTANCE;
        int identifier = appConfig.getApplication().getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? appConfig.getApplication().getResources().getDimensionPixelSize(identifier) : 0;
        if (dimensionPixelSize <= 0) {
            try {
                Class<?> cls = Class.forName("com.android.internal.R$dimen");
                return appConfig.getApplication().getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
            } catch (InstantiationException e4) {
                e4.printStackTrace();
            } catch (NoSuchFieldException e5) {
                e5.printStackTrace();
            }
        }
        return dimensionPixelSize;
    }

    public static boolean k(FragmentActivity fragmentActivity) {
        boolean z;
        if (a) {
            return true;
        }
        boolean zBooleanValue = false;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                if (fragmentActivity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout() != null) {
                    a = true;
                    return true;
                }
            } catch (Exception unused) {
            }
        } else {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                if (str.equalsIgnoreCase("HUAWEI")) {
                    try {
                        Class<?> clsLoadClass = fragmentActivity.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                        zBooleanValue = ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
                    } catch (Exception unused2) {
                    }
                    a = zBooleanValue;
                    return zBooleanValue;
                }
                boolean zEqualsIgnoreCase = str.equalsIgnoreCase("xiaomi");
                Class cls = Integer.TYPE;
                if (zEqualsIgnoreCase) {
                    try {
                        Class<?> cls2 = Class.forName("android.os.SystemProperties");
                        z = ((Integer) cls2.getMethod("getInt", String.class, cls).invoke(cls2, "ro.miui.notch", 0)).intValue() == 1;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    a = z;
                    return z;
                }
                if (str.equalsIgnoreCase("oppo")) {
                    boolean zHasSystemFeature = fragmentActivity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
                    a = zHasSystemFeature;
                    return zHasSystemFeature;
                }
                if (str.equalsIgnoreCase("vivo")) {
                    try {
                        Class<?> cls3 = Class.forName("android.util.FtFeature");
                        zBooleanValue = ((Boolean) cls3.getMethod("isFeatureSupport", cls).invoke(cls3, 32)).booleanValue();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    a = zBooleanValue;
                }
            }
        }
        return zBooleanValue;
    }

    public static boolean l(int i2, Activity activity, int i3) {
        if (activity == null) {
            return false;
        }
        if (n(activity)) {
            c = true;
            return true;
        }
        boolean z = ((float) Math.max(i2, i3)) / ((float) Math.min(i2, i3)) < 1.35f;
        c = z;
        return z;
    }

    public static boolean m(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (n(activity)) {
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return l(displayMetrics.widthPixels, activity, displayMetrics.heightPixels);
    }

    public static boolean n(Context context) {
        if ((context.getResources().getConfiguration().screenLayout & 15) < 3) {
            return false;
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d) + Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d)) >= 7.0d;
    }

    public static float o(float f2) {
        AppConfig appConfig = AppConfig.INSTANCE;
        return f2 / (appConfig.getDensity() != 0.0f ? appConfig.getApplication().getResources().getDisplayMetrics().density : appConfig.getDensity());
    }

    public static void p() {
        d = 0;
        e = 0;
    }

    public static void q(wy4 wy4Var) {
        int i2 = wy4Var.d;
        if (i2 > 0) {
            f4704i = i2;
        }
        f4703h = wy4Var;
    }

    public static int r(int i2) {
        return (int) TypedValue.applyDimension(2, i2, AppConfig.INSTANCE.getApplication().getResources().getDisplayMetrics());
    }
}
