package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cv2 extends hj7 {
    public m c;
    public RecyclerView d;

    @Override // defpackage.uo9
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        if (recyclerView != null) {
            try {
                recyclerView.clearOnScrollListeners();
            } catch (Exception e) {
                yz0.n(e, "attachToRecyclerView Exception:", "cv2");
                return;
            }
        }
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
        }
        super.attachToRecyclerView(recyclerView);
        this.d = recyclerView;
    }

    @Override // defpackage.hj7, defpackage.uo9
    public final int[] calculateDistanceToFinalSnap(v vVar, View view) {
        vVar.getClass();
        view.getClass();
        int[] iArr = new int[2];
        if (!vVar.canScrollHorizontally()) {
            iArr[0] = 0;
            return iArr;
        }
        if (this.c == null) {
            this.c = new m(vVar);
        }
        m mVar = this.c;
        mVar.getClass();
        int position = vVar.getPosition(view);
        int itemCount = vVar.getItemCount();
        if (position != 0 && position != itemCount - 1) {
            iArr[0] = ((mVar.c(view) / 2) + mVar.e(view)) - ((mVar.l() / 2) + mVar.a.getPaddingLeft());
            return iArr;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView == null || recyclerView.getLayoutDirection() != 1) {
            iArr[0] = mVar.e(view);
            return iArr;
        }
        iArr[0] = mVar.b(view) - mVar.g();
        return iArr;
    }

    @Override // defpackage.uo9
    public final l createSnapScroller(v vVar) {
        RecyclerView recyclerView;
        vVar.getClass();
        if ((vVar instanceof vp8) && (recyclerView = this.d) != null) {
            return new bv2(recyclerView, this, recyclerView.getContext());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    @Override // defpackage.hj7, defpackage.uo9
    public final View findSnapView(v vVar) {
        vVar.getClass();
        if (this.c == null) {
            this.c = new m(vVar);
        }
        m mVar = this.c;
        mVar.getClass();
        RecyclerView recyclerView = this.d;
        int i2 = 0;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        View view = null;
        if (recyclerView == null || recyclerView.getLayoutDirection() != 1) {
            int childCount = vVar.getChildCount();
            if (childCount != 0) {
                RecyclerView recyclerView2 = this.d;
                boolean zCanScrollHorizontally = recyclerView2 != null ? recyclerView2.canScrollHorizontally(1) : false;
                while (i2 < childCount) {
                    View childAt = vVar.getChildAt(i2);
                    int iAbs = Math.abs(mVar.e(childAt));
                    if (zCanScrollHorizontally) {
                        if (iAbs < i4) {
                            view = childAt;
                            i4 = iAbs;
                        }
                    } else if (iAbs > Integer.MIN_VALUE) {
                        view = childAt;
                        i4 = iAbs;
                    }
                    i2++;
                }
                return view;
            }
        } else {
            int childCount2 = vVar.getChildCount();
            if (childCount2 != 0) {
                int iG = mVar.g();
                RecyclerView recyclerView3 = this.d;
                recyclerView3.getClass();
                boolean zCanScrollHorizontally2 = recyclerView3.canScrollHorizontally(-1);
                while (i2 < childCount2) {
                    View childAt2 = vVar.getChildAt(i2);
                    int iAbs2 = Math.abs(mVar.b(childAt2) - iG);
                    if (zCanScrollHorizontally2) {
                        if (iAbs2 < i4) {
                            view = childAt2;
                            i4 = iAbs2;
                        }
                    } else if (iAbs2 > i3) {
                        view = childAt2;
                        i3 = iAbs2;
                    }
                    i2++;
                }
                return view;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hj7, defpackage.uo9
    public final int findTargetSnapPosition(v vVar, int i2, int i3) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = vVar.getItemCount();
        if (itemCount != 0) {
            if (this.c == null) {
                this.c = new m(vVar);
            }
            m mVar = this.c;
            mVar.getClass();
            int i4 = 0;
            int i5 = i2 > 0 ? 1 : 0;
            int childCount = vVar.getChildCount();
            RecyclerView recyclerView = this.d;
            int i6 = Integer.MIN_VALUE;
            int i7 = Integer.MAX_VALUE;
            View view = null;
            if (recyclerView == null || recyclerView.getLayoutDirection() != 1) {
                View view2 = null;
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = vVar.getChildAt(i8);
                    if (childAt != null) {
                        int iC = ((mVar.c(childAt) / 2) + mVar.e(childAt)) - ((mVar.c(childAt) / 2) + mVar.a.getPaddingLeft());
                        if (i6 + 1 <= iC && iC < 1) {
                            view2 = childAt;
                            i6 = iC;
                        }
                        if (iC >= 0 && iC < i7) {
                            view = childAt;
                            i7 = iC;
                        }
                    }
                }
                if (i5 != 0 && view != null) {
                    return vVar.getPosition(view);
                }
                if (i5 == 0 && view2 != null) {
                    return vVar.getPosition(view2);
                }
                if (i5 != 0) {
                    view = view2;
                }
                if (view != null) {
                    int position = vVar.getPosition(view);
                    int itemCount2 = vVar.getItemCount();
                    if ((vVar instanceof vp8) && (pointFComputeScrollVectorForPosition = ((vp8) vVar).computeScrollVectorForPosition(itemCount2 - 1)) != null && (pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f)) {
                        i4 = 1;
                    }
                    int i9 = position + (i4 == i5 ? -1 : 1);
                    if (i9 >= 0 && i9 < itemCount) {
                        return i9;
                    }
                }
            } else {
                View view3 = null;
                while (i4 < childCount) {
                    View childAt2 = vVar.getChildAt(i4);
                    if (childAt2 != null) {
                        int iB = mVar.b(childAt2) - mVar.g();
                        if (i6 + 1 <= iB && iB < 1) {
                            view3 = childAt2;
                            i6 = iB;
                        }
                        if (iB >= 0 && iB < i7) {
                            view = childAt2;
                            i7 = iB;
                        }
                    }
                    i4++;
                }
                if (i5 != 0 && view != null) {
                    return vVar.getPosition(view);
                }
                if (i5 == 0 && view3 != null) {
                    return vVar.getPosition(view3);
                }
            }
        }
        return -1;
    }
}
