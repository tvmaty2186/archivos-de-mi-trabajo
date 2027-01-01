package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzp;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class qec implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ pec b;
    public /* synthetic */ zzp c;

    public /* synthetic */ qec(pec pecVar, zzp zzpVar, int i2) {
        this.a = i2;
        this.c = zzpVar;
        this.b = pecVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        zzgc.zzd zzdVarZ;
        switch (this.a) {
            case 0:
                pec pecVar = this.b;
                zzp zzpVar = this.c;
                b bVar = pecVar.a;
                bVar.e0();
                bVar.Y(zzpVar);
                break;
            case 1:
                pec pecVar2 = this.b;
                zzp zzpVar2 = this.c;
                b bVar2 = pecVar2.a;
                bVar2.e0();
                bVar2.W(zzpVar2);
                break;
            case 2:
                b bVar3 = this.b.a;
                bVar3.e0();
                zzp zzpVar3 = this.c;
                k5c.r(bVar3);
                Preconditions.checkNotEmpty(zzpVar3.zza);
                bVar3.j(zzpVar3);
                break;
            case 3:
                b bVar4 = this.b.a;
                bVar4.e0();
                bVar4.S(this.c);
                break;
            case 4:
                b bVar5 = this.b.a;
                bVar5.e0();
                zzp zzpVar4 = this.c;
                bVar5.zzl().I();
                bVar5.f0();
                Preconditions.checkNotNull(zzpVar4);
                Preconditions.checkNotEmpty(zzpVar4.zza);
                int i2 = 0;
                if (bVar5.T().R(null, vbc.t0)) {
                    long jCurrentTimeMillis = bVar5.zzb().currentTimeMillis();
                    int iM = bVar5.T().M(null, vbc.c0);
                    bVar5.T();
                    long jLongValue = jCurrentTimeMillis - ((Long) vbc.e.a(null)).longValue();
                    while (i2 < iM && bVar5.N(jLongValue, null)) {
                        i2++;
                    }
                } else {
                    bVar5.T();
                    long jIntValue = ((Integer) vbc.l.a(null)).intValue();
                    while (i2 < jIntValue && bVar5.N(0L, zzpVar4.zza)) {
                        i2++;
                    }
                }
                if (bVar5.T().R(null, vbc.u0)) {
                    bVar5.E();
                }
                if (bVar5.T().R(null, vbc.K0)) {
                    tgc tgcVar = bVar5.j;
                    String str = zzpVar4.zza;
                    zzgf.zzo.zza zzaVarZza = zzgf.zzo.zza.zza(zzpVar4.zzaf);
                    tgcVar.I();
                    if (((oec) tgcVar.b).g.R(null, vbc.J0) && zzaVarZza == zzgf.zzo.zza.CLIENT_UPLOAD_ELIGIBLE && !tgc.O(str) && (zzdVarZ = tgcVar.L().Z(str)) != null && zzdVarZ.zzq() && !zzdVarZ.zzh().zze().isEmpty()) {
                        bVar5.z(bVar5.zzb().currentTimeMillis(), zzpVar4.zza);
                        break;
                    }
                }
                break;
            case 5:
                b bVar6 = this.b.a;
                bVar6.e0();
                zzp zzpVar5 = this.c;
                if (bVar6.y != null) {
                    ArrayList arrayList = new ArrayList();
                    bVar6.z = arrayList;
                    arrayList.addAll(bVar6.y);
                }
                kac kacVar = bVar6.c;
                b.w(kacVar);
                String str2 = (String) Preconditions.checkNotNull(zzpVar5.zza);
                Preconditions.checkNotEmpty(str2);
                kacVar.I();
                kacVar.M();
                try {
                    SQLiteDatabase sQLiteDatabaseP = kacVar.P();
                    String[] strArr = {str2};
                    int iDelete = sQLiteDatabaseP.delete("apps", "app_id=?", strArr) + sQLiteDatabaseP.delete("events", "app_id=?", strArr) + sQLiteDatabaseP.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseP.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseP.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseP.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseP.delete("queue", "app_id=?", strArr) + sQLiteDatabaseP.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseP.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseP.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseP.delete("upload_queue", "app_id=?", strArr);
                    if (iDelete > 0) {
                        kacVar.zzj().o.c("Reset analytics data. app, records", str2, Integer.valueOf(iDelete));
                    }
                } catch (SQLiteException e) {
                    kacVar.zzj().g.c("Error resetting analytics data. appId, error", odc.O(str2), e);
                }
                if (zzpVar5.zzh) {
                    bVar6.S(zzpVar5);
                }
                break;
            default:
                b bVar7 = this.b.a;
                bVar7.e0();
                zzp zzpVar6 = this.c;
                k5c.r(bVar7);
                Preconditions.checkNotEmpty(zzpVar6.zza);
                bVar7.Y(zzpVar6);
                bVar7.W(zzpVar6);
                break;
        }
    }

    public /* synthetic */ qec(int i2) {
        this.a = i2;
    }
}
