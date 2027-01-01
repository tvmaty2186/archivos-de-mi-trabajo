package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class o78 {
    public static final o78 a = new o78();

    public static ArrayList a(Context context) {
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
            e80 e80Var = new e80();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                j2b.o("Null processName");
                return null;
            }
            e80Var.a = str2;
            e80Var.b = runningAppProcessInfo.pid;
            byte b = (byte) (e80Var.e | 1);
            e80Var.c = runningAppProcessInfo.importance;
            e80Var.e = (byte) (b | 2);
            e80Var.d = Intrinsics.b(str2, str);
            e80Var.e = (byte) (e80Var.e | 4);
            arrayList2.add(e80Var.a());
        }
        return arrayList2;
    }

    public final su1 b(Context context) {
        Object obj;
        String processName;
        context.getClass();
        int iMyPid = Process.myPid();
        ArrayList arrayListA = a(context);
        int size = arrayListA.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayListA.get(i2);
            i2++;
        } while (((f80) ((su1) obj)).b != iMyPid);
        su1 su1Var = (su1) obj;
        if (su1Var != null) {
            return su1Var;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            processName = Process.myProcessName();
            processName.getClass();
        } else if (i3 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        e80 e80Var = new e80();
        e80Var.a = processName;
        e80Var.b = iMyPid;
        byte b = (byte) (e80Var.e | 1);
        e80Var.c = 0;
        e80Var.d = false;
        e80Var.e = (byte) (((byte) (b | 2)) | 4);
        return e80Var.a();
    }
}
