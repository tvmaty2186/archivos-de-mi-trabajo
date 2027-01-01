package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i27 extends vd7 {
    public final /* synthetic */ NewHistoryViewAllFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i27(NewHistoryViewAllFragment newHistoryViewAllFragment) {
        super(false);
        this.d = newHistoryViewAllFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        NewHistoryViewAllFragment newHistoryViewAllFragment = this.d;
        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
            newHistoryViewAllFragment.x();
            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
            if (newDeleteHistoryView2 != null) {
                newDeleteHistoryView2.r();
                return;
            }
            return;
        }
        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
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
