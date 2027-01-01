package defpackage;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class p59 {
    public final q59 a;
    public final u58 b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final b4a c = new b4a();
    public final LinkedHashMap d = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3859h = true;

    public p59(q59 q59Var, u58 u58Var) {
        this.a = q59Var;
        this.b = u58Var;
    }

    public final void a() {
        q59 q59Var = this.a;
        if (q59Var.getLifecycle().b() != Lifecycle$State.INITIALIZED) {
            j2b.h("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                j2b.h("SavedStateRegistry was already attached.");
                return;
            }
            this.b.invoke();
            q59Var.getLifecycle().a(new kr1(this, 4));
            this.e = true;
        }
    }
}
