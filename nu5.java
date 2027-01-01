package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nu5 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ ou5 b;

    public nu5(ou5 ou5Var) {
        this.b = ou5Var;
        a();
    }

    public final void a() {
        hh6 hh6Var = this.b.c;
        qh6 qh6Var = hh6Var.v;
        if (qh6Var != null) {
            hh6Var.j();
            ArrayList arrayList = hh6Var.j;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((qh6) arrayList.get(i2)) == qh6Var) {
                    this.a = i2;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final qh6 getItem(int i2) {
        hh6 hh6Var = this.b.c;
        hh6Var.j();
        ArrayList arrayList = hh6Var.j;
        int i3 = this.a;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return (qh6) arrayList.get(i2);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        hh6 hh6Var = this.b.c;
        hh6Var.j();
        int size = hh6Var.j.size();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((ei6) view).c(getItem(i2));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
