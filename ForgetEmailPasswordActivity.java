package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import android.graphics.Color;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.b8;
import defpackage.cd1;
import defpackage.goa;
import defpackage.gx3;
import defpackage.h63;
import defpackage.ix3;
import defpackage.jm0;
import defpackage.jx3;
import defpackage.ki1;
import defpackage.kp2;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.w34;
import defpackage.xx1;
import defpackage.y02;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/ForgetEmailPasswordActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lb8;", "Ljx3;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForgetEmailPasswordActivity extends BaseVMActivity<b8, jx3> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public ForgetEmailPasswordActivity() {
        super(0);
        this.E = kotlin.a.b(new gx3(this, 1));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_forget_email_password;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.D.getClass();
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String stringExtra;
        b8 b8Var = (b8) C();
        AppCompatEditText appCompatEditText = b8Var.r;
        appCompatEditText.getClass();
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        b8Var.q.setBackground(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#CC3E0909"), 0.9f), new qx1(Color.parseColor("#CC810000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
        TextView textView = b8Var.y;
        textView.getClass();
        w34.N(textView, null);
        TextView textView2 = b8Var.w;
        textView2.getClass();
        w34.N(textView2, null);
        goa.n(new gx3(this, 0), b8Var.s);
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("email")) != null && stringExtra.length() > 0) {
            appCompatEditText.setText(stringExtra);
            appCompatEditText.setSelection(stringExtra.length());
            K();
        }
        goa.n(new a(b8Var, this, 3), textView2);
        appCompatEditText.setOnFocusChangeListener(new jm0(b8Var, 5));
        goa.a(appCompatEditText, new h63(7, b8Var, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return jx3.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((jx3) D()).g.observe(this, new ix3(0, new kp2(this, 28)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new ForgetEmailPasswordActivity$observe$2(this, null), 3);
    }

    public final void K() {
        ((b8) C()).w.setEnabled(y02.j(((b8) C()).r).length() > 0);
    }
}
