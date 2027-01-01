package io.bidmachine.analytics.internal.n;

import android.content.Context;
import android.os.Bundle;
import defpackage.abc;
import defpackage.c33;
import defpackage.d33;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.px8;
import defpackage.rv;
import defpackage.w5a;
import defpackage.ws1;
import defpackage.x20;
import defpackage.y02;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends io.bidmachine.analytics.internal.m.a {
    public static final i q = new i(null);
    private static final Lazy r = kotlin.a.b(d.a);
    private static final Lazy s = kotlin.a.b(c.a);
    private static final Lazy t = kotlin.a.b(b.a);
    private static final Lazy u = kotlin.a.b(C0434a.a);
    private static final Lazy v = kotlin.a.b(h.a);
    private static final Lazy w = kotlin.a.b(f.a);
    private static final Lazy x = kotlin.a.b(g.a);
    private static final Lazy y = kotlin.a.b(e.a);
    private final io.bidmachine.analytics.internal.p002a.a k;
    private final j l;
    private final String m;
    private final Lazy n;
    private List o;
    private volatile Bundle p;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0434a extends Lambda implements Function0 {
        public static final C0434a a = new C0434a();

        public C0434a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YW5kcm9pZC5vcy5CdW5kbGU=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLnNhZmVkay5hbmRyb2lkLnV0aWxzLlBlcnNpc3RlbnRDb25jdXJyZW50SGFzaE1hcA==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y29tLnNhZmVkay5hbmRyb2lkLmFuYWx5dGljcy5TdGF0c0NvbGxlY3Rvcg==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j invoke() {
            i iVar = a.q;
            return new j(iVar.c(), iVar.b());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends Lambda implements Function0 {
        public static final e a = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YWRfZm9ybWF0X3R5cGU=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function0 {
        public static final f a = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("Y2xpY2tfdXJs");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function0 {
        public static final g a = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("ZXZlbnRfaWQ=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class h extends Lambda implements Function0 {
        public static final h a = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("aXNfY2xpY2tlZA==");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class j {
        private final String a;
        private final String b;

        public j(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public final String a() {
            return this.b;
        }

        public final String b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class k extends SuspendLambda implements Function2 {
        int a;

        public k(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((k) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new k(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long jP0;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 != 0 && i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            do {
                Object objM = a.this.m();
                if (Result.m813isSuccessimpl(objM)) {
                    c33 c33Var = d33.b;
                    jP0 = rv.p0(2, DurationUnit.SECONDS);
                } else {
                    if (Result.m809exceptionOrNullimpl(objM) instanceof IllegalStateException) {
                        return Unit.a;
                    }
                    c33 c33Var2 = d33.b;
                    jP0 = rv.p0(30, DurationUnit.SECONDS);
                }
                this.a = 1;
            } while (l8c.f(jP0, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class l extends Lambda implements Function0 {
        final /* synthetic */ io.bidmachine.analytics.internal.I.f a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(io.bidmachine.analytics.internal.I.f fVar) {
            super(0);
            this.a = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ws1 invoke() {
            return abc.b(kotlin.coroutines.f.plus(rv.b(), this.a.b()));
        }
    }

    public a(io.bidmachine.analytics.internal.p002a.a aVar, j jVar, io.bidmachine.analytics.internal.I.f fVar) {
        super(aVar);
        this.k = aVar;
        this.l = jVar;
        this.m = "bic";
        this.n = kotlin.a.b(new l(fVar));
        this.o = EmptyList.INSTANCE;
    }

    private final void a(Bundle bundle) {
        i iVar = q;
        String str = bundle.getString(iVar.g(), "") + '-' + bundle.getBoolean(iVar.h(), false);
        if (this.o.contains(str)) {
            return;
        }
        this.p = bundle;
        ArrayList arrayListR0 = CollectionsKt.r0(this.o);
        arrayListR0.add(str);
        if (arrayListR0.size() > 30 && !arrayListR0.isEmpty()) {
            arrayListR0.remove(0);
        }
        this.o = CollectionsKt.q0(arrayListR0);
        a(io.bidmachine.analytics.internal.I.g.a(bundle));
    }

    private final Object d(Object obj) {
        Field field;
        try {
            px8 px8Var = Result.Companion;
            Class<?> cls = Class.forName(this.l.a());
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            int length = declaredFields.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i2];
                if (!Modifier.isStatic(field.getModifiers()) && cls.isAssignableFrom(field.getType())) {
                    break;
                }
                i2++;
            }
            if (field == null) {
                return Result.m806constructorimpl(null);
            }
            field.setAccessible(true);
            px8 px8Var2 = Result.Companion;
            return Result.m806constructorimpl(field.get(obj));
        } catch (Throwable th) {
            px8 px8Var3 = Result.Companion;
            return y02.h(th);
        }
    }

    private final Object l() {
        try {
            px8 px8Var = Result.Companion;
            Class<?> cls = Class.forName(this.l.b());
            for (Field field : cls.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == cls) {
                    field.setAccessible(true);
                    px8 px8Var2 = Result.Companion;
                    return Result.m806constructorimpl(field.get(null));
                }
            }
            return Result.m806constructorimpl(null);
        } catch (Throwable th) {
            px8 px8Var3 = Result.Companion;
            return y02.h(th);
        }
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public io.bidmachine.analytics.internal.m.a.b b(Map map) {
        String string;
        Boolean boolQ;
        i iVar = q;
        Object obj = map.get(iVar.g());
        if (obj == null || (string = obj.toString()) == null) {
            string = UUID.randomUUID().toString();
        }
        ((w5a) this.k.e()).getClass();
        String str = string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj2 = map.get(iVar.f());
        String string2 = obj2 != null ? obj2.toString() : null;
        Object obj3 = map.get(iVar.h());
        return new io.bidmachine.analytics.internal.m.a.b(str, jCurrentTimeMillis, 0, null, null, null, string2, (obj3 == null || (boolQ = x20.Q(obj3)) == null) ? false : boolQ.booleanValue(), 60, null);
    }

    @Override // io.bidmachine.analytics.internal.m.a
    public io.bidmachine.analytics.internal.p008g.a c(Map map) {
        String string;
        String upperCase;
        Object obj = map.get(q.e());
        if (obj != null && (string = obj.toString()) != null && (upperCase = string.toUpperCase(Locale.US)) != null) {
            io.bidmachine.analytics.internal.p.a.K k2 = io.bidmachine.analytics.internal.p.a.p;
            if (upperCase.equals(k2.a()) ? true : upperCase.equals(k2.e()) ? true : upperCase.equals(k2.d())) {
                return io.bidmachine.analytics.internal.p008g.a.BANNER;
            }
            if (upperCase.equals(k2.b()) ? true : upperCase.equals(k2.c())) {
                return io.bidmachine.analytics.internal.p008g.a.INTERSTITIAL;
            }
            if (upperCase.equals(k2.g()) ? true : upperCase.equals(k2.h()) ? true : upperCase.equals(k2.i())) {
                return io.bidmachine.analytics.internal.p008g.a.REWARDED;
            }
            if (upperCase.equals(k2.f())) {
                return io.bidmachine.analytics.internal.p008g.a.NATIVE;
            }
        }
        return null;
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void e(Context context) {
        kotlinx.coroutines.c.d(k().getB());
    }

    @Override // io.bidmachine.analytics.internal.m.a, io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        super.f(context);
        ki1.C(k(), null, null, new k(null), 3);
    }

    public final ws1 k() {
        return (ws1) this.n.getValue();
    }

    public final Object m() {
        try {
            px8 px8Var = Result.Companion;
            Object objL = l();
            Object obj = Result.m812isFailureimpl(objL) ? null : objL;
            if (obj == null) {
                if (Result.m812isFailureimpl(objL)) {
                    a(io.bidmachine.analytics.internal.g.h.a.MONITOR_INVALID, "Collector not found");
                    return Result.m806constructorimpl(new Result.Failure(new IllegalStateException()));
                }
                a(io.bidmachine.analytics.internal.g.h.a.MONITOR_NO_CONTENT, "Collector disabled");
                return Result.m806constructorimpl(new Result.Failure(new RuntimeException()));
            }
            Object objD = d(obj);
            Object obj2 = Result.m812isFailureimpl(objD) ? null : objD;
            if (obj2 == null) {
                if (!Result.m812isFailureimpl(objD)) {
                    return Result.m806constructorimpl(Unit.a);
                }
                a(io.bidmachine.analytics.internal.g.h.a.MONITOR_INVALID, "List not found");
                return Result.m806constructorimpl(new Result.Failure(new IllegalStateException()));
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj2;
            Iterator it = CollectionsKt.t0(concurrentHashMap.keySet()).iterator();
            while (it.hasNext()) {
                Object obj3 = concurrentHashMap.get(it.next());
                if (obj3 != null) {
                    Object objC = c(obj3);
                    if (Result.m812isFailureimpl(objC)) {
                        objC = null;
                    }
                    Bundle bundle = (Bundle) objC;
                    if (bundle != null) {
                        a(bundle);
                    }
                }
            }
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class i {
        public /* synthetic */ i(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return (String) a.u.getValue();
        }

        public final String b() {
            return (String) a.t.getValue();
        }

        public final String c() {
            return (String) a.s.getValue();
        }

        public final j d() {
            return (j) a.r.getValue();
        }

        public final String e() {
            return (String) a.y.getValue();
        }

        public final String f() {
            return (String) a.w.getValue();
        }

        public final String g() {
            return (String) a.x.getValue();
        }

        public final String h() {
            return (String) a.v.getValue();
        }

        private i() {
        }
    }

    public /* synthetic */ a(io.bidmachine.analytics.internal.p002a.a aVar, j jVar, io.bidmachine.analytics.internal.I.f fVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i2 & 2) != 0 ? q.d() : jVar, (i2 & 4) != 0 ? io.bidmachine.analytics.internal.I.f.g.a() : fVar);
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(io.bidmachine.analytics.internal.i.a.b bVar) throws ClassNotFoundException {
        super.b(bVar);
        Class.forName(this.l.b());
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.m;
    }

    private final void a(io.bidmachine.analytics.internal.g.h.a aVar, String str) {
        this.p = null;
        a(new io.bidmachine.analytics.internal.p008g.h("bic", aVar, str));
    }

    public final Object c(Object obj) {
        Method method;
        try {
            px8 px8Var = Result.Companion;
            Class<?> cls = obj.getClass();
            Class<?> cls2 = Class.forName(q.a());
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i2];
                if (method.getParameterTypes().length == 0 && cls2.isAssignableFrom(method.getReturnType())) {
                    break;
                }
                i2++;
            }
            if (method == null) {
                for (Method method2 : cls.getMethods()) {
                    if (method2.getParameterTypes().length == 0 && cls2.isAssignableFrom(method2.getReturnType())) {
                        method = method2;
                        break;
                    }
                }
            }
            if (method == null) {
                return Result.m806constructorimpl(null);
            }
            method.setAccessible(true);
            Object objInvoke = method.invoke(obj, null);
            px8 px8Var2 = Result.Companion;
            return Result.m806constructorimpl((Bundle) objInvoke);
        } catch (Throwable th) {
            px8 px8Var3 = Result.Companion;
            return y02.h(th);
        }
    }
}
