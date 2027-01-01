package io.bidmachine.analytics.internal.u;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.px8;
import defpackage.y02;
import defpackage.zg0;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e {
    public static final a c = new a(null);
    private static final SimpleDateFormat d;
    private final SQLiteDatabase a;
    private final String b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[io.bidmachine.analytics.internal.v.a.EnumC0460a.values().length];
            try {
                iArr[io.bidmachine.analytics.internal.v.a.EnumC0460a.INAPP_CONSUMABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[io.bidmachine.analytics.internal.v.a.EnumC0460a.INAPP_NON_CONSUMABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[io.bidmachine.analytics.internal.v.a.EnumC0460a.SUBS_AUTO_RENEWABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[io.bidmachine.analytics.internal.v.a.EnumC0460a.SUBS_NON_AUTO_RENEWABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        d = simpleDateFormat;
    }

    private e(SQLiteDatabase sQLiteDatabase, String str) {
        this.a = sQLiteDatabase;
        this.b = str;
    }

    private final Object b(String str) {
        try {
            px8 px8Var = Result.Companion;
            Object objA = a(str);
            if (Result.m812isFailureimpl(objA)) {
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objA);
                if (thM809exceptionOrNullimpl == null) {
                    thM809exceptionOrNullimpl = new Exception("Error while execute " + str);
                }
                return Result.m806constructorimpl(new Result.Failure(thM809exceptionOrNullimpl));
            }
            if (Result.m812isFailureimpl(objA)) {
                objA = null;
            }
            Integer num = (Integer) objA;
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

    public final Object a(Iterable iterable) {
        try {
            px8 px8Var = Result.Companion;
            this.a.beginTransaction();
            SQLiteStatement sQLiteStatementCompileStatement = this.a.compileStatement("INSERT INTO prec (pt, pd, ac) VALUES (?, ?, ?)");
            try {
                try {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        io.bidmachine.analytics.internal.v.a aVar = (io.bidmachine.analytics.internal.v.a) it.next();
                        sQLiteStatementCompileStatement.clearBindings();
                        sQLiteStatementCompileStatement.bindString(1, a(aVar.b()));
                        sQLiteStatementCompileStatement.bindString(2, d.format(aVar.a()));
                        sQLiteStatementCompileStatement.bindLong(3, aVar.c() ? 1L : 0L);
                        sQLiteStatementCompileStatement.executeInsert();
                    }
                    this.a.setTransactionSuccessful();
                    this.a.endTransaction();
                    Unit unit = Unit.a;
                    l8c.b(sQLiteStatementCompileStatement, null);
                    return Result.m806constructorimpl(unit);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(sQLiteStatementCompileStatement, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                this.a.endTransaction();
                throw th3;
            }
        } catch (Throwable th4) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th4);
        }
    }

    public final Object c() {
        try {
            px8 px8Var = Result.Companion;
            return b(this.b);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(String str) {
            SQLiteDatabase sQLiteDatabaseCreate = SQLiteDatabase.create(null);
            sQLiteDatabaseCreate.execSQL("PRAGMA foreign_keys=ON");
            sQLiteDatabaseCreate.execSQL("CREATE TABLE prec (\n  id INTEGER PRIMARY KEY AUTOINCREMENT,\n  pt TEXT NOT NULL CHECK (pt IN ('C','NC','ARS','NRS')),\n  pd TEXT NOT NULL CHECK (julianday(pd) IS NOT NULL),\n  ac INTEGER NOT NULL CHECK (ac IN (0,1))\n)");
            return new e(sQLiteDatabaseCreate, str, null);
        }

        private a() {
        }
    }

    public /* synthetic */ e(SQLiteDatabase sQLiteDatabase, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(sQLiteDatabase, str);
    }

    public final Object b() {
        try {
            px8 px8Var = Result.Companion;
            this.a.close();
            return Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    public final Object a() {
        try {
            px8 px8Var = Result.Companion;
            return Result.m806constructorimpl(Integer.valueOf(this.a.delete("prec", null, null)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            return y02.h(th);
        }
    }

    private final Object a(String str) {
        try {
            px8 px8Var = Result.Companion;
            Cursor cursorRawQuery = this.a.rawQuery(str, new String[0]);
            try {
                a(cursorRawQuery);
                int i2 = cursorRawQuery.getInt(0);
                if (i2 != 0 && i2 != 1) {
                    throw new IllegalArgumentException(("Column 'p' must be 0 or 1, but was " + i2).toString());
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

    private final void a(Cursor cursor) {
        if (cursor.getColumnCount() == 1) {
            if (kotlin.text.d.q(cursor.getColumnName(0), "p", false)) {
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
            kd4.m(39, cursor.getColumnName(0), "Single column must be named 'p', got '");
            return;
        }
        throw new IllegalArgumentException(("Query must return exactly one column, got " + cursor.getColumnCount()).toString());
    }

    private final String a(io.bidmachine.analytics.internal.v.a.EnumC0460a enumC0460a) {
        int i2 = b.$EnumSwitchMapping$0[enumC0460a.ordinal()];
        if (i2 == 1) {
            return "C";
        }
        if (i2 == 2) {
            return "NC";
        }
        if (i2 == 3) {
            return "ARS";
        }
        if (i2 == 4) {
            return "NRS";
        }
        l2c.g();
        return null;
    }
}
