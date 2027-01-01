package defpackage;

import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ce2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder b;
    public final /* synthetic */ DeleteAccountReasonFragmentV2 c;

    public /* synthetic */ ce2(QuickMultiTypeViewHolder2.Holder holder, DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2, int i2) {
        this.a = i2;
        this.b = holder;
        this.c = deleteAccountReasonFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = this.c;
        QuickMultiTypeViewHolder2.Holder holder = this.b;
        switch (i2) {
            case 0:
                int bindingAdapterPosition = holder.getBindingAdapterPosition();
                if (bindingAdapterPosition != -1) {
                    deleteAccountReasonFragmentV2.w().q(bindingAdapterPosition);
                }
                break;
            default:
                int bindingAdapterPosition2 = holder.getBindingAdapterPosition();
                if (bindingAdapterPosition2 != -1) {
                    deleteAccountReasonFragmentV2.w().q(bindingAdapterPosition2);
                }
                break;
        }
        return Unit.a;
    }
}
