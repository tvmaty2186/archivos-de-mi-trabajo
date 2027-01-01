package defpackage;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class n9c extends bdc {
    public final uy c;
    public final uy d;
    public long e;

    public n9c(oec oecVar) {
        super(oecVar);
        this.d = new uy(0);
        this.c = new uy(0);
    }

    public final void M(long j) {
        sfc sfcVarP = K().P(false);
        uy uyVar = this.c;
        for (String str : (qy) uyVar.keySet()) {
            P(str, j - ((Long) uyVar.get(str)).longValue(), sfcVarP);
        }
        if (!uyVar.isEmpty()) {
            N(j - this.e, sfcVarP);
        }
        Q(j);
    }

    public final void N(long j, sfc sfcVar) {
        if (sfcVar == null) {
            zzj().o.a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            zzj().o.b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        hhc.l0(sfcVar, bundle, true);
        J().l0(bundle, "am", "_xa");
    }

    public final void O(String str, long j) {
        if (str == null || str.length() == 0) {
            zzj().g.a("Ad unit id must be a non-empty string");
        } else {
            zzl().R(new dbc(this, str, j, 1));
        }
    }

    public final void P(String str, long j, sfc sfcVar) {
        if (sfcVar == null) {
            zzj().o.a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            zzj().o.b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        hhc.l0(sfcVar, bundle, true);
        J().l0(bundle, "am", "_xu");
    }

    public final void Q(long j) {
        uy uyVar = this.c;
        Iterator it = ((qy) uyVar.keySet()).iterator();
        while (it.hasNext()) {
            uyVar.put((String) it.next(), Long.valueOf(j));
        }
        if (uyVar.isEmpty()) {
            return;
        }
        this.e = j;
    }

    public final void R(long j, String str) {
        if (str == null || str.length() == 0) {
            zzj().g.a("Ad unit id must be a non-empty string");
        } else {
            zzl().R(new dbc(this, str, j, 0));
        }
    }
}
