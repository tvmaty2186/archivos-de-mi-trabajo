package defpackage;

import android.content.Intent;
import com.newleaf.app.android.victor.login.email.EmailLoginActivity;
import com.newleaf.app.android.victor.login.email.EmailSignUpActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class l63 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailLoginActivity b;

    public /* synthetic */ l63(EmailLoginActivity emailLoginActivity, int i2) {
        this.a = i2;
        this.b = emailLoginActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EmailLoginActivity emailLoginActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailLoginActivity.F;
                return new xw5(emailLoginActivity);
            case 1:
                int i4 = EmailLoginActivity.F;
                emailLoginActivity.finish();
                return Unit.a;
            default:
                int i5 = EmailLoginActivity.F;
                Intent intent = new Intent(emailLoginActivity, (Class<?>) EmailSignUpActivity.class);
                intent.putExtra("_pre_page_name", "");
                emailLoginActivity.startActivity(intent);
                lt8.a.Z("signup_click", "");
                return Unit.a;
        }
    }
}
