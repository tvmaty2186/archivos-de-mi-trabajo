package defpackage;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class pqa implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcSelectSeriesBookFragment b;

    public /* synthetic */ pqa(UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment, int i2) {
        this.a = i2;
        this.b = ugcSelectSeriesBookFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        int i2 = this.a;
        UgcSelectSeriesBookFragment ugcSelectSeriesBookFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                int i3 = (z69.c || ((activity = ugcSelectSeriesBookFragment.getActivity()) != null && u8b.n(activity))) ? 4 : 3;
                if (ugcSelectSeriesBookFragment.j != i3) {
                    ugcSelectSeriesBookFragment.j = i3;
                    v layoutManager = ((n24) ugcSelectSeriesBookFragment.k()).r.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                    if (gridLayoutManager != null) {
                        gridLayoutManager.I(i3);
                    }
                    ((n24) ugcSelectSeriesBookFragment.k()).r.invalidateItemDecorations();
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (ugcSelectSeriesBookFragment.isResumed()) {
                    num.getClass();
                    ugcSelectSeriesBookFragment.x(num.intValue(), true);
                }
                break;
            case 2:
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = uIStatus != null ? sqa.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i4 == 1) {
                    ((n24) ugcSelectSeriesBookFragment.k()).s.A(true);
                } else if (i4 != 2) {
                    Unit unit = Unit.a;
                } else {
                    ((n24) ugcSelectSeriesBookFragment.k()).s.A(false);
                }
                ((n24) ugcSelectSeriesBookFragment.k()).s.r(true);
                break;
            default:
                UIStatus uIStatus2 = (UIStatus) obj;
                switch (uIStatus2 != null ? sqa.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1) {
                    case 3:
                        ((n24) ugcSelectSeriesBookFragment.k()).q.k();
                        break;
                    case 4:
                        ((n24) ugcSelectSeriesBookFragment.k()).q.f();
                        break;
                    case 5:
                        ((n24) ugcSelectSeriesBookFragment.k()).q.h();
                        break;
                    case 6:
                    case 7:
                        ((n24) ugcSelectSeriesBookFragment.k()).q.i();
                        break;
                    case 8:
                        ((n24) ugcSelectSeriesBookFragment.k()).s.r(true);
                        rea.g(R.string.network_exception_des);
                        break;
                }
                break;
        }
        return Unit.a;
    }
}
