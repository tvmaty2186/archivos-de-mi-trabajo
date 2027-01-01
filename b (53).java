package io.bidmachine.rendering.internal.detector.engagedclick;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.View;
import android.webkit.WebView;
import defpackage.abc;
import defpackage.b46;
import defpackage.c33;
import defpackage.cd1;
import defpackage.d33;
import defpackage.ew1;
import defpackage.f93;
import defpackage.g93;
import defpackage.hd1;
import defpackage.j2a;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mq5;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qib;
import defpackage.rv;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yt9;
import io.bidmachine.EngagedClickTrackingObjectImpl;
import io.bidmachine.rendering.model.engagedclick.CreativeProfile;
import io.bidmachine.rendering.model.engagedclick.EngagedClickAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public static final List o = cd1.i(CreativeProfile.PLAYABLE, CreativeProfile.LIKELY_PLAYABLE, CreativeProfile.INTERACTIVE_HTML);
    public final f93 a;
    public final a b;
    public final long c;
    public final ArrayList d;
    public final uq1 e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ew1 f3250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference f3251i;
    public double j;
    public double k;
    public yt9 l;
    public yt9 m;
    public boolean n;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.engagedclick.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0470b extends SuspendLambda implements Function2 {
        Object a;
        Object b;
        Object c;
        int d;
        int e;
        int f;
        private /* synthetic */ Object g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f3252h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ b f3253i;
        final /* synthetic */ View j;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.detector.engagedclick.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class a extends SuspendLambda implements Function2 {
            Object a;
            int b;
            final /* synthetic */ b c;
            final /* synthetic */ View d;
            final /* synthetic */ Bitmap e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, View view, Bitmap bitmap, Continuation continuation) {
                super(2, continuation);
                this.c = bVar;
                this.d = view;
                this.e = bitmap;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new a(this.c, this.d, this.e, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0051  */
            /* JADX WARN: Code duplicated, block: B:23:0x0062  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Bitmap bitmap;
                b bVar;
                b bVar2;
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.b;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    c33 c33Var = d33.b;
                    long jQ0 = rv.q0(50L, DurationUnit.MILLISECONDS);
                    this.b = 1;
                    if (l8c.f(jQ0, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    kotlin.b.b(obj);
                } else {
                    if (i2 == 2) {
                        kotlin.b.b(obj);
                        bitmap = (Bitmap) obj;
                        if (bitmap != null) {
                            bVar = this.c;
                            Bitmap bitmap2 = this.e;
                            io.bidmachine.rendering.internal.detector.engagedclick.a aVar = bVar.b;
                            this.a = bVar;
                            this.b = 3;
                            obj = aVar.a(bitmap2, bitmap, this);
                            if (obj != coroutine_suspended) {
                                bVar2 = bVar;
                            }
                            return coroutine_suspended;
                        }
                        return Unit.a;
                    }
                    if (i2 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bVar2 = (b) this.a;
                    kotlin.b.b(obj);
                }
                bVar2.k = ((Number) obj).doubleValue();
                return Unit.a;
                io.bidmachine.rendering.internal.detector.engagedclick.a aVar2 = this.c.b;
                View view = this.d;
                this.b = 2;
                obj = aVar2.b(view, this);
                if (obj != coroutine_suspended) {
                    bitmap = (Bitmap) obj;
                    if (bitmap != null) {
                        bVar = this.c;
                        Bitmap bitmap3 = this.e;
                        io.bidmachine.rendering.internal.detector.engagedclick.a aVar3 = bVar.b;
                        this.a = bVar;
                        this.b = 3;
                        obj = aVar3.a(bitmap3, bitmap, this);
                        if (obj != coroutine_suspended) {
                            bVar2 = bVar;
                            bVar2.k = ((Number) obj).doubleValue();
                        }
                    }
                    return Unit.a;
                }
                return coroutine_suspended;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0470b(long j, b bVar, View view, Continuation continuation) {
            super(2, continuation);
            this.f3252h = j;
            this.f3253i = bVar;
            this.j = view;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((C0470b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C0470b c0470b = new C0470b(this.f3252h, this.f3253i, this.j, continuation);
            c0470b.g = obj;
            return c0470b;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0053 A[PHI: r2 r3 r6 r9 r11 r12 r13
          0x0053: PHI (r2v7 int) = (r2v8 int), (r2v18 int) binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
          0x0053: PHI (r3v1 int) = (r3v2 int), (r3v0 int) binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
          0x0053: PHI (r6v6 int) = (r6v7 int), (r6v13 int) binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
          0x0053: PHI (r9v1 java.lang.Object) = (r9v5 java.lang.Object), (r9v13 java.lang.Object) binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
          0x0053: PHI (r11v9 android.view.View) = (r11v12 android.view.View), (r11v19 android.view.View) binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
          0x0053: PHI (r12v5 io.bidmachine.rendering.internal.detector.engagedclick.b) = 
          (r12v7 io.bidmachine.rendering.internal.detector.engagedclick.b)
          (r12v15 io.bidmachine.rendering.internal.detector.engagedclick.b)
         binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
          0x0053: PHI (r13v4 kotlin.jvm.internal.Ref$ObjectRef) = (r13v6 kotlin.jvm.internal.Ref$ObjectRef), (r13v14 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:33:0x010c, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:29:0x00db  */
        /* JADX WARN: Code duplicated, block: B:32:0x00fa A[PHI: r2 r3 r4 r6 r11 r12 r13
          0x00fa: PHI (r2v8 int) = (r2v9 int), (r2v17 int) binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r3v2 int) = (r3v3 int), (r3v0 int) binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r4v1 int) = (r4v2 int), (r4v0 int) binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r6v7 int) = (r6v8 int), (r6v12 int) binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r11v12 android.view.View) = (r11v13 android.view.View), (r11v17 android.view.View) binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r12v7 io.bidmachine.rendering.internal.detector.engagedclick.b) = 
          (r12v8 io.bidmachine.rendering.internal.detector.engagedclick.b)
          (r12v13 io.bidmachine.rendering.internal.detector.engagedclick.b)
         binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]
          0x00fa: PHI (r13v6 kotlin.jvm.internal.Ref$ObjectRef) = (r13v7 kotlin.jvm.internal.Ref$ObjectRef), (r13v12 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:30:0x00f7, B:14:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x0114 A[PHI: r2 r6 r12 r13 r14
          0x0114: PHI (r2v10 int) = (r2v7 int), (r2v12 int) binds: [B:36:0x0112, B:60:0x0199] A[DONT_GENERATE, DONT_INLINE]
          0x0114: PHI (r6v9 int) = (r6v6 int), (r6v10 int) binds: [B:36:0x0112, B:60:0x0199] A[DONT_GENERATE, DONT_INLINE]
          0x0114: PHI (r12v9 android.view.View) = (r12v6 android.view.View), (r12v11 android.view.View) binds: [B:36:0x0112, B:60:0x0199] A[DONT_GENERATE, DONT_INLINE]
          0x0114: PHI (r13v8 io.bidmachine.rendering.internal.detector.engagedclick.b) = 
          (r13v5 io.bidmachine.rendering.internal.detector.engagedclick.b)
          (r13v10 io.bidmachine.rendering.internal.detector.engagedclick.b)
         binds: [B:36:0x0112, B:60:0x0199] A[DONT_GENERATE, DONT_INLINE]
          0x0114: PHI (r14v3 kotlin.jvm.internal.Ref$ObjectRef) = (r14v0 kotlin.jvm.internal.Ref$ObjectRef), (r14v4 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:36:0x0112, B:60:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v3, types: [T, android.graphics.Bitmap] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0112 -> B:37:0x0114). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0132 -> B:41:0x0135). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 424
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.detector.engagedclick.b.C0470b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends ContinuationImpl {
        Object a;
        Object b;
        Object c;
        Object d;
        Object e;
        Object f;
        long g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f3254h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f3255i;
        int j;
        int k;
        /* synthetic */ Object l;
        int n;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return b.b(b.this, null, null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ EngagedClickAction c;
        final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EngagedClickAction engagedClickAction, long j, Continuation continuation) {
            super(2, continuation);
            this.c = engagedClickAction;
            this.d = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new e(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                c33 c33Var = d33.b;
                long jQ0 = rv.q0(b.this.c, DurationUnit.MILLISECONDS);
                this.a = 1;
                if (l8c.f(jQ0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            b bVar = b.this;
            EngagedClickAction engagedClickAction = this.c;
            ew1 ew1Var = bVar.f3250h;
            bVar.c(new g93(engagedClickAction, ew1Var.a, ew1Var.b, null, null, SystemClock.elapsedRealtime() - this.d));
            mq5.b("EngagedClick", "endInteractionWindow: " + this.c.getValue(), false, new Object[0]);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends SuspendLambda implements Function2 {
        int a;
        final /* synthetic */ WebView c;
        final /* synthetic */ qib d;
        final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(WebView webView, qib qibVar, long j, Continuation continuation) {
            super(2, continuation);
            this.c = webView;
            this.d = qibVar;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return b.this.new f(this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                b bVar = b.this;
                WebView webView = this.c;
                qib qibVar = this.d;
                long j = this.e;
                this.a = 1;
                if (b.b(bVar, webView, qibVar, j, this) == coroutine_suspended) {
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

    public b(f93 f93Var) {
        f93Var.getClass();
        a aVar = new a(f93Var);
        this.a = f93Var;
        this.b = aVar;
        long j = f93Var.a;
        Long lValueOf = j <= 0 ? null : Long.valueOf(j);
        this.c = lValueOf != null ? lValueOf.longValue() : 2500L;
        this.d = new ArrayList();
        j2a j2aVarB = rv.b();
        pa2 pa2Var = ow2.a;
        this.e = abc.b(kotlin.coroutines.f.plus(j2aVarB, b46.a.e));
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.f3250h = f93Var.c;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007b A[PHI: r0 r1 r2 r3 r4 r5 r6 r7 r9 r11 r12 r13 r14
      0x007b: PHI (r0v26 int) = (r0v21 int), (r0v29 int) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r1v10 int) = (r1v9 int), (r1v11 int) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r2v24 java.lang.Object) = (r2v1 java.lang.Object), (r2v28 java.lang.Object) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r3v8 io.bidmachine.rendering.internal.detector.engagedclick.b$c) = 
      (r3v2 io.bidmachine.rendering.internal.detector.engagedclick.b$c)
      (r3v9 io.bidmachine.rendering.internal.detector.engagedclick.b$c)
     binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r4v8 java.lang.Object) = (r4v0 java.lang.Object), (r4v10 java.lang.Object) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r5v24 kotlin.jvm.internal.Ref$ObjectRef) = (r5v22 kotlin.jvm.internal.Ref$ObjectRef), (r5v27 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r7v22 double) = (r7v19 double), (r7v24 double) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r9v20 long) = (r9v18 long), (r9v22 long) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r11v25 kotlin.jvm.internal.Ref$DoubleRef) = (r11v20 kotlin.jvm.internal.Ref$DoubleRef), (r11v26 kotlin.jvm.internal.Ref$DoubleRef) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r12v9 qib) = (r12v8 qib), (r12v11 qib) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r13v14 android.view.View) = (r13v13 android.view.View), (r13v15 android.view.View) binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r14v7 io.bidmachine.rendering.internal.detector.engagedclick.b) = 
      (r14v6 io.bidmachine.rendering.internal.detector.engagedclick.b)
      (r14v9 io.bidmachine.rendering.internal.detector.engagedclick.b)
     binds: [B:13:0x005c, B:62:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x020b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0239  */
    /* JADX WARN: Code duplicated, block: B:66:0x025f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16, types: [io.bidmachine.rendering.internal.detector.engagedclick.a] */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r5v31, types: [T] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x025f -> B:67:0x0262). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0298 -> B:72:0x029a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(io.bidmachine.rendering.internal.detector.engagedclick.b r27, android.view.View r28, defpackage.qib r29, long r30, kotlin.coroutines.jvm.internal.ContinuationImpl r32) {
        /*
            Method dump skipped, instruction units count: 838
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.detector.engagedclick.b.b(io.bidmachine.rendering.internal.detector.engagedclick.b, android.view.View, qib, long, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final yt9 a(WebView webView, long j) {
        return ki1.C(this.e, null, null, new C0470b(j, this, webView, null), 3);
    }

    public final void c(g93 g93Var) {
        mq5.b("EngagedClick", "reportEngagedClick: " + g93Var, false, new Object[0]);
        EngagedClickTrackingObjectImpl engagedClickTrackingObjectImpl = this.a.d;
        if (engagedClickTrackingObjectImpl != null) {
            engagedClickTrackingObjectImpl.reportEngagedClick(g93Var);
        }
    }

    public final void d(EngagedClickAction engagedClickAction) {
        engagedClickAction.getClass();
        mq5.b("EngagedClick", "scheduleSemanticReport: " + engagedClickAction.getValue(), false, new Object[0]);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        d dVar = new PropertyReference1Impl() { // from class: io.bidmachine.rendering.internal.detector.engagedclick.b.d
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((xh5) obj).g0());
            }
        };
        ArrayList arrayList = this.d;
        hd1.w(dVar, arrayList);
        arrayList.add(ki1.C(this.e, null, null, new e(engagedClickAction, jElapsedRealtime, null), 3));
    }

    public final void e() {
        qib qibVar = this.a.b;
        if (qibVar == null) {
            return;
        }
        mq5.b("EngagedClick", "Creative clicked", false, new Object[0]);
        if (o.contains(this.f3250h.a)) {
            if (this.n) {
                mq5.b("EngagedClick", "Visual path already reported in this phase, input ignored", false, new Object[0]);
                return;
            }
            yt9 yt9Var = this.m;
            if (yt9Var == null || !yt9Var.isActive()) {
                WeakReference weakReference = this.f3251i;
                WebView webView = weakReference != null ? (WebView) weakReference.get() : null;
                if (webView == null) {
                    return;
                }
                this.m = ki1.C(this.e, null, null, new f(webView, qibVar, SystemClock.elapsedRealtime(), null), 3);
            }
        }
    }
}
