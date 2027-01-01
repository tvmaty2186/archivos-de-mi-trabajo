package defpackage;

import com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gx3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForgetEmailPasswordActivity b;

    public /* synthetic */ gx3(ForgetEmailPasswordActivity forgetEmailPasswordActivity, int i2) {
        this.a = i2;
        this.b = forgetEmailPasswordActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ForgetEmailPasswordActivity forgetEmailPasswordActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = ForgetEmailPasswordActivity.F;
                forgetEmailPasswordActivity.finish();
                return Unit.a;
            default:
                int i4 = ForgetEmailPasswordActivity.F;
                return new xw5(forgetEmailPasswordActivity);
        }
    }
}
