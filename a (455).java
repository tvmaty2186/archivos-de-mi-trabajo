package com.newleaf.app.android.victor.ad.cmsAd;

import android.app.Activity;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsAdSdk;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.InitCallback;
import defpackage.cd1;
import defpackage.rv;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InitCallback {
    public final /* synthetic */ Activity a;

    public a(Activity activity) {
        this.a = activity;
    }

    @Override // com.cms.ad.sdk.api.InitCallback
    public final void fail(AdError adError) {
        adError.getClass();
        if (cd1.i(Integer.valueOf(Const.ErrorType.CAN_NOT_INIT_SDK.getCode()), Integer.valueOf(Const.ErrorType.CONFIG_RETRY_FAIL.getCode()), Integer.valueOf(Const.ErrorType.CONFIG_DATA_EMPTY.getCode()), Integer.valueOf(Const.ErrorType.CONFIG_RESPONSE_DATA_EMPTY.getCode()), Integer.valueOf(Const.ErrorType.RESPONSE_THROW_ERROR.getCode())).contains(Integer.valueOf(adError.getCode()))) {
            rv.S("RsAdManager", "不能初始化ad sdk 使用其他广告变现");
            AdFromChannel adFromChannel = c.a;
            c.g(this.a);
        } else {
            AdFromChannel adFromChannel2 = c.a;
            c.b();
            rv.S("RsAdManager", "init fail adError=" + adError);
        }
    }

    @Override // com.cms.ad.sdk.api.InitCallback
    public final void success() {
        RsAdManager$PlayerAdPreloadRequest rsAdManager$PlayerAdPreloadRequest;
        AdFromChannel adFromChannel = c.a;
        c.a = AdFromChannel.FROM_TYPE_CMS_AD_SDK;
        rv.S("RsAdManager", "init success ");
        AdFromChannel adFromChannel2 = c.a;
        synchronized (c.g) {
            rsAdManager$PlayerAdPreloadRequest = c.f1904h;
            if (rsAdManager$PlayerAdPreloadRequest != null) {
                c.f1904h = null;
                c.f1905i = rsAdManager$PlayerAdPreloadRequest;
            } else {
                rsAdManager$PlayerAdPreloadRequest = null;
            }
        }
        if (rsAdManager$PlayerAdPreloadRequest != null) {
            rv.S("RsAdManager", "[CMSAd][PlayerPreload] consume pending bookId=" + rsAdManager$PlayerAdPreloadRequest.getBookId() + ", types=" + rsAdManager$PlayerAdPreloadRequest.getAdTypes());
            CmsAdSdk.INSTANCE.loadAdsByAdTypes(rsAdManager$PlayerAdPreloadRequest.getAdTypes());
        }
        c.h();
        c.b();
    }
}
