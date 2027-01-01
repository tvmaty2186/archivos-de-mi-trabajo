package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class nd2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeleteAccountConfirmFragmentV2 b;

    public /* synthetic */ nd2(DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2, int i2) {
        this.a = i2;
        this.b = deleteAccountConfirmFragmentV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        int i3 = this.a;
        DeleteAccountConfirmFragmentV2 deleteAccountConfirmFragmentV2 = this.b;
        switch (i3) {
            case 0:
                UIStatus uIStatus = (UIStatus) obj;
                i2 = uIStatus != null ? sd2.$EnumSwitchMapping$0[uIStatus.ordinal()] : -1;
                if (i2 == 1) {
                    ((iz3) deleteAccountConfirmFragmentV2.k()).q.k();
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        ((iz3) deleteAccountConfirmFragmentV2.k()).q.h();
                    } else if (i2 == 4) {
                        ((iz3) deleteAccountConfirmFragmentV2.k()).q.i();
                    }
                } else if (deleteAccountConfirmFragmentV2.v().m.isEmpty()) {
                    ((iz3) deleteAccountConfirmFragmentV2.k()).q.i();
                } else {
                    ((iz3) deleteAccountConfirmFragmentV2.k()).q.f();
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                boolean z = num.intValue() <= 0;
                ((iz3) deleteAccountConfirmFragmentV2.k()).t.setEnabled(z);
                ((iz3) deleteAccountConfirmFragmentV2.k()).t.setText(z ? deleteAccountConfirmFragmentV2.getString(R.string.confirm_deletion) : deleteAccountConfirmFragmentV2.getString(R.string.confirm_deletion_d, num));
                break;
            case 2:
                UIStatus uIStatus2 = (UIStatus) obj;
                i2 = uIStatus2 != null ? sd2.$EnumSwitchMapping$0[uIStatus2.ordinal()] : -1;
                if (i2 == 1) {
                    deleteAccountConfirmFragmentV2.w(true);
                } else if (i2 != 4) {
                    deleteAccountConfirmFragmentV2.w(false);
                } else {
                    deleteAccountConfirmFragmentV2.w(false);
                    rea.g(R.string.network_exception_des);
                }
                break;
            case 3:
                w childFragmentManager = deleteAccountConfirmFragmentV2.getChildFragmentManager();
                childFragmentManager.getClass();
                if (!childFragmentManager.J && !childFragmentManager.N()) {
                    Fragment fragmentD = childFragmentManager.D("DeleteAccountConfirmDialog");
                    if ((fragmentD instanceof DeleteAccountConfirmDialog ? (DeleteAccountConfirmDialog) fragmentD : null) == null) {
                        new DeleteAccountConfirmDialog().show(childFragmentManager, "DeleteAccountConfirmDialog");
                    }
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                deleteAccountConfirmFragmentV2.v();
                b.p(str, "delete_double_check", "excessive_popup", null, null);
                break;
        }
        return Unit.a;
    }
}
