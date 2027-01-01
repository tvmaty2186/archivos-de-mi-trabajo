package defpackage;

import android.os.Build;
import android.os.Looper;
import android.os.Process;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.bean.ClientToken;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.SBUtil;
import java.io.BufferedReader;
import java.io.FileReader;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gx {
    public static final Lazy a = a.b(new qr(11));
    public static final Lazy b = a.b(new qr(12));
    public static final Lazy c = a.b(new qr(13));
    public static final Lazy d = a.b(new qr(14));
    public static final Lazy e = a.b(new qr(15));

    public static boolean a(FragmentActivity fragmentActivity) {
        py5 py5Var = t07.d;
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            ikb ikbVar = (ikb) ((AtomicReference) py5Var.c).get();
            Boolean boolValueOf = ikbVar != null ? Boolean.valueOf(ikbVar.b) : null;
            return boolValueOf != null ? boolValueOf.booleanValue() : Intrinsics.b(t07.f(fragmentActivity, false), Boolean.TRUE);
        }
        try {
            t07.c(fragmentActivity);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        ikb ikbVar2 = (ikb) ((AtomicReference) py5Var.c).get();
        return Intrinsics.b(ikbVar2 != null ? Boolean.valueOf(ikbVar2.b) : null, Boolean.TRUE);
    }

    public static String b() {
        AppConfig appConfig = AppConfig.INSTANCE;
        if (appConfig.getLaunchPath().length() > 0) {
            return appConfig.getLaunchPath();
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            try {
                Iterator it = ki1.D(bufferedReader).iterator();
                while (it.hasNext()) {
                    List<String> listSplit = new Regex("\\s+").split((String) it.next(), 0);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listSplit) {
                        if (((String) obj).length() > 0) {
                            arrayList.add(obj);
                        }
                    }
                    String str = (String) CollectionsKt.W(arrayList);
                    if (str != null) {
                        AppConfig appConfig2 = AppConfig.INSTANCE;
                        String packageName = appConfig2.getApplication().getPackageName();
                        packageName.getClass();
                        if (i(packageName, str)) {
                            appConfig2.setLaunchPath(str);
                            String launchPath = appConfig2.getLaunchPath();
                            bufferedReader.close();
                            return launchPath;
                        }
                    }
                }
                Unit unit = Unit.a;
                bufferedReader.close();
                AppConfig appConfig3 = AppConfig.INSTANCE;
                String str2 = appConfig3.getApplication().getApplicationInfo().sourceDir;
                str2.getClass();
                appConfig3.setLaunchPath(str2);
                return appConfig3.getLaunchPath();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return AppConfig.INSTANCE.getApplication().getApplicationInfo().sourceDir;
        }
    }

    public static String c() {
        return h();
    }

    public static String d() {
        try {
            String str = new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format(Float.valueOf(((r32.y() / 1024.0f) / 1024.0f) / 1024.0f));
            str.getClass();
            return str;
        } catch (Exception unused) {
            return MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
    }

    public static String e() {
        String strValueOf;
        try {
            ClientToken clientToken = new ClientToken(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 16383, null);
            l lVar = xxa.a;
            long jZ = lVar.z();
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            String strV = lVar.v();
            AppConstants appConstants = AppConstants.INSTANCE;
            clientToken.setVer(appConstants.getVER());
            clientToken.setUid(Long.valueOf(jZ));
            clientToken.setTime(Integer.valueOf(iCurrentTimeMillis));
            clientToken.setSign(e94.C(strV + "&" + jZ + "&" + iCurrentTimeMillis + "&" + appConstants.getVER()));
            clientToken.setSession(lVar.v());
            clientToken.setChannelId(AppConstants.CHANNEL_ID);
            clientToken.setClientVer((String) b.getValue());
            clientToken.setLang(r32.s());
            clientToken.setApiVersion(AppConstants.API_VERSION);
            clientToken.setDevId(g());
            clientToken.setDevModel(h());
            clientToken.setSid(lVar.w());
            try {
                strValueOf = SBUtil.getSystemLaunchTime(b());
            } catch (Exception unused) {
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            clientToken.setClientSignature(strValueOf);
            clientToken.setProcessId(String.valueOf(Process.myPid()));
            Lazy lazy = r.a;
            String json = qc4.a.toJson(clientToken);
            json.getClass();
            return r.a(json);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String f() {
        String str = (String) b.getValue();
        return str == null ? "" : str;
    }

    public static String g() {
        return (String) e.getValue();
    }

    public static String h() {
        Object value = d.getValue();
        value.getClass();
        return (String) value;
    }

    public static boolean i(String str, String str2) {
        if (d.y(str2, "/", false) && d.o(str2, ".apk", false)) {
            String[] strArr = (String[]) new Regex("/").split(str2.substring(1), 6).toArray(new String[0]);
            int length = strArr.length;
            if (length != 3) {
                if ((length == 4 || length == 5) && Intrinsics.b(strArr[0], "data") && Intrinsics.b(strArr[1], MBridgeConstans.DYNAMIC_VIEW_WX_APP) && Intrinsics.b(strArr[length - 1], "base.apk")) {
                    return d.y(strArr[length - 2], str, false);
                }
            } else if (Intrinsics.b(strArr[0], "data") && Intrinsics.b(strArr[1], MBridgeConstans.DYNAMIC_VIEW_WX_APP)) {
                return d.y(strArr[2], str, false);
            }
        }
        return false;
    }

    public static boolean j(String... strArr) {
        for (String str : strArr) {
            if (d.q(Build.BRAND, str, true)) {
                return true;
            }
        }
        return false;
    }
}
