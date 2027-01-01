package defpackage;

import com.unity3d.ads.BuildConfig;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nv2 implements br1 {
    public final /* synthetic */ d88 a;
    public final /* synthetic */ og0 b;
    public final /* synthetic */ jd0 c;
    public final /* synthetic */ ov2 d;

    public nv2(ov2 ov2Var, d88 d88Var, og0 og0Var, jd0 jd0Var) {
        this.d = ov2Var;
        this.a = d88Var;
        this.b = og0Var;
        this.c = jd0Var;
    }

    @Override // defpackage.br1
    public final void a(d8a d8aVar) {
        boolean z;
        Object obj;
        ov2 ov2Var = this.d;
        d88 d88Var = this.a;
        jd0 jd0Var = this.c;
        og0 og0Var = this.b;
        synchronized (d8aVar.a) {
            z = d8aVar.c;
        }
        if (z || (d8aVar.d() && (d8aVar.c() instanceof CancellationException))) {
            d88Var.g(og0Var, "DiskCacheProducer");
            jd0Var.c();
            return;
        }
        if (d8aVar.d()) {
            d88Var.b(og0Var, "DiskCacheProducer", d8aVar.c(), null);
            ((ov2) ov2Var.d).b(jd0Var, og0Var);
            return;
        }
        synchronized (d8aVar.a) {
            obj = d8aVar.d;
        }
        o83 o83Var = (o83) obj;
        if (o83Var == null) {
            d88Var.c(og0Var, "DiskCacheProducer", ov2.c(d88Var, og0Var, false, 0));
            ((ov2) ov2Var.d).b(jd0Var, og0Var);
            return;
        }
        d88Var.c(og0Var, "DiskCacheProducer", ov2.c(d88Var, og0Var, true, o83Var.k()));
        d88Var.d(og0Var, "DiskCacheProducer", true);
        og0Var.j("disk", BuildConfig.FLAVOR);
        jd0Var.i(1.0f);
        jd0Var.g(1, o83Var);
        o83Var.close();
    }
}
