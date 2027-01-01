package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import io.bidmachine.util.viewabilitytracker.a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zr1 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zr1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view;
        i47 i47Var;
        i47 i47VarA;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((CoordinatorLayout) obj).u(0);
                return true;
            case 1:
                p84 p84Var = (p84) obj;
                p84Var.postInvalidateOnAnimation();
                ViewGroup viewGroup = p84Var.a;
                if (viewGroup != null && (view = p84Var.b) != null) {
                    viewGroup.endViewTransition(view);
                    p84Var.a.postInvalidateOnAnimation();
                    p84Var.a = null;
                    p84Var.b = null;
                }
                return true;
            case 2:
                NewPlayerPanelView newPlayerPanelView = (NewPlayerPanelView) obj;
                xbb xbbVar = newPlayerPanelView.w;
                if (!NewPlayerPanelView.h(newPlayerPanelView) && (i47Var = newPlayerPanelView.o) != null) {
                    List list = i47Var.a;
                    List list2 = i47Var.b;
                    int size = 2;
                    if (!list2.isEmpty()) {
                        Context context = newPlayerPanelView.getContext();
                        Activity activity = context instanceof Activity ? (Activity) context : null;
                        if (activity != null && u8b.m(activity)) {
                            size = list2.size();
                        } else if (list2.size() % 2 != 0) {
                            size = 1;
                        }
                        i47VarA = i47.a(i47Var, null, CollectionsKt.K(size, list2), 1);
                    } else if (!list.isEmpty()) {
                        Context context2 = newPlayerPanelView.getContext();
                        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
                        i47VarA = i47.a(i47Var, CollectionsKt.K(1 ^ ((activity2 == null || !u8b.m(activity2)) ? 0 : 1), list), null, 2);
                    }
                    newPlayerPanelView.o = i47VarA;
                    q adapter = xbbVar.u.getAdapter();
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
                    if (observableListMultiTypeAdapter != null) {
                        observableListMultiTypeAdapter.setItems(newPlayerPanelView.i());
                        observableListMultiTypeAdapter.notifyDataSetChanged();
                    }
                    xbbVar.y.requestLayout();
                    return false;
                }
                newPlayerPanelView.l();
                xbbVar.u.setVisibility(0);
                if (!newPlayerPanelView.r) {
                    newPlayerPanelView.r = true;
                    newPlayerPanelView.x();
                    newPlayerPanelView.w("show", null);
                }
                return true;
            default:
                a aVar = (a) obj;
                if (aVar.g.compareAndSet(false, true)) {
                    WeakReference weakReference = aVar.f3277i;
                    View view2 = weakReference != null ? (View) weakReference.get() : null;
                    if (view2 == null) {
                        aVar.b();
                    } else {
                        Iterator it = aVar.f3276h.iterator();
                        while (it.hasNext()) {
                            ((io.bidmachine.util.viewabilitytracker.checker.a) it.next()).d(view2);
                        }
                    }
                }
                return true;
        }
    }
}
