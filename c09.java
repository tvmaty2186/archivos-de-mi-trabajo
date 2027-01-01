package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c09 {
    public final int a;

    public /* synthetic */ c09(int i2) {
        this.a = i2;
    }

    public static void b(String str) {
        if (d.q(str, ":memory:", true)) {
            return;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.c(str.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i2, length + 1).toString().length() == 0) {
            return;
        }
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception unused) {
        }
    }

    public abstract void a(l34 l34Var);

    public abstract void c(l34 l34Var);

    public abstract void e(l34 l34Var);

    public abstract void f(l34 l34Var, int i2, int i3);

    public abstract void g(l34 l34Var);

    public abstract void h(l34 l34Var);

    public abstract void i(l34 l34Var, int i2, int i3);

    public abstract eg0 j(l34 l34Var);

    public void d(l34 l34Var) {
    }
}
