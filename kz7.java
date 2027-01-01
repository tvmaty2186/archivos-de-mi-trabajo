package defpackage;

import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class kz7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ kz7(h hVar, Function1 function1, int i2) {
        this.a = i2;
        this.b = hVar;
        this.c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        Function1 function1 = this.c;
        h hVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                mr6 mr6Var = h.h2;
                errException.getClass();
                hVar.n1 = false;
                if (function1 != null) {
                    function1.invoke(errException);
                }
                break;
            default:
                mr6 mr6Var2 = h.h2;
                errException.getClass();
                hVar.o1 = false;
                if (function1 != null) {
                    function1.invoke(errException);
                }
                break;
        }
        return Unit.a;
    }
}
