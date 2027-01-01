package com.google.android.gms.internal.measurement;

import defpackage.j2b;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzls<T> implements zzme<T> {
    private final zzlm zza;
    private final zzmu<?, ?> zzb;
    private final boolean zzc;
    private final zzjv<?> zzd;

    private zzls(zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlm zzlmVar) {
        this.zzb = zzmuVar;
        this.zzc = zzjvVar.zza(zzlmVar);
        this.zzd = zzjvVar;
        this.zza = zzlmVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1 A[EDGE_INSN: B:58:0x00a1->B:35:0x00a1 BREAK  A[LOOP:1: B:18:0x0059->B:63:0x0059], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, byte[] bArr, int i2, int i3, zzit zzitVar) throws IOException {
        int iZzc;
        zzkg zzkgVar = (zzkg) t;
        zzmx zzmxVarZzd = zzkgVar.zzb;
        if (zzmxVarZzd == zzmx.zzc()) {
            zzmxVarZzd = zzmx.zzd();
            zzkgVar.zzb = zzmxVarZzd;
        }
        zzmx zzmxVar = zzmxVarZzd;
        ((zzkg.zzb) t).zza();
        zzkg.zzd zzdVar = null;
        while (i2 < i3) {
            int iZzc2 = zziu.zzc(bArr, i2, zzitVar);
            int i4 = zzitVar.zza;
            if (i4 == 11) {
                byte[] bArr2 = bArr;
                int i5 = i3;
                zzit zzitVar2 = zzitVar;
                int i6 = 0;
                zziy zziyVar = null;
                while (true) {
                    if (iZzc2 >= i5) {
                        iZzc = iZzc2;
                        break;
                    }
                    iZzc = zziu.zzc(bArr2, iZzc2, zzitVar2);
                    int i7 = zzitVar2.zza;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 == 2) {
                        if (i9 != 0) {
                            if (i7 != 12) {
                                break;
                                break;
                            }
                            iZzc2 = zziu.zza(i7, bArr2, iZzc, i5, zzitVar2);
                        } else {
                            iZzc2 = zziu.zzc(bArr2, iZzc, zzitVar2);
                            i6 = zzitVar2.zza;
                            zzdVar = (zzkg.zzd) this.zzd.zza(zzitVar2.zzd, this.zza, i6);
                        }
                    } else {
                        if (i8 == 3) {
                            if (zzdVar != null) {
                                zzma.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i9 == 2) {
                                iZzc2 = zziu.zza(bArr2, iZzc, zzitVar2);
                                zziyVar = (zziy) zzitVar2.zzc;
                            }
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            iZzc2 = zziu.zza(i7, bArr2, iZzc, i5, zzitVar2);
                        }
                    }
                }
                if (zziyVar != null) {
                    zzmxVar.zza((i6 << 3) | 2, zziyVar);
                }
                i2 = iZzc;
                bArr = bArr2;
                i3 = i5;
                zzitVar = zzitVar2;
            } else if ((i4 & 7) == 2) {
                zzdVar = (zzkg.zzd) this.zzd.zza(zzitVar.zzd, this.zza, i4 >>> 3);
                if (zzdVar != null) {
                    zzma.zza();
                    throw new NoSuchMethodError();
                }
                i2 = zziu.zza(i4, bArr, iZzc2, i3, zzmxVar, zzitVar);
            } else {
                i2 = zziu.zza(i4, bArr, iZzc2, i3, zzitVar);
            }
        }
        if (i2 != i3) {
            throw zzkp.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zzb(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t).equals(this.zzd.zza(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zzd(T t) {
        this.zzb.zzf(t);
        this.zzd.zzc(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final boolean zze(T t) {
        return this.zzd.zza(t).zzg();
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t).hashCode() : iHashCode;
    }

    public static <T> zzls<T> zza(zzmu<?, ?> zzmuVar, zzjv<?> zzjvVar, zzlm zzlmVar) {
        return new zzls<>(zzmuVar, zzjvVar, zzlmVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final T zza() {
        zzlm zzlmVar = this.zza;
        if (zzlmVar instanceof zzkg) {
            return (T) ((zzkg) zzlmVar).zzci();
        }
        return (T) zzlmVar.zzcm().zzak();
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, T t2) {
        zzmg.zza(this.zzb, t, t2);
        if (this.zzc) {
            zzmg.zza(this.zzd, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:0: B:47:0x000c->B:55:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, zzmf zzmfVar, zzjt zzjtVar) throws IOException {
        boolean zZzt;
        zzmu<?, ?> zzmuVar = this.zzb;
        zzjv<?> zzjvVar = this.zzd;
        Object objZzc = zzmuVar.zzc(t);
        zzjw<T> zzjwVarZzb = zzjvVar.zzb(t);
        while (zzmfVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzmfVar.zzd();
                int iZzj = 0;
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzjvVar.zza(zzjtVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzjvVar.zza(zzmfVar, objZza, zzjtVar, zzjwVarZzb);
                        } else {
                            zZzt = zzmuVar.zza(objZzc, zzmfVar, 0);
                        }
                    } else {
                        zZzt = zzmfVar.zzt();
                    }
                    if (!zZzt) {
                        zzmuVar.zzb(t, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    zziy zziyVarZzp = null;
                    while (zzmfVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzmfVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzmfVar.zzj();
                            objZza2 = zzjvVar.zza(zzjtVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzjvVar.zza(zzmfVar, objZza2, zzjtVar, zzjwVarZzb);
                            } else {
                                zziyVarZzp = zzmfVar.zzp();
                            }
                        } else if (iZzd2 == 12 || !zzmfVar.zzt()) {
                            break;
                        }
                    }
                    if (zzmfVar.zzd() != 12) {
                        throw zzkp.zzb();
                    }
                    if (zziyVarZzp != null) {
                        if (objZza2 != null) {
                            zzjvVar.zza(zziyVarZzp, objZza2, zzjtVar, zzjwVarZzb);
                        } else {
                            zzmuVar.zza(objZzc, iZzj, zziyVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (!zZzt) {
                    zzmuVar.zzb(t, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzmuVar.zzb(t, objZzc);
                throw th;
            }
        }
        zzmuVar.zzb(t, objZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final int zza(T t) {
        zzmu<?, ?> zzmuVar = this.zzb;
        int iZzb = zzmuVar.zzb(zzmuVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zza(t).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzme
    public final void zza(T t, zznl zznlVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzjy zzjyVar = (zzjy) entry.getKey();
            if (zzjyVar.zzc() == zznj.MESSAGE && !zzjyVar.zze() && !zzjyVar.zzd()) {
                if (entry instanceof zzkt) {
                    zznlVar.zza(zzjyVar.zza(), (Object) ((zzkt) entry).zza().zzb());
                } else {
                    zznlVar.zza(zzjyVar.zza(), entry.getValue());
                }
            } else {
                j2b.h("Found invalid MessageSet item.");
                return;
            }
        }
        zzmu<?, ?> zzmuVar = this.zzb;
        zzmuVar.zza(zzmuVar.zzd(t), zznlVar);
    }
}
