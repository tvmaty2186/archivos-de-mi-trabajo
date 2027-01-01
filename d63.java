package defpackage;

import android.view.Window;
import com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d63 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailCodeActivity b;

    public /* synthetic */ d63(EmailCodeActivity emailCodeActivity, int i2) {
        this.a = i2;
        this.b = emailCodeActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EmailCodeActivity emailCodeActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailCodeActivity.G;
                emailCodeActivity.finish();
                return Unit.a;
            default:
                int i4 = EmailCodeActivity.G;
                xw5 xw5Var = new xw5(emailCodeActivity);
                Window window = xw5Var.getWindow();
                if (window != null) {
                    window.setFlags(8, 8);
                }
                return xw5Var;
        }
    }
}
