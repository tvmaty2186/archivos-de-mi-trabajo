package defpackage;

import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountNoticeInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pd2 extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ DeleteAccountConfirmFragmentV2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd2(DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2) {
        super(deleteAccountConfirmFragmentV2, 0, R.layout.item_delete_account_confirm_info_v2);
        this.a = deleteAccountConfirmFragmentV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ud2 ud2Var) {
        holder.getClass();
        ud2Var.getClass();
        q75 q75Var = (q75) holder.getDataBinding();
        AppCompatTextView appCompatTextView = q75Var.r;
        DeleteAccountNoticeInfo deleteAccountNoticeInfo = ud2Var.a;
        String title = deleteAccountNoticeInfo.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        AppCompatTextView appCompatTextView2 = q75Var.q;
        appCompatTextView2.getClass();
        DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2 = this.a;
        tv.g(deleteAccountConfirmFragmentV2, appCompatTextView2, deleteAccountNoticeInfo, new md2(deleteAccountConfirmFragmentV2, 2));
    }
}
