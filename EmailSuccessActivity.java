package com.newleaf.app.android.victor.login.email.v2;

import android.view.View;
import android.widget.TextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.login.email.v2.EmailSuccessActivity;
import defpackage.goa;
import defpackage.h73;
import defpackage.kp2;
import defpackage.lt8;
import defpackage.v7;
import defpackage.w69;
import defpackage.yzb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/login/email/v2/EmailSuccessActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lv7;", "Lh73;", "<init>", "()V", "ql4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmailSuccessActivity extends BaseVMActivity<v7, h73> {
    public static final /* synthetic */ int E = 0;

    public EmailSuccessActivity() {
        super(0);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_email_success_layout;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0093  */
    /* JADX WARN: Code duplicated, block: B:21:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String str;
        String string;
        new w69(this, new kp2(this, 14));
        v7 v7Var = (v7) C();
        TextView textView = v7Var.u;
        TextView textView2 = v7Var.v;
        TextView textView3 = v7Var.t;
        View view = v7Var.q;
        view.getClass();
        yzb.J(view);
        String str2 = ((h73) D()).g;
        switch (str2.hashCode()) {
            case -1656774449:
                if (str2.equals("from_bind_email")) {
                    textView2.setText(getString(R.string.email_successfully_bound));
                    str = ((h73) D()).f2916i;
                    if (Intrinsics.b(str, "reward")) {
                        string = getString(R.string.bind_email_success_sub_title_with_reward);
                    } else if (Intrinsics.b(str, "gems")) {
                        string = getString(R.string.bind_email_success_sub_title);
                    } else {
                        string = getString(R.string.email_successfully_sign_up_subtitle);
                    }
                    textView.setText(string);
                    textView3.setText(getString(R.string.great_text));
                }
                break;
            case -1609748556:
                if (str2.equals("from_change_bind_email")) {
                    textView2.setText(getString(R.string.email_successfully_bound));
                    str = ((h73) D()).f2916i;
                    if (Intrinsics.b(str, "reward")) {
                        string = getString(R.string.bind_email_success_sub_title_with_reward);
                    } else if (Intrinsics.b(str, "gems")) {
                        string = getString(R.string.bind_email_success_sub_title);
                    } else {
                        string = getString(R.string.email_successfully_sign_up_subtitle);
                    }
                    textView.setText(string);
                    textView3.setText(getString(R.string.great_text));
                }
                break;
            case -469743720:
                if (str2.equals("from_register")) {
                    textView2.setText(getString(R.string.email_successfully_sign_up));
                    textView.setText(getString(R.string.email_successfully_sign_up_subtitle));
                    textView3.setText(getString(R.string.let_is_go));
                }
                break;
            case -236274152:
                if (str2.equals("from_forget_password")) {
                    textView2.setText(getString(R.string.email_successfully_reset_password));
                    textView.setText(getString(R.string.email_successfully_sign_up_subtitle));
                    textView3.setText(getString(R.string.login_now));
                }
                break;
        }
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: g73
            public final /* synthetic */ EmailSuccessActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                EmailSuccessActivity emailSuccessActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = EmailSuccessActivity.E;
                        emailSuccessActivity.finish();
                        break;
                    default:
                        int i5 = EmailSuccessActivity.E;
                        emailSuccessActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, v7Var.r);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: g73
            public final /* synthetic */ EmailSuccessActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                EmailSuccessActivity emailSuccessActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = EmailSuccessActivity.E;
                        emailSuccessActivity.finish();
                        break;
                    default:
                        int i6 = EmailSuccessActivity.E;
                        emailSuccessActivity.finish();
                        break;
                }
                return Unit.a;
            }
        }, textView3);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return h73.class;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (((h73) D()).f2915h == -1 || !Intrinsics.b(((h73) D()).f2916i, "reward")) {
            return;
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_BIND_EMAIL_SUCCESS_AND_BACK, Integer.TYPE).post(Integer.valueOf(((h73) D()).f2915h));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((h73) D()).g("main_scene", ((h73) D()).j);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", ((h73) D()).j, this.D, null, false, null, null, 120);
        lt8.a.s1(((h73) D()).j);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
    }
}
