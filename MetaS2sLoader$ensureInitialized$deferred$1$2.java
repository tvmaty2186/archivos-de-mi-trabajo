package com.cms.ad.sdk.strategy.metas2s;

import android.content.Context;
import com.cms.ad.sdk.api.AdError;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/cms/ad/sdk/api/AdError;", "<anonymous>", "(Lws1;)Lcom/cms/ad/sdk/api/AdError;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$ensureInitialized$deferred$1$2", f = "MetaS2sLoader.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
public final class MetaS2sLoader$ensureInitialized$deferred$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super AdError>, Object> {
    final /* synthetic */ Context $appContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaS2sLoader$ensureInitialized$deferred$1$2(Context context, Continuation<? super MetaS2sLoader$ensureInitialized$deferred$1$2> continuation) {
        super(2, continuation);
        this.$appContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MetaS2sLoader$ensureInitialized$deferred$1$2(this.$appContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super AdError> continuation) {
        return ((MetaS2sLoader$ensureInitialized$deferred$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
        Context context = this.$appContext;
        context.getClass();
        this.label = 1;
        Object objDoInitialize = metaS2sLoader.doInitialize(context, this);
        return objDoInitialize == coroutine_suspended ? coroutine_suspended : objDoInitialize;
    }
}
