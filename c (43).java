package io.bidmachine.analytics.internal.F;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import defpackage.dd1;
import defpackage.js1;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import io.bidmachine.analytics.internal.G.e;
import io.bidmachine.analytics.internal.I.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final a b = new a(null);
    private final SQLiteDatabase a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function1 {
        final /* synthetic */ ContentValues b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ContentValues contentValues) {
            super(1);
            this.b = contentValues;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = c.this.a;
            ContentValues contentValues = this.b;
            String[] strArrA = null;
            String strA = list != null ? io.bidmachine.analytics.internal.I.a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e) it.next()).c());
                }
                strArrA = io.bidmachine.analytics.internal.I.a.a(arrayList);
            }
            sQLiteDatabase.update("reader_record", contentValues, strA, strArrA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.F.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0420c extends Lambda implements Function1 {
        public C0420c() {
            super(1);
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = c.this.a;
            String[] strArrA = null;
            String strA = list != null ? io.bidmachine.analytics.internal.I.a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e) it.next()).c());
                }
                strArrA = io.bidmachine.analytics.internal.I.a.a(arrayList);
            }
            sQLiteDatabase.delete("reader_record", strA, strArrA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.a;
        }
    }

    public c(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    private final Object a(String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            px8 px8Var = Result.Companion;
            Cursor cursorQuery = this.a.query("reader_record", new String[]{"id", "name", "timestamp", "data_hash", "rule", "error", "is_dirty"}, str, strArr, null, null, "timestamp DESC", str2);
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        px8 px8Var2 = Result.Companion;
                        String string = cursorQuery.getString(0);
                        Result.m806constructorimpl(Boolean.valueOf(arrayList.add(new e(string, cursorQuery.getString(1), cursorQuery.getLong(2), cursorQuery.getString(3), g.a(cursorQuery.getString(4)), g.a(cursorQuery.getBlob(5), string), cursorQuery.getInt(6) == 1))));
                    } catch (Throwable th) {
                        px8 px8Var3 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        l8c.b(cursorQuery, th2);
                        throw th3;
                    }
                }
            }
            Unit unit = Unit.a;
            cursorQuery.close();
            Result.m806constructorimpl(unit);
        } catch (Throwable th4) {
            px8 px8Var4 = Result.Companion;
            js1.u(th4);
        }
        return Result.m806constructorimpl(arrayList);
    }

    private final ContentValues b(e eVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", eVar.c());
        contentValues.put("name", eVar.d());
        contentValues.put("timestamp", Long.valueOf(eVar.f()));
        contentValues.put("data_hash", eVar.a());
        contentValues.put("rule", g.c(eVar.e()));
        contentValues.put("error", g.b(eVar.b(), eVar.c()));
        contentValues.put("is_dirty", Boolean.valueOf(eVar.g()));
        return contentValues;
    }

    public final Object c(List list) {
        try {
            px8 px8Var = Result.Companion;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g.c((String) it.next()));
            }
            this.a.delete("reader_record", io.bidmachine.analytics.internal.I.a.a(arrayList, "rule NOT IN"), io.bidmachine.analytics.internal.I.a.a(arrayList));
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object d(List list) {
        return a(false, list);
    }

    public final Object e(List list) {
        return a(true, list);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final Object c(e eVar) {
        try {
            px8 px8Var = Result.Companion;
            this.a.update("reader_record", b(eVar), "id = ?", new String[]{eVar.c()});
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object b(List list) {
        try {
            px8 px8Var = Result.Companion;
            this.a.delete("reader_record", io.bidmachine.analytics.internal.I.a.a(list, "name NOT IN"), io.bidmachine.analytics.internal.I.a.a(list));
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object b() {
        return a(false, (List) null);
    }

    public final Object a(e eVar) {
        try {
            px8 px8Var = Result.Companion;
            this.a.insert("reader_record", null, b(eVar));
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a(String str, String str2) {
        Object objA = a(this, "name = ? AND rule = ? AND " + a(), new String[]{str, g.c(str2)}, null, 4, null);
        if (Result.m812isFailureimpl(objA)) {
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objA);
            if (thM809exceptionOrNullimpl == null) {
                thM809exceptionOrNullimpl = new Exception();
            }
            return y02.h(thM809exceptionOrNullimpl);
        }
        if (Result.m812isFailureimpl(objA)) {
            objA = null;
        }
        List list = (List) objA;
        return Result.m806constructorimpl(list != null ? (e) CollectionsKt.firstOrNull(list) : null);
    }

    public final Object a(String str) {
        return a(this, "name = ? AND is_reserved = 0 AND is_dirty = 1", new String[]{str}, null, 4, null);
    }

    public static /* synthetic */ Object a(c cVar, String str, String[] strArr, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            strArr = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return cVar.a(str, strArr, str2);
    }

    private final Object a(boolean z, List list) {
        try {
            px8 px8Var = Result.Companion;
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_reserved", Boolean.valueOf(z));
            io.bidmachine.analytics.internal.I.a.a(list, this.a, 0, new b(contentValues), 2, null);
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a(List list) {
        try {
            px8 px8Var = Result.Companion;
            io.bidmachine.analytics.internal.I.a.a(list, this.a, 0, new C0420c(), 2, null);
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a(String str, List list) {
        try {
            px8 px8Var = Result.Companion;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(g.c((String) it.next()));
            }
            this.a.delete("reader_record", "name = ? AND " + a() + " AND " + io.bidmachine.analytics.internal.I.a.a(arrayList, "rule IN"), io.bidmachine.analytics.internal.I.a.a(CollectionsKt.b0(arrayList, kotlin.collections.a.b(str))));
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    private final String a() {
        return "(LENGTH(error) = 0 OR error IS NULL)";
    }
}
