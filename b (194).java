package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

import defpackage.b88;
import defpackage.e88;
import defpackage.j2b;
import defpackage.m55;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e88 b;

    public /* synthetic */ b(e88 e88Var, int i2) {
        this.a = i2;
        this.b = e88Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        e88 e88Var = this.b;
        switch (i2) {
            case 0:
                return a.a(e88Var, (d) obj);
            default:
                return a.a(e88Var, (e) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.MediaStreamListenerFlow$streamStatusFlow$1", f = "MediaStreamListenerFlow.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<e88, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ c c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = cVar;
        }

        public static final Unit a(e88 e88Var, File file) {
            ((b88) e88Var).f(new f(file, new g(0L, 0L)));
            return Unit.a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.c, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            int i3 = 1;
            if (i2 == 0) {
                kotlin.b.b(obj);
                e88 e88Var = (e88) this.b;
                this.c.getClass();
                c cVar = this.c;
                cVar.c = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b(e88Var, 2);
                cVar.d = new b(e88Var, 0);
                cVar.e = new b(e88Var, i3);
                com.moloco.sdk.acm.services.d dVar = new com.moloco.sdk.acm.services.d(cVar, 13);
                this.a = 1;
                if (kotlinx.coroutines.channels.c.a(e88Var, dVar, this) == coroutine_suspended) {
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

        public static final Unit a(c cVar) {
            cVar.getClass();
            cVar.c = null;
            cVar.d = null;
            cVar.e = null;
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(e88 e88Var, Continuation<? super Unit> continuation) {
            return ((a) create(e88Var, continuation)).invokeSuspend(Unit.a);
        }

        public static final Unit a(e88 e88Var, File file, g gVar) {
            ((b88) e88Var).f(new f(file, gVar));
            return Unit.a;
        }

        public static final Unit a(e88 e88Var, d dVar) {
            ((b88) e88Var).f(dVar);
            return Unit.a;
        }

        public static final Unit a(e88 e88Var, e eVar) {
            ((b88) e88Var).f(eVar);
            return Unit.a;
        }
    }
}
