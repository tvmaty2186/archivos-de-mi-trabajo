package com.newleaf.app.android.victor.login.email;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.bxb;
import defpackage.hya;
import defpackage.j63;
import defpackage.ki1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j63 b;

    public /* synthetic */ d(j63 j63Var, int i2) {
        this.a = i2;
        this.b = j63Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        j63 j63Var = this.b;
        ErrException errException = (ErrException) obj;
        switch (i2) {
            case 0:
                bxb.E(errException);
                if (Intrinsics.b(errException.getCode(), "20002")) {
                    ki1.C(hya.L(j63Var), null, null, new EmailCodeVerifyViewModel$checkEmailCode$1$4$1$1(j63Var, null), 3);
                }
                break;
            case 1:
                bxb.E(errException);
                if (Intrinsics.b(errException.getCode(), "20002")) {
                    ki1.C(hya.L(j63Var), null, null, new EmailCodeVerifyViewModel$emailBindAccount$1$4$1$1(j63Var, null), 3);
                }
                break;
            default:
                bxb.E(errException);
                if (Intrinsics.b(errException.getCode(), "20002")) {
                    ki1.C(hya.L(j63Var), null, null, new EmailCodeVerifyViewModel$emailRegister$1$4$1$1(j63Var, null), 3);
                }
                break;
        }
        return Unit.a;
    }
}
