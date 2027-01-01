package defpackage;

import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a;
import com.newleaf.app.android.victor.net.exception.ErrException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class uo2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ uo2(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                int i3 = a.M;
                aVar.x = false;
                aVar.r.setValue(Boolean.TRUE);
                rv.C("DiscoverDataHelper", "--DiscoverCategoryViewModel  loadMoreBooks-> checkAndQueryCategoryTagInfo-> errorCallback=" + ((Throwable) obj) + " --");
                break;
            case 1:
                List list = (List) obj;
                int i4 = a.M;
                list.getClass();
                aVar.x = false;
                ArrayList arrayList = aVar.K;
                arrayList.clear();
                arrayList.addAll(list);
                a.C(aVar, null, null, 6);
                break;
            default:
                ErrException errException = (ErrException) obj;
                int i5 = a.M;
                errException.getClass();
                aVar.G = false;
                aVar.b.setValue(5);
                aVar.c.setValue(errException);
                rv.C("DiscoverCategoryViewModel", "--getDiscoverDataByNet exception=" + errException + " --");
                break;
        }
        return Unit.a;
    }
}
