package com.unity3d.ads.adplayer;

import android.app.Activity;
import com.unity3d.ads.core.data.repository.FocusState;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rj9;
import defpackage.ws1;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Landroid/app/Activity;", "<anonymous>", "(Lws1;)Landroid/app/Activity;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1", f = "DisplayRecoverer.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
public final class DisplayRecoverer$attemptDisplayRecovery$foregrounded$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Activity>, Object> {
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(DisplayRecoverer displayRecoverer, Continuation<? super DisplayRecoverer$attemptDisplayRecovery$foregrounded$1> continuation) {
        super(2, continuation);
        this.this$0 = displayRecoverer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisplayRecoverer$attemptDisplayRecovery$foregrounded$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Activity> continuation) {
        return ((DisplayRecoverer$attemptDisplayRecovery$foregrounded$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        final rj9 focusState = this.this$0.focusRepository.getFocusState();
        gr3 gr3Var = new gr3() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$foregrounded$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "DisplayRecoverer.kt", i = {}, l = {53}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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

                public AnonymousClass2(ir3 ir3Var) {
                    this.$this_unsafeFlow = ir3Var;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.ir3
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    WeakReference<Activity> activity;
                    Activity activity2;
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
                    Activity activity3 = null;
                    if (i3 == 0) {
                        b.b(obj2);
                        ir3 ir3Var = this.$this_unsafeFlow;
                        FocusState focusState = (FocusState) obj;
                        FocusState.Focused focused = focusState instanceof FocusState.Focused ? (FocusState.Focused) focusState : null;
                        if (focused != null && (activity = focused.getActivity()) != null && (activity2 = activity.get()) != null && !(activity2 instanceof FullScreenWebViewDisplay)) {
                            activity3 = activity2;
                        }
                        if (activity3 != null) {
                            anonymousClass1.label = 1;
                            if (ir3Var.emit(activity3, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i3 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        b.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // defpackage.gr3
            public Object collect(ir3 ir3Var, Continuation continuation) {
                Object objCollect = focusState.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        this.label = 1;
        Object objJ = e.j(gr3Var, this);
        return objJ == coroutine_suspended ? coroutine_suspended : objJ;
    }
}
