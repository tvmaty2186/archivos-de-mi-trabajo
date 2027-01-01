package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzjl;
import com.google.android.gms.measurement.internal.zzjm;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xec {
    public static final xec c = new xec(100);
    public final EnumMap a;
    public final int b;

    public xec(int i2) {
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        this.a = enumMap;
        zzjj$zza zzjj_zza = zzjj$zza.AD_STORAGE;
        zzjm zzjmVar = zzjm.UNINITIALIZED;
        enumMap.put(zzjj_zza, zzjmVar);
        enumMap.put(zzjj$zza.ANALYTICS_STORAGE, zzjmVar);
        this.b = i2;
    }

    public static char a(zzjm zzjmVar) {
        if (zzjmVar == null) {
            return '-';
        }
        int iOrdinal = zzjmVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static zzjm b(char c2) {
        if (c2 == '+') {
            return zzjm.POLICY;
        }
        if (c2 != '0') {
            return c2 != '1' ? zzjm.UNINITIALIZED : zzjm.GRANTED;
        }
        return zzjm.DENIED;
    }

    public static zzjm c(String str) {
        if (str == null) {
            return zzjm.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return zzjm.GRANTED;
        }
        return str.equals("denied") ? zzjm.DENIED : zzjm.UNINITIALIZED;
    }

    public static String d(int i2) {
        if (i2 == -30) {
            return "TCF";
        }
        if (i2 == -20) {
            return "API";
        }
        if (i2 == -10) {
            return "MANIFEST";
        }
        if (i2 == 0) {
            return "1P_API";
        }
        if (i2 == 30) {
            return "1P_INIT";
        }
        if (i2 != 90) {
            return i2 != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static xec e(int i2, Bundle bundle) {
        if (bundle == null) {
            return new xec(i2);
        }
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zzd) {
            enumMap.put(zzjj_zza, c(bundle.getString(zzjj_zza.zze)));
        }
        return new xec(enumMap, i2);
    }

    public static xec f(int i2, String str) {
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        if (str == null) {
            str = "";
        }
        zzjj$zza[] zzjj_zzaArrZza = zzjl.STORAGE.zza();
        for (int i3 = 0; i3 < zzjj_zzaArrZza.length; i3++) {
            zzjj$zza zzjj_zza = zzjj_zzaArrZza[i3];
            int i4 = i3 + 2;
            if (i4 < str.length()) {
                enumMap.put(zzjj_zza, b(str.charAt(i4)));
            } else {
                enumMap.put(zzjj_zza, zzjm.UNINITIALIZED);
            }
        }
        return new xec(enumMap, i2);
    }

    public static boolean h(int i2, int i3) {
        if (i2 == -20 && i3 == -30) {
            return true;
        }
        return (i2 == -30 && i3 == -20) || i2 == i3 || i2 < i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xec)) {
            return false;
        }
        xec xecVar = (xec) obj;
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zzd) {
            if (this.a.get(zzjj_zza) != xecVar.a.get(zzjj_zza)) {
                return false;
            }
        }
        return this.b == xecVar.b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    public final xec g(xec xecVar) {
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zzd) {
            zzjm zzjmVar = (zzjm) this.a.get(zzjj_zza);
            zzjm zzjmVar2 = (zzjm) xecVar.a.get(zzjj_zza);
            if (zzjmVar == null) {
                zzjmVar = zzjmVar2;
            } else if (zzjmVar2 != null) {
                zzjm zzjmVar3 = zzjm.UNINITIALIZED;
                if (zzjmVar == zzjmVar3) {
                    zzjmVar = zzjmVar2;
                } else if (zzjmVar2 != zzjmVar3) {
                    zzjm zzjmVar4 = zzjm.POLICY;
                    if (zzjmVar == zzjmVar4) {
                        zzjmVar = zzjmVar2;
                    } else if (zzjmVar2 != zzjmVar4) {
                        zzjm zzjmVar5 = zzjm.DENIED;
                        zzjmVar = (zzjmVar == zzjmVar5 || zzjmVar2 == zzjmVar5) ? zzjmVar5 : zzjm.GRANTED;
                    }
                }
            }
            if (zzjmVar != null) {
                enumMap.put(zzjj_zza, zzjmVar);
            }
        }
        return new xec(enumMap, 100);
    }

    public final int hashCode() {
        int iHashCode = this.b * 17;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((zzjm) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(zzjj$zza zzjj_zza) {
        return ((zzjm) this.a.get(zzjj_zza)) != zzjm.DENIED;
    }

    public final xec j(xec xecVar) {
        EnumMap enumMap = new EnumMap(zzjj$zza.class);
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zzd) {
            zzjm zzjmVar = (zzjm) this.a.get(zzjj_zza);
            if (zzjmVar == zzjm.UNINITIALIZED) {
                zzjmVar = (zzjm) xecVar.a.get(zzjj_zza);
            }
            if (zzjmVar != null) {
                enumMap.put(zzjj_zza, zzjmVar);
            }
        }
        return new xec(enumMap, this.b);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String k() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zza()) {
            zzjm zzjmVar = (zzjm) this.a.get(zzjj_zza);
            char c2 = '-';
            if (zzjmVar != null && (iOrdinal = zzjmVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal == 3) {
                    c2 = '1';
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String l() {
        StringBuilder sb = new StringBuilder("G1");
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zza()) {
            sb.append(a((zzjm) this.a.get(zzjj_zza)));
        }
        return sb.toString();
    }

    public final boolean m() {
        return i(zzjj$zza.ANALYTICS_STORAGE);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(d(this.b));
        for (zzjj$zza zzjj_zza : zzjl.STORAGE.zzd) {
            sb.append(",");
            sb.append(zzjj_zza.zze);
            sb.append("=");
            zzjm zzjmVar = (zzjm) this.a.get(zzjj_zza);
            if (zzjmVar == null) {
                zzjmVar = zzjm.UNINITIALIZED;
            }
            sb.append(zzjmVar);
        }
        return sb.toString();
    }

    public xec(EnumMap enumMap, int i2) {
        EnumMap enumMap2 = new EnumMap(zzjj$zza.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i2;
    }
}
