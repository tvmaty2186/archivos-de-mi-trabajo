package com.newleaf.app.android.victor.login.email;

import android.graphics.Color;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.c73;
import defpackage.cd1;
import defpackage.d73;
import defpackage.de2;
import defpackage.f0;
import defpackage.f73;
import defpackage.goa;
import defpackage.gr1;
import defpackage.h63;
import defpackage.ki1;
import defpackage.kp2;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.u7;
import defpackage.w34;
import defpackage.w69;
import defpackage.xx1;
import defpackage.y02;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/EmailSignUpActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lu7;", "Lf73;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailSignUpActivity extends BaseVMActivity<u7, f73> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public EmailSignUpActivity() {
        super(0);
        this.E = kotlin.a.b(new c73(this, 1));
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
        return R.layout.activity_email_sign_up;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.D.getClass();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        u7 u7Var = (u7) C();
        new w69(this, new kp2(u7Var, this));
        AppCompatEditText appCompatEditText = u7Var.s;
        appCompatEditText.getClass();
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        AppCompatEditText appCompatEditText2 = u7Var.t;
        appCompatEditText2.getClass();
        w34.l(appCompatEditText2);
        w34.m(appCompatEditText2);
        u7Var.q.setBackground(K());
        TextView textView = u7Var.D;
        textView.getClass();
        w34.N(textView, null);
        TextView textView2 = u7Var.B;
        textView2.getClass();
        w34.N(textView2, null);
        goa.n(new c73(this, 0), u7Var.u);
        int i2 = 2;
        goa.n(new a(u7Var, this, i2), textView2);
        goa.n(new gr1(21, u7Var, this), u7Var.v);
        appCompatEditText.setOnFocusChangeListener(new d73(u7Var));
        appCompatEditText2.setOnFocusChangeListener(new d73(u7Var, this));
        goa.a(appCompatEditText, new h63(i2, u7Var, this));
        appCompatEditText2.addTextChangedListener(new de2(4, u7Var, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return f73.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((f73) D()).g.observe(this, new f0(23, new kp2(this, 12)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailSignUpActivity$observe$2(this, null), 3);
    }

    public final void L() {
        ((u7) C()).B.setEnabled(y02.j(((u7) C()).s).length() > 0 && y02.j(((u7) C()).t).length() > 0);
    }
}
