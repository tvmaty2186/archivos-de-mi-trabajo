package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.internal.zzpl;
import com.google.ads.interactivemedia.v3.internal.zzqu;
import defpackage.dv9;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaw extends zzal {
    private final zzpl zza;
    private final String zzb;
    private final zzqu zzc;
    private final zzpl zzd;

    public zzaw(zzpl zzplVar, String str, zzqu zzquVar, zzpl zzplVar2) {
        this.zza = zzplVar;
        if (str == null) {
            j2b.o("Null spamMsParameter");
            throw null;
        }
        this.zzb = str;
        if (zzquVar == null) {
            j2b.o("Null secureSignals");
            throw null;
        }
        this.zzc = zzquVar;
        this.zzd = zzplVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzal) {
            zzal zzalVar = (zzal) obj;
            if (this.zza.equals(zzalVar.zza()) && this.zzb.equals(zzalVar.zzb()) && this.zzc.equals(zzalVar.zzc()) && this.zzd.equals(zzalVar.zzd())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode();
        return this.zzd.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzc.toString();
        int length2 = string2.length();
        String string3 = this.zzd.toString();
        int length3 = string3.length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(str.length() + length + 56 + 16 + length2 + 26 + length3 + 1);
        dv9.x(sb, "RequestSignals{identifierInfoOptional=", string, ", spamMsParameter=", str);
        dv9.x(sb, ", secureSignals=", string2, ", platformSignalsOptional=", string3);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzal
    public final zzpl zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzal
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzal
    public final zzqu zzc() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzal
    public final zzpl zzd() {
        return this.zzd;
    }
}
