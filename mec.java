package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdi;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mec extends FutureTask implements Comparable {
    public final long a;
    public final boolean b;
    public final String c;
    public final /* synthetic */ gec d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mec(gec gecVar, Callable callable, boolean z) {
        super(zzdi.zza().zza(callable));
        this.d = gecVar;
        Preconditions.checkNotNull("Task exception on worker thread");
        long andIncrement = gec.l.getAndIncrement();
        this.a = andIncrement;
        this.c = "Task exception on worker thread";
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            gecVar.zzj().g.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mec mecVar = (mec) obj;
        boolean z = mecVar.b;
        boolean z2 = this.b;
        if (z2 != z) {
            return z2 ? -1 : 1;
        }
        long j = mecVar.a;
        long j2 = this.a;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        this.d.zzj().f3792h.b("Two tasks share the same index. index", Long.valueOf(j2));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.d.zzj().g.b(this.c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mec(gec gecVar, Runnable runnable, boolean z, String str) {
        super(zzdi.zza().zza(runnable), null);
        this.d = gecVar;
        Preconditions.checkNotNull(str);
        long andIncrement = gec.l.getAndIncrement();
        this.a = andIncrement;
        this.c = str;
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            gecVar.zzj().g.a("Tasks index overflow");
        }
    }
}
