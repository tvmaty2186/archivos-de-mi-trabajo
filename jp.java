package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jp {
    public static VictorApplication a;
    public static volatile String b;

    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler c(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static String d() {
        String processName = Application.getProcessName();
        processName.getClass();
        return processName;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void e(VictorApplication victorApplication) {
        Object objH;
        String processName;
        BufferedReader bufferedReader;
        String line;
        String strY0;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object next;
        a = victorApplication;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        } else {
            Object systemService = victorApplication.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            int iMyPid = Process.myPid();
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                try {
                    px8 px8Var = Result.Companion;
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/" + iMyPid + "/cmdline")), Charsets.UTF_8), 8192);
                    try {
                        line = bufferedReader.readLine();
                        if (line != null || (strY0 = StringsKt.y0(line, 0)) == null || strY0.length() <= 0) {
                            strY0 = null;
                        }
                        bufferedReader.close();
                        objH = Result.m806constructorimpl(strY0);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            l8c.b(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th3);
                }
                processName = (String) (Result.m812isFailureimpl(objH) ? null : objH);
            } else {
                Iterator<T> it = runningAppProcesses.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                if (runningAppProcessInfo == null || (processName = runningAppProcessInfo.processName) == null) {
                    px8 px8Var3 = Result.Companion;
                    bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/" + iMyPid + "/cmdline")), Charsets.UTF_8), 8192);
                    line = bufferedReader.readLine();
                    if (line != null) {
                        strY0 = null;
                    } else {
                        strY0 = null;
                    }
                    bufferedReader.close();
                    objH = Result.m806constructorimpl(strY0);
                    processName = (String) (Result.m812isFailureimpl(objH) ? null : objH);
                }
            }
        }
        b = processName;
    }

    public static String f(VictorApplication victorApplication) {
        Object next;
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = Application.getProcessName();
            return processName == null ? "" : processName;
        }
        Object systemService = victorApplication.getSystemService("activity");
        String str = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<T> it = runningAppProcesses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
            if (runningAppProcessInfo != null) {
                str = runningAppProcessInfo.processName;
            }
        }
        return str == null ? "" : str;
    }
}
