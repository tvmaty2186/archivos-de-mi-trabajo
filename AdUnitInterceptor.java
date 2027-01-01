package com.cms.ad.sdk.interceptor.unit;

import android.content.Context;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import defpackage.j2b;
import defpackage.m55;
import kotlin.Metadata;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0000J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cms/ad/sdk/interceptor/unit/AdUnitInterceptor;", "", "<init>", "()V", "mInterceptor", "setAdInterceptor", "", "interceptor", "process", "", "context", "Landroid/content/Context;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AdUnitInterceptor {

    @Nullable
    private AdUnitInterceptor mInterceptor;

    /* JADX INFO: renamed from: com.cms.ad.sdk.interceptor.unit.AdUnitInterceptor$process$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.interceptor.unit.AdUnitInterceptor", f = "AdUnitInterceptor.kt", i = {0, 0, 0, 0}, l = {19}, m = "process$suspendImpl", n = {"$this", "context", "adLinkInfo", "adUnitState"}, nl = {-1}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdUnitInterceptor.process$suspendImpl(AdUnitInterceptor.this, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object process$suspendImpl(AdUnitInterceptor adUnitInterceptor, Context context, AdLinkInfo adLinkInfo, AdUnitState adUnitState, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean zBooleanValue;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = adUnitInterceptor.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = adUnitInterceptor.new AnonymousClass1(continuation);
        }
        Object objProcess = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(objProcess);
            AdUnitInterceptor adUnitInterceptor2 = adUnitInterceptor.mInterceptor;
            if (adUnitInterceptor2 != null) {
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(adUnitInterceptor);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(adUnitState);
                anonymousClass1.label = 1;
                objProcess = adUnitInterceptor2.process(context, adLinkInfo, adUnitState, anonymousClass1);
                if (objProcess == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(objProcess);
        zBooleanValue = ((Boolean) objProcess).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Nullable
    public Object process(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull Continuation<? super Boolean> continuation) {
        return process$suspendImpl(this, context, adLinkInfo, adUnitState, continuation);
    }

    public final void setAdInterceptor(@NotNull AdUnitInterceptor interceptor) {
        interceptor.getClass();
        this.mInterceptor = interceptor;
    }
}
