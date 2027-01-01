package defpackage;

import com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x53 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailBindingAccountActivity b;

    public /* synthetic */ x53(EmailBindingAccountActivity emailBindingAccountActivity, int i2) {
        this.a = i2;
        this.b = emailBindingAccountActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EmailBindingAccountActivity emailBindingAccountActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailBindingAccountActivity.F;
                return new xw5(emailBindingAccountActivity);
            default:
                int i4 = EmailBindingAccountActivity.F;
                emailBindingAccountActivity.finish();
                return Unit.a;
        }
    }
}
