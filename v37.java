package defpackage;

import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v37 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewMyListWatchListEditView b;

    public /* synthetic */ v37(NewMyListWatchListEditView newMyListWatchListEditView, int i2) {
        this.a = i2;
        this.b = newMyListWatchListEditView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NewMyListWatchListEditView newMyListWatchListEditView = this.b;
        switch (i2) {
            case 0:
                int i3 = NewMyListWatchListEditView.z;
                newMyListWatchListEditView.q();
                break;
            default:
                e eVar = newMyListWatchListEditView.w;
                if (eVar != null) {
                    eVar.l(CollectionsKt.t0(newMyListWatchListEditView.v));
                }
                break;
        }
        return Unit.a;
    }
}
