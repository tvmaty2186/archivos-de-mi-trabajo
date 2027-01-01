package com.google.android.gms.internal.ads;

import defpackage.x7c;
import defpackage.zg0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzigc {
    private final zzigb zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzigc(zzigb zzigbVar) {
        zzigbVar.getClass();
        this.zza = zzigbVar;
        zzigbVar.zzd = this;
    }

    private final void zzQ(int i2) throws IOException {
        if ((this.zzb & 7) == i2) {
            return;
        }
        x7c.q();
    }

    private final void zzR(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzigb zzigbVar = this.zza;
        int iZzw = zzigbVar.zzw();
        zzigbVar.zzK();
        int iZzB = zzigbVar.zzB(iZzw);
        zzigbVar.zza++;
        zziizVar.zzg(obj, this, zzigmVar);
        zzigbVar.zzb(0);
        zzigbVar.zza--;
        if (zzigbVar.zzD() == 0) {
            zzigbVar.zzC(iZzB);
        } else {
            x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final Object zzS(zziiz zziizVar, zzigm zzigmVar) throws IOException {
        Object objZza = zziizVar.zza();
        zzR(objZza, zziizVar, zzigmVar);
        zziizVar.zzk(objZza);
        return objZza;
    }

    private final void zzT(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzigb zzigbVar = this.zza;
        zzigbVar.zzK();
        int i2 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        zzigbVar.zzb++;
        try {
            zziizVar.zzg(obj, this, zzigmVar);
            if (this.zzb != this.zzc) {
                throw new zzihu("Failed to parse the message.");
            }
            this.zza.zzb--;
            this.zzc = i2;
        } catch (Throwable th) {
            this.zza.zzb--;
            this.zzc = i2;
            throw th;
        }
    }

    private final Object zzU(zzijx zzijxVar, Class cls, zzigm zzigmVar) throws IOException {
        zzijx zzijxVar2 = zzijx.zza;
        switch (zzijxVar.ordinal()) {
            case 0:
                return Double.valueOf(zze());
            case 1:
                return Float.valueOf(zzf());
            case 2:
                return Long.valueOf(zzh());
            case 3:
                return Long.valueOf(zzg());
            case 4:
                return Integer.valueOf(zzi());
            case 5:
                return Long.valueOf(zzj());
            case 6:
                return Integer.valueOf(zzk());
            case 7:
                return Boolean.valueOf(zzl());
            case 8:
                return zzn();
            case 9:
            default:
                zg0.p("unsupported field type.");
                return null;
            case 10:
                zzQ(2);
                return zzS(zziis.zza().zzb(cls), zzigmVar);
            case 11:
                return zzq();
            case 12:
                return Integer.valueOf(zzr());
            case 13:
                return Integer.valueOf(zzs());
            case 14:
                return Integer.valueOf(zzt());
            case 15:
                return Long.valueOf(zzu());
            case 16:
                return Integer.valueOf(zzv());
            case 17:
                return Long.valueOf(zzw());
        }
    }

    private final void zzV(int i2) throws IOException {
        if (this.zza.zzF() == i2) {
            return;
        }
        x7c.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    private static final void zzW(int i2) throws IOException {
        if ((i2 & 3) == 0) {
            return;
        }
        x7c.v("Failed to parse the message.");
    }

    private static final void zzX(int i2) throws IOException {
        if ((i2 & 7) == 0) {
            return;
        }
        x7c.v("Failed to parse the message.");
    }

    public static zzigc zza(zzigb zzigbVar) {
        Object obj = zzigbVar.zzd;
        return obj != null ? (zzigc) obj : new zzigc(zzigbVar);
    }

    public final void zzA(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zziia;
        int i2 = this.zzb;
        if (z) {
            zziia zziiaVar = (zziia) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zziiaVar.zzd(zzigbVar.zzg());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzg());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Long.valueOf(zzigbVar3.zzg()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzg()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzB(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzihd;
        int i2 = this.zzb;
        if (z) {
            zzihd zzihdVar = (zzihd) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzh());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzh());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzh()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzh()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzC(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zziia;
        int i2 = this.zzb;
        if (z) {
            zziia zziiaVar = (zziia) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzo = zzigbVar.zzo();
                zzX(iZzo);
                int iZzF = zzigbVar.zzF() + iZzo;
                do {
                    zziiaVar.zzd(zzigbVar.zzi());
                } while (zzigbVar.zzF() < iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzi());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzo2 = zzigbVar3.zzo();
                zzX(iZzo2);
                int iZzF2 = zzigbVar3.zzF() + iZzo2;
                do {
                    list.add(Long.valueOf(zzigbVar3.zzi()));
                } while (zzigbVar3.zzF() < iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzi()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzD(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzihd;
        int i2 = this.zzb;
        if (z) {
            zzihd zzihdVar = (zzihd) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzigb zzigbVar = this.zza;
                int iZzo = zzigbVar.zzo();
                zzW(iZzo);
                int iZzF = zzigbVar.zzF() + iZzo;
                do {
                    zzihdVar.zzi(zzigbVar.zzj());
                } while (zzigbVar.zzF() < iZzF);
                return;
            }
            if (i3 != 5) {
                x7c.q();
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzj());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzigb zzigbVar3 = this.zza;
                int iZzo2 = zzigbVar3.zzo();
                zzW(iZzo2);
                int iZzF2 = zzigbVar3.zzF() + iZzo2;
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzj()));
                } while (zzigbVar3.zzF() < iZzF2);
                return;
            }
            if (i4 != 5) {
                x7c.q();
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzj()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzE(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzifn;
        int i2 = this.zzb;
        if (z) {
            zzifn zzifnVar = (zzifn) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzifnVar.zzg(zzigbVar.zzk());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzifnVar.zzg(zzigbVar2.zzk());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Boolean.valueOf(zzigbVar3.zzk()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Boolean.valueOf(zzigbVar4.zzk()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzF(List list, boolean z) throws IOException {
        int iZza;
        int iZza2;
        if ((this.zzb & 7) != 2) {
            x7c.q();
            return;
        }
        if ((list instanceof zzihx) && !z) {
            zzihx zzihxVar = (zzihx) list;
            do {
                zzq();
                zzihxVar.zzb();
                zzigb zzigbVar = this.zza;
                if (zzigbVar.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            do {
                list.add(z ? zzn() : zzm());
                zzigb zzigbVar2 = this.zza;
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar2.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzG(List list, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        int iZza;
        int i2 = this.zzb;
        if ((i2 & 7) != 2) {
            x7c.q();
            return;
        }
        do {
            list.add(zzS(zziizVar, zzigmVar));
            zzigb zzigbVar = this.zza;
            if (zzigbVar.zzE() || this.zzd != 0) {
                return;
            } else {
                iZza = zzigbVar.zza();
            }
        } while (iZza == i2);
        this.zzd = iZza;
    }

    @Deprecated
    public final void zzH(List list, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        int iZza;
        int i2 = this.zzb;
        if ((i2 & 7) != 3) {
            x7c.q();
            return;
        }
        do {
            Object objZza = zziizVar.zza();
            zzT(objZza, zziizVar, zzigmVar);
            zziizVar.zzk(objZza);
            list.add(objZza);
            zzigb zzigbVar = this.zza;
            if (zzigbVar.zzE() || this.zzd != 0) {
                return;
            } else {
                iZza = zzigbVar.zza();
            }
        } while (iZza == i2);
        this.zzd = iZza;
    }

    public final void zzI(List list) throws IOException {
        int iZza;
        if ((this.zzb & 7) != 2) {
            x7c.q();
            return;
        }
        do {
            list.add(zzq());
            zzigb zzigbVar = this.zza;
            if (zzigbVar.zzE()) {
                return;
            } else {
                iZza = zzigbVar.zza();
            }
        } while (iZza == this.zzb);
        this.zzd = iZza;
    }

    public final void zzJ(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzihd;
        int i2 = this.zzb;
        if (z) {
            zzihd zzihdVar = (zzihd) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzo());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzo());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzo()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzo()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzK(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzihd;
        int i2 = this.zzb;
        if (z) {
            zzihd zzihdVar = (zzihd) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzp());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzp());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzp()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzp()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzL(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzihd;
        int i2 = this.zzb;
        if (z) {
            zzihd zzihdVar = (zzihd) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzigb zzigbVar = this.zza;
                int iZzo = zzigbVar.zzo();
                zzW(iZzo);
                int iZzF = zzigbVar.zzF() + iZzo;
                do {
                    zzihdVar.zzi(zzigbVar.zzq());
                } while (zzigbVar.zzF() < iZzF);
                return;
            }
            if (i3 != 5) {
                x7c.q();
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzq());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzigb zzigbVar3 = this.zza;
                int iZzo2 = zzigbVar3.zzo();
                zzW(iZzo2);
                int iZzF2 = zzigbVar3.zzF() + iZzo2;
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzq()));
                } while (zzigbVar3.zzF() < iZzF2);
                return;
            }
            if (i4 != 5) {
                x7c.q();
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzq()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzM(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zziia;
        int i2 = this.zzb;
        if (z) {
            zziia zziiaVar = (zziia) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzo = zzigbVar.zzo();
                zzX(iZzo);
                int iZzF = zzigbVar.zzF() + iZzo;
                do {
                    zziiaVar.zzd(zzigbVar.zzr());
                } while (zzigbVar.zzF() < iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzr());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzo2 = zzigbVar3.zzo();
                zzX(iZzo2);
                int iZzF2 = zzigbVar3.zzF() + iZzo2;
                do {
                    list.add(Long.valueOf(zzigbVar3.zzr()));
                } while (zzigbVar3.zzF() < iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzr()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzN(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzihd;
        int i2 = this.zzb;
        if (z) {
            zzihd zzihdVar = (zzihd) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zzihdVar.zzi(zzigbVar.zzs());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzihdVar.zzi(zzigbVar2.zzs());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Integer.valueOf(zzigbVar3.zzs()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Integer.valueOf(zzigbVar4.zzs()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzO(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zziia;
        int i2 = this.zzb;
        if (z) {
            zziia zziiaVar = (zziia) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zziiaVar.zzd(zzigbVar.zzt());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzt());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Long.valueOf(zzigbVar3.zzt()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzt()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzP(Map map, zziib zziibVar, zzigm zzigmVar) throws IOException {
        zzQ(2);
        zzigb zzigbVar = this.zza;
        int iZzB = zzigbVar.zzB(zzigbVar.zzo());
        Object objZzU = zziibVar.zzb;
        Object obj = zziibVar.zzd;
        Object objZzU2 = obj;
        while (true) {
            try {
                int iZzb = zzb();
                if (iZzb == Integer.MAX_VALUE || zzigbVar.zzE()) {
                    break;
                }
                if (iZzb == 1) {
                    objZzU = zzU(zziibVar.zza, null, null);
                } else if (iZzb != 2) {
                    try {
                        if (!zzd()) {
                            throw new zzihu("Unable to parse map entry.");
                        }
                    } catch (zziht e) {
                        if (!zzd()) {
                            throw new zzihu("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objZzU2 = zzU(zziibVar.zzc, obj.getClass(), zzigmVar);
                }
            } catch (Throwable th) {
                this.zza.zzC(iZzB);
                throw th;
            }
        }
        map.put(objZzU, objZzU2);
        zzigb zzigbVar2 = this.zza;
        if (zzigbVar2.zzD() != 0) {
            throw new zzihu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzigbVar2.zzC(iZzB);
    }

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

    public final int zzc() {
        return this.zzb;
    }

    public final boolean zzd() throws IOException {
        int i2;
        zzigb zzigbVar = this.zza;
        if (zzigbVar.zzE() || (i2 = this.zzb) == this.zzc) {
            return false;
        }
        return zzigbVar.zzc(i2);
    }

    public final double zze() throws IOException {
        zzQ(1);
        return this.zza.zzd();
    }

    public final float zzf() throws IOException {
        zzQ(5);
        return this.zza.zze();
    }

    public final long zzg() throws IOException {
        zzQ(0);
        return this.zza.zzf();
    }

    public final long zzh() throws IOException {
        zzQ(0);
        return this.zza.zzg();
    }

    public final int zzi() throws IOException {
        zzQ(0);
        return this.zza.zzh();
    }

    public final long zzj() throws IOException {
        zzQ(1);
        return this.zza.zzi();
    }

    public final int zzk() throws IOException {
        zzQ(5);
        return this.zza.zzj();
    }

    public final boolean zzl() throws IOException {
        zzQ(0);
        return this.zza.zzk();
    }

    public final String zzm() throws IOException {
        zzQ(2);
        return this.zza.zzl();
    }

    public final String zzn() throws IOException {
        zzQ(2);
        return this.zza.zzm();
    }

    public final void zzo(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzQ(2);
        zzR(obj, zziizVar, zzigmVar);
    }

    public final void zzp(Object obj, zziiz zziizVar, zzigm zzigmVar) throws IOException {
        zzQ(3);
        zzT(obj, zziizVar, zzigmVar);
    }

    public final zzifx zzq() throws IOException {
        zzQ(2);
        return this.zza.zzn();
    }

    public final int zzr() throws IOException {
        zzQ(0);
        return this.zza.zzo();
    }

    public final int zzs() throws IOException {
        zzQ(0);
        return this.zza.zzp();
    }

    public final int zzt() throws IOException {
        zzQ(5);
        return this.zza.zzq();
    }

    public final long zzu() throws IOException {
        zzQ(1);
        return this.zza.zzr();
    }

    public final int zzv() throws IOException {
        zzQ(0);
        return this.zza.zzs();
    }

    public final long zzw() throws IOException {
        zzQ(0);
        return this.zza.zzt();
    }

    public final void zzx(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzigj;
        int i2 = this.zzb;
        if (z) {
            zzigj zzigjVar = (zzigj) list;
            int i3 = i2 & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzo = zzigbVar.zzo();
                zzX(iZzo);
                int iZzF = zzigbVar.zzF() + iZzo;
                do {
                    zzigjVar.zzg(zzigbVar.zzd());
                } while (zzigbVar.zzF() < iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzigjVar.zzg(zzigbVar2.zzd());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 1) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzo2 = zzigbVar3.zzo();
                zzX(iZzo2);
                int iZzF2 = zzigbVar3.zzF() + iZzo2;
                do {
                    list.add(Double.valueOf(zzigbVar3.zzd()));
                } while (zzigbVar3.zzF() < iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Double.valueOf(zzigbVar4.zzd()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzy(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zzigt;
        int i2 = this.zzb;
        if (z) {
            zzigt zzigtVar = (zzigt) list;
            int i3 = i2 & 7;
            if (i3 == 2) {
                zzigb zzigbVar = this.zza;
                int iZzo = zzigbVar.zzo();
                zzW(iZzo);
                int iZzF = zzigbVar.zzF() + iZzo;
                do {
                    zzigtVar.zzg(zzigbVar.zze());
                } while (zzigbVar.zzF() < iZzF);
                return;
            }
            if (i3 != 5) {
                x7c.q();
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zzigtVar.zzg(zzigbVar2.zze());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 == 2) {
                zzigb zzigbVar3 = this.zza;
                int iZzo2 = zzigbVar3.zzo();
                zzW(iZzo2);
                int iZzF2 = zzigbVar3.zzF() + iZzo2;
                do {
                    list.add(Float.valueOf(zzigbVar3.zze()));
                } while (zzigbVar3.zzF() < iZzF2);
                return;
            }
            if (i4 != 5) {
                x7c.q();
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Float.valueOf(zzigbVar4.zze()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }

    public final void zzz(List list) throws IOException {
        int iZza;
        int iZza2;
        boolean z = list instanceof zziia;
        int i2 = this.zzb;
        if (z) {
            zziia zziiaVar = (zziia) list;
            int i3 = i2 & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar = this.zza;
                int iZzF = zzigbVar.zzF() + zzigbVar.zzo();
                do {
                    zziiaVar.zzd(zzigbVar.zzf());
                } while (zzigbVar.zzF() < iZzF);
                zzV(iZzF);
                return;
            }
            do {
                zzigb zzigbVar2 = this.zza;
                zziiaVar.zzd(zzigbVar2.zzf());
                if (zzigbVar2.zzE()) {
                    return;
                } else {
                    iZza2 = zzigbVar2.zza();
                }
            } while (iZza2 == this.zzb);
        } else {
            int i4 = i2 & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    x7c.q();
                    return;
                }
                zzigb zzigbVar3 = this.zza;
                int iZzF2 = zzigbVar3.zzF() + zzigbVar3.zzo();
                do {
                    list.add(Long.valueOf(zzigbVar3.zzf()));
                } while (zzigbVar3.zzF() < iZzF2);
                zzV(iZzF2);
                return;
            }
            do {
                zzigb zzigbVar4 = this.zza;
                list.add(Long.valueOf(zzigbVar4.zzf()));
                if (zzigbVar4.zzE()) {
                    return;
                } else {
                    iZza = zzigbVar4.zza();
                }
            } while (iZza == this.zzb);
            iZza2 = iZza;
        }
        this.zzd = iZza2;
    }
}
