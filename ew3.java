package defpackage;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.hall.foryou.bean.RemindStatus;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ew3 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouNewBookFragment b;

    public /* synthetic */ ew3(ForYouNewBookFragment forYouNewBookFragment, int i2) {
        this.a = i2;
        this.b = forYouNewBookFragment;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        ForYouNewBookFragment forYouNewBookFragment = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ConstraintLayout constraintLayout = ((sz3) forYouNewBookFragment.k()).q;
                constraintLayout.getClass();
                constraintLayout.setVisibility(zBooleanValue ? 0 : 8);
                ((sz3) forYouNewBookFragment.k()).u.setPadding(((sz3) forYouNewBookFragment.k()).u.getPaddingLeft(), goa.e(zBooleanValue ? 60.0f : 12.0f), ((sz3) forYouNewBookFragment.k()).u.getPaddingRight(), ((sz3) forYouNewBookFragment.k()).u.getPaddingBottom());
                ((sz3) forYouNewBookFragment.k()).u.scrollToPosition(0);
                break;
            default:
                int iIntValue = ((Number) obj).intValue();
                q adapter = ((sz3) forYouNewBookFragment.k()).u.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(iIntValue, new RemindStatus(false, 0, 3, null));
                }
                break;
        }
        return Unit.a;
    }
}
