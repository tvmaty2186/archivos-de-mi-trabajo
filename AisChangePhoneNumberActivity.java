package com.newleaf.app.android.victor.profile.activateVip;

import android.widget.FrameLayout;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.db;
import defpackage.goa;
import defpackage.k6;
import defpackage.kg;
import defpackage.lt8;
import defpackage.uw4;
import defpackage.xa;
import defpackage.xxa;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/activateVip/AisChangePhoneNumberActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lk6;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AisChangePhoneNumberActivity extends BaseActivity<k6> {
    public static final /* synthetic */ int F = 0;
    public boolean E;

    public AisChangePhoneNumberActivity() {
        super(true);
        this.E = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_ais_change_phone_number_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        k6 k6Var = (k6) B();
        uw4 uw4Var = k6Var.q;
        uw4Var.v.setText("");
        FrameLayout frameLayout = uw4Var.r;
        frameLayout.getClass();
        frameLayout.setVisibility(8);
        uw4Var.q.setOnClickListener(new kg(this, 2));
        H();
        goa.n(new db(this, 7), k6Var.r);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
        LiveEventBus.get(EventBusConfigKt.EVENT_AIS_ACTIVATE_SUCCESS).observe(this, new xa(this, 1));
    }

    public final void H() {
        UserInfoDetail user_info;
        l lVar = xxa.a;
        UserInfo userInfoB = lVar.B();
        ((k6) B()).t.setText((userInfoB == null || (user_info = userInfoB.getUser_info()) == null) ? null : user_info.getBindPhone());
        ((k6) B()).s.setText(lVar.p() == 1 ? getString(R.string.ais_phone_bind_des) : getString(R.string.linked_phone_subtitle));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        G("setting_phone_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        c cVar = lt8.a;
        cVar.a0("main_scene", "setting_phone_page", 0, this.E ? this.D : "", "", null, null);
        cVar.s1("setting_phone_page");
        this.E = false;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }
}
