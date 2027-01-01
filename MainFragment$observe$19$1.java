package com.newleaf.app.android.victor.hall;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinMediationProvider;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.MainFragment$observe$19$1", f = "MainFragment.kt", i = {0, 1}, l = {1786, 1788}, m = "invokeSuspend", n = {"resp", "resp"}, nl = {1788, 1785}, s = {"L$0", "L$0"}, v = 2)
final class MainFragment$observe$19$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<String> $adUnitId;
    final /* synthetic */ Ref$ObjectRef<String> $adValue;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainFragment$observe$19$1(Ref$ObjectRef<String> ref$ObjectRef, Ref$ObjectRef<String> ref$ObjectRef2, Continuation<? super MainFragment$observe$19$1> continuation) {
        super(2, continuation);
        this.$adUnitId = ref$ObjectRef;
        this.$adValue = ref$ObjectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainFragment$observe$19$1(this.$adUnitId, this.$adValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainFragment$observe$19$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        T t;
        UserInfo userInfoB;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefO = y02.o(obj);
            if (TextUtils.isEmpty(this.$adUnitId.element)) {
                Object objN = ji1.n(n3b.class);
                objN.getClass();
                Lazy lazy = s2b.a;
                String strF = s2b.k().f("rewardad_empty_ecpm_adunitid", "");
                this.L$0 = ref$ObjectRefO;
                this.L$1 = ref$ObjectRefO;
                this.label = 1;
                Object objZ1 = ((n3b) objN).Z1(strF, "", AppLovinMediationProvider.ADMOB, this);
                if (objZ1 != coroutine_suspended) {
                    ref$ObjectRef = ref$ObjectRefO;
                    obj = objZ1;
                    ref$ObjectRef2 = ref$ObjectRef;
                    t = (BaseResp) obj;
                }
            } else {
                Object objN2 = ji1.n(n3b.class);
                objN2.getClass();
                String str = this.$adUnitId.element;
                String str2 = this.$adValue.element;
                this.L$0 = ref$ObjectRefO;
                this.L$1 = ref$ObjectRefO;
                this.label = 2;
                Object objZ2 = ((n3b) objN2).Z1(str, str2, AppLovinMediationProvider.ADMOB, this);
                if (objZ2 != coroutine_suspended) {
                    ref$ObjectRef = ref$ObjectRefO;
                    obj = objZ2;
                    ref$ObjectRef2 = ref$ObjectRef;
                    t = (BaseResp) obj;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ref$ObjectRef = (Ref$ObjectRef) this.L$1;
            ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
            kotlin.b.b(obj);
            t = (BaseResp) obj;
        } else {
            if (i2 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$1;
            ref$ObjectRef2 = (Ref$ObjectRef) this.L$0;
            kotlin.b.b(obj);
            t = (BaseResp) obj;
        }
        ref$ObjectRef.element = t;
        if (((BaseResp) ref$ObjectRef2.element).isResponceOk() && ((BaseResp) ref$ObjectRef2.element).data != 0 && (userInfoB = xxa.a.B()) != null) {
            userInfoB.setVipLimitTimePopup(((PopupInfo) ((BaseResp) ref$ObjectRef2.element).data).getVipLimitTimePopup());
            userInfoB.setRetainPopup(((PopupInfo) ((BaseResp) ref$ObjectRef2.element).data).getRetainPopup());
            userInfoB.setComebackPagePop(((PopupInfo) ((BaseResp) ref$ObjectRef2.element).data).getComebackPagePop());
        }
        return Unit.a;
    }
}
