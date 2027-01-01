package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class dp2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ dp2(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        c cVar = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                int i3 = c.Z;
                errException.getClass();
                cVar.r.setValue(Boolean.TRUE);
                cVar.w = false;
                break;
            case 1:
                int i4 = c.Z;
                errException.getClass();
                cVar.I = false;
                cVar.X = false;
                cVar.b.setValue(5);
                cVar.c.setValue(errException);
                rv.C("DiscoverContentViewModel", "--getDiscoverDataByNet exception=" + errException + " --");
                break;
            case 2:
                int i5 = c.Z;
                errException.getClass();
                rea.j(ji1.o(R.string.network_exception_des));
                cVar.r.setValue(Boolean.TRUE);
                cVar.w = false;
                break;
            case 3:
                int i6 = c.Z;
                errException.getClass();
                cVar.P = false;
                jl5.t("getTodayUpdateBookshelf exception=", errException.getMessage(), cVar.B);
                break;
            default:
                int i7 = c.Z;
                errException.getClass();
                cVar.N = false;
                jl5.t("getWatchHistory  exception=", errException.getMessage(), cVar.B);
                break;
        }
        return Unit.a;
    }
}
