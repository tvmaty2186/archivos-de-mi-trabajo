package com.newleaf.app.android.victor.login.phone;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.OtpPhoneLoginConfig;
import com.newleaf.app.android.victor.login.phone.PhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity;
import com.newleaf.app.android.victor.login.phone.dialog.AisVipActivateDialog;
import com.newleaf.app.android.victor.login.phone.viewmodel.c;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.goa;
import defpackage.ix3;
import defpackage.k9;
import defpackage.ks6;
import defpackage.w34;
import defpackage.yzb;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/phone/PhoneLoginActivity;", "Lcom/newleaf/app/android/victor/login/phone/common/BasePhoneLoginActivity;", "Lk9;", "Lcom/newleaf/app/android/victor/login/phone/viewmodel/c;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneLoginActivity extends BasePhoneLoginActivity<k9, c> {
    public static final /* synthetic */ int J = 0;
    public final String H = "phone_setting";
    public final String I = "login";

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_phone_login;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        super.G();
        k9 k9Var = (k9) C();
        TextView textView = k9Var.z;
        LinearLayout linearLayout = k9Var.x;
        View view = k9Var.q;
        view.getClass();
        yzb.J(view);
        OtpPhoneLoginConfig otpPhoneLoginConfig = ((c) D()).p;
        String vip_info_button_text = otpPhoneLoginConfig != null ? otpPhoneLoginConfig.getVip_info_button_text() : null;
        linearLayout.getClass();
        final int i2 = 0;
        linearLayout.setVisibility((vip_info_button_text == null || StringsKt.V(vip_info_button_text)) ? 8 : 0);
        textView.setText(vip_info_button_text);
        final int i3 = 1;
        w34.J(textView, new String[]{"#e6ffffff", "#FFF0DC"}, 1);
        goa.n(new Function0(this) { // from class: xp7
            public final /* synthetic */ PhoneLoginActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                String str = "";
                PhoneLoginActivity phoneLoginActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = PhoneLoginActivity.J;
                        OtpPhoneLoginConfig otpPhoneLoginConfig2 = ((c) phoneLoginActivity.D()).p;
                        w supportFragmentManager = phoneLoginActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        AisVipActivateDialog aisVipActivateDialog = new AisVipActivateDialog();
                        aisVipActivateDialog.setArguments(r32.e(new Pair("title", otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getVip_popup_title() : null), new Pair(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getVip_popup_description() : null), new Pair("logo_url", otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getVip_popup_logo_url() : null)));
                        aisVipActivateDialog.x(supportFragmentManager);
                        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                        Integer otp_type = otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getOtp_type() : null;
                        if (otp_type != null && otp_type.intValue() == 1) {
                            str = "ais_vip_icon";
                        } else if (otp_type != null && otp_type.intValue() == 2) {
                            str = "telkomsel_vip_icon";
                        } else if (otp_type != null && otp_type.intValue() == 3) {
                            str = "icable_vip_icon";
                        }
                        com.newleaf.app.android.victor.report.kissreport.c.S(cVar, "main_scene", str, null, null, null, 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                        break;
                    default:
                        int i6 = PhoneLoginActivity.J;
                        if (phoneLoginActivity.d0()) {
                            c cVar2 = (c) phoneLoginActivity.D();
                            String strQ = phoneLoginActivity.Q();
                            if (strQ == null) {
                                strQ = "";
                            }
                            String strS = phoneLoginActivity.S();
                            if (strS == null) {
                                strS = "";
                            }
                            String strU = phoneLoginActivity.U();
                            cVar2.p(strQ, strS, strU != null ? strU : "");
                        }
                        break;
                }
                return Unit.a;
            }
        }, linearLayout);
        goa.n(new Function0(this) { // from class: xp7
            public final /* synthetic */ PhoneLoginActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                String str = "";
                PhoneLoginActivity phoneLoginActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = PhoneLoginActivity.J;
                        OtpPhoneLoginConfig otpPhoneLoginConfig2 = ((c) phoneLoginActivity.D()).p;
                        w supportFragmentManager = phoneLoginActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        AisVipActivateDialog aisVipActivateDialog = new AisVipActivateDialog();
                        aisVipActivateDialog.setArguments(r32.e(new Pair("title", otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getVip_popup_title() : null), new Pair(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getVip_popup_description() : null), new Pair("logo_url", otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getVip_popup_logo_url() : null)));
                        aisVipActivateDialog.x(supportFragmentManager);
                        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                        Integer otp_type = otpPhoneLoginConfig2 != null ? otpPhoneLoginConfig2.getOtp_type() : null;
                        if (otp_type != null && otp_type.intValue() == 1) {
                            str = "ais_vip_icon";
                        } else if (otp_type != null && otp_type.intValue() == 2) {
                            str = "telkomsel_vip_icon";
                        } else if (otp_type != null && otp_type.intValue() == 3) {
                            str = "icable_vip_icon";
                        }
                        com.newleaf.app.android.victor.report.kissreport.c.S(cVar, "main_scene", str, null, null, null, 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                        break;
                    default:
                        int i6 = PhoneLoginActivity.J;
                        if (phoneLoginActivity.d0()) {
                            c cVar2 = (c) phoneLoginActivity.D();
                            String strQ = phoneLoginActivity.Q();
                            if (strQ == null) {
                                strQ = "";
                            }
                            String strS = phoneLoginActivity.S();
                            if (strS == null) {
                                strS = "";
                            }
                            String strU = phoneLoginActivity.U();
                            cVar2.p(strQ, strS, strU != null ? strU : "");
                        }
                        break;
                }
                return Unit.a;
            }
        }, k9Var.B);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return c.class;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity, com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        super.J();
        ((c) D()).s.observe(this, new ix3(8, new ks6(this, 20)));
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView K() {
        TextView textView = ((k9) C()).B;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView M() {
        TextView textView = ((k9) C()).A;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ImageView N() {
        ImageView imageView = ((k9) C()).v;
        imageView.getClass();
        return imageView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView O() {
        TextView textView = ((k9) C()).C;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ImageView P() {
        ImageView imageView = ((k9) C()).w;
        imageView.getClass();
        return imageView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getH() {
        return this.H;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    /* JADX INFO: renamed from: T, reason: from getter */
    public final String getI() {
        return this.I;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ConstraintLayout V() {
        ConstraintLayout constraintLayout = ((k9) C()).r;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final AppCompatEditText W() {
        AppCompatEditText appCompatEditText = ((k9) C()).t;
        appCompatEditText.getClass();
        return appCompatEditText;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final ConstraintLayout X() {
        ConstraintLayout constraintLayout = ((k9) C()).s;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final AppCompatEditText Y() {
        AppCompatEditText appCompatEditText = ((k9) C()).u;
        appCompatEditText.getClass();
        return appCompatEditText;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView Z() {
        TextView textView = ((k9) C()).D;
        textView.getClass();
        return textView;
    }

    @Override // com.newleaf.app.android.victor.login.phone.common.BasePhoneLoginActivity
    public final TextView a0() {
        TextView textView = ((k9) C()).F;
        textView.getClass();
        return textView;
    }
}
