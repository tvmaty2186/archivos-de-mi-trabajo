package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.eventtracking.OkHttpEventUploader;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoUnit;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;
import org.joda.time.Days;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ji1 {
    public static long a;
    public static long b;
    public static String c;
    public static String d;

    public static boolean A(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^(?!.*\\s)([a-zA-Z0-9!@#$%^&*(),.?/\":;=+\\-_{}|<>-\\\\'\\[\\]]).{9,}$").matcher(str).matches();
    }

    public static void B(FragmentActivity fragmentActivity) {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", fragmentActivity.getApplicationContext().getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", fragmentActivity.getApplicationInfo().uid);
        } else {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", fragmentActivity.getPackageName());
            intent.putExtra("app_uid", fragmentActivity.getApplicationInfo().uid);
        }
        fragmentActivity.startActivity(intent);
    }

    public static void C(String str) {
        rv.C("Report", "========  Report  ========".concat(str));
    }

    public static String D(Object obj) {
        if (obj != null) {
            return new Gson().toJson(obj);
        }
        return null;
    }

    public static int a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Build.VERSION.SDK_INT < 26) {
            return Days.daysBetween(new DateTime(j).toLocalDate(), new DateTime(jCurrentTimeMillis).toLocalDate()).getDays();
        }
        LocalDate localDate = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(ZoneId.systemDefault()).n();
        return (int) ChronoUnit.DAYS.between(Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).n().atStartOfDay(), localDate.atStartOfDay());
    }

    public static boolean b(Context context) {
        try {
            return y87.d(context).a();
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Application application = AppConfig.INSTANCE.getApplication();
            if (Build.VERSION.SDK_INT >= 33) {
                application.getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                return true;
            }
            application.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String d() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder(16);
        for (int i2 = 0; i2 < 16; i2++) {
            sb.append(OkHttpEventUploader.NONCE_CHARACTERS.charAt(secureRandom.nextInt(62)));
        }
        return sb.toString();
    }

    public static String e() {
        return Base64.encodeToString((gx.g() + ":" + (new SecureRandom().nextInt(90000000) + 10000000) + ":" + System.currentTimeMillis()).getBytes(), 2);
    }

    public static ArrayList f(Context context) {
        context.getClass();
        int i2 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = EmptyList.INSTANCE;
        }
        ArrayList arrayListM = CollectionsKt.M(runningAppProcesses);
        ArrayList arrayList = new ArrayList();
        int size = arrayListM.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListM.get(i4);
            i4++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList2.add(new n78(runningAppProcessInfo.pid, runningAppProcessInfo.importance, str2, Intrinsics.b(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public static int g(int i2) {
        return pq1.getColor(AppConfig.INSTANCE.getApplication(), i2);
    }

    public static Drawable h(int i2) {
        ConcurrentHashMap concurrentHashMap = m03.a;
        return m03.b(AppConfig.INSTANCE.getApplication(), i2);
    }

    public static OnBackInvokedDispatcher i(Activity activity) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        onBackInvokedDispatcher.getClass();
        return onBackInvokedDispatcher;
    }

    public static String j(int i2, int i3, int i4) {
        return l("-1", "-1", "-1", i2, "-1", false, i3, i4);
    }

    public static String k(int i2, int i3, int i4, String str) {
        return l(str, "-1", "-1", i2, "-1", false, i3, i4);
    }

    public static String l(String str, String str2, String str3, int i2, String str4, boolean z, int i3, int i4) {
        StringBuilder sb = new StringBuilder(String.valueOf((int) (System.currentTimeMillis() / 1000)));
        v10.p(i2, i3, ":", SubSlotAdStatusManager.SPLIT_S, sb);
        sb.append(SubSlotAdStatusManager.SPLIT_S);
        sb.append(i4);
        sb.append(SubSlotAdStatusManager.SPLIT_S);
        dv9.x(sb, z ? "1" : "-1", SubSlotAdStatusManager.SPLIT_S, str, "_");
        dv9.x(sb, str2, SubSlotAdStatusManager.SPLIT_S, str3, "_");
        sb.append(str4);
        return sb.toString();
    }

    public static String m() {
        String processName;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            String strMyProcessName = Process.myProcessName();
            strMyProcessName.getClass();
            return strMyProcessName;
        }
        if (i2 >= 28 && (processName = Application.getProcessName()) != null) {
            return processName;
        }
        String myProcessName = ProcessUtils.getMyProcessName();
        return myProcessName != null ? myProcessName : "";
    }

    public static Object n(Class cls) {
        return fy8.j.e().create(cls);
    }

    public static String o(int i2) {
        Activity activityD = os6.a.d();
        return activityD != null ? activityD.getString(i2) : AppConfig.INSTANCE.getApplication().getString(i2);
    }

    public static String p(int i2, Object... objArr) {
        Activity activityD = os6.a.d();
        return activityD != null ? activityD.getString(i2, objArr) : AppConfig.INSTANCE.getApplication().getString(i2, objArr);
    }

    public static String q() {
        TimeZone timeZone = TimeZone.getDefault();
        String id = timeZone.getID();
        if (d != null && TextUtils.equals(c, id)) {
            return d;
        }
        String str = TextUtils.isEmpty(id) ? "" : id;
        int offset = timeZone.getOffset(System.currentTimeMillis()) / 3600000;
        StringBuilder sb = new StringBuilder(32);
        sb.append(str);
        sb.append(",utc_offset");
        if (offset >= 0) {
            sb.append('+');
        } else {
            sb.append('-');
        }
        int iAbs = Math.abs(offset);
        if (iAbs < 10) {
            sb.append('0');
        }
        sb.append(iAbs);
        c = id;
        String string = sb.toString();
        d = string;
        return string;
    }

    public static String r() {
        return xxa.a.A() + System.currentTimeMillis() + ((int) (((Math.random() * 9.0d) + 1.0d) * 1000.0d));
    }

    public static boolean s(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean t() {
        if (SystemClock.elapsedRealtime() - a < 500) {
            return true;
        }
        a = SystemClock.elapsedRealtime();
        return false;
    }

    public static boolean u(int i2) {
        if (SystemClock.elapsedRealtime() - a < i2) {
            return true;
        }
        a = SystemClock.elapsedRealtime();
        return false;
    }

    public static boolean v() {
        return w(AppConfig.INSTANCE.getApplication());
    }

    public static boolean w(Context context) {
        n07 n07VarC;
        if (context == null) {
            return false;
        }
        try {
            n07VarC = t07.c(context);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            n07VarC = null;
        }
        return n07VarC != null && n07VarC.b;
    }

    public static boolean x() {
        try {
            return TextUtils.equals(r32.s(), "ar");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean y(LoginNewActivity loginNewActivity) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            loginNewActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.widthPixels;
            float f2 = displayMetrics.xdpi;
            float f3 = f / f2;
            float f4 = displayMetrics.heightPixels / f2;
            return ((double) Math.round(Math.sqrt((double) ((f4 * f4) + (f3 * f3))))) <= 5.0d || loginNewActivity.getResources().getConfiguration().smallestScreenWidthDp <= 320;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean z(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[A-Za-z0-9]+([-_\\.][A-Za-z0-9]+)*@([A-Za-zd0-9]+[-\\.])+[A-Za-z0-9]{2,4}$").matcher(str).matches();
    }
}
