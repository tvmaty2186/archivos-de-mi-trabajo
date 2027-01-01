package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cd2 implements fd2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ed2 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ cd2(ed2 ed2Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i2) {
        this.a = i2;
        this.b = ed2Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // defpackage.fd2
    public final ScheduledFuture a(oz6 oz6Var) {
        int i2 = this.a;
        Runnable runnable = this.c;
        ed2 ed2Var = this.b;
        switch (i2) {
            case 0:
                return ed2Var.b.scheduleAtFixedRate(new dd2(ed2Var, runnable, oz6Var, 0), this.d, this.e, this.f);
            default:
                return ed2Var.b.scheduleWithFixedDelay(new dd2(ed2Var, runnable, oz6Var, 2), this.d, this.e, this.f);
        }
    }
}
