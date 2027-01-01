package defpackage;

import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$Priority;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$StartPolicy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w36 {
    public final String a;
    public final MainActivityStartupTaskOrchestrator$Priority b;
    public final int c;
    public final MainActivityStartupTaskOrchestrator$RunMode d;
    public final MainActivityStartupTaskOrchestrator$StartPolicy e;
    public final Function0 f;
    public final Function0 g;

    public w36(String str, MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority, int i2, MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode, MainActivityStartupTaskOrchestrator$StartPolicy mainActivityStartupTaskOrchestrator$StartPolicy, Function0 function0, Function0 function1) {
        mainActivityStartupTaskOrchestrator$Priority.getClass();
        this.a = str;
        this.b = mainActivityStartupTaskOrchestrator$Priority;
        this.c = i2;
        this.d = mainActivityStartupTaskOrchestrator$RunMode;
        this.e = mainActivityStartupTaskOrchestrator$StartPolicy;
        this.f = function0;
        this.g = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w36)) {
            return false;
        }
        w36 w36Var = (w36) obj;
        return this.a.equals(w36Var.a) && this.b == w36Var.b && this.c == w36Var.c && this.d == w36Var.d && this.e == w36Var.e && this.f.equals(w36Var.f) && this.g.equals(w36Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ij6.d(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StartupTask(name=" + this.a + ", priority=" + this.b + ", order=" + this.c + ", runMode=" + this.d + ", startPolicy=" + this.e + ", canRun=" + this.f + ", action=" + this.g + ")";
    }
}
