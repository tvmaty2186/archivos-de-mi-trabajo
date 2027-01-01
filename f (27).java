package io.bidmachine.analytics.internal.H;

import android.database.sqlite.SQLiteDatabase;
import defpackage.dd1;
import defpackage.px8;
import defpackage.y02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f implements e {
    private final SQLiteDatabase a;
    private final Lazy b = kotlin.a.b(new a());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.F.c invoke() {
            return new io.bidmachine.analytics.internal.F.c(f.this.a);
        }
    }

    public f(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(List list, List list2) {
        a().b(list);
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.g.e.a) it.next()).toString());
        }
        cVarA.c(arrayList);
        px8 px8Var = Result.Companion;
        return Result.m806constructorimpl(Unit.a);
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object b(List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.p008g.e) it.next()));
        }
        return cVarA.a(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object c(List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.p008g.e) it.next()));
        }
        return cVarA.d(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object b(io.bidmachine.analytics.internal.p008g.e eVar) {
        return a().c(io.bidmachine.analytics.internal.G.f.a(eVar));
    }

    public final Object b() {
        return a().b();
    }

    private final io.bidmachine.analytics.internal.F.c a() {
        return (io.bidmachine.analytics.internal.F.c) this.b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(io.bidmachine.analytics.internal.p008g.e eVar) {
        return a().a(io.bidmachine.analytics.internal.G.f.a(eVar));
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(String str, io.bidmachine.analytics.internal.g.e.a aVar) {
        Object objA = a().a(str, io.bidmachine.analytics.internal.G.f.a(aVar).toString());
        try {
            px8 px8Var = Result.Companion;
            kotlin.b.b(objA);
            io.bidmachine.analytics.internal.G.e eVar = (io.bidmachine.analytics.internal.G.e) objA;
            return Result.m806constructorimpl(eVar != null ? io.bidmachine.analytics.internal.G.f.a(eVar) : null);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(String str) {
        return a(a().a(str));
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.p008g.e) it.next()));
        }
        return cVarA.e(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(String str, List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.g.e.a) it.next()).toString());
        }
        return cVarA.a(str, arrayList);
    }

    private final Object a(Object obj) {
        try {
            px8 px8Var = Result.Companion;
            kotlin.b.b(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(dd1.o(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.G.e) it.next()));
            }
            return Result.m806constructorimpl(arrayList);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }
}
