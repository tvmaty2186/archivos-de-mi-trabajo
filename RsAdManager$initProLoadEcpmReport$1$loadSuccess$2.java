package com.newleaf.app.android.victor.ad.cmsAd;

import com.cms.ad.sdk.core.LoadSuccessInfo;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.PopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.s2b;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.cmsAd.RsAdManager$initProLoadEcpmReport$1$loadSuccess$2", f = "RsAdManager.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, nl = {423}, s = {}, v = 2)
final class RsAdManager$initProLoadEcpmReport$1$loadSuccess$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ LoadSuccessInfo $loadSuccessInfo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RsAdManager$initProLoadEcpmReport$1$loadSuccess$2(LoadSuccessInfo loadSuccessInfo, Continuation<? super RsAdManager$initProLoadEcpmReport$1$loadSuccess$2> continuation) {
        super(2, continuation);
        this.$loadSuccessInfo = loadSuccessInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RsAdManager$initProLoadEcpmReport$1$loadSuccess$2(this.$loadSuccessInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RsAdManager$initProLoadEcpmReport$1$loadSuccess$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                n3b n3bVar = (n3b) ji1.n(n3b.class);
                String unitId = this.$loadSuccessInfo.getUnitId();
                String strValueOf = String.valueOf(this.$loadSuccessInfo.getSdkAdValue());
                String sdkType = this.$loadSuccessInfo.getSdkType();
                if (sdkType == null) {
                    sdkType = "";
                }
                this.label = 1;
                obj = n3bVar.g(unitId, strValueOf, sdkType, this);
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
            BaseResp baseResp = (BaseResp) obj;
            if (baseResp.isResponceOk() && baseResp.data != 0) {
                UserInfo userInfoB = xxa.a.B();
                if (userInfoB != null) {
                    userInfoB.setVipLimitTimePopup(((PopupInfo) baseResp.data).getVipLimitTimePopup());
                    userInfoB.setRetainPopup(((PopupInfo) baseResp.data).getRetainPopup());
                    userInfoB.setComebackPagePop(((PopupInfo) baseResp.data).getComebackPagePop());
                }
                Lazy lazy = s2b.a;
                s2b.k().g("ecpm_report_record3", true);
            }
            c.f.set(false);
            return Unit.a;
        } catch (Throwable th) {
            c.f.set(false);
            throw th;
        }
    }
}
