package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.widget.MyListEditView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qt6 extends vd7 {
    public final /* synthetic */ MyListFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt6(MyListFragment myListFragment) {
        super(false);
        this.d = myListFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        MyListFragment myListFragment = this.d;
        MyListEditView myListEditView = ((x04) myListFragment.k()).K;
        myListEditView.getClass();
        if (myListEditView.getVisibility() != 4) {
            ((x04) myListFragment.k()).K.s();
            return;
        }
        FragmentActivity activity = myListFragment.getActivity();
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
