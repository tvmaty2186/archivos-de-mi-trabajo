package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dr0 extends hya {
    public final /* synthetic */ int j;
    public final /* synthetic */ CoordinatorLayout.Behavior k;

    public /* synthetic */ dr0(CoordinatorLayout.Behavior behavior, int i2) {
        this.j = i2;
        this.k = behavior;
    }

    @Override // defpackage.hya
    public int K(View view) {
        switch (this.j) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.k;
                return sideSheetBehavior.l + sideSheetBehavior.o;
            default:
                return super.K(view);
        }
    }

    @Override // defpackage.hya
    public int M() {
        switch (this.j) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.k;
                return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
            default:
                return super.M();
        }
    }

    @Override // defpackage.hya
    public final void b0(int i2) {
        int i3 = this.j;
        CoordinatorLayout.Behavior behavior = this.k;
        switch (i3) {
            case 0:
                if (i2 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
                    if (bottomSheetBehavior.K) {
                        bottomSheetBehavior.O(1);
                    }
                }
                break;
            default:
                if (i2 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) behavior;
                    if (sideSheetBehavior.g) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
        }
    }

    @Override // defpackage.hya
    public final void c0(View view, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i4 = this.j;
        CoordinatorLayout.Behavior behavior = this.k;
        switch (i4) {
            case 0:
                ((BottomSheetBehavior) behavior).B(i3);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) behavior;
                WeakReference weakReference = sideSheetBehavior.q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    mq5 mq5Var = sideSheetBehavior.a;
                    int left = view.getLeft();
                    int right = view.getRight();
                    switch (mq5Var.a) {
                        case 0:
                            if (left <= mq5Var.b.m) {
                                marginLayoutParams.leftMargin = right;
                            }
                            break;
                        default:
                            int i5 = mq5Var.b.m;
                            if (left <= i5) {
                                marginLayoutParams.rightMargin = i5 - left;
                            }
                            break;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                mq5 mq5Var2 = sideSheetBehavior.a;
                switch (mq5Var2.a) {
                    case 0:
                        mq5Var2.C();
                        mq5Var2.z();
                        break;
                    default:
                        int i6 = mq5Var2.b.m;
                        mq5Var2.z();
                        break;
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw dv9.e(it);
                }
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x013c A[PHI: r2
      0x013c: PHI (r2v2 int) = (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v0 int), (r2v0 int) binds: [B:108:0x01c6, B:100:0x01a7, B:92:0x0177, B:95:0x018d, B:77:0x013a, B:75:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x002c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0062. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0012. Please report as an issue. */
    @Override // defpackage.hya
    public final void d0(View view, float f, float f2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i2 = this.j;
        int i3 = 3;
        int i4 = 5;
        CoordinatorLayout.Behavior behavior = this.k;
        switch (i2) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
                if (f2 < 0.0f) {
                    if (!bottomSheetBehavior.b) {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        if (top > bottomSheetBehavior.E) {
                            i3 = 6;
                        }
                    }
                } else if (!bottomSheetBehavior.I || !bottomSheetBehavior.P(view, f2)) {
                    i4 = 4;
                    if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                        int top2 = view.getTop();
                        if (!bottomSheetBehavior.b) {
                            int i5 = bottomSheetBehavior.E;
                            if (top2 < i5) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehavior.G)) {
                                }
                            } else if (Math.abs(top2 - i5) >= Math.abs(top2 - bottomSheetBehavior.G)) {
                                i3 = i4;
                            }
                            i3 = 6;
                        } else if (Math.abs(top2 - bottomSheetBehavior.D) >= Math.abs(top2 - bottomSheetBehavior.G)) {
                            i3 = i4;
                        }
                    } else {
                        if (!bottomSheetBehavior.b) {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - bottomSheetBehavior.E) < Math.abs(top3 - bottomSheetBehavior.G)) {
                                i3 = 6;
                            }
                        }
                        i3 = i4;
                    }
                } else if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.d) {
                    if (view.getTop() > (bottomSheetBehavior.F() + bottomSheetBehavior.T) / 2) {
                        i3 = i4;
                    } else if (!bottomSheetBehavior.b && Math.abs(view.getTop() - bottomSheetBehavior.F()) >= Math.abs(view.getTop() - bottomSheetBehavior.E)) {
                        i3 = 6;
                    }
                } else {
                    i3 = i4;
                }
                bottomSheetBehavior.Q(view, i3, true);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) behavior;
                boolean z4 = false;
                switch (sideSheetBehavior.a.a) {
                    case 0:
                        if (f <= 0.0f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        break;
                    default:
                        if (f >= 0.0f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        break;
                }
                if (!z) {
                    mq5 mq5Var = sideSheetBehavior.a;
                    switch (mq5Var.a) {
                        case 0:
                            if (Math.abs((mq5Var.b.k * f) + view.getLeft()) <= 0.5f) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            break;
                        default:
                            if (Math.abs((mq5Var.b.k * f) + view.getRight()) <= 0.5f) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            break;
                    }
                    if (z2) {
                        switch (sideSheetBehavior.a.a) {
                            case 0:
                                if (Math.abs(f) > Math.abs(f2) && Math.abs(f) > 500.0f) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                break;
                            default:
                                if (Math.abs(f) > Math.abs(f2) && Math.abs(f) > 500.0f) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                break;
                        }
                        if (z3) {
                            i3 = 5;
                        } else {
                            mq5 mq5Var2 = sideSheetBehavior.a;
                            switch (mq5Var2.a) {
                                case 0:
                                    if (view.getRight() < (mq5Var2.z() - mq5Var2.C()) / 2) {
                                        z4 = true;
                                    }
                                    break;
                                default:
                                    if (view.getLeft() > (mq5Var2.z() + mq5Var2.b.m) / 2) {
                                        z4 = true;
                                    }
                                    break;
                            }
                            if (z4) {
                                i3 = 5;
                            }
                        }
                    } else if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                        int left = view.getLeft();
                        if (Math.abs(left - sideSheetBehavior.a.z()) >= Math.abs(left - sideSheetBehavior.a.C())) {
                            i3 = 5;
                        }
                    } else {
                        i3 = 5;
                    }
                }
                sideSheetBehavior.z(view, i3, true);
                break;
        }
    }

    @Override // defpackage.hya
    public final int s(int i2, View view) {
        int iZ;
        int i3;
        switch (this.j) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.k;
                mq5 mq5Var = sideSheetBehavior.a;
                switch (mq5Var.a) {
                    case 0:
                        iZ = -mq5Var.b.l;
                        break;
                    default:
                        iZ = mq5Var.z();
                        break;
                }
                mq5 mq5Var2 = sideSheetBehavior.a;
                switch (mq5Var2.a) {
                    case 0:
                        i3 = mq5Var2.b.o;
                        break;
                    default:
                        i3 = mq5Var2.b.m;
                        break;
                }
                return w34.o(i2, iZ, i3);
        }
    }

    @Override // defpackage.hya
    public final int t(int i2, View view) {
        switch (this.j) {
            case 0:
                return w34.o(i2, ((BottomSheetBehavior) this.k).F(), M());
            default:
                return view.getTop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0046  */
    @Override // defpackage.hya
    public final boolean u0(int i2, View view) {
        WeakReference weakReference;
        WeakReference weakReference2;
        int i3 = this.j;
        CoordinatorLayout.Behavior behavior = this.k;
        switch (i3) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior;
                int i4 = bottomSheetBehavior.L;
                if (i4 != 1 && !bottomSheetBehavior.c0) {
                    if (i4 == 3 && bottomSheetBehavior.a0 == i2) {
                        WeakReference weakReference3 = bottomSheetBehavior.W;
                        View view2 = weakReference3 != null ? (View) weakReference3.get() : null;
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            System.currentTimeMillis();
                            weakReference = bottomSheetBehavior.U;
                            if (weakReference != null) {
                                return true;
                            }
                        }
                    } else {
                        System.currentTimeMillis();
                        weakReference = bottomSheetBehavior.U;
                        if (weakReference != null && weakReference.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) behavior;
                return (sideSheetBehavior.f1058h == 1 || (weakReference2 = sideSheetBehavior.p) == null || weakReference2.get() != view) ? false : true;
        }
    }
}
