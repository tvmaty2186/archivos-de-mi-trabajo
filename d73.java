package defpackage;

import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.login.email.EmailSignUpActivity;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d73 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ u7 b;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.a;
        u7 u7Var = this.b;
        switch (i2) {
            case 0:
                int i3 = EmailSignUpActivity.F;
                AppCompatEditText appCompatEditText = u7Var.s;
                TextView textView = u7Var.y;
                appCompatEditText.setSelected(z);
                if (z) {
                    textView.getClass();
                    if (textView.getVisibility() == 0) {
                        textView.setVisibility(8);
                    }
                }
                Editable editableText = appCompatEditText.getEditableText();
                editableText.getClass();
                if (editableText.length() > 0 && !z && !ji1.z(StringsKt.x0(appCompatEditText.getEditableText().toString()).toString())) {
                    textView.getClass();
                    textView.setVisibility(0);
                    break;
                }
                break;
            default:
                int i4 = EmailSignUpActivity.F;
                ConstraintLayout constraintLayout = u7Var.r;
                AppCompatEditText appCompatEditText2 = u7Var.t;
                TextView textView2 = u7Var.A;
                constraintLayout.setSelected(z);
                if (z) {
                    textView2.getClass();
                    if (textView2.getVisibility() == 0) {
                        textView2.setVisibility(8);
                    }
                }
                Editable editableText2 = appCompatEditText2.getEditableText();
                editableText2.getClass();
                if (editableText2.length() > 0 && !z && !ji1.A(StringsKt.x0(appCompatEditText2.getEditableText().toString()).toString())) {
                    textView2.getClass();
                    textView2.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
