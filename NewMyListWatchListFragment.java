package com.newleaf.app.android.victor.library.fragment;

import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.view.LoadFailView;
import defpackage.bbb;
import defpackage.bw1;
import defpackage.c14;
import defpackage.c35;
import defpackage.cd1;
import defpackage.cw1;
import defpackage.dd1;
import defpackage.ebb;
import defpackage.fbb;
import defpackage.fh4;
import defpackage.goa;
import defpackage.hr7;
import defpackage.jc7;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.ql4;
import defpackage.ql9;
import defpackage.sw3;
import defpackage.tr7;
import defpackage.ur7;
import defpackage.va3;
import defpackage.wq8;
import defpackage.x57;
import defpackage.xxa;
import defpackage.y37;
import defpackage.zab;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/NewMyListWatchListFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lc14;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewMyListWatchListFragment extends BaseVMFragment<c14, x57> {
    public final zab g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f2115i;
    public ObservableListMultiTypeAdapter j;
    public final sw3 k;

    public NewMyListWatchListFragment() {
        super(true);
        final y37 y37Var = new y37(this, 0);
        final Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<fbb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final fbb invoke() {
                return (fbb) y37Var.invoke();
            }
        });
        final Function0 function0 = null;
        this.g = new zab(wq8.a(e.class), new Function0<ebb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ebb invoke() {
                return ((fbb) lazyA.getValue()).getViewModelStore();
            }
        }, new Function0<bbb>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final bbb invoke() {
                bbb defaultViewModelProviderFactory;
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return (fh4Var == null || (defaultViewModelProviderFactory = fh4Var.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<cw1>() { // from class: com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final cw1 invoke() {
                cw1 cw1Var;
                Function0 function1 = function0;
                if (function1 != null && (cw1Var = (cw1) function1.invoke()) != null) {
                    return cw1Var;
                }
                fbb fbbVar = (fbb) lazyA.getValue();
                fh4 fh4Var = fbbVar instanceof fh4 ? (fh4) fbbVar : null;
                return fh4Var != null ? fh4Var.getDefaultViewModelCreationExtras() : bw1.b;
            }
        });
        this.f2114h = new ObservableArrayList();
        this.f2115i = new LinkedHashSet();
        this.k = new sw3(this, 1);
    }

    public static void x(String str, hr7 hr7Var) {
        String id = hr7Var.f2952h.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (string.length() == 0) {
            return;
        }
        lt8.a.I("m_custom_event", "watch_list_module", b.g(new Pair("_action", str), new Pair("_scene_name", "main_scene"), new Pair("_page_name", "library_main"), new Pair("hall_id", 0), new Pair("sub_page_id", ""), new Pair("shelf_id", 20009), new Pair("watch_list_id", string), new Pair("watch_list_type", 0), new Pair(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(hr7Var.f2952h.getAuditStatus()))));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_new_my_list_watchlist_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        LoadFailView loadFailView = ((c14) k()).q;
        loadFailView.setAsyncBackground(true);
        loadFailView.setEmptyIconResId(R.drawable.icon_empty_night);
        loadFailView.setEmptyErrorMsg(getString(R.string.new_my_list_watchlist_empty));
        loadFailView.setShowButtonToEmpty(false);
        loadFailView.setOnClickRefresh(new y37(this, 1));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f2114h);
        observableListMultiTypeAdapter.register(tr7.class, (ItemViewDelegate) new ur7(new y37(this, 2)));
        observableListMultiTypeAdapter.register(hr7.class, (ItemViewDelegate) ql4.L(getViewLifecycleOwner(), 2, null, new NewMyListWatchListFragment$initView$2$2(this), new c35(this), 196));
        this.j = observableListMultiTypeAdapter;
        RecyclerView recyclerView = ((c14) k()).r;
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.addItemDecoration(new ql9(0, 0, 0, goa.e(12.0f), 0, goa.e(32.0f), null, 87));
        recyclerView.setAdapter(this.j);
        v().w.addOnListChangedCallback(this.k);
        y();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        v().w.removeOnListChangedCallback(this.k);
        ((c14) k()).r.setAdapter(null);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = this.j;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
        this.j = null;
        super.onDestroyView();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final boolean t() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 0;
        v().s.observe(this, new va3(11, new Function1(this) { // from class: w37
            public final /* synthetic */ NewMyListWatchListFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                NewMyListWatchListFragment newMyListWatchListFragment = this.b;
                switch (i3) {
                    case 0:
                        newMyListWatchListFragment.y();
                        break;
                    case 1:
                        String string = (String) obj;
                        LoadFailView loadFailView = ((c14) newMyListWatchListFragment.k()).q;
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0) {
                            string = newMyListWatchListFragment.getString(R.string.new_my_list_watchlist_empty);
                            string.getClass();
                        }
                        loadFailView.setEmptyErrorMsg(string);
                        newMyListWatchListFragment.z();
                        break;
                    case 2:
                        newMyListWatchListFragment.z();
                        break;
                    default:
                        newMyListWatchListFragment.z();
                        break;
                }
                return Unit.a;
            }
        }));
        final int i3 = 1;
        v().p.observe(this, new va3(11, new Function1(this) { // from class: w37
            public final /* synthetic */ NewMyListWatchListFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                NewMyListWatchListFragment newMyListWatchListFragment = this.b;
                switch (i4) {
                    case 0:
                        newMyListWatchListFragment.y();
                        break;
                    case 1:
                        String string = (String) obj;
                        LoadFailView loadFailView = ((c14) newMyListWatchListFragment.k()).q;
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0) {
                            string = newMyListWatchListFragment.getString(R.string.new_my_list_watchlist_empty);
                            string.getClass();
                        }
                        loadFailView.setEmptyErrorMsg(string);
                        newMyListWatchListFragment.z();
                        break;
                    case 2:
                        newMyListWatchListFragment.z();
                        break;
                    default:
                        newMyListWatchListFragment.z();
                        break;
                }
                return Unit.a;
            }
        }));
        final int i4 = 2;
        v().n.observe(this, new va3(11, new Function1(this) { // from class: w37
            public final /* synthetic */ NewMyListWatchListFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = i4;
                NewMyListWatchListFragment newMyListWatchListFragment = this.b;
                switch (i5) {
                    case 0:
                        newMyListWatchListFragment.y();
                        break;
                    case 1:
                        String string = (String) obj;
                        LoadFailView loadFailView = ((c14) newMyListWatchListFragment.k()).q;
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0) {
                            string = newMyListWatchListFragment.getString(R.string.new_my_list_watchlist_empty);
                            string.getClass();
                        }
                        loadFailView.setEmptyErrorMsg(string);
                        newMyListWatchListFragment.z();
                        break;
                    case 2:
                        newMyListWatchListFragment.z();
                        break;
                    default:
                        newMyListWatchListFragment.z();
                        break;
                }
                return Unit.a;
            }
        }));
        final int i5 = 3;
        v().o.observe(this, new va3(11, new Function1(this) { // from class: w37
            public final /* synthetic */ NewMyListWatchListFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                NewMyListWatchListFragment newMyListWatchListFragment = this.b;
                switch (i6) {
                    case 0:
                        newMyListWatchListFragment.y();
                        break;
                    case 1:
                        String string = (String) obj;
                        LoadFailView loadFailView = ((c14) newMyListWatchListFragment.k()).q;
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0) {
                            string = newMyListWatchListFragment.getString(R.string.new_my_list_watchlist_empty);
                            string.getClass();
                        }
                        loadFailView.setEmptyErrorMsg(string);
                        newMyListWatchListFragment.z();
                        break;
                    case 2:
                        newMyListWatchListFragment.z();
                        break;
                    default:
                        newMyListWatchListFragment.z();
                        break;
                }
                return Unit.a;
            }
        }));
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_CHANGED, String.class).observe(this, new jc7(this) { // from class: x37
            public final /* synthetic */ NewMyListWatchListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i2;
                NewMyListWatchListFragment newMyListWatchListFragment = this.b;
                String str = (String) obj;
                switch (i6) {
                    case 0:
                        newMyListWatchListFragment.w(str);
                        break;
                    default:
                        newMyListWatchListFragment.w(str);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_UGC_PLAYLIST_DELETE, String.class).observe(this, new jc7(this) { // from class: x37
            public final /* synthetic */ NewMyListWatchListFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i3;
                NewMyListWatchListFragment newMyListWatchListFragment = this.b;
                String str = (String) obj;
                switch (i6) {
                    case 0:
                        newMyListWatchListFragment.w(str);
                        break;
                    default:
                        newMyListWatchListFragment.w(str);
                        break;
                }
            }
        });
    }

    public final e v() {
        return (e) this.g.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(String str) {
        e eVarV = v();
        if (str == null) {
            str = "";
        }
        String string = StringsKt.x0(str).toString();
        if (string.length() == 0) {
            return;
        }
        ObservableArrayList observableArrayList = eVarV.w;
        if (observableArrayList == null || !observableArrayList.isEmpty()) {
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                String id = ((SeriesCombineInfo) t).getId();
                if (id == null) {
                    id = "";
                }
                if (Intrinsics.b(StringsKt.x0(id).toString(), string)) {
                    ki1.C(androidx.lifecycle.b.a(this), null, null, new NewMyListWatchListFragment$refreshWatchListIfContains$$inlined$withOnResumed$1(this, null, this), 3);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y() {
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList = v().w;
        ArrayList arrayList2 = new ArrayList(dd1.o(observableArrayList, 10));
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            int i4 = i2 + 1;
            int i5 = i3 + 1;
            if (i3 < 0) {
                cd1.n();
                throw null;
            }
            SeriesCombineInfo seriesCombineInfo = (SeriesCombineInfo) t;
            seriesCombineInfo.getClass();
            arrayList2.add(new hr7("library_main", i3, 0, 20009, seriesCombineInfo, 108));
            i2 = i4;
            i3 = i5;
        }
        arrayList.addAll(arrayList2);
        if (!arrayList.isEmpty() && xxa.a.j0()) {
            arrayList.add(0, tr7.a);
        }
        this.f2114h.setNewData(arrayList);
        z();
    }

    public final void z() {
        boolean zIsEmpty = this.f2114h.isEmpty();
        Object value = v().o.getValue();
        Boolean bool = Boolean.TRUE;
        boolean zB = Intrinsics.b(value, bool);
        RecyclerView recyclerView = ((c14) k()).r;
        recyclerView.getClass();
        recyclerView.setVisibility(!zIsEmpty ? 0 : 8);
        if (!zIsEmpty) {
            ((c14) k()).q.f();
            return;
        }
        if (zB) {
            ((c14) k()).q.i();
        } else if (Intrinsics.b(v().n.getValue(), bool)) {
            ((c14) k()).q.h();
        } else {
            ((c14) k()).q.f();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
    }
}
