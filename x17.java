package defpackage;

import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x17 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewDeleteHistoryView b;

    public /* synthetic */ x17(NewDeleteHistoryView newDeleteHistoryView, int i2) {
        this.a = i2;
        this.b = newDeleteHistoryView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        NewDeleteHistoryView newDeleteHistoryView = this.b;
        switch (i2) {
            case 0:
                int i3 = NewDeleteHistoryView.u;
                newDeleteHistoryView.r();
                y17 y17Var = newDeleteHistoryView.t;
                if (y17Var != null) {
                    ((NewHistoryViewAllFragment) ((iy4) y17Var).a).x();
                }
                break;
            default:
                int i4 = NewDeleteHistoryView.u;
                newDeleteHistoryView.setVisibility(8);
                break;
        }
        return Unit.a;
    }
}
