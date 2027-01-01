package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class l34 implements s2a {
    public static final String[] b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];
    public static final Lazy d;
    public static final Lazy e;
    public final SQLiteDatabase a;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        d = a.a(lazyThreadSafetyMode, new qy3(1));
        e = a.a(lazyThreadSafetyMode, new qy3(2));
    }

    public l34(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        this.a = sQLiteDatabase;
    }

    @Override // defpackage.s2a
    public final void E() throws IllegalAccessException, InvocationTargetException {
        Lazy lazy = e;
        if (((Method) lazy.getValue()) != null) {
            Lazy lazy2 = d;
            if (((Method) lazy2.getValue()) != null) {
                Method method = (Method) lazy.getValue();
                method.getClass();
                Method method2 = (Method) lazy2.getValue();
                method2.getClass();
                Object objInvoke = method2.invoke(this.a, null);
                if (objInvoke != null) {
                    method.invoke(objInvoke, 0, null, 0, null);
                    return;
                } else {
                    j2b.h("Required value was null.");
                    return;
                }
            }
        }
        v();
    }

    @Override // defpackage.s2a
    public final long G(String str, ContentValues contentValues) {
        str.getClass();
        return this.a.insertWithOnConflict(str, null, contentValues, 2);
    }

    @Override // defpackage.s2a
    public final Cursor H(x2a x2aVar, CancellationSignal cancellationSignal) {
        x2aVar.getClass();
        Cursor cursorRawQueryWithFactory = this.a.rawQueryWithFactory(new j34(x2aVar, 0), x2aVar.d(), c, null, cancellationSignal);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    @Override // defpackage.s2a
    public final Cursor Q(x2a x2aVar) {
        x2aVar.getClass();
        Cursor cursorRawQueryWithFactory = this.a.rawQueryWithFactory(new j34(new k34(x2aVar), 1), x2aVar.d(), c, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    @Override // defpackage.s2a
    public final void S(String str) {
        str.getClass();
        this.a.execSQL(str);
    }

    @Override // defpackage.s2a
    public final boolean b0() {
        return this.a.enableWriteAheadLogging();
    }

    @Override // defpackage.s2a
    public final void c0() {
        this.a.setTransactionSuccessful();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.s2a
    public final void f0() {
        this.a.endTransaction();
    }

    @Override // defpackage.s2a
    public final boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // defpackage.s2a
    public final c3a k0(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.a.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new q34(sQLiteStatementCompileStatement);
    }

    @Override // defpackage.s2a
    public final void p0(Object[] objArr) {
        this.a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    @Override // defpackage.s2a
    public final Cursor r0(String str) {
        return Q(new py5(str, (Object[]) null));
    }

    @Override // defpackage.s2a
    public final boolean u() {
        return this.a.inTransaction();
    }

    @Override // defpackage.s2a
    public final void v() {
        this.a.beginTransaction();
    }

    @Override // defpackage.s2a
    public final void w() {
        this.a.disableWriteAheadLogging();
    }

    @Override // defpackage.s2a
    public final boolean w0() {
        return this.a.isWriteAheadLoggingEnabled();
    }

    @Override // defpackage.s2a
    public final Cursor y(Object[] objArr) {
        return Q(new py5("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = ? LIMIT 1", objArr));
    }

    @Override // defpackage.s2a
    public final int y0(ContentValues contentValues, Object[] objArr) {
        int i2 = 0;
        if (contentValues.size() == 0) {
            zg0.p("Empty values");
            return 0;
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(b[3]);
        sb.append("WorkSpec SET ");
        for (String str : contentValues.keySet()) {
            sb.append(i2 > 0 ? "," : "");
            sb.append(str);
            objArr2[i2] = contentValues.get(str);
            sb.append("=?");
            i2++;
        }
        for (int i3 = size; i3 < length; i3++) {
            objArr2[i3] = objArr[i3 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        c3a c3aVarK0 = k0(sb.toString());
        abc.l(c3aVarK0, objArr2);
        return ((q34) c3aVarK0).b.executeUpdateDelete();
    }

    @Override // defpackage.s2a
    public final void z() {
        this.a.beginTransactionNonExclusive();
    }
}
