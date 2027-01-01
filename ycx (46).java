package com.bytedance.sdk.openadsdk.component.reward.view;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a0;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.z;
import defpackage.sh7;
import defpackage.uo9;
import defpackage.vp8;
import defpackage.wp8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends uo9 {
    private RecyclerView sya;
    private sh7 ycx;
    private sh7 zb;

    private int ycx(View view, @NonNull sh7 sh7Var) {
        int iE = sh7Var.e(view);
        return iE >= sh7Var.k() / 2 ? iE - sh7Var.k() : iE;
    }

    private sh7 zb(v vVar) {
        sh7 sh7Var = this.zb;
        if (sh7Var == null || sh7Var.a != vVar) {
            this.zb = new m(vVar);
        }
        return this.zb;
    }

    @Override // defpackage.uo9
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.sya = recyclerView;
        super.attachToRecyclerView(recyclerView);
    }

    @Override // defpackage.uo9
    @NonNull
    public int[] calculateDistanceToFinalSnap(@NonNull v vVar, @NonNull View view) {
        int[] iArr = {0, 0};
        if (vVar.canScrollHorizontally()) {
            iArr[0] = ycx(view, zb(vVar));
            return iArr;
        }
        if (vVar.canScrollVertically()) {
            iArr[1] = ycx(view, ycx(vVar));
        }
        return iArr;
    }

    @Override // defpackage.uo9
    @Nullable
    public a0 createScroller(@NonNull v vVar) {
        if (vVar instanceof vp8) {
            return new l(this.sya.getContext()) { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ycx.1
                @Override // androidx.recyclerview.widget.l
                public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 100.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.l
                public int calculateTimeForScrolling(int i2) {
                    return Math.min(100, super.calculateTimeForScrolling(i2));
                }

                @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.a0
                public void onTargetFound(View view, wp8 wp8Var, z zVar) {
                    ycx ycxVar = ycx.this;
                    int[] iArrCalculateDistanceToFinalSnap = ycxVar.calculateDistanceToFinalSnap(ycxVar.sya.getLayoutManager(), view);
                    int i2 = iArrCalculateDistanceToFinalSnap[0];
                    int i3 = iArrCalculateDistanceToFinalSnap[1];
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
                    if (iCalculateTimeForDeceleration > 0) {
                        zVar.b(i2, i3, this.mDecelerateInterpolator, iCalculateTimeForDeceleration);
                    }
                }
            };
        }
        return null;
    }

    @Override // defpackage.uo9
    @Nullable
    public View findSnapView(@NonNull v vVar) {
        int childCount = vVar.getChildCount();
        View view = null;
        if (childCount != 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) vVar;
            if (linearLayoutManager.findLastCompletelyVisibleItemPosition() != linearLayoutManager.getItemCount() - 1) {
                sh7 sh7VarYcx = ycx(vVar);
                int i2 = Integer.MAX_VALUE;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = linearLayoutManager.getChildAt(i3);
                    int iAbs = Math.abs(sh7VarYcx.e(childAt));
                    if (iAbs < i2) {
                        view = childAt;
                        i2 = iAbs;
                    }
                }
                return view;
            }
        }
        return null;
    }

    @Override // defpackage.uo9
    public int findTargetSnapPosition(v vVar, int i2, int i3) {
        View viewFindSnapView = findSnapView(vVar);
        int i4 = -1;
        if (viewFindSnapView == null) {
            return -1;
        }
        int position = vVar.getPosition(viewFindSnapView);
        if (vVar.canScrollVertically()) {
            i4 = i3 < 0 ? position - 1 : position + 1;
        }
        return Math.min(vVar.getItemCount() - 1, Math.max(i4, 0));
    }

    private sh7 ycx(v vVar) {
        sh7 sh7Var = this.ycx;
        if (sh7Var == null || sh7Var.a != vVar) {
            this.ycx = new n(vVar);
        }
        return this.ycx;
    }
}
