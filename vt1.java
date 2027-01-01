package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.settings.a;
import java.util.concurrent.Callable;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vt1 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ a d;
    public final /* synthetic */ com.google.firebase.crashlytics.internal.common.a e;

    public vt1(com.google.firebase.crashlytics.internal.common.a aVar, long j, Throwable th, Thread thread, a aVar2) {
        this.e = aVar;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = aVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        long j = this.a;
        long j2 = j / 1000;
        com.google.firebase.crashlytics.internal.common.a aVar = this.e;
        String strE = aVar.e();
        if (strE == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        aVar.c.f();
        em3 em3Var = aVar.m;
        em3Var.getClass();
        em3Var.h(this.b, this.c, "crash", new xc3(strE, j2, b.d()), true);
        aVar.d(j);
        a aVar2 = this.d;
        aVar.b(false, aVar2, false);
        aVar.c(new ow0().a, Boolean.FALSE);
        return !aVar.b.h() ? Tasks.forResult(null) : ((TaskCompletionSource) aVar2.f1095i.get()).getTask().onSuccessTask(aVar.e.a, new gz6(13, this, strE));
    }
}
