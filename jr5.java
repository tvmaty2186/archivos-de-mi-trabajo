package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jr5 extends vd7 {
    public final /* synthetic */ LibraryFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr5(LibraryFragment libraryFragment) {
        super(false);
        this.d = libraryFragment;
    }

    @Override // defpackage.vd7
    public final void b() {
        FragmentActivity activity = this.d.getActivity();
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
