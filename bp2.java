package defpackage;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.view.LoadFailView;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bp2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverContentFragment b;

    public /* synthetic */ bp2(DiscoverContentFragment discoverContentFragment, int i2) {
        this.a = i2;
        this.b = discoverContentFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LoadFailView loadFailViewJ;
        q adapter;
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        int i2 = this.a;
        Direction direction = null;
        direction = null;
        DiscoverContentFragment discoverContentFragment = this.b;
        switch (i2) {
            case 0:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 1) {
                    if (((xz3) discoverContentFragment.k()).s.getChildCount() <= 0 && (loadFailViewJ = discoverContentFragment.J()) != null) {
                        loadFailViewJ.k();
                    }
                } else if (num != null && num.intValue() == 5) {
                    ((xz3) discoverContentFragment.k()).r.b();
                    if (((xz3) discoverContentFragment.k()).s.getChildCount() > 0) {
                        rea.g(R.string.network_exception_des);
                    } else {
                        LoadFailView loadFailViewJ2 = discoverContentFragment.J();
                        if (loadFailViewJ2 != null) {
                            loadFailViewJ2.i();
                        }
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num != null && num.intValue() == 6) {
                    rea.g(R.string.network_exception_des);
                } else if (num != null && num.intValue() == 2) {
                    ((xz3) discoverContentFragment.k()).r.b();
                    LoadFailView loadFailViewJ3 = discoverContentFragment.J();
                    if (loadFailViewJ3 != null) {
                        loadFailViewJ3.f();
                    }
                    LiveEventBus.get("event_bus_finish_refresh").post(0);
                } else if (num == null || num.intValue() != 3) {
                    if (num != null && num.intValue() == 4) {
                        ((xz3) discoverContentFragment.k()).r.b();
                        if (((c) discoverContentFragment.l()).f2035i.isEmpty()) {
                            LoadFailView loadFailViewJ4 = discoverContentFragment.J();
                            if (loadFailViewJ4 != null) {
                                loadFailViewJ4.h();
                            }
                        } else {
                            LoadFailView loadFailViewJ5 = discoverContentFragment.J();
                            if (loadFailViewJ5 != null) {
                                loadFailViewJ5.f();
                            }
                            rea.g(R.string.network_exception_des);
                        }
                        LiveEventBus.get("event_bus_finish_refresh").post(0);
                    } else {
                        ((xz3) discoverContentFragment.k()).r.b();
                        LoadFailView loadFailViewJ6 = discoverContentFragment.J();
                        if (loadFailViewJ6 != null) {
                            loadFailViewJ6.f();
                        }
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                try {
                    q adapter2 = ((xz3) discoverContentFragment.k()).s.getAdapter();
                    if (adapter2 != null) {
                        int size = ((c) discoverContentFragment.l()).f2035i.size();
                        list.getClass();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (iIntValue >= 0 && iIntValue < size) {
                                adapter2.notifyItemChanged(iIntValue, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 2:
                ((xz3) discoverContentFragment.k()).s.post(new qo2(discoverContentFragment, 1));
                break;
            case 3:
                Integer num2 = (Integer) obj;
                try {
                    int size2 = ((c) discoverContentFragment.l()).f2035i.size();
                    num2.getClass();
                    int iIntValue2 = num2.intValue();
                    if (iIntValue2 >= 0 && iIntValue2 < size2 && (adapter = ((xz3) discoverContentFragment.k()).s.getAdapter()) != null) {
                        adapter.notifyItemChanged(num2.intValue(), Boolean.TRUE);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
            case 4:
                ((xz3) discoverContentFragment.k()).s.post(new ld2(1, discoverContentFragment, (Set) obj));
                break;
            case 5:
                ((v69) obj).getClass();
                try {
                    discoverContentFragment.M();
                    View view = ((xz3) discoverContentFragment.k()).v;
                    view.getClass();
                    if (view.getVisibility() == 0) {
                        ((xz3) discoverContentFragment.k()).v.setBackground((lg4) discoverContentFragment.m.getValue());
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                break;
            case 6:
                Direction direction2 = (Direction) obj;
                e eVarX2 = discoverContentFragment.x();
                if (eVarX2 != null && (mr6Var2 = eVarX2.w) != null) {
                    direction = (Direction) mr6Var2.getValue();
                }
                if (direction != direction2 && (eVarX = discoverContentFragment.x()) != null && (mr6Var = eVarX.w) != null) {
                    mr6Var.postValue(direction2);
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                v layoutManager = ((xz3) discoverContentFragment.k()).s.getLayoutManager();
                StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? (StaggeredGridLayoutManager) layoutManager : null;
                if (staggeredGridLayoutManager != null) {
                    int iE = ((num3 != null && num3.intValue() == 4) || (num3 != null && num3.intValue() == 12) || ((num3 != null && num3.intValue() == 9) || num3 == null || num3.intValue() != 10)) ? hf4.e() : hf4.g();
                    if (staggeredGridLayoutManager.a != iE) {
                        staggeredGridLayoutManager.L(iE);
                    }
                }
                break;
            default:
                Lazy lazy = discoverContentFragment.l;
                Integer num4 = (Integer) obj;
                if (num4 != null && num4.intValue() == 1) {
                    ((xw5) lazy.getValue()).show();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
        }
        return Unit.a;
    }
}
