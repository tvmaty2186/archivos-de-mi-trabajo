package defpackage;

import com.newleaf.app.android.victor.download.a;
import com.newleaf.app.android.victor.download.c;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ez2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ez2(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        boolean zIsEmpty;
        int i2 = this.a;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                zy5 zy5Var = zy5.a;
                c cVar = (c) obj2;
                gz2 gz2Var = (gz2) obj3;
                zy5Var.f("CMSRN-DownloadController", "startNowSuspend canceled ".concat(c.e(gz2Var)));
                String strB = gz2Var.b();
                fz2 fz2Var = (fz2) obj4;
                a aVar = (a) cVar.b.get(strB);
                if (aVar == null) {
                    zIsEmpty = false;
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList = aVar.b;
                    copyOnWriteArrayList.remove(fz2Var);
                    zy5Var.f("CMSRN-DownloadController", "detachListener id=" + strB + " listeners=" + copyOnWriteArrayList.size());
                    zIsEmpty = copyOnWriteArrayList.isEmpty();
                }
                if (zIsEmpty) {
                    cVar.b(gz2Var.b());
                }
                break;
            default:
                jq7 jq7Var = (jq7) obj4;
                qr5 qr5Var = (qr5) obj3;
                ns1 ns1Var = (ns1) obj2;
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                if (ns1Var.s(emptyCoroutineContext)) {
                    ns1Var.d(emptyCoroutineContext, new gub(qr5Var, jq7Var, 1));
                } else {
                    qr5Var.c(jq7Var);
                }
                break;
        }
        return Unit.a;
    }
}
