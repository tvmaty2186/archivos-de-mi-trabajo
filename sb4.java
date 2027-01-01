package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a0;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.v;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sb4 extends dt5 {
    public final int c;
    public boolean d;
    public boolean e;
    public n j;
    public m k;
    public RecyclerView l;
    public boolean f = false;
    public float g = 100.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4113h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4114i = -1.0f;
    public final ow3 m = new ow3(this, 1);

    public sb4(int i2) {
        if (i2 != 8388611 && i2 != 8388613 && i2 != 80 && i2 != 48 && i2 != 17) {
            zg0.p("Invalid gravity value. Use START | END | BOTTOM | TOP | CENTER constants");
            throw null;
        }
        this.e = false;
        this.c = i2;
    }

    @Override // defpackage.uo9
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.l;
        ow3 ow3Var = this.m;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(ow3Var);
        }
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
            int i2 = this.c;
            if (i2 == 8388611 || i2 == 8388613) {
                this.d = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
            }
            recyclerView.addOnScrollListener(ow3Var);
            this.l = recyclerView;
        } else {
            this.l = null;
        }
        super.attachToRecyclerView(recyclerView);
    }

    public final View b(v vVar, boolean z) {
        View viewC;
        int i2 = this.c;
        if (i2 == 17) {
            viewC = vVar.canScrollHorizontally() ? c(vVar, f(vVar), 17, z) : c(vVar, g(vVar), 17, z);
        } else if (i2 == 48) {
            viewC = c(vVar, g(vVar), 8388611, z);
        } else if (i2 == 80) {
            viewC = c(vVar, g(vVar), 8388613, z);
        } else if (i2 != 8388611) {
            viewC = i2 != 8388613 ? null : c(vVar, f(vVar), 8388613, z);
        } else {
            viewC = c(vVar, f(vVar), 8388611, z);
        }
        if (viewC != null) {
            this.l.getChildAdapterPosition(viewC);
        }
        return viewC;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103 A[SYNTHETIC] */
    public final View c(v vVar, sh7 sh7Var, int i2, boolean z) {
        int iF;
        int i3;
        boolean z2;
        int i4;
        View childAt;
        int iAbs;
        View view = null;
        if (vVar.getChildCount() != 0 && (vVar instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) vVar;
            boolean z3 = true;
            if (z) {
                boolean reverseLayout = linearLayoutManager.getReverseLayout();
                int i5 = this.c;
                if ((reverseLayout || i5 != 8388611) && (!(linearLayoutManager.getReverseLayout() && i5 == 8388613) && ((linearLayoutManager.getReverseLayout() || i5 != 48) && !(linearLayoutManager.getReverseLayout() && i5 == 80))) ? i5 != 17 ? linearLayoutManager.findFirstCompletelyVisibleItemPosition() != 0 : !(linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == linearLayoutManager.getItemCount() - 1) : linearLayoutManager.findLastCompletelyVisibleItemPosition() != linearLayoutManager.getItemCount() - 1) {
                    if (vVar.getClipToPadding()) {
                        iF = (sh7Var.l() / 2) + sh7Var.k();
                    } else {
                        iF = sh7Var.f() / 2;
                    }
                    z2 = !(i2 == 8388611 || this.d) || (i2 == 8388613 && this.d);
                    if ((i2 == 8388611 || !this.d) && (i2 != 8388613 || this.d)) {
                    }
                    i4 = Integer.MAX_VALUE;
                    for (i3 = 0; i3 < linearLayoutManager.getChildCount(); i3++) {
                        childAt = linearLayoutManager.getChildAt(i3);
                        if (z2) {
                            if (this.f) {
                                iAbs = Math.abs(sh7Var.k() - sh7Var.e(childAt));
                            } else {
                                iAbs = Math.abs(sh7Var.e(childAt));
                            }
                        } else if (!z3) {
                            iAbs = Math.abs(((sh7Var.c(childAt) / 2) + sh7Var.e(childAt)) - iF);
                        } else if (this.f) {
                            iAbs = Math.abs(sh7Var.g() - sh7Var.b(childAt));
                        } else {
                            iAbs = Math.abs(sh7Var.b(childAt) - sh7Var.f());
                        }
                        if (iAbs < i4) {
                            view = childAt;
                            i4 = iAbs;
                        }
                    }
                } else if (this.e) {
                    if (vVar.getClipToPadding()) {
                        iF = (sh7Var.l() / 2) + sh7Var.k();
                    } else {
                        iF = sh7Var.f() / 2;
                    }
                    if (i2 == 8388611) {
                    }
                    z3 = i2 == 8388611 ? false : false;
                    i4 = Integer.MAX_VALUE;
                    while (i3 < linearLayoutManager.getChildCount()) {
                        childAt = linearLayoutManager.getChildAt(i3);
                        if (z2) {
                            if (this.f) {
                                iAbs = Math.abs(sh7Var.e(childAt));
                            } else {
                                iAbs = Math.abs(sh7Var.k() - sh7Var.e(childAt));
                            }
                        } else if (!z3) {
                            iAbs = Math.abs(((sh7Var.c(childAt) / 2) + sh7Var.e(childAt)) - iF);
                        } else if (this.f) {
                            iAbs = Math.abs(sh7Var.b(childAt) - sh7Var.f());
                        } else {
                            iAbs = Math.abs(sh7Var.g() - sh7Var.b(childAt));
                        }
                        if (iAbs < i4) {
                            view = childAt;
                            i4 = iAbs;
                        }
                    }
                }
            } else {
                if (vVar.getClipToPadding()) {
                    iF = (sh7Var.l() / 2) + sh7Var.k();
                } else {
                    iF = sh7Var.f() / 2;
                }
                if (i2 == 8388611) {
                }
                if (i2 == 8388611) {
                }
                i4 = Integer.MAX_VALUE;
                while (i3 < linearLayoutManager.getChildCount()) {
                    childAt = linearLayoutManager.getChildAt(i3);
                    if (z2) {
                        if (this.f) {
                            iAbs = Math.abs(sh7Var.e(childAt));
                        } else {
                            iAbs = Math.abs(sh7Var.k() - sh7Var.e(childAt));
                        }
                    } else if (!z3) {
                        iAbs = Math.abs(((sh7Var.c(childAt) / 2) + sh7Var.e(childAt)) - iF);
                    } else if (this.f) {
                        iAbs = Math.abs(sh7Var.b(childAt) - sh7Var.f());
                    } else {
                        iAbs = Math.abs(sh7Var.g() - sh7Var.b(childAt));
                    }
                    if (iAbs < i4) {
                        view = childAt;
                        i4 = iAbs;
                    }
                }
            }
        }
        return view;
    }

    @Override // defpackage.dt5, defpackage.uo9
    public final int[] calculateDistanceToFinalSnap(v vVar, View view) {
        int i2 = this.c;
        if (i2 == 17) {
            return super.calculateDistanceToFinalSnap(vVar, view);
        }
        int[] iArr = new int[2];
        if (vVar instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) vVar;
            if (linearLayoutManager.canScrollHorizontally()) {
                boolean z = this.d;
                if (!(z && i2 == 8388613) && (z || i2 != 8388611)) {
                    iArr[0] = d(view, f(linearLayoutManager));
                    return iArr;
                }
                iArr[0] = e(view, f(linearLayoutManager));
                return iArr;
            }
            if (linearLayoutManager.canScrollVertically()) {
                if (i2 == 48) {
                    iArr[1] = e(view, g(linearLayoutManager));
                    return iArr;
                }
                iArr[1] = d(view, g(linearLayoutManager));
            }
        }
        return iArr;
    }

    @Override // defpackage.uo9
    public final int[] calculateScrollDistance(int i2, int i3) {
        int i4;
        float width;
        float f;
        if (this.l == null || ((this.j == null && this.k == null) || (this.f4113h == -1 && this.f4114i == -1.0f))) {
            return super.calculateScrollDistance(i2, i3);
        }
        Scroller scroller = new Scroller(this.l.getContext(), new DecelerateInterpolator());
        int i5 = Integer.MAX_VALUE;
        if (this.f4114i == -1.0f) {
            int i6 = this.f4113h;
            if (i6 != -1) {
                i4 = i6;
            }
            int i7 = -i4;
            scroller.fling(0, 0, i2, i3, i7, i4, i7, i4);
            return new int[]{scroller.getFinalX(), scroller.getFinalY()};
        }
        if (this.j != null) {
            width = this.l.getHeight();
            f = this.f4114i;
        } else if (this.k != null) {
            width = this.l.getWidth();
            f = this.f4114i;
        }
        i5 = (int) (width * f);
        i4 = i5;
        int i8 = -i4;
        scroller.fling(0, 0, i2, i3, i8, i4, i8, i4);
        return new int[]{scroller.getFinalX(), scroller.getFinalY()};
    }

    @Override // defpackage.uo9
    public final a0 createScroller(v vVar) {
        RecyclerView recyclerView;
        if (!(vVar instanceof vp8) || (recyclerView = this.l) == null) {
            return null;
        }
        return new gj7(4, recyclerView.getContext(), this);
    }

    public final int d(View view, sh7 sh7Var) {
        int iB;
        int iG;
        if (this.f) {
            iB = sh7Var.b(view);
            iG = sh7Var.g();
        } else {
            iB = sh7Var.b(view);
            if (iB >= sh7Var.f() - ((sh7Var.f() - sh7Var.g()) / 2)) {
                iB = sh7Var.b(view);
                iG = sh7Var.f();
            } else {
                iG = sh7Var.g();
            }
        }
        return iB - iG;
    }

    public final int e(View view, sh7 sh7Var) {
        int iE;
        int iK;
        if (this.f) {
            iE = sh7Var.e(view);
            iK = sh7Var.k();
        } else {
            iE = sh7Var.e(view);
            if (iE < sh7Var.k() / 2) {
                return iE;
            }
            iK = sh7Var.k();
        }
        return iE - iK;
    }

    public final sh7 f(v vVar) {
        m mVar = this.k;
        if (mVar == null || mVar.a != vVar) {
            this.k = new m(vVar);
        }
        return this.k;
    }

    @Override // defpackage.uo9
    public final View findSnapView(v vVar) {
        return b(vVar, true);
    }

    public final sh7 g(v vVar) {
        n nVar = this.j;
        if (nVar == null || nVar.a != vVar) {
            this.j = new n(vVar);
        }
        return this.j;
    }

    public final boolean h(int i2, boolean z) {
        if (this.l.getLayoutManager() != null) {
            RecyclerView recyclerView = this.l;
            if (z) {
                a0 a0VarCreateScroller = createScroller(recyclerView.getLayoutManager());
                if (a0VarCreateScroller != null) {
                    a0VarCreateScroller.setTargetPosition(i2);
                    this.l.getLayoutManager().startSmoothScroll(a0VarCreateScroller);
                    return true;
                }
            } else {
                c0 c0VarFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                if (c0VarFindViewHolderForAdapterPosition != null) {
                    int[] iArrCalculateDistanceToFinalSnap = calculateDistanceToFinalSnap(this.l.getLayoutManager(), c0VarFindViewHolderForAdapterPosition.itemView);
                    this.l.scrollBy(iArrCalculateDistanceToFinalSnap[0], iArrCalculateDistanceToFinalSnap[1]);
                    return true;
                }
            }
        }
        return false;
    }
}
