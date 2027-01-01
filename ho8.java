package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.player.view.PlayerExitRecommendLayoutManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ho8 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jo8 b;

    public /* synthetic */ ho8(jo8 jo8Var, int i2) {
        this.a = i2;
        this.b = jo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindSnapView;
        int i2 = this.a;
        jo8 jo8Var = this.b;
        switch (i2) {
            case 0:
                RecyclerView recyclerView = jo8Var.b;
                int childCount = recyclerView.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = recyclerView.getChildAt(i3);
                    if (childAt != null) {
                        childAt.setAlpha(0.3f);
                    }
                }
                PlayerExitRecommendLayoutManager playerExitRecommendLayoutManager = jo8Var.q;
                if (playerExitRecommendLayoutManager != null && (viewFindSnapView = playerExitRecommendLayoutManager.A.findSnapView(playerExitRecommendLayoutManager)) != null) {
                    viewFindSnapView.setAlpha(1.0f);
                    break;
                }
                break;
            default:
                jo8.b(jo8Var);
                jo8Var.g = 0;
                break;
        }
    }
}
