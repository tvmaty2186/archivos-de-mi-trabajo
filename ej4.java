package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.view.DeleteHistoryView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ej4 extends vd7 {
    public final /* synthetic */ HistoryNewFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej4(HistoryNewFragment historyNewFragment) {
        super(false);
        this.d = historyNewFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        HistoryNewFragment historyNewFragment = this.d;
        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
            historyNewFragment.x();
            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
            if (deleteHistoryView2 != null) {
                deleteHistoryView2.r();
                return;
            }
            return;
        }
        FragmentActivity activity = historyNewFragment.getActivity();
        if (activity != null) {
            if (!activity.isTaskRoot()) {
                activity.finish();
            } else if (!xxa.a.O()) {
                activity.moveTaskToBack(false);
            } else {
                f(false);
                activity.getOnBackPressedDispatcher().d();
            }
        }
    }
}
