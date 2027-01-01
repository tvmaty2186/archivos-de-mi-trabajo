package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import android.graphics.Color;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.de2;
import defpackage.goa;
import defpackage.ix3;
import defpackage.jm0;
import defpackage.ki1;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.rz7;
import defpackage.u58;
import defpackage.w34;
import defpackage.w9;
import defpackage.wv8;
import defpackage.xx1;
import defpackage.yv8;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/ResetEmailPasswordActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lw9;", "Lyv8;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResetEmailPasswordActivity extends BaseVMActivity<w9, yv8> {
    public static final /* synthetic */ int F = 0;
    public final Lazy E;

    public ResetEmailPasswordActivity() {
        super(0);
        this.E = kotlin.a.b(new wv8(this, 1));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_reset_email_password;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.D.getClass();
        Intent intent = getIntent();
        if (intent != null) {
            yv8 yv8Var = (yv8) D();
            String stringExtra = intent.getStringExtra("email");
            if (stringExtra == null) {
                stringExtra = "";
            }
            yv8Var.f4663h = stringExtra;
            yv8 yv8Var2 = (yv8) D();
            String stringExtra2 = intent.getStringExtra("emailCode");
            yv8Var2.f4664i = stringExtra2 != null ? stringExtra2 : "";
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        w9 w9Var = (w9) C();
        AppCompatEditText appCompatEditText = w9Var.s;
        appCompatEditText.getClass();
        w34.l(appCompatEditText);
        w34.m(appCompatEditText);
        w9Var.q.setBackground(new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#CC3E0909"), 0.9f), new qx1(Color.parseColor("#CC810000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE));
        TextView textView = w9Var.z;
        textView.getClass();
        w34.N(textView, null);
        TextView textView2 = w9Var.y;
        textView2.getClass();
        w34.N(textView2, null);
        goa.n(new wv8(this, 0), w9Var.t);
        goa.n(new a(w9Var, this, 4), textView2);
        goa.n(new u58(w9Var, 10), w9Var.u);
        appCompatEditText.setOnFocusChangeListener(new jm0(w9Var, this));
        appCompatEditText.addTextChangedListener(new de2(6, w9Var, this));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return yv8.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((yv8) D()).g.observe(this, new ix3(10, new rz7(this, 15)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new ResetEmailPasswordActivity$observe$2(this, null), 3);
    }
}
