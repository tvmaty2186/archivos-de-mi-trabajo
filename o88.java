package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o88 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3785i = new ArrayList();
    public final tp8 j = new tp8();

    public final void a(List list) {
        list.getClass();
        ArrayList arrayList = this.f3785i;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f3785i.size();
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        c0Var.getClass();
        n88 n88Var = (n88) c0Var;
        Object obj = this.f3785i.get(i2);
        obj.getClass();
        v88 v88Var = (v88) obj;
        n88Var.c.q.setBackgroundResource(v88Var.b);
        u88 u88Var = n88Var.d;
        List list = v88Var.a;
        u88Var.getClass();
        list.getClass();
        ArrayList arrayList = (ArrayList) u88Var.j;
        arrayList.clear();
        arrayList.addAll(list);
        u88Var.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        viewGroup.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i3 = gd5.s;
        gd5 gd5Var = (gd5) z02.c(layoutInflaterFrom, R.layout.item_profile_list_group, viewGroup, false);
        gd5Var.getClass();
        return new n88(gd5Var, this.j);
    }
}
