package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.internal.a;
import androidx.compose.ui.platform.ComposeView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nk1 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(ComponentActivity componentActivity, a aVar) {
        int i2 = 0;
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        fbb fbbVar = null;
        Object[] objArr = 0;
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(null);
            composeView.setContent(aVar);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, objArr == true ? 1 : 0, 6, i2);
        composeView2.setParentCompositionContext(null);
        composeView2.setContent(aVar);
        View decorView = componentActivity.getWindow().getDecorView();
        if (xz8.D(decorView) == null) {
            decorView.setTag(com.newleaf.app.android.victor.R.id.view_tree_lifecycle_owner, componentActivity);
        }
        View view = decorView;
        while (view != null) {
            Object tag = view.getTag(com.newleaf.app.android.victor.R.id.view_tree_view_model_store_owner);
            fbb fbbVar2 = tag instanceof fbb ? (fbb) tag : null;
            if (fbbVar2 != null) {
                fbbVar = fbbVar2;
                break;
            } else {
                ViewParent viewParentQ = c94.q(view);
                view = viewParentQ instanceof View ? (View) viewParentQ : null;
            }
        }
        if (fbbVar == null) {
            decorView.setTag(com.newleaf.app.android.victor.R.id.view_tree_view_model_store_owner, componentActivity);
        }
        if (l8c.j(decorView) == null) {
            decorView.setTag(com.newleaf.app.android.victor.R.id.view_tree_saved_state_registry_owner, componentActivity);
        }
        componentActivity.setContentView(composeView2, a);
    }
}
