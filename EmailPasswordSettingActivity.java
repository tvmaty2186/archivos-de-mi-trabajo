package com.newleaf.app.android.victor.login.email.v2;

import android.graphics.Color;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.login.email.FieldState;
import com.newleaf.app.android.victor.login.email.v2.EmailPasswordSettingActivity;
import defpackage.a73;
import defpackage.f0;
import defpackage.goa;
import defpackage.l2c;
import defpackage.ld2;
import defpackage.lt8;
import defpackage.pq1;
import defpackage.t7;
import defpackage.v63;
import defpackage.w34;
import defpackage.w63;
import defpackage.w69;
import defpackage.y02;
import defpackage.yzb;
import defpackage.z63;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/v2/EmailPasswordSettingActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lt7;", "Lcom/newleaf/app/android/victor/login/email/v2/f;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailPasswordSettingActivity extends BaseVMActivity<t7, f> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EmailPasswordSettingActivity() {
        super(0);
        this.E = kotlin.a.b(new w63(this, 1));
    }

    public static final void K(EmailPasswordSettingActivity emailPasswordSettingActivity) {
        ((t7) emailPasswordSettingActivity.C()).B.setEnabled(y02.j(((t7) emailPasswordSettingActivity.C()).u).length() > 0 && y02.j(((t7) emailPasswordSettingActivity.C()).t).length() > 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_email_password_setting;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        CharSequence charSequenceV;
        CharSequence charSequenceV2;
        final int i2 = 0;
        new w69(this, new v63(this, 0));
        final t7 t7Var = (t7) C();
        TextView textView = t7Var.E;
        AppCompatEditText appCompatEditText = t7Var.u;
        appCompatEditText.postDelayed(new ld2(6, t7Var, this), 200L);
        View view = t7Var.q;
        view.getClass();
        yzb.J(view);
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        AppCompatEditText appCompatEditText2 = t7Var.t;
        appCompatEditText2.getClass();
        w34.l(appCompatEditText2);
        w34.m(appCompatEditText2);
        boolean zB = Intrinsics.b(((f) D()).f2131i, "from_forget_password");
        TextView textView2 = t7Var.F;
        final int i3 = 1;
        if (zB) {
            textView2.setText(getString(R.string.email_reset_password));
            String string = getString(R.string.email_reset_password_subtitle);
            string.getClass();
            String str = String.format(string, Arrays.copyOf(new Object[]{((f) D()).g}, 1));
            int iT = StringsKt.T(str, ((f) D()).g, 0, false, 6);
            int length = ((f) D()).g.length() + iT;
            if (iT != -1) {
                charSequenceV2 = str;
                charSequenceV2 = w34.V(str, new IntRange(iT, length, 1), Color.parseColor("#FFB629"));
            }
            charSequenceV2 = str;
            textView.setText(charSequenceV2);
        } else {
            textView2.setText(getString(R.string.email_create_account));
            String string2 = getString(R.string.email_create_account_subtitle);
            string2.getClass();
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{((f) D()).g}, 1));
            int iT2 = StringsKt.T(str2, ((f) D()).g, 0, false, 6);
            int length2 = ((f) D()).g.length() + iT2;
            if (iT2 != -1) {
                charSequenceV = str2;
                charSequenceV = w34.V(str2, new IntRange(iT2, length2, 1), Color.parseColor("#FFB629"));
            }
            charSequenceV = str2;
            textView.setText(charSequenceV);
        }
        goa.n(new w63(this, 0), t7Var.w);
        goa.n(new c(this, 2), t7Var.B);
        goa.n(new Function0() { // from class: x63
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                t7 t7Var2 = t7Var;
                switch (i4) {
                    case 0:
                        int i5 = EmailPasswordSettingActivity.F;
                        ImageView imageView = t7Var2.x;
                        imageView.setActivated(!imageView.isActivated());
                        boolean zIsActivated = imageView.isActivated();
                        AppCompatEditText appCompatEditText3 = t7Var2.u;
                        if (zIsActivated) {
                            appCompatEditText3.setInputType(145);
                        } else {
                            appCompatEditText3.setInputType(129);
                        }
                        appCompatEditText3.setSelection(appCompatEditText3.getEditableText().length());
                        break;
                    default:
                        int i6 = EmailPasswordSettingActivity.F;
                        ImageView imageView2 = t7Var2.v;
                        imageView2.setActivated(!imageView2.isActivated());
                        boolean zIsActivated2 = imageView2.isActivated();
                        AppCompatEditText appCompatEditText4 = t7Var2.t;
                        if (zIsActivated2) {
                            appCompatEditText4.setInputType(145);
                        } else {
                            appCompatEditText4.setInputType(129);
                        }
                        appCompatEditText4.setSelection(appCompatEditText4.getEditableText().length());
                        break;
                }
                return Unit.a;
            }
        }, t7Var.x);
        goa.n(new Function0() { // from class: x63
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                t7 t7Var2 = t7Var;
                switch (i4) {
                    case 0:
                        int i5 = EmailPasswordSettingActivity.F;
                        ImageView imageView = t7Var2.x;
                        imageView.setActivated(!imageView.isActivated());
                        boolean zIsActivated = imageView.isActivated();
                        AppCompatEditText appCompatEditText3 = t7Var2.u;
                        if (zIsActivated) {
                            appCompatEditText3.setInputType(145);
                        } else {
                            appCompatEditText3.setInputType(129);
                        }
                        appCompatEditText3.setSelection(appCompatEditText3.getEditableText().length());
                        break;
                    default:
                        int i6 = EmailPasswordSettingActivity.F;
                        ImageView imageView2 = t7Var2.v;
                        imageView2.setActivated(!imageView2.isActivated());
                        boolean zIsActivated2 = imageView2.isActivated();
                        AppCompatEditText appCompatEditText4 = t7Var2.t;
                        if (zIsActivated2) {
                            appCompatEditText4.setInputType(145);
                        } else {
                            appCompatEditText4.setInputType(129);
                        }
                        appCompatEditText4.setSelection(appCompatEditText4.getEditableText().length());
                        break;
                }
                return Unit.a;
            }
        }, t7Var.v);
        appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: y63
            public final /* synthetic */ EmailPasswordSettingActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                Editable text;
                Editable text2;
                int i4 = i2;
                t7 t7Var2 = t7Var;
                EmailPasswordSettingActivity emailPasswordSettingActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = EmailPasswordSettingActivity.F;
                        FieldState fieldState = z ? FieldState.FOCUSED : FieldState.NORMAL;
                        ConstraintLayout constraintLayout = t7Var2.s;
                        constraintLayout.getClass();
                        TextView textView3 = t7Var2.D;
                        textView3.getClass();
                        emailPasswordSettingActivity.M(constraintLayout, textView3, fieldState, true);
                        if (!z && (text = t7Var2.u.getText()) != null && text.length() > 0) {
                            emailPasswordSettingActivity.O();
                            break;
                        }
                        break;
                    default:
                        int i6 = EmailPasswordSettingActivity.F;
                        FieldState fieldState2 = z ? FieldState.FOCUSED : FieldState.NORMAL;
                        ConstraintLayout constraintLayout2 = t7Var2.r;
                        constraintLayout2.getClass();
                        TextView textView4 = t7Var2.A;
                        textView4.getClass();
                        emailPasswordSettingActivity.M(constraintLayout2, textView4, fieldState2, false);
                        if (!z && (text2 = t7Var2.t.getText()) != null && text2.length() > 0) {
                            emailPasswordSettingActivity.N();
                            break;
                        }
                        break;
                }
            }
        });
        appCompatEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: y63
            public final /* synthetic */ EmailPasswordSettingActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                Editable text;
                Editable text2;
                int i4 = i3;
                t7 t7Var2 = t7Var;
                EmailPasswordSettingActivity emailPasswordSettingActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = EmailPasswordSettingActivity.F;
                        FieldState fieldState = z ? FieldState.FOCUSED : FieldState.NORMAL;
                        ConstraintLayout constraintLayout = t7Var2.s;
                        constraintLayout.getClass();
                        TextView textView3 = t7Var2.D;
                        textView3.getClass();
                        emailPasswordSettingActivity.M(constraintLayout, textView3, fieldState, true);
                        if (!z && (text = t7Var2.u.getText()) != null && text.length() > 0) {
                            emailPasswordSettingActivity.O();
                            break;
                        }
                        break;
                    default:
                        int i6 = EmailPasswordSettingActivity.F;
                        FieldState fieldState2 = z ? FieldState.FOCUSED : FieldState.NORMAL;
                        ConstraintLayout constraintLayout2 = t7Var2.r;
                        constraintLayout2.getClass();
                        TextView textView4 = t7Var2.A;
                        textView4.getClass();
                        emailPasswordSettingActivity.M(constraintLayout2, textView4, fieldState2, false);
                        if (!z && (text2 = t7Var2.t.getText()) != null && text2.length() > 0) {
                            emailPasswordSettingActivity.N();
                            break;
                        }
                        break;
                }
            }
        });
        appCompatEditText.addTextChangedListener(new a73(this, t7Var, 0));
        appCompatEditText2.addTextChangedListener(new a73(this, t7Var, 1));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return f.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((f) D()).m.observe(this, new f0(22, new v63(this, 1)));
    }

    public final String L() {
        String str = ((f) D()).j;
        switch (str.hashCode()) {
            case -934326481:
                return !str.equals("reward") ? "" : "bind_email_task";
            case -854390902:
                return !str.equals("bind_dialog") ? "" : "bind_email_reward_new";
            case 3169028:
                return !str.equals("gems") ? "" : "bind_email_task";
            case 1985941072:
                return !str.equals("setting") ? "" : "setting";
            default:
                return "";
        }
    }

    public final void M(View view, TextView textView, FieldState fieldState, boolean z) {
        int i2 = z63.$EnumSwitchMapping$1[fieldState.ordinal()];
        if (i2 == 1) {
            view.setSelected(false);
            view.setPressed(false);
            textView.setTextColor(pq1.getColor(this, R.color.texticon_tertiary));
            if (z) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (i2 == 2) {
            view.setPressed(false);
            view.setSelected(true);
            textView.setTextColor(pq1.getColor(this, R.color.texticon_tertiary));
            if (z) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (i2 != 3) {
            l2c.g();
            return;
        }
        view.setSelected(false);
        view.setPressed(true);
        textView.setTextColor(pq1.getColor(this, R.color.texticon_brand_normal));
        if (z) {
            return;
        }
        textView.setVisibility(0);
    }

    public final boolean N() {
        String strJ = y02.j(((t7) C()).t);
        if (!(!TextUtils.isEmpty(strJ) ? Pattern.compile("\\A(?=\\S*[A-Za-z])(?=\\S*[0-9])[A-Za-z0-9.~!@#$%^&*?_-]{8,16}\\z").matcher(strJ).matches() : false)) {
            ((t7) C()).A.setText(getString(R.string.email_password_rules));
            ConstraintLayout constraintLayout = ((t7) C()).r;
            constraintLayout.getClass();
            TextView textView = ((t7) C()).A;
            textView.getClass();
            M(constraintLayout, textView, FieldState.ERROR, false);
            return false;
        }
        boolean z = Intrinsics.b(StringsKt.x0(((t7) C()).u.getEditableText().toString()).toString(), strJ) && strJ.length() > 0;
        if (!z) {
            ((t7) C()).A.setText(getString(R.string.two_passwords_must_be_the_same));
            ConstraintLayout constraintLayout2 = ((t7) C()).r;
            constraintLayout2.getClass();
            TextView textView2 = ((t7) C()).A;
            textView2.getClass();
            M(constraintLayout2, textView2, FieldState.ERROR, false);
        }
        return z;
    }

    public final boolean O() {
        String strJ = y02.j(((t7) C()).u);
        boolean zMatches = !TextUtils.isEmpty(strJ) ? Pattern.compile("\\A(?=\\S*[A-Za-z])(?=\\S*[0-9])[A-Za-z0-9.~!@#$%^&*?_-]{8,16}\\z").matcher(strJ).matches() : false;
        if (!zMatches) {
            ConstraintLayout constraintLayout = ((t7) C()).s;
            constraintLayout.getClass();
            TextView textView = ((t7) C()).D;
            textView.getClass();
            M(constraintLayout, textView, FieldState.ERROR, true);
        }
        return zMatches;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                EditText editText = (EditText) currentFocus;
                editText.getGlobalVisibleRect(rect);
                if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                    editText.clearFocus();
                    Object systemService = getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((f) D()).g("main_scene", ((f) D()).l);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", ((f) D()).l, this.D, null, false, null, null, 120);
        lt8.a.s1(((f) D()).l);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }
}
