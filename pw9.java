package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pw9 extends hj7 {
    public m c;
    public RecyclerView d;
    public final int e;

    public pw9(int i2) {
        this.e = i2;
    }

    @Override // defpackage.uo9
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        recyclerView.clearOnScrollListeners();
        recyclerView.setOnFlingListener(null);
        super.attachToRecyclerView(recyclerView);
        this.d = recyclerView;
    }

    @Override // defpackage.hj7, defpackage.uo9
    public final int[] calculateDistanceToFinalSnap(v vVar, View view) {
        int[] iArr = new int[2];
        if (!vVar.canScrollHorizontally()) {
            iArr[0] = 0;
            return iArr;
        }
        if (this.c == null) {
            this.c = new m(vVar);
        }
        m mVar = this.c;
        if (this.e != 8388613) {
            iArr[0] = mVar.e(view);
            return iArr;
        }
        iArr[0] = mVar.b(view) - mVar.g();
        return iArr;
    }

    @Override // defpackage.uo9
    public final l createSnapScroller(v vVar) {
        if (vVar instanceof vp8) {
            return new gj7(5, this.d.getContext(), this);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    @Override // defpackage.hj7, defpackage.uo9
    public final View findSnapView(v vVar) {
        if (this.c == null) {
            this.c = new m(vVar);
        }
        m mVar = this.c;
        int i2 = 0;
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        View view = null;
        if (this.e == 8388613) {
            int childCount = vVar.getChildCount();
            if (childCount != 0) {
                int iG = mVar.g();
                boolean zCanScrollHorizontally = this.d.canScrollHorizontally(-1);
                while (i2 < childCount) {
                    View childAt = vVar.getChildAt(i2);
                    int iAbs = Math.abs(mVar.b(childAt) - iG);
                    if (zCanScrollHorizontally) {
                        if (iAbs < i4) {
                            view = childAt;
                            i4 = iAbs;
                        }
                    } else if (iAbs > i3) {
                        view = childAt;
                        i3 = iAbs;
                    }
                    i2++;
                }
                return view;
            }
        } else {
            int childCount2 = vVar.getChildCount();
            if (childCount2 != 0) {
                boolean zCanScrollHorizontally2 = this.d.canScrollHorizontally(1);
                while (i2 < childCount2) {
                    View childAt2 = vVar.getChildAt(i2);
                    int iAbs2 = Math.abs(mVar.e(childAt2));
                    if (zCanScrollHorizontally2) {
                        if (iAbs2 < i4) {
                            view = childAt2;
                            i4 = iAbs2;
                        }
                    } else if (iAbs2 > Integer.MIN_VALUE) {
                        view = childAt2;
                        i4 = iAbs2;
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
            if (mVar != null) {
                int i4 = 0;
                int i5 = i2 > 0 ? 1 : 0;
                int childCount = vVar.getChildCount();
                int i6 = Integer.MIN_VALUE;
                int i7 = Integer.MAX_VALUE;
                View view = null;
                if (this.e == 8388613) {
                    View view2 = null;
                    while (i4 < childCount) {
                        View childAt = vVar.getChildAt(i4);
                        if (childAt != null) {
                            int iB = mVar.b(childAt) - mVar.g();
                            if (iB <= 0 && iB > i6) {
                                view2 = childAt;
                                i6 = iB;
                            }
                            if (iB >= 0 && iB < i7) {
                                view = childAt;
                                i7 = iB;
                            }
                        }
                        i4++;
                    }
                    if (i5 != 0 && view != null) {
                        return vVar.getPosition(view);
                    }
                    if (i5 == 0 && view2 != null) {
                        return vVar.getPosition(view2);
                    }
                } else {
                    View view3 = null;
                    for (int i8 = 0; i8 < childCount; i8++) {
                        View childAt2 = vVar.getChildAt(i8);
                        if (childAt2 != null) {
                            int iC = ((mVar.c(childAt2) / 2) + mVar.e(childAt2)) - ((mVar.c(childAt2) / 2) + mVar.a.getPaddingLeft());
                            if (iC <= 0 && iC > i6) {
                                view3 = childAt2;
                                i6 = iC;
                            }
                            if (iC >= 0 && iC < i7) {
                                view = childAt2;
                                i7 = iC;
                            }
                        }
                    }
                    if (i5 != 0 && view != null) {
                        return vVar.getPosition(view);
                    }
                    if (i5 == 0 && view3 != null) {
                        return vVar.getPosition(view3);
                    }
                    if (i5 != 0) {
                        view = view3;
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
                }
            }
        }
        return -1;
    }
}
