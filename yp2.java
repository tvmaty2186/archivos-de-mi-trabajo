package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.ContinuousWatchView2;
import com.newleaf.app.android.victor.hall.discover.dialog.b;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.manager.c;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.o;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yp2 implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverFirstChannelFragment b;

    public /* synthetic */ yp2(DiscoverFirstChannelFragment discoverFirstChannelFragment, int i2) {
        this.a = i2;
        this.b = discoverFirstChannelFragment;
    }

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        aa4 aa4Var;
        ContinuousWatchView2 continuousWatchView2;
        Integer intOrNull;
        int i2 = this.a;
        boolean zIsAttachedToWindow = false;
        iIntValue = 0;
        int iIntValue = 0;
        DiscoverFirstChannelFragment discoverFirstChannelFragment = this.b;
        switch (i2) {
            case 0:
                ye4 ye4Var = (ye4) obj;
                Context contextRequireContext = discoverFirstChannelFragment.requireContext();
                contextRequireContext.getClass();
                w childFragmentManager = discoverFirstChannelFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                qr5 lifecycle = discoverFirstChannelFragment.getLifecycle();
                lifecycle.getClass();
                String str = ye4Var.a;
                str.getClass();
                b.a(contextRequireContext, childFragmentManager, lifecycle, "discover", str, ye4Var.b, ye4Var.c, ye4Var.d, null, null, 768);
                return;
            case 1:
                try {
                    FragmentActivity activity = discoverFirstChannelFragment.getActivity();
                    if (activity != null) {
                        abc.I(activity);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 2:
                ((e) discoverFirstChannelFragment.l()).v.clear();
                return;
            case 3:
                discoverFirstChannelFragment.H(true);
                c.a.g();
                ((yz3) discoverFirstChannelFragment.k()).u.q();
                Lazy lazy = o.a;
                o.f();
                return;
            case 4:
                try {
                    discoverFirstChannelFragment.H(true);
                    c.a.g();
                    ((e) discoverFirstChannelFragment.l()).v.clear();
                    if (discoverFirstChannelFragment.F()) {
                        return;
                    }
                    ((e) discoverFirstChannelFragment.l()).o(RefreshScene.SWITCH_USER);
                    w46 w46Var = (w46) discoverFirstChannelFragment.n.getValue();
                    if (w46Var != null && (aa4Var = w46Var.f4453h) != null) {
                        ContinuousWatchView2 continuousWatchView3 = (ContinuousWatchView2) aa4Var.b;
                        if (continuousWatchView3 != null) {
                            zIsAttachedToWindow = continuousWatchView3.isAttachedToWindow();
                        }
                        if (zIsAttachedToWindow && (continuousWatchView2 = (ContinuousWatchView2) aa4Var.b) != null) {
                            continuousWatchView2.u();
                        }
                    }
                    ((yz3) discoverFirstChannelFragment.k()).u.s();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 5:
                if (discoverFirstChannelFragment.F()) {
                    return;
                }
                Collection collection = (Collection) ((e) discoverFirstChannelFragment.l()).r.getValue();
                if (collection == null || collection.isEmpty()) {
                    ((e) discoverFirstChannelFragment.l()).o(RefreshScene.OTHER);
                }
                discoverFirstChannelFragment.J();
                ((yz3) discoverFirstChannelFragment.k()).u.t();
                if (k.k.q()) {
                    c.a.g();
                    discoverFirstChannelFragment.H(true);
                    return;
                }
                return;
            case 6:
                c cVar = c.a;
                ReportBean reportBean = (ReportBean) discoverFirstChannelFragment.r.getValue();
                ConstraintLayout constraintLayout = ((yz3) discoverFirstChannelFragment.k()).q;
                constraintLayout.getClass();
                c.i(discoverFirstChannelFragment, reportBean, constraintLayout);
                return;
            case 7:
                wk5 wk5Var = (wk5) obj;
                boolean z = wk5Var.c;
                Integer num = wk5Var.a;
                String str2 = wk5Var.b;
                if (z) {
                    if (wk5Var.d) {
                        return;
                    }
                    wk5Var.d = true;
                    e eVar = (e) discoverFirstChannelFragment.l();
                    int iIntValue2 = num != null ? num.intValue() : 0;
                    if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    eVar.s(iIntValue2, iIntValue);
                    return;
                }
                List list = (List) ((e) discoverFirstChannelFragment.l()).r.getValue();
                if (list == null) {
                    int iIntValue3 = num != null ? num.intValue() : -1;
                    if (iIntValue3 == -1) {
                        return;
                    }
                    ofa.g = iIntValue3;
                    ofa.f3803h = str2;
                    ofa.f3804i = null;
                    return;
                }
                int iIntValue4 = num != null ? num.intValue() : -1;
                if (iIntValue4 == -1) {
                    return;
                }
                ofa.g = iIntValue4;
                ofa.f3803h = str2;
                Iterator it = list.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        ofa.g = -1;
                        return;
                    }
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        cd1.n();
                        throw null;
                    }
                    HallChannelDetail hallChannelDetail = (HallChannelDetail) next;
                    if (hallChannelDetail.getTab_id() == iIntValue4) {
                        ArrayList<HallSecondChannelDetail> sonList = hallChannelDetail.getSonList();
                        if (sonList != null) {
                            int size = sonList.size();
                            int i5 = 0;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                HallSecondChannelDetail hallSecondChannelDetail = sonList.get(i6);
                                i6++;
                                int i7 = i5 + 1;
                                if (i5 < 0) {
                                    cd1.n();
                                    throw null;
                                }
                                if (Intrinsics.b(hallSecondChannelDetail.getSecondChannelId(), str2)) {
                                    ofa.f3804i = new Pair(Integer.valueOf(iIntValue4), Integer.valueOf(i5));
                                }
                                i5 = i7;
                            }
                        }
                        ofa.g = -1;
                        if (((yz3) discoverFirstChannelFragment.k()).z.getCurrentItem() == i3) {
                            discoverFirstChannelFragment.z().e();
                        } else {
                            ((yz3) discoverFirstChannelFragment.k()).z.d(i3, false);
                        }
                        Unit unit = Unit.a;
                        return;
                    }
                    i3 = i4;
                }
                break;
            case 8:
                ((yz3) discoverFirstChannelFragment.k()).u.q();
                return;
            case 9:
                ((yz3) discoverFirstChannelFragment.k()).u.s();
                return;
            case 10:
                VerticalScrollSearchView verticalScrollSearchView = ((yz3) discoverFirstChannelFragment.k()).u;
                verticalScrollSearchView.getClass();
                try {
                    if (verticalScrollSearchView.s == null) {
                        verticalScrollSearchView.s = fdb.a(LayoutInflater.from(verticalScrollSearchView.getContext()), verticalScrollSearchView);
                        verticalScrollSearchView.r();
                    }
                    Lazy lazy2 = o.a;
                    String strC = o.c();
                    if (strC == null || strC.length() <= 0) {
                        fdb fdbVar = verticalScrollSearchView.s;
                        if (fdbVar != null) {
                            fdbVar.f.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    fdb fdbVar2 = verticalScrollSearchView.s;
                    if (fdbVar2 != null) {
                        fdbVar2.f.setVisibility(0);
                    }
                    if (ji1.x()) {
                        strC = "\u202a" + strC + "\u202c";
                    }
                    fdb fdbVar3 = verticalScrollSearchView.s;
                    if (fdbVar3 != null) {
                        fdbVar3.f.setText(strC);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    return;
                }
            default:
                ((e) discoverFirstChannelFragment.l()).o(RefreshScene.OTHER);
                return;
        }
    }
}
