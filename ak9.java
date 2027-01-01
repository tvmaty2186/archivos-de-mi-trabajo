package defpackage;

import androidx.room.RoomDatabase;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ak9 {
    public final RoomDatabase a;
    public final AtomicBoolean b;
    public final Lazy c;

    public ak9(RoomDatabase roomDatabase) {
        roomDatabase.getClass();
        this.a = roomDatabase;
        this.b = new AtomicBoolean(false);
        this.c = a.b(new u58(this, 27));
    }

    public final c3a a() {
        RoomDatabase roomDatabase = this.a;
        roomDatabase.assertNotMainThread();
        return this.b.compareAndSet(false, true) ? (c3a) this.c.getValue() : roomDatabase.compileStatement(b());
    }

    public abstract String b();

    public final void c(c3a c3aVar) {
        c3aVar.getClass();
        if (c3aVar == ((c3a) this.c.getValue())) {
            this.b.set(false);
        }
    }
}
