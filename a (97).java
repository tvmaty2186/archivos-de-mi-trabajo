package io.bidmachine.analytics.internal.F;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import com.facebook.AuthenticationTokenClaims;
import defpackage.js1;
import defpackage.kd4;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import defpackage.zg0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static final C0418a b = new C0418a(null);
    private final SQLiteDatabase a;

    public a(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    private final Object c(String str) {
        try {
            px8 px8Var = Result.Companion;
            Cursor cursorRawQuery = this.a.rawQuery(str, new String[0]);
            try {
                a(cursorRawQuery);
                int i2 = cursorRawQuery.getInt(0);
                if (i2 != 0 && i2 != 1) {
                    throw new IllegalArgumentException(("Column 't' must be 0 or 1, but was " + i2).toString());
                }
                Object objM806constructorimpl = Result.m806constructorimpl(Integer.valueOf(i2));
                cursorRawQuery.close();
                return objM806constructorimpl;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorRawQuery, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th3);
        }
    }

    public final Object a(io.bidmachine.analytics.internal.G.a aVar) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", aVar.b());
            contentValues.put("sid", aVar.f());
            contentValues.put("itm", aVar.c());
            contentValues.put(AuthenticationTokenClaims.JSON_KEY_IAT, Integer.valueOf(aVar.a()));
            contentValues.put("irv", Long.valueOf(aVar.d()));
            contentValues.put("itp", Integer.valueOf(aVar.e()));
            this.a.insert("irec", null, contentValues);
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null && (thM809exceptionOrNullimpl instanceof SQLiteFullException)) {
            try {
                this.a.execSQL("DELETE FROM irec\nWHERE rowid NOT IN (\n    SELECT rowid FROM irec\n    ORDER BY itm DESC, rowid DESC\n    LIMIT 100\n)");
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                js1.u(th2);
            }
        }
        return objH;
    }

    public final Object b(String str) {
        try {
            px8 px8Var = Result.Companion;
            Object objC = c(str);
            if (Result.m812isFailureimpl(objC)) {
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objC);
                if (thM809exceptionOrNullimpl == null) {
                    thM809exceptionOrNullimpl = new Exception("Error while execute " + str);
                }
                return Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl));
            }
            if (Result.m812isFailureimpl(objC)) {
                objC = null;
            }
            Integer num = (Integer) objC;
            if (num == null) {
                return Result.m806constructorimpl(new Result.Failure(new Exception("Empty result for " + str)));
            }
            boolean z = true;
            if (num.intValue() != 1) {
                z = false;
            }
            return Result.m806constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.F.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0418a {
        public /* synthetic */ C0418a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0418a() {
        }
    }

    public final Object a(String str) {
        try {
            px8 px8Var = Result.Companion;
            this.a.delete("irec", "itm < ?", new String[]{str});
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    private final void a(Cursor cursor) {
        if (cursor.getColumnCount() == 1) {
            if (d.q(cursor.getColumnName(0), "t", false)) {
                if (cursor.moveToFirst()) {
                    if (cursor.isLast()) {
                        return;
                    }
                    zg0.p("Query must return exactly one row, but returned more");
                    return;
                }
                zg0.p("Query returned no rows");
                return;
            }
            kd4.m(39, cursor.getColumnName(0), "Single column must be named 't', got '");
            return;
        }
        throw new IllegalArgumentException(("Query must return exactly one column, got " + cursor.getColumnCount()).toString());
    }
}
