package com.cms.ad.sdk.strategy.max;

import android.content.Context;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xz0;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.strategy.max.MaxStrategy$init$2$realInit$1", f = "MaxStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class MaxStrategy$init$2$realInit$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ xz0 $continuation;
    final /* synthetic */ AppLovinSdkInitializationConfiguration.Builder $initConfigBuilder;
    final /* synthetic */ AtomicBoolean $resumed;
    final /* synthetic */ String $sdkKey;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxStrategy$init$2$realInit$1(Context context, AppLovinSdkInitializationConfiguration.Builder builder, String str, AtomicBoolean atomicBoolean, xz0 xz0Var, Continuation<? super MaxStrategy$init$2$realInit$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$initConfigBuilder = builder;
        this.$sdkKey = str;
        this.$resumed = atomicBoolean;
        this.$continuation = xz0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MaxStrategy$init$2$realInit$1(this.$context, this.$initConfigBuilder, this.$sdkKey, this.$resumed, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MaxStrategy$init$2$realInit$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        try {
            String id = AdvertisingIdClient.getAdvertisingIdInfo(this.$context).getId();
            if (id != null) {
                this.$initConfigBuilder.setTestDeviceAdvertisingIds(Collections.singletonList(id));
            }
        } catch (Exception unused) {
        }
        MaxStrategy.init$lambda$0$realInit$doInit(this.$context, this.$initConfigBuilder, this.$sdkKey, this.$resumed, this.$continuation);
        return Unit.a;
    }
}
