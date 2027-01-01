package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.datepicker.DateSelector;
import com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity;
import com.newleaf.app.android.victor.login.email.ResetEmailPasswordActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountReasonFragmentV2;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.newleaf.app.android.victor.util.e;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class jm0 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jm0(w9 w9Var, ResetEmailPasswordActivity resetEmailPasswordActivity) {
        this.a = 6;
        this.b = w9Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                int i3 = BindEmailV2Activity.G;
                ((t6) obj).r.setSelected(z);
                break;
            case 1:
                w81 w81Var = (w81) obj;
                w81Var.s(w81Var.t());
                break;
            case 2:
                DateSelector.lambda$showKeyboardWithAutoHideBehavior$0((EditText[]) obj, view, z);
                break;
            case 3:
                DeleteAccountReasonFragmentV2 deleteAccountReasonFragmentV2 = (DeleteAccountReasonFragmentV2) obj;
                if (z) {
                    DeleteAccountReasonFragmentV2.v(deleteAccountReasonFragmentV2);
                }
                break;
            case 4:
                t23 t23Var = (t23) obj;
                t23Var.l = z;
                t23Var.p();
                if (!z) {
                    t23Var.s(false);
                    t23Var.m = false;
                }
                break;
            case 5:
                b8 b8Var = (b8) obj;
                int i4 = ForgetEmailPasswordActivity.F;
                AppCompatEditText appCompatEditText = b8Var.r;
                TextView textView = b8Var.v;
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
            case 6:
                w9 w9Var = (w9) obj;
                int i5 = ResetEmailPasswordActivity.F;
                ConstraintLayout constraintLayout = w9Var.r;
                AppCompatEditText appCompatEditText2 = w9Var.s;
                TextView textView2 = w9Var.w;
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
            default:
                SearchActivity searchActivity = (SearchActivity) obj;
                int i6 = SearchActivity.J;
                if (!z) {
                    e.a(view);
                } else if (SystemClock.elapsedRealtime() - searchActivity.F > 1000) {
                    SearchViewModel searchViewModel = (SearchViewModel) searchActivity.D();
                    SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.SEARCH_BAR_CLICK;
                    Object value = ((SearchViewModel) searchActivity.D()).l.getValue();
                    value.getClass();
                    SearchViewModel.r(searchViewModel, searchAction, null, (SearchViewModel.PageType) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) searchActivity.D()).y, 131066);
                }
                break;
        }
    }

    public /* synthetic */ jm0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
