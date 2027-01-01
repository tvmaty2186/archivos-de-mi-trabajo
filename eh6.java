package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eh6 extends BaseAdapter {
    public final hh6 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public eh6(hh6 hh6Var, LayoutInflater layoutInflater, boolean z, int i2) {
        this.d = z;
        this.e = layoutInflater;
        this.a = hh6Var;
        this.f = i2;
        a();
    }

    public final void a() {
        hh6 hh6Var = this.a;
        qh6 qh6Var = hh6Var.v;
        if (qh6Var != null) {
            hh6Var.j();
            ArrayList arrayList = hh6Var.j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((qh6) arrayList.get(i2)) == qh6Var) {
                    this.b = i2;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final qh6 getItem(int i2) {
        ArrayList arrayListM;
        boolean z = this.d;
        hh6 hh6Var = this.a;
        if (z) {
            hh6Var.j();
            arrayListM = hh6Var.j;
        } else {
            arrayListM = hh6Var.m();
        }
        int i3 = this.b;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (qh6) arrayListM.get(i2);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM;
        boolean z = this.d;
        hh6 hh6Var = this.a;
        if (z) {
            hh6Var.j();
            arrayListM = hh6Var.j;
        } else {
            arrayListM = hh6Var.m();
        }
        return this.b < 0 ? arrayListM.size() : arrayListM.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i3 = getItem(i2).b;
        int i4 = i2 - 1;
        int i5 = i4 >= 0 ? getItem(i4).b : i3;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.n() && i3 != i5) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        ei6 ei6Var = (ei6) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        ei6Var.c(getItem(i2));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
