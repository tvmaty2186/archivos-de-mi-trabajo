package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ks2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSeriesCombineFragment b;

    public /* synthetic */ ks2(DiscoverSeriesCombineFragment discoverSeriesCombineFragment, int i2) {
        this.a = i2;
        this.b = discoverSeriesCombineFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        LoadFailView loadFailViewI;
        int i2 = this.a;
        DiscoverSeriesCombineFragment discoverSeriesCombineFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                try {
                    discoverSeriesCombineFragment.K();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                hr7 hr7Var = (hr7) obj;
                hr7Var.getClass();
                ((g) discoverSeriesCombineFragment.l()).C("show", hr7Var);
                break;
            case 2:
                hr7 hr7Var2 = (hr7) obj;
                hr7Var2.getClass();
                ((g) discoverSeriesCombineFragment.l()).C("click", hr7Var2);
                break;
            case 3:
                Direction direction = (Direction) obj;
                e eVarX2 = discoverSeriesCombineFragment.x();
                if (((eVarX2 == null || (mr6Var2 = eVarX2.w) == null) ? null : (Direction) mr6Var2.getValue()) != direction && (eVarX = discoverSeriesCombineFragment.x()) != null && (mr6Var = eVarX.w) != null) {
                    mr6Var.postValue(direction);
                }
                break;
            default:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    if (((a04) discoverSeriesCombineFragment.k()).s.getChildCount() <= 0 && (loadFailViewI = discoverSeriesCombineFragment.I()) != null) {
                        loadFailViewI.k();
                    }
                } else if (num != null && num.intValue() == 5) {
                    ((a04) discoverSeriesCombineFragment.k()).r.b();
                    RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((a04) discoverSeriesCombineFragment.k()).s;
                    recyclerViewAtViewPager2.getClass();
                    if (recyclerViewAtViewPager2.getChildCount() != 0) {
                        rea.g(R.string.network_exception_des);
                    } else {
                        LoadFailView loadFailViewI2 = discoverSeriesCombineFragment.I();
                        if (loadFailViewI2 != null) {
                            loadFailViewI2.i();
                        }
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num != null && num.intValue() == 6) {
                    rea.g(R.string.network_exception_des);
                } else if (num != null && num.intValue() == 2) {
                    ((a04) discoverSeriesCombineFragment.k()).r.b();
                    LoadFailView loadFailViewI3 = discoverSeriesCombineFragment.I();
                    if (loadFailViewI3 != null) {
                        loadFailViewI3.f();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num == null || num.intValue() != 3) {
                    if (num != null && num.intValue() == 4) {
                        ((a04) discoverSeriesCombineFragment.k()).r.b();
                        if (((g) discoverSeriesCombineFragment.l()).f2035i.isEmpty()) {
                            LoadFailView loadFailViewI4 = discoverSeriesCombineFragment.I();
                            if (loadFailViewI4 != null) {
                                loadFailViewI4.h();
                            }
                        } else {
                            LoadFailView loadFailViewI5 = discoverSeriesCombineFragment.I();
                            if (loadFailViewI5 != null) {
                                loadFailViewI5.f();
                            }
                            rea.g(R.string.network_exception_des);
                        }
                        LiveEventBus.get("event_bus_finish_refresh").post(0);
                    } else {
                        ((a04) discoverSeriesCombineFragment.k()).r.b();
                        LoadFailView loadFailViewI6 = discoverSeriesCombineFragment.I();
                        if (loadFailViewI6 != null) {
                            loadFailViewI6.f();
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }
}
