package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.a0;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class hj7 extends uo9 {
    public n a;
    public m b;

    public static int a(View view, sh7 sh7Var) {
        return ((sh7Var.c(view) / 2) + sh7Var.e(view)) - ((sh7Var.l() / 2) + sh7Var.k());
    }

    public static View b(v vVar, sh7 sh7Var) {
        int childCount = vVar.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iL = (sh7Var.l() / 2) + sh7Var.k();
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = vVar.getChildAt(i3);
            int iAbs = Math.abs(((sh7Var.c(childAt) / 2) + sh7Var.e(childAt)) - iL);
            if (iAbs < i2) {
                view = childAt;
                i2 = iAbs;
            }
        }
        return view;
    }

    public final sh7 c(v vVar) {
        m mVar = this.b;
        if (mVar == null || mVar.a != vVar) {
            this.b = new m(vVar);
        }
        return this.b;
    }

    @Override // defpackage.uo9
    public int[] calculateDistanceToFinalSnap(v vVar, View view) {
        int[] iArr = new int[2];
        if (vVar.canScrollHorizontally()) {
            iArr[0] = a(view, c(vVar));
        } else {
            iArr[0] = 0;
        }
        if (vVar.canScrollVertically()) {
            iArr[1] = a(view, d(vVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // defpackage.uo9
    public final a0 createScroller(v vVar) {
        if (!(vVar instanceof vp8)) {
            return null;
        }
        return new gj7(0, this.mRecyclerView.getContext(), this);
    }

    public final sh7 d(v vVar) {
        n nVar = this.a;
        if (nVar == null || nVar.a != vVar) {
            this.a = new n(vVar);
        }
        return this.a;
    }

    @Override // defpackage.uo9
    public View findSnapView(v vVar) {
        if (vVar.canScrollVertically()) {
            return b(vVar, d(vVar));
        }
        if (vVar.canScrollHorizontally()) {
            return b(vVar, c(vVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uo9
    public int findTargetSnapPosition(v vVar, int i2, int i3) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = vVar.getItemCount();
        if (itemCount != 0) {
            View view = null;
            sh7 sh7VarD = vVar.canScrollVertically() ? d(vVar) : vVar.canScrollHorizontally() ? c(vVar) : null;
            if (sh7VarD != null) {
                int childCount = vVar.getChildCount();
                boolean z = false;
                int i4 = Integer.MAX_VALUE;
                int i5 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = vVar.getChildAt(i6);
                    if (childAt != null) {
                        int iA = a(childAt, sh7VarD);
                        if (iA <= 0 && iA > i5) {
                            view2 = childAt;
                            i5 = iA;
                        }
                        if (iA >= 0 && iA < i4) {
                            view = childAt;
                            i4 = iA;
                        }
                    }
                }
                boolean z2 = !vVar.canScrollHorizontally() ? i3 <= 0 : i2 <= 0;
                if (z2 && view != null) {
                    return vVar.getPosition(view);
                }
                if (!z2 && view2 != null) {
                    return vVar.getPosition(view2);
                }
                if (z2) {
                    view = view2;
                }
                if (view != null) {
                    int position = vVar.getPosition(view);
                    int itemCount2 = vVar.getItemCount();
                    if ((vVar instanceof vp8) && (pointFComputeScrollVectorForPosition = ((vp8) vVar).computeScrollVectorForPosition(itemCount2 - 1)) != null && (pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f)) {
                        z = true;
                    }
                    int i7 = position + (z == z2 ? -1 : 1);
                    if (i7 >= 0 && i7 < itemCount) {
                        return i7;
                    }
                }
            }
        }
        return -1;
    }
}
