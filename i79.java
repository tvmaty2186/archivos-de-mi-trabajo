package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i79 extends rp8 {
    public bj0 a;
    public final ViewPager2 b;
    public final tcb c;
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final h79 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2999i;
    public boolean j;
    public boolean k;
    public boolean l;

    public i79(ViewPager2 viewPager2) {
        this.b = viewPager2;
        tcb tcbVar = viewPager2.j;
        this.c = tcbVar;
        this.d = (LinearLayoutManager) tcbVar.getLayoutManager();
        this.g = new h79();
        b();
    }

    public final void a(int i2) {
        if ((this.e == 3 && this.f == 0) || this.f == i2) {
            return;
        }
        this.f = i2;
        bj0 bj0Var = this.a;
        if (bj0Var != null) {
            bj0Var.a(i2);
        }
    }

    public final void b() {
        this.e = 0;
        this.f = 0;
        h79 h79Var = this.g;
        h79Var.b = -1;
        h79Var.a = 0.0f;
        h79Var.c = 0;
        this.f2998h = -1;
        this.f2999i = -1;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0129  */
    /* JADX WARN: Code duplicated, block: B:67:0x0133 A[LOOP:2: B:64:0x0127->B:67:0x0133, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[SYNTHETIC] */
    public final void c() {
        int top;
        int childCount;
        int top2;
        int i2;
        int bottom;
        int i3;
        LinearLayoutManager linearLayoutManager = this.d;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        h79 h79Var = this.g;
        h79Var.b = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            h79Var.b = -1;
            h79Var.a = 0.0f;
            h79Var.c = 0;
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            h79Var.b = -1;
            h79Var.a = 0.0f;
            h79Var.c = 0;
            return;
        }
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = linearLayoutManager.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = linearLayoutManager.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        int orientation = linearLayoutManager.getOrientation();
        tcb tcbVar = this.c;
        if (orientation == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - tcbVar.getPaddingLeft();
            if (this.b.g.getLayoutDirection() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - tcbVar.getPaddingTop();
        }
        int i4 = -top;
        h79Var.c = i4;
        if (i4 >= 0) {
            h79Var.a = height != 0 ? i4 / height : 0.0f;
            return;
        }
        int childCount2 = linearLayoutManager.getChildCount();
        if (childCount2 != 0) {
            boolean z = linearLayoutManager.getOrientation() == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount2, 2);
            for (int i5 = 0; i5 < childCount2; i5++) {
                View childAt = linearLayoutManager.getChildAt(i5);
                if (childAt == null) {
                    j2b.h("null view contained in the view hierarchy");
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : gn.a;
                int[] iArr2 = iArr[i5];
                if (z) {
                    top2 = childAt.getLeft();
                    i2 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = childAt.getTop();
                    i2 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i2;
                int[] iArr3 = iArr[i5];
                if (z) {
                    bottom = childAt.getRight();
                    i3 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = childAt.getBottom();
                    i3 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i3;
            }
            Arrays.sort(iArr, new se7(3));
            int i6 = 1;
            while (true) {
                if (i6 >= childCount2) {
                    int[] iArr4 = iArr[0];
                    int i7 = iArr4[1];
                    int i8 = iArr4[0];
                    int i9 = i7 - i8;
                    if (i8 <= 0 && iArr[childCount2 - 1][1] >= i9) {
                        if (linearLayoutManager.getChildCount() <= 1) {
                        }
                    }
                } else if (iArr[i6 - 1][1] == iArr[i6][0]) {
                    i6++;
                }
                childCount = linearLayoutManager.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    if (!gn.a(linearLayoutManager.getChildAt(i10))) {
                        j2b.h("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                        return;
                    }
                }
            }
        } else if (linearLayoutManager.getChildCount() <= 1) {
            childCount = linearLayoutManager.getChildCount();
            while (i10 < childCount) {
                if (!gn.a(linearLayoutManager.getChildAt(i10))) {
                    j2b.h("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    return;
                }
            }
        }
        Locale locale = Locale.US;
        j2b.h(dv9.h("Page can only be offset by a positive amount, not by ", h79Var.c));
    }

    @Override // defpackage.rp8
    public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
        bj0 bj0Var;
        bj0 bj0Var2;
        int i3 = this.e;
        if (!(i3 == 1 && this.f == 1) && i2 == 1) {
            this.e = 1;
            int i4 = this.f2999i;
            if (i4 != -1) {
                this.f2998h = i4;
                this.f2999i = -1;
            } else if (this.f2998h == -1) {
                this.f2998h = this.d.findFirstVisibleItemPosition();
            }
            a(1);
            return;
        }
        if ((i3 == 1 || i3 == 4) && i2 == 2) {
            if (this.k) {
                a(2);
                this.j = true;
                return;
            }
            return;
        }
        h79 h79Var = this.g;
        if ((i3 == 1 || i3 == 4) && i2 == 0) {
            c();
            if (!this.k) {
                int i5 = h79Var.b;
                if (i5 != -1 && (bj0Var2 = this.a) != null) {
                    bj0Var2.b(i5, 0.0f, 0);
                }
            } else if (h79Var.c == 0) {
                int i6 = this.f2998h;
                int i7 = h79Var.b;
                if (i6 != i7 && (bj0Var = this.a) != null) {
                    bj0Var.c(i7);
                }
            }
            a(0);
            b();
        }
        if (this.e == 2 && i2 == 0 && this.l) {
            c();
            if (h79Var.c == 0) {
                int i8 = this.f2999i;
                int i9 = h79Var.b;
                if (i8 != i9) {
                    if (i9 == -1) {
                        i9 = 0;
                    }
                    bj0 bj0Var3 = this.a;
                    if (bj0Var3 != null) {
                        bj0Var3.c(i9);
                    }
                }
                a(0);
                b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // defpackage.rp8
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        int i4;
        bj0 bj0Var;
        this.k = true;
        c();
        boolean z = this.j;
        h79 h79Var = this.g;
        if (z) {
            this.j = false;
            if (i3 <= 0) {
                if (i3 == 0) {
                    if ((i2 < 0) == (this.b.g.getLayoutDirection() == 1)) {
                        if (h79Var.c != 0) {
                            i4 = h79Var.b + 1;
                        }
                    }
                }
                i4 = h79Var.b;
            } else if (h79Var.c != 0) {
                i4 = h79Var.b + 1;
            } else {
                i4 = h79Var.b;
            }
            this.f2999i = i4;
            if (this.f2998h != i4 && (bj0Var = this.a) != null) {
                bj0Var.c(i4);
            }
        } else if (this.e == 0) {
            int i5 = h79Var.b;
            if (i5 == -1) {
                i5 = 0;
            }
            bj0 bj0Var2 = this.a;
            if (bj0Var2 != null) {
                bj0Var2.c(i5);
            }
        }
        int i6 = h79Var.b;
        if (i6 == -1) {
            i6 = 0;
        }
        float f = h79Var.a;
        int i7 = h79Var.c;
        bj0 bj0Var3 = this.a;
        if (bj0Var3 != null) {
            bj0Var3.b(i6, f, i7);
        }
        int i8 = h79Var.b;
        int i9 = this.f2999i;
        if ((i8 == i9 || i9 == -1) && h79Var.c == 0 && this.f != 1) {
            a(0);
            b();
        }
    }
}
