package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentContainerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import com.newleaf.app.android.victor.hall.category.CategoryFilterStickyViewV2;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import com.newleaf.app.android.victor.hall.category.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l11 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CategoryFilterActivity b;

    public /* synthetic */ l11(CategoryFilterActivity categoryFilterActivity, int i2) {
        this.a = i2;
        this.b = categoryFilterActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        CategoryFilterActivity categoryFilterActivity = this.b;
        switch (i2) {
            case 0:
                List<b21> list = (List) obj;
                FrameLayout frameLayout = categoryFilterActivity.F;
                if (frameLayout == null) {
                    Intrinsics.h("filterView");
                    throw null;
                }
                if (frameLayout instanceof CategoryFilterViewV2) {
                    list.getClass();
                    ((CategoryFilterViewV2) frameLayout).setData(list);
                } else if (frameLayout instanceof CategoryFilterView) {
                    list.getClass();
                    ((CategoryFilterView) frameLayout).setData(list);
                }
                ((b) categoryFilterActivity.D()).p();
                return Unit.a;
            case 1:
                int i3 = CategoryFilterActivity.J;
                ((v69) obj).getClass();
                try {
                    ((w6) categoryFilterActivity.C()).A.setBackground(categoryFilterActivity.N());
                    UIStatus uIStatus = (UIStatus) ((b) categoryFilterActivity.D()).n.getValue();
                    if (uIStatus == UIStatus.STATE_EMPTY_DATA || uIStatus == UIStatus.STATE_REQUEST_ERROR) {
                        int measuredHeight = ((w6) categoryFilterActivity.C()).y.d.getMeasuredHeight();
                        FrameLayout frameLayout2 = categoryFilterActivity.F;
                        if (frameLayout2 == null) {
                            Intrinsics.h("filterView");
                            throw null;
                        }
                        int iH = (z69.h() - measuredHeight) - frameLayout2.getMeasuredHeight();
                        if (iH != ((w6) categoryFilterActivity.C()).v.getMeasuredHeight()) {
                            FragmentContainerView fragmentContainerView = ((w6) categoryFilterActivity.C()).v;
                            fragmentContainerView.getClass();
                            u8b.a(fragmentContainerView, -1, Integer.valueOf(iH));
                        }
                    } else {
                        FragmentContainerView fragmentContainerView2 = ((w6) categoryFilterActivity.C()).v;
                        fragmentContainerView2.getClass();
                        u8b.a(fragmentContainerView2, -1, Integer.valueOf(z69.h()));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 2:
                int i4 = CategoryFilterActivity.J;
                ((w6) categoryFilterActivity.C()).x.y(0);
                ((w6) categoryFilterActivity.C()).x.k(0);
                return Unit.a;
            case 3:
                String str = (String) obj;
                ViewGroup viewGroup = categoryFilterActivity.G;
                if (viewGroup == null) {
                    Intrinsics.h("filterBarView");
                    throw null;
                }
                if (viewGroup instanceof CategoryFilterStickyViewV2) {
                    ((CategoryFilterStickyViewV2) viewGroup).setFilterText(str);
                } else {
                    ((w6) categoryFilterActivity.C()).z.setText(str);
                }
                return Unit.a;
            case 4:
                int i5 = CategoryFilterActivity.J;
                ((w6) categoryFilterActivity.C()).x.scrollTo(0, 0);
                return Unit.a;
            case 5:
                UIStatus uIStatus2 = (UIStatus) obj;
                int i6 = CategoryFilterActivity.J;
                int i7 = uIStatus2 != null ? n11.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                if (i7 == 1 || i7 == 2) {
                    int measuredHeight2 = ((w6) categoryFilterActivity.C()).y.d.getMeasuredHeight();
                    FrameLayout frameLayout3 = categoryFilterActivity.F;
                    if (frameLayout3 == null) {
                        Intrinsics.h("filterView");
                        throw null;
                    }
                    int iH2 = (z69.h() - measuredHeight2) - frameLayout3.getMeasuredHeight();
                    if (iH2 != ((w6) categoryFilterActivity.C()).v.getMeasuredHeight()) {
                        FragmentContainerView fragmentContainerView3 = ((w6) categoryFilterActivity.C()).v;
                        fragmentContainerView3.getClass();
                        u8b.a(fragmentContainerView3, -1, Integer.valueOf(iH2));
                    }
                } else if (((w6) categoryFilterActivity.C()).v.getHeight() != z69.h()) {
                    FragmentContainerView fragmentContainerView4 = ((w6) categoryFilterActivity.C()).v;
                    fragmentContainerView4.getClass();
                    u8b.a(fragmentContainerView4, -1, Integer.valueOf(z69.h()));
                }
                return Unit.a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                int i8 = CategoryFilterActivity.J;
                categoryFilterActivity.M();
                categoryFilterActivity.K();
                ((w6) categoryFilterActivity.C()).y.t.setBackgroundColor(ce1.e(categoryFilterActivity.O() ? ji1.g(R.color.rs_fills_backgrounds_bg_1) : -16777216, (int) (jg8.c(iIntValue / ((w6) categoryFilterActivity.C()).y.d.getMeasuredHeight(), 0.0f, 1.0f) * 255.0f)));
                return Unit.a;
        }
    }
}
