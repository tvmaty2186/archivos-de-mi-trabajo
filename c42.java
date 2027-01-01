package defpackage;

import com.facebook.imagepipeline.core.DownsampleMode;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c42 implements a88 {
    public final z64 a;
    public final Executor b;
    public final gs4 c;
    public final ph6 d;
    public final DownsampleMode e;
    public final boolean f;
    public final a88 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final opb f405i;

    public c42(z64 z64Var, ExecutorService executorService, gs4 gs4Var, ph6 ph6Var, DownsampleMode downsampleMode, boolean z, a88 a88Var, int i2, opb opbVar) {
        z64Var.getClass();
        executorService.getClass();
        gs4Var.getClass();
        ph6Var.getClass();
        downsampleMode.getClass();
        a88Var.getClass();
        opbVar.getClass();
        this.a = z64Var;
        this.b = executorService;
        this.c = gs4Var;
        this.d = ph6Var;
        this.e = downsampleMode;
        this.f = z;
        this.g = a88Var;
        this.f404h = i2;
        this.f405i = opbVar;
    }

    @Override // defpackage.a88
    public final void b(jd0 jd0Var, og0 og0Var) {
        c42 c42Var;
        og0 og0Var2;
        jd0 y32Var;
        jd0Var.getClass();
        og0Var.getClass();
        w34.y();
        ut4 ut4Var = og0Var.a;
        if (qwa.c(ut4Var.b) || xt4.c(ut4Var.b)) {
            c42Var = this;
            og0Var2 = og0Var;
            y32Var = new y32(c42Var, jd0Var, og0Var2, new p98(this.a), this.d, this.f404h);
        } else {
            y32Var = new x32(this, jd0Var, og0Var, this.f404h);
            c42Var = this;
            og0Var2 = og0Var;
        }
        c42Var.g.b(y32Var, og0Var2);
    }
}
