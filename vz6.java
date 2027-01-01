package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vz6 implements xz6, Continuation {
    public final /* synthetic */ CountDownLatch a;

    public /* synthetic */ vz6(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        this.a.countDown();
        return null;
    }
}
