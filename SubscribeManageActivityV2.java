package com.newleaf.app.android.victor.subscribeManage;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.SubscriptionManagementEntryInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.webReward.b;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.qa;
import defpackage.v57;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/subscribeManage/SubscribeManageActivityV2;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lqa;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubscribeManageActivityV2 extends BaseActivity<qa> {
    public SubscribeManageActivityV2() {
        super(true);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_subscribe_manage;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        SubscriptionManagementEntryInfo subscriptionManagement;
        try {
            String string = getString(R.string.subscription_management);
            string.getClass();
            Lazy lazy = b.d;
            b bVarP = v57.p();
            UserInfo userInfoB = xxa.a.B();
            String url = (userInfoB == null || (subscriptionManagement = userInfoB.getSubscriptionManagement()) == null) ? null : subscriptionManagement.getUrl();
            if (url == null) {
                url = "";
            }
            String strL = b.l(bVarP, url, "setting", 16);
            WebFragment2 webFragment2 = new WebFragment2();
            Bundle bundle = new Bundle();
            bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, new WebPageParams(string, strL, "sub_management", "main_scene", null, false, 0, "WebCustomDialog", null, null, null, null, null, null, null, null, null, false, null, false, 1048432, null));
            webFragment2.setArguments(bundle);
            w supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.d(((qa) B()).q.getId(), webFragment2, "subscribe_manage");
            aVar.f(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void F() {
    }
}
