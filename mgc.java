package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mgc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ ngc c;

    public /* synthetic */ mgc(ngc ngcVar, long j, int i2) {
        this.a = i2;
        this.b = j;
        this.c = ngcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ngc ngcVar = this.c;
        switch (i2) {
            case 0:
                ngcVar.I();
                tp3 tp3Var = ngcVar.g;
                ngcVar.P();
                pdc pdcVar = ngcVar.zzj().o;
                long j = this.b;
                pdcVar.b("Activity resumed, time", Long.valueOf(j));
                oec oecVar = (oec) ngcVar.b;
                boolean zR = oecVar.g.R(null, vbc.V0);
                fac facVar = oecVar.g;
                if (zR) {
                    if (facVar.T() || ngcVar.e) {
                        ((ngc) tp3Var.e).I();
                        ((pgc) tp3Var.d).a();
                        tp3Var.b = j;
                        tp3Var.c = j;
                    }
                } else if (facVar.T() || ngcVar.G().u.b()) {
                    ((ngc) tp3Var.e).I();
                    ((pgc) tp3Var.d).a();
                    tp3Var.b = j;
                    tp3Var.c = j;
                }
                y8c y8cVar = ngcVar.f3720h;
                ngc ngcVar2 = (ngc) y8cVar.c;
                ngcVar2.I();
                ogc ogcVar = (ogc) y8cVar.b;
                if (ogcVar != null) {
                    ngcVar2.d.removeCallbacks(ogcVar);
                }
                ngcVar2.G().u.a(false);
                ngcVar2.I();
                ngcVar2.e = false;
                if (((oec) ngcVar2.b).g.R(null, vbc.T0) && ngcVar2.J().o) {
                    ngcVar2.zzj().o.a("Retrying trigger URI registration in foreground");
                    ngcVar2.J().i0();
                }
                ppb ppbVar = ngcVar.f;
                ngc ngcVar3 = (ngc) ppbVar.a;
                oec oecVar2 = (oec) ngcVar3.b;
                ngcVar3.I();
                if (oecVar2.f()) {
                    ppbVar.c(oecVar2.n.currentTimeMillis());
                }
                break;
            default:
                ngcVar.I();
                ngcVar.P();
                pdc pdcVar2 = ngcVar.zzj().o;
                long j2 = this.b;
                pdcVar2.b("Activity paused, time", Long.valueOf(j2));
                y8c y8cVar2 = ngcVar.f3720h;
                ngc ngcVar4 = (ngc) y8cVar2.c;
                ogc ogcVar2 = new ogc(y8cVar2, ((oec) ngcVar4.b).n.currentTimeMillis(), j2);
                y8cVar2.b = ogcVar2;
                ngcVar4.d.postDelayed(ogcVar2, 2000L);
                if (((oec) ngcVar.b).g.T()) {
                    ((pgc) ngcVar.g.d).a();
                }
                break;
        }
    }
}
