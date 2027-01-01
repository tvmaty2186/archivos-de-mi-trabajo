package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity;
import defpackage.hya;
import defpackage.j63;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f63 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailCodeVerifyActivity b;

    public /* synthetic */ f63(EmailCodeVerifyActivity emailCodeVerifyActivity, int i2) {
        this.a = i2;
        this.b = emailCodeVerifyActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        final EmailCodeVerifyActivity emailCodeVerifyActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailCodeVerifyActivity.F;
                ((v69) obj).getClass();
                ((p7) emailCodeVerifyActivity.C()).q.setBackground(EmailCodeVerifyActivity.K());
                break;
            case 1:
                Lazy lazy = emailCodeVerifyActivity.E;
                UIStatus uIStatus = (UIStatus) obj;
                int i4 = EmailCodeVerifyActivity.F;
                int i5 = uIStatus == null ? -1 : i63.$EnumSwitchMapping$0[uIStatus.ordinal()];
                if (i5 == 1) {
                    ((xw5) lazy.getValue()).show();
                } else if (i5 == 2) {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            case 2:
                u23 u23Var = (u23) obj;
                int i6 = EmailCodeVerifyActivity.F;
                u23Var.getClass();
                u23Var.a(pq1.getColor(emailCodeVerifyActivity, R.color.white));
                break;
            default:
                u23 u23Var2 = (u23) obj;
                int i7 = EmailCodeVerifyActivity.F;
                u23Var2.getClass();
                u23Var2.a(pq1.getColor(emailCodeVerifyActivity, R.color.color_e52e2e));
                Function0 function0 = new Function0() { // from class: com.newleaf.app.android.victor.login.email.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i8 = EmailCodeVerifyActivity.F;
                        EmailCodeVerifyActivity emailCodeVerifyActivity2 = emailCodeVerifyActivity;
                        int i9 = ((j63) emailCodeVerifyActivity2.D()).f3372h;
                        int i10 = 1;
                        if (i9 != 1) {
                            i10 = 2;
                            if (i9 == 2) {
                                String strQ0 = xxa.a.q0();
                                if (strQ0 == null) {
                                    strQ0 = "";
                                }
                                lt8.a.Y("send_verification_click", ((j63) emailCodeVerifyActivity2.D()).f3373i, strQ0, ((j63) emailCodeVerifyActivity2.D()).k);
                            } else if (i9 != 3) {
                                i10 = 0;
                            } else {
                                lt8.a.Z("send_verification_click", ((j63) emailCodeVerifyActivity2.D()).f3373i);
                                i10 = 3;
                            }
                        } else {
                            lt8.a.Z("send_verification_click", ((j63) emailCodeVerifyActivity2.D()).f3373i);
                        }
                        j63 j63Var = (j63) emailCodeVerifyActivity2.D();
                        String str = ((j63) emailCodeVerifyActivity2.D()).f3373i;
                        str.getClass();
                        ki1.C(hya.L(j63Var), null, null, new EmailCodeVerifyViewModel$sendEmailCode$1(str, i10, j63Var, null), 3);
                        return Unit.a;
                    }
                };
                u23Var2.c = true;
                u23Var2.d = function0;
                break;
        }
        return Unit.a;
    }
}
