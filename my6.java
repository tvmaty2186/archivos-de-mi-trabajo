package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class my6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ qy6 b;
    public final /* synthetic */ uk2 c;

    public /* synthetic */ my6(qy6 qy6Var, uk2 uk2Var, int i2) {
        this.a = i2;
        this.b = qy6Var;
        this.c = uk2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double d;
        double d2;
        int i2 = this.a;
        uk2 uk2Var = this.c;
        qy6 qy6Var = this.b;
        switch (i2) {
            case 0:
                int iH = z69.h();
                Context context = qy6Var.d;
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null || !u8b.n(activity)) {
                    d = iH;
                    d2 = 0.8d;
                } else {
                    d = iH;
                    d2 = 0.9d;
                }
                int i3 = (int) (d * d2);
                TextView textView = uk2Var.v;
                MaxHeightRecyclerView maxHeightRecyclerView = uk2Var.t;
                maxHeightRecyclerView.setMaxHeight(Math.max(0, (int) (((i3 - (goa.g(32.0f) + textView.getHeight())) - goa.g(16.0f)) - (goa.g(20.0f) + (goa.g(23.0f) + uk2Var.u.getHeight())))));
                maxHeightRecyclerView.requestLayout();
                break;
            default:
                qy6Var.s();
                ConstraintLayout constraintLayout = uk2Var.q;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                break;
        }
    }
}
