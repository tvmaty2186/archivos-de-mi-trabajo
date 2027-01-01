package defpackage;

import android.app.Application;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerLib;
import com.crazymaple.apm.ApmNativeCredentials;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.util.g;
import com.unity3d.services.core.properties.SdkProperties;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qr implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ qr(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        int i3 = 0;
        switch (i2) {
            case 0:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zo(4));
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                scheduledThreadPoolExecutor.setKeepAliveTime(30L, timeUnit);
                scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                return scheduledThreadPoolExecutor;
            case 1:
                return ApmNativeCredentials.cachedSecret_delegate$lambda$2();
            case 2:
                return "";
            case 3:
                return new SecureRandom();
            case 4:
                return Unit.a;
            case 5:
                return AppConfig.instanceHandler_delegate$lambda$0();
            case 6:
                return AppConfig.mBoldTypeface_delegate$lambda$0();
            case 7:
                return AppConfig.mRegularTypeface_delegate$lambda$0();
            case 8:
                return AppConfig.mMediumTypeface_delegate$lambda$0();
            case 9:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 10:
                return Long.valueOf(SdkProperties.getInitializationTime());
            case 11:
                Application application = AppConfig.INSTANCE.getApplication();
                try {
                    i3 = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionCode;
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Integer.valueOf(i3);
            case 12:
                Application application2 = AppConfig.INSTANCE.getApplication();
                try {
                    return application2.getPackageManager().getPackageInfo(application2.getPackageName(), 0).versionName;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return null;
                }
            case 13:
                return Build.HARDWARE;
            case 14:
                return Build.MODEL;
            case 15:
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                String strE = g58Var.e("device_id");
                if (TextUtils.isEmpty(strE)) {
                    Application application3 = AppConfig.INSTANCE.getApplication();
                    application3.getClass();
                    try {
                        strE = Settings.Secure.getString(application3.getContentResolver(), "android_id");
                        if (TextUtils.isEmpty(strE)) {
                            String string = UUID.randomUUID().toString();
                            string.getClass();
                            strE = new Regex("-").replace(string, "");
                        } else if (strE != null && strE.length() != 0) {
                            while (true) {
                                if (i3 >= strE.length()) {
                                    String string2 = UUID.randomUUID().toString();
                                    string2.getClass();
                                    strE = new Regex("-").replace(string2, "");
                                } else {
                                    if (strE.charAt(i3) != '0') {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        }
                        strE.getClass();
                    } catch (Exception unused) {
                        strE = new Regex("-").replace(do3.d(), "");
                    }
                    g gVar = g.a;
                    if (strE != null) {
                        g58 g58Var2 = g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var2.j("device_id", strE);
                    }
                    break;
                }
                String str = strE;
                mb1.b(new tr(str, null, null, 62, null, null, null));
                return str;
            case 16:
                return AppsFlyerLib.getInstance();
            case 17:
                return new com.newleaf.app.android.victor.deeplink.g();
            case 18:
                id7 id7Var = new id7();
                id7Var.a(10L, timeUnit);
                id7Var.d(10L, timeUnit);
                return new jd7(id7Var);
            case 19:
                return new mr6();
            case 20:
                return new mr6();
            case 21:
                return new mr6();
            case 22:
                return new mr6();
            case 23:
                return new mr6();
            case 24:
                return new mr6();
            case 25:
                return new mr6();
            case 26:
                return new mr6();
            case 27:
                return new mr6();
            case 28:
                return new mr6();
            default:
                return new mr6();
        }
    }
}
