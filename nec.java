package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class nec implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ bfc b;

    public nec(bfc bfcVar) {
        this.a = 3;
        this.b = bfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.g0();
                break;
            case 1:
                bfc bfcVar = this.b;
                bfcVar.I();
                if (bfcVar.G().v.b()) {
                    bfcVar.zzj().n.a("Deferred Deep Link already retrieved. Not fetching again.");
                } else {
                    long jF = bfcVar.G().w.f();
                    bfcVar.G().w.g(1 + jF);
                    if (jF >= 5) {
                        bfcVar.zzj().j.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        bfcVar.G().v.a(true);
                    } else {
                        if (bfcVar.u == null) {
                            bfcVar.u = new ifc(bfcVar, (oec) bfcVar.b, 3);
                        }
                        bfcVar.u.b(0L);
                    }
                }
                break;
            case 2:
                this.b.g0();
                break;
            case 3:
                cfc cfcVar = this.b.s;
                oec oecVar = cfcVar.a;
                gec gecVar = oecVar.j;
                bfc bfcVar2 = oecVar.p;
                ydc ydcVar = oecVar.f3799h;
                oec.e(gecVar);
                gecVar.I();
                if (cfcVar.c()) {
                    if (cfcVar.d()) {
                        oec.b(ydcVar);
                        ydcVar.y.k(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        oec.c(bfcVar2);
                        bfcVar2.l0(bundle, TTConst.TRACK_TYPE_AUTO, "_cmpx");
                    } else {
                        oec.b(ydcVar);
                        h20 h20Var = ydcVar.y;
                        String strJ = h20Var.j();
                        if (TextUtils.isEmpty(strJ)) {
                            odc odcVar = oecVar.f3800i;
                            oec.e(odcVar);
                            odcVar.f3792h.a("Cache still valid but referrer not found");
                        } else {
                            long jF2 = ((ydcVar.z.f() / 3600000) - 1) * 3600000;
                            Uri uri = Uri.parse(strJ);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(uri.getPath(), bundle2);
                            for (String str : uri.getQueryParameterNames()) {
                                bundle2.putString(str, uri.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", jF2);
                            Object obj = pair.first;
                            String str2 = obj == null ? MBridgeConstans.DYNAMIC_VIEW_WX_APP : (String) obj;
                            oec.c(bfcVar2);
                            bfcVar2.l0((Bundle) pair.second, str2, "_cmp");
                        }
                        h20Var.k(null);
                    }
                    oec.b(ydcVar);
                    ydcVar.z.g(0L);
                    break;
                }
                break;
            default:
                this.b.g0();
                break;
        }
    }

    public /* synthetic */ nec(int i2) {
        this.a = i2;
    }
}
