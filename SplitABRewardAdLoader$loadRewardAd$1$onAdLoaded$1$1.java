package com.newleaf.app.android.victor.ad;

import com.applovin.sdk.AppLovinMediationProvider;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.PopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.rs9;
import defpackage.s2b;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.y02;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1", f = "SplitABRewardAdLoader.kt", i = {0}, l = {158}, m = "invokeSuspend", n = {"resp"}, nl = {157}, s = {"L$0"}, v = 2)
final class SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Double $adValue;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ rs9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1(rs9 rs9Var, Double d, Continuation<? super SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1> continuation) {
        super(2, continuation);
        this.this$0 = rs9Var;
        this.$adValue = d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1(this.this$0, this.$adValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SplitABRewardAdLoader$loadRewardAd$1$onAdLoaded$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        T t;
        Ref$ObjectRef ref$ObjectRef2;
        String strValueOf;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            Object objN = ji1.n(n3b.class);
            objN.getClass();
            n3b n3bVar = (n3b) objN;
            String str = this.this$0.f4073h;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            Double d = this.$adValue;
            if (d != null && (strValueOf = String.valueOf(d.doubleValue())) != null) {
                str2 = strValueOf;
            }
            this.L$0 = ref$ObjectRefO;
            this.L$1 = ref$ObjectRefO;
            this.label = 1;
            Object objG = n3bVar.g(str, str2, AppLovinMediationProvider.ADMOB, this);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            t = objG;
            ref$ObjectRef2 = ref$ObjectRef;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$1;
            ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
            kotlin.b.b(obj);
            t = obj;
        }
        ref$ObjectRef.element = t;
        if (((BaseResp) ref$ObjectRef2.element).isResponceOk() && ((BaseResp) ref$ObjectRef2.element).data != 0) {
            UserInfo userInfoB = xxa.a.B();
            if (userInfoB != null) {
                userInfoB.setVipLimitTimePopup(((PopupInfo) ((BaseResp) ref$ObjectRef2.element).data).getVipLimitTimePopup());
                userInfoB.setRetainPopup(((PopupInfo) ((BaseResp) ref$ObjectRef2.element).data).getRetainPopup());
                userInfoB.setComebackPagePop(((PopupInfo) ((BaseResp) ref$ObjectRef2.element).data).getComebackPagePop());
            }
            Lazy lazy = s2b.a;
            s2b.k().g("ecpm_report_recordAB", true);
        }
        return Unit.a;
    }
}
