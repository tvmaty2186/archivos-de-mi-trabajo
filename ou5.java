package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ou5 implements ci6, AdapterView.OnItemClickListener {
    public Context a;
    public LayoutInflater b;
    public hh6 c;
    public ExpandedMenuView d;
    public bi6 e;
    public nu5 f;

    public ou5(Context context) {
        this.a = context;
        this.b = LayoutInflater.from(context);
    }

    public final nu5 a() {
        if (this.f == null) {
            this.f = new nu5(this);
        }
        return this.f;
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
        bi6 bi6Var = this.e;
        if (bi6Var != null) {
            bi6Var.b(hh6Var, z);
        }
    }

    @Override // defpackage.ci6
    public final void c(bi6 bi6Var) {
        this.e = bi6Var;
    }

    @Override // defpackage.ci6
    public final Parcelable d() {
        if (this.d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // defpackage.ci6
    public final void e(boolean z) {
        nu5 nu5Var = this.f;
        if (nu5Var != null) {
            nu5Var.notifyDataSetChanged();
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
        return 0;
    }

    public final fi6 h(ViewGroup viewGroup) {
        if (this.d == null) {
            this.d = (ExpandedMenuView) this.b.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false);
            if (this.f == null) {
                this.f = new nu5(this);
            }
            this.d.setAdapter((ListAdapter) this.f);
            this.d.setOnItemClickListener(this);
        }
        return this.d;
    }

    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        if (!k0aVar.hasVisibleItems()) {
            return false;
        }
        ih6 ih6Var = new ih6();
        ih6Var.a = k0aVar;
        di diVar = new di(k0aVar.a);
        ou5 ou5Var = new ou5(diVar.getContext());
        ih6Var.c = ou5Var;
        ou5Var.e = ih6Var;
        k0aVar.b(ou5Var);
        nu5 nu5VarA = ih6Var.c.a();
        zh zhVar = diVar.a;
        zhVar.o = nu5VarA;
        zhVar.p = ih6Var;
        View view = k0aVar.o;
        if (view != null) {
            zhVar.e = view;
        } else {
            zhVar.c = k0aVar.n;
            diVar.setTitle(k0aVar.m);
        }
        zhVar.m = ih6Var;
        ei eiVarCreate = diVar.create();
        ih6Var.b = eiVarCreate;
        eiVarCreate.setOnDismissListener(ih6Var);
        WindowManager.LayoutParams attributes = ih6Var.b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        ih6Var.b.show();
        bi6 bi6Var = this.e;
        if (bi6Var == null) {
            return true;
        }
        bi6Var.I(k0aVar);
        return true;
    }

    @Override // defpackage.ci6
    public final boolean j(qh6 qh6Var) {
        return false;
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // defpackage.ci6
    public final void l(Context context, hh6 hh6Var) {
        if (this.a != null) {
            this.a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        this.c = hh6Var;
        nu5 nu5Var = this.f;
        if (nu5Var != null) {
            nu5Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        this.c.r(this.f.getItem(i2), this, 0);
    }
}
