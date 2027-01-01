package defpackage;

import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.profile.ugcPlayList.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class nqa implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ nqa(a aVar, int i2) {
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
                aVar.p.postValue(11);
                break;
            default:
                errException.getClass();
                aVar.s = false;
                aVar.r = errException.getMsg();
                aVar.q.postValue(2);
                break;
        }
        return Unit.a;
    }
}
