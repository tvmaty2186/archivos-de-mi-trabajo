package com.newleaf.app.android.victor.login.email;

import android.widget.TextView;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import defpackage.b63;
import defpackage.b8;
import defpackage.f73;
import defpackage.hya;
import defpackage.j63;
import defpackage.ji1;
import defpackage.jx3;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m7;
import defpackage.p7;
import defpackage.u7;
import defpackage.w7b;
import defpackage.w9;
import defpackage.xxa;
import defpackage.y02;
import defpackage.yv8;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w7b b;
    public final /* synthetic */ BaseVMActivity c;

    public /* synthetic */ a(w7b w7bVar, BaseVMActivity baseVMActivity, int i2) {
        this.a = i2;
        this.b = w7bVar;
        this.c = baseVMActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BaseVMActivity baseVMActivity = this.c;
        w7b w7bVar = this.b;
        switch (i2) {
            case 0:
                m7 m7Var = (m7) w7bVar;
                EmailBindingAccountActivity emailBindingAccountActivity = (EmailBindingAccountActivity) baseVMActivity;
                int i3 = EmailBindingAccountActivity.F;
                String strJ = y02.j(m7Var.s);
                boolean z = ji1.z(strJ);
                if (!z) {
                    TextView textView = m7Var.z;
                    textView.getClass();
                    textView.setVisibility(0);
                }
                String strJ2 = y02.j(m7Var.t);
                boolean zA = ji1.A(strJ2);
                if (!zA) {
                    TextView textView2 = m7Var.B;
                    textView2.getClass();
                    textView2.setVisibility(0);
                }
                String strQ0 = xxa.a.q0();
                lt8.a.Y("send_verification_click", strJ, strQ0 != null ? strQ0 : "", ((b63) emailBindingAccountActivity.D()).f320h);
                if (z && zA) {
                    b63 b63Var = (b63) emailBindingAccountActivity.D();
                    strJ2.getClass();
                    ki1.C(hya.L(b63Var), null, null, new EmailBindingAccountViewModel$sendEmailCode$1(strJ, b63Var, null), 3);
                }
                break;
            case 1:
                EmailCodeVerifyActivity emailCodeVerifyActivity = (EmailCodeVerifyActivity) baseVMActivity;
                int i4 = EmailCodeVerifyActivity.F;
                String code = ((p7) w7bVar).r.getCode();
                int i5 = ((j63) emailCodeVerifyActivity.D()).f3372h;
                if (i5 == 1) {
                    j63 j63Var = (j63) emailCodeVerifyActivity.D();
                    String str = ((j63) emailCodeVerifyActivity.D()).f3373i;
                    String str2 = ((j63) emailCodeVerifyActivity.D()).j;
                    str.getClass();
                    str2.getClass();
                    code.getClass();
                    ki1.C(hya.L(j63Var), null, null, new EmailCodeVerifyViewModel$emailRegister$1(str, str2, code, j63Var, null), 3);
                    lt8.a.Z("verify_click", ((j63) emailCodeVerifyActivity.D()).f3373i);
                } else if (i5 == 2) {
                    j63 j63Var2 = (j63) emailCodeVerifyActivity.D();
                    String str3 = ((j63) emailCodeVerifyActivity.D()).f3373i;
                    String str4 = ((j63) emailCodeVerifyActivity.D()).j;
                    str3.getClass();
                    str4.getClass();
                    code.getClass();
                    ki1.C(hya.L(j63Var2), null, null, new EmailCodeVerifyViewModel$emailBindAccount$1(str3, str4, code, j63Var2, null), 3);
                    String strQ1 = xxa.a.q0();
                    lt8.a.Y("bind_email_click", ((j63) emailCodeVerifyActivity.D()).f3373i, strQ1 != null ? strQ1 : "", ((j63) emailCodeVerifyActivity.D()).k);
                } else if (i5 == 3) {
                    j63 j63Var3 = (j63) emailCodeVerifyActivity.D();
                    String str5 = ((j63) emailCodeVerifyActivity.D()).f3373i;
                    str5.getClass();
                    code.getClass();
                    ki1.C(hya.L(j63Var3), null, null, new EmailCodeVerifyViewModel$checkEmailCode$1(str5, code, j63Var3, null), 3);
                    lt8.a.Z("verify_click", ((j63) emailCodeVerifyActivity.D()).f3373i);
                }
                break;
            case 2:
                u7 u7Var = (u7) w7bVar;
                EmailSignUpActivity emailSignUpActivity = (EmailSignUpActivity) baseVMActivity;
                int i6 = EmailSignUpActivity.F;
                String strJ3 = y02.j(u7Var.s);
                boolean z2 = ji1.z(strJ3);
                if (!z2) {
                    TextView textView3 = u7Var.y;
                    textView3.getClass();
                    textView3.setVisibility(0);
                }
                boolean zA2 = ji1.A(StringsKt.x0(u7Var.t.getEditableText().toString()).toString());
                if (!zA2) {
                    TextView textView4 = u7Var.A;
                    textView4.getClass();
                    textView4.setVisibility(0);
                }
                if (z2 && zA2) {
                    f73 f73Var = (f73) emailSignUpActivity.D();
                    strJ3.getClass();
                    ki1.C(hya.L(f73Var), null, null, new EmailSignUpViewModel$sendEmailCode$1(strJ3, 1, f73Var, null), 3);
                    lt8.a.Z("send_verification_click", strJ3);
                }
                break;
            case 3:
                b8 b8Var = (b8) w7bVar;
                ForgetEmailPasswordActivity forgetEmailPasswordActivity = (ForgetEmailPasswordActivity) baseVMActivity;
                int i7 = ForgetEmailPasswordActivity.F;
                String strJ4 = y02.j(b8Var.r);
                if (!ji1.z(strJ4)) {
                    TextView textView5 = b8Var.v;
                    textView5.getClass();
                    textView5.setVisibility(0);
                } else {
                    jx3 jx3Var = (jx3) forgetEmailPasswordActivity.D();
                    strJ4.getClass();
                    ki1.C(hya.L(jx3Var), null, null, new ForgetEmailPasswordViewModel$sendEmailCode$1(strJ4, jx3Var, null), 3);
                    lt8.a.Z("send_verification_click", strJ4);
                }
                break;
            default:
                w9 w9Var = (w9) w7bVar;
                ResetEmailPasswordActivity resetEmailPasswordActivity = (ResetEmailPasswordActivity) baseVMActivity;
                int i8 = ResetEmailPasswordActivity.F;
                String strJ5 = y02.j(w9Var.s);
                if (!ji1.A(strJ5)) {
                    TextView textView6 = w9Var.w;
                    textView6.getClass();
                    textView6.setVisibility(0);
                } else {
                    yv8 yv8Var = (yv8) resetEmailPasswordActivity.D();
                    String str6 = ((yv8) resetEmailPasswordActivity.D()).f4663h;
                    String str7 = ((yv8) resetEmailPasswordActivity.D()).f4664i;
                    str6.getClass();
                    strJ5.getClass();
                    str7.getClass();
                    ki1.C(hya.L(yv8Var), null, null, new ResetEmailPasswordViewModel$changeEmailPassword$1(str6, strJ5, str7, yv8Var, null), 3);
                }
                break;
        }
        return Unit.a;
    }
}
