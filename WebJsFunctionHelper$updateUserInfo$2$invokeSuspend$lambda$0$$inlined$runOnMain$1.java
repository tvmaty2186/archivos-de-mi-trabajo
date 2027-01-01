package com.newleaf.app.android.victor.webReward;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "WebJsFunctionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1 $errorCallback$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Function0 $successCallback$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, Function0 function0, Function1 function1) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$successCallback$inlined = function0;
        this.$errorCallback$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 webJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$successCallback$inlined, this.$errorCallback$inlined);
        webJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return webJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$resp$inlined.isResponceOk()) {
            xxa.a.A0(((UserInfo) this.$resp$inlined.data).getUser_info());
            Function0 function0 = this.$successCallback$inlined;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Function1 function1 = this.$errorCallback$inlined;
            if (function1 != null) {
                function1.invoke(null);
            }
        }
        return Unit.a;
    }
}
