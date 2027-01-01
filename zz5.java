package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.login.LoginNewActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zz5 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ LoginNewActivity a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz5(LoginNewActivity loginNewActivity) {
        super(loginNewActivity, 4, R.layout.item_other_login_channel_layout);
        this.a = loginNewActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, rz5 rz5Var) {
        holder.getClass();
        rz5Var.getClass();
        ArrayList arrayList = rz5Var.k;
        q adapter = ((yb5) holder.getDataBinding()).q.getAdapter();
        if (adapter == null || !(adapter instanceof ObservableListMultiTypeAdapter)) {
            return;
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = (ObservableListMultiTypeAdapter) adapter;
        observableListMultiTypeAdapter.setItems(arrayList);
        observableListMultiTypeAdapter.notifyItemRangeChanged(0, arrayList.size());
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (rz5) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        RecyclerView recyclerView = ((yb5) holderOnCreateViewHolder.getDataBinding()).q;
        recyclerView.getClass();
        int i2 = LoginNewActivity.L;
        LoginNewActivity loginNewActivity = this.a;
        xz5 xz5Var = new xz5(loginNewActivity);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(loginNewActivity, 0, false);
        lb0.h(recyclerView);
        lb0.Y(recyclerView, new ql9(goa.e(10.0f), 0, 0, 0, 0, 0, cd1.e(0), 62));
        recyclerView.setLayoutManager(linearLayoutManager);
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(pz5.class, (ItemViewDelegate) xz5Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (rz5) obj);
    }
}
