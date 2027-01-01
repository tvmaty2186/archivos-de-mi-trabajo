package com.newleaf.app.android.victor.login.email.v2;

import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import defpackage.bh7;
import defpackage.c63;
import defpackage.d63;
import defpackage.d7b;
import defpackage.f0;
import defpackage.goa;
import defpackage.gy1;
import defpackage.ji1;
import defpackage.k63;
import defpackage.ki1;
import defpackage.l52;
import defpackage.lt8;
import defpackage.ltb;
import defpackage.mtb;
import defpackage.n7;
import defpackage.ntb;
import defpackage.pq1;
import defpackage.qp9;
import defpackage.r6b;
import defpackage.rea;
import defpackage.rv;
import defpackage.w34;
import defpackage.w69;
import defpackage.yzb;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/v2/EmailCodeActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ln7;", "Lk63;", "<init>", "()V", "nl4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailCodeActivity extends BaseVMActivity<n7, k63> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public boolean F;

    public EmailCodeActivity() {
        super(0);
        this.E = kotlin.a.b(new d63(this, 1));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_email_code_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        int i2 = 0;
        new w69(this, new c63(this, i2));
        final n7 n7Var = (n7) C();
        TextView textView = n7Var.x;
        VerifyCodeView verifyCodeView = n7Var.s;
        View view = n7Var.q;
        view.getClass();
        yzb.J(view);
        goa.n(new d63(this, 0), n7Var.t);
        String string = getString(R.string.email_code_subtitle);
        string.getClass();
        int i3 = 1;
        String str = String.format(string, Arrays.copyOf(new Object[]{((k63) D()).f3458h}, 1));
        int iT = StringsKt.T(str, ((k63) D()).f3458h, 0, false, 6);
        int length = ((k63) D()).f3458h.length() + iT;
        TextView textView2 = n7Var.y;
        CharSequence charSequenceV = str;
        if (iT != -1) {
            charSequenceV = w34.V(str, new IntRange(iT, length, 1), Color.parseColor("#FFB629"));
        }
        textView2.setText(charSequenceV);
        verifyCodeView.setOnInputChanged(new c63(this, i3));
        verifyCodeView.setInputCompleteCallback(new Function1() { // from class: com.newleaf.app.android.victor.login.email.v2.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = EmailCodeActivity.G;
                ((String) obj).getClass();
                EmailCodeActivity emailCodeActivity = this.a;
                ki1.C(androidx.lifecycle.b.a(emailCodeActivity), null, null, new EmailCodeActivity$initView$2$3$1(n7Var, emailCodeActivity, null), 3);
                return Unit.a;
            }
        });
        gy1 gy1Var = gy1.b;
        textView.setMovementMethod(bh7.t());
        CharSequence string2 = getString(R.string.email_code_not_receive);
        string2.getClass();
        String string3 = getString(R.string.email_code_send_again);
        string3.getClass();
        int iT2 = StringsKt.T(string2, string3, 0, false, 6);
        int length2 = string3.length() + iT2;
        if (iT2 != -1) {
            string2 = w34.U(string2, new IntRange(iT2, length2, 1), pq1.getColor(this, R.color.texticon_yellow_normal), true, new c(this, i2));
        }
        textView.setText(string2);
        rea.j(getString(R.string.bind_email_code_send_success_toast));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeActivity$startCountdown$1(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return k63.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((k63) D()).g.observe(this, new f0(19, new c63(this, 2)));
        ki1.C(androidx.lifecycle.b.a(this), null, null, new EmailCodeActivity$observe$2(this, null), 3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((k63) D()).g("main_scene", ((k63) D()).l);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", ((k63) D()).l, this.D, null, false, null, null, 120);
        lt8.a.s1(((k63) D()).l);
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
            l52 l52Var = new l52(this, 12);
            WeakHashMap weakHashMap = d7b.a;
            r6b.u(decorView, l52Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }
}
