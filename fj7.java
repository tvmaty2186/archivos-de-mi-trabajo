package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.player.view.PagerLayoutManager;
import com.newleaf.app.android.victor.player.view.PagerLayoutWithCacheManager;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;
import com.newleaf.app.android.victor.player.view.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fj7 implements op8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fj7(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.op8
    public final void b(View view) {
        k5b k5bVarA;
        int i2 = this.a;
        Object obj = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                PagerLayoutManager pagerLayoutManager = (PagerLayoutManager) obj;
                int i3 = pagerLayoutManager.e;
                ee6 ee6Var = pagerLayoutManager.b;
                if (i3 < 0) {
                    if (ee6Var != null) {
                        ee6Var.e(view, pagerLayoutManager.getPosition(view), false);
                    }
                } else if (ee6Var != null) {
                    ee6Var.e(view, pagerLayoutManager.getPosition(view), true);
                }
                break;
            case 1:
                PagerLayoutWithCacheManager pagerLayoutWithCacheManager = (PagerLayoutWithCacheManager) obj;
                int i4 = pagerLayoutWithCacheManager.f2245h;
                df7 df7Var = pagerLayoutWithCacheManager.b;
                if (i4 < 0) {
                    if (df7Var != null) {
                        df7Var.e(view, pagerLayoutWithCacheManager.getPosition(view), false);
                    }
                } else if (df7Var != null) {
                    df7Var.e(view, pagerLayoutWithCacheManager.getPosition(view), true);
                }
                break;
            case 3:
                PlayerMultipleControlView2 playerMultipleControlView2 = (PlayerMultipleControlView2) obj;
                c0 childViewHolder = playerMultipleControlView2.getPlayerRecyclerView().getChildViewHolder(view);
                l5b l5bVar = childViewHolder instanceof l5b ? (l5b) childViewHolder : null;
                if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                    dz7 dz7Var = k5bVarA.l;
                    if (!playerMultipleControlView2.T()) {
                        View view2 = dz7Var.r.d;
                        view2.getClass();
                        view2.setVisibility(8);
                    } else {
                        h playerViewModel = playerMultipleControlView2.getPlayerViewModel();
                        Object value = playerMultipleControlView2.getPlayerViewModel().E1.getValue();
                        value.getClass();
                        k5bVarA.T(playerViewModel, true ^ ((Boolean) value).booleanValue(), false);
                        Object value2 = playerMultipleControlView2.getPlayerViewModel().E1.getValue();
                        value2.getClass();
                        dz7Var.q.setCheck(((Boolean) value2).booleanValue());
                        ImageView imageView = dz7Var.r.v;
                        imageView.getClass();
                        imageView.setVisibility(8);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.op8
    public final void d(View view) {
        ee6 ee6Var;
        df7 df7Var;
        Function1 function1;
        k5b k5bVarA;
        int i2 = this.a;
        int i3 = 0;
        Object obj = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                PagerLayoutManager pagerLayoutManager = (PagerLayoutManager) obj;
                if (pagerLayoutManager.b != null && pagerLayoutManager.getChildCount() == 1 && (ee6Var = pagerLayoutManager.b) != null) {
                    ee6Var.d();
                    break;
                }
                break;
            case 1:
                PagerLayoutWithCacheManager pagerLayoutWithCacheManager = (PagerLayoutWithCacheManager) obj;
                if (pagerLayoutWithCacheManager.b != null && pagerLayoutWithCacheManager.getChildCount() == 1 && (df7Var = pagerLayoutWithCacheManager.b) != null) {
                    df7Var.d();
                    break;
                }
                break;
            case 2:
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = (PlayerExitRecommendLayoutManager) obj;
                int childCount = playerExitRecommendLayoutManager.getChildCount();
                if ((childCount >= 3 || childCount >= playerExitRecommendLayoutManager.D) && !playerExitRecommendLayoutManager.E) {
                    playerExitRecommendLayoutManager.E = true;
                    view.post(new zo6(playerExitRecommendLayoutManager, 26));
                    View viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager);
                    if (viewFindSnapView != null && (function1 = playerExitRecommendLayoutManager.C) != null) {
                        function1.invoke(Integer.valueOf(playerExitRecommendLayoutManager.getPosition(viewFindSnapView)));
                        break;
                    }
                }
                break;
            case 3:
                PlayerMultipleControlView2 playerMultipleControlView2 = (PlayerMultipleControlView2) obj;
                c0 childViewHolder = playerMultipleControlView2.getPlayerRecyclerView().getChildViewHolder(view);
                l5b l5bVar = childViewHolder instanceof l5b ? (l5b) childViewHolder : null;
                if (l5bVar != null && (k5bVarA = l5bVar.a()) != null) {
                    dz7 dz7Var = k5bVarA.l;
                    if (!playerMultipleControlView2.T()) {
                        View view2 = dz7Var.r.d;
                        view2.getClass();
                        view2.setVisibility(8);
                    } else {
                        h playerViewModel = playerMultipleControlView2.getPlayerViewModel();
                        Object value = playerMultipleControlView2.getPlayerViewModel().E1.getValue();
                        value.getClass();
                        k5bVarA.T(playerViewModel, true ^ ((Boolean) value).booleanValue(), false);
                        Object value2 = playerMultipleControlView2.getPlayerViewModel().E1.getValue();
                        value2.getClass();
                        dz7Var.q.setCheck(((Boolean) value2).booleanValue());
                        ImageView imageView = dz7Var.r.v;
                        imageView.getClass();
                        imageView.setVisibility(8);
                    }
                    break;
                }
                break;
            default:
                view.setAlpha(0.3f);
                jo8 jo8Var = (jo8) obj;
                RecyclerView recyclerView = jo8Var.b;
                if (recyclerView.getScrollState() == 0) {
                    recyclerView.post(new ho8(jo8Var, i3));
                }
                break;
        }
    }
}
