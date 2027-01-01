package com.google.android.gms.internal.measurement;

import defpackage.zg0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjl implements zzmf {
    private final zzjk zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzjl(zzjk zzjkVar) {
        zzjk zzjkVar2 = (zzjk) zzkj.zza(zzjkVar, "input");
        this.zza = zzjkVar2;
        zzjkVar2.zzc = this;
    }

    private final Object zza(zzng zzngVar, Class<?> cls, zzjt zzjtVar) throws IOException {
        switch (zzjo.zza[zzngVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(zzs());
            case 2:
                return zzp();
            case 3:
                return Double.valueOf(zza());
            case 4:
                return Integer.valueOf(zze());
            case 5:
                return Integer.valueOf(zzf());
            case 6:
                return Long.valueOf(zzk());
            case 7:
                return Float.valueOf(zzb());
            case 8:
                return Integer.valueOf(zzg());
            case 9:
                return Long.valueOf(zzl());
            case 10:
                zzb(2);
                return zzb(zzma.zza().zza((Class) cls), zzjtVar);
            case 11:
                return Integer.valueOf(zzh());
            case 12:
                return Long.valueOf(zzm());
            case 13:
                return Integer.valueOf(zzi());
            case 14:
                return Long.valueOf(zzn());
            case 15:
                return zzr();
            case 16:
                return Integer.valueOf(zzj());
            case 17:
                return Long.valueOf(zzo());
            default:
                zg0.p("unsupported field type.");
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final <T> void zzb(List<T> list, zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        int iZzi;
        int i2 = this.zzb;
        if ((i2 & 7) != 2) {
            throw zzkp.zza();
        }
        do {
            list.add(zzb(zzmeVar, zzjtVar));
            if (this.zza.zzt() || this.zzd != 0) {
                return;
            } else {
                iZzi = this.zza.zzi();
            }
        } while (iZzi == i2);
        this.zzd = iZzi;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzc(List<Double> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzjs;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    list.add(Double.valueOf(this.zza.zza()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzj = this.zza.zzj();
            zzd(iZzj);
            int iZzc = this.zza.zzc() + iZzj;
            do {
                list.add(Double.valueOf(this.zza.zza()));
            } while (this.zza.zzc() < iZzc);
            return;
        }
        zzjs zzjsVar = (zzjs) list;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                zzjsVar.zza(this.zza.zza());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzj2 = this.zza.zzj();
        zzd(iZzj2);
        int iZzc2 = this.zza.zzc() + iZzj2;
        do {
            zzjsVar.zza(this.zza.zza());
        } while (this.zza.zzc() < iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzd(List<Integer> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkh;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzd()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Integer.valueOf(this.zza.zzd()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzkhVar.zzd(this.zza.zzd());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzkhVar.zzd(this.zza.zzd());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zze(List<Integer> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkh;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iZzj = this.zza.zzj();
                zzc(iZzj);
                int iZzc = this.zza.zzc() + iZzj;
                do {
                    list.add(Integer.valueOf(this.zza.zze()));
                } while (this.zza.zzc() < iZzc);
                return;
            }
            if (i3 != 5) {
                throw zzkp.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zze()));
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi = this.zza.zzi();
                }
            } while (iZzi == this.zzb);
            this.zzd = iZzi;
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iZzj2 = this.zza.zzj();
            zzc(iZzj2);
            int iZzc2 = this.zza.zzc() + iZzj2;
            do {
                zzkhVar.zzd(this.zza.zze());
            } while (this.zza.zzc() < iZzc2);
            return;
        }
        if (i4 != 5) {
            throw zzkp.zza();
        }
        do {
            zzkhVar.zzd(this.zza.zze());
            if (this.zza.zzt()) {
                return;
            } else {
                iZzi2 = this.zza.zzi();
            }
        } while (iZzi2 == this.zzb);
        this.zzd = iZzi2;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzf(List<Long> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzlb;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzk()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzj = this.zza.zzj();
            zzd(iZzj);
            int iZzc = this.zza.zzc() + iZzj;
            do {
                list.add(Long.valueOf(this.zza.zzk()));
            } while (this.zza.zzc() < iZzc);
            return;
        }
        zzlb zzlbVar = (zzlb) list;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                zzlbVar.zza(this.zza.zzk());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzj2 = this.zza.zzj();
        zzd(iZzj2);
        int iZzc2 = this.zza.zzc() + iZzj2;
        do {
            zzlbVar.zza(this.zza.zzk());
        } while (this.zza.zzc() < iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzg(List<Float> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkc;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iZzj = this.zza.zzj();
                zzc(iZzj);
                int iZzc = this.zza.zzc() + iZzj;
                do {
                    list.add(Float.valueOf(this.zza.zzb()));
                } while (this.zza.zzc() < iZzc);
                return;
            }
            if (i3 != 5) {
                throw zzkp.zza();
            }
            do {
                list.add(Float.valueOf(this.zza.zzb()));
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi = this.zza.zzi();
                }
            } while (iZzi == this.zzb);
            this.zzd = iZzi;
            return;
        }
        zzkc zzkcVar = (zzkc) list;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iZzj2 = this.zza.zzj();
            zzc(iZzj2);
            int iZzc2 = this.zza.zzc() + iZzj2;
            do {
                zzkcVar.zza(this.zza.zzb());
            } while (this.zza.zzc() < iZzc2);
            return;
        }
        if (i4 != 5) {
            throw zzkp.zza();
        }
        do {
            zzkcVar.zza(this.zza.zzb());
            if (this.zza.zzt()) {
                return;
            } else {
                iZzi2 = this.zza.zzi();
            }
        } while (iZzi2 == this.zzb);
        this.zzd = iZzi2;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzh(List<Integer> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkh;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzf()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Integer.valueOf(this.zza.zzf()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzkhVar.zzd(this.zza.zzf());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzkhVar.zzd(this.zza.zzf());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzi(List<Long> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzlb;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzl()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Long.valueOf(this.zza.zzl()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzlb zzlbVar = (zzlb) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzlbVar.zza(this.zza.zzl());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzlbVar.zza(this.zza.zzl());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzj(List<Integer> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkh;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iZzj = this.zza.zzj();
                zzc(iZzj);
                int iZzc = this.zza.zzc() + iZzj;
                do {
                    list.add(Integer.valueOf(this.zza.zzg()));
                } while (this.zza.zzc() < iZzc);
                return;
            }
            if (i3 != 5) {
                throw zzkp.zza();
            }
            do {
                list.add(Integer.valueOf(this.zza.zzg()));
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi = this.zza.zzi();
                }
            } while (iZzi == this.zzb);
            this.zzd = iZzi;
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iZzj2 = this.zza.zzj();
            zzc(iZzj2);
            int iZzc2 = this.zza.zzc() + iZzj2;
            do {
                zzkhVar.zzd(this.zza.zzg());
            } while (this.zza.zzc() < iZzc2);
            return;
        }
        if (i4 != 5) {
            throw zzkp.zza();
        }
        do {
            zzkhVar.zzd(this.zza.zzg());
            if (this.zza.zzt()) {
                return;
            } else {
                iZzi2 = this.zza.zzi();
            }
        } while (iZzi2 == this.zzb);
        this.zzd = iZzi2;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzk(List<Long> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzlb;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    list.add(Long.valueOf(this.zza.zzn()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzj = this.zza.zzj();
            zzd(iZzj);
            int iZzc = this.zza.zzc() + iZzj;
            do {
                list.add(Long.valueOf(this.zza.zzn()));
            } while (this.zza.zzc() < iZzc);
            return;
        }
        zzlb zzlbVar = (zzlb) list;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                zzlbVar.zza(this.zza.zzn());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzj2 = this.zza.zzj();
        zzd(iZzj2);
        int iZzc2 = this.zza.zzc() + iZzj2;
        do {
            zzlbVar.zza(this.zza.zzn());
        } while (this.zza.zzc() < iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzl(List<Integer> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkh;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzh()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Integer.valueOf(this.zza.zzh()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzkhVar.zzd(this.zza.zzh());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzkhVar.zzd(this.zza.zzh());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzm(List<Long> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzlb;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzo()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Long.valueOf(this.zza.zzo()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzlb zzlbVar = (zzlb) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzlbVar.zza(this.zza.zzo());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzlbVar.zza(this.zza.zzo());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final long zzn() throws IOException {
        zzb(0);
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final long zzo() throws IOException {
        zzb(0);
        return this.zza.zzp();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzp(List<Integer> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzkh;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Integer.valueOf(this.zza.zzj()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Integer.valueOf(this.zza.zzj()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzkh zzkhVar = (zzkh) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzkhVar.zzd(this.zza.zzj());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzkhVar.zzd(this.zza.zzj());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzq(List<Long> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zzlb;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Long.valueOf(this.zza.zzp()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 != 2) {
                throw zzkp.zza();
            }
            int iZzc = this.zza.zzc() + this.zza.zzj();
            do {
                list.add(Long.valueOf(this.zza.zzp()));
            } while (this.zza.zzc() < iZzc);
            zza(iZzc);
            return;
        }
        zzlb zzlbVar = (zzlb) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zzlbVar.zza(this.zza.zzp());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 != 2) {
            throw zzkp.zza();
        }
        int iZzc2 = this.zza.zzc() + this.zza.zzj();
        do {
            zzlbVar.zza(this.zza.zzp());
        } while (this.zza.zzc() < iZzc2);
        zza(iZzc2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final String zzr() throws IOException {
        zzb(2);
        return this.zza.zzs();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final boolean zzs() throws IOException {
        zzb(0);
        return this.zza.zzu();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final boolean zzt() throws IOException {
        int i2;
        if (this.zza.zzt() || (i2 = this.zzb) == this.zzc) {
            return false;
        }
        return this.zza.zzd(i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzn(List<String> list) throws IOException {
        zza(list, false);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzo(List<String> list) throws IOException {
        zza(list, true);
    }

    private final <T> T zzb(zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        T tZza = zzmeVar.zza();
        zzd(tZza, zzmeVar, zzjtVar);
        zzmeVar.zzd(tZza);
        return tZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final <T> void zzb(T t, zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        zzb(2);
        zzd(t, zzmeVar, zzjtVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zzb(List<zziy> list) throws IOException {
        int iZzi;
        if ((this.zzb & 7) == 2) {
            do {
                list.add(zzp());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi = this.zza.zzi();
                }
            } while (iZzi == this.zzb);
            this.zzd = iZzi;
            return;
        }
        throw zzkp.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final float zzb() throws IOException {
        zzb(5);
        return this.zza.zzb();
    }

    private final void zzb(int i2) throws IOException {
        if ((this.zzb & 7) != i2) {
            throw zzkp.zza();
        }
    }

    private final <T> void zzd(T t, zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        int iZzj = this.zza.zzj();
        this.zza.zzv();
        int iZza = this.zza.zza(iZzj);
        this.zza.zza++;
        zzmeVar.zza(t, this, zzjtVar);
        this.zza.zzb(0);
        zzjk zzjkVar = this.zza;
        zzjkVar.zza--;
        zzjkVar.zzc(iZza);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzh() throws IOException {
        zzb(5);
        return this.zza.zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzi() throws IOException {
        zzb(0);
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final long zzl() throws IOException {
        zzb(0);
        return this.zza.zzl();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final long zzm() throws IOException {
        zzb(1);
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final zziy zzp() throws IOException {
        zzb(2);
        return this.zza.zzq();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final String zzq() throws IOException {
        zzb(2);
        return this.zza.zzr();
    }

    private final <T> void zzc(T t, zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        int i2 = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        try {
            zzmeVar.zza(t, this, zzjtVar);
            if (this.zzb == this.zzc) {
                this.zzc = i2;
                return;
            }
            throw zzkp.zzg();
        } catch (Throwable th) {
            this.zzc = i2;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzf() throws IOException {
        zzb(5);
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final long zzk() throws IOException {
        zzb(1);
        return this.zza.zzk();
    }

    public static zzjl zza(zzjk zzjkVar) {
        zzjl zzjlVar = zzjkVar.zzc;
        return zzjlVar != null ? zzjlVar : new zzjl(zzjkVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zze() throws IOException {
        zzb(0);
        return this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzg() throws IOException {
        zzb(0);
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzj() throws IOException {
        zzb(0);
        return this.zza.zzj();
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final double zza() throws IOException {
        zzb(1);
        return this.zza.zza();
    }

    private final <T> T zza(zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        T tZza = zzmeVar.zza();
        zzc(tZza, zzmeVar, zzjtVar);
        zzmeVar.zzd(tZza);
        return tZza;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzd() {
        return this.zzb;
    }

    private static void zzd(int i2) throws IOException {
        if ((i2 & 7) != 0) {
            throw zzkp.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final <T> void zza(T t, zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        zzb(3);
        zzc(t, zzmeVar, zzjtVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final int zzc() throws IOException {
        int i2 = this.zzd;
        if (i2 != 0) {
            this.zzb = i2;
            this.zzd = 0;
        } else {
            this.zzb = this.zza.zzi();
        }
        int i3 = this.zzb;
        if (i3 == 0 || i3 == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return i3 >>> 3;
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    public final void zza(List<Boolean> list) throws IOException {
        int iZzi;
        int iZzi2;
        boolean z = list instanceof zziw;
        int i2 = this.zzb;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    list.add(Boolean.valueOf(this.zza.zzu()));
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi = this.zza.zzi();
                    }
                } while (iZzi == this.zzb);
                this.zzd = iZzi;
                return;
            }
            if (i3 == 2) {
                int iZzc = this.zza.zzc() + this.zza.zzj();
                do {
                    list.add(Boolean.valueOf(this.zza.zzu()));
                } while (this.zza.zzc() < iZzc);
                zza(iZzc);
                return;
            }
            throw zzkp.zza();
        }
        zziw zziwVar = (zziw) list;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                zziwVar.zza(this.zza.zzu());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi2 = this.zza.zzi();
                }
            } while (iZzi2 == this.zzb);
            this.zzd = iZzi2;
            return;
        }
        if (i4 == 2) {
            int iZzc2 = this.zza.zzc() + this.zza.zzj();
            do {
                zziwVar.zza(this.zza.zzu());
            } while (this.zza.zzc() < iZzc2);
            zza(iZzc2);
            return;
        }
        throw zzkp.zza();
    }

    private static void zzc(int i2) throws IOException {
        if ((i2 & 3) != 0) {
            throw zzkp.zzg();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmf
    @Deprecated
    public final <T> void zza(List<T> list, zzme<T> zzmeVar, zzjt zzjtVar) throws IOException {
        int iZzi;
        int i2 = this.zzb;
        if ((i2 & 7) == 3) {
            do {
                list.add(zza(zzmeVar, zzjtVar));
                if (this.zza.zzt() || this.zzd != 0) {
                    return;
                } else {
                    iZzi = this.zza.zzi();
                }
            } while (iZzi == i2);
            this.zzd = iZzi;
            return;
        }
        throw zzkp.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzmf
    public final <K, V> void zza(Map<K, V> map, zzlh<K, V> zzlhVar, zzjt zzjtVar) throws IOException {
        zzb(2);
        int iZza = this.zza.zza(this.zza.zzj());
        Object objZza = zzlhVar.zzb;
        Object objZza2 = zzlhVar.zzd;
        while (true) {
            try {
                int iZzc = zzc();
                if (iZzc == Integer.MAX_VALUE || this.zza.zzt()) {
                    break;
                }
                if (iZzc == 1) {
                    objZza = zza(zzlhVar.zza, (Class<?>) null, (zzjt) null);
                } else if (iZzc != 2) {
                    try {
                        if (!zzt()) {
                            throw new zzkp("Unable to parse map entry.");
                        }
                    } catch (zzko unused) {
                        if (!zzt()) {
                            throw new zzkp("Unable to parse map entry.");
                        }
                    }
                } else {
                    objZza2 = zza(zzlhVar.zzc, zzlhVar.zzd.getClass(), zzjtVar);
                }
            } catch (Throwable th) {
                this.zza.zzc(iZza);
                throw th;
            }
        }
        map.put(objZza, objZza2);
        this.zza.zzc(iZza);
    }

    private final void zza(List<String> list, boolean z) throws IOException {
        int iZzi;
        int iZzi2;
        if ((this.zzb & 7) == 2) {
            if ((list instanceof zzkx) && !z) {
                zzkx zzkxVar = (zzkx) list;
                do {
                    zzkxVar.zza(zzp());
                    if (this.zza.zzt()) {
                        return;
                    } else {
                        iZzi2 = this.zza.zzi();
                    }
                } while (iZzi2 == this.zzb);
                this.zzd = iZzi2;
                return;
            }
            do {
                list.add(z ? zzr() : zzq());
                if (this.zza.zzt()) {
                    return;
                } else {
                    iZzi = this.zza.zzi();
                }
            } while (iZzi == this.zzb);
            this.zzd = iZzi;
            return;
        }
        throw zzkp.zza();
    }

    private final void zza(int i2) throws IOException {
        if (this.zza.zzc() != i2) {
            throw zzkp.zzi();
        }
    }
}
