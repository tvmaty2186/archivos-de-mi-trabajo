package defpackage;

import androidx.viewpager2.widget.ViewPager2;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qp2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverFilterRankingFragment b;

    public /* synthetic */ qp2(DiscoverFilterRankingFragment discoverFilterRankingFragment, int i2) {
        this.a = i2;
        this.b = discoverFilterRankingFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<RankingPageFilterTag> time_filter;
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        int i2 = this.a;
        int i3 = 3;
        Direction direction = null;
        DiscoverFilterRankingFragment discoverFilterRankingFragment = this.b;
        switch (i2) {
            case 0:
                ((kz3) discoverFilterRankingFragment.k()).t.b();
                return Unit.a;
            case 1:
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = uIStatus != null ? sp2.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i4 == 1) {
                    ((kz3) discoverFilterRankingFragment.k()).s.k();
                } else if (i4 == 2) {
                    ((kz3) discoverFilterRankingFragment.k()).s.f();
                } else if (i4 == 3) {
                    ((kz3) discoverFilterRankingFragment.k()).s.h();
                } else if (i4 != 4) {
                    ((kz3) discoverFilterRankingFragment.k()).s.i();
                } else {
                    ((kz3) discoverFilterRankingFragment.k()).s.i();
                }
                ((kz3) discoverFilterRankingFragment.k()).t.b();
                return Unit.a;
            case 2:
                RankingPageResponse rankingPageResponse = (RankingPageResponse) obj;
                if (rankingPageResponse == null || (time_filter = rankingPageResponse.getTime_filter()) == null) {
                    return Unit.a;
                }
                DiscoverFilterRankingFragment discoverFilterRankingFragment2 = this.b;
                discoverFilterRankingFragment2.I();
                XSlidingTabLayout2 xSlidingTabLayout2 = ((kz3) discoverFilterRankingFragment2.k()).v;
                ViewPager2 viewPager2 = ((kz3) discoverFilterRankingFragment2.k()).x;
                List<RankingPageFilterTag> list = time_filter;
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String name = ((RankingPageFilterTag) it.next()).getName();
                    if (name == null) {
                        name = "";
                    }
                    arrayList.add(name);
                }
                xSlidingTabLayout2.g(viewPager2, arrayList, new rp2(discoverFilterRankingFragment2, time_filter));
                ((kz3) discoverFilterRankingFragment2.k()).v.setOnPageSelectedAction(new qp2(discoverFilterRankingFragment2, i3));
                ((kz3) discoverFilterRankingFragment2.k()).v.setOnTabSelectListener(new gz6(19, time_filter, discoverFilterRankingFragment2));
                if (((d) discoverFilterRankingFragment2.l()).x != -1) {
                    Iterator<T> it2 = list.iterator();
                    int i5 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            cd1.n();
                            throw null;
                        }
                        if (((RankingPageFilterTag) next).getType() == ((d) discoverFilterRankingFragment2.l()).x) {
                            XSlidingTabLayout2 xSlidingTabLayout3 = ((kz3) discoverFilterRankingFragment2.k()).v;
                            xSlidingTabLayout3.e = i5;
                            xSlidingTabLayout3.f = i5;
                            ViewPager2 viewPager3 = xSlidingTabLayout3.b;
                            if (viewPager3 != null) {
                                viewPager3.d(i5, false);
                            }
                        }
                        i5 = i6;
                    }
                }
                int currentItem = ((kz3) discoverFilterRankingFragment2.k()).x.getCurrentItem();
                kz3 kz3Var = (kz3) discoverFilterRankingFragment2.k();
                kz3Var.v.post(new mv(discoverFilterRankingFragment2, kz3Var, kz3Var.x.getAdapter(), currentItem, 2));
                return Unit.a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                DiscoverFilterRankingFragment discoverFilterRankingFragment3 = this.b;
                kz3 kz3Var2 = (kz3) discoverFilterRankingFragment3.k();
                kz3Var2.v.post(new mv(discoverFilterRankingFragment3, kz3Var2, kz3Var2.x.getAdapter(), iIntValue, 2));
                discoverFilterRankingFragment3.J(discoverFilterRankingFragment3.H());
                return Unit.a;
            default:
                Direction direction2 = (Direction) obj;
                e eVarX2 = discoverFilterRankingFragment.x();
                if (eVarX2 != null && (mr6Var2 = eVarX2.w) != null) {
                    direction = (Direction) mr6Var2.getValue();
                }
                if (direction != direction2 && (eVarX = discoverFilterRankingFragment.x()) != null && (mr6Var = eVarX.w) != null) {
                    mr6Var.postValue(direction2);
                }
                return Unit.a;
        }
    }
}
