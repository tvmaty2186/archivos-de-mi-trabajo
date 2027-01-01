package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzpm;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cbc extends ww {
    public final oec a;
    public final bfc b;

    public cbc(oec oecVar) {
        Preconditions.checkNotNull(oecVar);
        this.a = oecVar;
        bfc bfcVar = oecVar.p;
        oec.c(bfcVar);
        this.b = bfcVar;
    }

    @Override // defpackage.nfc
    public final void a(String str, String str2, Bundle bundle) {
        bfc bfcVar = this.a.p;
        oec.c(bfcVar);
        bfcVar.V(str, str2, bundle);
    }

    @Override // defpackage.nfc
    public final Map b(String str, String str2, boolean z) {
        bfc bfcVar = this.b;
        if (bfcVar.zzl().T()) {
            bfcVar.zzj().g.a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (gc1.p()) {
            bfcVar.zzj().g.a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        gec gecVar = ((oec) bfcVar.b).j;
        oec.e(gecVar);
        gecVar.M(atomicReference, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, "get user properties", new xdc(bfcVar, atomicReference, str, str2, z, 2));
        List<zzpm> list = (List) atomicReference.get();
        if (list == null) {
            bfcVar.zzj().g.b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        uy uyVar = new uy(list.size());
        for (zzpm zzpmVar : list) {
            Object objZza = zzpmVar.zza();
            if (objZza != null) {
                uyVar.put(zzpmVar.zza, objZza);
            }
        }
        return uyVar;
    }

    @Override // defpackage.nfc
    public final List zza(String str, String str2) {
        bfc bfcVar = this.b;
        if (bfcVar.zzl().T()) {
            bfcVar.zzj().g.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (gc1.p()) {
            bfcVar.zzj().g.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        gec gecVar = ((oec) bfcVar.b).j;
        oec.e(gecVar);
        gecVar.M(atomicReference, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, "get conditional user properties", new t01(bfcVar, atomicReference, str, str2, 12));
        List list = (List) atomicReference.get();
        if (list != null) {
            return hhc.C0(list);
        }
        bfcVar.zzj().g.b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    @Override // defpackage.nfc
    public final void zzb(String str, String str2, Bundle bundle) {
        bfc bfcVar = this.b;
        bfcVar.W(str, str2, bundle, true, true, ((oec) bfcVar.b).n.currentTimeMillis());
    }

    @Override // defpackage.nfc
    public final void zzc(String str) {
        oec oecVar = this.a;
        n9c n9cVar = oecVar.q;
        oec.d(n9cVar);
        n9cVar.R(oecVar.n.elapsedRealtime(), str);
    }

    @Override // defpackage.nfc
    public final long zzf() {
        hhc hhcVar = this.a.l;
        oec.b(hhcVar);
        return hhcVar.R0();
    }

    @Override // defpackage.nfc
    public final String zzg() {
        return (String) this.b.f343h.get();
    }

    @Override // defpackage.nfc
    public final String zzh() {
        tfc tfcVar = ((oec) this.b.b).o;
        oec.c(tfcVar);
        sfc sfcVar = tfcVar.d;
        if (sfcVar != null) {
            return sfcVar.b;
        }
        return null;
    }

    @Override // defpackage.nfc
    public final String zzi() {
        tfc tfcVar = ((oec) this.b.b).o;
        oec.c(tfcVar);
        sfc sfcVar = tfcVar.d;
        if (sfcVar != null) {
            return sfcVar.a;
        }
        return null;
    }

    @Override // defpackage.nfc
    public final String zzj() {
        return (String) this.b.f343h.get();
    }

    @Override // defpackage.nfc
    public final void zzb(String str) {
        oec oecVar = this.a;
        n9c n9cVar = oecVar.q;
        oec.d(n9cVar);
        n9cVar.O(str, oecVar.n.elapsedRealtime());
    }

    @Override // defpackage.nfc
    public final void zza(Bundle bundle) {
        bfc bfcVar = this.b;
        bfcVar.R(bundle, ((oec) bfcVar.b).n.currentTimeMillis());
    }

    @Override // defpackage.nfc
    public final int zza(String str) {
        Preconditions.checkNotEmpty(str);
        return 25;
    }
}
