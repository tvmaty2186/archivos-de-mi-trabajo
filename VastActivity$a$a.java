package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Context;
import android.content.Intent;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u;
import defpackage.abc;
import defpackage.bs3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xh5;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2", f = "VastActivity.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
public final class VastActivity$a$a extends SuspendLambda implements Function2<ws1, Continuation<? super xh5>, Object> {
    public int a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a b;
    public final /* synthetic */ u c;
    public final /* synthetic */ Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ String f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super xh5>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ u e;
        public final /* synthetic */ String f;

        /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1", f = "VastActivity.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0350a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> b;

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1$1", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0351a extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Continuation<? super Unit>, Object> {
                public int a;
                public /* synthetic */ Object b;
                public final /* synthetic */ Function1<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0351a(Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> function1, Continuation<? super C0351a> continuation) {
                    super(2, continuation);
                    this.c = function1;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar, Continuation<? super Unit> continuation) {
                    return ((C0351a) create(eVar, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0351a c0351a = new C0351a(this.c, continuation);
                    c0351a.b = obj;
                    return c0351a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    this.c.invoke((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e) this.b);
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a$a$a$b */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$1$2", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Continuation<? super Boolean>, Object> {
                public int a;
                public /* synthetic */ Object b;

                public b(Continuation<? super b> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar, Continuation<? super Boolean> continuation) {
                    return ((b) create(eVar, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    b bVar = new b(continuation);
                    bVar.b = obj;
                    return bVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e) this.b;
                    b0 b0Var = VastActivity.A;
                    return Boxing.boxBoolean((eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) || Intrinsics.b(eVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.d));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0350a(Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> function1, Continuation<? super C0350a> continuation) {
                super(2, continuation);
                this.b = function1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((C0350a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0350a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.a;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    bs3 bs3Var = new bs3(VastActivity.A, new C0351a(this.b, null), 1);
                    b bVar = new b(null);
                    this.a = 1;
                    if (kotlinx.coroutines.flow.e.m(bs3Var, bVar, this) == coroutine_suspended) {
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
        }

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$Companion$showAd$2$1$2", f = "VastActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ Context b;
            public final /* synthetic */ u c;
            public final /* synthetic */ String d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Context context, u uVar, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.b = context;
                this.c = uVar;
                this.d = str;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Boolean bool;
                String str;
                m55.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                Context context = this.b;
                Intent intent = new Intent(this.b, (Class<?>) VastActivity.class);
                u uVar = this.c;
                String str2 = this.d;
                boolean z = uVar.a;
                com.moloco.sdk.internal.ortb.model.q qVar = uVar.f1897i;
                com.moloco.sdk.internal.ortb.model.s sVar = uVar.j;
                intent.putExtra("START_MUTED", z);
                intent.putExtra("CLOSE_DELAY_SECONDS", uVar.d);
                intent.putExtra("DEC_DELAY_SECONDS", uVar.e);
                Boolean bool2 = uVar.b;
                if (bool2 != null) {
                    intent.putExtra("SKIP_ENABLED", bool2.booleanValue());
                }
                intent.putExtra("SKIP_DELAY_SECONDS", uVar.c);
                intent.putExtra("AUTO_STORE_ON_SKIP", uVar.f);
                intent.putExtra("AUTO_STORE_ON_COMPLETE", uVar.g);
                if (qVar != null) {
                    intent.putExtra("ANDROID_INLINE_ENABLED", qVar.a);
                }
                if (qVar != null) {
                    String str3 = qVar.b;
                    str3.getClass();
                    intent.putExtra("ANDROID_INLINE_URL", str3);
                }
                if (sVar != null) {
                    intent.putExtra("ANDROID_AUTOINLINE_ENABLED", true);
                }
                if (sVar != null) {
                    intent.putExtra("ANDROID_AUTOINLINE_SKIP", sVar.a);
                }
                if (sVar != null) {
                    String str4 = sVar.b;
                    str4.getClass();
                    intent.putExtra("ANDROID_AUTOINLINE_EVENTLINK", str4);
                }
                if (sVar != null && (str = sVar.c) != null) {
                    intent.putExtra("ANDROID_AUTOINLINE_CLICKTHROUGH", str);
                }
                if (sVar != null && (bool = sVar.d) != null) {
                    intent.putExtra("ANDROID_AUTOINLINE_FORCE_FULLSCREEN", bool.booleanValue());
                }
                if (str2 != null) {
                    intent.putExtra("BUNDLE_ID", str2);
                }
                intent.setFlags(268435456);
                context.startActivity(intent);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> function1, Context context, u uVar, String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = function1;
            this.d = context;
            this.e = uVar;
            this.f = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super xh5> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.c, this.d, this.e, this.f, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ws1 ws1Var = (ws1) this.b;
            b0 b0Var = VastActivity.A;
            VastActivity.F = ki1.C(ws1Var, null, null, new C0350a(this.c, null), 3);
            return ki1.C(ws1Var, null, null, new b(this.d, this.e, this.f, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VastActivity$a$a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, u uVar, Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Unit> function1, Context context, String str, Continuation<? super VastActivity$a$a> continuation) {
        super(2, continuation);
        this.b = aVar;
        this.c = uVar;
        this.d = function1;
        this.e = context;
        this.f = str;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super xh5> continuation) {
        return ((VastActivity$a$a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VastActivity$a$a(this.b, this.c, this.d, this.e, this.f, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                b0 b0Var = VastActivity.A;
                VastActivity.C = this.b;
                u uVar = this.c;
                VastActivity.D = uVar.f1896h;
                a aVar = new a(this.d, this.e, uVar, this.f, null);
                this.a = 1;
                obj = abc.v(aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            xh5 xh5Var = (xh5) obj;
            b0 b0Var2 = VastActivity.A;
            VastActivity vastActivity = (VastActivity) VastActivity.B.get();
            if (vastActivity != null) {
                vastActivity.finish();
            }
            VastActivity.E = null;
            VastActivity.C = null;
            VastActivity.H = null;
            VastActivity.D = null;
            com.facebook.l.i();
            return xh5Var;
        } catch (Throwable th) {
            b0 b0Var3 = VastActivity.A;
            VastActivity vastActivity2 = (VastActivity) VastActivity.B.get();
            if (vastActivity2 != null) {
                vastActivity2.finish();
            }
            VastActivity.E = null;
            VastActivity.C = null;
            VastActivity.H = null;
            VastActivity.D = null;
            com.facebook.l.i();
            throw th;
        }
    }
}
