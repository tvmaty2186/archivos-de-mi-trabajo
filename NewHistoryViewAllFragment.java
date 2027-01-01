package com.newleaf.app.android.victor.library.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment;
import com.newleaf.app.android.victor.library.fragment.NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.NewDeleteHistoryView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import defpackage.c35;
import defpackage.e27;
import defpackage.f27;
import defpackage.h27;
import defpackage.i27;
import defpackage.jb5;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.k27;
import defpackage.l27;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.m27;
import defpackage.rv;
import defpackage.u8b;
import defpackage.va3;
import defpackage.xw5;
import defpackage.yt9;
import defpackage.z04;
import defpackage.z69;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/NewHistoryViewAllFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Lz04;", "Lcom/newleaf/app/android/victor/library/viewmodel/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NewHistoryViewAllFragment extends BaseVMFragment<z04, com.newleaf.app.android.victor.library.viewmodel.a> {
    public NewDeleteHistoryView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public xw5 f2109i;
    public yt9 j;
    public int k;
    public int l;
    public final Lazy m;
    public final Lazy n;
    public final k27 o;

    public NewHistoryViewAllFragment() {
        FragmentActivity activity;
        super(true);
        this.f2108h = "";
        this.k = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        this.m = kotlin.a.b(new e27(this, 0));
        this.n = kotlin.a.b(new e27(this, 2));
        this.o = new k27(this);
    }

    public static final void v(NewHistoryViewAllFragment newHistoryViewAllFragment, jb5 jb5Var) {
        ConstraintLayout constraintLayout = jb5Var.r;
        constraintLayout.getClass();
        u8b.a(constraintLayout, Integer.valueOf(newHistoryViewAllFragment.l), -2);
        BookCoverView bookCoverView = jb5Var.q;
        bookCoverView.getClass();
        u8b.a(bookCoverView, Integer.valueOf(newHistoryViewAllFragment.l), -2);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_new_history_view_all_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).b.setValue(1);
        com.newleaf.app.android.victor.library.viewmodel.a.m((com.newleaf.app.android.victor.library.viewmodel.a) l(), false, 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        rv.Y(this, new f27(this, 2));
        ((z04) k()).q.setEmptyButtonText(ji1.o(R.string.library_empty_button_text));
        ((z04) k()).q.setEmptyErrorMsg(getString(R.string.my_history_empty_data_desc));
        ((z04) k()).q.setShowButtonToEmpty(true);
        ((z04) k()).q.setOnClickRefresh(new e27(this, 4));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((z04) k()).s.E(new RefreshHeaderView(activity, null));
            ((z04) k()).s.D(new RefreshFooterView(activity, null));
            ((z04) k()).s.B = true;
            ((z04) k()).s.A(false);
            ((z04) k()).s.W = new h27(this);
            ((z04) k()).s.C(new h27(this));
        }
        if (getActivity() != null) {
            RecyclerView recyclerView = ((z04) k()).r;
            recyclerView.getClass();
            lb0.Y(recyclerView, new m27((com.newleaf.app.android.victor.library.viewmodel.a) l(), new e27(this, 3)));
            ((z04) k()).r.setItemAnimator(null);
            RecyclerView recyclerView2 = ((z04) k()).r;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), this.k, 0);
            gridLayoutManager.g = (l27) this.m.getValue();
            recyclerView2.setLayoutManager(gridLayoutManager);
            RecyclerView recyclerView3 = ((z04) k()).r;
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((com.newleaf.app.android.victor.library.viewmodel.a) l()).g);
            observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) this.o);
            recyclerView3.setAdapter(observableListMultiTypeAdapter);
        }
        View view = ((z04) k()).t;
        view.getClass();
        view.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        super.onCreate(bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getOnBackPressedDispatcher().a(this, (i27) this.n.getValue());
        }
        this.k = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        w();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        q adapter = ((z04) k()).r.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((i27) this.n.getValue()).f(false);
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).g("main_scene", "library_play_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((i27) this.n.getValue()).f(true);
        c cVar = lt8.a;
        this.f2108h = cVar.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "library_play_history", this.f2108h, null, true, null, null, 104);
        cVar.s1("library_play_history");
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.valueOf(!((com.newleaf.app.android.victor.library.viewmodel.a) l()).g.isEmpty()));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return com.newleaf.app.android.victor.library.viewmodel.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 3;
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).b.observe(this, new va3(9, new f27(this, i2)));
        final int i3 = 6;
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).m.observe(this, new va3(9, new f27(this, i3)));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                int i5 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i4) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i5));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        final int i4 = 0;
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).j.observe(this, new va3(9, new f27(this, i4)));
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                int i6 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i5) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i6));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        final int i5 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_HISTORY_REFRESH_SYNC_DATA).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                int i7 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i6) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i7));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new a(this, i5));
        final int i6 = 2;
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS, Boolean.TYPE).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i6;
                int i8 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i7) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i8));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2116h.observe(this, new va3(9, new f27(this, i5)));
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).c.observe(this, new va3(9, new c35(23)));
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i2;
                int i8 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i7) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i8));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        final int i7 = 4;
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i8 = i7;
                int i9 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i8) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i9));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).k.observe(this, new va3(9, new f27(this, i7)));
        final int i8 = 5;
        LiveEventBus.get(EventBusConfigKt.EVENT_HOME_REWARD_FLOATING_CLICK).observe(this, new jc7(this) { // from class: g27
            public final /* synthetic */ NewHistoryViewAllFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i9 = i8;
                int i10 = 1;
                NewHistoryViewAllFragment newHistoryViewAllFragment = this.b;
                switch (i9) {
                    case 0:
                        ((a) newHistoryViewAllFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) newHistoryViewAllFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (newHistoryViewAllFragment.isAdded() && newHistoryViewAllFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) newHistoryViewAllFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (newHistoryViewAllFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = newHistoryViewAllFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                newHistoryViewAllFragment.j = ki1.C(b.a(newHistoryViewAllFragment), null, null, new NewHistoryViewAllFragment$observe$lambda$10$0$$inlined$withOnResumed$1(newHistoryViewAllFragment, null, newHistoryViewAllFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = newHistoryViewAllFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(newHistoryViewAllFragment), 200L, new e27(newHistoryViewAllFragment, i10));
                        break;
                    case 5:
                        NewDeleteHistoryView newDeleteHistoryView = newHistoryViewAllFragment.g;
                        if (newDeleteHistoryView != null && goa.k(newDeleteHistoryView)) {
                            newHistoryViewAllFragment.x();
                            NewDeleteHistoryView newDeleteHistoryView2 = newHistoryViewAllFragment.g;
                            if (newDeleteHistoryView2 != null) {
                                newDeleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) newHistoryViewAllFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).l.observe(this, new va3(9, new f27(this, i8)));
    }

    public final void w() {
        this.l = (z69.i() - ((z69.a(16.0f) * 2) + (z69.a(5.0f) * (this.k - 1)))) / this.k;
    }

    public final void x() {
        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
        Boolean bool = Boolean.FALSE;
        observable.post(bool);
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2117i.clear();
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).o = false;
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2116h.setValue(bool);
        View view = ((z04) k()).t;
        view.getClass();
        view.setVisibility(8);
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).n(new e27(this, 5));
    }

    public final void y() {
        int iMax = ((com.newleaf.app.android.victor.library.viewmodel.a) l()).o ? Math.max(((com.newleaf.app.android.victor.library.viewmodel.a) l()).n, ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2117i.size()) : ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2117i.size();
        NewDeleteHistoryView newDeleteHistoryView = this.g;
        if (newDeleteHistoryView != null) {
            newDeleteHistoryView.s(iMax, ((com.newleaf.app.android.victor.library.viewmodel.a) l()).o);
        }
    }
}
