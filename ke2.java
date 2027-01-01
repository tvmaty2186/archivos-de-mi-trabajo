package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ke2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeleteHistoryView b;

    public /* synthetic */ ke2(DeleteHistoryView deleteHistoryView, int i2) {
        this.a = i2;
        this.b = deleteHistoryView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context;
        int i2 = this.a;
        DeleteHistoryView deleteHistoryView = this.b;
        switch (i2) {
            case 0:
                int i3 = DeleteHistoryView.v;
                deleteHistoryView.r();
                le2 le2Var = deleteHistoryView.t;
                if (le2Var != null) {
                    ((HistoryNewFragment) ((ab6) le2Var).b).x();
                }
                break;
            case 1:
                le2 le2Var2 = deleteHistoryView.t;
                if (le2Var2 != null) {
                    HistoryNewFragment historyNewFragment = (HistoryNewFragment) ((ab6) le2Var2).b;
                    if (!((a) historyNewFragment.l()).f2117i.isEmpty() && (context = historyNewFragment.getContext()) != null) {
                        ar5 ar5Var = new ar5(context);
                        ar5Var.l = ji1.o(R.string.library_delete_dialog_tips3);
                        ar5Var.k = context.getString(R.string.cancel);
                        ar5Var.j = context.getString(R.string.remove);
                        ar5Var.f289h = new h9c(historyNewFragment, 24);
                        ar5Var.show();
                    }
                }
                break;
            default:
                int i4 = DeleteHistoryView.v;
                deleteHistoryView.setVisibility(8);
                break;
        }
        return Unit.a;
    }
}
