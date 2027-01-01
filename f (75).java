package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.z;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import defpackage.abc;
import defpackage.apa;
import defpackage.b46;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.dd1;
import defpackage.dpa;
import defpackage.e94;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.l57;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u44;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yt9;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements j, p {
    public final gn8 A;
    public final f0 B;
    public final f0 C;
    public final i D;
    public final h E;
    public boolean F;
    public int G;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i a;
    public final boolean b;
    public final boolean c;
    public final l d;
    public final boolean e;
    public final float f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final uq1 f1871i;
    public final b0 j;
    public final b0 k;
    public final String l;
    public final f0 m;
    public final f0 n;
    public final f0 o;
    public final gn8 p;
    public final f0 q;
    public final gn8 r;
    public int s;
    public final boolean t;
    public final String u;
    public final String v;
    public final boolean w;
    public final com.facebook.login.j x;
    public final w y;
    public final f0 z;

    public f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar, boolean z, Boolean bool, int i2, boolean z2, boolean z3, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar2, o0 o0Var, l lVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar2) {
        a0 zVar;
        context.getClass();
        iVar2.getClass();
        o0Var.getClass();
        this.a = iVar;
        this.b = z2;
        this.c = z3;
        this.d = lVar;
        this.e = lVar2.a;
        this.f = lVar2.b;
        this.g = lVar2.c;
        this.f1870h = lVar2.d;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.f1871i = uq1VarB;
        final int i3 = 0;
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.j = b0VarD;
        this.k = b0VarD;
        String absolutePath = iVar.d;
        File file = iVar.b;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h hVar = iVar.g;
        this.l = absolutePath;
        f0 f0VarD = abc.d(Boolean.valueOf(z));
        this.m = f0VarD;
        this.n = f0VarD;
        f0 f0VarD2 = abc.d(new u(0L));
        this.o = f0VarD2;
        this.p = new gn8(f0VarD2);
        Boolean bool2 = Boolean.FALSE;
        f0 f0VarD3 = abc.d(bool2);
        this.q = f0VarD3;
        this.r = new gn8(f0VarD3);
        boolean z4 = com.moloco.sdk.service_locator.g.b().b;
        this.t = z4;
        if (!z4) {
            absolutePath = file.getAbsolutePath();
            absolutePath.getClass();
        }
        this.u = absolutePath;
        String absolutePath2 = file.getAbsolutePath();
        absolutePath2.getClass();
        this.v = absolutePath2;
        final int i4 = 1;
        this.w = iVar.e != null;
        List list = hVar != null ? hVar.e : null;
        List list2 = hVar != null ? hVar.f : null;
        s sVarA = t.a();
        sVarA.getClass();
        com.facebook.login.j jVar = new com.facebook.login.j();
        jVar.a = list;
        jVar.b = list2;
        jVar.c = sVarA;
        this.x = jVar;
        i0 i0Var = hVar != null ? hVar.a : null;
        Integer numValueOf = hVar != null ? Integer.valueOf(hVar.b) : null;
        Integer numValueOf2 = hVar != null ? Integer.valueOf(hVar.c) : null;
        String str = hVar != null ? hVar.d : null;
        w wVar = new w(i0Var, numValueOf, numValueOf2, str, uq1VarB, context, iVar2, o0Var, new Function0(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.e
            public final /* synthetic */ f b;

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$1", f = "LinearControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                public int a;
                public /* synthetic */ boolean b;
                public final /* synthetic */ f c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(f fVar, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.c = fVar;
                }

                public final Object a(boolean z, Continuation<? super Unit> continuation) {
                    return ((a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.c, continuation);
                    aVar.b = ((Boolean) obj).booleanValue();
                    return aVar;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    boolean z = this.b;
                    f fVar = this.c;
                    if (z) {
                        i iVar = fVar.D;
                        Integer numBoxInt = Boxing.boxInt(fVar.G);
                        String str = this.c.l;
                        List list = iVar.f;
                        if (list != null) {
                            iVar.k.a(list, null, numBoxInt, str);
                        }
                    } else {
                        i iVar2 = fVar.D;
                        Integer numBoxInt2 = Boxing.boxInt(fVar.G);
                        String str2 = this.c.l;
                        List list2 = iVar2.e;
                        if (list2 != null) {
                            iVar2.k.a(list2, null, numBoxInt2, str2);
                        }
                    }
                    return Unit.a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$onEvent$1", f = "LinearControllerImpl.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
            public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                public int a;
                public final /* synthetic */ f b;
                public final /* synthetic */ d c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(f fVar, d dVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.b = fVar;
                    this.c = dVar;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                    return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.b, this.c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.a;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        b0 b0Var = this.b.j;
                        d dVar = this.c;
                        this.a = 1;
                        if (b0Var.emit(dVar, this) == coroutine_suspended) {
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
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$vastPrivacyIcon$1", f = "LinearControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public final class c extends SuspendLambda implements u44 {
                public int a;
                public /* synthetic */ boolean b;
                public /* synthetic */ Object c;

                public c(Continuation<? super c> continuation) {
                    super(3, continuation);
                }

                public final Object a(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s> continuation) {
                    c cVar = new c(continuation);
                    cVar.b = z;
                    cVar.c = sVar;
                    return cVar.invokeSuspend(Unit.a);
                }

                @Override // defpackage.u44
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) obj2, (Continuation) obj3);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    boolean z = this.b;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) this.c;
                    if (z) {
                        return sVar;
                    }
                    return null;
                }
            }

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                f fVar = this.b;
                switch (i5) {
                    case 0:
                        com.facebook.login.j jVar2 = fVar.x;
                        Integer numValueOf3 = Integer.valueOf(fVar.G);
                        String str2 = fVar.l;
                        List list3 = (List) jVar2.a;
                        if (list3 != null) {
                            ((s) jVar2.c).a(list3, null, numValueOf3, str2);
                            jVar2.a = null;
                        }
                        break;
                    default:
                        com.facebook.login.j jVar3 = fVar.x;
                        Integer numValueOf4 = Integer.valueOf(fVar.G);
                        String str3 = fVar.l;
                        List list4 = (List) jVar3.b;
                        if (list4 != null) {
                            ((s) jVar3.c).a(list4, null, numValueOf4, str3);
                            jVar3.b = null;
                        }
                        break;
                }
                return Unit.a;
            }
        }, new Function0(this) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.e
            public final /* synthetic */ f b;

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$1", f = "LinearControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                public int a;
                public /* synthetic */ boolean b;
                public final /* synthetic */ f c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(f fVar, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.c = fVar;
                }

                public final Object a(boolean z, Continuation<? super Unit> continuation) {
                    return ((a) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.c, continuation);
                    aVar.b = ((Boolean) obj).booleanValue();
                    return aVar;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    boolean z = this.b;
                    f fVar = this.c;
                    if (z) {
                        i iVar = fVar.D;
                        Integer numBoxInt = Boxing.boxInt(fVar.G);
                        String str = this.c.l;
                        List list = iVar.f;
                        if (list != null) {
                            iVar.k.a(list, null, numBoxInt, str);
                        }
                    } else {
                        i iVar2 = fVar.D;
                        Integer numBoxInt2 = Boxing.boxInt(fVar.G);
                        String str2 = this.c.l;
                        List list2 = iVar2.e;
                        if (list2 != null) {
                            iVar2.k.a(list2, null, numBoxInt2, str2);
                        }
                    }
                    return Unit.a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$onEvent$1", f = "LinearControllerImpl.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
            public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                public int a;
                public final /* synthetic */ f b;
                public final /* synthetic */ d c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(f fVar, d dVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.b = fVar;
                    this.c = dVar;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                    return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.b, this.c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i2 = this.a;
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        b0 b0Var = this.b.j;
                        d dVar = this.c;
                        this.a = 1;
                        if (b0Var.emit(dVar, this) == coroutine_suspended) {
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
            @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.LinearControllerImpl$vastPrivacyIcon$1", f = "LinearControllerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public final class c extends SuspendLambda implements u44 {
                public int a;
                public /* synthetic */ boolean b;
                public /* synthetic */ Object c;

                public c(Continuation<? super c> continuation) {
                    super(3, continuation);
                }

                public final Object a(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s> continuation) {
                    c cVar = new c(continuation);
                    cVar.b = z;
                    cVar.c = sVar;
                    return cVar.invokeSuspend(Unit.a);
                }

                @Override // defpackage.u44
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return a(((Boolean) obj).booleanValue(), (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) obj2, (Continuation) obj3);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    m55.getCOROUTINE_SUSPENDED();
                    if (this.a != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                    boolean z = this.b;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) this.c;
                    if (z) {
                        return sVar;
                    }
                    return null;
                }
            }

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                f fVar = this.b;
                switch (i5) {
                    case 0:
                        com.facebook.login.j jVar2 = fVar.x;
                        Integer numValueOf3 = Integer.valueOf(fVar.G);
                        String str2 = fVar.l;
                        List list3 = (List) jVar2.a;
                        if (list3 != null) {
                            ((s) jVar2.c).a(list3, null, numValueOf3, str2);
                            jVar2.a = null;
                        }
                        break;
                    default:
                        com.facebook.login.j jVar3 = fVar.x;
                        Integer numValueOf4 = Integer.valueOf(fVar.G);
                        String str3 = fVar.l;
                        List list4 = (List) jVar3.b;
                        if (list4 != null) {
                            ((s) jVar3.c).a(list4, null, numValueOf4, str3);
                            jVar3.b = null;
                        }
                        break;
                }
                return Unit.a;
            }
        });
        this.y = wVar;
        f0 f0VarD4 = abc.d(bool2);
        this.z = f0VarD4;
        this.A = kotlinx.coroutines.flow.e.u(new kotlinx.coroutines.flow.a0(f0VarD4, wVar.f1876h, new e.c(null)), uq1VarB, new e0(Long.MAX_VALUE), null);
        f0 f0VarD5 = abc.d(bool2);
        this.B = f0VarD5;
        this.C = f0VarD5;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.k kVar = iVar.f;
        this.D = new i(iVar2, kVar.a, kVar.b, kVar.c, kVar.d, kVar.e, kVar.f, kVar.g, kVar.f1864h, kVar.f1865i, kVar.j, kVar.k, kVar.l, kVar.m, kVar.n, kVar.o);
        kotlinx.coroutines.flow.e.o(new bs3(f0VarD5, new e.a(this, null), 1), uq1VarB);
        a0 a0Var = iVar.a;
        if (Intrinsics.b(bool, bool2)) {
            zVar = null;
        } else if (Intrinsics.b(bool, Boolean.TRUE)) {
            zVar = new z(((long) i2) * 1000);
        } else {
            if (bool != null) {
                l2c.g();
                throw null;
            }
            zVar = a0Var;
        }
        this.E = new h(zVar);
    }

    public final void a() {
        h hVar = this.E;
        hVar.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "LinearGoNextActionImpl", "Canceling timer", null, false, 12, null);
        yt9 yt9Var = hVar.d;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        boolean zBooleanValue = ((Boolean) this.q.getValue()).booleanValue();
        long j = this.G;
        long j2 = this.s;
        if (zBooleanValue && j2 > 0) {
            j = j2 - 100;
            if (j < 0) {
                j = 0;
            }
        }
        u uVar = new u(Long.valueOf(j));
        f0 f0Var = this.o;
        f0Var.getClass();
        f0Var.k(null, uVar);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0186  */
    public final void d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar) {
        Pair pair;
        Integer num;
        double d;
        int i2;
        int iIntValue;
        boolean z;
        boolean z2;
        Integer num2 = 0;
        pVar.getClass();
        boolean z3 = pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l;
        if (z3) {
            int i3 = (int) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l) pVar).a;
            pair = new Pair(Integer.valueOf(i3), Integer.valueOf(i3));
        } else if (pVar instanceof n) {
            n nVar = (n) pVar;
            pair = new Pair(Integer.valueOf((int) nVar.a), Integer.valueOf((int) nVar.b));
        } else {
            if (!(pVar instanceof o)) {
                if (pVar.equals(m.a)) {
                    return;
                }
                l2c.g();
                return;
            }
            pair = new Pair(Integer.valueOf(this.G), Integer.valueOf((int) ((o) pVar).a));
        }
        int iIntValue2 = ((Number) pair.component1()).intValue();
        int iIntValue3 = ((Number) pair.component2()).intValue();
        this.G = iIntValue2;
        double d2 = 100.0d;
        if (this.F || (pVar instanceof o)) {
            num = num2;
            d = 100.0d;
        } else {
            i iVar = this.D;
            s sVar = iVar.k;
            double d3 = (((double) iIntValue2) / ((double) iIntValue3)) * 100.0d;
            ArrayList arrayList = iVar.n;
            List listSubList = arrayList.subList(iVar.o, arrayList.size());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listSubList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    d = d2;
                    break;
                }
                Object next = it.next();
                d = d2;
                if (((k) next).b > d3) {
                    break;
                }
                arrayList2.add(next);
                d2 = d;
            }
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList2, 10));
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                arrayList3.add(((k) obj).a);
            }
            Integer numValueOf = Integer.valueOf(iIntValue2);
            String str = this.l;
            sVar.a(arrayList3, null, numValueOf, str);
            iVar.o = arrayList2.size() + iVar.o;
            ArrayList arrayList4 = iVar.l;
            List listSubList2 = arrayList4.subList(iVar.m, arrayList4.size());
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = listSubList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    num = num2;
                    break;
                }
                Object next2 = it2.next();
                num = num2;
                if (((a) next2).b > iIntValue2) {
                    break;
                }
                arrayList5.add(next2);
                num2 = num;
            }
            ArrayList arrayList6 = new ArrayList(dd1.o(arrayList5, 10));
            int size2 = arrayList5.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList5.get(i5);
                i5++;
                arrayList6.add(((a) obj2).a);
            }
            sVar.a(arrayList6, null, Integer.valueOf(iIntValue2), str);
            iVar.m = arrayList5.size() + iVar.m;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar2 = this.a;
        if (z3) {
            this.s = iIntValue3;
            f0 f0Var = this.q;
            boolean zBooleanValue = ((Boolean) f0Var.getValue()).booleanValue();
            Boolean bool = Boolean.TRUE;
            f0Var.getClass();
            f0Var.k(null, bool);
            if (this.F || zBooleanValue) {
                z2 = false;
            } else {
                f(b.b);
                String str2 = iVar2.e;
                if (str2 != null) {
                    this.d.b(str2);
                }
                if (this.c) {
                    z2 = false;
                    i(false, g.a);
                } else {
                    z2 = false;
                }
            }
            this.F = z2;
        }
        h hVar = this.E;
        f0 f0Var2 = hVar.f;
        a0 a0Var = hVar.a;
        double d4 = (((double) iIntValue2) / ((double) iIntValue3)) * d;
        if (iIntValue2 >= iIntValue3) {
            f0Var2.getClass();
            f0Var2.k(null, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c.a);
        } else if (a0Var == null) {
            f0Var2.getClass();
            f0Var2.k(null, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e.a);
        } else if (hVar.d == null) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", "Starting timer", null, false, 12, null);
            if (a0Var instanceof y) {
                MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", "Offset Percents detected", null, false, 12, null);
                int i6 = (int) d4;
                int i7 = new IntRange(i6, ((y) a0Var).a, 1).b - i6;
                if (i7 < 0) {
                    i7 = 0;
                }
                double d5 = (((double) (i7 * iIntValue3)) / d) / 1000.0d;
                if (d5 < 0.0d) {
                    d5 = 0.0d;
                }
                if (Double.isNaN(d5) || d5 <= 0.0d) {
                    i2 = 0;
                } else if (d5 >= 4.294967295E9d) {
                    i2 = -1;
                } else if (d5 <= 2.147483647E9d) {
                    i2 = (int) d5;
                    apa apaVar = dpa.b;
                } else {
                    apa apaVar2 = dpa.b;
                    i2 = ((int) (d5 - 2.147483647E9d)) + Integer.MAX_VALUE;
                }
                hVar.a(((long) i2) & 4294967295L);
            } else if (!(a0Var instanceof z)) {
                l2c.g();
                return;
            } else {
                MolocoLogger.info$default(molocoLogger, "LinearGoNextActionImpl", "Offset Millis detected", null, false, 12, null);
                hVar.a(((z) a0Var).a / 1000);
            }
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h hVar2 = iVar2.g;
        if (hVar2 == null) {
            return;
        }
        a0 a0Var2 = hVar2.f1863h;
        Long l = hVar2.g;
        if (a0Var2 instanceof y) {
            iIntValue = (iIntValue3 / 100) * ((y) a0Var2).a;
        } else {
            iIntValue = a0Var2 instanceof z ? (int) ((z) a0Var2).a : 0;
        }
        IntRange intRange = new IntRange(0, iIntValue3, 1);
        if (intRange.isEmpty()) {
            l57.u(intRange, "Cannot coerce value to an empty range: ");
            return;
        }
        if (iIntValue < num.intValue()) {
            iIntValue = num.intValue();
        } else {
            int i8 = intRange.b;
            if (iIntValue > Integer.valueOf(i8).intValue()) {
                iIntValue = Integer.valueOf(i8).intValue();
            }
        }
        if (l != null) {
            long j = iIntValue;
            long jLongValue = l.longValue() + j;
            long j2 = iIntValue2;
            if (j > j2 || j2 > jLongValue) {
                z = false;
            } else {
                z = true;
            }
        } else if (iIntValue2 >= iIntValue) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        f0 f0Var3 = this.z;
        f0Var3.getClass();
        f0Var3.k(null, boolValueOf);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.f1871i, null);
        this.y.destroy();
    }

    public final void f(d dVar) {
        ki1.C(this.f1871i, null, null, new e.b(this, dVar, null), 3);
    }

    public final void g(a$a$c$a a_a_c_a) {
        a_a_c_a.getClass();
        i iVar = this.D;
        iVar.getClass();
        q qVar = (q) iVar.j;
        qVar.getClass();
        qVar.a.remove(a_a_c_a);
    }

    public final void h(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
        cVar.getClass();
        i iVar = this.D;
        iVar.getClass();
        cVar.getClass();
        ((q) iVar.j).a(cVar);
    }

    public final void i(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar) {
        String str = this.a.e;
        if (str != null) {
            if (z) {
                Integer numValueOf = Integer.valueOf(this.G);
                i iVar = this.D;
                iVar.getClass();
                fVar.getClass();
                List list = iVar.b;
                if (list != null) {
                    s sVar = iVar.k;
                    ArrayList arrayListB = ((q) iVar.j).b();
                    com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar2 = iVar.a;
                    sVar.getClass();
                    iVar2.getClass();
                    if (!list.isEmpty()) {
                        ki1.C(sVar.b, null, null, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.m.a(list, iVar2, fVar, sVar, arrayListB, null, numValueOf, this.l, null), 3);
                    }
                    iVar.b = null;
                }
            }
            this.d.a(str);
            f(b.a);
        }
    }

    public final void j(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        f0 f0Var = this.m;
        f0Var.getClass();
        f0Var.k(null, boolValueOf);
        int i2 = this.G;
        String str = this.l;
        i iVar = this.D;
        if (z) {
            Integer numValueOf = Integer.valueOf(i2);
            List list = iVar.c;
            if (list != null) {
                iVar.k.a(list, null, numValueOf, str);
                return;
            }
            return;
        }
        Integer numValueOf2 = Integer.valueOf(i2);
        List list2 = iVar.d;
        if (list2 != null) {
            iVar.k.a(list2, null, numValueOf2, str);
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public final cv9 l() {
        return this.E.f;
    }
}
