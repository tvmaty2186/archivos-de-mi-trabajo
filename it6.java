package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.activity.HistoryViewAllActivity;
import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.library.viewmodel.d;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.profile.setting.privacy.PrivacySettingsDetailActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.DeleteLibraryView2;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class it6 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MyListFragment b;

    public /* synthetic */ it6(MyListFragment myListFragment, int i2) {
        this.a = i2;
        this.b = myListFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        DeleteLibraryView2 deleteLibraryView2;
        RecyclerView recyclerView;
        int i2 = this.a;
        MyListFragment myListFragment = this.b;
        switch (i2) {
            case 0:
                return new ut6(myListFragment);
            case 1:
                return new qt6(myListFragment);
            case 2:
                ((d) myListFragment.l()).n(true);
                return Unit.a;
            case 3:
                ((d) myListFragment.l()).n(true);
                return Unit.a;
            case 4:
                c cVar = lt8.a;
                c.m0(28, cVar, null, "vip_entry_click", "library_main", null, null);
                FragmentActivity activity = myListFragment.getActivity();
                if (activity != null) {
                    ql4.E(activity, "library_main", null, null, null, null, 112, null, null, 0, null, 4028);
                }
                cVar.j1("appEntry_click", "library_main", null);
                return Unit.a;
            case 5:
                int[] iArr = new int[2];
                ((x04) myListFragment.k()).r.getLocationInWindow(iArr);
                int i3 = iArr[1];
                if (i3 >= 0) {
                    FragmentActivity activity2 = myListFragment.getActivity();
                    if (activity2 != null) {
                        v layoutManager = ((x04) myListFragment.k()).A.getLayoutManager();
                        layoutManager.getClass();
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                        try {
                            int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
                            View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                            int top = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
                            MyListEditView myListEditView = ((x04) myListFragment.k()).K;
                            myListEditView.getClass();
                            try {
                                ibb ibbVar = myListEditView.s;
                                v layoutManager2 = (ibbVar == null || (recyclerView = ibbVar.q) == null) ? null : recyclerView.getLayoutManager();
                                GridLayoutManager gridLayoutManager2 = layoutManager2 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager2 : null;
                                if (gridLayoutManager2 != null) {
                                    gridLayoutManager2.scrollToPositionWithOffset(iFindFirstVisibleItemPosition, top);
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        MyListEditView myListEditView2 = ((x04) myListFragment.k()).K;
                        MaxHeightRecyclerView maxHeightRecyclerView = ((x04) myListFragment.k()).A;
                        myListEditView2.getClass();
                        float y = i3 - myListEditView2.getY();
                        myListEditView2.downAnimateOffset = y;
                        myListEditView2.setTranslationY(y);
                        myListEditView2.setVisibility(0);
                        if (myListEditView2.s == null) {
                            w7b w7bVarC = z02.c(LayoutInflater.from(myListEditView2.getContext()), R.layout.view_my_list_layout, myListEditView2, true);
                            w7bVarC.getClass();
                            myListEditView2.s = (ibb) w7bVarC;
                        }
                        if (myListEditView2.w == null) {
                            try {
                                deleteLibraryView2 = (DeleteLibraryView2) activity2.getWindow().findViewById(R.id.delete_library_view_id);
                            } catch (Exception e3) {
                                e3.printStackTrace();
                                deleteLibraryView2 = null;
                            }
                            if (deleteLibraryView2 == null) {
                                deleteLibraryView2 = new DeleteLibraryView2(activity2, null);
                                deleteLibraryView2.setId(R.id.delete_library_view_id);
                                activity2.getWindow().addContentView(deleteLibraryView2, new ViewGroup.LayoutParams(-1, -1));
                            }
                            myListEditView2.w = deleteLibraryView2;
                            deleteLibraryView2.setOnDeleteListen(new du4(myListEditView2));
                        }
                        DeleteLibraryView2 deleteLibraryView3 = myListEditView2.w;
                        if (deleteLibraryView3 != null) {
                            LiveEventBus.get(EventBusConfigKt.EVENT_IS_EDIT_STYLE).post(Boolean.TRUE);
                            deleteLibraryView3.s();
                        }
                        if (y > 0.0f) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = myListEditView2.animate();
                            viewPropertyAnimatorAnimate2.translationY(0.0f);
                            viewPropertyAnimatorAnimate2.setDuration(400L);
                            viewPropertyAnimatorAnimate2.start();
                            if (maxHeightRecyclerView != null && (viewPropertyAnimatorAnimate = maxHeightRecyclerView.animate()) != null) {
                                viewPropertyAnimatorAnimate.alpha(0.0f);
                                viewPropertyAnimatorAnimate.setDuration(400L);
                                viewPropertyAnimatorAnimate.setListener(new l13(4, viewPropertyAnimatorAnimate, maxHeightRecyclerView));
                                viewPropertyAnimatorAnimate.start();
                            }
                        }
                    }
                    break;
                } else {
                    MyListEditView myListEditView3 = ((x04) myListFragment.k()).K;
                    myListEditView3.getClass();
                    myListEditView3.setVisibility(0);
                }
                c.m0(12, lt8.a, null, "edit_click", "library_main", null, "saved");
                return Unit.a;
            case 6:
                FragmentActivity activity3 = myListFragment.getActivity();
                if (activity3 != null) {
                    c.m0(28, lt8.a, null, "history_turn_on", "library_main", null, null);
                    int i4 = PrivacySettingsDetailActivity.F;
                    bxb.H(activity3);
                }
                return Unit.a;
            case 7:
                Context context = myListFragment.getContext();
                if (context != null) {
                    int i5 = HistoryViewAllActivity.F;
                    ju1.F(context, "library_main");
                }
                return Unit.a;
            default:
                Context context2 = myListFragment.getContext();
                if (context2 != null) {
                    int i6 = HistoryViewAllActivity.F;
                    ju1.F(context2, "library_main");
                }
                return Unit.a;
        }
    }
}
