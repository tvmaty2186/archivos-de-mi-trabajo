package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.player.bean.ButtonBean;
import com.newleaf.app.android.victor.player.bean.VipOuterDisplayInfo;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class tq4 extends s {
    public final /* synthetic */ int a;

    public /* synthetic */ tq4(int i2) {
        this.a = i2;
    }

    @Override // androidx.recyclerview.widget.s
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, wp8 wp8Var) {
        List<Object> items;
        int iE;
        List<Object> items2;
        int i2 = this.a;
        int iE2 = 0;
        objR = null;
        Object objR = null;
        rect.getClass();
        wp8Var.getClass();
        switch (i2) {
            case 0:
                q adapter = recyclerView.getAdapter();
                if ((adapter != null ? adapter.getItemCount() : 0) != 0) {
                    q adapter2 = recyclerView.getAdapter();
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter2 instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter2 : null;
                    if (observableListMultiTypeAdapter != null && (items = observableListMultiTypeAdapter.getItems()) != null) {
                        int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
                        Object objR2 = CollectionsKt.R(childLayoutPosition, items);
                        if (childLayoutPosition == 0) {
                            iE = 0;
                        } else if (objR2 instanceof ButtonBean) {
                            Context context = recyclerView.getContext();
                            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                            iE = (appCompatActivity == null || !u8b.m(appCompatActivity)) ? goa.e(24.0f) : goa.e(16.0f);
                        } else {
                            iE = goa.e(8.0f);
                        }
                        rect.set(0, iE, 0, 0);
                        break;
                    }
                }
                break;
            case 1:
                int childLayoutPosition2 = recyclerView.getChildLayoutPosition(view);
                q adapter3 = recyclerView.getAdapter();
                ObservableListMultiTypeAdapter observableListMultiTypeAdapter2 = adapter3 instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter3 : null;
                List<Object> items3 = observableListMultiTypeAdapter2 != null ? observableListMultiTypeAdapter2.getItems() : null;
                Object objR3 = items3 != null ? CollectionsKt.R(childLayoutPosition2, items3) : null;
                if (objR3 == null) {
                    super.getItemOffsets(rect, view, recyclerView, wp8Var);
                } else if (!(objR3 instanceof mj6)) {
                    rect.set(0, goa.e(8.0f), 0, 0);
                } else {
                    rect.set(0, goa.e(24.0f), 0, 0);
                }
                break;
            default:
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition > 0) {
                    q adapter4 = recyclerView.getAdapter();
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter3 = adapter4 instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter4 : null;
                    if (observableListMultiTypeAdapter3 != null && (items2 = observableListMultiTypeAdapter3.getItems()) != null) {
                        objR = CollectionsKt.R(childAdapterPosition, items2);
                    }
                    if (objR instanceof j47) {
                        iE2 = goa.e(12.0f);
                    } else if (objR instanceof g47) {
                        iE2 = goa.e(32.0f);
                    } else if ((objR instanceof ResumeSubscriptionModule) || (objR instanceof VipOuterDisplayInfo)) {
                        iE2 = goa.e(16.0f);
                    }
                    rect.top = iE2;
                    break;
                }
                break;
        }
    }
}
