package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.BillFilterInfo;
import com.newleaf.app.android.victor.bean.BillFilterOptionInfo;
import com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zk0 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ BillRecordFilterDialog a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk0(BillRecordFilterDialog billRecordFilterDialog) {
        super(null, 4, R.layout.item_bill_record_filter_item_layout);
        this.a = billRecordFilterDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(QuickMultiTypeViewHolder2.Holder holder, BillFilterInfo billFilterInfo) {
        holder.getClass();
        billFilterInfo.getClass();
        ((j65) holder.getDataBinding()).r.setText(billFilterInfo.getFilterName());
        q adapter = ((j65) holder.getDataBinding()).q.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<BillFilterOptionInfo> options = billFilterInfo.getOptions();
            if (options == null) {
                options = new ArrayList<>();
            }
            observableListMultiTypeAdapter.setItems(options);
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final /* bridge */ /* synthetic */ void onBindViewHolder(c0 c0Var, Object obj) {
        a((QuickMultiTypeViewHolder2.Holder) c0Var, (BillFilterInfo) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        j65 j65Var = (j65) holderOnCreateViewHolder.getDataBinding();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        BillRecordFilterDialog billRecordFilterDialog = this.a;
        observableListMultiTypeAdapter.register(BillFilterOptionInfo.class, (ItemViewDelegate) new yk0(billRecordFilterDialog.getViewLifecycleOwner(), 4, R.layout.item_bill_record_filter_option_layout));
        j65Var.q.setAdapter(observableListMultiTypeAdapter);
        RecyclerView recyclerView = j65Var.q;
        recyclerView.setLayoutManager(new GridLayoutManager(billRecordFilterDialog.getContext(), billRecordFilterDialog.f2309i));
        lb0.Y(recyclerView, new ql9(0, z69.a(8.0f), z69.a(8.0f), 0, 0, 0, null, Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        return holderOnCreateViewHolder;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    public final /* bridge */ /* synthetic */ void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, Object obj) {
        a(holder, (BillFilterInfo) obj);
    }
}
