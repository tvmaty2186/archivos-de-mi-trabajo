package com.newleaf.app.android.victor.rewards.bindemail;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import defpackage.bh7;
import defpackage.cd1;
import defpackage.cm0;
import defpackage.d7b;
import defpackage.f0;
import defpackage.goa;
import defpackage.gy1;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.ntb;
import defpackage.q6;
import defpackage.qp9;
import defpackage.qx1;
import defpackage.r6b;
import defpackage.rea;
import defpackage.rv;
import defpackage.rx1;
import defpackage.v23;
import defpackage.w69;
import defpackage.xx1;
import defpackage.yl0;
import defpackage.zc;
import defpackage.zl0;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bindemail/BindEmailCodeActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lq6;", "Lcm0;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BindEmailCodeActivity extends BaseVMActivity<q6, cm0> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public boolean F;

    public BindEmailCodeActivity() {
        super(0);
        this.E = kotlin.a.b(new yl0(this, 0));
    }

    public static xx1 K() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#00000000"), 0.75f), new qx1(Color.parseColor("#280202"), 0.9f), new qx1(Color.parseColor("#610000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.LEFT_BOTTOM_TO_RIGHT_TOP)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bind_email_code;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        this.D.getClass();
        Intent intent = getIntent();
        if (intent != null) {
            cm0 cm0Var = (cm0) D();
            String stringExtra = intent.getStringExtra("email");
            if (stringExtra == null) {
                stringExtra = "";
            }
            cm0Var.f458h = stringExtra;
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new zl0(this, 1));
        final q6 q6Var = (q6) C();
        q6Var.q.setBackground(K());
        goa.n(new yl0(this, 1), q6Var.t);
        TextView textView = q6Var.y;
        String string = getString(R.string.bind_email_code_desc);
        string.getClass();
        textView.setText(String.format(string, Arrays.copyOf(new Object[]{((cm0) D()).f458h}, 1)));
        VerifyCodeView verifyCodeView = q6Var.s;
        verifyCodeView.setOnInputChanged(new zl0(this, 2));
        verifyCodeView.setInputCompleteCallback(new Function1() { // from class: com.newleaf.app.android.victor.rewards.bindemail.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = BindEmailCodeActivity.G;
                ((String) obj).getClass();
                BindEmailCodeActivity bindEmailCodeActivity = this.a;
                ((cm0) bindEmailCodeActivity.D()).j((12 & 4) != 0 ? -1 : 1, "verify_page_verify", ((cm0) bindEmailCodeActivity.D()).f458h, "");
                ki1.C(androidx.lifecycle.b.a(bindEmailCodeActivity), null, null, new BindEmailCodeActivity$initView$2$3$1(q6Var, bindEmailCodeActivity, null), 3);
                return Unit.a;
            }
        });
        TextView textView2 = q6Var.x;
        gy1 gy1Var = gy1.b;
        textView2.setMovementMethod(bh7.t());
        v23 v23Var = new v23();
        String string2 = getString(R.string.bind_email_code_did_not_receive);
        string2.getClass();
        v23Var.a(string2, new zl0(this, 3));
        v23Var.a(" ", null);
        String string3 = getString(R.string.bind_email_code_send_for_me);
        string3.getClass();
        v23Var.a(string3, new zl0(this, 4));
        Unit unit = Unit.a;
        textView2.setText(v23Var.a);
        rea.j(getString(R.string.bind_email_code_send_success_toast));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new BindEmailCodeActivity$startCountdown$1(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return cm0.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((cm0) D()).g.observe(this, new f0(6, new zl0(this, 0)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new BindEmailCodeActivity$observe$2(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        ((cm0) D()).j((12 & 4) != 0 ? -1 : 1, "verify_page_show", ((cm0) D()).f458h, "");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void w() {
        rv mtbVar;
        rv mtbVar2;
        try {
            View decorView = getWindow().getDecorView();
            decorView.getClass();
            Window window = getWindow();
            qp9 qp9Var = new qp9(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                mtbVar = new ntb(window, qp9Var);
            } else {
                mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
            }
            mtbVar.k0(false);
            Window window2 = getWindow();
            qp9 qp9Var2 = new qp9(getWindow().getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                mtbVar2 = new ntb(window2, qp9Var2);
            } else {
                mtbVar2 = i3 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2);
            }
            mtbVar2.j0(false);
            getWindow().getDecorView().setBackgroundColor(ji1.g(R.color.color_black));
            zc zcVar = new zc(this, 17);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(decorView, zcVar);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
