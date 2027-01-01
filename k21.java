package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.category.b;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class k21 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ k21(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        b bVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                bVar.f2000i.postValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            case 1:
                errException.getClass();
                bVar.g.setValue(UIStatus.STATE_REQUEST_ERROR);
                break;
            default:
                errException.getClass();
                bVar.f2000i.postValue(UIStatus.STATE_REQUEST_ERROR);
                break;
        }
        return Unit.a;
    }
}
