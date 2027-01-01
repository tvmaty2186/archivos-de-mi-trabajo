package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.v10;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaij implements zzago {
    private final zzey zza;
    private final zzaii zzb;
    private final boolean zzc;
    private final zzaof zzd;
    private int zze;
    private zzagr zzf;
    private zzaik zzg;
    private long zzh;
    private zzaim[] zzi;
    private long zzj;

    @Nullable
    private zzaim zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private boolean zzp;

    public zzaij(int i2, zzaof zzaofVar) {
        this.zzd = zzaofVar;
        this.zzc = 1 == (i2 ^ 1);
        this.zza = new zzey(12);
        this.zzb = new zzaii(null);
        this.zzf = new zzahn();
        this.zzi = new zzaim[0];
        this.zzm = -1L;
        this.zzn = -1L;
        this.zzl = -1;
        this.zzh = C.TIME_UNSET;
    }

    @Nullable
    private final zzaim zzi(int i2) {
        for (zzaim zzaimVar : this.zzi) {
            if (zzaimVar.zzc(i2)) {
                return zzaimVar;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzagpVar.zzi(zzeyVar.zzi(), 0, 12);
        zzeyVar.zzh(0);
        if (zzeyVar.zzC() != 1179011410) {
            return false;
        }
        zzeyVar.zzk(4);
        return zzeyVar.zzC() == 541677121;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zze = 0;
        if (this.zzc) {
            zzagrVar = new zzaoi(zzagrVar, this.zzd);
        }
        this.zzf = zzagrVar;
        this.zzj = -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        boolean z;
        long j;
        long j2 = this.zzj;
        if (j2 != -1) {
            long jZzn = zzagpVar.zzn();
            if (j2 < jZzn || j2 > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + jZzn) {
                zzahoVar.zza = j2;
                z = true;
            } else {
                zzagpVar.zzf((int) (j2 - jZzn));
                z = false;
            }
        } else {
            z = false;
        }
        this.zzj = -1L;
        if (z) {
            return 1;
        }
        int i2 = this.zze;
        zzaim zzaimVar = null;
        if (i2 == 0) {
            if (!zza(zzagpVar)) {
                throw zzat.zzb("AVI Header List not found", null);
            }
            zzagpVar.zzf(12);
            this.zze = 1;
            return 0;
        }
        if (i2 == 1) {
            zzey zzeyVar = this.zza;
            zzagpVar.zzc(zzeyVar.zzi(), 0, 12);
            zzeyVar.zzh(0);
            zzaii zzaiiVar = this.zzb;
            zzaiiVar.zza(zzeyVar);
            int i3 = zzaiiVar.zza;
            if (i3 != 1414744396) {
                StringBuilder sb = new StringBuilder(v10.a(i3, 22));
                sb.append("LIST expected, found: ");
                sb.append(i3);
                throw zzat.zzb(sb.toString(), null);
            }
            int iZzC = zzeyVar.zzC();
            if (iZzC == 1819436136) {
                this.zzl = zzaiiVar.zzb;
                this.zze = 2;
                return 0;
            }
            StringBuilder sb2 = new StringBuilder(v10.a(iZzC, 22));
            sb2.append("hdrl expected, found: ");
            sb2.append(iZzC);
            throw zzat.zzb(sb2.toString(), null);
        }
        if (i2 == 2) {
            int i4 = this.zzl - 4;
            zzey zzeyVar2 = new zzey(i4);
            zzagpVar.zzc(zzeyVar2.zzi(), 0, i4);
            zzain zzainVarZzb = zzain.zzb(1819436136, zzeyVar2);
            if (zzainVarZzb.zza() != 1819436136) {
                int iZza = zzainVarZzb.zza();
                StringBuilder sb3 = new StringBuilder(String.valueOf(iZza).length() + 28);
                sb3.append("Unexpected header list type ");
                sb3.append(iZza);
                throw zzat.zzb(sb3.toString(), null);
            }
            zzaik zzaikVar = (zzaik) zzainVarZzb.zzc(zzaik.class);
            if (zzaikVar == null) {
                throw zzat.zzb("AviHeader not found", null);
            }
            this.zzg = zzaikVar;
            this.zzh = ((long) zzaikVar.zzc) * ((long) zzaikVar.zza);
            ArrayList arrayList = new ArrayList();
            zzgzb zzgzbVar = zzainVarZzb.zza;
            int size = zzgzbVar.size();
            int i5 = 0;
            int i6 = 0;
            while (i5 < size) {
                zzaig zzaigVar = (zzaig) zzgzbVar.get(i5);
                if (zzaigVar.zza() == 1819440243) {
                    zzain zzainVar = (zzain) zzaigVar;
                    int i7 = i6 + 1;
                    zzail zzailVar = (zzail) zzainVar.zzc(zzail.class);
                    zzaio zzaioVar = (zzaio) zzainVar.zzc(zzaio.class);
                    if (zzailVar == null) {
                        zzeh.zzc("AviExtractor", "Missing Stream Header");
                    } else if (zzaioVar == null) {
                        zzeh.zzc("AviExtractor", "Missing Stream Format");
                    } else {
                        long jZzd = zzailVar.zzd();
                        zzv zzvVar = zzaioVar.zza;
                        zzt zztVarZza = zzvVar.zza();
                        zztVarZza.zzb(i6);
                        int i8 = zzailVar.zze;
                        if (i8 != 0) {
                            zztVarZza.zzp(i8);
                        }
                        zzaip zzaipVar = (zzaip) zzainVar.zzc(zzaip.class);
                        if (zzaipVar != null) {
                            zztVarZza.zzc(zzaipVar.zza);
                        }
                        int iZzf = zzas.zzf(zzvVar.zzp);
                        if (iZzf == 1) {
                            zzaia zzaiaVarZzt = this.zzf.zzt(i6, iZzf);
                            zzv zzvVarZzQ = zztVarZza.zzQ();
                            zzaiaVarZzt.zzD(zzvVarZzQ);
                            zzaiaVarZzt.zzU(jZzd);
                            this.zzh = Math.max(this.zzh, jZzd);
                            zzaimVar = new zzaim(i6, zzailVar, zzaiaVarZzt, zzas.zzd(zzvVarZzQ.zzp, zzvVarZzQ.zzk));
                        } else if (iZzf == 2) {
                            iZzf = 2;
                            zzaia zzaiaVarZzt2 = this.zzf.zzt(i6, iZzf);
                            zzv zzvVarZzQ2 = zztVarZza.zzQ();
                            zzaiaVarZzt2.zzD(zzvVarZzQ2);
                            zzaiaVarZzt2.zzU(jZzd);
                            this.zzh = Math.max(this.zzh, jZzd);
                            zzaimVar = new zzaim(i6, zzailVar, zzaiaVarZzt2, zzas.zzd(zzvVarZzQ2.zzp, zzvVarZzQ2.zzk));
                        } else {
                            zzaimVar = null;
                        }
                    }
                    if (zzaimVar != null) {
                        arrayList.add(zzaimVar);
                    }
                    i6 = i7;
                }
                i5++;
                zzaimVar = null;
            }
            this.zzi = (zzaim[]) arrayList.toArray(new zzaim[0]);
            this.zzf.zzw();
            this.zze = 3;
            return 0;
        }
        if (i2 == 3) {
            long j3 = this.zzm;
            if (j3 != -1 && zzagpVar.zzn() != j3) {
                this.zzj = j3;
                return 0;
            }
            zzey zzeyVar3 = this.zza;
            zzagpVar.zzi(zzeyVar3.zzi(), 0, 12);
            zzagpVar.zzl();
            zzeyVar3.zzh(0);
            zzaii zzaiiVar2 = this.zzb;
            zzaiiVar2.zza(zzeyVar3);
            int iZzC2 = zzeyVar3.zzC();
            int i9 = zzaiiVar2.zza;
            if (i9 == 1179011410) {
                zzagpVar.zzf(12);
                return 0;
            }
            if (i9 != 1414744396 || iZzC2 != 1769369453) {
                this.zzj = zzagpVar.zzn() + ((long) zzaiiVar2.zzb) + 8;
                return 0;
            }
            long jZzn2 = zzagpVar.zzn();
            this.zzm = jZzn2;
            long j4 = jZzn2 + ((long) zzaiiVar2.zzb) + 8;
            this.zzn = j4;
            if (!this.zzp) {
                zzaik zzaikVar2 = this.zzg;
                zzaikVar2.getClass();
                if ((zzaikVar2.zzb & 16) == 16) {
                    this.zze = 4;
                    this.zzj = j4;
                    return 0;
                }
                this.zzf.zzx(new zzahq(this.zzh, 0L));
                this.zzp = true;
            }
            this.zzj = zzagpVar.zzn() + 12;
            this.zze = 6;
            return 0;
        }
        if (i2 == 4) {
            zzey zzeyVar4 = this.zza;
            zzagpVar.zzc(zzeyVar4.zzi(), 0, 8);
            zzeyVar4.zzh(0);
            int iZzC3 = zzeyVar4.zzC();
            int iZzC4 = zzeyVar4.zzC();
            if (iZzC3 == 829973609) {
                this.zze = 5;
                this.zzo = iZzC4;
            } else {
                this.zzj = zzagpVar.zzn() + ((long) iZzC4);
            }
            return 0;
        }
        if (i2 != 5) {
            if (zzagpVar.zzn() >= this.zzn) {
                return -1;
            }
            zzaim zzaimVar2 = this.zzk;
            if (zzaimVar2 != null) {
                if (!zzaimVar2.zze(zzagpVar)) {
                    return 0;
                }
                this.zzk = null;
                return 0;
            }
            if ((zzagpVar.zzn() & 1) == 1) {
                zzagpVar.zzf(1);
            }
            zzey zzeyVar5 = this.zza;
            zzagpVar.zzi(zzeyVar5.zzi(), 0, 12);
            zzeyVar5.zzh(0);
            int iZzC5 = zzeyVar5.zzC();
            if (iZzC5 == 1414744396) {
                zzeyVar5.zzh(8);
                zzagpVar.zzf(zzeyVar5.zzC() != 1769369453 ? 8 : 12);
                zzagpVar.zzl();
                return 0;
            }
            int iZzC6 = zzeyVar5.zzC();
            if (iZzC5 == 1263424842) {
                this.zzj = zzagpVar.zzn() + ((long) iZzC6) + 8;
                return 0;
            }
            zzagpVar.zzf(8);
            zzagpVar.zzl();
            zzaim zzaimVarZzi = zzi(iZzC5);
            if (zzaimVarZzi == null) {
                this.zzj = zzagpVar.zzn() + ((long) iZzC6);
                return 0;
            }
            zzaimVarZzi.zzd(iZzC6);
            this.zzk = zzaimVarZzi;
            return 0;
        }
        zzey zzeyVar6 = new zzey(this.zzo);
        zzagpVar.zzc(zzeyVar6.zzi(), 0, this.zzo);
        if (zzeyVar6.zzd() < 16) {
            j = 0;
        } else {
            int iZzg = zzeyVar6.zzg();
            zzeyVar6.zzk(8);
            long jZzC = zzeyVar6.zzC();
            long j5 = this.zzm;
            j = jZzC > j5 ? 0L : j5 + 8;
            zzeyVar6.zzh(iZzg);
        }
        while (zzeyVar6.zzd() >= 16) {
            int iZzC7 = zzeyVar6.zzC();
            int iZzC8 = zzeyVar6.zzC();
            long jZzC2 = ((long) zzeyVar6.zzC()) + j;
            zzeyVar6.zzk(4);
            zzaim zzaimVarZzi2 = zzi(iZzC7);
            if (zzaimVarZzi2 != null) {
                zzaimVarZzi2.zza(jZzC2, (iZzC8 & 16) == 16);
            }
        }
        for (zzaim zzaimVar3 : this.zzi) {
            zzaimVar3.zzb();
        }
        this.zzp = true;
        int length = this.zzi.length;
        zzagr zzagrVar = this.zzf;
        if (length == 0) {
            zzagrVar.zzx(new zzahq(this.zzh, 0L));
        } else {
            zzagrVar.zzx(new zzaih(this, this.zzh));
        }
        this.zze = 6;
        this.zzj = this.zzm;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzj = -1L;
        this.zzk = null;
        for (zzaim zzaimVar : this.zzi) {
            zzaimVar.zzf(j);
        }
        if (j == 0) {
            this.zze = this.zzi.length != 0 ? 3 : 0;
        } else {
            this.zze = 6;
        }
    }

    public final /* synthetic */ zzaim[] zzh() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    @Deprecated
    public zzaij() {
        this(1, zzaof.zza);
    }
}
