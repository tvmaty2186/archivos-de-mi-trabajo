package defpackage;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tl7 extends e93 {
    public final int e;
    public EditText f;
    public final e15 g;

    public tl7(d93 d93Var, int i2) {
        super(d93Var);
        this.e = R.drawable.design_password_eye;
        this.g = new e15(this, 15);
        if (i2 != 0) {
            this.e = i2;
        }
    }

    @Override // defpackage.e93
    public final void b() {
        p();
    }

    @Override // defpackage.e93
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // defpackage.e93
    public final int d() {
        return this.e;
    }

    @Override // defpackage.e93
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // defpackage.e93
    public final boolean j() {
        return true;
    }

    @Override // defpackage.e93
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // defpackage.e93
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // defpackage.e93
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // defpackage.e93
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
