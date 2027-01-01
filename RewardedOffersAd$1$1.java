package com.unity3d.ads;

import com.unity3d.ads.core.data.model.AdObjectState;
import defpackage.as6;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.o;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.RewardedOffersAd$1$1", f = "RewardedOffersAd.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
public final class RewardedOffersAd$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RewardedOffersAd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedOffersAd$1$1(RewardedOffersAd rewardedOffersAd, Continuation<? super RewardedOffersAd$1$1> continuation) {
        super(2, continuation);
        this.this$0 = rewardedOffersAd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardedOffersAd$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RewardedOffersAd$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            final as6 state = this.this$0.adObject.getState();
            final AdObjectState adObjectState = AdObjectState.EXPIRED;
            o oVar = new o(new gr3() { // from class: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements ir3 {
                    final /* synthetic */ ir3 $this_unsafeFlow;
                    final /* synthetic */ AdObjectState receiver$inlined;

                    /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2", f = "RewardedOffersAd.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(ir3 ir3Var, AdObjectState adObjectState) {
                        this.$this_unsafeFlow = ir3Var;
                        this.receiver$inlined = adObjectState;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // defpackage.ir3
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i2 = anonymousClass1.label;
                            if ((i2 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                        int i3 = anonymousClass1.label;
                        if (i3 == 0) {
                            kotlin.b.b(obj2);
                            ir3 ir3Var = this.$this_unsafeFlow;
                            if (this.receiver$inlined.equals(obj)) {
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i3 != 1) {
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.b.b(obj2);
                        }
                        return Unit.a;
                    }
                }

                @Override // defpackage.gr3
                public Object collect(ir3 ir3Var, Continuation continuation) {
                    Object objCollect = state.collect(new AnonymousClass2(ir3Var, adObjectState), continuation);
                    return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
                }
            });
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (oVar.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }

    /* JADX INFO: renamed from: com.unity3d.ads.RewardedOffersAd$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements ir3 {
        final /* synthetic */ RewardedOffersAd this$0;

        public AnonymousClass2(RewardedOffersAd rewardedOffersAd) {
            this.this$0 = rewardedOffersAd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit emit$lambda$0(RewardedOffersAd rewardedOffersAd) {
            AdExpiredListener<RewardedOffersAd> onAdExpired = rewardedOffersAd.getOnAdExpired();
            if (onAdExpired != null) {
                onAdExpired.onAdExpired(rewardedOffersAd);
            }
            return Unit.a;
        }

        public final Object emit(AdObjectState adObjectState, Continuation<? super Unit> continuation) {
            this.this$0.safeCallbackInvoke.invoke(new a(this.this$0, 3));
            return Unit.a;
        }

        @Override // defpackage.ir3
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((AdObjectState) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
