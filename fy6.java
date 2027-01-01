package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.internal.ParcelableSparseArray;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fy6 implements ci6 {
    public int A;
    public NavigationMenuView a;
    public LinearLayout b;
    public hh6 c;
    public int d;
    public xx6 e;
    public LayoutInflater f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f2809h;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public RippleDrawable n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public int y;
    public int z;
    public int g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2810i = 0;
    public boolean j = true;
    public boolean x = true;
    public int B = -1;
    public final g5 C = new g5(this, 5);

    @Override // defpackage.ci6
    public final Parcelable d() {
        qh6 qh6Var;
        View actionView;
        Bundle bundle = new Bundle();
        if (this.a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        xx6 xx6Var = this.e;
        if (xx6Var != null) {
            ArrayList arrayList = xx6Var.f4600i;
            Bundle bundle2 = new Bundle();
            qh6 qh6Var2 = xx6Var.j;
            if (qh6Var2 != null) {
                bundle2.putInt("android:menu:checked", qh6Var2.a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                zx6 zx6Var = (zx6) arrayList.get(i2);
                if ((zx6Var instanceof by6) && (actionView = (qh6Var = ((by6) zx6Var).a).getActionView()) != null) {
                    ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                    actionView.saveHierarchyState(parcelableSparseArray);
                    sparseArray2.put(qh6Var.a, parcelableSparseArray);
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.b != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // defpackage.ci6
    public final void e(boolean z) {
        xx6 xx6Var = this.e;
        if (xx6Var != null) {
            xx6Var.a();
            xx6Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ci6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.ci6
    public final boolean g(qh6 qh6Var) {
        return false;
    }

    @Override // defpackage.ci6
    public final int getId() {
        return this.d;
    }

    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        return false;
    }

    @Override // defpackage.ci6
    public final boolean j(qh6 qh6Var) {
        return false;
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
        qh6 qh6Var;
        View actionView;
        ParcelableSparseArray parcelableSparseArray;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                xx6 xx6Var = this.e;
                ArrayList arrayList = xx6Var.f4600i;
                int i2 = bundle2.getInt("android:menu:checked", 0);
                if (i2 != 0) {
                    xx6Var.k = true;
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        zx6 zx6Var = (zx6) arrayList.get(i3);
                        if (zx6Var instanceof by6) {
                            qh6 qh6Var2 = ((by6) zx6Var).a;
                            if (qh6Var2.a == i2) {
                                xx6Var.b(qh6Var2);
                                break;
                            }
                        }
                    }
                    xx6Var.k = false;
                    xx6Var.a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        zx6 zx6Var2 = (zx6) arrayList.get(i4);
                        if ((zx6Var2 instanceof by6) && (actionView = (qh6Var = ((by6) zx6Var2).a).getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray2.get(qh6Var.a)) != null) {
                            actionView.restoreHierarchyState(parcelableSparseArray);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // defpackage.ci6
    public final void l(Context context, hh6 hh6Var) {
        this.f = LayoutInflater.from(context);
        this.c = hh6Var;
        this.A = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
    }
}
