package defpackage;

import androidx.sqlite.driver.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tz8 {
    public void onCreate(@NotNull g29 g29Var) {
        g29Var.getClass();
        if (g29Var instanceof a) {
            onCreate(((a) g29Var).a);
        }
    }

    public void onDestructiveMigration(@NotNull g29 g29Var) {
        g29Var.getClass();
        if (g29Var instanceof a) {
            onDestructiveMigration(((a) g29Var).a);
        }
    }

    public void onOpen(@NotNull g29 g29Var) {
        g29Var.getClass();
        if (g29Var instanceof a) {
            onOpen(((a) g29Var).a);
        }
    }

    public abstract void onOpen(s2a s2aVar);

    public void onCreate(@NotNull s2a s2aVar) {
        s2aVar.getClass();
    }

    public void onDestructiveMigration(@NotNull s2a s2aVar) {
        s2aVar.getClass();
    }
}
