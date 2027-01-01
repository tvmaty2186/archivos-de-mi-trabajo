package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.google.android.material.tabs.b;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.library.bean.NewMyListTabInfo;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.e;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListDeleteView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e37 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewMyListFragment b;

    public /* synthetic */ e37(NewMyListFragment newMyListFragment, int i2) {
        this.a = i2;
        this.b = newMyListFragment;
    }

    /* JADX WARN: Code duplicated, block: B:254:0x0456  */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ct6 ct6VarM;
        String str;
        RecyclerView recyclerView;
        View view;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        View view2;
        int i2;
        View viewFindViewByPosition;
        View view3;
        AppCompatTextView appCompatTextView;
        CharSequence text;
        int i3 = this.a;
        String tabKey = null;
        NewMyListFragment newMyListFragment = this.b;
        switch (i3) {
            case 0:
                return new h37(newMyListFragment);
            case 1:
                if (!newMyListFragment.isAdded() || newMyListFragment.getView() == null) {
                    return Unit.a;
                }
                yi0 yi0Var = newMyListFragment.j;
                if (yi0Var != null) {
                    NewMyListTabInfo newMyListTabInfo = (NewMyListTabInfo) CollectionsKt.R(((a14) newMyListFragment.k()).x.getCurrentItem(), (ArrayList) yi0Var.s);
                    tabKey = newMyListTabInfo != null ? newMyListTabInfo.getTabKey() : null;
                    if (tabKey != null) {
                        ((e) newMyListFragment.l()).o(true);
                        int iHashCode = tabKey.hashCode();
                        if (iHashCode != 49586) {
                            if (iHashCode != 50547) {
                                ct6VarM = newMyListFragment.z().m(tabKey);
                                if (ct6VarM != null || !ct6VarM.e) {
                                    newMyListFragment.z().k(tabKey, true);
                                }
                            } else {
                                ct6VarM = newMyListFragment.z().m(tabKey);
                                if (ct6VarM != null) {
                                    newMyListFragment.z().k(tabKey, true);
                                } else {
                                    newMyListFragment.z().k(tabKey, true);
                                }
                            }
                        } else if (tabKey.equals("200")) {
                            ((e) newMyListFragment.l()).q(true);
                        }
                        return Unit.a;
                    }
                }
                return Unit.a;
            case 2:
                c cVar = lt8.a;
                c.m0(28, cVar, null, "vip_entry_click", "library_main", null, null);
                FragmentActivity activity = newMyListFragment.getActivity();
                if (activity != null) {
                    ql4.E(activity, "library_main", null, null, null, null, 112, null, null, 0, null, 4028);
                }
                cVar.j1("appEntry_click", "library_main", null);
                return Unit.a;
            case 3:
                RecyclerView recyclerViewA = newMyListFragment.A();
                if (recyclerViewA == null) {
                    return Unit.a;
                }
                c cVar2 = lt8.a;
                String str2 = newMyListFragment.k;
                int iHashCode2 = str2.hashCode();
                if (iHashCode2 != 49586) {
                    if (iHashCode2 != 50547) {
                        if (iHashCode2 == 51508 && str2.equals("400")) {
                            str = "reserved";
                        } else {
                            str = "saved";
                        }
                    } else if (str2.equals("300")) {
                        str = "catch_up";
                    } else {
                        str = "saved";
                    }
                } else if (str2.equals("200")) {
                    str = "watchlist";
                } else {
                    str = "saved";
                }
                c.m0(12, cVar2, null, "edit_click", "library_main", null, str);
                int[] iArr = new int[2];
                ((a14) newMyListFragment.k()).r.getLocationInWindow(iArr);
                if (NewMyListFragment.C(newMyListFragment.k)) {
                    v layoutManager = recyclerViewA.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    if (linearLayoutManager != null) {
                        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition < 0) {
                            iFindFirstVisibleItemPosition = 0;
                        }
                        i2 = iFindFirstVisibleItemPosition;
                    } else {
                        i2 = 0;
                    }
                    b bVarH = ((a14) newMyListFragment.k()).E.h(((a14) newMyListFragment.k()).x.getCurrentItem());
                    if (bVarH != null && (view3 = bVarH.f) != null && (appCompatTextView = (AppCompatTextView) view3.findViewById(R.id.tv_tab)) != null && (text = appCompatTextView.getText()) != null) {
                        tabKey = text.toString();
                    }
                    if (tabKey == null) {
                        tabKey = "";
                    }
                    String str3 = tabKey;
                    FragmentActivity activity2 = newMyListFragment.getActivity();
                    if (activity2 != null) {
                        MyListBooksEditView myListBooksEditView = ((a14) newMyListFragment.k()).K;
                        ds5 viewLifecycleOwner = newMyListFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        com.newleaf.app.android.victor.library.viewmodel.c cVarZ = newMyListFragment.z();
                        String str4 = newMyListFragment.k;
                        int top = (linearLayoutManager == null || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(i2)) == null) ? 0 : viewFindViewByPosition.getTop();
                        boolean z = newMyListFragment.f2110h;
                        int i4 = (z || (!z && xxa.a.Y())) ? 104 : 48;
                        int i5 = iArr[1];
                        myListBooksEditView.t(activity2, viewLifecycleOwner, cVarZ, str4, str3, i2, top, i4, recyclerViewA, i5 < 0 ? 0 : i5);
                    }
                    return Unit.a;
                }
                int i6 = iArr[1];
                if (!Intrinsics.b(newMyListFragment.k, "200")) {
                    v layoutManager2 = recyclerViewA.getLayoutManager();
                    GridLayoutManager gridLayoutManager = layoutManager2 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager2 : null;
                    if (gridLayoutManager != null) {
                        try {
                            int iFindFirstVisibleItemPosition2 = gridLayoutManager.findFirstVisibleItemPosition();
                            View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition2);
                            int top2 = viewFindViewByPosition2 != null ? viewFindViewByPosition2.getTop() : 0;
                            NewMyListEditView newMyListEditView = ((a14) newMyListFragment.k()).L;
                            newMyListEditView.getClass();
                            try {
                                tbb tbbVar = newMyListEditView.s;
                                v layoutManager3 = (tbbVar == null || (recyclerView3 = tbbVar.q) == null) ? null : recyclerView3.getLayoutManager();
                                GridLayoutManager gridLayoutManager2 = layoutManager3 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager3 : null;
                                if (gridLayoutManager2 != null) {
                                    gridLayoutManager2.scrollToPositionWithOffset(iFindFirstVisibleItemPosition2, top2);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    FragmentActivity activity3 = newMyListFragment.getActivity();
                    if (activity3 != null) {
                        NewMyListEditView newMyListEditView2 = ((a14) newMyListFragment.k()).L;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        newMyListEditView2.getClass();
                        float y = i6 - newMyListEditView2.getY();
                        newMyListEditView2.downAnimateOffset = y;
                        newMyListEditView2.setTranslationY(y);
                        tbb tbbVar2 = newMyListEditView2.s;
                        if (tbbVar2 != null && (view2 = tbbVar2.t) != null) {
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            if (layoutParams == null) {
                                j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return null;
                            }
                            layoutParams.height = 0;
                            view2.setLayoutParams(layoutParams);
                        }
                        tbb tbbVar3 = newMyListEditView2.s;
                        if (tbbVar3 != null && (recyclerView4 = tbbVar3.q) != null) {
                            ViewGroup.LayoutParams layoutParams2 = recyclerView4.getLayoutParams();
                            if (layoutParams2 == null) {
                                j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                return null;
                            }
                            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = z69.a(12.0f);
                            recyclerView4.setLayoutParams(layoutParams3);
                        }
                        newMyListEditView2.setVisibility(0);
                        if (newMyListEditView2.s == null) {
                            w7b w7bVarC = z02.c(LayoutInflater.from(newMyListEditView2.getContext()), R.layout.view_new_my_list_layout, newMyListEditView2, true);
                            w7bVarC.getClass();
                            newMyListEditView2.s = (tbb) w7bVarC;
                        }
                        if (newMyListEditView2.w == null) {
                            NewMyListDeleteView newMyListDeleteView = (NewMyListDeleteView) activity3.getWindow().findViewById(R.id.new_my_list_delete_view_id);
                            if (newMyListDeleteView == null) {
                                newMyListDeleteView = new NewMyListDeleteView(activity3, null);
                                newMyListDeleteView.setId(R.id.new_my_list_delete_view_id);
                                activity3.getWindow().addContentView(newMyListDeleteView, new ViewGroup.LayoutParams(-1, -1));
                            }
                            newMyListEditView2.w = newMyListDeleteView;
                        }
                        e eVar = newMyListEditView2.viewModel;
                        if (eVar != null) {
                            eVar.z = false;
                        }
                        NewMyListDeleteView newMyListDeleteView2 = newMyListEditView2.w;
                        if (newMyListDeleteView2 != null) {
                            newMyListDeleteView2.setOnActionListener(new fo4(newMyListEditView2));
                        }
                        newMyListEditView2.s();
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.TRUE);
                        NewMyListDeleteView newMyListDeleteView3 = newMyListEditView2.w;
                        if (newMyListDeleteView3 != null) {
                            newMyListDeleteView3.setVisibility(0);
                        }
                        if (y > 0.0f) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = newMyListEditView2.animate();
                            viewPropertyAnimatorAnimate.translationY(0.0f);
                            viewPropertyAnimatorAnimate.setDuration(400L);
                            viewPropertyAnimatorAnimate.start();
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = recyclerViewA.animate();
                            if (viewPropertyAnimatorAnimate2 != null) {
                                viewPropertyAnimatorAnimate2.alpha(0.0f);
                                viewPropertyAnimatorAnimate2.setDuration(400L);
                                viewPropertyAnimatorAnimate2.setListener(new z27(viewPropertyAnimatorAnimate2, recyclerViewA, 0));
                                viewPropertyAnimatorAnimate2.start();
                            }
                        }
                    }
                    break;
                } else {
                    v layoutManager4 = recyclerViewA.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager4 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager4 : null;
                    if (linearLayoutManager2 != null) {
                        int iFindFirstVisibleItemPosition3 = linearLayoutManager2.findFirstVisibleItemPosition();
                        if (iFindFirstVisibleItemPosition3 < 0) {
                            iFindFirstVisibleItemPosition3 = 0;
                        }
                        View viewFindViewByPosition3 = linearLayoutManager2.findViewByPosition(iFindFirstVisibleItemPosition3);
                        NewMyListWatchListEditView newMyListWatchListEditView = ((a14) newMyListFragment.k()).M;
                        int top3 = viewFindViewByPosition3 != null ? viewFindViewByPosition3.getTop() : 0;
                        ubb ubbVar = newMyListWatchListEditView.s;
                        v layoutManager5 = (ubbVar == null || (recyclerView2 = ubbVar.q) == null) ? null : recyclerView2.getLayoutManager();
                        LinearLayoutManager linearLayoutManager3 = layoutManager5 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager5 : null;
                        if (linearLayoutManager3 != null) {
                            linearLayoutManager3.scrollToPositionWithOffset(iFindFirstVisibleItemPosition3, top3);
                        }
                    }
                    FragmentActivity activity4 = newMyListFragment.getActivity();
                    if (activity4 != null) {
                        NewMyListWatchListEditView newMyListWatchListEditView2 = ((a14) newMyListFragment.k()).M;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        newMyListWatchListEditView2.getClass();
                        float y2 = i6 - newMyListWatchListEditView2.getY();
                        newMyListWatchListEditView2.y = y2;
                        newMyListWatchListEditView2.setTranslationY(y2);
                        ubb ubbVar2 = newMyListWatchListEditView2.s;
                        if (ubbVar2 != null && (view = ubbVar2.t) != null) {
                            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                            if (layoutParams4 == null) {
                                j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                return null;
                            }
                            layoutParams4.height = 0;
                            view.setLayoutParams(layoutParams4);
                        }
                        ubb ubbVar3 = newMyListWatchListEditView2.s;
                        if (ubbVar3 != null && (recyclerView = ubbVar3.q) != null) {
                            ViewGroup.LayoutParams layoutParams5 = recyclerView.getLayoutParams();
                            if (layoutParams5 == null) {
                                j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                return null;
                            }
                            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                            ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = goa.e(12.0f);
                            recyclerView.setLayoutParams(layoutParams6);
                        }
                        newMyListWatchListEditView2.setVisibility(0);
                        e eVar2 = newMyListWatchListEditView2.viewModel;
                        if (eVar2 != null) {
                            eVar2.A = false;
                        }
                        NewMyListDeleteView newMyListDeleteView4 = (NewMyListDeleteView) activity4.getWindow().findViewById(R.id.new_my_list_delete_view_id);
                        if (newMyListDeleteView4 == null) {
                            newMyListDeleteView4 = new NewMyListDeleteView(activity4, null);
                            newMyListDeleteView4.setId(R.id.new_my_list_delete_view_id);
                            activity4.getWindow().addContentView(newMyListDeleteView4, new ViewGroup.LayoutParams(-1, -1));
                        }
                        newMyListDeleteView4.setOnActionListener(new si5(newMyListWatchListEditView2, 9));
                        newMyListWatchListEditView2.t();
                        newMyListDeleteView4.setVisibility(0);
                        newMyListWatchListEditView2.u = newMyListDeleteView4;
                        LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.TRUE);
                        if (y2 > 0.0f) {
                            newMyListWatchListEditView2.animate().translationY(0.0f).setDuration(400L).start();
                            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = recyclerViewA.animate();
                            if (viewPropertyAnimatorAnimate3 != null) {
                                viewPropertyAnimatorAnimate3.alpha(0.0f);
                                viewPropertyAnimatorAnimate3.setDuration(400L);
                                viewPropertyAnimatorAnimate3.setListener(new z27(viewPropertyAnimatorAnimate3, recyclerViewA, 1));
                                viewPropertyAnimatorAnimate3.start();
                            }
                        }
                    }
                }
                return Unit.a;
            case 4:
                ((e) newMyListFragment.l()).n(false);
                return Unit.a;
            case 5:
                FragmentActivity activity5 = newMyListFragment.getActivity();
                if (activity5 != null) {
                    c.m0(28, lt8.a, null, "history_turn_on", "library_main", null, null);
                    int i7 = PrivacySettingsDetailActivity.F;
                    bxb.H(activity5);
                }
                return Unit.a;
            case 6:
                Context context = newMyListFragment.getContext();
                if (context != null) {
                    int i8 = HistoryViewAllActivity.F;
                    ju1.F(context, "library_main");
                }
                return Unit.a;
            default:
                Context context2 = newMyListFragment.getContext();
                if (context2 != null) {
                    int i9 = HistoryViewAllActivity.F;
                    ju1.F(context2, "library_main");
                }
                return Unit.a;
        }
    }
}
