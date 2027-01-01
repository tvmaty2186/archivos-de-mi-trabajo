package defpackage;

import android.os.Handler;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.crazymaple.common.base.AppConfig;
import com.google.android.material.tabs.b;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouHomeFragment;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.rewards.BaseEarnRewardsFragment;
import com.newleaf.app.android.victor.util.g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class l46 implements k6a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ l46(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.j6a
    public final void a(b bVar) {
        TabType tabType;
        View view;
        View viewFindViewById;
        View view2;
        View viewFindViewById2;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                MainFragment mainFragment = (MainFragment) obj;
                MainFragment.x(mainFragment, bVar, true);
                int i3 = bVar != null ? bVar.e : 1;
                mainFragment.f1991h = i3;
                h46 h46Var = (h46) CollectionsKt.R(i3, mainFragment.g);
                if (h46Var == null || (tabType = h46Var.a) == null) {
                    return;
                }
                LiveEventBus.get(EventBusConfigKt.EVENT_MAIN_SWITCH_TABLE).post(tabType);
                MainFragment.w(mainFragment, tabType);
                mainFragment.b0(tabType);
                if (TabType.REWARDS == tabType) {
                    mainFragment.Z();
                    BaseEarnRewardsFragment baseEarnRewardsFragmentL = mainFragment.L();
                    if (baseEarnRewardsFragmentL != null) {
                        baseEarnRewardsFragmentL.w();
                    }
                    BaseEarnRewardsFragment baseEarnRewardsFragmentL2 = mainFragment.L();
                    if (baseEarnRewardsFragmentL2 != null) {
                        baseEarnRewardsFragmentL2.x(true);
                    }
                } else if (TabType.FOR_YOU == tabType) {
                    ForYouHomeFragment forYouHomeFragmentK = mainFragment.K();
                    if (forYouHomeFragmentK != null) {
                        ((ForYouChannelFragment) forYouHomeFragmentK.g.getValue()).getClass();
                    }
                    BaseEarnRewardsFragment baseEarnRewardsFragmentL3 = mainFragment.L();
                    if (baseEarnRewardsFragmentL3 != null) {
                        baseEarnRewardsFragmentL3.x(false);
                    }
                    g gVar = g.a;
                    if (!g.H() && bVar != null && (view2 = bVar.f) != null && (viewFindViewById2 = view2.findViewById(R.id.iv_red_point)) != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    if (g.n() && mainFragment.v && bVar != null && (view = bVar.f) != null && (viewFindViewById = view.findViewById(R.id.iv_red_point)) != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    mainFragment.Z();
                    if (!g.H()) {
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var.g("enter_foryou_page", true);
                    }
                } else if (TabType.LIBRARY == tabType) {
                    BaseEarnRewardsFragment baseEarnRewardsFragmentL4 = mainFragment.L();
                    if (baseEarnRewardsFragmentL4 != null) {
                        baseEarnRewardsFragmentL4.x(false);
                    }
                    mainFragment.Z();
                } else if (TabType.PROFILE == tabType) {
                    BaseEarnRewardsFragment baseEarnRewardsFragmentL5 = mainFragment.L();
                    if (baseEarnRewardsFragmentL5 != null) {
                        baseEarnRewardsFragmentL5.x(false);
                    }
                    mainFragment.Z();
                } else if (TabType.HOME == tabType) {
                    BaseEarnRewardsFragment baseEarnRewardsFragmentL6 = mainFragment.L();
                    if (baseEarnRewardsFragmentL6 != null) {
                        baseEarnRewardsFragmentL6.x(false);
                    }
                    mainFragment.Z();
                    if (xxa.a.W()) {
                        mainFragment.e0();
                    }
                }
                mainFragment.c0(tabType);
                return;
            case 1:
                bVar.getClass();
                NewMyListFragment newMyListFragment = (NewMyListFragment) obj;
                if (newMyListFragment.m) {
                    return;
                }
                newMyListFragment.I(bVar, true);
                newMyListFragment.w(bVar);
                if (((a14) newMyListFragment.k()).x.getCurrentItem() != bVar.e) {
                    ((a14) newMyListFragment.k()).x.d(bVar.e, true);
                    return;
                }
                String str = bVar.a;
                String str2 = str != null ? str : null;
                if (str2 != null) {
                    newMyListFragment.E(str2);
                    return;
                }
                return;
            default:
                ((ViewPager) obj).setCurrentItem(bVar.e);
                return;
        }
    }

    @Override // defpackage.j6a
    public final void b(b bVar) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                MainFragment mainFragment = (MainFragment) obj;
                MainFragment.x(mainFragment, bVar, false);
                ((h46) mainFragment.g.get(bVar != null ? bVar.e : 0)).getClass();
                break;
            case 1:
                bVar.getClass();
                ((NewMyListFragment) obj).I(bVar, false);
                break;
        }
    }

    @Override // defpackage.j6a
    public final void c(b bVar) {
        Handler mainHandler;
        ForYouHomeFragment forYouHomeFragmentK;
        int i2 = this.a;
        Object obj = this.b;
        int i3 = 1;
        switch (i2) {
            case 0:
                MainFragment mainFragment = (MainFragment) obj;
                long j = mainFragment.o;
                TabType tabType = ((h46) mainFragment.g.get(bVar != null ? bVar.e : 0)).a;
                MainFragment.w(mainFragment, tabType);
                LiveEventBus.get(EventBusConfigKt.EVENT_MAIN_SWITCH_TABLE).post(tabType);
                int i4 = k46.$EnumSwitchMapping$0[tabType.ordinal()];
                int i5 = 2;
                if (i4 == 1) {
                    if (mainFragment.u != null && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
                        Runnable runnable = mainFragment.u;
                        runnable.getClass();
                        mainHandler.removeCallbacks(runnable);
                    }
                    if (System.currentTimeMillis() - mainFragment.p <= j) {
                        mainFragment.u = new f46(mainFragment, i3);
                    } else {
                        mainFragment.u = new f46(mainFragment, i5);
                    }
                    mainFragment.p = System.currentTimeMillis();
                    Handler mainHandler2 = AppConfig.INSTANCE.getMainHandler();
                    if (mainHandler2 != null) {
                        Runnable runnable2 = mainFragment.u;
                        runnable2.getClass();
                        mainHandler2.postDelayed(runnable2, j);
                    }
                } else if (i4 == 2 && (forYouHomeFragmentK = mainFragment.K()) != null) {
                    ((ForYouChannelFragment) forYouHomeFragmentK.g.getValue()).getClass();
                }
                break;
            case 1:
                bVar.getClass();
                NewMyListFragment newMyListFragment = (NewMyListFragment) obj;
                if (!newMyListFragment.m) {
                    newMyListFragment.w(bVar);
                    String str = bVar.a;
                    if (str == null) {
                        str = null;
                    }
                    if (str != null && NewMyListFragment.C(str)) {
                        eq8.a.c(str);
                        newMyListFragment.L();
                        newMyListFragment.z().k(str, true);
                    }
                    break;
                }
                break;
        }
    }

    private final void d(b bVar) {
    }

    private final void e(b bVar) {
    }
}
