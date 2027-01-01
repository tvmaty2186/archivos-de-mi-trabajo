package defpackage;

import android.app.Dialog;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.android.material.tabs.b;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.a;
import com.newleaf.app.android.victor.library.bean.NewMyListTabInfo;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesFragment;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bj0 extends qcb {
    public final /* synthetic */ int a;
    public final Object b;

    public bj0() {
        this.a = 1;
        this.b = new ArrayList(3);
    }

    @Override // defpackage.qcb
    public void a(int i2) {
        int i3 = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (i3) {
            case 1:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        ((qcb) obj2).a(i2);
                    }
                } catch (ConcurrentModificationException e) {
                    l2c.q("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                    return;
                }
                break;
            case 3:
                ((e36) obj).k(false);
                break;
        }
    }

    @Override // defpackage.qcb
    public void b(int i2, float f, int i3) {
        int i4 = this.a;
        Object obj = this.b;
        switch (i4) {
            case 1:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        ((qcb) obj2).b(i2, f, i3);
                    }
                } catch (ConcurrentModificationException e) {
                    l2c.q("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                    return;
                }
                break;
            case 6:
                Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_HALL_VIEWPAGER_SCROLL_CHANGE);
                jwb jwbVar = new jwb();
                jwbVar.a = i2;
                jwbVar.b = f;
                jwbVar.c = i3;
                observable.post(jwbVar);
                XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) obj;
                xSlidingTabLayout2.e = i2;
                if (xSlidingTabLayout2.W) {
                    xSlidingTabLayout2.f = m96.c(i2 + f);
                }
                xSlidingTabLayout2.g = f;
                xSlidingTabLayout2.e();
                xSlidingTabLayout2.invalidate();
                break;
            case 7:
                Observable<Object> observable2 = LiveEventBus.get(EventBusConfigKt.EVENT_HALL_VIEWPAGER_SCROLL_CHANGE);
                lwb lwbVar = new lwb();
                lwbVar.a = i2;
                lwbVar.b = f;
                lwbVar.c = i3;
                observable2.post(lwbVar);
                XSlidingTabLayout3 xSlidingTabLayout3 = (XSlidingTabLayout3) obj;
                xSlidingTabLayout3.e = i2;
                if (xSlidingTabLayout3.T) {
                    xSlidingTabLayout3.f = m96.c(i2 + f);
                }
                xSlidingTabLayout3.g = f;
                xSlidingTabLayout3.e();
                xSlidingTabLayout3.invalidate();
                break;
        }
    }

    @Override // defpackage.qcb
    public final void c(int i2) {
        FrameLayout frameLayout;
        List<ForYouChannelInfo> list;
        int i3 = this.a;
        int i4 = 0;
        Object obj = this.b;
        switch (i3) {
            case 0:
                BeforeCompleteRecommendDialog beforeCompleteRecommendDialog = (BeforeCompleteRecommendDialog) obj;
                if (i2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        View childAt = ((nl2) beforeCompleteRecommendDialog.o()).C.getChildAt(0);
                        childAt.getClass();
                        v layoutManager = ((RecyclerView) childAt).getLayoutManager();
                        View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i5) : null;
                        if (viewFindViewByPosition != null) {
                            BeforeCompleteRecommendDialog.y(viewFindViewByPosition, i5 == i2);
                        }
                        if (i5 == i2) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
                Dialog dialog = beforeCompleteRecommendDialog.getDialog();
                if (dialog == null || (frameLayout = (FrameLayout) dialog.findViewById(R.id.design_bottom_sheet)) == null) {
                    return;
                }
                frameLayout.requestLayout();
                return;
            case 1:
                try {
                    ArrayList arrayList = (ArrayList) obj;
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        ((qcb) obj2).c(i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    l2c.q("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                    return;
                }
            case 2:
                ForYouChannelFragment forYouChannelFragment = (ForYouChannelFragment) obj;
                forYouChannelFragment.z(i2);
                ForYouChannelResp forYouChannelResp = (ForYouChannelResp) ((a) forYouChannelFragment.l()).f2048i.getValue();
                if (forYouChannelResp == null || (list = forYouChannelResp.getList()) == null) {
                    return;
                }
                ForYouChannelInfo forYouChannelInfo = (ForYouChannelInfo) CollectionsKt.R(i2, list);
                Integer numValueOf = forYouChannelInfo != null ? Integer.valueOf(forYouChannelInfo.getType()) : null;
                if (numValueOf == null || numValueOf.intValue() != 2) {
                    return;
                }
                Iterator<T> it = list.iterator();
                int i6 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        return;
                    }
                    Object next = it.next();
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        cd1.n();
                        throw null;
                    }
                    if (((ForYouChannelInfo) next).getType() == 2) {
                        g gVar = g.a;
                        if (g.n()) {
                            g58 g58Var = g.b;
                            if (g58Var == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var.g("show_for_you_new_channel_red_point", false);
                            LiveEventBus.get(EventBusConfigKt.EVENT_NEW_FORYOU_RED_POINT_SHOW).post(Boolean.FALSE);
                        }
                        ((b04) forYouChannelFragment.k()).s.c(i6);
                    }
                    i6 = i7;
                }
                break;
            case 3:
                ((e36) obj).k(false);
                return;
            case 4:
                NewMyListFragment newMyListFragment = (NewMyListFragment) obj;
                if (newMyListFragment.m) {
                    return;
                }
                b bVarH = ((a14) newMyListFragment.k()).E.h(i2);
                if (bVarH == null || !bVarH.a()) {
                    if (bVarH != null) {
                        bVarH.b();
                        return;
                    }
                    return;
                }
                yi0 yi0Var = newMyListFragment.j;
                if (yi0Var != null) {
                    NewMyListTabInfo newMyListTabInfo = (NewMyListTabInfo) CollectionsKt.R(i2, (ArrayList) yi0Var.s);
                    String tabKey = newMyListTabInfo != null ? newMyListTabInfo.getTabKey() : null;
                    if (tabKey != null) {
                        newMyListFragment.E(tabKey);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((UgcSelectSeriesFragment) obj).x(i2);
                return;
            case 6:
                XSlidingTabLayout2 xSlidingTabLayout2 = (XSlidingTabLayout2) obj;
                Function1<Integer, Unit> onPageSelectedAction = xSlidingTabLayout2.getOnPageSelectedAction();
                if (onPageSelectedAction != null) {
                    onPageSelectedAction.invoke(Integer.valueOf(i2));
                }
                if (xSlidingTabLayout2.W) {
                    xSlidingTabLayout2.e = i2;
                    xSlidingTabLayout2.f = i2;
                    xSlidingTabLayout2.e();
                }
                xSlidingTabLayout2.k(i2);
                xSlidingTabLayout2.invalidate();
                return;
            default:
                XSlidingTabLayout3 xSlidingTabLayout3 = (XSlidingTabLayout3) obj;
                if (xSlidingTabLayout3.T) {
                    xSlidingTabLayout3.e = i2;
                    xSlidingTabLayout3.f = i2;
                    xSlidingTabLayout3.e();
                }
                xSlidingTabLayout3.h(i2);
                xSlidingTabLayout3.invalidate();
                return;
        }
    }

    public /* synthetic */ bj0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
