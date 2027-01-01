package com.newleaf.app.android.victor.library.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.LibraryVipSubBean;
import com.newleaf.app.android.victor.library.fragment.LibraryFragment;
import com.newleaf.app.android.victor.library.viewmodel.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import defpackage.br5;
import defpackage.c35;
import defpackage.dr5;
import defpackage.er5;
import defpackage.fr5;
import defpackage.goa;
import defpackage.gr5;
import defpackage.h04;
import defpackage.ir5;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.jr5;
import defpackage.kr5;
import defpackage.lt8;
import defpackage.qr5;
import defpackage.r55;
import defpackage.rl9;
import defpackage.rv;
import defpackage.u8b;
import defpackage.va3;
import defpackage.xw5;
import defpackage.yz0;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/LibraryFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lh04;", "Lcom/newleaf/app/android/victor/library/viewmodel/b;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LibraryFragment extends BaseVMFragment<h04, b> {
    public rl9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public xw5 f2103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LoadFailView f2104i;
    public Pair j;
    public int k;
    public final Lazy l;
    public final Lazy m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibraryFragment() {
        FragmentActivity activity;
        super(true);
        int i2 = 1;
        this.k = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        this.l = kotlin.a.b(new dr5(this, 0));
        this.m = kotlin.a.b(new dr5(this, i2));
    }

    public static void x(LibraryBookBean libraryBookBean, ImageView imageView, ImageView imageView2) {
        if (libraryBookBean.isCheck()) {
            goa.s(imageView2);
            imageView.setContentDescription(ji1.o(R.string.tags_selected_text));
            imageView.setImageResource(R.drawable.icon_item_library_check_true);
        } else {
            goa.i(imageView2);
            imageView.setContentDescription(ji1.o(R.string.description_unselected));
            imageView.setImageResource(R.drawable.icon_item_library_check_none2);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_library;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((b) l()).b.setValue(1);
        ((b) l()).k(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        rv.Y(this, new br5(this, 0));
        Context context = getContext();
        if (context != null) {
            ((h04) k()).s.E(new RefreshHeaderView(context, null));
            ((h04) k()).s.D(new RefreshFooterView(context, null));
            ((h04) k()).s.B = true;
            ((h04) k()).s.A(false);
            ((h04) k()).s.W = new er5(this);
            ((h04) k()).s.C(new er5(this));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            v();
            Pair pair = this.j;
            pair.getClass();
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((b) l()).f2118h);
            observableListMultiTypeAdapter.register(LibraryVipSubBean.class, (ItemViewDelegate) new gr5(this));
            observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) new ir5(this, iIntValue, iIntValue2, activity));
            this.g = new rl9(z69.a(4.0f), 0, z69.a(4.0f), z69.a(12.0f));
            RecyclerView recyclerView = ((h04) k()).r;
            rl9 rl9Var = this.g;
            rl9Var.getClass();
            recyclerView.addItemDecoration(rl9Var);
            ((h04) k()).r.setItemAnimator(null);
            RecyclerView recyclerView2 = ((h04) k()).r;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(activity, this.k, 0);
            gridLayoutManager.g = (kr5) this.m.getValue();
            recyclerView2.setLayoutManager(gridLayoutManager);
            ((h04) k()).r.setAdapter(observableListMultiTypeAdapter);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        super.onCreate(bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getOnBackPressedDispatcher().a(this, (jr5) this.l.getValue());
        }
        this.k = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        q adapter = ((h04) k()).r.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((jr5) this.l.getValue()).f(false);
        ((b) l()).g("main_scene", "library_main");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((jr5) this.l.getValue()).f(true);
        com.newleaf.app.android.victor.base.mvvm.a aVarL = l();
        c cVar = lt8.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(aVarL, "main_scene", "library_main", cVar.a, null, true, null, null, 104);
        c.m0(28, cVar, null, "mylist_icon_click", cVar.a, null, null);
        cVar.s1("library_main");
        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT);
        ObservableArrayList observableArrayList = ((b) l()).f2118h;
        ArrayList arrayList = new ArrayList();
        int size = observableArrayList.size();
        int i2 = 0;
        while (i2 < size) {
            T t = observableArrayList.get(i2);
            i2++;
            if (t instanceof LibraryBookBean) {
                arrayList.add(t);
            }
        }
        observable.post(Boolean.valueOf(!arrayList.isEmpty()));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return b.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: cr5
            public final /* synthetic */ LibraryFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i3 = i2;
                LibraryFragment libraryFragment = this.b;
                switch (i3) {
                    case 0:
                        FragmentActivity activity = libraryFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        a.a(androidx.lifecycle.b.a(libraryFragment), 200L, new dr5(libraryFragment, 2));
                        break;
                    case 1:
                        ((b) libraryFragment.l()).k(true);
                        break;
                    case 2:
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        int size = observableArrayList.size();
                        int i4 = 0;
                        do {
                            if (i4 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i4);
                                i4++;
                            }
                        } while (!(obj2 instanceof LibraryVipSubBean));
                        if (obj2 != null) {
                            ((b) libraryFragment.l()).k(true);
                        }
                        break;
                    case 3:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((b) libraryFragment.l()).k(true);
                            break;
                        }
                        break;
                    case 4:
                        ((b) libraryFragment.l()).j((String) obj);
                        break;
                    default:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((b) libraryFragment.l()).f2118h.setNewData(collection);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i3 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new jc7(this) { // from class: cr5
            public final /* synthetic */ LibraryFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i4 = i3;
                LibraryFragment libraryFragment = this.b;
                switch (i4) {
                    case 0:
                        FragmentActivity activity = libraryFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        a.a(androidx.lifecycle.b.a(libraryFragment), 200L, new dr5(libraryFragment, 2));
                        break;
                    case 1:
                        ((b) libraryFragment.l()).k(true);
                        break;
                    case 2:
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        int size = observableArrayList.size();
                        int i5 = 0;
                        do {
                            if (i5 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i5);
                                i5++;
                            }
                        } while (!(obj2 instanceof LibraryVipSubBean));
                        if (obj2 != null) {
                            ((b) libraryFragment.l()).k(true);
                        }
                        break;
                    case 3:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((b) libraryFragment.l()).k(true);
                            break;
                        }
                        break;
                    case 4:
                        ((b) libraryFragment.l()).j((String) obj);
                        break;
                    default:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((b) libraryFragment.l()).f2118h.setNewData(collection);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i4 = 4;
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: cr5
            public final /* synthetic */ LibraryFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i5 = i4;
                LibraryFragment libraryFragment = this.b;
                switch (i5) {
                    case 0:
                        FragmentActivity activity = libraryFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        a.a(androidx.lifecycle.b.a(libraryFragment), 200L, new dr5(libraryFragment, 2));
                        break;
                    case 1:
                        ((b) libraryFragment.l()).k(true);
                        break;
                    case 2:
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        int size = observableArrayList.size();
                        int i6 = 0;
                        do {
                            if (i6 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i6);
                                i6++;
                            }
                        } while (!(obj2 instanceof LibraryVipSubBean));
                        if (obj2 != null) {
                            ((b) libraryFragment.l()).k(true);
                        }
                        break;
                    case 3:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((b) libraryFragment.l()).k(true);
                            break;
                        }
                        break;
                    case 4:
                        ((b) libraryFragment.l()).j((String) obj);
                        break;
                    default:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((b) libraryFragment.l()).f2118h.setNewData(collection);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i5 = 5;
        LiveEventBus.get(EventBusConfigKt.EVENT_LIBRARY_REFRESH_SYNC_DATA).observe(this, new jc7(this) { // from class: cr5
            public final /* synthetic */ LibraryFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i6 = i5;
                LibraryFragment libraryFragment = this.b;
                switch (i6) {
                    case 0:
                        FragmentActivity activity = libraryFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        a.a(androidx.lifecycle.b.a(libraryFragment), 200L, new dr5(libraryFragment, 2));
                        break;
                    case 1:
                        ((b) libraryFragment.l()).k(true);
                        break;
                    case 2:
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        int size = observableArrayList.size();
                        int i7 = 0;
                        do {
                            if (i7 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i7);
                                i7++;
                            }
                        } while (!(obj2 instanceof LibraryVipSubBean));
                        if (obj2 != null) {
                            ((b) libraryFragment.l()).k(true);
                        }
                        break;
                    case 3:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((b) libraryFragment.l()).k(true);
                            break;
                        }
                        break;
                    case 4:
                        ((b) libraryFragment.l()).j((String) obj);
                        break;
                    default:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((b) libraryFragment.l()).f2118h.setNewData(collection);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        ((b) l()).g.observe(this, new va3(6, new br5(this, i5)));
        ((b) l()).c.observe(this, new va3(6, new c35(9)));
        ((b) l()).b.observe(this, new va3(6, new br5(this, i2)));
        final int i6 = 2;
        ((b) l()).l.observe(this, new va3(6, new br5(this, i6)));
        ((b) l()).j.observe(this, new va3(6, new br5(this, i3)));
        final int i7 = 0;
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new jc7(this) { // from class: cr5
            public final /* synthetic */ LibraryFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i8 = i7;
                LibraryFragment libraryFragment = this.b;
                switch (i8) {
                    case 0:
                        FragmentActivity activity = libraryFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        a.a(androidx.lifecycle.b.a(libraryFragment), 200L, new dr5(libraryFragment, 2));
                        break;
                    case 1:
                        ((b) libraryFragment.l()).k(true);
                        break;
                    case 2:
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        int size = observableArrayList.size();
                        int i9 = 0;
                        do {
                            if (i9 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i9);
                                i9++;
                            }
                        } while (!(obj2 instanceof LibraryVipSubBean));
                        if (obj2 != null) {
                            ((b) libraryFragment.l()).k(true);
                        }
                        break;
                    case 3:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((b) libraryFragment.l()).k(true);
                            break;
                        }
                        break;
                    case 4:
                        ((b) libraryFragment.l()).j((String) obj);
                        break;
                    default:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((b) libraryFragment.l()).f2118h.setNewData(collection);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        ((b) l()).k.observe(this, new va3(6, new br5(this, i4)));
        LiveEventBus.get(EventBusConfigKt.EVENT_HOME_REWARD_FLOATING_CLICK).observe(this, new fr5(this));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).observe(this, new jc7(this) { // from class: cr5
            public final /* synthetic */ LibraryFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Object obj2;
                int i8 = i6;
                LibraryFragment libraryFragment = this.b;
                switch (i8) {
                    case 0:
                        FragmentActivity activity = libraryFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        a.a(androidx.lifecycle.b.a(libraryFragment), 200L, new dr5(libraryFragment, 2));
                        break;
                    case 1:
                        ((b) libraryFragment.l()).k(true);
                        break;
                    case 2:
                        ObservableArrayList observableArrayList = ((b) libraryFragment.l()).f2118h;
                        int size = observableArrayList.size();
                        int i9 = 0;
                        do {
                            if (i9 >= size) {
                                obj2 = null;
                                break;
                            } else {
                                obj2 = observableArrayList.get(i9);
                                i9++;
                            }
                        } while (!(obj2 instanceof LibraryVipSubBean));
                        if (obj2 != null) {
                            ((b) libraryFragment.l()).k(true);
                        }
                        break;
                    case 3:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            ((b) libraryFragment.l()).k(true);
                            break;
                        }
                        break;
                    case 4:
                        ((b) libraryFragment.l()).j((String) obj);
                        break;
                    default:
                        if (libraryFragment.isAdded() && libraryFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((b) libraryFragment.l()).f2118h.setNewData(collection);
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final void v() {
        int i2 = (z69.i() - ((z69.a(16.0f) * 2) + (z69.a(8.0f) * (this.k - 1)))) / this.k;
        this.j = new Pair(Integer.valueOf(i2), Integer.valueOf((i2 * 145) / 109));
    }

    public final LoadFailView w() {
        LoadFailView loadFailView = this.f2104i;
        if (loadFailView != null) {
            return loadFailView;
        }
        try {
            try {
                ViewStub viewStub = (ViewStub) ((h04) k()).q.a;
                View viewInflate = viewStub != null ? viewStub.inflate() : null;
                LoadFailView loadFailView2 = viewInflate instanceof LoadFailView ? (LoadFailView) viewInflate : null;
                this.f2104i = loadFailView2;
                if (loadFailView2 != null) {
                    loadFailView2.setDark(true);
                    loadFailView2.setEmptyButtonText(getString(R.string.library_empty_button_text));
                    loadFailView2.setEmptyErrorMsg(ji1.o(R.string.library_empty_tips));
                    loadFailView2.setShowButtonToEmpty(true);
                    qr5 lifecycle = getLifecycle();
                    lifecycle.getClass();
                    loadFailView2.g(lifecycle);
                    loadFailView2.setOnClickRefresh(new r55(8, loadFailView2, this));
                }
            } catch (Exception e) {
                yz0.n(e, "ensureLoadFailView failed completely: ", "LibraryFragment");
            }
        } catch (Exception unused) {
            this.f2104i = (LoadFailView) ((h04) k()).d.findViewById(R.id.load_fail_view);
        }
        return this.f2104i;
    }
}
