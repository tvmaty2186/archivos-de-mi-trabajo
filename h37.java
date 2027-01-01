package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h37 extends vd7 {
    public final /* synthetic */ NewMyListFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h37(NewMyListFragment newMyListFragment) {
        super(false);
        this.d = newMyListFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        NewMyListFragment newMyListFragment = this.d;
        NewMyListEditView newMyListEditView = ((a14) newMyListFragment.k()).L;
        newMyListEditView.getClass();
        if (newMyListEditView.getVisibility() == 4) {
            NewMyListWatchListEditView newMyListWatchListEditView = ((a14) newMyListFragment.k()).M;
            newMyListWatchListEditView.getClass();
            if (newMyListWatchListEditView.getVisibility() == 4) {
                MyListBooksEditView myListBooksEditView = ((a14) newMyListFragment.k()).K;
                myListBooksEditView.getClass();
                if (myListBooksEditView.getVisibility() != 0) {
                    FragmentActivity activity = newMyListFragment.getActivity();
                    if (activity != null) {
                        if (!activity.isTaskRoot()) {
                            activity.finish();
                            return;
                        } else if (!xxa.a.O()) {
                            activity.moveTaskToBack(false);
                            return;
                        } else {
                            f(false);
                            activity.getOnBackPressedDispatcher().d();
                            return;
                        }
                    }
                    return;
                }
            }
        }
        newMyListFragment.v(true);
    }
}
