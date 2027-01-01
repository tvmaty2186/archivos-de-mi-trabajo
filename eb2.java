package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class eb2 implements wb2, fka {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eb2(boolean z, Object obj, Object obj2, Object obj3) {
        this.b = obj;
        this.c = obj2;
        this.a = z;
        this.d = obj3;
    }

    @Override // defpackage.wb2
    public ImmutableList c(int i2, uga ugaVar, int[] iArr) {
        cc2 cc2Var = (cc2) this.b;
        pb2 pb2Var = (pb2) this.c;
        int[] iArr2 = (int[]) this.d;
        cc2Var.getClass();
        hb2 hb2Var = new hb2(cc2Var, pb2Var);
        int i3 = iArr2[i2];
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (int i4 = 0; i4 < ugaVar.a; i4++) {
            ev4VarBuilder.d(new ib2(i2, ugaVar, i4, pb2Var, iArr[i4], this.a, hb2Var, i3));
        }
        return ev4VarBuilder.b();
    }

    @Override // defpackage.fka
    public void d(Exception exc) throws Throwable {
        xt8 xt8Var = (xt8) this.b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
        b70 b70Var = (b70) this.d;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.a) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new fr7(18, xt8Var, countDownLatch)).start();
            ExecutorService executorService = pya.a;
            boolean z2 = false;
            try {
                long jNanoTime = 2000000000;
                long jNanoTime2 = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(jNanoTime, TimeUnit.NANOSECONDS);
                            break;
                        } catch (Throwable th) {
                            th = th;
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        jNanoTime = jNanoTime2 - System.nanoTime();
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(b70Var);
    }
}
