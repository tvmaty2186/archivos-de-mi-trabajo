package com.google.android.gms.internal.ads;

import defpackage.ho3;
import defpackage.jl5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaut {
    long zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final List zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    public zzaut(String str, zzatj zzatjVar) {
        String str2 = zzatjVar.zzb;
        long j = zzatjVar.zzc;
        long j2 = zzatjVar.zzd;
        long j3 = zzatjVar.zze;
        long j4 = zzatjVar.zzf;
        ?? arrayList = zzatjVar.zzh;
        if (arrayList == 0) {
            Map map = zzatjVar.zzg;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new zzats((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j, j2, j3, j4, arrayList);
    }

    public static zzaut zza(zzauu zzauuVar) throws IOException {
        if (zzauw.zzi(zzauuVar) != 538247942) {
            throw new IOException();
        }
        String strZzm = zzauw.zzm(zzauuVar);
        String strZzm2 = zzauw.zzm(zzauuVar);
        long jZzk = zzauw.zzk(zzauuVar);
        long jZzk2 = zzauw.zzk(zzauuVar);
        long jZzk3 = zzauw.zzk(zzauuVar);
        long jZzk4 = zzauw.zzk(zzauuVar);
        int iZzi = zzauw.zzi(zzauuVar);
        if (iZzi < 0) {
            ho3.h(jl5.j(new StringBuilder(String.valueOf(iZzi).length() + 20), "readHeaderList size=", iZzi));
            return null;
        }
        List arrayList = iZzi == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i2 = 0; i2 < iZzi; i2++) {
            arrayList.add(new zzats(zzauw.zzm(zzauuVar).intern(), zzauw.zzm(zzauuVar).intern()));
        }
        return new zzaut(strZzm, strZzm2, jZzk, jZzk2, jZzk3, jZzk4, arrayList);
    }

    private zzaut(String str, String str2, long j, long j2, long j3, long j4, List list) {
        this.zzb = str;
        this.zzc = true == "".equals(str2) ? null : str2;
        this.zzd = j;
        this.zze = j2;
        this.zzf = j3;
        this.zzg = j4;
        this.zzh = list;
    }
}
