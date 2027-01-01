package defpackage;

import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hd7 extends qy2 {
    public final /* synthetic */ int b;
    public final /* synthetic */ i93 c;

    public /* synthetic */ hd7(int i2, i93 i93Var) {
        this.b = i2;
        this.c = i93Var;
    }

    @Override // defpackage.qy2
    public final void b(pz2 pz2Var) {
        int i2 = this.b;
        int i3 = 17;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                i93 i93Var = this.c;
                j8c j8cVar = (j8c) i93Var.b;
                int i4 = pz2Var.b;
                e6 e6VarP = j8cVar.p(i4);
                if (e6VarP != null) {
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(i4, "immediate canceled taskId=", " ", i93.M(e6VarP.a)));
                }
                i93Var.Q(pz2Var, "CANCELED", null, "engine_immediate_canceled");
                i93Var.G(pz2Var, new ks6(new ll3("CANCELED"), i3));
                break;
            default:
                boolean zRemove = ((ConcurrentHashMap.KeySetView) ((ph6) this.c.c).b).remove(Integer.valueOf(pz2Var.b));
                j8c j8cVar2 = (j8c) this.c.b;
                if (!zRemove) {
                    e6 e6VarP2 = j8cVar2.p(pz2Var.b);
                    if (e6VarP2 != null) {
                        zy5.a.f("CMSRN-DownloadEngine", jl5.f(pz2Var.b, "queue canceled taskId=", " ", i93.M(e6VarP2.a)));
                    }
                    this.c.Q(pz2Var, "CANCELED", null, "engine_queue_canceled");
                    this.c.G(pz2Var, new ks6(new ll3("CANCELED"), i3));
                } else {
                    e6 e6VarP3 = j8cVar2.p(pz2Var.b);
                    if (e6VarP3 != null) {
                        zy5.a.f("CMSRN-DownloadEngine", jl5.f(pz2Var.b, "queue pausedInternalCancel taskId=", " ", i93.M(e6VarP3.a)));
                    }
                    e6 e6VarP4 = ((j8c) this.c.b).p(pz2Var.b);
                    if (e6VarP4 != null) {
                        e6VarP4.f = false;
                    }
                }
                break;
        }
    }

    @Override // defpackage.qy2
    public final void m(pz2 pz2Var) {
        int i2 = this.b;
        i93 i93Var = this.c;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                j8c j8cVar = (j8c) i93Var.b;
                int i3 = pz2Var.b;
                e6 e6VarP = j8cVar.p(i3);
                if (e6VarP != null) {
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(i3, "immediate completed taskId=", " ", i93.M(e6VarP.a)));
                }
                i93Var.G(pz2Var, new gd7(0));
                break;
            default:
                j8c j8cVar2 = (j8c) i93Var.b;
                int i4 = pz2Var.b;
                e6 e6VarP2 = j8cVar2.p(i4);
                if (e6VarP2 != null) {
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(i4, "queue completed taskId=", " ", i93.M(e6VarP2.a)));
                }
                i93Var.G(pz2Var, new gd7(1));
                break;
        }
    }

    @Override // defpackage.qy2
    public final void n(pz2 pz2Var) {
        int i2 = this.b;
        pz2Var.getClass();
    }

    @Override // defpackage.qy2
    public final void o(pz2 pz2Var, Exception exc) {
        int i2 = this.b;
        int i3 = 17;
        i93 i93Var = this.c;
        pz2Var.getClass();
        exc.getClass();
        switch (i2) {
            case 0:
                j8c j8cVar = (j8c) i93Var.b;
                int i4 = pz2Var.b;
                e6 e6VarP = j8cVar.p(i4);
                if (e6VarP != null) {
                    zy5 zy5Var = zy5.a;
                    StringBuilder sbN = dv9.n(i4, "immediate error taskId=", " ", i93.M(e6VarP.a), " error=");
                    sbN.append(exc);
                    zy5Var.f("CMSRN-DownloadEngine", sbN.toString());
                }
                i93Var.Q(pz2Var, "DOWNLOAD_FAILED", exc, "engine_immediate_error");
                i93Var.G(pz2Var, new ks6(new ll3("DOWNLOAD_FAILED", exc), i3));
                break;
            default:
                j8c j8cVar2 = (j8c) i93Var.b;
                int i5 = pz2Var.b;
                e6 e6VarP2 = j8cVar2.p(i5);
                if (e6VarP2 != null) {
                    zy5 zy5Var2 = zy5.a;
                    StringBuilder sbN2 = dv9.n(i5, "queue error taskId=", " ", i93.M(e6VarP2.a), " error=");
                    sbN2.append(exc);
                    zy5Var2.f("CMSRN-DownloadEngine", sbN2.toString());
                }
                i93Var.Q(pz2Var, "DOWNLOAD_FAILED", exc, "engine_queue_error");
                i93Var.G(pz2Var, new ks6(new ll3("DOWNLOAD_FAILED", exc), i3));
                break;
        }
    }

    @Override // defpackage.qy2
    public final void p(pz2 pz2Var, long j, long j2) {
        int i2 = this.b;
        i93 i93Var = this.c;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                e6 e6VarP = ((j8c) i93Var.b).p(pz2Var.b);
                if (e6VarP != null) {
                    e6VarP.d.a(e6VarP.a, j, j2);
                }
                break;
            default:
                e6 e6VarP2 = ((j8c) i93Var.b).p(pz2Var.b);
                if (e6VarP2 != null) {
                    e6VarP2.d.a(e6VarP2.a, j, j2);
                }
                break;
        }
    }

    @Override // defpackage.qy2
    public final void q(pz2 pz2Var, ResumeFailedCause resumeFailedCause) {
        int i2 = this.b;
        pz2Var.getClass();
        resumeFailedCause.getClass();
    }

    @Override // defpackage.qy2
    public final void r(pz2 pz2Var) {
        int i2 = this.b;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                e6 e6VarP = ((j8c) this.c.b).p(pz2Var.b);
                if (e6VarP != null) {
                    e6VarP.f = true;
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(pz2Var.b, "immediate started taskId=", " ", i93.M(e6VarP.a)));
                }
                break;
            default:
                e6 e6VarP2 = ((j8c) this.c.b).p(pz2Var.b);
                if (e6VarP2 != null) {
                    e6VarP2.f = true;
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(pz2Var.b, "queue started taskId=", " ", i93.M(e6VarP2.a)));
                }
                break;
        }
    }

    @Override // defpackage.qy2
    public final void s(pz2 pz2Var) {
        int i2 = this.b;
        int i3 = 17;
        i93 i93Var = this.c;
        pz2Var.getClass();
        switch (i2) {
            case 0:
                j8c j8cVar = (j8c) i93Var.b;
                int i4 = pz2Var.b;
                e6 e6VarP = j8cVar.p(i4);
                if (e6VarP != null) {
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(i4, "immediate warn taskId=", " ", i93.M(e6VarP.a)));
                }
                i93Var.Q(pz2Var, "DOWNLOAD_FAILED", null, "engine_immediate_warn");
                i93Var.G(pz2Var, new ks6(new ll3("DOWNLOAD_FAILED"), i3));
                break;
            default:
                j8c j8cVar2 = (j8c) i93Var.b;
                int i5 = pz2Var.b;
                e6 e6VarP2 = j8cVar2.p(i5);
                if (e6VarP2 != null) {
                    zy5.a.f("CMSRN-DownloadEngine", jl5.f(i5, "queue warn taskId=", " ", i93.M(e6VarP2.a)));
                }
                i93Var.Q(pz2Var, "DOWNLOAD_FAILED", null, "engine_queue_warn");
                i93Var.G(pz2Var, new ks6(new ll3("DOWNLOAD_FAILED"), i3));
                break;
        }
    }
}
