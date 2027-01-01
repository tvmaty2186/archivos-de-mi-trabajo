package com.newleaf.app.android.victor.ad.cmsAd;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.SdkTypeResponseBean;
import com.newleaf.app.android.victor.bean.StartAdSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qp;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.cmsAd.RsAdManager$reportCmsAdSdkType$1", f = "RsAdManager.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, nl = {474}, s = {}, v = 2)
final class RsAdManager$reportCmsAdSdkType$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public RsAdManager$reportCmsAdSdkType$1(Continuation<? super RsAdManager$reportCmsAdSdkType$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RsAdManager$reportCmsAdSdkType$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RsAdManager$reportCmsAdSdkType$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            AdFromChannel adFromChannel = c.a;
            rv.S("RsAdManager", "reportCmsAdSdkType sdkConfigJson=" + c.d);
            gi1 gi1VarB = qp.b();
            String str = c.d;
            this.label = 1;
            obj = gi1VarB.t(1, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        AdFromChannel adFromChannel2 = c.a;
        StartAdSwitch startAdSwitch = ((SdkTypeResponseBean) ((BaseResp) obj).data).getStartAdSwitch();
        if (startAdSwitch != null) {
            UserInfo userInfoB = xxa.a.B();
            if (userInfoB != null) {
                userInfoB.setStart_ad_switch(startAdSwitch);
            }
            c.h();
        }
        return Unit.a;
    }
}
