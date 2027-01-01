package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class j59 implements m59 {
    public final n59 a;
    public boolean b;
    public Bundle c;
    public final Lazy d;

    public j59(n59 n59Var, fbb fbbVar) {
        n59Var.getClass();
        this.a = n59Var;
        this.d = a.b(new u58(fbbVar, 15));
    }

    @Override // defpackage.m59
    public final Bundle a() {
        Pair[] pairArr;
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
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleE.putAll(bundle);
        }
        for (Map.Entry entry2 : ((k59) this.d.getValue()).b.entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleA = ((e59) entry2.getValue()).b().a();
            if (!jna.H(bundleA)) {
                str.getClass();
                bundleE.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleE;
    }

    public final void b() {
        Pair[] pairArr;
        if (this.b) {
            return;
        }
        Bundle bundleA = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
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
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleE.putAll(bundle);
        }
        if (bundleA != null) {
            bundleE.putAll(bundleA);
        }
        this.c = bundleE;
        this.b = true;
    }
}
