package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p73 extends f6c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f6c f3860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f3861i;

    public p73(f6c f6cVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f3860h = f6cVar;
        this.f3861i = threadPoolExecutor;
    }

    @Override // defpackage.f6c
    public final void F(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f3861i;
        try {
            this.f3860h.F(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.f6c
    public final void G(ve9 ve9Var) {
        ThreadPoolExecutor threadPoolExecutor = this.f3861i;
        try {
            this.f3860h.G(ve9Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
