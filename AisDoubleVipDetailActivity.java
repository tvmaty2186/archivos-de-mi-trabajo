package com.newleaf.app.android.victor.profile.activateVip;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.b0;
import defpackage.jl5;
import defpackage.kg;
import defpackage.l6;
import defpackage.lt8;
import defpackage.mq5;
import defpackage.oh;
import defpackage.u8b;
import defpackage.w69;
import defpackage.ww4;
import defpackage.xxa;
import defpackage.z69;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/activateVip/AisDoubleVipDetailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Ll6;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AisDoubleVipDetailActivity extends BaseActivity<l6> {
    public static final /* synthetic */ int F = 0;
    public boolean E;

    public AisDoubleVipDetailActivity() {
        super(true);
        this.E = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_ais_double_vip_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        String vipText;
        UserInfoDetail user_info;
        Account account;
        UserInfoDetail user_info2;
        Account account2;
        UserInfoDetail user_info3;
        Account account3;
        String otpVipText;
        UserInfoDetail user_info4;
        Account account4;
        UserInfoDetail user_info5;
        Account account5;
        Integer appVipExpire;
        new w69(this, new b0(this, 9));
        l6 l6Var = (l6) B();
        TextView textView = l6Var.y;
        ww4 ww4Var = l6Var.q;
        String str = "";
        ww4Var.w.setText("");
        ImageView imageView = ww4Var.r;
        imageView.getClass();
        imageView.setVisibility(8);
        ww4Var.q.setOnClickListener(new kg(this, 3));
        View view = l6Var.C;
        view.getClass();
        u8b.a(view, Integer.valueOf(z69.i()), Integer.valueOf(z69.i()));
        int iIs_vip_renew = 0;
        view.setBackground(new oh(0));
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        int iIntValue = (userInfoB == null || (user_info5 = userInfoB.getUser_info()) == null || (account5 = user_info5.getAccount()) == null || (appVipExpire = account5.getAppVipExpire()) == null) ? 0 : appVipExpire.intValue();
        TextView textView2 = l6Var.w;
        UserInfo userInfoB2 = lVar.B();
        if (userInfoB2 == null || (user_info4 = userInfoB2.getUser_info()) == null || (account4 = user_info4.getAccount()) == null || (vipText = account4.getVipText()) == null) {
            vipText = "";
        }
        textView2.setText(vipText);
        l6Var.u.setText(mq5.A(iIntValue));
        TextView textView3 = l6Var.z;
        UserInfo userInfoB3 = lVar.B();
        if (userInfoB3 != null && (user_info3 = userInfoB3.getUser_info()) != null && (account3 = user_info3.getAccount()) != null && (otpVipText = account3.getOtpVipText()) != null) {
            str = otpVipText;
        }
        textView3.setText(str);
        UserInfo userInfoB4 = lVar.B();
        String otpVipDesc = (userInfoB4 == null || (user_info2 = userInfoB4.getUser_info()) == null || (account2 = user_info2.getAccount()) == null) ? null : account2.getOtpVipDesc();
        if (otpVipDesc == null || otpVipDesc.length() == 0) {
            textView.setText(getString(R.string.ais_double_vip_cancel_subscribe_des));
        } else {
            textView.setText(otpVipDesc);
        }
        LinkedHashMap linkedHashMapO = jl5.o("_action", "show");
        linkedHashMapO.put("sub_type", Integer.valueOf(lVar.x()));
        UserInfo userInfoB5 = lVar.B();
        if (userInfoB5 != null && (user_info = userInfoB5.getUser_info()) != null && (account = user_info.getAccount()) != null) {
            iIs_vip_renew = account.is_vip_renew();
        }
        linkedHashMapO.put("is_auto_renewal", Integer.valueOf(iIs_vip_renew));
        lt8.a.I("m_custom_event", "double_vip_description_page", linkedHashMapO);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        G("double_vip_description_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        c cVar = lt8.a;
        cVar.a0("main_scene", "double_vip_description_page", 0, this.E ? this.D : "", "", null, null);
        cVar.s1("double_vip_description_page");
        this.E = false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
    }
}
