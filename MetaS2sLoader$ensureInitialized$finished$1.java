package com.cms.ad.sdk.strategy.metas2s;

import com.cms.ad.sdk.api.AdError;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mc2;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$ensureInitialized$finished$1", f = "MetaS2sLoader.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, nl = {184}, s = {}, v = 2)
public final class MetaS2sLoader$ensureInitialized$finished$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
    final /* synthetic */ mc2 $deferred;
    final /* synthetic */ Ref$ObjectRef<AdError> $error;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sLoader$ensureInitialized$finished$1(Ref$ObjectRef<AdError> ref$ObjectRef, mc2 mc2Var, Continuation<? super MetaS2sLoader$ensureInitialized$finished$1> continuation) {
        super(2, continuation);
        this.$error = ref$ObjectRef;
        this.$deferred = mc2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MetaS2sLoader$ensureInitialized$finished$1(this.$error, this.$deferred, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
        return ((MetaS2sLoader$ensureInitialized$finished$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref$ObjectRef<AdError> ref$ObjectRef;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            Ref$ObjectRef<AdError> ref$ObjectRef2 = this.$error;
            mc2 mc2Var = this.$deferred;
            this.L$0 = ref$ObjectRef2;
            this.label = 1;
            Object objM = mc2Var.m(this);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
            t = objM;
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            b.b(obj);
            t = obj;
        }
        ref$ObjectRef.element = t;
        return Boxing.boxBoolean(true);
    }
}
