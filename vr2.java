package defpackage;

import com.newleaf.app.android.victor.dialog.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vr2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ vr2(e eVar, int i2) {
        this.a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                ds2 ds2Var = eVar.f;
                if (ds2Var != null) {
                    ds2Var.invoke();
                }
                eVar.dismiss();
                break;
            default:
                ds2 ds2Var2 = eVar.e;
                if (ds2Var2 != null) {
                    ds2Var2.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
