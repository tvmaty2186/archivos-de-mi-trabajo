package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.category.CategoryFilterFragment;
import com.newleaf.app.android.victor.view.LoadFailView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s11 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CategoryFilterFragment b;

    public /* synthetic */ s11(CategoryFilterFragment categoryFilterFragment, int i2) {
        this.a = i2;
        this.b = categoryFilterFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer numY;
        int i2;
        int i3 = this.a;
        CategoryFilterFragment categoryFilterFragment = this.b;
        switch (i3) {
            case 0:
                ((v69) obj).getClass();
                try {
                    v vVar = categoryFilterFragment.f1996i;
                    if (vVar != null) {
                        int iFindFirstVisibleItemPosition = vVar instanceof GridLayoutManager ? ((GridLayoutManager) vVar).findFirstVisibleItemPosition() : (!(vVar instanceof StaggeredGridLayoutManager) || (numY = oz.y(((StaggeredGridLayoutManager) vVar).s())) == null) ? 0 : numY.intValue();
                        Ref$IntRef ref$IntRef = new Ref$IntRef();
                        View viewFindViewByPosition = vVar.findViewByPosition(iFindFirstVisibleItemPosition);
                        if (viewFindViewByPosition != null) {
                            ref$IntRef.element = viewFindViewByPosition.getTop();
                        }
                        int iE = hf4.e();
                        if (vVar instanceof GridLayoutManager) {
                            if (((GridLayoutManager) vVar).b != iE) {
                                ((GridLayoutManager) vVar).I(iE);
                            }
                        } else if ((vVar instanceof StaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) vVar).a != iE) {
                            ((StaggeredGridLayoutManager) vVar).L(iE);
                        }
                        q adapter = ((bz3) categoryFilterFragment.k()).r.getAdapter();
                        ((bz3) categoryFilterFragment.k()).r.getRecycledViewPool().a();
                        ((bz3) categoryFilterFragment.k()).r.setAdapter(null);
                        ((bz3) categoryFilterFragment.k()).r.setAdapter(adapter);
                        if (iFindFirstVisibleItemPosition > 0 || ref$IntRef.element != 0) {
                            ((bz3) categoryFilterFragment.k()).r.post(new u11(vVar, iFindFirstVisibleItemPosition, ref$IntRef, 0));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                ((bz3) categoryFilterFragment.k()).q.setErrorContentWrapContent(true);
                int iA = z69.a(40.0f);
                ((bz3) categoryFilterFragment.k()).q.setPadding(0, iA, 0, iA);
                LoadFailView loadFailView = ((bz3) categoryFilterFragment.k()).q;
                ViewGroup.LayoutParams layoutParams = ((bz3) categoryFilterFragment.k()).q.getLayoutParams();
                layoutParams.height = -2;
                loadFailView.setLayoutParams(layoutParams);
                break;
            case 2:
                ((bz3) categoryFilterFragment.k()).r.stopScroll();
                break;
            case 3:
                UIStatus uIStatus = (UIStatus) obj;
                i2 = uIStatus != null ? w11.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i2 == 1) {
                    ((bz3) categoryFilterFragment.k()).s.A(false);
                } else if (i2 != 2) {
                    Unit unit = Unit.a;
                } else {
                    ((bz3) categoryFilterFragment.k()).s.A(true);
                }
                break;
            case 4:
                UIStatus uIStatus2 = (UIStatus) obj;
                int i4 = uIStatus2 == null ? -1 : w11.$EnumSwitchMapping$0[uIStatus2.ordinal()];
                if (i4 == 4) {
                    rea.g(R.string.network_exception_des);
                    ((bz3) categoryFilterFragment.k()).s.o();
                } else if (i4 == 5) {
                    UIStatus uIStatus3 = (UIStatus) categoryFilterFragment.v().n.getValue();
                    i2 = uIStatus3 != null ? w11.$EnumSwitchMapping$0[uIStatus3.ordinal()] : -1;
                    if (i2 == 3 || i2 == 4) {
                        xw5 xw5Var = (xw5) categoryFilterFragment.f1995h.getValue();
                        if (xw5Var != null) {
                            xw5Var.show();
                        }
                    } else {
                        ((bz3) categoryFilterFragment.k()).s.n();
                    }
                } else if (i4 == 6) {
                    ((bz3) categoryFilterFragment.k()).s.o();
                }
                break;
            case 5:
                v layoutManager = ((bz3) categoryFilterFragment.k()).r.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    ((GridLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
                } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                    ((StaggeredGridLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
                }
                break;
            default:
                UIStatus uIStatus4 = (UIStatus) obj;
                xw5 xw5Var2 = (xw5) categoryFilterFragment.f1995h.getValue();
                if (xw5Var2 != null) {
                    xw5Var2.dismiss();
                }
                i2 = uIStatus4 != null ? w11.$EnumSwitchMapping$0[uIStatus4.ordinal()] : -1;
                if (i2 == 3) {
                    ((bz3) categoryFilterFragment.k()).q.h();
                } else if (i2 != 4) {
                    ((bz3) categoryFilterFragment.k()).q.f();
                } else {
                    ((bz3) categoryFilterFragment.k()).q.i();
                }
                break;
        }
        return Unit.a;
    }
}
