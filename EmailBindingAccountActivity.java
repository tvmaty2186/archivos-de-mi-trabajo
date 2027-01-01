package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import android.graphics.Color;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.b63;
import defpackage.cd1;
import defpackage.de2;
import defpackage.f0;
import defpackage.goa;
import defpackage.gr1;
import defpackage.hb;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m7;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.w34;
import defpackage.w69;
import defpackage.x53;
import defpackage.xx1;
import defpackage.y02;
import defpackage.y53;
import defpackage.z53;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/EmailBindingAccountActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lm7;", "Lb63;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailBindingAccountActivity extends BaseVMActivity<m7, b63> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EmailBindingAccountActivity() {
        super(0);
        this.E = kotlin.a.b(new x53(this, 0));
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
        return R.layout.activity_email_binding_account;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        String stringExtra;
        this.D.getClass();
        b63 b63Var = (b63) D();
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("appEntry")) == null) {
            stringExtra = "";
        }
        b63Var.f320h = stringExtra;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new y53(this, 1));
        m7 m7Var = (m7) C();
        AppCompatEditText appCompatEditText = m7Var.s;
        appCompatEditText.getClass();
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        AppCompatEditText appCompatEditText2 = m7Var.t;
        appCompatEditText2.getClass();
        w34.l(appCompatEditText2);
        w34.m(appCompatEditText2);
        m7Var.q.setBackground(K());
        TextView textView = m7Var.D;
        textView.getClass();
        w34.N(textView, null);
        TextView textView2 = m7Var.x;
        textView2.getClass();
        w34.N(textView2, null);
        goa.n(new x53(this, 1), m7Var.u);
        goa.n(new a(m7Var, this, 0), textView2);
        goa.n(new gr1(19, m7Var, this), m7Var.v);
        appCompatEditText.setOnFocusChangeListener(new z53(m7Var));
        appCompatEditText2.setOnFocusChangeListener(new z53(m7Var, this));
        goa.a(appCompatEditText, new hb(29, m7Var, this));
        appCompatEditText2.addTextChangedListener(new de2(1, m7Var, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return b63.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((b63) D()).g.observe(this, new f0(18, new y53(this, 0)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailBindingAccountActivity$observe$2(this, null), 3);
    }

    public final void L() {
        ((m7) C()).x.setEnabled(y02.j(((m7) C()).s).length() > 0 && y02.j(((m7) C()).t).length() > 0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((b63) D()).g("main_scene", "singin");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "singin", this.D, null, false, null, null, 120);
        lt8.a.s1("singin");
    }
}
