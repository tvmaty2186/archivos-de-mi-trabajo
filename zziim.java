package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.js1;
import defpackage.yz0;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziim implements zziiz {
    private final zziii zza;
    private final zzijk zzb;
    private final boolean zzc;
    private final zzign zzd;

    private zziim(zzijk zzijkVar, zzign zzignVar, zziii zziiiVar) {
        this.zzb = zzijkVar;
        this.zzc = zziiiVar instanceof zzigy;
        this.zzd = zzignVar;
        this.zza = zziiiVar;
    }

    public static zziim zzh(zzijk zzijkVar, zzign zzignVar, zziii zziiiVar) {
        return new zziim(zzijkVar, zzignVar, zziiiVar);
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final Object zza() {
        zziii zziiiVar = this.zza;
        return zziiiVar instanceof zzihc ? ((zzihc) zziiiVar).zzbg() : zziiiVar.zzcZ().zzbt();
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzihc) obj).zzt.equals(((zzihc) obj2).zzt)) {
            return false;
        }
        if (this.zzc) {
            return ((zzigy) obj).zza.equals(((zzigy) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zzc(Object obj) {
        int iHashCode = ((zzihc) obj).zzt.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzigy) obj).zza.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzd(Object obj, Object obj2) {
        zzija.zzF(this.zzb, obj, obj2);
        if (this.zzc) {
            zzija.zzE(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final int zze(Object obj) {
        int iZzh;
        int iZzh2 = ((zzihc) obj).zzt.zzh();
        if (!this.zzc) {
            return iZzh2;
        }
        zzije zzijeVar = ((zzigy) obj).zza.zza;
        int size = zzijeVar.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Map.Entry entryZzb = zzijeVar.zzb(i3);
            zzigq zzigqVarZza = ((zzijb) entryZzb).zza();
            Object value = entryZzb.getValue();
            if (zzigqVarZza.zzc() != zzijy.MESSAGE || zzigqVarZza.zzd() || zzigqVarZza.zze()) {
                iZzh = zzigr.zzh(zzigqVarZza, value);
            } else if (value instanceof zzihs) {
                int iZza = ((zzijb) entryZzb).zza().zza();
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int iA = yz0.a(iZza, 9, 352) >>> 6;
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(24) * 9;
                int iZzb = ((zzihs) value).zzb();
                int i4 = (352 - iNumberOfLeadingZeros) >>> 6;
                iZzh = ((352 - iNumberOfLeadingZeros3) >>> 6) + (yz0.a(iZzb, 9, 352) >>> 6) + iZzb + ((352 - iNumberOfLeadingZeros2) >>> 6) + iA + i4 + i4;
            } else {
                int iZza2 = ((zzijb) entryZzb).zza().zza();
                int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(8) * 9;
                int i5 = (352 - iNumberOfLeadingZeros4) >>> 6;
                iZzh = js1.b((352 - (Integer.numberOfLeadingZeros(16) * 9)) >>> 6, yz0.a(iZza2, 9, 352) >>> 6, i5 + i5, ((352 - (Integer.numberOfLeadingZeros(24) * 9)) >>> 6) + zzigh.zzF((zziii) value));
            }
            i2 += iZzh;
        }
        return iZzh2 + i2;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzf(Object obj, zzigi zzigiVar) throws IOException {
        Iterator itZzc = ((zzigy) obj).zza.zzc();
        while (itZzc.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzc.next();
            zzigq zzigqVar = (zzigq) entry.getKey();
            if (zzigqVar.zzc() != zzijy.MESSAGE || zzigqVar.zzd() || zzigqVar.zze()) {
                j2b.h("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof zzihq) {
                zzigiVar.zzv(zzigqVar.zza(), ((zzihq) entry).zza().zzc());
            } else {
                zzigiVar.zzv(zzigqVar.zza(), entry.getValue());
            }
        }
        ((zzihc) obj).zzt.zzf(zzigiVar);
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzg(Object obj, zzigc zzigcVar, zzigm zzigmVar) throws IOException {
        zzijm.zzj(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzj(Object obj, byte[] bArr, int i2, int i3, zzifl zziflVar) throws IOException {
        zzihc zzihcVar = (zzihc) obj;
        if (zzihcVar.zzt == zzijl.zza()) {
            zzihcVar.zzt = zzijl.zzb();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final void zzk(Object obj) {
        ((zzihc) obj).zzt.zzd();
        ((zzigy) obj).zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zziiz
    public final boolean zzl(Object obj) {
        return ((zzigy) obj).zza.zzd();
    }
}
