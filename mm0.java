package defpackage;

import com.newleaf.app.android.victor.login.phone.BindPhoneActivity;
import com.newleaf.app.android.victor.login.phone.viewmodel.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mm0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindPhoneActivity b;

    public /* synthetic */ mm0(BindPhoneActivity bindPhoneActivity, int i2) {
        this.a = i2;
        this.b = bindPhoneActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BindPhoneActivity bindPhoneActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = BindPhoneActivity.I;
                if (bindPhoneActivity.d0()) {
                    b bVar = (b) bindPhoneActivity.D();
                    String strI = js1.i(bindPhoneActivity.Q(), "@", bindPhoneActivity.S());
                    String strU = bindPhoneActivity.U();
                    if (strU == null) {
                        strU = "";
                    }
                    bVar.p(strI, strU);
                }
                break;
            default:
                int i4 = BindPhoneActivity.I;
                bindPhoneActivity.finish();
                break;
        }
        return Unit.a;
    }
}
