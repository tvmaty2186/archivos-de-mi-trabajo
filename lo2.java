package defpackage;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lo2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverCategoryFragment b;

    public /* synthetic */ lo2(DiscoverCategoryFragment discoverCategoryFragment, int i2) {
        this.a = i2;
        this.b = discoverCategoryFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        int i2 = this.a;
        Direction direction = null;
        direction = null;
        DiscoverCategoryFragment discoverCategoryFragment = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    discoverCategoryFragment.J().show();
                } else if (num != null && num.intValue() == 2) {
                    discoverCategoryFragment.J().dismiss();
                    ((vz3) discoverCategoryFragment.k()).s.b();
                    ((vz3) discoverCategoryFragment.k()).r.f();
                } else if (num != null && num.intValue() == 5) {
                    discoverCategoryFragment.J().dismiss();
                    ((vz3) discoverCategoryFragment.k()).s.b();
                    ((vz3) discoverCategoryFragment.k()).r.i();
                    rea.g(R.string.network_exception_des);
                } else if (num != null && num.intValue() == 4) {
                    discoverCategoryFragment.J().dismiss();
                    ((vz3) discoverCategoryFragment.k()).s.b();
                    ((vz3) discoverCategoryFragment.k()).r.h();
                } else if (num != null && num.intValue() == 11) {
                    discoverCategoryFragment.J().dismiss();
                    ((vz3) discoverCategoryFragment.k()).s.b();
                    ((vz3) discoverCategoryFragment.k()).r.i();
                } else {
                    discoverCategoryFragment.J().dismiss();
                    ((vz3) discoverCategoryFragment.k()).s.b();
                }
                break;
            case 1:
                Direction direction2 = (Direction) obj;
                e eVarX2 = discoverCategoryFragment.x();
                if (eVarX2 != null && (mr6Var2 = eVarX2.w) != null) {
                    direction = (Direction) mr6Var2.getValue();
                }
                if (direction != direction2 && (eVarX = discoverCategoryFragment.x()) != null && (mr6Var = eVarX.w) != null) {
                    mr6Var.postValue(direction2);
                }
                break;
            case 2:
                Integer num2 = (Integer) obj;
                if (num2 != null && num2.intValue() == 1) {
                    if (((vz3) discoverCategoryFragment.k()).t.getChildCount() <= 0) {
                        ((vz3) discoverCategoryFragment.k()).r.k();
                    }
                } else if (num2 != null && num2.intValue() == 5) {
                    ((vz3) discoverCategoryFragment.k()).s.b();
                    if (((vz3) discoverCategoryFragment.k()).t.getChildCount() > 0) {
                        rea.g(R.string.network_exception_des);
                    } else {
                        ((vz3) discoverCategoryFragment.k()).r.i();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num2 != null && num2.intValue() == 6) {
                    rea.g(R.string.network_exception_des);
                } else if (num2 != null && num2.intValue() == 2) {
                    ((vz3) discoverCategoryFragment.k()).s.b();
                    ((vz3) discoverCategoryFragment.k()).r.f();
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num2 == null || num2.intValue() != 3) {
                    if (num2 != null && num2.intValue() == 4) {
                        ((vz3) discoverCategoryFragment.k()).s.b();
                        if (((a) discoverCategoryFragment.l()).f2035i.isEmpty()) {
                            ((vz3) discoverCategoryFragment.k()).r.h();
                        } else {
                            ((vz3) discoverCategoryFragment.k()).r.f();
                            rea.g(R.string.network_exception_des);
                        }
                        LiveEventBus.get("event_bus_finish_refresh").post(0);
                    } else {
                        ((vz3) discoverCategoryFragment.k()).s.b();
                        ((vz3) discoverCategoryFragment.k()).r.f();
                    }
                }
                break;
            case 3:
                discoverCategoryFragment.Q();
                discoverCategoryFragment.P(0);
                break;
            default:
                Integer num3 = (Integer) obj;
                v layoutManager = ((vz3) discoverCategoryFragment.k()).t.getLayoutManager();
                StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
                if (staggeredGridLayoutManager != null) {
                    int iE = ((num3 != null && num3.intValue() == 4) || (num3 != null && num3.intValue() == 12) || ((num3 != null && num3.intValue() == 9) || num3 == null || num3.intValue() != 10)) ? hf4.e() : hf4.g();
                    if (staggeredGridLayoutManager.a != iE) {
                        staggeredGridLayoutManager.L(iE);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
