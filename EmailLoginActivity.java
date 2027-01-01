package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.email.EmailLoginActivity;
import com.newleaf.app.android.victor.login.email.ForgetEmailPasswordActivity;
import com.newleaf.app.android.victor.login.email.e;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.de2;
import defpackage.f0;
import defpackage.goa;
import defpackage.h63;
import defpackage.l63;
import defpackage.lt8;
import defpackage.n63;
import defpackage.q7;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.w34;
import defpackage.w69;
import defpackage.xa;
import defpackage.xx1;
import defpackage.y02;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/EmailLoginActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lq7;", "Lcom/newleaf/app/android/victor/login/email/e;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailLoginActivity extends BaseVMActivity<q7, e> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EmailLoginActivity() {
        super(0);
        this.E = kotlin.a.b(new l63(this, 0));
    }

    public static xx1 K() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#CC3E0909"), 0.9f), new qx1(Color.parseColor("#CC810000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_email_login;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        e eVar = (e) D();
        String str = this.D;
        str.getClass();
        eVar.f2128h = str;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        final q7 q7Var = (q7) C();
        final int i2 = 1;
        new w69(this, new n63(this, 1));
        AppCompatEditText appCompatEditText = q7Var.s;
        appCompatEditText.getClass();
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        AppCompatEditText appCompatEditText2 = q7Var.t;
        appCompatEditText2.getClass();
        w34.l(appCompatEditText2);
        w34.m(appCompatEditText2);
        q7Var.q.setBackground(K());
        TextView textView = q7Var.F;
        textView.getClass();
        w34.N(textView, null);
        TextView textView2 = q7Var.A;
        textView2.getClass();
        w34.N(textView2, null);
        goa.n(new l63(this, 1), q7Var.u);
        final int i3 = 0;
        goa.n(new Function0() { // from class: o63
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                EmailLoginActivity emailLoginActivity = this;
                q7 q7Var2 = q7Var;
                switch (i4) {
                    case 0:
                        int i5 = EmailLoginActivity.F;
                        String string = StringsKt.x0(q7Var2.s.getEditableText().toString()).toString();
                        string.getClass();
                        Intent intent = new Intent(emailLoginActivity, (Class<?>) ForgetEmailPasswordActivity.class);
                        intent.putExtra("_pre_page_name", "");
                        intent.putExtra("email", string);
                        emailLoginActivity.startActivity(intent);
                        lt8.a.Z("forget_click", "");
                        break;
                    case 1:
                        int i6 = EmailLoginActivity.F;
                        String strJ = y02.j(q7Var2.s);
                        boolean z = ji1.z(strJ);
                        if (!z) {
                            TextView textView3 = q7Var2.y;
                            textView3.getClass();
                            textView3.setVisibility(0);
                        }
                        String strJ2 = y02.j(q7Var2.t);
                        lt8.a.Z("login_click", strJ);
                        if (z) {
                            ((e) emailLoginActivity.D()).j(strJ, strJ2);
                        }
                        break;
                    default:
                        int i7 = EmailLoginActivity.F;
                        ImageView imageView = q7Var2.v;
                        imageView.setActivated(!imageView.isActivated());
                        boolean zIsActivated = imageView.isActivated();
                        AppCompatEditText appCompatEditText3 = q7Var2.t;
                        if (zIsActivated) {
                            appCompatEditText3.setInputType(145);
                            imageView.setContentDescription(emailLoginActivity.getString(R.string.description_autolock_switch_close));
                        } else {
                            appCompatEditText3.setInputType(129);
                            imageView.setContentDescription(emailLoginActivity.getString(R.string.description_autolock_switch_open));
                        }
                        appCompatEditText3.setSelection(appCompatEditText3.getEditableText().length());
                        break;
                }
                return Unit.a;
            }
        }, q7Var.z);
        final int i4 = 2;
        goa.n(new l63(this, 2), q7Var.E);
        goa.n(new Function0() { // from class: o63
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                EmailLoginActivity emailLoginActivity = this;
                q7 q7Var2 = q7Var;
                switch (i5) {
                    case 0:
                        int i6 = EmailLoginActivity.F;
                        String string = StringsKt.x0(q7Var2.s.getEditableText().toString()).toString();
                        string.getClass();
                        Intent intent = new Intent(emailLoginActivity, (Class<?>) ForgetEmailPasswordActivity.class);
                        intent.putExtra("_pre_page_name", "");
                        intent.putExtra("email", string);
                        emailLoginActivity.startActivity(intent);
                        lt8.a.Z("forget_click", "");
                        break;
                    case 1:
                        int i7 = EmailLoginActivity.F;
                        String strJ = y02.j(q7Var2.s);
                        boolean z = ji1.z(strJ);
                        if (!z) {
                            TextView textView3 = q7Var2.y;
                            textView3.getClass();
                            textView3.setVisibility(0);
                        }
                        String strJ2 = y02.j(q7Var2.t);
                        lt8.a.Z("login_click", strJ);
                        if (z) {
                            ((e) emailLoginActivity.D()).j(strJ, strJ2);
                        }
                        break;
                    default:
                        int i8 = EmailLoginActivity.F;
                        ImageView imageView = q7Var2.v;
                        imageView.setActivated(!imageView.isActivated());
                        boolean zIsActivated = imageView.isActivated();
                        AppCompatEditText appCompatEditText3 = q7Var2.t;
                        if (zIsActivated) {
                            appCompatEditText3.setInputType(145);
                            imageView.setContentDescription(emailLoginActivity.getString(R.string.description_autolock_switch_close));
                        } else {
                            appCompatEditText3.setInputType(129);
                            imageView.setContentDescription(emailLoginActivity.getString(R.string.description_autolock_switch_open));
                        }
                        appCompatEditText3.setSelection(appCompatEditText3.getEditableText().length());
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        goa.n(new Function0() { // from class: o63
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                EmailLoginActivity emailLoginActivity = this;
                q7 q7Var2 = q7Var;
                switch (i5) {
                    case 0:
                        int i6 = EmailLoginActivity.F;
                        String string = StringsKt.x0(q7Var2.s.getEditableText().toString()).toString();
                        string.getClass();
                        Intent intent = new Intent(emailLoginActivity, (Class<?>) ForgetEmailPasswordActivity.class);
                        intent.putExtra("_pre_page_name", "");
                        intent.putExtra("email", string);
                        emailLoginActivity.startActivity(intent);
                        lt8.a.Z("forget_click", "");
                        break;
                    case 1:
                        int i7 = EmailLoginActivity.F;
                        String strJ = y02.j(q7Var2.s);
                        boolean z = ji1.z(strJ);
                        if (!z) {
                            TextView textView3 = q7Var2.y;
                            textView3.getClass();
                            textView3.setVisibility(0);
                        }
                        String strJ2 = y02.j(q7Var2.t);
                        lt8.a.Z("login_click", strJ);
                        if (z) {
                            ((e) emailLoginActivity.D()).j(strJ, strJ2);
                        }
                        break;
                    default:
                        int i8 = EmailLoginActivity.F;
                        ImageView imageView = q7Var2.v;
                        imageView.setActivated(!imageView.isActivated());
                        boolean zIsActivated = imageView.isActivated();
                        AppCompatEditText appCompatEditText3 = q7Var2.t;
                        if (zIsActivated) {
                            appCompatEditText3.setInputType(145);
                            imageView.setContentDescription(emailLoginActivity.getString(R.string.description_autolock_switch_close));
                        } else {
                            appCompatEditText3.setInputType(129);
                            imageView.setContentDescription(emailLoginActivity.getString(R.string.description_autolock_switch_open));
                        }
                        appCompatEditText3.setSelection(appCompatEditText3.getEditableText().length());
                        break;
                }
                return Unit.a;
            }
        }, q7Var.v);
        appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: m63
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i5 = i2;
                q7 q7Var2 = q7Var;
                switch (i5) {
                    case 0:
                        int i6 = EmailLoginActivity.F;
                        ConstraintLayout constraintLayout = q7Var2.r;
                        TextView textView3 = q7Var2.D;
                        constraintLayout.setSelected(z);
                        if (z) {
                            textView3.getClass();
                            if (textView3.getVisibility() == 0) {
                                textView3.setVisibility(8);
                            }
                        }
                        break;
                    default:
                        int i7 = EmailLoginActivity.F;
                        AppCompatEditText appCompatEditText3 = q7Var2.s;
                        TextView textView4 = q7Var2.y;
                        appCompatEditText3.setSelected(z);
                        if (z) {
                            textView4.getClass();
                            if (textView4.getVisibility() == 0) {
                                textView4.setVisibility(8);
                            }
                        }
                        break;
                }
            }
        });
        appCompatEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: m63
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i5 = i3;
                q7 q7Var2 = q7Var;
                switch (i5) {
                    case 0:
                        int i6 = EmailLoginActivity.F;
                        ConstraintLayout constraintLayout = q7Var2.r;
                        TextView textView3 = q7Var2.D;
                        constraintLayout.setSelected(z);
                        if (z) {
                            textView3.getClass();
                            if (textView3.getVisibility() == 0) {
                                textView3.setVisibility(8);
                            }
                        }
                        break;
                    default:
                        int i7 = EmailLoginActivity.F;
                        AppCompatEditText appCompatEditText3 = q7Var2.s;
                        TextView textView4 = q7Var2.y;
                        appCompatEditText3.setSelected(z);
                        if (z) {
                            textView4.getClass();
                            if (textView4.getVisibility() == 0) {
                                textView4.setVisibility(8);
                            }
                        }
                        break;
                }
            }
        });
        goa.a(appCompatEditText, new h63(1, q7Var, this));
        appCompatEditText2.addTextChangedListener(new de2(2, q7Var, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return e.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((e) D()).g.observe(this, new f0(21, new n63(this, 0)));
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(this, new xa(this, 14));
    }

    public final void L() {
        ((q7) C()).A.setEnabled(y02.j(((q7) C()).s).length() > 0 && y02.j(((q7) C()).t).length() > 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((e) D()).g("main_scene", "singin");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "singin", this.D, null, false, null, null, 120);
        lt8.a.s1("singin");
    }
}
