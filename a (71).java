package io.bidmachine.rendering.internal.repository;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import defpackage.bf6;
import defpackage.eb3;
import defpackage.gu8;
import defpackage.gyb;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.ofa;
import defpackage.px8;
import defpackage.qub;
import defpackage.tc0;
import defpackage.ws1;
import defpackage.wwa;
import defpackage.x20;
import defpackage.y02;
import defpackage.yzb;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public final gu8 a;
    public final ws1 b;
    public final io.bidmachine.rendering.internal.d c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class A extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(io.bidmachine.rendering.internal.repository.b bVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((A) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new A(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            io.bidmachine.util.cache.a aVar = (io.bidmachine.util.cache.a) this.b.d.getValue();
            if (aVar != null) {
                aVar.k(this.c);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0479a extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ eb3 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0479a(eb3 eb3Var, Continuation continuation) {
            super(2, continuation);
            this.c = eb3Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((C0479a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new C0479a(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            a.this.a.onError(this.c);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, Continuation continuation) {
            super(2, continuation);
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new b(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            a.this.a.onSuccess(this.c);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ gu8 b;
        final /* synthetic */ eb3 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(gu8 gu8Var, eb3 eb3Var, Continuation continuation) {
            super(2, continuation);
            this.b = gu8Var;
            this.c = eb3Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new c(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.onError(this.c);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ gu8 b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(gu8 gu8Var, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = gu8Var;
            this.c = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new d(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.b.onSuccess(this.c);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ bf6 c;
        final /* synthetic */ Object d;
        final /* synthetic */ gu8 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(io.bidmachine.rendering.internal.repository.b bVar, bf6 bf6Var, Object obj, gu8 gu8Var, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = bf6Var;
            this.d = obj;
            this.e = gu8Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new e(this.b, this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
        
            if (io.bidmachine.rendering.internal.repository.b.g(r1, r5, r2, r7) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
        
            if (io.bidmachine.rendering.internal.repository.b.f(r1, r5, r2, r7) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r7.a
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L27
                if (r1 == r5) goto L1d
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                goto L19
            L13:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r7)
                return r2
            L19:
                kotlin.b.b(r8)
                goto L6c
            L1d:
                kotlin.b.b(r8)
                kotlin.Result r8 = (kotlin.Result) r8
                java.lang.Object r8 = r8.getValue()
                goto L39
            L27:
                kotlin.b.b(r8)
                io.bidmachine.rendering.internal.repository.b r8 = r7.b
                bf6 r1 = r7.c
                java.lang.Object r6 = r7.d
                r7.a = r5
                java.lang.Object r8 = r8.j(r1, r6, r7)
                if (r8 != r0) goto L39
                goto L6b
            L39:
                boolean r1 = kotlin.Result.m812isFailureimpl(r8)
                if (r1 == 0) goto L40
                goto L41
            L40:
                r2 = r8
            L41:
                android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
                io.bidmachine.rendering.internal.repository.b r1 = r7.b
                gu8 r5 = r7.e
                if (r2 == 0) goto L52
                r7.a = r4
                java.lang.Object r7 = io.bidmachine.rendering.internal.repository.b.g(r1, r5, r2, r7)
                if (r7 != r0) goto L6c
                goto L6b
            L52:
                eb3 r2 = new eb3
                java.lang.Throwable r8 = kotlin.Result.m809exceptionOrNullimpl(r8)
                if (r8 != 0) goto L60
                io.bidmachine.rendering.internal.repository.b r8 = r7.b
                java.lang.Exception r8 = io.bidmachine.rendering.internal.repository.b.a(r8)
            L60:
                r2.<init>(r8)
                r7.a = r3
                java.lang.Object r7 = io.bidmachine.rendering.internal.repository.b.f(r1, r5, r2, r7)
                if (r7 != r0) goto L6c
            L6b:
                return r0
            L6c:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objJ = this.b.j(null, null, this);
            return objJ == m55.getCOROUTINE_SUSPENDED() ? objJ : Result.m805boximpl(objJ);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class g extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ bf6 b;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(bf6 bf6Var, io.bidmachine.rendering.internal.repository.b bVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = bf6Var;
            this.c = bVar;
            this.d = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((g) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new g(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
        
            if (r6 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r6.a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L16
                if (r1 != r3) goto L10
                goto L16
            L10:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                return r2
            L16:
                kotlin.b.b(r7)
                kotlin.Result r7 = (kotlin.Result) r7
                java.lang.Object r6 = r7.getValue()
                goto L55
            L20:
                kotlin.b.b(r7)
                android.graphics.BitmapFactory$Options r7 = new android.graphics.BitmapFactory$Options
                r7.<init>()
                android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565
                r7.inPreferredConfig = r1
                r1 = 0
                r7.inJustDecodeBounds = r1
                bf6 r1 = r6.b
                boolean r5 = r1 instanceof defpackage.wwa
                if (r5 == 0) goto L44
                io.bidmachine.rendering.internal.repository.b r2 = r6.c
                wwa r1 = (defpackage.wwa) r1
                java.lang.Object r3 = r6.d
                r6.a = r4
                java.lang.Object r6 = r2.c(r1, r3, r7, r6)
                if (r6 != r0) goto L55
                goto L54
            L44:
                boolean r4 = r1 instanceof defpackage.tc0
                if (r4 == 0) goto L5a
                io.bidmachine.rendering.internal.repository.b r2 = r6.c
                tc0 r1 = (defpackage.tc0) r1
                r6.a = r3
                java.lang.Object r6 = r2.b(r1, r7, r6)
                if (r6 != r0) goto L55
            L54:
                return r0
            L55:
                kotlin.Result r6 = kotlin.Result.m805boximpl(r6)
                return r6
            L5a:
                defpackage.l2c.g()
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class h extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objE = this.b.e(null, this);
            return objE == m55.getCOROUTINE_SUSPENDED() ? objE : Result.m805boximpl(objE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class i extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ wwa c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(io.bidmachine.rendering.internal.repository.b bVar, wwa wwaVar, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = wwaVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((i) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new i(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.util.cache.a aVar = (io.bidmachine.util.cache.a) this.b.d.getValue();
                if (aVar == null) {
                    px8 px8Var = Result.Companion;
                    objE = Result.m806constructorimpl(new Result.Failure(new IllegalStateException("`MediaFileCacheManager` not found, check initialization")));
                } else {
                    List list = this.c.a;
                    this.a = 1;
                    objE = aVar.e(list, this);
                    if (objE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                objE = ((Result) obj).getValue();
            }
            return Result.m805boximpl(objE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class j extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objB = this.b.b(null, null, this);
            return objB == m55.getCOROUTINE_SUSPENDED() ? objB : Result.m805boximpl(objB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class k extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ tc0 c;
        final /* synthetic */ BitmapFactory.Options d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(io.bidmachine.rendering.internal.repository.b bVar, tc0 tc0Var, BitmapFactory.Options options, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = tc0Var;
            this.d = options;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((k) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new k(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objD;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            io.bidmachine.rendering.internal.repository.b bVar = this.b;
            String str = this.c.a;
            BitmapFactory.Options options = this.d;
            bVar.getClass();
            str.getClass();
            options.getClass();
            byte[] bArrG = x20.g(2, str);
            Bitmap bitmapK = bArrG != null ? yzb.k(bArrG, options) : null;
            if (bitmapK != null) {
                objD = Result.m806constructorimpl(bitmapK);
            } else {
                px8 px8Var = Result.Companion;
                objD = qub.d(new Exception("Can't decode image from base64"));
            }
            return Result.m805boximpl(objD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class l extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objC = this.b.c(null, null, null, this);
            return objC == m55.getCOROUTINE_SUSPENDED() ? objC : Result.m805boximpl(objC);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class m extends SuspendLambda implements Function2 {
        Object a;
        Object b;
        int c;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b d;
        final /* synthetic */ wwa e;
        final /* synthetic */ Object f;
        final /* synthetic */ BitmapFactory.Options g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.repository.a$m$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0480a extends SuspendLambda implements Function2 {
            int a;
            final /* synthetic */ File b;
            final /* synthetic */ BitmapFactory.Options c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0480a(File file, BitmapFactory.Options options, Continuation continuation) {
                super(2, continuation);
                this.b = file;
                this.c = options;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((C0480a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C0480a(this.b, this.c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                File file = this.b;
                if (file != null) {
                    BitmapFactory.Options options = this.c;
                    options.getClass();
                    if (ofa.k(file) && file.length() > 0) {
                        try {
                            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath(), options);
                            bitmapDecodeFile.getClass();
                            return bitmapDecodeFile;
                        } catch (Throwable unused) {
                        }
                    }
                }
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(io.bidmachine.rendering.internal.repository.b bVar, wwa wwaVar, Object obj, BitmapFactory.Options options, Continuation continuation) {
            super(2, continuation);
            this.d = bVar;
            this.e = wwaVar;
            this.f = obj;
            this.g = options;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((m) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new m(this.d, this.e, this.f, this.g, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007f  */
        /* JADX WARN: Code duplicated, block: B:31:0x0085  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE;
            Object obj2;
            File file;
            Throwable thM809exceptionOrNullimpl;
            Object objH;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.rendering.internal.repository.b bVar = this.d;
                wwa wwaVar = this.e;
                this.c = 1;
                objE = bVar.e(wwaVar, this);
                if (objE != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                kotlin.b.b(obj);
                objE = ((Result) obj).getValue();
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file = (File) this.b;
                obj2 = this.a;
                kotlin.b.b(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            if (file != null || bitmap == null) {
                thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj2);
                if (thM809exceptionOrNullimpl == null) {
                    thM809exceptionOrNullimpl = io.bidmachine.rendering.internal.repository.b.a(this.d);
                }
                objH = y02.h(thM809exceptionOrNullimpl);
            } else {
                io.bidmachine.util.cache.a aVar = (io.bidmachine.util.cache.a) this.d.d.getValue();
                if (aVar != null) {
                    aVar.h(file, this.f);
                }
                objH = Result.m806constructorimpl(bitmap);
            }
            return Result.m805boximpl(objH);
            obj2 = objE;
            File file2 = (File) (Result.m812isFailureimpl(obj2) ? null : obj2);
            ns1 ns1VarA = this.d.c.a();
            C0480a c0480a = new C0480a(file2, this.g, null);
            this.a = obj2;
            this.b = file2;
            this.c = 2;
            Object objS = ki1.S(ns1VarA, c0480a, this);
            if (objS != coroutine_suspended) {
                file = file2;
                obj = objS;
                Bitmap bitmap2 = (Bitmap) obj;
                if (file != null) {
                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj2);
                    if (thM809exceptionOrNullimpl == null) {
                        thM809exceptionOrNullimpl = io.bidmachine.rendering.internal.repository.b.a(this.d);
                    }
                    objH = y02.h(thM809exceptionOrNullimpl);
                } else {
                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj2);
                    if (thM809exceptionOrNullimpl == null) {
                        thM809exceptionOrNullimpl = io.bidmachine.rendering.internal.repository.b.a(this.d);
                    }
                    objH = y02.h(thM809exceptionOrNullimpl);
                }
                return Result.m805boximpl(objH);
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class o extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objK = this.b.k(null, null, this);
            return objK == m55.getCOROUTINE_SUSPENDED() ? objK : Result.m805boximpl(objK);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class p extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ wwa c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(io.bidmachine.rendering.internal.repository.b bVar, wwa wwaVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = wwaVar;
            this.d = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((p) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new p(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE;
            Object objH;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.rendering.internal.repository.b bVar = this.b;
                wwa wwaVar = this.c;
                this.a = 1;
                objE = bVar.e(wwaVar, this);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                objE = ((Result) obj).getValue();
            }
            File file = (File) (Result.m812isFailureimpl(objE) ? null : objE);
            if (file != null) {
                io.bidmachine.util.cache.a aVar = (io.bidmachine.util.cache.a) this.b.d.getValue();
                if (aVar != null) {
                    aVar.h(file, this.d);
                }
                Uri uriFromFile = Uri.fromFile(file);
                uriFromFile.getClass();
                objH = Result.m806constructorimpl(uriFromFile);
            } else {
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objE);
                if (thM809exceptionOrNullimpl == null) {
                    thM809exceptionOrNullimpl = io.bidmachine.rendering.internal.repository.b.a(this.b);
                }
                objH = y02.h(thM809exceptionOrNullimpl);
            }
            return Result.m805boximpl(objH);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class q extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ bf6 c;
        final /* synthetic */ gu8 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(io.bidmachine.rendering.internal.repository.b bVar, bf6 bf6Var, gu8 gu8Var, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = bf6Var;
            this.d = gu8Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((q) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new q(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.rendering.internal.repository.b bVar = this.b;
                bf6 bf6Var = this.c;
                gu8 gu8Var = this.d;
                this.a = 1;
                Object objS = ki1.S(bVar.c.b(), new r(bf6Var, bVar, gu8Var, null), this);
                if (objS != m55.getCOROUTINE_SUSPENDED()) {
                    objS = Unit.a;
                }
                if (objS == coroutine_suspended) {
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
    final class r extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ bf6 b;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b c;
        final /* synthetic */ gu8 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(bf6 bf6Var, io.bidmachine.rendering.internal.repository.b bVar, gu8 gu8Var, Continuation continuation) {
            super(2, continuation);
            this.b = bf6Var;
            this.c = bVar;
            this.d = gu8Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((r) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new r(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
        
            if (io.bidmachine.rendering.internal.repository.b.g(r13, r1, r2, r12) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ca, code lost:
        
            if (io.bidmachine.rendering.internal.repository.b.f(r13, r1, r2, r12) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00cc, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.r.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class s extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        final /* synthetic */ bf6 c;
        final /* synthetic */ Object d;
        final /* synthetic */ gu8 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(io.bidmachine.rendering.internal.repository.b bVar, bf6 bf6Var, Object obj, gu8 gu8Var, Continuation continuation) {
            super(2, continuation);
            this.b = bVar;
            this.c = bf6Var;
            this.d = obj;
            this.e = gu8Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((s) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new s(this.b, this.c, this.d, this.e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
        
            if (io.bidmachine.rendering.internal.repository.b.g(r1, r5, r2, r7) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
        
            if (io.bidmachine.rendering.internal.repository.b.f(r1, r5, r2, r7) == r0) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r7.a
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L27
                if (r1 == r5) goto L1d
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                goto L19
            L13:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r7)
                return r2
            L19:
                kotlin.b.b(r8)
                goto L6c
            L1d:
                kotlin.b.b(r8)
                kotlin.Result r8 = (kotlin.Result) r8
                java.lang.Object r8 = r8.getValue()
                goto L39
            L27:
                kotlin.b.b(r8)
                io.bidmachine.rendering.internal.repository.b r8 = r7.b
                bf6 r1 = r7.c
                java.lang.Object r6 = r7.d
                r7.a = r5
                java.lang.Object r8 = r8.n(r1, r6, r7)
                if (r8 != r0) goto L39
                goto L6b
            L39:
                boolean r1 = kotlin.Result.m812isFailureimpl(r8)
                if (r1 == 0) goto L40
                goto L41
            L40:
                r2 = r8
            L41:
                android.net.Uri r2 = (android.net.Uri) r2
                io.bidmachine.rendering.internal.repository.b r1 = r7.b
                gu8 r5 = r7.e
                if (r2 == 0) goto L52
                r7.a = r4
                java.lang.Object r7 = io.bidmachine.rendering.internal.repository.b.g(r1, r5, r2, r7)
                if (r7 != r0) goto L6c
                goto L6b
            L52:
                eb3 r2 = new eb3
                java.lang.Throwable r8 = kotlin.Result.m809exceptionOrNullimpl(r8)
                if (r8 != 0) goto L60
                io.bidmachine.rendering.internal.repository.b r8 = r7.b
                java.lang.Exception r8 = io.bidmachine.rendering.internal.repository.b.a(r8)
            L60:
                r2.<init>(r8)
                r7.a = r3
                java.lang.Object r7 = io.bidmachine.rendering.internal.repository.b.f(r1, r5, r2, r7)
                if (r7 != r0) goto L6c
            L6b:
                return r0
            L6c:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.repository.a.s.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class t extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objN = this.b.n(null, null, this);
            return objN == m55.getCOROUTINE_SUSPENDED() ? objN : Result.m805boximpl(objN);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class u extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ bf6 b;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b c;
        final /* synthetic */ Object d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(bf6 bf6Var, io.bidmachine.rendering.internal.repository.b bVar, Object obj, Continuation continuation) {
            super(2, continuation);
            this.b = bf6Var;
            this.c = bVar;
            this.d = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((u) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new u(this.b, this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                bf6 bf6Var = this.b;
                if (bf6Var instanceof wwa) {
                    Object obj2 = this.d;
                    this.a = 1;
                    objD = this.c.d((wwa) bf6Var, obj2, this);
                    if (objD == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    px8 px8Var = Result.Companion;
                    objD = qub.d(new Exception("Unsupported media source type: " + this.b));
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                objD = ((Result) obj).getValue();
            }
            return Result.m805boximpl(objD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class v extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objH = this.b.h(null, null, this);
            return objH == m55.getCOROUTINE_SUSPENDED() ? objH : Result.m805boximpl(objH);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class w extends SuspendLambda implements Function2 {
        Object a;
        int b;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b c;
        final /* synthetic */ List d;
        final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(io.bidmachine.rendering.internal.repository.b bVar, List list, Object obj, Continuation continuation) {
            super(2, continuation);
            this.c = bVar;
            this.d = list;
            this.e = obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((w) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new w(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            io.bidmachine.util.cache.a aVar;
            Object value;
            Object objH;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.b;
            Uri uri = null;
            if (i2 == 0) {
                kotlin.b.b(obj);
                io.bidmachine.util.cache.a aVar2 = (io.bidmachine.util.cache.a) this.c.d.getValue();
                if (aVar2 == null) {
                    px8 px8Var = Result.Companion;
                    return Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(new Exception("`MediaFileCacheManager` not found, check initialization"))));
                }
                List list = this.d;
                this.a = aVar2;
                this.b = 1;
                Object objE = aVar2.e(list, this);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
                value = objE;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar = (io.bidmachine.util.cache.a) this.a;
                kotlin.b.b(obj);
                value = ((Result) obj).getValue();
            }
            File file = (File) (Result.m812isFailureimpl(value) ? null : value);
            if (file != null) {
                try {
                    Uri uriFromFile = Uri.fromFile(file);
                    uriFromFile.getClass();
                    uri = uriFromFile;
                } catch (Throwable unused) {
                }
            }
            if (uri != null) {
                aVar.h(file, this.e);
                objH = Result.m806constructorimpl(uri);
            } else {
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                if (thM809exceptionOrNullimpl == null) {
                    thM809exceptionOrNullimpl = io.bidmachine.rendering.internal.repository.b.a(this.c);
                }
                objH = y02.h(thM809exceptionOrNullimpl);
            }
            return Result.m805boximpl(objH);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class x extends ContinuationImpl {
        /* synthetic */ Object a;
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(io.bidmachine.rendering.internal.repository.b bVar, Continuation continuation) {
            super(continuation);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objD = this.b.d(null, null, this);
            return objD == m55.getCOROUTINE_SUSPENDED() ? objD : Result.m805boximpl(objD);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class y extends Lambda implements Function0 {
        final /* synthetic */ io.bidmachine.rendering.internal.repository.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(io.bidmachine.rendering.internal.repository.b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.util.cache.a invoke() {
            return (io.bidmachine.util.cache.a) this.a.a.invoke();
        }
    }

    public a(gu8 gu8Var, ws1 ws1Var, io.bidmachine.rendering.internal.d dVar) {
        gu8Var.getClass();
        ws1Var.getClass();
        dVar.getClass();
        this.a = gu8Var;
        this.b = ws1Var;
        this.c = dVar;
    }

    public final void a(eb3 eb3Var) {
        ki1.C(this.b, (ns1) this.c.e.getValue(), null, new C0479a(eb3Var, null), 2);
    }

    public final void b(Object obj) {
        if (obj == null) {
            a(((gyb) this).d);
            return;
        }
        ki1.C(this.b, (ns1) this.c.e.getValue(), null, new b(obj, null), 2);
    }
}
