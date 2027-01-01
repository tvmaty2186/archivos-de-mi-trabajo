package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.login.email.FieldState;
import com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a73 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ EmailPasswordSettingActivity b;
    public final /* synthetic */ t7 c;

    public /* synthetic */ a73(EmailPasswordSettingActivity emailPasswordSettingActivity, t7 t7Var, int i2) {
        this.a = i2;
        this.b = emailPasswordSettingActivity;
        this.c = t7Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2 = this.a;
        t7 t7Var = this.c;
        switch (i2) {
            case 0:
                if (editable != null) {
                    AppCompatEditText appCompatEditText = t7Var.u;
                    String string = editable.toString();
                    String strReplace = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string, "");
                    if (!Intrinsics.b(string, strReplace)) {
                        appCompatEditText.setText(strReplace);
                        appCompatEditText.setSelection(strReplace.length());
                    }
                }
                break;
            default:
                if (editable != null) {
                    AppCompatEditText appCompatEditText2 = t7Var.t;
                    String string2 = editable.toString();
                    String strReplace2 = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string2, "");
                    if (!Intrinsics.b(string2, strReplace2)) {
                        appCompatEditText2.setText(strReplace2);
                        appCompatEditText2.setSelection(strReplace2.length());
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        int i5 = this.a;
        t7 t7Var = this.c;
        EmailPasswordSettingActivity emailPasswordSettingActivity = this.b;
        switch (i5) {
            case 0:
                ConstraintLayout constraintLayout = t7Var.s;
                constraintLayout.getClass();
                TextView textView = t7Var.D;
                textView.getClass();
                FieldState fieldState = FieldState.FOCUSED;
                int i6 = EmailPasswordSettingActivity.F;
                emailPasswordSettingActivity.M(constraintLayout, textView, fieldState, true);
                EmailPasswordSettingActivity.K(emailPasswordSettingActivity);
                break;
            default:
                ConstraintLayout constraintLayout2 = t7Var.r;
                constraintLayout2.getClass();
                TextView textView2 = t7Var.A;
                textView2.getClass();
                FieldState fieldState2 = FieldState.FOCUSED;
                int i7 = EmailPasswordSettingActivity.F;
                emailPasswordSettingActivity.M(constraintLayout2, textView2, fieldState2, false);
                EmailPasswordSettingActivity.K(emailPasswordSettingActivity);
                break;
        }
    }

    private final void a(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void b(int i2, int i3, int i4, CharSequence charSequence) {
    }
}
