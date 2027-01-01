package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzkg;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bic {
    public zzgf.zzf a;
    public Long b;
    public long c;
    public final /* synthetic */ zhc d;

    public bic(zhc zhcVar) {
        this.d = zhcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzgf.zzf a(zzgf.zzf zzfVar, String str) {
        zzgf.zzf zzfVar2;
        Pair pair;
        Object obj;
        String strZzg = zzfVar.zzg();
        List<zzgf.zzh> listZzh = zzfVar.zzh();
        zhc zhcVar = this.d;
        zhcVar.J();
        Long l = (Long) ghc.r0(zzfVar, "_eid");
        boolean z = l != null;
        if (z && strZzg.equals("_ep")) {
            Preconditions.checkNotNull(l);
            zhcVar.J();
            String str2 = (String) ghc.r0(zzfVar, "_en");
            Cursor cursorRawQuery = null;
            if (TextUtils.isEmpty(str2)) {
                zhcVar.zzj().f3792h.b("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.a == null || this.b == null || l.longValue() != this.b.longValue()) {
                kac kacVarK = zhcVar.K();
                kacVarK.I();
                kacVarK.M();
                try {
                    try {
                        zzfVar2 = null;
                        try {
                            cursorRawQuery = kacVarK.P().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str, String.valueOf(l)});
                            try {
                                if (cursorRawQuery.moveToFirst()) {
                                    try {
                                        Pair pairCreate = Pair.create((zzgf.zzf) ((zzkg) ((zzgf.zzf.zza) ghc.W(zzgf.zzf.zze(), cursorRawQuery.getBlob(0))).zzaj()), Long.valueOf(cursorRawQuery.getLong(1)));
                                        cursorRawQuery.close();
                                        pair = pairCreate;
                                    } catch (IOException e) {
                                        kacVarK.zzj().g.d("Failed to merge main event. appId, eventId", odc.O(str), l, e);
                                        cursorRawQuery.close();
                                        pair = zzfVar2;
                                    }
                                    if (pair != 0 || (obj = pair.first) == null) {
                                        zhcVar.zzj().f3792h.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                                        return zzfVar2;
                                    }
                                    this.a = (zzgf.zzf) obj;
                                    this.c = ((Long) pair.second).longValue();
                                    zhcVar.J();
                                    this.b = (Long) ghc.r0(this.a, "_eid");
                                } else {
                                    kacVarK.zzj().o.a("Main event not found");
                                    cursorRawQuery.close();
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                kacVarK.zzj().g.b("Error selecting main event", e);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            cursorRawQuery = null;
                        } catch (Throwable th) {
                            th = th;
                            cursorRawQuery = null;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                    zzfVar2 = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                pair = zzfVar2;
                if (pair != 0) {
                }
                zhcVar.zzj().f3792h.c("Extra parameter without existing main event. eventName, eventId", str2, l);
                return zzfVar2;
            }
            long j = this.c - 1;
            this.c = j;
            if (j <= 0) {
                kac kacVarK2 = zhcVar.K();
                kacVarK2.I();
                kacVarK2.zzj().o.b("Clearing complex main event info. appId", str);
                try {
                    kacVarK2.P().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e5) {
                    kacVarK2.zzj().g.b("Error clearing complex main event", e5);
                }
            } else {
                zhcVar.K().i0(str, l, this.c, this.a);
            }
            ArrayList arrayList = new ArrayList();
            for (zzgf.zzh zzhVar : this.a.zzh()) {
                zhcVar.J();
                if (ghc.V(zzfVar, zzhVar.zzg()) == null) {
                    arrayList.add(zzhVar);
                }
            }
            if (arrayList.isEmpty()) {
                zhcVar.zzj().f3792h.b("No unique parameters in main event. eventName", str2);
            } else {
                arrayList.addAll(listZzh);
                listZzh = arrayList;
            }
            strZzg = str2;
        } else if (z) {
            this.b = l;
            this.a = zzfVar;
            zhcVar.J();
            Serializable serializableR0 = ghc.r0(zzfVar, "_epc");
            long jLongValue = ((Long) (serializableR0 != null ? serializableR0 : 0L)).longValue();
            this.c = jLongValue;
            if (jLongValue <= 0) {
                zhcVar.zzj().f3792h.b("Complex event with zero extra param count. eventName", strZzg);
            } else {
                zhcVar.K().i0(str, (Long) Preconditions.checkNotNull(l), this.c, zzfVar);
            }
        }
        return (zzgf.zzf) ((zzkg) zzfVar.zzch().zza(strZzg).zzd().zza(listZzh).zzaj());
    }
}
