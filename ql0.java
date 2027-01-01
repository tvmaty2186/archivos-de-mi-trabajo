package defpackage;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.rewards.BindEmailActivity;
import com.newleaf.app.android.victor.rewards.a;
import com.newleaf.app.android.victor.util.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ql0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BindEmailActivity b;

    public /* synthetic */ ql0(BindEmailActivity bindEmailActivity, int i2) {
        this.a = i2;
        this.b = bindEmailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BindEmailActivity bindEmailActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = BindEmailActivity.G;
                return new xw5(bindEmailActivity);
            case 1:
                int i4 = BindEmailActivity.G;
                bindEmailActivity.finish();
                return Unit.a;
            case 2:
                int i5 = BindEmailActivity.G;
                lt8.a.f("ok_click", StringsKt.x0(((p6) bindEmailActivity.C()).B.getText().toString()).toString());
                bindEmailActivity.finish();
                return Unit.a;
            case 3:
                int i6 = BindEmailActivity.G;
                ConstraintLayout constraintLayout = ((p6) bindEmailActivity.C()).r;
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
                ConstraintLayout constraintLayout2 = ((p6) bindEmailActivity.C()).q;
                constraintLayout2.getClass();
                constraintLayout2.setVisibility(8);
                e.c(((p6) bindEmailActivity.C()).s);
                lt8.a.f("change_email_cilck", StringsKt.x0(((p6) bindEmailActivity.C()).B.getText().toString()).toString());
                return Unit.a;
            default:
                int i7 = BindEmailActivity.G;
                String string = StringsKt.x0(((p6) bindEmailActivity.C()).s.getText().toString()).toString();
                if (new Regex("[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?").matches(string)) {
                    e.a(((p6) bindEmailActivity.C()).s);
                    ((a) bindEmailActivity.D()).j(string);
                    lt8.a.f("send_verification_click", string);
                    return Unit.a;
                }
                TextView textView = ((p6) bindEmailActivity.C()).x;
                textView.getClass();
                textView.setVisibility(0);
                ((p6) bindEmailActivity.C()).s.setSelected(true);
                return Unit.a;
        }
    }
}
