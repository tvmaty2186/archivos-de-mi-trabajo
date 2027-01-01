package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d35 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ d35(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        a aVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                if (!Intrinsics.b(aVar.S.getValue(), Boolean.TRUE)) {
                    aVar.b.setValue(-1);
                    rv.C("interact_Player", "loadDetailAndCatalogue err");
                }
                break;
            default:
                errException.getClass();
                aVar.b.setValue(0);
                rea.g(R.string.network_exception_des);
                break;
        }
        return Unit.a;
    }
}
