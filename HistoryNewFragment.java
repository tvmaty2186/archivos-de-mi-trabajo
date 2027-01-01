package com.newleaf.app.android.victor.library.fragment;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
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
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment;
import com.newleaf.app.android.victor.library.fragment.HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1;
import com.newleaf.app.android.victor.library.viewmodel.a;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.DeleteHistoryView;
import com.newleaf.app.android.victor.view.RefreshFooterView;
import com.newleaf.app.android.victor.view.RefreshHeaderView;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.aj4;
import defpackage.b73;
import defpackage.cj4;
import defpackage.dj4;
import defpackage.e04;
import defpackage.ej4;
import defpackage.fj4;
import defpackage.gj4;
import defpackage.ib5;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.lb0;
import defpackage.lt8;
import defpackage.ql9;
import defpackage.rv;
import defpackage.u8b;
import defpackage.va3;
import defpackage.xw5;
import defpackage.yt9;
import defpackage.z69;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/library/fragment/HistoryNewFragment;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMFragment;", "Le04;", "Lcom/newleaf/app/android/victor/library/viewmodel/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HistoryNewFragment extends BaseVMFragment<e04, com.newleaf.app.android.victor.library.viewmodel.a> {
    public DeleteHistoryView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public xw5 f2102i;
    public yt9 j;
    public int k;
    public int l;
    public int m;
    public final Lazy n;
    public final Lazy o;
    public final fj4 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryNewFragment() {
        FragmentActivity activity;
        super(true);
        int i2 = 1;
        this.f2101h = "";
        this.k = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        this.n = kotlin.a.b(new cj4(this, 0));
        this.o = kotlin.a.b(new cj4(this, i2));
        this.p = new fj4(this);
    }

    public static final void v(HistoryNewFragment historyNewFragment, ib5 ib5Var) {
        ConstraintLayout constraintLayout = ib5Var.s;
        constraintLayout.getClass();
        u8b.a(constraintLayout, Integer.valueOf(historyNewFragment.l), -2);
        CardView cardView = ib5Var.r;
        cardView.getClass();
        u8b.a(cardView, Integer.valueOf(historyNewFragment.l), Integer.valueOf(historyNewFragment.m));
    }

    public static void y(LibraryBookBean libraryBookBean, ImageView imageView) {
        if (libraryBookBean.isCheck()) {
            imageView.setImageResource(R.drawable.icon_item_library_check_true3);
            imageView.setContentDescription(ji1.o(R.string.tags_selected_text));
        } else {
            imageView.setImageResource(R.drawable.icon_item_library_check_none3);
            imageView.setContentDescription(ji1.o(R.string.description_unselected));
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int h() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final int m() {
        return R.layout.fragment_history_new_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void n() {
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).b.setValue(1);
        com.newleaf.app.android.victor.library.viewmodel.a.m((com.newleaf.app.android.victor.library.viewmodel.a) l(), false, 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void o() {
        rv.Y(this, new aj4(this, 0));
        ((e04) k()).q.setEmptyButtonText(ji1.o(R.string.library_empty_button_text));
        ((e04) k()).q.setEmptyErrorMsg(getString(R.string.history_empty_tips));
        ((e04) k()).q.setShowButtonToEmpty(true);
        ((e04) k()).q.setOnClickRefresh(new cj4(this, 4));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((e04) k()).s.E(new RefreshHeaderView(activity, null));
            ((e04) k()).s.D(new RefreshFooterView(activity, null));
            ((e04) k()).s.B = true;
            ((e04) k()).s.A(false);
            ((e04) k()).s.W = new dj4(this);
            ((e04) k()).s.C(new dj4(this));
        }
        if (getActivity() != null) {
            RecyclerView recyclerView = ((e04) k()).r;
            recyclerView.getClass();
            lb0.Y(recyclerView, new ql9(z69.a(5.0f), z69.a(8.0f), 0, z69.a(4.0f), 0, 0, null, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE));
            ((e04) k()).r.setItemAnimator(null);
            RecyclerView recyclerView2 = ((e04) k()).r;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), this.k, 0);
            gridLayoutManager.g = (gj4) this.n.getValue();
            recyclerView2.setLayoutManager(gridLayoutManager);
            RecyclerView recyclerView3 = ((e04) k()).r;
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(((com.newleaf.app.android.victor.library.viewmodel.a) l()).g);
            observableListMultiTypeAdapter.register(LibraryBookBean.class, (ItemViewDelegate) this.p);
            recyclerView3.setAdapter(observableListMultiTypeAdapter);
        }
        View view = ((e04) k()).t;
        view.getClass();
        view.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        super.onCreate(bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.getOnBackPressedDispatcher().a(this, (ej4) this.o.getValue());
        }
        this.k = (z69.c || ((activity = getActivity()) != null && u8b.n(activity))) ? 4 : 3;
        w();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        q adapter = ((e04) k()).r.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.releaseChangedCallback();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ((ej4) this.o.getValue()).f(false);
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).g("main_scene", "library_play_history");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((ej4) this.o.getValue()).f(true);
        c cVar = lt8.a;
        this.f2101h = cVar.a;
        com.newleaf.app.android.victor.base.mvvm.a.f(l(), "main_scene", "library_play_history", this.f2101h, null, true, null, null, 104);
        cVar.s1("library_play_history");
        LiveEventBus.get(EventBusConfigKt.EVENT_IS_CAN_EDIT).post(Boolean.valueOf(!((com.newleaf.app.android.victor.library.viewmodel.a) l()).g.isEmpty()));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final Class p() {
        return com.newleaf.app.android.victor.library.viewmodel.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMFragment
    public final void u() {
        final int i2 = 2;
        final int i3 = 4;
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).b.observe(this, new va3(4, new aj4(this, i2)));
        final int i4 = 5;
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).m.observe(this, new va3(4, new aj4(this, i4)));
        final int i5 = 6;
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i6 = i5;
                int i7 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i6) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i7));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).j.observe(this, new va3(4, new aj4(this, i5)));
        final int i6 = 0;
        LiveEventBus.get("book_offline", String.class).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i7 = i6;
                int i8 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i7) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i8));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        final int i7 = 1;
        LiveEventBus.get(EventBusConfigKt.EVENT_HISTORY_REFRESH_SYNC_DATA).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i8 = i7;
                int i9 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i8) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i9));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_BOOK_COLLECT_DATA_SYNC).observe(this, new a(this, i6));
        LiveEventBus.get(EventBusConfigKt.EVENT_DELETE_HISTORY_SUCCESS, Boolean.TYPE).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i8 = i2;
                int i9 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i8) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i9));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2116h.observe(this, new va3(4, new aj4(this, i7)));
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).c.observe(this, new va3(4, new b73(20)));
        final int i8 = 3;
        LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_APP_RATE_DIALOG, String.class).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i9 = i8;
                int i10 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i9) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i10));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        LiveEventBus.get(EventBusConfigKt.EVENT_EXIT_PLAYER).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i9 = i3;
                int i10 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i9) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i10));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).k.observe(this, new va3(4, new aj4(this, i8)));
        LiveEventBus.get(EventBusConfigKt.EVENT_HOME_REWARD_FLOATING_CLICK).observe(this, new jc7(this) { // from class: bj4
            public final /* synthetic */ HistoryNewFragment b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i9 = i4;
                int i10 = 3;
                HistoryNewFragment historyNewFragment = this.b;
                switch (i9) {
                    case 0:
                        ((a) historyNewFragment.l()).j((String) obj);
                        break;
                    case 1:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED && (obj instanceof List)) {
                            Collection collection = (Collection) obj;
                            if (!collection.isEmpty()) {
                                ((a) historyNewFragment.l()).g.setNewData(collection);
                            }
                            break;
                        }
                        break;
                    case 2:
                        if (historyNewFragment.isAdded() && historyNewFragment.getLifecycle().b() != Lifecycle$State.RESUMED) {
                            a.m((a) historyNewFragment.l(), false, 3);
                            break;
                        }
                        break;
                    case 3:
                        String str = (String) obj;
                        if (historyNewFragment.getContext() != null) {
                            try {
                                yt9 yt9Var = historyNewFragment.j;
                                if (yt9Var != null) {
                                    yt9Var.h(null);
                                }
                                historyNewFragment.j = ki1.C(b.a(historyNewFragment), null, null, new HistoryNewFragment$observe$lambda$10$0$$inlined$withOnResumed$1(historyNewFragment, null, historyNewFragment, str), 3);
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        break;
                    case 4:
                        FragmentActivity activity = historyNewFragment.getActivity();
                        if (activity != null) {
                            abc.I(activity);
                        }
                        com.newleaf.app.android.victor.common.a.a(b.a(historyNewFragment), 200L, new cj4(historyNewFragment, i10));
                        break;
                    case 5:
                        DeleteHistoryView deleteHistoryView = historyNewFragment.g;
                        if (deleteHistoryView != null && goa.k(deleteHistoryView)) {
                            historyNewFragment.x();
                            DeleteHistoryView deleteHistoryView2 = historyNewFragment.g;
                            if (deleteHistoryView2 != null) {
                                deleteHistoryView2.r();
                            }
                            break;
                        }
                        break;
                    default:
                        a.m((a) historyNewFragment.l(), true, 2);
                        break;
                }
            }
        });
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).l.observe(this, new va3(4, new aj4(this, i3)));
    }

    public final void w() {
        int i2 = (z69.i() - ((z69.a(16.0f) * 2) + (z69.a(5.0f) * (this.k - 1)))) / this.k;
        this.l = i2;
        this.m = (i2 * 148) / 111;
    }

    public final void x() {
        Observable<Object> observable = LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE);
        Boolean bool = Boolean.FALSE;
        observable.post(bool);
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2117i.clear();
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).f2116h.setValue(bool);
        View view = ((e04) k()).t;
        view.getClass();
        view.setVisibility(8);
        ((com.newleaf.app.android.victor.library.viewmodel.a) l()).n(new cj4(this, 2));
    }
}
