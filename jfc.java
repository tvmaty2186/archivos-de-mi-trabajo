package defpackage;

import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jfc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ bfc c;

    public /* synthetic */ jfc(bfc bfcVar, long j, int i2) {
        this.a = i2;
        this.b = j;
        this.c = bfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        long j = this.b;
        bfc bfcVar = this.c;
        switch (i2) {
            case 0:
                bfcVar.G().m.g(j);
                bfcVar.zzj().n.b("Session timeout duration set", Long.valueOf(j));
                break;
            default:
                oec oecVar = (oec) bfcVar.b;
                bfcVar.I();
                bfcVar.N();
                bfcVar.zzj().n.a("Resetting analytics data (FE)");
                ngc ngcVarL = bfcVar.L();
                ngcVarL.I();
                tp3 tp3Var = ngcVarL.g;
                ((pgc) tp3Var.d).a();
                oec oecVar2 = (oec) ((ngc) tp3Var.e).b;
                if (oecVar2.g.R(null, vbc.W0)) {
                    tp3Var.b = oecVar2.n.elapsedRealtime();
                } else {
                    tp3Var.b = 0L;
                }
                tp3Var.c = tp3Var.b;
                oecVar.j().R();
                boolean zF = oecVar.f();
                ydc ydcVarG = bfcVar.G();
                ydcVarG.f4622h.g(j);
                if (!TextUtils.isEmpty(ydcVarG.G().x.j())) {
                    ydcVarG.x.k(null);
                }
                ydcVarG.r.g(0L);
                ydcVarG.s.g(0L);
                Boolean boolQ = ((oec) ydcVarG.b).g.Q("firebase_analytics_collection_deactivated");
                if (boolQ == null || !boolQ.booleanValue()) {
                    ydcVarG.N(!zF);
                }
                ydcVarG.y.k(null);
                ydcVarG.z.g(0L);
                ydcVarG.A.c(null);
                xfc xfcVarN = oecVar.n();
                xfcVarN.I();
                xfcVarN.N();
                zzp zzpVarA0 = xfcVarN.a0(false);
                ((oec) xfcVarN.b).k().R();
                xfcVarN.S(new egc(xfcVarN, zzpVarA0, 0));
                bfcVar.L().f.b();
                bfcVar.t = !zF;
                ((oec) bfcVar.b).n().Q(new AtomicReference());
                break;
        }
    }
}
