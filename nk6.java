package defpackage;

import androidx.sqlite.driver.a;
import kotlin.NotImplementedError;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nk6 {
    public final int endVersion;
    public final int startVersion;

    public nk6(int i2, int i3) {
        this.startVersion = i2;
        this.endVersion = i3;
    }

    public void migrate(@NotNull g29 g29Var) {
        g29Var.getClass();
        if (!(g29Var instanceof a)) {
            throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        migrate(((a) g29Var).a);
    }

    public abstract void migrate(s2a s2aVar);
}
