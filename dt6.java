package defpackage;

import com.newleaf.app.android.victor.library.viewmodel.c;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dt6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ct6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ c d;
    public final /* synthetic */ String e;

    public /* synthetic */ dt6(ct6 ct6Var, int i2, c cVar, String str, int i3) {
        this.a = i3;
        this.b = ct6Var;
        this.c = i2;
        this.d = cVar;
        this.e = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        String str = this.e;
        c cVar = this.d;
        int i3 = this.c;
        ct6 ct6Var = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                if (ct6Var.f2571i == i3) {
                    ct6Var.e = false;
                    ct6Var.g = true;
                    if (!ct6Var.a.isEmpty()) {
                        cVar.c.setValue(errException);
                    }
                    cVar.f2120h.setValue(str);
                    cVar.j(ct6Var);
                }
                break;
            default:
                errException.getClass();
                if (ct6Var.f2571i == i3) {
                    ct6Var.f2570h = false;
                    cVar.c.setValue(errException);
                    cVar.f2120h.setValue(str);
                }
                break;
        }
        return Unit.a;
    }
}
