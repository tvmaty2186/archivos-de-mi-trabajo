package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryBookListFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.view.DiscoverCategoryFilterViewV2;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.view.LoadFailView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class oo2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryFragmentV2 b;

    public /* synthetic */ oo2(DiscoverCategoryFragmentV2 discoverCategoryFragmentV2, int i2) {
        this.a = i2;
        this.b = discoverCategoryFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        int i2 = this.a;
        direction = null;
        Direction direction = null;
        DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    discoverCategoryFragmentV2.U();
                } else if (num != null && num.intValue() == 2) {
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                    discoverCategoryFragmentV2.O().w().f();
                } else if (num != null && num.intValue() == 5) {
                    discoverCategoryFragmentV2.V();
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                    if (((b) discoverCategoryFragmentV2.l()).f2035i.isEmpty()) {
                        discoverCategoryFragmentV2.O().w().i();
                    } else {
                        discoverCategoryFragmentV2.O().w().f();
                    }
                    rea.g(R.string.network_exception_des);
                } else if (num != null && num.intValue() == 4) {
                    discoverCategoryFragmentV2.V();
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                    if (((b) discoverCategoryFragmentV2.l()).f2035i.isEmpty()) {
                        discoverCategoryFragmentV2.O().w().h();
                    }
                } else if (num != null && num.intValue() == 11) {
                    discoverCategoryFragmentV2.V();
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                    discoverCategoryFragmentV2.O().w().i();
                } else {
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                }
                break;
            case 1:
                Integer num2 = (Integer) obj;
                if (num2 != null && num2.intValue() == 1) {
                    discoverCategoryFragmentV2.M();
                    if (discoverCategoryFragmentV2.O().x().getChildCount() <= 0) {
                        discoverCategoryFragmentV2.O().w().k();
                    }
                } else if (num2 != null && num2.intValue() == 5) {
                    discoverCategoryFragmentV2.V();
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                    if (discoverCategoryFragmentV2.O().x().getChildCount() > 0) {
                        rea.g(R.string.network_exception_des);
                    } else {
                        discoverCategoryFragmentV2.O().w().i();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num2 != null && num2.intValue() == 6) {
                    rea.g(R.string.network_exception_des);
                } else if (num2 != null && num2.intValue() == 2) {
                    discoverCategoryFragmentV2.M();
                    ((wz3) discoverCategoryFragmentV2.k()).y.b();
                    if (discoverCategoryFragmentV2.s) {
                        discoverCategoryFragmentV2.O().w().f();
                    } else {
                        discoverCategoryFragmentV2.O().w().k();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num2 == null || num2.intValue() != 3) {
                    if (num2 != null && num2.intValue() == 4) {
                        discoverCategoryFragmentV2.V();
                        discoverCategoryFragmentV2.M();
                        ((wz3) discoverCategoryFragmentV2.k()).y.b();
                        if (((b) discoverCategoryFragmentV2.l()).f2035i.isEmpty()) {
                            discoverCategoryFragmentV2.O().w().h();
                        } else {
                            discoverCategoryFragmentV2.O().w().f();
                            rea.g(R.string.network_exception_des);
                        }
                        LiveEventBus.get("event_bus_finish_refresh").post(0);
                    } else {
                        discoverCategoryFragmentV2.M();
                        ((wz3) discoverCategoryFragmentV2.k()).y.b();
                        discoverCategoryFragmentV2.O().w().f();
                    }
                }
                break;
            case 2:
                discoverCategoryFragmentV2.a0();
                discoverCategoryFragmentV2.Z(0);
                discoverCategoryFragmentV2.I();
                break;
            case 3:
                Integer num3 = (Integer) obj;
                v layoutManager = discoverCategoryFragmentV2.O().x().getLayoutManager();
                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                if (gridLayoutManager != null) {
                    int iE = ((num3 != null && num3.intValue() == 4) || (num3 != null && num3.intValue() == 12) || ((num3 != null && num3.intValue() == 9) || num3 == null || num3.intValue() != 10)) ? hf4.e() : hf4.g();
                    if (gridLayoutManager.b != iE) {
                        gridLayoutManager.I(iE);
                    }
                }
                break;
            case 4:
                if (discoverCategoryFragmentV2.isAdded() && discoverCategoryFragmentV2.q() && discoverCategoryFragmentV2.getView() != null) {
                    discoverCategoryFragmentV2.R();
                }
                break;
            case 5:
                List list = (List) obj;
                list.getClass();
                ((b) discoverCategoryFragmentV2.l()).z(list);
                break;
            case 6:
                ((Integer) obj).getClass();
                discoverCategoryFragmentV2.X();
                discoverCategoryFragmentV2.K();
                break;
            case 7:
                Direction direction2 = (Direction) obj;
                e eVarX2 = discoverCategoryFragmentV2.x();
                if (eVarX2 != null && (mr6Var2 = eVarX2.w) != null) {
                    direction = (Direction) mr6Var2.getValue();
                }
                if (direction != direction2 && (eVarX = discoverCategoryFragmentV2.x()) != null && (mr6Var = eVarX.w) != null) {
                    mr6Var.postValue(direction2);
                }
                break;
            case 8:
                List<b21> list2 = (List) obj;
                DiscoverCategoryFilterViewV2 discoverCategoryFilterViewV2 = ((wz3) discoverCategoryFragmentV2.k()).t;
                list2.getClass();
                discoverCategoryFilterViewV2.setData(list2);
                discoverCategoryFragmentV2.V();
                DiscoverCategoryBookListFragmentV2 discoverCategoryBookListFragmentV2O = discoverCategoryFragmentV2.O();
                int iA = z69.a(40.0f);
                ((uz3) discoverCategoryBookListFragmentV2O.k()).q.setErrorContentWrapContent(true);
                ((uz3) discoverCategoryBookListFragmentV2O.k()).q.setPadding(0, iA, 0, iA);
                LoadFailView loadFailView = ((uz3) discoverCategoryBookListFragmentV2O.k()).q;
                ViewGroup.LayoutParams layoutParams = ((uz3) discoverCategoryBookListFragmentV2O.k()).q.getLayoutParams();
                layoutParams.height = -2;
                loadFailView.setLayoutParams(layoutParams);
                break;
            default:
                ((wz3) discoverCategoryFragmentV2.k()).s.setFilterText((String) obj);
                break;
        }
        return Unit.a;
    }
}
