package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.z;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class bv2 extends l {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ cv2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv2(RecyclerView recyclerView, cv2 cv2Var, Context context) {
        super(context);
        this.a = recyclerView;
        this.b = cv2Var;
    }

    @Override // androidx.recyclerview.widget.l
    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        displayMetrics.getClass();
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.l
    public final int calculateTimeForScrolling(int i2) {
        return Math.min(300, super.calculateTimeForScrolling(i2));
    }

    @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.a0
    public final void onTargetFound(View view, wp8 wp8Var, z zVar) {
        view.getClass();
        wp8Var.getClass();
        zVar.getClass();
        v layoutManager = this.a.getLayoutManager();
        int[] iArrCalculateDistanceToFinalSnap = layoutManager != null ? this.b.calculateDistanceToFinalSnap(layoutManager, view) : new int[2];
        int i2 = iArrCalculateDistanceToFinalSnap[0];
        int i3 = iArrCalculateDistanceToFinalSnap[1];
        int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
        if (iCalculateTimeForDeceleration > 0) {
            zVar.b(i2, i3, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
        }
    }
}
