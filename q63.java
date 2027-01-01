package defpackage;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.login.email.FieldState;
import com.newleaf.app.android.victor.login.email.e;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class q63 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailLoginActivityV2 b;

    public /* synthetic */ q63(EmailLoginActivityV2 emailLoginActivityV2, int i2) {
        this.a = i2;
        this.b = emailLoginActivityV2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EmailLoginActivityV2 emailLoginActivityV2 = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailLoginActivityV2.F;
                return new xw5(emailLoginActivityV2);
            case 1:
                int i4 = EmailLoginActivityV2.F;
                emailLoginActivityV2.finish();
                return Unit.a;
            default:
                int i5 = EmailLoginActivityV2.F;
                String str = ((e) emailLoginActivityV2.D()).l;
                String str2 = ((e) emailLoginActivityV2.D()).k;
                LinkedHashMap linkedHashMapP = dv9.p(str, str2, "_scene_name", "main_scene");
                linkedHashMapP.put("_page_name", str);
                linkedHashMapP.put("_action", "continue_click");
                linkedHashMapP.put("sub_page", "enter_pwd");
                linkedHashMapP.put("email", str2);
                lt8.a.I("m_custom_event", "email_login_page_click", linkedHashMapP);
                boolean z = StringsKt.x0(((r7) emailLoginActivityV2.C()).s.getEditableText().toString()).toString().length() > 0;
                if (!z) {
                    ConstraintLayout constraintLayout = ((r7) emailLoginActivityV2.C()).r;
                    constraintLayout.getClass();
                    TextView textView = ((r7) emailLoginActivityV2.C()).y;
                    textView.getClass();
                    emailLoginActivityV2.K(constraintLayout, textView, FieldState.ERROR);
                }
                if (!z) {
                    return Unit.a;
                }
                ((e) emailLoginActivityV2.D()).j(((e) emailLoginActivityV2.D()).k, y02.j(((r7) emailLoginActivityV2.C()).s));
                return Unit.a;
        }
    }
}
