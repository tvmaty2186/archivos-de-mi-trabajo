package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class h7c extends y6c {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ y6c c;
    public final /* synthetic */ mzb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7c(mzb mzbVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, y6c y6cVar) {
        super(taskCompletionSource);
        this.b = taskCompletionSource2;
        this.c = y6cVar;
        this.d = mzbVar;
    }

    @Override // defpackage.y6c
    public final void c() {
        synchronized (this.d.f) {
            try {
                mzb mzbVar = this.d;
                TaskCompletionSource taskCompletionSource = this.b;
                mzbVar.e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new byb(mzbVar, taskCompletionSource));
                if (this.d.l.getAndIncrement() > 0) {
                    this.d.b.b("Already connected to the service.", new Object[0]);
                }
                mzb.b(this.d, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
