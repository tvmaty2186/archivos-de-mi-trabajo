package com.newleaf.app.android.victor.login.email;

import android.content.Intent;
import android.graphics.Color;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.login.email.EmailOperateSuccessActivity;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.goa;
import defpackage.kp2;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.s7;
import defpackage.w34;
import defpackage.w69;
import defpackage.x57;
import defpackage.xx1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/EmailOperateSuccessActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Ls7;", "Lx57;", "<init>", "()V", "ol4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailOperateSuccessActivity extends BaseVMActivity<s7, x57> {
    public static final /* synthetic */ int F = 0;
    public int E;

    public EmailOperateSuccessActivity() {
        super(0);
        this.E = 1;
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
        return R.layout.activity_email_operate_success;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        Intent intent = getIntent();
        if (intent != null) {
            this.E = intent.getIntExtra("from", 1);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        new w69(this, new kp2(this, 11));
        s7 s7Var = (s7) C();
        TextView textView = s7Var.u;
        TextView textView2 = s7Var.v;
        s7Var.q.setBackground(K());
        TextView textView3 = s7Var.t;
        textView3.getClass();
        w34.N(textView3, null);
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: u63
            public final /* synthetic */ EmailOperateSuccessActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                EmailOperateSuccessActivity emailOperateSuccessActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = EmailOperateSuccessActivity.F;
                        emailOperateSuccessActivity.finish();
                        break;
                    default:
                        int i5 = emailOperateSuccessActivity.E;
                        if (i5 == 1 || i5 == 2 || i5 == 3) {
                            emailOperateSuccessActivity.finish();
                        }
                        break;
                }
                return Unit.a;
            }
        }, s7Var.r);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: u63
            public final /* synthetic */ EmailOperateSuccessActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                EmailOperateSuccessActivity emailOperateSuccessActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = EmailOperateSuccessActivity.F;
                        emailOperateSuccessActivity.finish();
                        break;
                    default:
                        int i6 = emailOperateSuccessActivity.E;
                        if (i6 == 1 || i6 == 2 || i6 == 3) {
                            emailOperateSuccessActivity.finish();
                        }
                        break;
                }
                return Unit.a;
            }
        }, textView3);
        int i4 = this.E;
        if (i4 == 1) {
            textView2.setText(getString(R.string.sign_up_success));
            textView.setText(getString(R.string.you_can_use_email_login));
            textView3.setText(getString(R.string.ok));
            textView3.setContentDescription(getString(R.string.ok));
            return;
        }
        if (i4 == 2) {
            textView2.setText(getString(R.string.binding_success));
            textView.setText(getString(R.string.binding_success_desc));
            textView3.setText(getString(R.string.ok));
            textView3.setContentDescription(getString(R.string.ok));
            return;
        }
        if (i4 != 3) {
            return;
        }
        textView2.setText(getString(R.string.password_reset_successful));
        textView.setText(getString(R.string.you_can_login_again));
        textView3.setText(getString(R.string.ok));
        textView3.setContentDescription(getString(R.string.ok));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
