package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class w27 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewMyListEditView b;

    public /* synthetic */ w27(NewMyListEditView newMyListEditView, int i2) {
        this.a = i2;
        this.b = newMyListEditView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        e eVar;
        ArrayList arrayList;
        int i2 = this.a;
        NewMyListEditView newMyListEditView = this.b;
        switch (i2) {
            case 0:
                int i3 = NewMyListEditView.y;
                newMyListEditView.q();
                break;
            default:
                int i4 = NewMyListEditView.y;
                LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.FALSE);
                e eVar2 = newMyListEditView.t;
                if (((eVar2 == null || (arrayList = eVar2.f2124h) == null) ? 0 : arrayList.size()) > 0 && (eVar = newMyListEditView.t) != null) {
                    eVar.k();
                }
                break;
        }
        return Unit.a;
    }
}
