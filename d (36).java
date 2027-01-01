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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d implements c {
    private final SQLiteDatabase a;
    private final Lazy b = kotlin.a.b(new a());

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.F.b invoke() {
            return new io.bidmachine.analytics.internal.F.b(d.this.a);
        }
    }

    public d(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    private final Object a(Object obj) {
        try {
            px8 px8Var = Result.Companion;
            kotlin.b.b(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(dd1.o(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(io.bidmachine.analytics.internal.G.d.a((io.bidmachine.analytics.internal.G.c) it.next()));
            }
            return Result.m806constructorimpl(arrayList);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object b(List list) {
        io.bidmachine.analytics.internal.F.b bVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.d.a((io.bidmachine.analytics.internal.p008g.d) it.next()));
        }
        return bVarA.a(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object c(List list) {
        io.bidmachine.analytics.internal.F.b bVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.d.a((io.bidmachine.analytics.internal.p008g.d) it.next()));
        }
        return bVarA.b(arrayList);
    }

    public final Object b() {
        return a().a();
    }

    private final io.bidmachine.analytics.internal.F.b a() {
        return (io.bidmachine.analytics.internal.F.b) this.b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object a(io.bidmachine.analytics.internal.p008g.d dVar) {
        return a().a(io.bidmachine.analytics.internal.G.d.a(dVar));
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object a(String str, String str2) {
        return a(a().a(str, str2));
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object a(String str, String str2, int i2) {
        return a(a().a(str, str2, Integer.valueOf(i2)));
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object a(List list) {
        io.bidmachine.analytics.internal.F.b bVarA = a();
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.d.a((io.bidmachine.analytics.internal.p008g.d) it.next()));
        }
        return bVarA.c(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.c
    public Object a(String str, List list) {
        return a().a(str, list);
    }
}
