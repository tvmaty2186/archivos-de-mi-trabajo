package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ivb implements Callable {
    public final /* synthetic */ e09 a;
    public final /* synthetic */ jvb b;

    public ivb(jvb jvbVar, e09 e09Var) {
        this.b = jvbVar;
        this.a = e09Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean boolValueOf;
        Cursor cursorQuery = this.b.a.query(this.a, (CancellationSignal) null);
        try {
            if (cursorQuery.moveToFirst()) {
                boolValueOf = Boolean.valueOf(cursorQuery.getInt(0) != 0);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            return boolValueOf;
        } finally {
            cursorQuery.close();
        }
    }

    public final void finalize() {
        this.a.release();
    }
}
