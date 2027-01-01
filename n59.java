package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n59 {
    public final p59 a;
    public fx2 b;

    public n59(p59 p59Var) {
        this.a = p59Var;
    }

    public final Bundle a(String str) {
        p59 p59Var = this.a;
        if (!p59Var.g) {
            j2b.h("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = p59Var.f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleB = jna.n(bundle, str) ? jna.B(bundle, str) : null;
        bundle.remove(str);
        if (jna.H(bundle)) {
            p59Var.f = null;
        }
        return bundleB;
    }

    public final m59 b() {
        m59 m59Var;
        p59 p59Var = this.a;
        synchronized (p59Var.c) {
            Iterator it = p59Var.d.entrySet().iterator();
            do {
                m59Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                m59 m59Var2 = (m59) entry.getValue();
                if (Intrinsics.b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    m59Var = m59Var2;
                }
            } while (m59Var == null);
        }
        return m59Var;
    }

    public final void c(String str, m59 m59Var) {
        m59Var.getClass();
        p59 p59Var = this.a;
        synchronized (p59Var.c) {
            if (p59Var.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            p59Var.d.put(str, m59Var);
            Unit unit = Unit.a;
        }
    }

    public final void d() {
        if (!this.a.f3859h) {
            j2b.h("Can not perform this action after onSaveInstanceState");
            return;
        }
        fx2 fx2Var = this.b;
        if (fx2Var == null) {
            fx2Var = new fx2(this);
        }
        this.b = fx2Var;
        try {
            rq5.class.getDeclaredConstructor(null);
            fx2 fx2Var2 = this.b;
            if (fx2Var2 != null) {
                fx2Var2.b(rq5.class.getName());
            }
        } catch (NoSuchMethodException e) {
            l57.t("Class ", rq5.class.getSimpleName(), " must have default constructor in order to be automatically recreated", e);
        }
    }
}
