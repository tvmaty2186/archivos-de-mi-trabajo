package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.transition.Transition;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListWatchListEditView;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatChildView;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import com.newleaf.app.android.victor.view.BezierOvalView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i5 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final Object b;

    public i5(View view) {
        this.a = 22;
        view.getClass();
        this.b = new WeakReference(view);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 2:
                animator.getClass();
                int i3 = BezierOvalView.f;
                ((BezierOvalView) obj).getClass();
                break;
            case 6:
                ((nf0) obj).d();
                break;
            case 8:
                super.onAnimationCancel(animator);
                animator.removeAllListeners();
                break;
            case 22:
                animator.getClass();
                View view = (View) ((WeakReference) obj).get();
                if (view != null) {
                    view.setLayerType(0, null);
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        RefreshState refreshState;
        RefreshState refreshState2;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.w = null;
                actionBarOverlayLayout.j = false;
                break;
            case 1:
                ln lnVar = (ln) obj;
                ArrayList arrayList = new ArrayList(lnVar.e);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((rg0) arrayList.get(i3)).a(lnVar);
                }
                break;
            case 2:
                animator.getClass();
                BezierOvalView bezierOvalView = (BezierOvalView) obj;
                int i4 = BezierOvalView.f;
                bezierOvalView.getClass();
                bezierOvalView.setVisibility(8);
                break;
            case 3:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) obj;
                bottomSheetBehavior.O(5);
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.U.get()).requestLayout();
                    break;
                }
                break;
            case 4:
                t23 t23Var = (t23) obj;
                t23Var.p();
                t23Var.r.start();
                break;
            case 5:
                ((ExpandableTransformationBehavior) obj).b = null;
                break;
            case 6:
                ((nf0) obj).e();
                break;
            case 7:
                ((HideBottomViewOnScrollBehavior) obj).f1005i = null;
                break;
            case 8:
                super.onAnimationEnd(animator);
                View view = ((xq4) obj).b;
                if (view != null) {
                    view.setClickable(view.getAlpha() != 0.0f);
                }
                break;
            case 9:
            default:
                super.onAnimationEnd(animator);
                break;
            case 10:
                s86 s86Var = (s86) obj;
                s86Var.b.setTranslationY(0.0f);
                s86Var.b(0.0f);
                break;
            case 11:
                animator.getClass();
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) obj;
                myListBooksEditView.A = null;
                myListBooksEditView.s();
                break;
            case 12:
                animator.getClass();
                int i5 = NewMyListWatchListEditView.z;
                ((NewMyListWatchListEditView) obj).r();
                break;
            case 13:
                animator.getClass();
                dn7 dn7Var = (dn7) obj;
                int i6 = dn7Var.q + 1;
                List listT = dn7Var.t();
                listT.getClass();
                dn7Var.q = i6 % listT.size();
                dn7Var.r();
                dn7Var.v();
                Handler handler = dn7Var.o;
                zo6 zo6Var = dn7Var.s;
                handler.removeCallbacks(zo6Var);
                handler.postDelayed(zo6Var, 2000L);
                break;
            case 14:
                animator.getClass();
                PlayStatisticsFloatChildView playStatisticsFloatChildView = (PlayStatisticsFloatChildView) obj;
                if (playStatisticsFloatChildView.j && playStatisticsFloatChildView.k) {
                    playStatisticsFloatChildView.k = false;
                    playStatisticsFloatChildView.f();
                    break;
                }
                break;
            case 15:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.p.get()).requestLayout();
                    break;
                }
                break;
            case 16:
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) obj;
                    smartRefreshLayout.I0 = null;
                    if (smartRefreshLayout.b != 0 || (refreshState = smartRefreshLayout.z0) == (refreshState2 = RefreshState.None) || refreshState.isOpening || refreshState.isDragging) {
                        RefreshState refreshState3 = smartRefreshLayout.z0;
                        if (refreshState3 != smartRefreshLayout.A0) {
                            smartRefreshLayout.setViceState(refreshState3);
                        }
                    } else {
                        smartRefreshLayout.y(refreshState2);
                    }
                }
                break;
            case 17:
                ho9 ho9Var = (ho9) ((sy0) obj).c;
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout2 = ho9Var.e;
                    smartRefreshLayout2.E0 = false;
                    if (ho9Var.c) {
                        smartRefreshLayout2.B(true);
                    }
                    SmartRefreshLayout smartRefreshLayout3 = ho9Var.e;
                    if (smartRefreshLayout3.z0 == RefreshState.LoadFinish) {
                        smartRefreshLayout3.y(RefreshState.None);
                    }
                }
                break;
            case 18:
                SmartRefreshLayout smartRefreshLayout4 = ((fo9) obj).b;
                if (animator == null || animator.getDuration() != 0) {
                    si5 si5Var = smartRefreshLayout4.y0;
                    smartRefreshLayout4.I0 = null;
                    if (smartRefreshLayout4.t0 != null) {
                        RefreshState refreshState4 = smartRefreshLayout4.z0;
                        RefreshState refreshState5 = RefreshState.ReleaseToRefresh;
                        if (refreshState4 != refreshState5) {
                            si5Var.F(refreshState5);
                        }
                        smartRefreshLayout4.setStateRefreshing(false);
                    } else {
                        si5Var.F(RefreshState.None);
                    }
                }
                break;
            case 19:
                ((Transition) obj).m();
                animator.removeListener(this);
                break;
            case 20:
                animator.getClass();
                UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) obj;
                if (ugcSelectedPanelView.z == animator) {
                    ugcSelectedPanelView.setTranslationY(0.0f);
                    ugcSelectedPanelView.u(0);
                    ugcSelectedPanelView.post(new iw9(14, ugcSelectedPanelView, animator));
                    break;
                }
                break;
            case 21:
                super.onAnimationEnd(animator);
                ((i0b) obj).g.c.setVisibility(8);
                break;
            case 22:
                animator.getClass();
                View view2 = (View) ((WeakReference) obj).get();
                if (view2 != null) {
                    view2.setLayerType(0, null);
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 9:
                super.onAnimationRepeat(animator);
                zs5 zs5Var = (zs5) this.b;
                zs5Var.f = (zs5Var.f + 1) % zs5Var.e.c.length;
                zs5Var.g = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                ln lnVar = (ln) obj;
                ArrayList arrayList = new ArrayList(lnVar.e);
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((rg0) arrayList.get(i3)).b(lnVar);
                }
                break;
            case 6:
                ((nf0) obj).f(animator);
                break;
            case 22:
                animator.getClass();
                View view = (View) ((WeakReference) obj).get();
                if (view != null) {
                    view.setLayerType(2, null);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ i5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
