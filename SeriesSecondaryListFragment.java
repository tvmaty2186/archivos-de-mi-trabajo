package com.newleaf.app.android.victor.hall.serieslist;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import defpackage.bbb;
import defpackage.cw1;
import defpackage.da8;
import defpackage.de9;
import defpackage.ds5;
import defpackage.ebb;
import defpackage.fe9;
import defpackage.ge9;
import defpackage.goa;
import defpackage.he9;
import defpackage.jc7;
import defpackage.ki1;
import defpackage.lb0;
import defpackage.n14;
import defpackage.o57;
import defpackage.ql9;
import defpackage.qo8;
import defpackage.rz7;
import defpackage.u58;
import defpackage.vc8;
import defpackage.wq8;
import defpackage.zab;
import defpackage.zd9;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/hall/serieslist/SeriesSecondaryListFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Ln14;", "Lcom/newleaf/app/android/victor/hall/serieslist/b;", "<init>", "()V", "de9", "fe9", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SeriesSecondaryListFragment extends BaseVMFragment<n14, b> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2074h;

    public SeriesSecondaryListFragment() {
        super(true);
        final Function0 function0 = null;
        this.g = new zab(wq8.a(zd9.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return this.requireActivity().getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                return this.requireActivity().getDefaultViewModelProviderFactory();
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                return (function1 == null || (cw1Var = (cw1) function1.invoke()) == null) ? this.requireActivity().getDefaultViewModelCreationExtras() : cw1Var;
            }
        });
        this.f2074h = kotlin.a.b(new vc8(29));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_series_secondary_list;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        b bVar = (b) l();
        Bundle arguments = getArguments();
        String str = v().j;
        str.getClass();
        if (arguments != null) {
            bVar.k = arguments.getInt("extra_sort_type", 1);
        }
        bVar.l = str;
        bVar.j(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        ((n14) k()).q.setAsyncBackground(true);
        ((n14) k()).q.setOnClickRefresh(new u58(this, 25));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((n14) k()).s.D(new RefreshFooterView(activity, null));
            ((n14) k()).s.B = false;
            ((n14) k()).s.A(true);
            ((n14) k()).s.L = false;
            ((n14) k()).s.K = true;
            ((n14) k()).s.C(new da8(this, 20));
        }
        ((n14) k()).r.setItemAnimator(null);
        ((n14) k()).r.setHasFixedSize(true);
        RecyclerViewAtViewPager2 recyclerViewAtViewPager2 = ((n14) k()).r;
        recyclerViewAtViewPager2.getClass();
        lb0.Y(recyclerViewAtViewPager2, new ql9(goa.e(16.0f), 0, goa.e(16.0f), goa.e(16.0f), goa.e(8.0f), 0, null, 98));
        ((n14) k()).r.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerViewAtViewPager2 recyclerViewAtViewPager3 = ((n14) k()).r;
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((b) l()).g);
        observableListMultiTypeAdapter.register(o57.class, (ItemViewDelegate) new QuickMultiTypeViewHolder(getViewLifecycleOwner(), 4, R.layout.foot_view_no_more_data_layout));
        if (((Boolean) this.f2074h.getValue()).booleanValue()) {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new de9(this));
        } else {
            observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) new fe9(this));
        }
        recyclerViewAtViewPager3.setAdapter(observableListMultiTypeAdapter);
        ((n14) k()).r.addOnScrollListener(new qo8(this, 6));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        ((b) l()).f2075h.observe(getViewLifecycleOwner(), new he9(0, new rz7(this, 25)));
        ((b) l()).f2076i.observe(getViewLifecycleOwner(), new he9(0, new Function1() { // from class: com.newleaf.app.android.victor.hall.serieslist.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                UIStatus uIStatus = (UIStatus) obj;
                int i3 = uIStatus == null ? -1 : ge9.$EnumSwitchMapping$0[uIStatus.ordinal()];
                SeriesSecondaryListFragment seriesSecondaryListFragment = this.a;
                if (i3 == 6) {
                    ((b) seriesSecondaryListFragment.l()).j = true;
                    ((n14) seriesSecondaryListFragment.k()).s.A(true);
                } else if (i3 != 7) {
                    Unit unit = Unit.a;
                } else {
                    ((b) seriesSecondaryListFragment.l()).j = false;
                    ((n14) seriesSecondaryListFragment.k()).s.A(false);
                }
                ds5 viewLifecycleOwner = seriesSecondaryListFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ki1.C(androidx.lifecycle.b.a(viewLifecycleOwner), null, null, new SeriesSecondaryListFragment$observe$2$1(seriesSecondaryListFragment, null), 3);
                return Unit.a;
            }
        }));
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_ADD, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: ae9
            public final /* synthetic */ SeriesSecondaryListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i3 = i2;
                SeriesSecondaryListFragment seriesSecondaryListFragment = this.b;
                String str = (String) obj;
                switch (i3) {
                    case 0:
                        Iterator it = ((b) seriesSecondaryListFragment.l()).k(str, true).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            q adapter = ((n14) seriesSecondaryListFragment.k()).r.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(iIntValue);
                            }
                        }
                        break;
                    default:
                        Iterator it2 = ((b) seriesSecondaryListFragment.l()).k(str, false).iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            q adapter2 = ((n14) seriesSecondaryListFragment.k()).r.getAdapter();
                            if (adapter2 != null) {
                                adapter2.notifyItemChanged(iIntValue2);
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_CHANGE_DEL, String.class).observe(getViewLifecycleOwner(), new jc7(this) { // from class: ae9
            public final /* synthetic */ SeriesSecondaryListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                SeriesSecondaryListFragment seriesSecondaryListFragment = this.b;
                String str = (String) obj;
                switch (i4) {
                    case 0:
                        Iterator it = ((b) seriesSecondaryListFragment.l()).k(str, true).iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            q adapter = ((n14) seriesSecondaryListFragment.k()).r.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(iIntValue);
                            }
                        }
                        break;
                    default:
                        Iterator it2 = ((b) seriesSecondaryListFragment.l()).k(str, false).iterator();
                        while (it2.hasNext()) {
                            int iIntValue2 = ((Number) it2.next()).intValue();
                            q adapter2 = ((n14) seriesSecondaryListFragment.k()).r.getAdapter();
                            if (adapter2 != null) {
                                adapter2.notifyItemChanged(iIntValue2);
                            }
                        }
                        break;
                }
            }
        });
    }

    public final zd9 v() {
        return (zd9) this.g.getValue();
    }
}
