package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fe2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ DeleteAccountReasonFragmentV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe2(DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2) {
        super(deleteAccountReasonFragmentV2, 0, R.layout.item_delete_account_reason_v2);
        this.a = deleteAccountReasonFragmentV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, he2 he2Var) {
        holder.getClass();
        he2Var.getClass();
        u75 u75Var = (u75) holder.getDataBinding();
        u75Var.r.setText(he2Var.b);
        u75Var.q.setImageResource(he2Var.c ? R.drawable.ic_delete_account_reason_selected : R.drawable.ic_delete_account_reason_unselected);
        goa.n(new ce2(holder, this.a, 1), u75Var.d);
    }
}
