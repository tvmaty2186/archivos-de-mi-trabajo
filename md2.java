package defpackage;

import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountActivityV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class md2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeleteAccountConfirmFragmentV2 b;

    public /* synthetic */ md2(DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2, int i2) {
        this.a = i2;
        this.b = deleteAccountConfirmFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2 = this.b;
        switch (i2) {
            case 0:
                FragmentActivity activity = deleteAccountConfirmFragmentV2.getActivity();
                DeleteAccountActivityV2 deleteAccountActivityV2 = activity instanceof DeleteAccountActivityV2 ? (DeleteAccountActivityV2) activity : null;
                if (deleteAccountActivityV2 != null) {
                    deleteAccountActivityV2.L();
                }
                break;
            case 1:
                deleteAccountConfirmFragmentV2.v().n();
                break;
            default:
                deleteAccountConfirmFragmentV2.v();
                b.p("sub_manage_click", "delete_double_check", "main_page", null, null);
                break;
        }
        return Unit.a;
    }
}
