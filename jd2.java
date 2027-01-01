package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountActivityV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmFragmentV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class jd2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DeleteAccountActivityV2 b;

    public /* synthetic */ jd2(DeleteAccountActivityV2 deleteAccountActivityV2, int i2) {
        this.a = i2;
        this.b = deleteAccountActivityV2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        DeleteAccountActivityV2 deleteAccountActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = DeleteAccountActivityV2.E;
                ((vd7) obj).getClass();
                if (deleteAccountActivityV2.getSupportFragmentManager().C(R.id.delete_account_fragment_container) instanceof DeleteAccountConfirmFragmentV2) {
                    deleteAccountActivityV2.L();
                } else {
                    deleteAccountActivityV2.finish();
                }
                break;
            case 1:
                int i4 = DeleteAccountActivityV2.E;
                deleteAccountActivityV2.K();
                break;
            case 2:
                Integer num = (Integer) obj;
                int i5 = DeleteAccountActivityV2.E;
                if (num != null && num.intValue() == 1) {
                    deleteAccountActivityV2.finish();
                } else if (num != null && num.intValue() == 2) {
                    rea.g(R.string.network_exception_des);
                } else if (num != null) {
                    int i6 = 3;
                    if (num.intValue() == 3) {
                        new wd2(deleteAccountActivityV2, new jd2(deleteAccountActivityV2, i6)).show();
                    }
                }
                break;
            default:
                String str = (String) obj;
                int i7 = DeleteAccountActivityV2.E;
                str.getClass();
                b.p(str, "delete_double_check", "excessive_popup", null, null);
                break;
        }
        return Unit.a;
    }
}
