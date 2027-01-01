package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class u37 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e b;

    public /* synthetic */ u37(e eVar, int i2) {
        this.a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        e eVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                eVar.f2125i.setValue(12);
                eVar.j.setValue(Boolean.TRUE);
                eVar.c.setValue(new ErrException("", ji1.o(R.string.network_exception_des), null, 4, null));
                break;
            default:
                errException.getClass();
                eVar.f2125i.setValue(12);
                eVar.j.setValue(Boolean.TRUE);
                eVar.c.setValue(new ErrException("", ji1.o(R.string.network_exception_des), null, 4, null));
                break;
        }
        return Unit.a;
    }
}
