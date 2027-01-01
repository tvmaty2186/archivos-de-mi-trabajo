package com.newleaf.app.android.victor.util;

import com.facebook.AccessToken;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import defpackage.g58;
import defpackage.gf8;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.mb1;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zi1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "CommonNetWorkUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef $deferred$inlined;
    final /* synthetic */ boolean $isReport$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ b $this_runCatching$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, b bVar, Ref$ObjectRef ref$ObjectRef, boolean z) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$this_runCatching$inlined = bVar;
        this.$deferred$inlined = ref$ObjectRef;
        this.$isReport$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 commonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$this_runCatching$inlined, this.$deferred$inlined, this.$isReport$inlined);
        commonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return commonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserInfoDetail user_info;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        boolean zIsResponceOk = this.$resp$inlined.isResponceOk();
        BaseResp baseResp = this.$resp$inlined;
        long uid = 0;
        if (zIsResponceOk) {
            T t = baseResp.data;
            t.getClass();
            UserInfoDetail user_info2 = ((UserInfo) t).getUser_info();
            if ((user_info2 != null ? user_info2.getUid() : 0L) <= 0) {
                rv.D("userLogin", "userId == 0");
                this.$this_runCatching$inlined.e((zi1) this.$deferred$inlined.element, false);
            } else {
                b.b(this.$this_runCatching$inlined, (UserInfo) this.$resp$inlined.data);
                this.$this_runCatching$inlined.e((zi1) this.$deferred$inlined.element, true);
                if (this.$isReport$inlined) {
                    lt8.a.B(false);
                }
                gf8.f2860i.b(1, null);
                this.$this_runCatching$inlined.getClass();
                b.l();
                this.$this_runCatching$inlined.getClass();
                Lazy lazy = c.a;
                c.c(null, "api/video/app/getSplashScreenConfig", null, new CommonNetWorkUtils$requestSplashScreenConfig$1(null));
                Lazy lazy2 = com.newleaf.app.android.victor.manager.o.a;
                com.newleaf.app.android.victor.manager.o.e();
            }
        } else if (baseResp.code == 404) {
            com.newleaf.app.android.victor.manager.l lVar = xxa.a;
            lVar.getClass();
            mb1.c(null);
            lVar.d = null;
            lVar.f2146i = null;
            lVar.l = null;
            lVar.m = null;
            lVar.a = null;
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var.c().t("user_info");
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.c().t(AccessToken.USER_ID_KEY);
            UserInfo userInfo = (UserInfo) this.$resp$inlined.data;
            if (userInfo != null && (user_info = userInfo.getUser_info()) != null) {
                uid = user_info.getUid();
            }
            lVar.f = uid;
            this.$this_runCatching$inlined.e((zi1) this.$deferred$inlined.element, false);
        } else {
            this.$this_runCatching$inlined.e((zi1) this.$deferred$inlined.element, false);
        }
        return Unit.a;
    }
}
