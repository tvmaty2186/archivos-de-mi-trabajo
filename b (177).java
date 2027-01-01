package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bx2;
import defpackage.d12;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.k53;
import defpackage.m55;
import defpackage.qla;
import defpackage.ws1;
import defpackage.zr6;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ds5 b;
    public final /* synthetic */ androidx.compose.animation.core.a c;
    public final /* synthetic */ zr6 d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$1$1", f = "RewardedCountDownTimerCustom.kt", i = {0, 1}, l = {96, 104}, m = "invokeSuspend", n = {"currentSeconds", "currentSeconds"}, s = {"I$0", "I$0"})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ androidx.compose.animation.core.a e;
        public final /* synthetic */ Function0<Unit> f;
        public final /* synthetic */ zr6 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i2, int i3, androidx.compose.animation.core.a aVar, Function0<Unit> function0, zr6 zr6Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = i2;
            this.d = i3;
            this.e = aVar;
            this.f = function0;
            this.g = zr6Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.c, this.d, this.e, this.f, this.g, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00a9  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11 */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r8v12, types: [int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r1;
            ?? r2;
            ?? r0;
            int i2;
            ?? r3;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = this.b;
            try {
                if (i3 == 0) {
                    kotlin.b.b(obj);
                    int iIntValue = ((Number) this.g.getValue()).intValue();
                    r2 = this.c;
                    float fA = c0.a(r2, this.d);
                    try {
                        if (r2 < iIntValue) {
                            ?? r8 = iIntValue - r2;
                            if (r8 < 0) {
                                i2 = r8;
                                i2 = 0;
                            }
                            i2 = r8;
                            int i4 = i2 * 1000;
                            int i5 = i4 >= 0 ? i4 : 0;
                            androidx.compose.animation.core.a aVar = this.e;
                            Float fBoxFloat = Boxing.boxFloat(fA);
                            qla qlaVarS = d12.S(i5, k53.b, 2);
                            this.a = r2;
                            this.b = 1;
                            if (androidx.compose.animation.core.a.c(aVar, fBoxFloat, qlaVarS, this) != coroutine_suspended) {
                                r3 = r2;
                            }
                        } else {
                            androidx.compose.animation.core.a aVar2 = this.e;
                            Float fBoxFloat2 = Boxing.boxFloat(fA);
                            this.a = r2;
                            this.b = 2;
                            if (aVar2.e(fBoxFloat2, this) != coroutine_suspended) {
                                r0 = r2;
                                Unit unit = Unit.a;
                                r3 = r0;
                            }
                        }
                        return coroutine_suspended;
                    } catch (CancellationException unused) {
                        this.g.setValue(Integer.valueOf((int) r2));
                        if (this.c == 0) {
                            this.f.invoke();
                        }
                    } catch (Throwable th) {
                        th = th;
                        r1 = r2;
                        this.g.setValue(Integer.valueOf((int) r1));
                        if (this.c == 0) {
                            this.f.invoke();
                        }
                        throw th;
                    }
                } else if (i3 == 1) {
                    int i6 = this.a;
                    kotlin.b.b(obj);
                    r3 = i6;
                } else {
                    if (i3 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    int i7 = this.a;
                    kotlin.b.b(obj);
                    r0 = i7;
                    Unit unit2 = Unit.a;
                    r3 = r0;
                }
                this.g.setValue(Integer.valueOf((int) r3));
                if (this.c == 0) {
                    this.f.invoke();
                }
            } catch (CancellationException unused2) {
                r2 = coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                r1 = coroutine_suspended;
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$2$1", f = "RewardedCountDownTimerCustom.kt", i = {}, l = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class C0349b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ androidx.compose.animation.core.a b;
        public final /* synthetic */ zr6 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0349b(androidx.compose.animation.core.a aVar, zr6 zr6Var, Continuation<? super C0349b> continuation) {
            super(2, continuation);
            this.b = aVar;
            this.c = zr6Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C0349b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0349b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                if (!((Boolean) this.c.getValue()).booleanValue()) {
                    androidx.compose.animation.core.a aVar = this.b;
                    this.a = 1;
                    if (aVar.f(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    }

    public /* synthetic */ b(ds5 ds5Var, androidx.compose.animation.core.a aVar, zr6 zr6Var, int i2) {
        this.a = i2;
        this.b = ds5Var;
        this.c = aVar;
        this.d = zr6Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        final zr6 zr6Var = this.d;
        final androidx.compose.animation.core.a aVar = this.c;
        ds5 ds5Var = this.b;
        bx2 bx2Var = (bx2) obj;
        switch (i2) {
            case 0:
                bx2Var.getClass();
                final int i3 = 0;
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.f
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(ds5 ds5Var2, Lifecycle$Event lifecycle$Event) {
                        int i4 = i3;
                        zr6 zr6Var2 = zr6Var;
                        androidx.compose.animation.core.a aVar2 = aVar;
                        switch (i4) {
                            case 0:
                                ds5Var2.getClass();
                                lifecycle$Event.getClass();
                                int i5 = h.a[lifecycle$Event.ordinal()];
                                if (i5 == 1) {
                                    zr6Var2.setValue(Boolean.FALSE);
                                } else if (i5 == 2 && ((Number) aVar2.d()).floatValue() > 0.0f) {
                                    zr6Var2.setValue(Boolean.TRUE);
                                }
                                break;
                            default:
                                ds5Var2.getClass();
                                lifecycle$Event.getClass();
                                int i6 = k.a[lifecycle$Event.ordinal()];
                                if (i6 == 1) {
                                    zr6Var2.setValue(Boolean.FALSE);
                                } else if (i6 == 2 && ((Number) aVar2.d()).floatValue() > 0.0f) {
                                    zr6Var2.setValue(Boolean.TRUE);
                                }
                                break;
                        }
                    }
                };
                ds5Var.getLifecycle().a(lifecycleEventObserver);
                return new g(ds5Var, lifecycleEventObserver, i3);
            default:
                bx2Var.getClass();
                final int i4 = 1;
                LifecycleEventObserver lifecycleEventObserver2 = new LifecycleEventObserver() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.f
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(ds5 ds5Var2, Lifecycle$Event lifecycle$Event) {
                        int i5 = i4;
                        zr6 zr6Var2 = zr6Var;
                        androidx.compose.animation.core.a aVar2 = aVar;
                        switch (i5) {
                            case 0:
                                ds5Var2.getClass();
                                lifecycle$Event.getClass();
                                int i6 = h.a[lifecycle$Event.ordinal()];
                                if (i6 == 1) {
                                    zr6Var2.setValue(Boolean.FALSE);
                                } else if (i6 == 2 && ((Number) aVar2.d()).floatValue() > 0.0f) {
                                    zr6Var2.setValue(Boolean.TRUE);
                                }
                                break;
                            default:
                                ds5Var2.getClass();
                                lifecycle$Event.getClass();
                                int i7 = k.a[lifecycle$Event.ordinal()];
                                if (i7 == 1) {
                                    zr6Var2.setValue(Boolean.FALSE);
                                } else if (i7 == 2 && ((Number) aVar2.d()).floatValue() > 0.0f) {
                                    zr6Var2.setValue(Boolean.TRUE);
                                }
                                break;
                        }
                    }
                };
                ds5Var.getLifecycle().a(lifecycleEventObserver2);
                return new g(ds5Var, lifecycleEventObserver2, i4);
        }
    }
}
