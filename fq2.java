package defpackage;

import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fq2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;

    public /* synthetic */ fq2(e eVar, int i2) {
        this.a = 0;
        this.c = eVar;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        e eVar = this.c;
        int i3 = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                errException.getClass();
                eVar.o = false;
                if (i3 == eVar.n) {
                    eVar.b.setValue(5);
                    eVar.c.setValue(errException);
                    rv.C("DiscoverFirstChannelViewModel", "--getNetData exception=" + errException + " --");
                }
                break;
            case 1:
                errException.getClass();
                rv.C("DiscoverFirstChannelViewModel", "--getLocalData exception=" + errException + " --");
                if (i3 == eVar.n) {
                    eVar.o(RefreshScene.OTHER);
                }
                break;
            default:
                errException.getClass();
                if (i3 == eVar.n) {
                    eVar.b.setValue(5);
                    eVar.c.setValue(errException);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ fq2(int i2, e eVar, int i3) {
        this.a = i3;
        this.b = i2;
        this.c = eVar;
    }
}
