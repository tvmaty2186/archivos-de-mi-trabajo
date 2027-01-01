package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyq implements zzack, zzxh {
    final /* synthetic */ zzza zza;
    private final long zzb;
    private final Uri zzc;
    private final zzit zzd;
    private final zzyn zze;
    private final zzagr zzf;
    private final zzdt zzg;
    private final zzaho zzh;
    private volatile boolean zzi;
    private boolean zzj;
    private long zzk;
    private zzia zzl;

    @Nullable
    private zzaia zzm;
    private boolean zzn;

    public zzyq(zzza zzzaVar, Uri uri, zzhw zzhwVar, zzyn zzynVar, zzagr zzagrVar, zzdt zzdtVar) {
        Objects.requireNonNull(zzzaVar);
        this.zza = zzzaVar;
        this.zzc = uri;
        this.zzd = new zzit(zzhwVar);
        this.zze = zzynVar;
        this.zzf = zzagrVar;
        this.zzg = zzdtVar;
        this.zzh = new zzaho();
        this.zzj = true;
        this.zzb = zzxk.zza();
        this.zzl = zzi(0L, null);
    }

    private final zzia zzi(long j, @Nullable String str) {
        Map mapZzd = zzza.zzb;
        if (str != null && !str.startsWith("W/")) {
            zzgzd zzgzdVar = new zzgzd();
            zzgzdVar.zzb(mapZzd.entrySet());
            zzgzdVar.zza("If-Range", str);
            mapZzd = zzgzdVar.zzd();
        }
        zzhz zzhzVar = new zzhz();
        zzhzVar.zza(this.zzc);
        zzhzVar.zzc(j);
        zzhzVar.zzd(6);
        zzhzVar.zzb(mapZzd);
        return zzhzVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final void zza(zzey zzeyVar) {
        long jMax = !this.zzn ? this.zzk : Math.max(this.zza.zzJ(true), this.zzk);
        int iZzd = zzeyVar.zzd();
        zzaia zzaiaVar = this.zzm;
        zzaiaVar.getClass();
        zzaiaVar.zzc(zzeyVar, iZzd);
        zzaiaVar.zze(jMax, 1, iZzd, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzack
    public final void zzb() {
        this.zzi = true;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x022e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    @Override // com.google.android.gms.internal.ads.zzack
    public final void zzc() throws Throwable {
        int i2;
        long j;
        int i3;
        zzyn zzynVar;
        int i4;
        int i5;
        boolean z;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i6;
        zzj zzjVar;
        int iZzf;
        int i7;
        int i8 = 0;
        String str4 = null;
        for (int i9 = 0; i9 == 0 && !this.zzi; i9 = iZzf) {
            try {
                long j2 = this.zzh.zza;
                zzia zziaVarZzi = zzi(j2, str4);
                this.zzl = zziaVarZzi;
                zzit zzitVar = this.zzd;
                long jZzb = zzitVar.zzb(zziaVarZzi);
                if (this.zzi) {
                    zzyn zzynVar2 = this.zze;
                    if (zzynVar2.zzd() != -1) {
                        this.zzh.zza = zzynVar2.zzd();
                    }
                    zzhy.zza(this.zzd);
                    return;
                }
                List list = (List) zzitVar.zzj().get("ETag");
                str4 = (list == null || list.isEmpty()) ? null : (String) list.get(i8);
                if (jZzb != -1) {
                    jZzb += j2;
                    this.zza.zzI();
                }
                long j3 = jZzb;
                zzza zzzaVar = this.zza;
                Map mapZzj = zzitVar.zzj();
                List list2 = (List) mapZzj.get("icy-br");
                j = -1;
                if (list2 != null) {
                    try {
                        String str5 = (String) list2.get(i8);
                        try {
                            i4 = Integer.parseInt(str5) * 1000;
                            if (i4 > 0) {
                                i5 = i4;
                                z = true;
                            } else {
                                try {
                                    StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 17);
                                    sb.append("Invalid bitrate: ");
                                    sb.append(str5);
                                    zzeh.zzc("IcyHeaders", sb.toString());
                                    z = false;
                                    i5 = -1;
                                } catch (NumberFormatException unused) {
                                    zzeh.zzc("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str5)));
                                    i5 = i4;
                                    z = false;
                                }
                            }
                        } catch (NumberFormatException unused2) {
                            i4 = -1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        i2 = 0;
                        i3 = i2;
                        if (i3 != 1) {
                            zzynVar = this.zze;
                            if (zzynVar.zzd() != j) {
                                this.zzh.zza = zzynVar.zzd();
                            }
                        }
                        zzhy.zza(this.zzd);
                        throw th;
                    }
                } else {
                    z = false;
                    i5 = -1;
                }
                List list3 = (List) mapZzj.get("icy-genre");
                if (list3 != null) {
                    str = (String) list3.get(0);
                    z = true;
                } else {
                    str = null;
                }
                List list4 = (List) mapZzj.get("icy-name");
                if (list4 != null) {
                    str2 = (String) list4.get(0);
                    z = true;
                } else {
                    str2 = null;
                }
                List list5 = (List) mapZzj.get("icy-url");
                if (list5 != null) {
                    str3 = (String) list5.get(0);
                    z = true;
                } else {
                    str3 = null;
                }
                List list6 = (List) mapZzj.get("icy-pub");
                if (list6 != null) {
                    zEquals = ((String) list6.get(0)).equals("1");
                    z = true;
                } else {
                    zEquals = false;
                }
                List list7 = (List) mapZzj.get("icy-metaint");
                if (list7 != null) {
                    String str6 = (String) list7.get(0);
                    try {
                        i7 = Integer.parseInt(str6);
                        if (i7 > 0) {
                            i6 = i7;
                            z = true;
                        } else {
                            try {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 27);
                                sb2.append("Invalid metadata interval: ");
                                sb2.append(str6);
                                zzeh.zzc("IcyHeaders", sb2.toString());
                                i6 = -1;
                            } catch (NumberFormatException unused3) {
                                zzeh.zzc("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str6)));
                                i6 = i7;
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        i7 = -1;
                    }
                } else {
                    i6 = -1;
                }
                zzzaVar.zzQ(z ? new zzajv(i5, str, str2, str3, zEquals, i6) : null);
                zzit zzitVar2 = this.zzd;
                zzza zzzaVar2 = this.zza;
                if (zzzaVar2.zzP() == null || zzzaVar2.zzP().zzf == -1) {
                    zzjVar = zzitVar2;
                } else {
                    zzxi zzxiVar = new zzxi(zzitVar2, zzzaVar2.zzP().zzf, this);
                    zzaia zzaiaVarZzy = zzzaVar2.zzy();
                    this.zzm = zzaiaVarZzy;
                    zzaiaVarZzy.zzD(zzza.zzc);
                    zzjVar = zzxiVar;
                }
                zzyn zzynVar3 = this.zze;
                zzynVar3.zza(zzjVar, this.zzc, zzitVar2.zzj(), j2, j3, this.zzf);
                if (zzzaVar2.zzP() != null) {
                    zzynVar3.zzc();
                }
                if (this.zzj) {
                    zzynVar3.zze(j2, this.zzk);
                    i2 = 0;
                    try {
                        this.zzj = false;
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = i2;
                        if (i3 != 1) {
                            zzynVar = this.zze;
                            if (zzynVar.zzd() != j) {
                                this.zzh.zza = zzynVar.zzd();
                            }
                        }
                        zzhy.zza(this.zzd);
                        throw th;
                    }
                } else {
                    i2 = 0;
                }
                iZzf = i2;
                while (iZzf == 0) {
                    try {
                        if (this.zzi) {
                            iZzf = i2;
                            break;
                        }
                        try {
                            zzdt zzdtVar = this.zzg;
                            zzdtVar.zzc();
                            iZzf = zzynVar3.zzf(this.zzh);
                            long jZzd = zzynVar3.zzd();
                            if (jZzd > zzzaVar2.zzM() + j2) {
                                zzdtVar.zzb();
                                zzzaVar2.zzO().post(zzzaVar2.zzN());
                                j2 = jZzd;
                            }
                        } catch (InterruptedException unused5) {
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i3 = iZzf;
                        if (i3 != 1) {
                            zzynVar = this.zze;
                            if (zzynVar.zzd() != j) {
                                this.zzh.zza = zzynVar.zzd();
                            }
                        }
                        zzhy.zza(this.zzd);
                        throw th;
                    }
                }
                if (iZzf == 1) {
                    iZzf = i2;
                } else if (zzynVar3.zzd() != -1) {
                    this.zzh.zza = zzynVar3.zzd();
                }
                zzhy.zza(zzitVar2);
                i8 = i2;
            } catch (Throwable th4) {
                th = th4;
                i2 = i8;
                j = -1;
            }
        }
    }

    public final /* synthetic */ void zzd(long j, long j2) {
        this.zzh.zza = j;
        this.zzk = j2;
        this.zzj = true;
        this.zzn = false;
    }

    public final /* synthetic */ long zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzit zzf() {
        return this.zzd;
    }

    public final /* synthetic */ long zzg() {
        return this.zzk;
    }

    public final /* synthetic */ zzia zzh() {
        return this.zzl;
    }
}
