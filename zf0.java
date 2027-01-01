package defpackage;

import androidx.appcompat.widget.AppCompatEditText;
import com.newleaf.app.android.victor.login.phone.bean.PhoneLoginState;
import com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.viewmodel.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zf0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BasePhoneLoginActivity b;

    public /* synthetic */ zf0(BasePhoneLoginActivity basePhoneLoginActivity, int i2) {
        this.a = i2;
        this.b = basePhoneLoginActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BasePhoneLoginActivity basePhoneLoginActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = BasePhoneLoginActivity.G;
                return new xw5(basePhoneLoginActivity);
            case 1:
                int i4 = BasePhoneLoginActivity.G;
                return new mo9(basePhoneLoginActivity);
            case 2:
                int i5 = BasePhoneLoginActivity.G;
                basePhoneLoginActivity.finish();
                return Unit.a;
            case 3:
                int i6 = BasePhoneLoginActivity.G;
                AppCompatEditText appCompatEditTextY = basePhoneLoginActivity.Y();
                if (appCompatEditTextY != null) {
                    basePhoneLoginActivity.b0(appCompatEditTextY);
                }
                return Unit.a;
            case 4:
                int i7 = BasePhoneLoginActivity.G;
                AppCompatEditText appCompatEditTextW = basePhoneLoginActivity.W();
                if (appCompatEditTextW != null) {
                    basePhoneLoginActivity.b0(appCompatEditTextW);
                }
                return Unit.a;
            default:
                int i8 = BasePhoneLoginActivity.G;
                a aVar = (a) basePhoneLoginActivity.D();
                String strQ = basePhoneLoginActivity.Q();
                String strS = basePhoneLoginActivity.S();
                if (strS == null) {
                    strS = "";
                }
                boolean zM = aVar.m(strQ, strS);
                if (!zM) {
                    aVar.k.setValue(PhoneLoginState.PHONE_ERROR);
                }
                if (!zM) {
                    return Unit.a;
                }
                a.o((a) basePhoneLoginActivity.D(), "get_code", ((a) basePhoneLoginActivity.D()).n, basePhoneLoginActivity.T(), basePhoneLoginActivity.S(), 48);
                a aVar2 = (a) basePhoneLoginActivity.D();
                String strQ2 = basePhoneLoginActivity.Q();
                if (strQ2 == null) {
                    strQ2 = "";
                }
                String strS2 = basePhoneLoginActivity.S();
                aVar2.k(strQ2, strS2 != null ? strS2 : "", basePhoneLoginActivity.T());
                return Unit.a;
        }
    }
}
