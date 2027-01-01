package defpackage;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle$State;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class o59 {
    public final p59 a;
    public final n59 b;

    public o59(p59 p59Var) {
        this.a = p59Var;
        this.b = new n59(p59Var);
    }

    public final void a(Bundle bundle) {
        p59 p59Var = this.a;
        q59 q59Var = p59Var.a;
        if (!p59Var.e) {
            p59Var.a();
        }
        if (q59Var.getLifecycle().b().isAtLeast(Lifecycle$State.STARTED)) {
            l57.q(q59Var.getLifecycle().b(), "performRestore cannot be called when owner is ");
            return;
        }
        if (p59Var.g) {
            j2b.h("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleB = null;
        if (bundle != null && jna.n(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleB = jna.B(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        p59Var.f = bundleB;
        p59Var.g = true;
    }

    public final void b(Bundle bundle) {
        Pair[] pairArr;
        bundle.getClass();
        p59 p59Var = this.a;
        Map mapD = b.d();
        if (mapD.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(mapD.size());
            for (Map.Entry entry : mapD.entrySet()) {
                arrayList.add(new Pair((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleE = r32.e((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        Bundle bundle2 = p59Var.f;
        if (bundle2 != null) {
            bundleE.putAll(bundle2);
        }
        synchronized (p59Var.c) {
            try {
                for (Map.Entry entry2 : p59Var.d.entrySet()) {
                    String str = (String) entry2.getKey();
                    Bundle bundleA = ((m59) entry2.getValue()).a();
                    str.getClass();
                    bundleE.putBundle(str, bundleA);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jna.H(bundleE)) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleE);
    }
}
