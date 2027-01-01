package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class dt5 extends uo9 {
    public n a;
    public m b;

    public final int a(v vVar, sh7 sh7Var, int i2, int i3) {
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i2, i3);
        int childCount = vVar.getChildCount();
        float f = 1.0f;
        if (childCount != 0) {
            View view = null;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = vVar.getChildAt(i6);
                int position = vVar.getPosition(childAt);
                if (position != -1) {
                    if (position < i5) {
                        view = childAt;
                        i5 = position;
                    }
                    if (position > i4) {
                        view2 = childAt;
                        i4 = position;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(sh7Var.b(view), sh7Var.b(view2)) - Math.min(sh7Var.e(view), sh7Var.e(view2));
                if (iMax != 0) {
                    f = (iMax * 1.0f) / ((i4 - i5) + 1);
                }
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        return Math.round((Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1]) ? iArrCalculateScrollDistance[0] : iArrCalculateScrollDistance[1]) / f);
    }

    @Override // defpackage.uo9
    public int[] calculateDistanceToFinalSnap(v vVar, View view) {
        int[] iArr = new int[2];
        if (vVar.canScrollHorizontally()) {
            m mVar = this.b;
            if (mVar == null || mVar.a != vVar) {
                this.b = new m(vVar);
            }
            m mVar2 = this.b;
            iArr[0] = ((mVar2.c(view) / 2) + mVar2.e(view)) - ((mVar2.l() / 2) + mVar2.k());
        } else {
            iArr[0] = 0;
        }
        if (!vVar.canScrollVertically()) {
            iArr[1] = 0;
            return iArr;
        }
        n nVar = this.a;
        if (nVar == null || nVar.a != vVar) {
            this.a = new n(vVar);
        }
        n nVar2 = this.a;
        iArr[1] = ((nVar2.c(view) / 2) + nVar2.e(view)) - ((nVar2.l() / 2) + nVar2.k());
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uo9
    public final int findTargetSnapPosition(v vVar, int i2, int i3) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i4;
        PointF pointFComputeScrollVectorForPosition;
        int iA;
        int iA2;
        if ((vVar instanceof vp8) && (itemCount = vVar.getItemCount()) != 0 && (viewFindSnapView = findSnapView(vVar)) != null && (position = vVar.getPosition(viewFindSnapView)) != -1 && (pointFComputeScrollVectorForPosition = ((vp8) vVar).computeScrollVectorForPosition((i4 = itemCount - 1))) != null) {
            if (vVar.canScrollHorizontally()) {
                m mVar = this.b;
                if (mVar == null || mVar.a != vVar) {
                    this.b = new m(vVar);
                }
                iA = a(vVar, this.b, i2, 0);
                if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                    iA = -iA;
                }
            } else {
                iA = 0;
            }
            if (vVar.canScrollVertically()) {
                n nVar = this.a;
                if (nVar == null || nVar.a != vVar) {
                    this.a = new n(vVar);
                }
                iA2 = a(vVar, this.a, 0, i3);
                if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                    iA2 = -iA2;
                }
            } else {
                iA2 = 0;
            }
            if (vVar.canScrollVertically()) {
                iA = iA2;
            }
            if (iA != 0) {
                int i5 = position + iA;
                int i6 = i5 >= 0 ? i5 : 0;
                return i6 >= itemCount ? i4 : i6;
            }
        }
        return -1;
    }
}
