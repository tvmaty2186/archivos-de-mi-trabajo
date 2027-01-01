package io.bidmachine.analytics.internal.F;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import defpackage.dd1;
import defpackage.js1;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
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
public final class b {
    public static final a b = new a(null);
    private final SQLiteDatabase a;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.F.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0419b extends Lambda implements Function1 {
        final /* synthetic */ ContentValues b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0419b(ContentValues contentValues) {
            super(1);
            this.b = contentValues;
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = b.this.a;
            ContentValues contentValues = this.b;
            String[] strArrA = null;
            String strA = list != null ? io.bidmachine.analytics.internal.I.a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.G.c) it.next()).c());
                }
                strArrA = io.bidmachine.analytics.internal.I.a.a(arrayList);
            }
            sQLiteDatabase.update("monitor_record", contentValues, strA, strArrA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function1 {
        public c() {
            super(1);
        }

        public final void a(List list) {
            SQLiteDatabase sQLiteDatabase = b.this.a;
            String[] strArrA = null;
            String strA = list != null ? io.bidmachine.analytics.internal.I.a.a(list, "id IN") : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((io.bidmachine.analytics.internal.G.c) it.next()).c());
                }
                strArrA = io.bidmachine.analytics.internal.I.a.a(arrayList);
            }
            sQLiteDatabase.delete("monitor_record", strA, strArrA);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((List) obj);
            return Unit.a;
        }
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    private final Object a(String str, String[] strArr, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            px8 px8Var = Result.Companion;
            Cursor cursorQuery = this.a.query("monitor_record", new String[]{"id", "name", "timestamp", "session_id", "data", "error"}, str, strArr, null, null, "timestamp DESC", str2);
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        px8 px8Var2 = Result.Companion;
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        long j = cursorQuery.getLong(2);
                        Result.m806constructorimpl(Boolean.valueOf(arrayList.add(new io.bidmachine.analytics.internal.G.c(string, string2, cursorQuery.getString(3), j, g.a(cursorQuery.getBlob(4), string), g.a(cursorQuery.getBlob(5), string)))));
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

    public final Object b(List list) {
        return a(false, list);
    }

    public final Object c(List list) {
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

    public final Object a(io.bidmachine.analytics.internal.G.c cVar) {
        try {
            px8 px8Var = Result.Companion;
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", cVar.c());
            contentValues.put("name", cVar.d());
            contentValues.put("timestamp", Long.valueOf(cVar.f()));
            contentValues.put("session_id", cVar.e());
            contentValues.put("data", g.b(cVar.a(), cVar.c()));
            contentValues.put("error", g.b(cVar.b(), cVar.c()));
            this.a.insert("monitor_record", null, contentValues);
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a(String str, String str2) {
        return a(str, str2, (Integer) null);
    }

    public final Object a(String str, String str2, Integer num) {
        return a("name = ? AND session_id = ? AND is_reserved = 0", new String[]{str, str2}, num != null ? num.toString() : null);
    }

    public final Object a() {
        return a(false, (List) null);
    }

    private final Object a(boolean z, List list) {
        try {
            px8 px8Var = Result.Companion;
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_reserved", Boolean.valueOf(z));
            io.bidmachine.analytics.internal.I.a.a(list, this.a, 0, new C0419b(contentValues), 2, null);
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a(List list) {
        try {
            px8 px8Var = Result.Companion;
            io.bidmachine.analytics.internal.I.a.a(list, this.a, 0, new c(), 2, null);
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a(String str, List list) {
        try {
            px8 px8Var = Result.Companion;
            this.a.delete("monitor_record", "session_id != ? OR " + io.bidmachine.analytics.internal.I.a.a(list, "name NOT IN"), io.bidmachine.analytics.internal.I.a.a(CollectionsKt.b0(list, kotlin.collections.a.b(str))));
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }
}
