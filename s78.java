package defpackage;

import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class s78 {
    public final int a = Runtime.getRuntime().availableProcessors();
    public nt1 b;

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    public final LinkedHashMap a() {
        Double dValueOf;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long elapsedCpuTime = Process.getElapsedCpuTime();
        nt1 nt1Var = new nt1(jElapsedRealtime, elapsedCpuTime);
        nt1 nt1Var2 = this.b;
        this.b = nt1Var;
        if (nt1Var2 != null) {
            long j = jElapsedRealtime - nt1Var2.a;
            long j2 = elapsedCpuTime - nt1Var2.b;
            if (j <= 0 || j2 < 0) {
                dValueOf = null;
            } else {
                int i2 = this.a;
                if (i2 < 1) {
                    i2 = 1;
                }
                dValueOf = Double.valueOf(jg8.b(((j2 * 100.0d) / j) / ((double) i2), 0.0d, 100.0d));
            }
        } else {
            dValueOf = null;
        }
        Runtime runtime = Runtime.getRuntime();
        return b.k(b.g(new Pair("heap_used_kb", Long.valueOf((runtime.totalMemory() - runtime.freeMemory()) / 1024)), new Pair("heap_free_kb", Long.valueOf(runtime.freeMemory() / 1024)), new Pair("heap_total_kb", Long.valueOf(runtime.totalMemory() / 1024)), new Pair("heap_max_kb", Long.valueOf(runtime.maxMemory() / 1024)), new Pair("native_heap_allocated_kb", Long.valueOf(Debug.getNativeHeapAllocatedSize() / 1024)), new Pair("native_heap_size_kb", Long.valueOf(Debug.getNativeHeapSize() / 1024)), new Pair("java_active_thread_count", Integer.valueOf(Thread.activeCount())), new Pair("available_processors", Integer.valueOf(runtime.availableProcessors()))), b.g(new Pair("captured_elapsed_ms", Long.valueOf(jElapsedRealtime)), new Pair("cpu_window_ms", nt1Var2 != null ? Long.valueOf(jElapsedRealtime - nt1Var2.a) : null), new Pair("process_cpu_percent", dValueOf), new Pair("cpu_sample_ready", Boolean.valueOf(dValueOf != null))));
    }

    public final void b() {
        this.b = null;
    }
}
