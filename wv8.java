package defpackage;

import com.newleaf.app.android.victor.login.email.ResetEmailPasswordActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wv8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ResetEmailPasswordActivity b;

    public /* synthetic */ wv8(ResetEmailPasswordActivity resetEmailPasswordActivity, int i2) {
        this.a = i2;
        this.b = resetEmailPasswordActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        ResetEmailPasswordActivity resetEmailPasswordActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = ResetEmailPasswordActivity.F;
                resetEmailPasswordActivity.finish();
                return Unit.a;
            default:
                int i4 = ResetEmailPasswordActivity.F;
                return new xw5(resetEmailPasswordActivity);
        }
    }
}
