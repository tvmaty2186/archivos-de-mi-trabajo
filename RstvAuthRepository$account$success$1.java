package com.newleaf.app.android.victor.login.rstvauth;

import com.newleaf.app.android.victor.manager.l;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.x78;
import defpackage.zz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthRepository$account$success$1", f = "RstvAuthRepository.kt", i = {0}, l = {109}, m = "invokeSuspend", n = {"$i$f$suspendCancellableCoroutine"}, nl = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, s = {"I$0"}, v = 2)
final class RstvAuthRepository$account$success$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
    final /* synthetic */ l $manager;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RstvAuthRepository$account$success$1(l lVar, Continuation<? super RstvAuthRepository$account$success$1> continuation) {
        super(2, continuation);
        this.$manager = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RstvAuthRepository$account$success$1(this.$manager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
        return ((RstvAuthRepository$account$success$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            return obj;
        }
        kotlin.b.b(obj);
        l lVar = this.$manager;
        this.L$0 = lVar;
        this.I$0 = 0;
        this.label = 1;
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        zz0Var.v();
        l.G0(lVar, false, new x78(zz0Var, 1), 3);
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
