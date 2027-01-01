package defpackage;

import com.newleaf.app.android.victor.dialog.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rr2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ rr2(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                if (cVar.f1966h != null) {
                    Unit unit = Unit.a;
                }
                cVar.dismiss();
                break;
            default:
                ds2 ds2Var = cVar.g;
                if (ds2Var != null) {
                    ds2Var.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
