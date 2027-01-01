package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.newleaf.app.android.victor.R;
import defpackage.bi6;
import defpackage.cf0;
import defpackage.ei6;
import defpackage.hh6;
import defpackage.j2b;
import defpackage.k0a;
import defpackage.oz6;
import defpackage.q5;
import defpackage.qh6;
import defpackage.r5;
import defpackage.s5;
import defpackage.t5;
import defpackage.wh6;
import defpackage.y5;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends cf0 {
    public t5 j;
    public Drawable k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final SparseBooleanArray s;
    public q5 t;
    public q5 u;
    public s5 v;
    public r5 w;
    public final oz6 x;
    public int y;

    public b(Context context) {
        this.a = context;
        this.d = LayoutInflater.from(context);
        this.f = R.layout.abc_action_menu_layout;
        this.g = R.layout.abc_action_menu_item_layout;
        this.s = new SparseBooleanArray();
        this.x = new oz6(this, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(qh6 qh6Var, View view, ViewGroup viewGroup) {
        View actionView = qh6Var.getActionView();
        if (actionView == null || qh6Var.e()) {
            ei6 ei6Var = view instanceof ei6 ? (ei6) view : (ei6) this.d.inflate(this.g, viewGroup, false);
            ei6Var.c(qh6Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) ei6Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.f433h);
            if (this.w == null) {
                this.w = new r5(this);
            }
            actionMenuItemView.setPopupCallback(this.w);
            actionView = (View) ei6Var;
        }
        actionView.setVisibility(qh6Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.LayoutParams)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
        h();
        q5 q5Var = this.u;
        if (q5Var != null && q5Var.b()) {
            q5Var.f4633i.dismiss();
        }
        bi6 bi6Var = this.e;
        if (bi6Var != null) {
            bi6Var.b(hh6Var, z);
        }
    }

    @Override // defpackage.ci6
    public final Parcelable d() {
        ActionMenuPresenter$SavedState actionMenuPresenter$SavedState = new ActionMenuPresenter$SavedState();
        actionMenuPresenter$SavedState.openSubMenuId = this.y;
        return actionMenuPresenter$SavedState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ci6
    public final void e(boolean z) {
        int i2;
        ViewGroup viewGroup = (ViewGroup) this.f433h;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            hh6 hh6Var = this.c;
            if (hh6Var != null) {
                hh6Var.j();
                ArrayList arrayListM = this.c.m();
                int size = arrayListM.size();
                i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    qh6 qh6Var = (qh6) arrayListM.get(i3);
                    if ((qh6Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i2);
                        qh6 itemData = childAt instanceof ei6 ? ((ei6) childAt).getItemData() : null;
                        View viewA = a(qh6Var, childAt, viewGroup);
                        if (qh6Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.f433h).addView(viewA, i2);
                        }
                        i2++;
                    }
                }
            } else {
                i2 = 0;
            }
            while (i2 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i2) == this.j) {
                    i2++;
                } else {
                    viewGroup.removeViewAt(i2);
                }
            }
        }
        ((View) this.f433h).requestLayout();
        hh6 hh6Var2 = this.c;
        if (hh6Var2 != null) {
            hh6Var2.j();
            ArrayList arrayList2 = hh6Var2.f2938i;
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                y5 y5Var = ((qh6) arrayList2.get(i4)).A;
                if (y5Var != null) {
                    y5Var.b = this;
                }
            }
        }
        hh6 hh6Var3 = this.c;
        if (hh6Var3 != null) {
            hh6Var3.j();
            arrayList = hh6Var3.j;
        }
        if (this.m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((qh6) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        t5 t5Var = this.j;
        if (z2) {
            if (t5Var == null) {
                this.j = new t5(this, this.a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.j.getParent();
            if (viewGroup3 != this.f433h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f433h;
                t5 t5Var2 = this.j;
                actionMenuView.getClass();
                ActionMenuView.LayoutParams layoutParamsJ = ActionMenuView.j();
                layoutParamsJ.a = true;
                actionMenuView.addView(t5Var2, layoutParamsJ);
            }
        } else if (t5Var != null) {
            Object parent = t5Var.getParent();
            Object obj = this.f433h;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.j);
            }
        }
        ((ActionMenuView) this.f433h).setOverflowReserved(this.m);
    }

    @Override // defpackage.ci6
    public final boolean f() {
        int size;
        ArrayList arrayListM;
        int i2;
        boolean z;
        b bVar = this;
        hh6 hh6Var = bVar.c;
        if (hh6Var != null) {
            arrayListM = hh6Var.m();
            size = arrayListM.size();
        } else {
            size = 0;
            arrayListM = null;
        }
        int i3 = bVar.q;
        int i4 = bVar.p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) bVar.f433h;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= size) {
                break;
            }
            qh6 qh6Var = (qh6) arrayListM.get(i5);
            int i8 = qh6Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (bVar.r && qh6Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (bVar.m && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = bVar.s;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            qh6 qh6Var2 = (qh6) arrayListM.get(i10);
            int i12 = qh6Var2.y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = qh6Var2.b;
            if (z3) {
                View viewA = bVar.a(qh6Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                qh6Var2.g(z);
            } else {
                if ((i12 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i13);
                    boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = bVar.a(qh6Var2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i4 -= measuredWidth2;
                        if (i11 == 0) {
                            i11 = measuredWidth2;
                        }
                        z5 &= i4 + i11 > 0;
                    }
                    if (z5 && i13 != 0) {
                        sparseBooleanArray.put(i13, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i13, false);
                        for (int i14 = 0; i14 < i10; i14++) {
                            qh6 qh6Var3 = (qh6) arrayListM.get(i14);
                            if (qh6Var3.b == i13) {
                                if ((qh6Var3.x & 32) == 32) {
                                    i9++;
                                }
                                qh6Var3.g(false);
                            }
                        }
                    }
                    if (z5) {
                        i9--;
                    }
                    qh6Var2.g(z5);
                } else {
                    qh6Var2.g(false);
                }
                i10++;
                i2 = 2;
                bVar = this;
                z = true;
            }
            i10++;
            i2 = 2;
            bVar = this;
            z = true;
        }
        return z;
    }

    public final boolean h() {
        Object obj;
        s5 s5Var = this.v;
        if (s5Var != null && (obj = this.f433h) != null) {
            ((View) obj).removeCallbacks(s5Var);
            this.v = null;
            return true;
        }
        q5 q5Var = this.t;
        if (q5Var == null) {
            return false;
        }
        if (q5Var.b()) {
            q5Var.f4633i.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        boolean z;
        if (k0aVar.hasVisibleItems()) {
            k0a k0aVar2 = k0aVar;
            while (true) {
                hh6 hh6Var = k0aVar2.z;
                if (hh6Var == this.c) {
                    break;
                }
                k0aVar2 = (k0a) hh6Var;
            }
            qh6 qh6Var = k0aVar2.A;
            ViewGroup viewGroup = (ViewGroup) this.f433h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    if ((childAt instanceof ei6) && ((ei6) childAt).getItemData() == qh6Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                this.y = k0aVar.A.a;
                int size = k0aVar.f.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = k0aVar.getItem(i3);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i3++;
                }
                q5 q5Var = new q5(this, this.b, k0aVar, view);
                this.u = q5Var;
                q5Var.g = z;
                wh6 wh6Var = q5Var.f4633i;
                if (wh6Var != null) {
                    wh6Var.p(z);
                }
                q5 q5Var2 = this.u;
                if (!q5Var2.b()) {
                    if (q5Var2.e == null) {
                        j2b.h("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    q5Var2.d(0, 0, false, false);
                }
                bi6 bi6Var = this.e;
                if (bi6Var != null) {
                    bi6Var.I(k0aVar);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
        int i2;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i2 = ((ActionMenuPresenter$SavedState) parcelable).openSubMenuId) > 0 && (menuItemFindItem = this.c.findItem(i2)) != null) {
            i((k0a) menuItemFindItem.getSubMenu());
        }
    }

    @Override // defpackage.ci6
    public final void l(Context context, hh6 hh6Var) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = hh6Var;
        Resources resources = context.getResources();
        if (!this.n) {
            this.m = true;
        }
        int i2 = 2;
        this.o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i4 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
            i2 = 5;
        } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
            i2 = 4;
        } else if (i3 >= 360) {
            i2 = 3;
        }
        this.q = i2;
        int measuredWidth = this.o;
        if (this.m) {
            if (this.j == null) {
                t5 t5Var = new t5(this, this.a);
                this.j = t5Var;
                if (this.l) {
                    t5Var.setImageDrawable(this.k);
                    this.k = null;
                    this.l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.j.getMeasuredWidth();
        } else {
            this.j = null;
        }
        this.p = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean m() {
        q5 q5Var = this.t;
        return q5Var != null && q5Var.b();
    }

    public final boolean n() {
        hh6 hh6Var;
        int i2 = 0;
        if (this.m && !m() && (hh6Var = this.c) != null && this.f433h != null && this.v == null) {
            hh6Var.j();
            if (!hh6Var.j.isEmpty()) {
                s5 s5Var = new s5(i2, this, new q5(this, this.b, this.c, this.j));
                this.v = s5Var;
                ((View) this.f433h).post(s5Var);
                return true;
            }
        }
        return false;
    }
}
