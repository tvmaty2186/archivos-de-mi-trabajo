package defpackage;

import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzoh;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cic {
    public final String a;
    public final boolean b;
    public final zzgf.zzm c;
    public final BitSet d;
    public final BitSet e;
    public final uy f;
    public final uy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zhc f451h;

    public cic(zhc zhcVar, String str, zzgf.zzm zzmVar, BitSet bitSet, BitSet bitSet2, uy uyVar, uy uyVar2) {
        this.f451h = zhcVar;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = uyVar;
        this.g = new uy(0);
        for (Integer num : (qy) uyVar2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) uyVar2.get(num));
            this.g.put(num, arrayList);
        }
        this.b = false;
        this.c = zzmVar;
    }

    public final void a(w9c w9cVar) {
        oec oecVar = (oec) this.f451h.b;
        int iA = w9cVar.a();
        Boolean bool = w9cVar.c;
        if (bool != null) {
            this.e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = w9cVar.d;
        if (bool2 != null) {
            this.d.set(iA, bool2.booleanValue());
        }
        if (w9cVar.e != null) {
            Integer numValueOf = Integer.valueOf(iA);
            uy uyVar = this.f;
            Long l = (Long) uyVar.get(numValueOf);
            long jLongValue = w9cVar.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                uyVar.put(Integer.valueOf(iA), Long.valueOf(jLongValue));
            }
        }
        if (w9cVar.f != null) {
            Integer numValueOf2 = Integer.valueOf(iA);
            uy uyVar2 = this.g;
            List arrayList = (List) uyVar2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                uyVar2.put(Integer.valueOf(iA), arrayList);
            }
            if (w9cVar.f()) {
                arrayList.clear();
            }
            boolean zZza = zzoh.zza();
            String str = this.a;
            if (zZza && oecVar.g.R(str, vbc.z0) && w9cVar.e()) {
                arrayList.clear();
            }
            if (!zzoh.zza() || !oecVar.g.R(str, vbc.z0)) {
                arrayList.add(Long.valueOf(w9cVar.f.longValue() / 1000));
                return;
            }
            long jLongValue2 = w9cVar.f.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    public cic(zhc zhcVar, String str) {
        this.f451h = zhcVar;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new uy(0);
        this.g = new uy(0);
    }
}
