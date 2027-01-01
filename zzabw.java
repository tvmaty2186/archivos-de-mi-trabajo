package com.google.ads.interactivemedia.v3.internal;

import defpackage.x7c;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzabw implements zzaeh {
    private final zzabv zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzabw(zzabv zzabvVar) {
        byte[] bArr = zzadb.zzb;
        this.zza = zzabvVar;
        zzabvVar.zzc = this;
    }

    private final void zzO(int i2) throws IOException {
        if ((this.zzb & 7) == i2) {
            return;
        }
        x7c.e();
    }

    private final void zzP(Object obj, zzaem zzaemVar, zzace zzaceVar) throws IOException {
        zzabv zzabvVar = this.zza;
        int iZzn = zzabvVar.zzn();
        if (zzabvVar.zza >= zzabvVar.zzb) {
            x7c.k("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return;
        }
        int iZzy = zzabvVar.zzy(iZzn);
        zzabvVar.zza++;
        zzaemVar.zzg(obj, this, zzaceVar);
        zzabvVar.zzb(0);
        zzabvVar.zza--;
        zzabvVar.zzz(iZzy);
    }

    private final void zzQ(Object obj, zzaem zzaemVar, zzace zzaceVar) throws IOException {
        int i2 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzaemVar.zzg(obj, this, zzaceVar);
            if (this.zzb != this.zzc) {
                throw new zzadd("Failed to parse the message.");
            }
            this.zzc = i2;
        } catch (Throwable th) {
            this.zzc = i2;
            throw th;
        }
    }

    private final void zzR(int i2) throws IOException {
        if (this.zza.zzB() == i2) {
            return;
        }
        x7c.k("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private static final void zzS(int i2) throws IOException {
        if ((i2 & 3) == 0) {
            return;
        }
        x7c.k("Failed to parse the message.");
    }

    private static final void zzT(int i2) throws IOException {
        if ((i2 & 7) == 0) {
            return;
        }
        x7c.k("Failed to parse the message.");
    }

    public static zzabw zza(zzabv zzabvVar) {
        Object obj = zzabvVar.zzc;
        return obj != null ? (zzabw) obj : new zzabw(zzabvVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzA(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzact;
        int i2 = this.zzb;
        if (z) {
            zzact zzactVar = (zzact) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzactVar.zzh(zzabvVar.zzg());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzactVar.zzh(zzabvVar2.zzg());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Integer.valueOf(zzabvVar3.zzg()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Integer.valueOf(zzabvVar4.zzg()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzB(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzadm;
        int i2 = this.zzb;
        if (z) {
            zzadm zzadmVar = (zzadm) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzn = zzabvVar.zzn();
                zzT(iZzn);
                int iZzB = zzabvVar.zzB() + iZzn;
                do {
                    zzadmVar.zze(zzabvVar.zzh());
                } while (zzabvVar.zzB() < iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzadmVar.zze(zzabvVar2.zzh());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzn2 = zzabvVar3.zzn();
                zzT(iZzn2);
                int iZzB2 = zzabvVar3.zzB() + iZzn2;
                do {
                    list.add(Long.valueOf(zzabvVar3.zzh()));
                } while (zzabvVar3.zzB() < iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Long.valueOf(zzabvVar4.zzh()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzC(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzact;
        int i2 = this.zzb;
        if (z) {
            zzact zzactVar = (zzact) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzabv zzabvVar = this.zza;
                int iZzn = zzabvVar.zzn();
                zzS(iZzn);
                int iZzB = zzabvVar.zzB() + iZzn;
                do {
                    zzactVar.zzh(zzabvVar.zzi());
                } while (zzabvVar.zzB() < iZzB);
                return;
            }
            if (i3 != 5) {
                x7c.e();
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzactVar.zzh(zzabvVar2.zzi());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzabv zzabvVar3 = this.zza;
                int iZzn2 = zzabvVar3.zzn();
                zzS(iZzn2);
                int iZzB2 = zzabvVar3.zzB() + iZzn2;
                do {
                    list.add(Integer.valueOf(zzabvVar3.zzi()));
                } while (zzabvVar3.zzB() < iZzB2);
                return;
            }
            if (i4 != 5) {
                x7c.e();
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Integer.valueOf(zzabvVar4.zzi()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzD(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzabl;
        int i2 = this.zzb;
        if (z) {
            zzabl zzablVar = (zzabl) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzablVar.zzf(zzabvVar.zzj());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzablVar.zzf(zzabvVar2.zzj());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Boolean.valueOf(zzabvVar3.zzj()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Boolean.valueOf(zzabvVar4.zzj()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzE(List list, boolean z) throws IOException {
        int iZza;
        int iZza2;
        if ((this.zzb & 7) != 2) {
            x7c.e();
            return;
        }
        if ((list instanceof zzadj) && !z) {
            zzadj zzadjVar = (zzadj) list;
            do {
                zzp();
                zzadjVar.zza();
                zzabv zzabvVar = this.zza;
                if (zzabvVar.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            do {
                list.add(z ? zzm() : zzl());
                zzabv zzabvVar2 = this.zza;
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar2.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzF(List list, zzaem zzaemVar, zzace zzaceVar) throws IOException {
        int iZza;
        int i2 = this.zzb;
        if ((i2 & 7) != 2) {
            x7c.e();
            return;
        }
        do {
            Object objZza = zzaemVar.zza();
            zzP(objZza, zzaemVar, zzaceVar);
            zzaemVar.zzk(objZza);
            list.add(objZza);
            zzabv zzabvVar = this.zza;
            if (zzabvVar.zzA() || this.zzd != 0) {
                return;
            } else {
                iZza = zzabvVar.zza();
            }
        } while (iZza == i2);
        this.zzd = iZza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    @Deprecated
    public final void zzG(List list, zzaem zzaemVar, zzace zzaceVar) throws IOException {
        int iZza;
        int i2 = this.zzb;
        if ((i2 & 7) != 3) {
            x7c.e();
            return;
        }
        do {
            Object objZza = zzaemVar.zza();
            zzQ(objZza, zzaemVar, zzaceVar);
            zzaemVar.zzk(objZza);
            list.add(objZza);
            zzabv zzabvVar = this.zza;
            if (zzabvVar.zzA() || this.zzd != 0) {
                return;
            } else {
                iZza = zzabvVar.zza();
            }
        } while (iZza == i2);
        this.zzd = iZza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzH(List list) throws IOException {
        int iZza;
        if ((this.zzb & 7) != 2) {
            x7c.e();
            return;
        }
        do {
            list.add(zzp());
            zzabv zzabvVar = this.zza;
            if (zzabvVar.zzA()) {
                return;
            } else {
                iZza = zzabvVar.zza();
            }
        } while (iZza == this.zzb);
        this.zzd = iZza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzI(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzact;
        int i2 = this.zzb;
        if (z) {
            zzact zzactVar = (zzact) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzactVar.zzh(zzabvVar.zzn());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzactVar.zzh(zzabvVar2.zzn());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Integer.valueOf(zzabvVar3.zzn()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Integer.valueOf(zzabvVar4.zzn()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzJ(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzact;
        int i2 = this.zzb;
        if (z) {
            zzact zzactVar = (zzact) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzactVar.zzh(zzabvVar.zzo());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzactVar.zzh(zzabvVar2.zzo());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Integer.valueOf(zzabvVar3.zzo()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Integer.valueOf(zzabvVar4.zzo()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzK(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzact;
        int i2 = this.zzb;
        if (z) {
            zzact zzactVar = (zzact) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzabv zzabvVar = this.zza;
                int iZzn = zzabvVar.zzn();
                zzS(iZzn);
                int iZzB = zzabvVar.zzB() + iZzn;
                do {
                    zzactVar.zzh(zzabvVar.zzp());
                } while (zzabvVar.zzB() < iZzB);
                return;
            }
            if (i3 != 5) {
                x7c.e();
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzactVar.zzh(zzabvVar2.zzp());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzabv zzabvVar3 = this.zza;
                int iZzn2 = zzabvVar3.zzn();
                zzS(iZzn2);
                int iZzB2 = zzabvVar3.zzB() + iZzn2;
                do {
                    list.add(Integer.valueOf(zzabvVar3.zzp()));
                } while (zzabvVar3.zzB() < iZzB2);
                return;
            }
            if (i4 != 5) {
                x7c.e();
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Integer.valueOf(zzabvVar4.zzp()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzL(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzadm;
        int i2 = this.zzb;
        if (z) {
            zzadm zzadmVar = (zzadm) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzn = zzabvVar.zzn();
                zzT(iZzn);
                int iZzB = zzabvVar.zzB() + iZzn;
                do {
                    zzadmVar.zze(zzabvVar.zzq());
                } while (zzabvVar.zzB() < iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzadmVar.zze(zzabvVar2.zzq());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzn2 = zzabvVar3.zzn();
                zzT(iZzn2);
                int iZzB2 = zzabvVar3.zzB() + iZzn2;
                do {
                    list.add(Long.valueOf(zzabvVar3.zzq()));
                } while (zzabvVar3.zzB() < iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Long.valueOf(zzabvVar4.zzq()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzM(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzact;
        int i2 = this.zzb;
        if (z) {
            zzact zzactVar = (zzact) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzactVar.zzh(zzabvVar.zzr());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzactVar.zzh(zzabvVar2.zzr());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Integer.valueOf(zzabvVar3.zzr()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Integer.valueOf(zzabvVar4.zzr()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzN(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzadm;
        int i2 = this.zzb;
        if (z) {
            zzadm zzadmVar = (zzadm) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzadmVar.zze(zzabvVar.zzs());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzadmVar.zze(zzabvVar2.zzs());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Long.valueOf(zzabvVar3.zzs()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Long.valueOf(zzabvVar4.zzs()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzb() throws IOException {
        int iZza = this.zzd;
        if (iZza != 0) {
            this.zzb = iZza;
            this.zzd = 0;
        } else {
            iZza = this.zza.zza();
            this.zzb = iZza;
        }
        if (iZza == 0 || iZza == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZza >>> 3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzc() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final double zzd() throws IOException {
        zzO(1);
        return this.zza.zzc();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final float zze() throws IOException {
        zzO(5);
        return this.zza.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final long zzf() throws IOException {
        zzO(0);
        return this.zza.zze();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final long zzg() throws IOException {
        zzO(0);
        return this.zza.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzh() throws IOException {
        zzO(0);
        return this.zza.zzg();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final long zzi() throws IOException {
        zzO(1);
        return this.zza.zzh();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzj() throws IOException {
        zzO(5);
        return this.zza.zzi();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final boolean zzk() throws IOException {
        zzO(0);
        return this.zza.zzj();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final String zzl() throws IOException {
        zzO(2);
        return this.zza.zzk();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final String zzm() throws IOException {
        zzO(2);
        return this.zza.zzl();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzn(Object obj, zzaem zzaemVar, zzace zzaceVar) throws IOException {
        zzO(2);
        zzP(obj, zzaemVar, zzaceVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzo(Object obj, zzaem zzaemVar, zzace zzaceVar) throws IOException {
        zzO(3);
        zzQ(obj, zzaemVar, zzaceVar);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final zzabt zzp() throws IOException {
        zzO(2);
        return this.zza.zzm();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzq() throws IOException {
        zzO(0);
        return this.zza.zzn();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzr() throws IOException {
        zzO(0);
        return this.zza.zzo();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzs() throws IOException {
        zzO(5);
        return this.zza.zzp();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final long zzt() throws IOException {
        zzO(1);
        return this.zza.zzq();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final int zzu() throws IOException {
        zzO(0);
        return this.zza.zzr();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final long zzv() throws IOException {
        zzO(0);
        return this.zza.zzs();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzw(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzacb;
        int i2 = this.zzb;
        if (z) {
            zzacb zzacbVar = (zzacb) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzn = zzabvVar.zzn();
                zzT(iZzn);
                int iZzB = zzabvVar.zzB() + iZzn;
                do {
                    zzacbVar.zzf(zzabvVar.zzc());
                } while (zzabvVar.zzB() < iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzacbVar.zzf(zzabvVar2.zzc());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzn2 = zzabvVar3.zzn();
                zzT(iZzn2);
                int iZzB2 = zzabvVar3.zzB() + iZzn2;
                do {
                    list.add(Double.valueOf(zzabvVar3.zzc()));
                } while (zzabvVar3.zzB() < iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Double.valueOf(zzabvVar4.zzc()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzx(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzacl;
        int i2 = this.zzb;
        if (z) {
            zzacl zzaclVar = (zzacl) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzabv zzabvVar = this.zza;
                int iZzn = zzabvVar.zzn();
                zzS(iZzn);
                int iZzB = zzabvVar.zzB() + iZzn;
                do {
                    zzaclVar.zzf(zzabvVar.zzd());
                } while (zzabvVar.zzB() < iZzB);
                return;
            }
            if (i3 != 5) {
                x7c.e();
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzaclVar.zzf(zzabvVar2.zzd());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzabv zzabvVar3 = this.zza;
                int iZzn2 = zzabvVar3.zzn();
                zzS(iZzn2);
                int iZzB2 = zzabvVar3.zzB() + iZzn2;
                do {
                    list.add(Float.valueOf(zzabvVar3.zzd()));
                } while (zzabvVar3.zzB() < iZzB2);
                return;
            }
            if (i4 != 5) {
                x7c.e();
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Float.valueOf(zzabvVar4.zzd()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzy(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzadm;
        int i2 = this.zzb;
        if (z) {
            zzadm zzadmVar = (zzadm) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzadmVar.zze(zzabvVar.zze());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzadmVar.zze(zzabvVar2.zze());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Long.valueOf(zzabvVar3.zze()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Long.valueOf(zzabvVar4.zze()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzaeh
    public final void zzz(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzadm;
        int i2 = this.zzb;
        if (z) {
            zzadm zzadmVar = (zzadm) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar = this.zza;
                int iZzB = zzabvVar.zzB() + zzabvVar.zzn();
                do {
                    zzadmVar.zze(zzabvVar.zzf());
                } while (zzabvVar.zzB() < iZzB);
                zzR(iZzB);
                return;
            }
            do {
                zzabv zzabvVar2 = this.zza;
                zzadmVar.zze(zzabvVar2.zzf());
                if (zzabvVar2.zzA()) {
                    return;
                } else {
                    iZza2 = zzabvVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.e();
                    return;
                }
                zzabv zzabvVar3 = this.zza;
                int iZzB2 = zzabvVar3.zzB() + zzabvVar3.zzn();
                do {
                    list.add(Long.valueOf(zzabvVar3.zzf()));
                } while (zzabvVar3.zzB() < iZzB2);
                zzR(iZzB2);
                return;
            }
            do {
                zzabv zzabvVar4 = this.zza;
                list.add(Long.valueOf(zzabvVar4.zzf()));
                if (zzabvVar4.zzA()) {
                    return;
                } else {
                    iZza = zzabvVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }
}
