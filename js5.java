package defpackage;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.crazymaple.common.base.AppConfig;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class js5 {
    public static final float a;
    public static is5 b;
    public static final long c;
    public static final float d;
    public static final int e;
    public static boolean f;

    static {
        a = r32.z().booleanValue() ? 0.7f : 0.8f;
        b = new is5(false, 0L, 0L, 0L, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0);
        long jY = (r32.y() / 1024) / 1024;
        c = jY;
        d = jY * (r32.z().booleanValue() ? 0.4f : 0.5f);
        e = 800;
    }

    public static LinkedHashMap a() {
        Runtime runtime = Runtime.getRuntime();
        long j = runtime.totalMemory();
        long jFreeMemory = runtime.freeMemory();
        long jMaxMemory = runtime.maxMemory();
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
        long nativeHeapSize = Debug.getNativeHeapSize();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("heap_used_kb", Long.valueOf((j - jFreeMemory) / 1024));
        linkedHashMap.put("heap_free_kb", Long.valueOf(jFreeMemory / 1024));
        linkedHashMap.put("heap_total_kb", Long.valueOf(j / 1024));
        linkedHashMap.put("heap_max_kb", Long.valueOf(jMaxMemory / 1024));
        linkedHashMap.put("native_heap_allocated_kb", Long.valueOf(nativeHeapAllocatedSize / 1024));
        linkedHashMap.put("native_heap_size_kb", Long.valueOf(nativeHeapSize / 1024));
        linkedHashMap.put("java_active_thread_count", Integer.valueOf(Thread.activeCount()));
        linkedHashMap.put("available_processors", Integer.valueOf(runtime.availableProcessors()));
        linkedHashMap.put("total_ram_mb", Long.valueOf(c));
        return linkedHashMap;
    }

    public static is5 b() {
        Object systemService = AppConfig.INSTANCE.getApplication().getSystemService("activity");
        systemService.getClass();
        ActivityManager activityManager = (ActivityManager) systemService;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        Runtime runtime = Runtime.getRuntime();
        long j = runtime.totalMemory();
        long jFreeMemory = runtime.freeMemory();
        long j2 = j - jFreeMemory;
        long jMaxMemory = runtime.maxMemory();
        int iActiveCount = Thread.activeCount();
        int iAvailableProcessors = runtime.availableProcessors();
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
        long nativeHeapSize = Debug.getNativeHeapSize();
        if (r32.z().booleanValue()) {
            Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()});
            processMemoryInfo.getClass();
            Debug.MemoryInfo memoryInfo2 = processMemoryInfo.length == 0 ? null : processMemoryInfo[0];
            int totalPss = memoryInfo2 != null ? memoryInfo2.getTotalPss() : 0;
            b = new is5(memoryInfo.lowMemory, j2, jMaxMemory, nativeHeapAllocatedSize, totalPss, e(memoryInfo2, "summary.graphics"), e(memoryInfo2, "summary.java-heap"), e(memoryInfo2, "summary.native-heap"), memoryInfo.availMem, j2, j, jFreeMemory, nativeHeapSize, iActiveCount, iAvailableProcessors);
        } else {
            b = new is5(memoryInfo.lowMemory, j2, jMaxMemory, nativeHeapAllocatedSize, 0, 0L, 0L, 0L, memoryInfo.availMem, j2, j, jFreeMemory, nativeHeapSize, iActiveCount, iAvailableProcessors);
        }
        return b;
    }

    public static int c() {
        is5 is5Var = b;
        long j = is5Var.c;
        if ((j > 0 ? (is5Var.b / j) * 100.0f : 0.0f) >= a * 100.0f) {
            return 1;
        }
        if (is5Var.a) {
            return 2;
        }
        return f ? 3 : 0;
    }

    public static int d() {
        long j = b.d;
        if (j * 9.5367431640625E-7d >= d) {
            return 1;
        }
        return ((double) j) * 9.5367431640625E-7d >= ((double) e) ? 2 : 0;
    }

    public static long e(Debug.MemoryInfo memoryInfo, String str) {
        String memoryStat;
        Long lW0;
        if (memoryInfo == null || (memoryStat = memoryInfo.getMemoryStat(str)) == null || (lW0 = StringsKt.w0(memoryStat)) == null) {
            return 0L;
        }
        return lW0.longValue();
    }
}
