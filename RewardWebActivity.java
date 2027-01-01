package com.newleaf.app.android.victor.webReward;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.w;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.b72;
import defpackage.ia;
import defpackage.k17;
import defpackage.lt8;
import defpackage.nk2;
import defpackage.xi9;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/RewardWebActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lia;", "Lcom/newleaf/app/android/victor/base/mvvm/a;", "<init>", "()V", "w34", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardWebActivity extends BaseVMActivity<ia, com.newleaf.app.android.victor.base.mvvm.a> {
    public static final /* synthetic */ int H = 0;
    public WebPageParams E;
    public boolean F;
    public WebFragment2 G;

    public RewardWebActivity() {
        super(0);
        this.F = true;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_reward_web_layout;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        String pageUrl;
        HashMap map = nk2.a;
        nk2.a(TabType.H5_ACTIVITY).j(getLifecycle(), null, null);
        getWindow().addFlags(128);
        Intent intent = getIntent();
        this.E = intent != null ? (WebPageParams) intent.getParcelableExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG) : null;
        WebFragment2 webFragment2 = new WebFragment2();
        Bundle bundle = new Bundle();
        WebPageParams webPageParams = this.E;
        if (webPageParams != null && (pageUrl = webPageParams.getPageUrl()) != null && !StringsKt.M(pageUrl, "isHiddenNavBar=1", false)) {
            webPageParams.setPageTitle(" ");
        }
        if (webPageParams != null) {
            webPageParams.setTag("RewardWebActivity");
        }
        if (webPageParams != null) {
            webPageParams.setPrePageName(lt8.a.a);
        }
        Unit unit = Unit.a;
        bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
        webFragment2.setArguments(bundle);
        this.G = webFragment2;
        w supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.d(R.id.web_container, webFragment2, "WebFragment");
        aVar.f(false);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return com.newleaf.app.android.victor.base.mvvm.a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).observeSticky(this, new k17(this, 9));
    }

    @Override // android.app.Activity
    public final void finish() {
        setResult(AppConstants.H5_REWARD_ACTIVITY_RESULT_CODE);
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        b72 b72Var = xi9.a;
        xi9.b(i2, i3, intent);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        D().g("main_scene", lt8.a.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0020 -> B:14:0x0021). Please report as a decompilation issue!!! */
    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String queryParameter;
        String pageUrl;
        super.onResume();
        try {
            WebPageParams webPageParams = this.E;
            if (webPageParams == null || (pageUrl = webPageParams.getPageUrl()) == null) {
                queryParameter = null;
            } else {
                try {
                    queryParameter = Uri.parse(pageUrl).getQueryParameter("pageName");
                } catch (Exception e) {
                    e.printStackTrace();
                    queryParameter = "";
                }
            }
        } catch (Exception unused) {
        }
        if (queryParameter == null || queryParameter.length() == 0) {
            queryParameter = "h5_page";
        }
        String str = queryParameter;
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", str, com.newleaf.app.android.victor.fcm.b.d != null ? "push" : lt8.a.a, null, true, null, com.newleaf.app.android.victor.fcm.b.d, 40);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1(str);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void x() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void r(Resources resources) {
    }
}
