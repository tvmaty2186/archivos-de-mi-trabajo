package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import com.google.firebase.crashlytics.internal.settings.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ev1 {
    public static final HashMap f;
    public static final String g;
    public final Context a;
    public final ur4 b;
    public final lv c;
    public final py5 d;
    public final a e;

    static {
        HashMap map = new HashMap();
        f = map;
        k5c.z(5, map, "armeabi", 6, "armeabi-v7a");
        k5c.z(9, map, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        g = "Crashlytics Android SDK/19.4.0";
    }

    public ev1(Context context, ur4 ur4Var, lv lvVar, py5 py5Var, a aVar) {
        this.a = context;
        this.b = ur4Var;
        this.c = lvVar;
        this.d = py5Var;
        this.e = aVar;
    }

    public static x70 c(ve9 ve9Var, int i2) {
        String str = (String) ve9Var.c;
        String str2 = (String) ve9Var.b;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) ve9Var.d;
        int i3 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        ve9 ve9Var2 = (ve9) ve9Var.e;
        if (i2 >= 8) {
            ve9 ve9Var3 = ve9Var2;
            while (ve9Var3 != null) {
                ve9Var3 = (ve9) ve9Var3.e;
                i3++;
            }
        }
        w70 w70VarA = nu1.a();
        w70VarA.f(str);
        w70VarA.e(str2);
        w70VarA.c(d(stackTraceElementArr, 4));
        w70VarA.d(i3);
        if (ve9Var2 != null && i3 == 0) {
            w70VarA.b(c(ve9Var2, i2 + 1));
        }
        return w70VarA.a();
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i2) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            c80 c80VarA = pu1.a();
            c80VarA.c(i2);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            c80VarA.e(jMax);
            c80VarA.f(str);
            c80VarA.b(fileName);
            c80VarA.d(lineNumber);
            arrayList.add(c80VarA.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final List a() {
        u70 u70VarA = mu1.a();
        u70VarA.b(0L);
        u70VarA.d(0L);
        lv lvVar = this.c;
        u70VarA.c(lvVar.e);
        u70VarA.e(lvVar.b);
        return Collections.singletonList(u70VarA.a());
    }

    public final h80 b(int i2) {
        Context context = this.a;
        eg0 eg0VarI = eg0.i(context);
        Float fJ = eg0VarI.j();
        Double dValueOf = fJ != null ? Double.valueOf(fJ.doubleValue()) : null;
        int iK = eg0VarI.k();
        boolean z = false;
        if (!ki1.x() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z = true;
        }
        long jH = ki1.h(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j = jH - memoryInfo.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        g80 g80VarA = uu1.a();
        g80VarA.b(dValueOf);
        g80VarA.c(iK);
        g80VarA.f(z);
        g80VarA.e(i2);
        g80VarA.g(j);
        g80VarA.d(blockCount);
        return g80VarA.a();
    }
}
