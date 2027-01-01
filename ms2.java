package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ms2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ ms2(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        g gVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                int i3 = g.I;
                errException.getClass();
                gVar.D = false;
                gVar.b.setValue(5);
                gVar.c.setValue(errException);
                rv.C("DiscoverSeriesCombineViewModel", "--getDiscoverDataByNet exception=" + errException + " --");
                break;
            default:
                int i4 = g.I;
                errException.getClass();
                rea.j(ji1.o(R.string.network_exception_des));
                gVar.r.setValue(Boolean.TRUE);
                gVar.D = false;
                break;
        }
        return Unit.a;
    }
}
