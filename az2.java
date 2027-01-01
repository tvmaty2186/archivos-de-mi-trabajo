package defpackage;

import com.newleaf.app.android.victor.download.ActiveSource;
import com.newleaf.app.android.victor.download.c;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class az2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ gz2 c;

    public /* synthetic */ az2(c cVar, gz2 gz2Var, int i2) {
        this.a = i2;
        this.b = cVar;
        this.c = gz2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                cVar.a.E(this.c, new dz2(cVar));
                return Unit.a;
            case 1:
                c cVar2 = this.b;
                gz2 gz2Var = this.c;
                i93 i93Var = cVar2.a;
                String strB = gz2Var.b();
                int i2 = gz2Var.d;
                j8c j8cVar = (j8c) i93Var.b;
                j8cVar.getClass();
                e6 e6Var = (e6) ((ConcurrentHashMap) j8cVar.a).get(strB);
                if (e6Var != null) {
                    if (e6Var.e == ActiveSource.IMMEDIATE) {
                        zy5 zy5Var = zy5.a;
                        StringBuilder sbN = dv9.n(e6Var.c, "promote ignored immediate taskId=", " ", i93.M(e6Var.a), " priority=");
                        sbN.append(i2);
                        zy5Var.f("CMSRN-DownloadEngine", sbN.toString());
                    } else {
                        zy5.a.f("CMSRN-DownloadEngine", "promote cancelQueueTask taskId=" + e6Var.c + " running=" + e6Var.f + " " + i93.M(e6Var.a) + " priority=" + i2);
                        i93Var.B(e6Var);
                        try {
                            fd7.c().a.a(e6Var.b);
                            ((ph6) i93Var.c).e(a.b(Integer.valueOf(e6Var.c)));
                            gz2 gz2VarA = gz2.a(e6Var.a, i2);
                            try {
                                i93Var.R(gz2VarA, e6Var.d);
                            } catch (Throwable th) {
                                zy5.a.f("CMSRN-DownloadEngine", "promote runNow exception after cancel " + i93.M(gz2VarA) + " error=" + th);
                                e6Var.d.b(gz2VarA, new ll3("DOWNLOAD_FAILED", th));
                            }
                        } catch (Throwable th2) {
                            ((j8c) i93Var.b).A(e6Var);
                            zy5.a.f("CMSRN-DownloadEngine", "promote cancel exception taskId=" + e6Var.c + " error=" + th2);
                            i93.P(i93Var, e6Var.a, "queue", "promote", th2, "engine_promote_cancel_exception", Integer.valueOf(e6Var.c), 128);
                            throw th2;
                        }
                    }
                    break;
                } else {
                    zy5.a.f("CMSRN-DownloadEngine", "promote ignored noActive id=" + strB + " priority=" + i2);
                }
                return Unit.a;
            default:
                c cVar3 = this.b;
                cVar3.a.R(this.c, new dz2(cVar3));
                return Unit.a;
        }
    }
}
