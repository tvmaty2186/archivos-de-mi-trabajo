package io.bidmachine.analytics.internal.u;

import android.content.Context;
import defpackage.c33;
import defpackage.d33;
import defpackage.j2b;
import defpackage.l57;
import defpackage.m55;
import defpackage.qh1;
import defpackage.rv;
import defpackage.zg0;
import io.bidmachine.analytics.ReaderConfig;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f extends io.bidmachine.analytics.internal.r.a implements io.bidmachine.analytics.internal.p009h.a {
    public static final b n = new b(null);
    private final io.bidmachine.analytics.internal.p002a.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Function1 f3152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f3153i;
    private io.bidmachine.analytics.internal.u.b j;
    private e k;
    private boolean l;
    private final String m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function1 {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.u.b invoke(Context context) {
            return new io.bidmachine.analytics.internal.u.b(context);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends ContinuationImpl {
        Object a;
        /* synthetic */ Object b;
        int d;

        public c(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return f.this.a(null, this);
        }
    }

    public f(io.bidmachine.analytics.internal.p002a.a aVar, Function1 function1) {
        this.g = aVar;
        this.f3152h = function1;
        this.l = true;
        this.m = "apur";
    }

    private final g d() {
        return this.g.d().c();
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    /* JADX INFO: renamed from: a */
    public void b(io.bidmachine.analytics.internal.r.a.C0450a c0450a) {
        super.b(c0450a);
        Context context = this.f3153i;
        if (context == null) {
            zg0.p("Context is null");
            return;
        }
        if (c0450a.c().size() != 1) {
            throw new IllegalStateException(("Reader " + a() + " should contains only one rule, received " + c0450a.c().size()).toString());
        }
        ReaderConfig.Rule rule = (ReaderConfig.Rule) CollectionsKt.P(c0450a.c());
        if (!(rule instanceof ReaderConfig.Rule.PurRule)) {
            qh1.f("Reader ", a(), " accept only PurRule");
            return;
        }
        ReaderConfig.Rule.PurRule purRule = (ReaderConfig.Rule.PurRule) rule;
        List listSplit$default = StringsKt__StringsKt.split$default(io.bidmachine.analytics.internal.I.g.b(purRule.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_WX_PATH java.lang.String()), new String[]{"-"}, false, 0, 6, null);
        if (listSplit$default.size() != 2) {
            j2b.h("Path should contains min and max value");
            return;
        }
        io.bidmachine.analytics.internal.a.f.a aVar = io.bidmachine.analytics.internal.p002a.f.d;
        io.bidmachine.analytics.internal.p002a.f fVarA = aVar.a(StringsKt.x0((String) listSplit$default.get(0)).toString());
        if (fVarA == null) {
            j2b.h("Min version not found");
            return;
        }
        io.bidmachine.analytics.internal.p002a.f fVarA2 = aVar.a(StringsKt.x0((String) listSplit$default.get(1)).toString());
        if (fVarA2 == null) {
            j2b.h("Max version not found");
            return;
        }
        io.bidmachine.analytics.internal.u.b bVar = this.j;
        if (bVar == null) {
            bVar = (io.bidmachine.analytics.internal.u.b) this.f3152h.invoke(context);
        }
        this.j = bVar;
        io.bidmachine.analytics.internal.p002a.f fVarL = bVar.l();
        if (fVarL == null) {
            j2b.h("Version not found");
            return;
        }
        if (fVarL.compareTo(fVarA) < 0 || fVarL.compareTo(fVarA2) > 0) {
            qh1.f("Version ", fVarL, " not supported by config");
            return;
        }
        if (!bVar.u()) {
            j2b.h("No host found");
            return;
        }
        if (!bVar.t()) {
            j2b.h("No permission");
            return;
        }
        this.l = purRule.getShouldReport();
        e eVar = this.k;
        if (eVar != null) {
            Result.m805boximpl(eVar.b());
        }
        String query = purRule.getQuery();
        this.k = query != null ? e.c.a(query) : null;
    }

    @Override // io.bidmachine.analytics.internal.r.a
    public boolean c() {
        return this.l;
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    public void e(Context context) {
        super.e(context);
        io.bidmachine.analytics.internal.u.b bVar = this.j;
        if (bVar != null) {
            bVar.j();
        }
    }

    @Override // io.bidmachine.analytics.internal.r.a, io.bidmachine.analytics.internal.p009h.d
    public void f(Context context) {
        io.bidmachine.analytics.internal.u.b bVar = this.j;
        if (bVar != null) {
            bVar.i();
        }
        super.f(context);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public void d(Context context) {
        this.f3153i = context;
    }

    public /* synthetic */ f(io.bidmachine.analytics.internal.p002a.a aVar, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i2 & 2) != 0 ? a.a : function1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.bidmachine.analytics.internal.r.a
    public Object a(ReaderConfig.Rule rule, Continuation continuation) throws FileNotFoundException {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.d;
        if (i3 == 0) {
            kotlin.b.b(objA);
            io.bidmachine.analytics.internal.u.b bVar = this.j;
            if (bVar != null) {
                c33 c33Var = d33.b;
                long jF = d33.f(rv.p0(10, DurationUnit.SECONDS));
                cVar.a = this;
                cVar.d = 1;
                objA = bVar.a(jF, cVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zg0.p("Not configured");
                return null;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (f) cVar.a;
            kotlin.b.b(objA);
        }
        io.bidmachine.analytics.internal.u.a aVar = (io.bidmachine.analytics.internal.u.a) objA;
        this.d().a(aVar);
        e eVar = this.k;
        if (aVar != null && eVar != null) {
            eVar.a();
            eVar.a(io.bidmachine.analytics.internal.v.b.a.a(aVar));
        }
        if (aVar != null) {
            if (!aVar.f()) {
                return aVar.b();
            }
            l57.r("Data is empty");
            return null;
        }
        l57.r("Data not received yet");
        return null;
    }

    @Override // io.bidmachine.analytics.internal.p009h.d
    public String a() {
        return this.m;
    }

    @Override // io.bidmachine.analytics.internal.p009h.a
    public Object a(String str) {
        e eVar;
        if (!Intrinsics.b(str, "iap") || (eVar = this.k) == null) {
            return null;
        }
        Object objC = eVar.c();
        return (Boolean) (Result.m812isFailureimpl(objC) ? null : objC);
    }
}
