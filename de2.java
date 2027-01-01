package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.login.email.EmailBindingAccountActivity;
import com.newleaf.app.android.victor.login.email.EmailLoginActivity;
import com.newleaf.app.android.victor.login.email.EmailSignUpActivity;
import com.newleaf.app.android.victor.login.email.FieldState;
import com.newleaf.app.android.victor.login.email.ResetEmailPasswordActivity;
import com.newleaf.app.android.victor.login.email.v2.EmailLoginActivityV2;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.b;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class de2 implements TextWatcher {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ de2(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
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
        String string;
        String str;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = (DeleteAccountReasonFragmentV2) obj2;
                string = editable != null ? editable.toString() : null;
                str = string != null ? string : "";
                b bVarW = deleteAccountReasonFragmentV2.w();
                bVarW.u = ez9.K(300, str);
                bVarW.r();
                AppCompatTextView appCompatTextView = ((t75) obj).u;
                Locale locale = Locale.ENGLISH;
                String string2 = deleteAccountReasonFragmentV2.getString(R.string.cur_or_limit);
                string2.getClass();
                appCompatTextView.setText(String.format(locale, string2, Arrays.copyOf(new Object[]{Integer.valueOf(str.length()), 300}, 2)));
                break;
            case 1:
                if (editable != null) {
                    AppCompatEditText appCompatEditText = ((m7) obj2).t;
                    String string3 = editable.toString();
                    String strReplace = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string3, "");
                    if (!Intrinsics.b(string3, strReplace)) {
                        appCompatEditText.setText(strReplace);
                        appCompatEditText.setSelection(strReplace.length());
                    }
                }
                break;
            case 2:
                if (editable != null) {
                    AppCompatEditText appCompatEditText2 = ((q7) obj2).t;
                    String string4 = editable.toString();
                    String strReplace2 = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string4, "");
                    if (!Intrinsics.b(string4, strReplace2)) {
                        appCompatEditText2.setText(strReplace2);
                        appCompatEditText2.setSelection(strReplace2.length());
                    }
                }
                break;
            case 3:
                if (editable != null) {
                    AppCompatEditText appCompatEditText3 = ((r7) obj).s;
                    String string5 = editable.toString();
                    String strReplace3 = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string5, "");
                    if (!Intrinsics.b(string5, strReplace3)) {
                        appCompatEditText3.setText(strReplace3);
                        appCompatEditText3.setSelection(strReplace3.length());
                    }
                }
                break;
            case 4:
                if (editable != null) {
                    AppCompatEditText appCompatEditText4 = ((u7) obj2).t;
                    String string6 = editable.toString();
                    String strReplace4 = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string6, "");
                    if (!Intrinsics.b(string6, strReplace4)) {
                        appCompatEditText4.setText(strReplace4);
                        appCompatEditText4.setSelection(strReplace4.length());
                    }
                }
                break;
            case 5:
                ReportActivity reportActivity = (ReportActivity) obj2;
                string = editable != null ? editable.toString() : null;
                str = string != null ? string : "";
                int i3 = ReportActivity.L;
                fu8 fu8Var = (fu8) reportActivity.D();
                fu8Var.t = str;
                fu8Var.m();
                AppCompatTextView appCompatTextView2 = ((ld5) obj).u;
                Locale locale2 = Locale.ENGLISH;
                String string7 = reportActivity.getString(R.string.cur_or_limit);
                string7.getClass();
                appCompatTextView2.setText(String.format(locale2, string7, Arrays.copyOf(new Object[]{Integer.valueOf(str.length()), 300}, 2)));
                break;
            default:
                if (editable != null) {
                    AppCompatEditText appCompatEditText5 = ((w9) obj2).s;
                    String string8 = editable.toString();
                    String strReplace5 = new Regex("[^a-zA-Z0-9!@#$%^&*(),.?/\":{}|<>\\[\\]';\\-_=+]").replace(string8, "");
                    if (!Intrinsics.b(string8, strReplace5)) {
                        appCompatEditText5.setText(strReplace5);
                        appCompatEditText5.setSelection(strReplace5.length());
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
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i5) {
            case 0:
                break;
            case 1:
                TextView textView = ((m7) obj2).B;
                textView.getClass();
                if (textView.getVisibility() == 0) {
                    textView.getClass();
                    textView.setVisibility(8);
                }
                int i6 = EmailBindingAccountActivity.F;
                ((EmailBindingAccountActivity) obj).L();
                break;
            case 2:
                TextView textView2 = ((q7) obj2).D;
                textView2.getClass();
                if (textView2.getVisibility() == 0) {
                    textView2.getClass();
                    textView2.setVisibility(8);
                }
                int i7 = EmailLoginActivity.F;
                ((EmailLoginActivity) obj).L();
                break;
            case 3:
                EmailLoginActivityV2 emailLoginActivityV2 = (EmailLoginActivityV2) obj2;
                r7 r7Var = (r7) obj;
                ConstraintLayout constraintLayout = r7Var.r;
                constraintLayout.getClass();
                TextView textView3 = r7Var.y;
                textView3.getClass();
                FieldState fieldState = FieldState.FOCUSED;
                int i8 = EmailLoginActivityV2.F;
                emailLoginActivityV2.K(constraintLayout, textView3, fieldState);
                ((r7) emailLoginActivityV2.C()).z.setEnabled(y02.j(((r7) emailLoginActivityV2.C()).s).length() > 0);
                break;
            case 4:
                TextView textView4 = ((u7) obj2).A;
                textView4.getClass();
                if (textView4.getVisibility() == 0) {
                    textView4.getClass();
                    textView4.setVisibility(8);
                }
                int i9 = EmailSignUpActivity.F;
                ((EmailSignUpActivity) obj).L();
                break;
            case 5:
                break;
            default:
                TextView textView5 = ((w9) obj2).w;
                textView5.getClass();
                if (textView5.getVisibility() == 0) {
                    textView5.getClass();
                    textView5.setVisibility(8);
                }
                ResetEmailPasswordActivity resetEmailPasswordActivity = (ResetEmailPasswordActivity) obj;
                int i10 = ResetEmailPasswordActivity.F;
                ((w9) resetEmailPasswordActivity.C()).y.setEnabled(y02.j(((w9) resetEmailPasswordActivity.C()).s).length() > 0);
                break;
        }
    }

    private final void a(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void b(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void c(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void d(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void e(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void f(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void g(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void h(int i2, int i3, int i4, CharSequence charSequence) {
    }

    private final void i(int i2, int i3, int i4, CharSequence charSequence) {
    }
}
