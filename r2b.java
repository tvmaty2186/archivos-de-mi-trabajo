package defpackage;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a0;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.v;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class r2b extends dt5 {
    public final int c;
    public boolean d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f4002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f4003i;
    public RecyclerView j;
    public final float e = 100.0f;
    public final int f = -1;
    public final float g = -1.0f;
    public final ow3 k = new ow3(this, 2);

    public r2b(int i2) {
        if (i2 == 8388611 || i2 == 8388613 || i2 == 80 || i2 == 48 || i2 == 17) {
            this.c = i2;
        } else {
            zg0.p("Invalid gravity value. Use START | END | BOTTOM | TOP | CENTER constants");
            throw null;
        }
    }

    public static int c(View view, sh7 sh7Var) {
        if (view == null || sh7Var == null) {
            return 0;
        }
        int iB = sh7Var.b(view);
        return iB >= sh7Var.f() - ((sh7Var.f() - sh7Var.g()) / 2) ? sh7Var.b(view) - sh7Var.f() : iB - sh7Var.g();
    }

    @Override // defpackage.uo9
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.j;
        ow3 ow3Var = this.k;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(ow3Var);
        }
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            int i2 = this.c;
            if (i2 == 8388611 || i2 == 8388613) {
                this.d = ji1.x();
            }
            recyclerView.addOnScrollListener(ow3Var);
            this.j = recyclerView;
        } else {
            this.j = null;
        }
        super.attachToRecyclerView(recyclerView);
    }

    public final View b(v vVar, sh7 sh7Var, int i2, boolean z) {
        int iAbs;
        View view = null;
        if (vVar.getChildCount() != 0 && (vVar instanceof LinearLayoutManager)) {
            boolean z2 = true;
            if (z) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) vVar;
                boolean reverseLayout = linearLayoutManager.getReverseLayout();
                int i3 = this.c;
                if ((reverseLayout || i3 != 8388611) && ((!linearLayoutManager.getReverseLayout() || i3 != 8388613) && ((linearLayoutManager.getReverseLayout() || i3 != 48) && (!linearLayoutManager.getReverseLayout() || i3 != 80))) ? !(i3 != 17 ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() != 0 : linearLayoutManager.findFirstCompletelyVisibleItemPosition() != 0 && linearLayoutManager.findLastCompletelyVisibleItemPosition() != linearLayoutManager.getItemCount() - 1) : linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) {
                    return null;
                }
            }
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) vVar;
            int iL = linearLayoutManager2.getClipToPadding() ? (sh7Var.l() / 2) + sh7Var.k() : sh7Var.f() / 2;
            boolean z3 = (i2 == 8388611 && !this.d) || (i2 == 8388613 && this.d);
            if ((i2 != 8388611 || !this.d) && (i2 != 8388613 || this.d)) {
                z2 = false;
            }
            int childCount = linearLayoutManager2.getChildCount();
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = vVar.getChildAt(i5);
                if (z3) {
                    iAbs = Math.abs(sh7Var.e(childAt));
                } else if (z2) {
                    iAbs = Math.abs(sh7Var.b(childAt) - sh7Var.f());
                } else {
                    iAbs = Math.abs(((sh7Var.c(childAt) / 2) + sh7Var.e(childAt)) - iL);
                }
                if (iAbs < i4) {
                    view = childAt;
                    i4 = iAbs;
                }
            }
        }
        return view;
    }

    @Override // defpackage.dt5, defpackage.uo9
    public final int[] calculateDistanceToFinalSnap(v vVar, View view) {
        int iE;
        vVar.getClass();
        view.getClass();
        int i2 = this.c;
        if (i2 == 17) {
            return super.calculateDistanceToFinalSnap(vVar, view);
        }
        int[] iArr = new int[2];
        if (vVar instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) vVar;
            int iE2 = 0;
            if (linearLayoutManager.canScrollHorizontally()) {
                boolean z = this.d;
                if (!(z && i2 == 8388613) && (z || i2 != 8388611)) {
                    iArr[0] = c(view, d(vVar));
                    return iArr;
                }
                sh7 sh7VarD = d(vVar);
                if (sh7VarD == null) {
                    iE = 0;
                } else {
                    iE = sh7VarD.e(view);
                    if (iE >= sh7VarD.k() / 2) {
                        iE -= sh7VarD.k();
                    }
                }
                iArr[0] = iE;
                return iArr;
            }
            if (linearLayoutManager.canScrollVertically()) {
                if (i2 == 48) {
                    sh7 sh7VarE = e(vVar);
                    if (sh7VarE != null && (iE2 = sh7VarE.e(view)) >= sh7VarE.k() / 2) {
                        iE2 -= sh7VarE.k();
                    }
                    iArr[1] = iE2;
                    return iArr;
                }
                iArr[1] = c(view, e(vVar));
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // defpackage.uo9
    public final int[] calculateScrollDistance(int i2, int i3) {
        int width;
        int i4;
        RecyclerView recyclerView = this.j;
        if (recyclerView != null && (this.f4002h != null || this.f4003i != null)) {
            float f = this.g;
            int i5 = this.f;
            if (i5 != -1 || f != -1.0f) {
                int[] iArr = new int[2];
                Scroller scroller = new Scroller(recyclerView.getContext(), new DecelerateInterpolator());
                if (f != -1.0f) {
                    if (this.f4002h != null) {
                        RecyclerView recyclerView2 = this.j;
                        recyclerView2.getClass();
                        width = recyclerView2.getHeight();
                    } else if (this.f4003i != null) {
                        RecyclerView recyclerView3 = this.j;
                        recyclerView3.getClass();
                        width = recyclerView3.getWidth();
                    } else {
                        i4 = Integer.MAX_VALUE;
                    }
                    i5 = (int) (width * f);
                    i4 = i5;
                } else if (i5 != -1) {
                    i4 = i5;
                } else {
                    i4 = Integer.MAX_VALUE;
                }
                int i6 = -i4;
                scroller.fling(0, 0, i2, i3, i6, i4, i6, i4);
                iArr[0] = scroller.getFinalX();
                iArr[1] = scroller.getFinalY();
                return iArr;
            }
        }
        int[] iArrCalculateScrollDistance = super.calculateScrollDistance(i2, i3);
        iArrCalculateScrollDistance.getClass();
        return iArrCalculateScrollDistance;
    }

    @Override // defpackage.uo9
    public final a0 createScroller(v vVar) {
        RecyclerView recyclerView;
        if (!(vVar instanceof vp8) || (recyclerView = this.j) == null) {
            return null;
        }
        return new gj7(6, recyclerView.getContext(), this);
    }

    public final sh7 d(v vVar) {
        m mVar = this.f4003i;
        if ((mVar != null ? mVar.a : null) != vVar) {
            this.f4003i = new m(vVar);
        }
        return this.f4003i;
    }

    public final sh7 e(v vVar) {
        n nVar = this.f4002h;
        if ((nVar != null ? nVar.a : null) != vVar) {
            this.f4002h = new n(vVar);
        }
        return this.f4002h;
    }

    @Override // defpackage.uo9
    public final View findSnapView(v vVar) {
        View viewB;
        RecyclerView recyclerView;
        int i2 = this.c;
        if (i2 != 17) {
            if (i2 == 48) {
                sh7 sh7VarE = e(vVar);
                sh7VarE.getClass();
                viewB = b(vVar, sh7VarE, 8388611, true);
            } else if (i2 == 80) {
                sh7 sh7VarE2 = e(vVar);
                sh7VarE2.getClass();
                viewB = b(vVar, sh7VarE2, 8388613, true);
            } else if (i2 == 8388611) {
                sh7 sh7VarD = d(vVar);
                sh7VarD.getClass();
                viewB = b(vVar, sh7VarD, 8388611, true);
            } else if (i2 != 8388613) {
                viewB = null;
            } else {
                sh7 sh7VarD2 = d(vVar);
                sh7VarD2.getClass();
                viewB = b(vVar, sh7VarD2, 8388613, true);
            }
        } else if (vVar.canScrollHorizontally()) {
            sh7 sh7VarD3 = d(vVar);
            sh7VarD3.getClass();
            viewB = b(vVar, sh7VarD3, 17, true);
        } else {
            sh7 sh7VarE3 = e(vVar);
            sh7VarE3.getClass();
            viewB = b(vVar, sh7VarE3, 17, true);
        }
        if (viewB != null && (recyclerView = this.j) != null) {
            recyclerView.getChildAdapterPosition(viewB);
        }
        return viewB;
    }
}
