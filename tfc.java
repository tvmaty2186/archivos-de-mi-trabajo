package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzeb;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.util.TTConst;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class tfc extends ucc {
    public volatile sfc d;
    public volatile sfc e;
    public sfc f;
    public final ConcurrentHashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public zzeb f4195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4196i;
    public volatile sfc j;
    public sfc k;
    public boolean l;
    public final Object m;

    public tfc(oec oecVar) {
        super(oecVar);
        this.m = new Object();
        this.g = new ConcurrentHashMap();
    }

    @Override // defpackage.ucc
    public final boolean M() {
        return false;
    }

    public final sfc P(boolean z) {
        N();
        I();
        sfc sfcVar = this.f;
        return (z && sfcVar == null) ? this.k : sfcVar;
    }

    public final void Q(zzeb zzebVar, Bundle bundle) {
        Bundle bundle2;
        if (!((oec) this.b).g.T() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.g.put(Integer.valueOf(zzebVar.zza), new sfc(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void R(String str, sfc sfcVar, boolean z) {
        sfc sfcVar2;
        sfc sfcVar3 = this.d == null ? this.e : this.d;
        if (sfcVar.b == null) {
            sfcVar2 = new sfc(sfcVar.a, str != null ? U(str) : null, sfcVar.c, sfcVar.e, sfcVar.f);
        } else {
            sfcVar2 = sfcVar;
        }
        this.e = this.d;
        this.d = sfcVar2;
        zzl().R(new wfc(this, sfcVar2, sfcVar3, ((oec) this.b).n.elapsedRealtime(), z));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b3  */
    public final void S(sfc sfcVar, sfc sfcVar2, long j, boolean z, Bundle bundle) {
        long j2;
        long j3;
        boolean z2 = sfcVar.e;
        oec oecVar = (oec) this.b;
        I();
        boolean z3 = (sfcVar2 != null && sfcVar2.c == sfcVar.c && Objects.equals(sfcVar2.b, sfcVar.b) && Objects.equals(sfcVar2.a, sfcVar.a)) ? false : true;
        boolean z4 = z && this.f != null;
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            hhc.l0(sfcVar, bundle2, true);
            if (sfcVar2 != null) {
                String str = sfcVar2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = sfcVar2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", sfcVar2.c);
            }
            if (z4) {
                tp3 tp3Var = L().g;
                j2 = 0;
                long j4 = j - tp3Var.c;
                tp3Var.c = j;
                if (j4 > 0) {
                    H().a0(bundle2, j4);
                }
            } else {
                j2 = 0;
            }
            if (!oecVar.g.T()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = z2 ? MBridgeConstans.DYNAMIC_VIEW_WX_APP : TTConst.TRACK_TYPE_AUTO;
            long jCurrentTimeMillis = oecVar.n.currentTimeMillis();
            if (z2) {
                long j5 = sfcVar.f;
                if (j5 != j2) {
                    j3 = j5;
                } else {
                    j3 = jCurrentTimeMillis;
                }
            } else {
                j3 = jCurrentTimeMillis;
            }
            J().S(bundle2, str3, "_vs", j3);
        }
        if (z4) {
            T(this.f, true, j);
        }
        this.f = sfcVar;
        if (z2) {
            this.k = sfcVar;
        }
        xfc xfcVarN = oecVar.n();
        xfcVarN.I();
        xfcVarN.N();
        xfcVarN.S(new y7a(xfcVarN, 21, sfcVar, false));
    }

    public final void T(sfc sfcVar, boolean z, long j) {
        oec oecVar = (oec) this.b;
        n9c n9cVar = oecVar.q;
        oec.d(n9cVar);
        n9cVar.M(oecVar.n.elapsedRealtime());
        if (!L().g.a(j, sfcVar != null && sfcVar.d, z) || sfcVar == null) {
            return;
        }
        sfcVar.d = false;
    }

    public final String U(String str) {
        oec oecVar = (oec) this.b;
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        int length = str2.length();
        oecVar.g.getClass();
        if (length <= 500) {
            return str2;
        }
        oecVar.g.getClass();
        return str2.substring(0, 500);
    }

    public final sfc V(zzeb zzebVar) {
        Preconditions.checkNotNull(zzebVar);
        sfc sfcVar = (sfc) this.g.get(Integer.valueOf(zzebVar.zza));
        if (sfcVar == null) {
            sfc sfcVar2 = new sfc(null, U(zzebVar.zzb), H().R0());
            this.g.put(Integer.valueOf(zzebVar.zza), sfcVar2);
            sfcVar = sfcVar2;
        }
        return this.j != null ? this.j : sfcVar;
    }
}
