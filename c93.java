package defpackage;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class c93 {
    public final /* synthetic */ d93 a;

    public c93(d93 d93Var) {
        this.a = d93Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        d93 d93Var = this.a;
        b93 b93Var = d93Var.v;
        if (d93Var.s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = d93Var.s;
        if (editText != null) {
            editText.removeTextChangedListener(b93Var);
            if (d93Var.s.getOnFocusChangeListener() == d93Var.a().e()) {
                d93Var.s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        d93Var.s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(b93Var);
        }
        d93Var.a().l(d93Var.s);
        d93Var.i(d93Var.a());
    }
}
