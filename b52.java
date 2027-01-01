package defpackage;

import android.app.UiModeManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.deeplink.b;
import com.newleaf.app.android.victor.deeplink.f;
import com.newleaf.app.android.victor.deeplink.g;
import com.newleaf.app.android.victor.hall.bean.BookSortInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.view.DeleteLibraryView;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b52 implements Function0 {
    public final /* synthetic */ int a;

    /* JADX WARN: Code duplicated, block: B:134:0x0298 A[ORIG_RETURN, RETURN] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objH;
        Display defaultDisplay;
        ContentResolver contentResolver;
        String string;
        String string2;
        Object objH2;
        String string3;
        str = null;
        str = null;
        String str = null;
        switch (this.a) {
            case 0:
                return new f(b.I);
            case 1:
                return new g();
            case 2:
                Object systemService = AppConfig.INSTANCE.getApplication().getSystemService("power");
                systemService.getClass();
                return (PowerManager) systemService;
            case 3:
                k.k.getClass();
                g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                if (g58Var != null) {
                    return g58Var.b(30, "deepLink_jumpY");
                }
                Intrinsics.h("preferences");
                throw null;
            case 4:
                int i2 = DeleteLibraryView.u;
                return Unit.a;
            case 5:
                String str2 = Build.VERSION.RELEASE;
                return str2 == null ? "" : str2;
            case 6:
                String str3 = Build.BRAND;
                return str3 == null ? "" : str3;
            case 7:
                String str4 = Build.MODEL;
                return str4 == null ? "" : str4;
            case 8:
                Lazy lazy = qh2.a;
                Context contextA = qh2.a();
                if (contextA == null) {
                    return "unknown";
                }
                PackageManager packageManager = contextA.getPackageManager();
                if (packageManager == null || !packageManager.hasSystemFeature("amazon.hardware.fire_tv")) {
                    Object systemService2 = contextA.getSystemService("uimode");
                    UiModeManager uiModeManager = systemService2 instanceof UiModeManager ? (UiModeManager) systemService2 : null;
                    if (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) {
                        int i3 = contextA.getResources().getConfiguration().smallestScreenWidthDp;
                        if (i3 != 0) {
                            if (i3 >= 600) {
                                return "Tablet";
                            }
                            return "Handset";
                        }
                        Object systemService3 = contextA.getSystemService("window");
                        WindowManager windowManager = systemService3 instanceof WindowManager ? (WindowManager) systemService3 : null;
                        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                            return "unknown";
                        }
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getRealMetrics(displayMetrics);
                        double dSqrt = Math.sqrt(Math.pow(((double) displayMetrics.heightPixels) / ((double) displayMetrics.ydpi), 2.0d) + Math.pow(((double) displayMetrics.widthPixels) / ((double) displayMetrics.xdpi), 2.0d));
                        if (3.0d > dSqrt || dSqrt > 6.9d) {
                            if (dSqrt <= 6.9d || dSqrt > 18.0d) {
                                return "unknown";
                            }
                            return "Tablet";
                        }
                        return "Handset";
                    }
                }
                return "Tv";
            case 9:
                Lazy lazy2 = qh2.a;
                Context contextA2 = qh2.a();
                if (contextA2 == null || (contentResolver = contextA2.getContentResolver()) == null) {
                    return "unknown";
                }
                try {
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 > 31 || (string2 = Settings.Secure.getString(contentResolver, "bluetooth_name")) == null) {
                        return (i4 < 25 || (string = Settings.Global.getString(contentResolver, "device_name")) == null) ? "unknown" : string;
                    }
                    return string2;
                } catch (Exception unused) {
                    return "unknown";
                }
            case 10:
                Lazy lazy3 = qh2.a;
                try {
                    px8 px8Var = Result.Companion;
                    Context contextA3 = qh2.a();
                    objH2 = Result.m806constructorimpl(contextA3 != null ? contextA3.getPackageName() : null);
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH2 = y02.h(th);
                }
                return (String) (Result.m812isFailureimpl(objH2) ? null : objH2);
            case 11:
                try {
                    px8 px8Var3 = Result.Companion;
                    objH = Result.m806constructorimpl(gx.f());
                    break;
                } catch (Throwable th2) {
                    px8 px8Var4 = Result.Companion;
                    objH = y02.h(th2);
                }
                String str5 = (String) (Result.m812isFailureimpl(objH) ? null : objH);
                return str5 == null ? "" : str5;
            case 12:
                Map map = vj8.a;
                String str6 = map.get("major") + "." + map.get("minor") + "." + map.get("patch");
                Object obj = map.get("prerelease");
                if (obj != null && (string3 = obj.toString()) != null && !StringsKt.V(string3)) {
                    str = string3;
                }
                return str != null ? js1.i(str6, "-", str) : str6;
            case 13:
                return new lg4();
            case 14:
                return new asa(new float[]{0.0f, 0.41444f, 0.82889f}, new int[]{Color.parseColor("#66AD0D0D"), Color.parseColor("#00AD0D0D"), 0});
            case 15:
                return new lg4();
            case 16:
                return new lg4();
            case 17:
                return Integer.valueOf(z69.c ? 4 : 3);
            case 18:
                return Integer.valueOf(z69.a(5.0f));
            case 19:
                ReportBean reportBean = new ReportBean();
                reportBean.setPageName("discover");
                reportBean.setSceneName("main_scene");
                reportBean.setPopPosition(PopPosition.DISCOVER.getValue());
                return reportBean;
            case 20:
                return new ArrayList();
            case 21:
                return new ql9(0, 0, 0, z69.a(12.0f), 0, z69.a(2.0f), null, 87);
            case 22:
                return Unit.a;
            case 23:
                return qp.c();
            case 24:
                String strO = ji1.o(R.string.sort_default);
                strO.getClass();
                BookSortInfo bookSortInfo = new BookSortInfo(0, strO, false, 5, null);
                String strO2 = ji1.o(R.string.sort_most_popular);
                strO2.getClass();
                BookSortInfo bookSortInfo2 = new BookSortInfo(1, strO2, false, 4, null);
                String strO3 = ji1.o(R.string.sort_latest);
                strO3.getClass();
                return cd1.e(bookSortInfo, bookSortInfo2, new BookSortInfo(2, strO3, false, 4, null));
            case 25:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new bza("discover-pv-helper-", 10));
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                return threadPoolExecutor;
            case 26:
                return new ArrayList();
            case 27:
                return hya.O(new Pair(0, 8));
            case 28:
                return hya.O(new Pair(0, 8));
            default:
                return hya.O(new Pair(0, 8));
        }
    }

    public /* synthetic */ b52(int i2) {
        this.a = i2;
    }
}
