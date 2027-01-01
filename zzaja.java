package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaja extends zzajc {
    private long zzb;
    private long[] zzc;
    private long[] zzd;

    public zzaja() {
        super(new zzagl());
        this.zzb = C.TIME_UNSET;
        this.zzc = new long[0];
        this.zzd = new long[0];
    }

    private static Double zzg(zzey zzeyVar) {
        return Double.valueOf(Double.longBitsToDouble(zzeyVar.zzD()));
    }

    private static String zzh(zzey zzeyVar) {
        int iZzt = zzeyVar.zzt();
        int iZzg = zzeyVar.zzg();
        zzeyVar.zzk(iZzt);
        return new String(zzeyVar.zzi(), iZzg, iZzt);
    }

    private static HashMap zzi(zzey zzeyVar) {
        int iZzH = zzeyVar.zzH();
        HashMap map = new HashMap(iZzH);
        for (int i2 = 0; i2 < iZzH; i2++) {
            String strZzh = zzh(zzeyVar);
            Object objZzj = zzj(zzeyVar, zzeyVar.zzs());
            if (objZzj != null) {
                map.put(strZzh, objZzj);
            }
        }
        return map;
    }

    @Nullable
    private static Object zzj(zzey zzeyVar, int i2) {
        if (i2 == 0) {
            return zzg(zzeyVar);
        }
        if (i2 == 1) {
            return Boolean.valueOf(zzeyVar.zzs() == 1);
        }
        if (i2 == 2) {
            return zzh(zzeyVar);
        }
        if (i2 != 3) {
            if (i2 == 8) {
                return zzi(zzeyVar);
            }
            if (i2 != 10) {
                if (i2 != 11) {
                    return null;
                }
                Date date = new Date((long) zzg(zzeyVar).doubleValue());
                zzeyVar.zzk(2);
                return date;
            }
            int iZzH = zzeyVar.zzH();
            ArrayList arrayList = new ArrayList(iZzH);
            for (int i3 = 0; i3 < iZzH; i3++) {
                Object objZzj = zzj(zzeyVar, zzeyVar.zzs());
                if (objZzj != null) {
                    arrayList.add(objZzj);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strZzh = zzh(zzeyVar);
            int iZzs = zzeyVar.zzs();
            if (iZzs == 9) {
                return map;
            }
            Object objZzj2 = zzj(zzeyVar, iZzs);
            if (objZzj2 != null) {
                map.put(strZzh, objZzj2);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zza(zzey zzeyVar) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zzb(zzey zzeyVar, long j) {
        if (zzeyVar.zzs() == 2 && "onMetaData".equals(zzh(zzeyVar)) && zzeyVar.zzd() != 0 && zzeyVar.zzs() == 8) {
            HashMap mapZzi = zzi(zzeyVar);
            Object obj = mapZzi.get("duration");
            if (obj instanceof Double) {
                double dDoubleValue = ((Double) obj).doubleValue();
                if (dDoubleValue > 0.0d) {
                    this.zzb = (long) (dDoubleValue * 1000000.0d);
                }
            }
            Object obj2 = mapZzi.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.zzc = new long[size];
                    this.zzd = new long[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        Object obj5 = list.get(i2);
                        Object obj6 = list2.get(i2);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.zzc = new long[0];
                            this.zzd = new long[0];
                            break;
                        }
                        this.zzc[i2] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.zzd[i2] = ((Double) obj5).longValue();
                    }
                }
            }
        }
        return false;
    }

    public final long zzc() {
        return this.zzb;
    }

    public final long[] zzd() {
        return this.zzc;
    }

    public final long[] zze() {
        return this.zzd;
    }
}
