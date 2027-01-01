package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import defpackage.bh7;
import defpackage.cd1;
import defpackage.f0;
import defpackage.f63;
import defpackage.g63;
import defpackage.goa;
import defpackage.gy1;
import defpackage.h63;
import defpackage.j63;
import defpackage.ki1;
import defpackage.kp2;
import defpackage.p7;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.v23;
import defpackage.w34;
import defpackage.w69;
import defpackage.xx1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/EmailCodeVerifyActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lp7;", "Lj63;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailCodeVerifyActivity extends BaseVMActivity<p7, j63> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EmailCodeVerifyActivity() {
        super(0);
        this.E = kotlin.a.b(new g63(this, 1));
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
        return R.layout.activity_email_code_verify;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.D.getClass();
        Intent intent = getIntent();
        if (intent != null) {
            ((j63) D()).f3372h = intent.getIntExtra("from", 1);
            j63 j63Var = (j63) D();
            String stringExtra = intent.getStringExtra("email");
            if (stringExtra == null) {
                stringExtra = "";
            }
            j63Var.f3373i = stringExtra;
            j63 j63Var2 = (j63) D();
            String stringExtra2 = intent.getStringExtra("password");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            j63Var2.j = stringExtra2;
            j63 j63Var3 = (j63) D();
            String stringExtra3 = intent.getStringExtra("appEntry");
            j63Var3.k = stringExtra3 != null ? stringExtra3 : "";
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new f63(this, 0));
        p7 p7Var = (p7) C();
        p7Var.q.setBackground(K());
        TextView textView = p7Var.y;
        textView.getClass();
        w34.N(textView, null);
        TextView textView2 = p7Var.z;
        textView2.getClass();
        w34.N(textView2, null);
        goa.n(new g63(this, 0), p7Var.s);
        TextView textView3 = p7Var.x;
        String string = getString(R.string.email_input_code_desc);
        string.getClass();
        textView3.setText(String.format(string, Arrays.copyOf(new Object[]{((j63) D()).f3373i}, 1)));
        VerifyCodeView verifyCodeView = p7Var.r;
        verifyCodeView.setInputCompleteCallback(new kp2(p7Var, 9));
        verifyCodeView.setOnInputChanged(new h63(0, p7Var, this));
        goa.n(new a(p7Var, this, 1), textView2);
        TextView textView4 = p7Var.w;
        gy1 gy1Var = gy1.b;
        textView4.setMovementMethod(bh7.t());
        v23 v23Var = new v23();
        String string2 = getString(R.string.email_code_resend_sub1);
        string2.getClass();
        v23Var.a(string2, new f63(this, 2));
        v23Var.a(" ", null);
        String string3 = getString(R.string.email_code_resend_sub2);
        string3.getClass();
        v23Var.a(string3, new f63(this, 3));
        Unit unit = Unit.a;
        textView4.setText(v23Var.a);
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeVerifyActivity$startCountdown$1(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return j63.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((j63) D()).g.observe(this, new f0(20, new f63(this, 1)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeVerifyActivity$observe$2(this, null), 3);
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeVerifyActivity$observe$3(this, null), 3);
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeVerifyActivity$observe$4(this, null), 3);
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeVerifyActivity$observe$5(this, null), 3);
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeVerifyActivity$observe$6(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        VerifyCodeView verifyCodeView = ((p7) C()).r;
        verifyCodeView.requestFocus();
        Object systemService = AppConfig.INSTANCE.getApplication().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(verifyCodeView, 1);
        }
    }
}
