package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a0c {
    public final n1c a;
    public final r1c b;

    public a0c(n1c n1cVar, r1c r1cVar) {
        this.a = n1cVar;
        this.b = r1cVar;
    }

    public final Task a(j3c j3cVar) {
        long j = j3cVar.a;
        Object[] objArr = {Long.valueOf(j)};
        n1c n1cVar = this.a;
        n1cVar.a.b("warmUpIntegrityToken(%s)", objArr);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        j1c j1cVar = new j1c(n1cVar, taskCompletionSource, j, taskCompletionSource);
        mzb mzbVar = n1cVar.e;
        mzbVar.getClass();
        mzbVar.a().post(new h7c(mzbVar, j1cVar.d(), taskCompletionSource, j1cVar));
        return taskCompletionSource.getTask().onSuccessTask(new ah6(26, this, j3cVar));
    }
}
