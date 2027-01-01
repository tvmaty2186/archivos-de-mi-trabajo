package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.store.StoreSkuTitle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ox9 extends QuickMultiTypeViewHolder2 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        StoreSkuTitle storeSkuTitle = (StoreSkuTitle) obj;
        holder.getClass();
        storeSkuTitle.getClass();
        super.onBindViewHolder(holder, storeSkuTitle);
        ((ie5) holder.getDataBinding()).q.setText(storeSkuTitle.getTitle());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        TextView textView = ((ie5) holderOnCreateViewHolder.getDataBinding()).q;
        textView.getClass();
        w34.N(textView, null);
        return holderOnCreateViewHolder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        StoreSkuTitle storeSkuTitle = (StoreSkuTitle) obj;
        holder.getClass();
        storeSkuTitle.getClass();
        super.onBindViewHolder(holder, storeSkuTitle);
        ((ie5) holder.getDataBinding()).q.setText(storeSkuTitle.getTitle());
    }
}
