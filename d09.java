package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.sqlite.driver.a;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d09 extends c09 {
    public n22 b;
    public final List c;
    public final c09 d;
    public final String e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d09(n22 n22Var, c09 c09Var, String str, String str2) {
        super(c09Var.a);
        n22Var.getClass();
        this.c = n22Var.e;
        this.b = n22Var;
        this.d = c09Var;
        this.e = str;
        this.f = str2;
    }

    @Override // defpackage.c09
    public final void e(l34 l34Var) throws IOException {
        Cursor cursorQ = l34Var.Q(new py5("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'", (Object[]) null));
        try {
            Cursor cursor = cursorQ;
            boolean z = false;
            if (cursor.moveToFirst() && cursor.getInt(0) == 0) {
                z = true;
            }
            cursorQ.close();
            c09 c09Var = this.d;
            c09Var.a(l34Var);
            if (!z) {
                eg0 eg0VarJ = c09Var.j(l34Var);
                if (!eg0VarJ.a) {
                    x7c.j((String) eg0VarJ.b, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = l34Var.a;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL(f94.n(this.e));
            c09Var.e(l34Var);
            List list = this.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((tz8) it.next()).onCreate(l34Var);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(cursorQ, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.c09
    public final void f(l34 l34Var, int i2, int i3) throws IOException {
        i(l34Var, i2, i3);
    }

    @Override // defpackage.c09
    public final void g(l34 l34Var) throws IOException {
        Cursor cursorQ = l34Var.Q(new py5("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'", (Object[]) null));
        try {
            Cursor cursor = cursorQ;
            boolean z = cursor.moveToFirst() && cursor.getInt(0) != 0;
            cursorQ.close();
            c09 c09Var = this.d;
            String str = this.e;
            if (z) {
                Cursor cursorQ2 = l34Var.Q(new py5("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", (Object[]) null));
                try {
                    Cursor cursor2 = cursorQ2;
                    String string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                    cursorQ2.close();
                    if (!str.equals(string) && !this.f.equals(string)) {
                        j2b.h(do3.j("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", str, ", found: ", string));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(cursorQ2, th);
                        throw th2;
                    }
                }
            } else {
                eg0 eg0VarJ = c09Var.j(l34Var);
                if (!eg0VarJ.a) {
                    x7c.j((String) eg0VarJ.b, "Pre-packaged database has an invalid schema: ");
                    return;
                } else {
                    SQLiteDatabase sQLiteDatabase = l34Var.a;
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL(f94.n(str));
                }
            }
            c09Var.g(l34Var);
            List list = this.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((tz8) it.next()).onOpen(l34Var);
                }
            }
            this.b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(cursorQ, th3);
                throw th4;
            }
        }
    }

    @Override // defpackage.c09
    public final void i(l34 l34Var, int i2, int i3) throws IOException {
        SQLiteDatabase sQLiteDatabase = l34Var.a;
        n22 n22Var = this.b;
        c09 c09Var = this.d;
        if (n22Var != null) {
            vz8 vz8Var = n22Var.d;
            vz8Var.getClass();
            List listN = ki1.n(vz8Var, i2, i3);
            if (listN != null) {
                c09Var.h(l34Var);
                Iterator it = listN.iterator();
                while (it.hasNext()) {
                    ((nk6) it.next()).migrate(new a(l34Var));
                }
                eg0 eg0VarJ = c09Var.j(l34Var);
                if (!eg0VarJ.a) {
                    x7c.j((String) eg0VarJ.b, "Migration didn't properly handle: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL(f94.n(this.e));
                    return;
                }
            }
        }
        n22 n22Var2 = this.b;
        if (n22Var2 == null || ki1.y(n22Var2, i2, i3)) {
            j2b.h(ij6.j(i2, i3, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
            return;
        }
        if (n22Var2.s) {
            Cursor cursorQ = l34Var.Q(new py5("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'", (Object[]) null));
            try {
                Cursor cursor = cursorQ;
                ListBuilder listBuilderA = kotlin.collections.a.a();
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    string.getClass();
                    if (!d.y(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        listBuilderA.add(new Pair(string, Boolean.valueOf(Intrinsics.b(cursor.getString(1), MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW))));
                    }
                }
                List<Pair> listBuild = listBuilderA.build();
                cursorQ.close();
                for (Pair pair : listBuild) {
                    String str = (String) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(cursorQ, th);
                    throw th2;
                }
            }
        } else {
            c09Var.c(l34Var);
        }
        List list = this.c;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((tz8) it2.next()).onDestructiveMigration(l34Var);
            }
        }
        c09Var.a(l34Var);
    }

    @Override // defpackage.c09
    public final void d(l34 l34Var) {
    }
}
