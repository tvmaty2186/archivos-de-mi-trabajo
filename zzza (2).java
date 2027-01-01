package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzza implements zzxr, zzagr, zzacg, zzacl, zzzk {
    private static final Map zzb;
    private static final zzv zzc;
    private boolean zzA;
    private boolean zzB;
    private boolean zzC;
    private zzyz zzD;
    private zzahr zzE;
    private long zzF;
    private boolean zzG;
    private int zzI;
    private boolean zzJ;
    private boolean zzK;
    private final Uri zzd;
    private final zzhw zze;
    private final zzux zzf;
    private final zzyd zzg;
    private final zzus zzh;
    private final zzyr zzi;
    private final zzabv zzj;
    private final long zzk;
    private final long zzl;
    private final zzyn zzn;

    @Nullable
    private zzxq zzu;

    @Nullable
    private zzajv zzv;
    private boolean zzz;
    private final zzaco zzm = new zzaco("ProgressiveMediaPeriod");
    private final zzdt zzo = new zzdt(zzdp.zza);
    private final Runnable zzp = new Runnable() { // from class: com.google.android.gms.internal.ads.zzyw
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.zza.zzE();
        }
    };
    private final Runnable zzq = new Runnable() { // from class: com.google.android.gms.internal.ads.zzyt
        @Override // java.lang.Runnable
        public final /* synthetic */ void run() {
            this.zza.zzF();
        }
    };
    private final Handler zzr = zzfq.zzd(null);
    private zzyy[] zzy = new zzyy[0];
    private zzzl[] zzx = new zzzl[0];
    private zzyp[] zzw = new zzyp[0];
    private final List zzs = new ArrayList();
    private final zzys zzt = new zzys();
    private int zzH = 1;

    static {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        zzb = Collections.unmodifiableMap(map);
        zzt zztVar = new zzt();
        zztVar.zza("icy");
        zztVar.zzo("application/x-icy");
        zzc = zztVar.zzQ();
    }

    public zzza(Uri uri, zzhw zzhwVar, zzyn zzynVar, zzux zzuxVar, zzus zzusVar, zzacf zzacfVar, zzyd zzydVar, zzyr zzyrVar, zzabv zzabvVar, @Nullable String str, int i2, boolean z, int i3, @Nullable zzv zzvVar, long j, @Nullable zzacu zzacuVar) {
        this.zzd = uri;
        this.zze = zzhwVar;
        this.zzf = zzuxVar;
        this.zzh = zzusVar;
        this.zzg = zzydVar;
        this.zzi = zzyrVar;
        this.zzj = zzabvVar;
        this.zzk = i2;
        this.zzn = zzynVar;
        this.zzl = j;
    }

    private final void zzS(int i2) {
        zzZ();
        boolean[] zArrZzd = this.zzD.zzd();
        if (zArrZzd[i2]) {
            return;
        }
        zzv zzvVarZza = this.zzD.zza().zza(i2).zza(0);
        this.zzg.zzh(new zzxp(1, zzas.zzf(zzvVarZza.zzp), zzvVarZza, 0, null, zzfq.zzs(this.zzt.zzi()), C.TIME_UNSET));
        zArrZzd[i2] = true;
    }

    private final void zzT(int i2) {
        zzZ();
        zzys zzysVar = this.zzt;
        if (zzysVar.zzd()) {
            if ((!this.zzB || this.zzD.zzb()[i2]) && !this.zzx[i2].zzu(false)) {
                zzysVar.zzx();
                for (zzzl zzzlVar : this.zzx) {
                    zzzlVar.zzg(false);
                }
                zzxq zzxqVar = this.zzu;
                zzxqVar.getClass();
                zzxqVar.zzt(this);
            }
        }
    }

    private final zzaia zzU(zzyy zzyyVar) {
        int length = this.zzx.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (zzyyVar.equals(this.zzy[i2])) {
                return this.zzx[i2];
            }
        }
        if (this.zzz) {
            int i3 = zzyyVar.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 55);
            sb.append("Extractor added new track (id=");
            sb.append(i3);
            sb.append(") after finishing tracks.");
            zzeh.zzc("ProgressiveMediaPeriod", sb.toString());
            return new zzagl();
        }
        zzzl zzzlVar = new zzzl(this.zzj, this.zzf, this.zzh);
        zzyp zzypVar = new zzyp(zzzlVar);
        zzzlVar.zzC(this);
        int i4 = length + 1;
        zzyy[] zzyyVarArr = (zzyy[]) Arrays.copyOf(this.zzy, i4);
        zzyyVarArr[length] = zzyyVar;
        String str = zzfq.zza;
        this.zzy = zzyyVarArr;
        zzzl[] zzzlVarArr = (zzzl[]) Arrays.copyOf(this.zzx, i4);
        zzzlVarArr[length] = zzzlVar;
        this.zzx = zzzlVarArr;
        zzyp[] zzypVarArr = (zzyp[]) Arrays.copyOf(this.zzw, i4);
        zzypVarArr[length] = zzypVar;
        this.zzw = zzypVarArr;
        return zzypVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzV, reason: merged with bridge method [inline-methods] */
    public final void zzE() {
        int i2;
        if (this.zzK || this.zzA || !this.zzz || this.zzE == null) {
            return;
        }
        for (zzzl zzzlVar : this.zzx) {
            if (zzzlVar.zzq() == null) {
                return;
            }
        }
        this.zzo.zzb();
        int length = this.zzx.length;
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            zzv zzvVarZzq = this.zzx[i5].zzq();
            zzvVarZzq.getClass();
            int iZzf = zzas.zzf(zzvVarZzq.zzp);
            int iZzaa = zzaa(iZzf);
            int iZzaa2 = zzaa(i3);
            if (iZzaa > iZzaa2) {
                i3 = iZzf;
            }
            if (iZzaa > iZzaa2) {
                i4 = i5;
            }
        }
        zzbg[] zzbgVarArr = new zzbg[length];
        boolean[] zArr = new boolean[length];
        for (int i6 = 0; i6 < length; i6++) {
            zzv zzvVarZzq2 = this.zzx[i6].zzq();
            zzvVarZzq2.getClass();
            String str = zzvVarZzq2.zzp;
            boolean zZza = zzas.zza(str);
            boolean z = zZza || zzas.zzb(str);
            zArr[i6] = z;
            this.zzB = z | this.zzB;
            this.zzC = this.zzl != C.TIME_UNSET && length == 1 && zzas.zzc(str);
            zzajv zzajvVar = this.zzv;
            if (zzajvVar != null) {
                if (zZza || this.zzy[i6].zzb) {
                    zzap zzapVar = zzvVarZzq2.zzl;
                    zzap zzapVar2 = zzapVar == null ? new zzap(C.TIME_UNSET, zzajvVar) : zzapVar.zzg(zzajvVar);
                    zzt zztVarZza = zzvVarZzq2.zza();
                    zztVarZza.zzl(zzapVar2);
                    zzvVarZzq2 = zztVarZza.zzQ();
                }
                if (zZza && zzvVarZzq2.zzh == -1 && zzvVarZzq2.zzi == -1 && (i2 = zzajvVar.zza) != -1) {
                    zzt zztVarZza2 = zzvVarZzq2.zza();
                    zztVarZza2.zzi(i2);
                    zzvVarZzq2 = zztVarZza2.zzQ();
                }
            }
            zzv zzvVarZzb = zzvVarZzq2.zzb(this.zzf.zzb(zzvVarZzq2));
            if (i6 != i4) {
                zzt zztVarZza3 = zzvVarZzb.zza();
                zztVarZza3.zzm(Integer.toString(i4));
                zzvVarZzb = zztVarZza3.zzQ();
            }
            zzbgVarArr[i6] = new zzbg(Integer.toString(i6), zzvVarZzb);
            this.zzx[i6].zzi(Long.MIN_VALUE);
        }
        this.zzD = new zzyz(new zzzx(zzbgVarArr), zArr);
        if (this.zzC && this.zzF == C.TIME_UNSET) {
            this.zzF = this.zzl;
            this.zzE = new zzyo(this, this.zzE);
        }
        this.zzi.zzb(this.zzF, this.zzE, this.zzG);
        this.zzA = true;
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzq(this);
    }

    private final void zzW() {
        zzys zzysVar = this.zzt;
        boolean zZzg = zzysVar.zzg();
        long jZzh = zZzg ? zzysVar.zzh() : C.TIME_UNSET;
        zzysVar.zzs(this.zzA, Long.MIN_VALUE, this.zzF, zzX());
        if (zzysVar.zza()) {
            return;
        }
        zzyq zzyqVar = new zzyq(this, this.zzd, this.zze, this.zzn, this, this.zzo);
        if (this.zzA) {
            int i2 = 0;
            if (zZzg) {
                zzahr zzahrVar = this.zzE;
                zzahrVar.getClass();
                zzyqVar.zzd(zzahrVar.zzc(jZzh).zza.zzc, jZzh);
                zzzl[] zzzlVarArr = this.zzx;
                int length = zzzlVarArr.length;
                while (i2 < length) {
                    zzzlVarArr[i2].zzh(jZzh);
                    i2++;
                }
            } else {
                zzZ();
                zzgvz.zzh(this.zzI > 0);
                int i3 = 0;
                long jZzi = Long.MAX_VALUE;
                while (true) {
                    if (i3 >= this.zzx.length) {
                        zzgvz.zzh(jZzi != Long.MAX_VALUE);
                        break;
                    }
                    if (this.zzD.zzc()[i3] && (this.zzD.zzb()[i3] || !this.zzD.zze())) {
                        long jZzr = this.zzx[i3].zzr();
                        if (jZzr == Long.MIN_VALUE) {
                            jZzi = zzysVar.zzi();
                            break;
                        }
                        jZzi = Math.min(jZzi, jZzr);
                    }
                    i3++;
                }
                zzahr zzahrVar2 = this.zzE;
                zzahrVar2.getClass();
                zzahs zzahsVar = zzahrVar2.zzc(jZzi).zza;
                zzyqVar.zzd(zzahsVar.zzc, zzahsVar.zzb);
                zzzl[] zzzlVarArr2 = this.zzx;
                int length2 = zzzlVarArr2.length;
                while (i2 < length2) {
                    zzzlVarArr2[i2].zzj();
                    i2++;
                }
            }
        }
        this.zzm.zzc(zzyqVar, this, zzacf.zza(this.zzH));
    }

    private final int zzX() {
        int iZzk = 0;
        for (zzzl zzzlVar : this.zzx) {
            iZzk += zzzlVar.zzk();
        }
        return iZzk;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    private final long zzY(boolean z) {
        int i2 = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            zzzl[] zzzlVarArr = this.zzx;
            if (i2 >= zzzlVarArr.length) {
                return jMax;
            }
            if (z) {
                jMax = Math.max(jMax, zzzlVarArr[i2].zzr());
            } else {
                zzyz zzyzVar = this.zzD;
                zzyzVar.getClass();
                if (zzyzVar.zzc()[i2]) {
                    jMax = Math.max(jMax, zzzlVarArr[i2].zzr());
                }
            }
            i2++;
        }
    }

    private final void zzZ() {
        zzgvz.zzh(this.zzA);
        this.zzD.getClass();
        this.zzE.getClass();
    }

    private static int zzaa(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 2) {
            return 4;
        }
        if (i2 != 3) {
            return i2 != 4 ? 0 : 2;
        }
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ zzaci zzA(zzack zzackVar, long j, long j2, IOException iOException, int i2) {
        long jMin;
        zzaci zzaciVarZza;
        zzahr zzahrVar;
        zzyq zzyqVar = (zzyq) zzackVar;
        zzyqVar.zzf();
        zzxk zzxkVar = new zzxk(new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j), null);
        zzyqVar.zzg();
        String str = zzfq.zza;
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i2 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof zzat) || (cause instanceof FileNotFoundException) || (cause instanceof zzik) || (cause instanceof zzacn) || ((cause instanceof zzhx) && ((zzhx) cause).zza == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == C.TIME_UNSET) {
            zzys zzysVar = this.zzt;
            zzaciVarZza = zzaco.zzb;
            zzysVar.zzv();
        } else {
            int iZzX = zzX();
            zzys zzysVar2 = this.zzt;
            boolean zZzf = zzysVar2.zzf(iZzX);
            boolean z = true;
            if (!this.zzJ && ((zzahrVar = this.zzE) == null || zzahrVar.zza() == C.TIME_UNSET)) {
                z = false;
            }
            zzysVar2.zzw(z, this.zzA, iZzX);
            if (zzysVar2.zzd()) {
                zzaciVarZza = zzaco.zza;
            } else {
                if (!z) {
                    for (zzzl zzzlVar : this.zzx) {
                        zzzlVar.zzg(false);
                    }
                    zzyqVar.zzd(0L, 0L);
                }
                zzaciVarZza = zzaco.zza(zZzf, jMin);
            }
        }
        boolean zZza = zzaciVarZza.zza();
        this.zzg.zzg(zzxkVar, new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)), iOException, !zZza);
        if (!zZza) {
            zzyqVar.zze();
        }
        return zzaciVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ void zzB(zzack zzackVar, long j, long j2, boolean z) {
        zzyq zzyqVar = (zzyq) zzackVar;
        zzyqVar.zzf();
        zzxk zzxkVar = new zzxk(new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j), null);
        zzyqVar.zze();
        this.zzg.zzf(zzxkVar, new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)));
        zzys zzysVar = this.zzt;
        zzysVar.zzu(z, false);
        if (z) {
            return;
        }
        if (zzysVar.zzb()) {
            if (zzysVar.zzc()) {
                this.zzm.zze();
            } else if (zzysVar.zzb()) {
                for (zzzl zzzlVar : this.zzx) {
                    long jZzs = zzzlVar.zzs();
                    long j3 = Long.MIN_VALUE;
                    if (jZzs != Long.MIN_VALUE) {
                        j3 = 1 + jZzs;
                    }
                    zzzlVar.zzl(j3);
                }
            }
        } else if (zzysVar.zzg()) {
            for (zzzl zzzlVar2 : this.zzx) {
                zzzlVar2.zzg(false);
            }
        }
        if (this.zzI <= 0 || zzysVar.zza()) {
            return;
        }
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ void zzC(zzack zzackVar, long j, long j2) {
        zzyq zzyqVar = (zzyq) zzackVar;
        if (this.zzF == C.TIME_UNSET && this.zzE != null) {
            long jZzY = zzY(true);
            long j3 = jZzY == Long.MIN_VALUE ? 0L : jZzY + 10000;
            this.zzF = j3;
            this.zzi.zzb(j3, this.zzE, this.zzG);
        }
        zzyqVar.zzf();
        zzxk zzxkVar = new zzxk(new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j), null);
        zzyqVar.zze();
        this.zzg.zze(zzxkVar, new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)));
        this.zzt.zzt();
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzacg
    public final /* synthetic */ void zzD(zzack zzackVar, long j, long j2, int i2) {
        zzyq zzyqVar = (zzyq) zzackVar;
        zzyqVar.zzf();
        zzxj zzxjVar = new zzxj(zzyqVar.zze(), zzyqVar.zzh(), j);
        this.zzg.zzd(new zzxk(zzxjVar, null), new zzxp(1, -1, null, 0, null, zzfq.zzs(zzyqVar.zzg()), zzfq.zzs(this.zzF)), i2 == 0 ? 0 : i2);
    }

    public final /* synthetic */ void zzF() {
        if (this.zzK) {
            return;
        }
        zzxq zzxqVar = this.zzu;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    public final /* synthetic */ void zzG(zzahr zzahrVar) {
        this.zzE = this.zzv == null ? zzahrVar : new zzahq(C.TIME_UNSET, 0L);
        this.zzF = zzahrVar.zza();
        boolean z = false;
        if (!this.zzJ && zzahrVar.zza() == C.TIME_UNSET) {
            z = true;
        }
        this.zzG = z;
        this.zzH = true == z ? 7 : 1;
        if (this.zzA) {
            this.zzi.zzb(this.zzF, zzahrVar, z);
        } else {
            zzE();
        }
    }

    public final /* synthetic */ void zzH() {
        this.zzJ = true;
    }

    public final /* synthetic */ void zzI() {
        this.zzr.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzH();
            }
        });
    }

    public final /* synthetic */ long zzJ(boolean z) {
        return zzY(true);
    }

    public final /* synthetic */ long zzM() {
        return this.zzk;
    }

    public final /* synthetic */ Runnable zzN() {
        return this.zzq;
    }

    public final /* synthetic */ Handler zzO() {
        return this.zzr;
    }

    public final /* synthetic */ zzajv zzP() {
        return this.zzv;
    }

    public final /* synthetic */ void zzQ(zzajv zzajvVar) {
        this.zzv = zzajvVar;
    }

    public final /* synthetic */ long zzR() {
        return this.zzF;
    }

    public final void zza() {
        if (this.zzA) {
            for (zzzl zzzlVar : this.zzx) {
                zzzlVar.zzm();
            }
        }
        this.zzm.zzf(this);
        this.zzr.removeCallbacksAndMessages(null);
        this.zzu = null;
        this.zzK = true;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        long jZzY;
        zzZ();
        zzys zzysVar = this.zzt;
        if (zzysVar.zza() || this.zzI == 0) {
            return Long.MIN_VALUE;
        }
        if (zzysVar.zzg()) {
            return zzysVar.zzh();
        }
        if (this.zzB) {
            int length = this.zzx.length;
            jZzY = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.zzD.zzb()[i2] && this.zzD.zzc()[i2] && !this.zzx[i2].zzt()) {
                    jZzY = Math.min(jZzY, this.zzx[i2].zzr());
                }
            }
        } else {
            jZzY = Long.MAX_VALUE;
        }
        if (jZzY == Long.MAX_VALUE) {
            jZzY = zzY(false);
        }
        return jZzY == Long.MIN_VALUE ? zzysVar.zzi() : jZzY;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        if (!this.zzt.zzp(this.zzA, this.zzI)) {
            return false;
        }
        zzdt zzdtVar = this.zzo;
        zzaco zzacoVar = this.zzm;
        boolean zZza = zzdtVar.zza();
        if (zzacoVar.zzd()) {
            return zZza;
        }
        zzW();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        return this.zzt.zzn() && this.zzo.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzacl
    public final void zzg() {
        for (zzzl zzzlVar : this.zzx) {
            zzzlVar.zzf();
        }
        this.zzn.zzb();
    }

    public final boolean zzh(int i2) {
        zzys zzysVar = this.zzt;
        return !zzysVar.zzl() && this.zzx[i2].zzu(zzysVar.zza());
    }

    public final void zzi(int i2) throws IOException {
        this.zzx[i2].zzn();
        zzj();
    }

    public final void zzj() throws IOException {
        this.zzm.zzg(zzacf.zza(this.zzH));
    }

    public final int zzk(int i2, zzme zzmeVar, zzjc zzjcVar, int i3) {
        zzys zzysVar = this.zzt;
        if (zzysVar.zzl()) {
            return -3;
        }
        zzS(i2);
        int iZzv = this.zzx[i2].zzv(zzmeVar, zzjcVar, i3, zzysVar.zza());
        if (iZzv == -3) {
            zzT(i2);
        }
        return iZzv;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzu = zzxqVar;
        this.zzo.zza();
        zzW();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        zzj();
        if (this.zzt.zza() && !this.zzA) {
            throw zzat.zzb("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        zzZ();
        return this.zzD.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        String str;
        ?? r12;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        byte[] bArr;
        String str2;
        zzabk zzabkVar;
        int i2;
        zzzm zzzmVar;
        zzabk[] zzabkVarArr2 = zzabkVarArr;
        zzZ();
        zzzx zzzxVarZza = this.zzD.zza();
        boolean[] zArrZzc = this.zzD.zzc();
        int i3 = this.zzI;
        int i4 = 0;
        while (true) {
            str = "application/x-itut-t35";
            r12 = 1;
            if (i4 >= zzabkVarArr2.length) {
                z = false;
                break;
            }
            zzabk zzabkVar2 = zzabkVarArr2[i4];
            if (zzabkVar2 != null && Objects.equals(zzzxVarZza.zza(zzzxVarZza.zzb(zzabkVar2.zza())).zza(0).zzp, "application/x-itut-t35")) {
                z = true;
                break;
            }
            i4++;
        }
        for (int i5 = 0; i5 < zzabkVarArr2.length; i5++) {
            zzzm zzzmVar2 = zzzmVarArr[i5];
            if (zzzmVar2 != null && (zzabkVarArr2[i5] == null || !zArr[i5] || (z && (zzzmVar2 instanceof zzyl)))) {
                if (zzzmVar2 instanceof zzyl) {
                    zzyl zzylVar = (zzyl) zzzmVar2;
                    this.zzs.remove(zzylVar);
                    int iZza = ((zzyx) zzylVar.zza()).zza();
                    zzgvz.zzh(zArrZzc[iZza]);
                    zzzmVar = null;
                    this.zzI--;
                    zArrZzc[iZza] = false;
                    int iZza2 = ((zzyx) zzylVar.zzb()).zza();
                    zzgvz.zzh(zArrZzc[iZza2]);
                    this.zzI--;
                    zArrZzc[iZza2] = false;
                } else {
                    zzzmVar = null;
                    int iZza3 = ((zzyx) zzzmVar2).zza();
                    zzgvz.zzh(zArrZzc[iZza3]);
                    this.zzI--;
                    zArrZzc[iZza3] = false;
                }
                zzzmVarArr[i5] = zzzmVar;
            }
        }
        byte[] bArr2 = null;
        zzys zzysVar = this.zzt;
        boolean zZzk = !zzysVar.zzk() ? j == 0 || this.zzC : i3 != 0;
        int i6 = 0;
        boolean z5 = false;
        boolean z6 = z;
        while (i6 < zzabkVarArr2.length) {
            if (zzzmVarArr[i6] != null || (zzabkVar = zzabkVarArr2[i6]) == null) {
                z3 = zZzk;
                z4 = z6;
                bArr = bArr2;
                str2 = str;
            } else {
                zzgvz.zzh(zzabkVar.zze() == r12 ? r12 : 0);
                zzgvz.zzh(zzabkVar.zzf(0) == 0 ? r12 : 0);
                int iZzb = zzzxVarZza.zzb(zzabkVar.zza());
                zzgvz.zzh(!zArrZzc[iZzb]);
                boolean z7 = r12;
                this.zzI++;
                zArrZzc[iZzb] = z7;
                z5 |= zzabkVar.zzc().zzv;
                z3 = zZzk;
                zzzm zzyxVar = new zzyx(this, iZzb, zzabkVar.zzc().zzv, bArr2);
                if (Build.VERSION.SDK_INT < 37 || z6 || !zzas.zzb(zzabkVar.zzc().zzp)) {
                    i2 = iZzb;
                    z4 = z6;
                    str2 = str;
                    bArr = null;
                    break;
                }
                int i7 = 0;
                z6 = z6;
                while (true) {
                    if (i7 >= zzzxVarZza.zzb) {
                        i2 = iZzb;
                        z4 = z6;
                        str2 = str;
                        bArr = null;
                        break;
                    }
                    i2 = iZzb;
                    zzv zzvVarZza = zzzxVarZza.zza(i7).zza(0);
                    int i8 = zzdr.zza;
                    if (Objects.equals(zzvVarZza.zzp, str)) {
                        Iterator it = zzvVarZza.zzs.iterator();
                        z6 = z6;
                        while (it.hasNext()) {
                            byte[] bArr3 = (byte[]) it.next();
                            Iterator it2 = it;
                            if (zzdr.zzj(bArr3, bArr3.length)) {
                                zzgvz.zzh(!zArrZzc[i7]);
                                this.zzI++;
                                zArrZzc[i7] = z7;
                                z4 = z6;
                                str2 = str;
                                bArr = null;
                                zzyl zzylVar2 = new zzyl(zzyxVar, new zzyx(this, i7, false, null), zzabkVar.zzc());
                                this.zzs.add(zzylVar2);
                                zzyxVar = zzylVar2;
                                break;
                            }
                            it = it2;
                            z6 = z6;
                        }
                    }
                    i7++;
                    str = str;
                    iZzb = i2;
                    z6 = z6;
                }
                zzzmVarArr[i6] = zzyxVar;
                zArr2[i6] = z7;
                z4 = z4;
                if (!this.zzw[i2].zzg()) {
                    zZzk = z3 | zzysVar.zzk();
                } else if (!z3) {
                    zzzl zzzlVar = this.zzx[i2];
                    zZzk = (zzzlVar.zzp() == 0 || zzzlVar.zzx(j, z7)) ? false : true;
                }
                i6++;
                zzabkVarArr2 = zzabkVarArr;
                str = str2;
                r12 = 1;
                bArr2 = bArr;
                z6 = z4;
            }
            zZzk = z3;
            i6++;
            zzabkVarArr2 = zzabkVarArr;
            str = str2;
            r12 = 1;
            bArr2 = bArr;
            z6 = z4;
        }
        boolean z8 = zZzk;
        zzysVar.zzr(z5, this.zzI);
        int i9 = 0;
        while (true) {
            if (i9 >= zzzxVarZza.zzb) {
                z2 = false;
                break;
            }
            if (zArrZzc[i9] && this.zzD.zzb()[i9]) {
                z2 = true;
                break;
            }
            i9++;
        }
        this.zzD.zzf(z2);
        int length = zArrZzc.length;
        boolean[] zArr3 = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = zzzxVarZza.zza(i10).zzc;
            zArr3[i10] = !(i11 == 2 || i11 == 4) || zArrZzc[i10];
        }
        int i12 = 0;
        while (true) {
            zzyp[] zzypVarArr = this.zzw;
            if (i12 >= zzypVarArr.length) {
                break;
            }
            zzypVarArr[i12].zzf(zArr3[i12]);
            i12++;
        }
        if (this.zzI == 0) {
            if (zzysVar.zzm()) {
                for (zzzl zzzlVar2 : this.zzx) {
                    zzzlVar2.zzB();
                }
                this.zzm.zze();
                return j;
            }
            this.zzm.zzb();
            for (zzzl zzzlVar3 : this.zzx) {
                zzzlVar3.zzg(false);
            }
        } else if (z8) {
            long jZzu = zzu(j);
            for (int i13 = 0; i13 < zzzmVarArr.length; i13++) {
                zzzm zzzmVar3 = zzzmVarArr[i13];
                if (zzzmVar3 != null) {
                    zArr2[i13] = true;
                    if (zzzmVar3 instanceof zzyl) {
                        ((zzyl) zzzmVar3).zzh();
                    }
                }
            }
            return jZzu;
        }
        return j;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        if (this.zzC) {
            return;
        }
        zzZ();
        if (this.zzt.zzg()) {
            return;
        }
        boolean[] zArrZzc = this.zzD.zzc();
        int length = this.zzx.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.zzx[i2].zzA(j, false, zArrZzc[i2]);
        }
    }

    public final int zzq(int i2, long j) {
        zzys zzysVar = this.zzt;
        if (zzysVar.zzl()) {
            return 0;
        }
        zzS(i2);
        zzzl zzzlVar = this.zzx[i2];
        int iZzy = zzzlVar.zzy(j, zzysVar.zza());
        zzzlVar.zzz(iZzy);
        if (iZzy != 0) {
            return iZzy;
        }
        zzT(i2);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        this.zzt.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        return this.zzt.zzq(zzX());
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final zzaia zzt(int i2, int i3) {
        return zzU(new zzyy(i2, false));
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzu(long j) {
        Iterator it = this.zzs.iterator();
        while (it.hasNext()) {
            ((zzyl) it.next()).zzh();
        }
        zzZ();
        boolean[] zArrZzb = this.zzD.zzb();
        boolean z = true;
        if (true != this.zzE.zzb()) {
            j = 0;
        }
        zzys zzysVar = this.zzt;
        boolean zZzg = zzysVar.zzg();
        boolean zZze = zzysVar.zze(j);
        if (!zzysVar.zzo(this.zzH)) {
            z = false;
            break;
        }
        int length = this.zzx.length;
        for (int i2 = 0; i2 < length; i2++) {
            zzzl zzzlVar = this.zzx[i2];
            if (this.zzw[i2].zzg() && (zzzlVar.zzp() != 0 || !zZze)) {
                if (!(this.zzC ? zzzlVar.zzw(zzzlVar.zzo()) : zzzlVar.zzx(j, zzysVar.zza())) && (zArrZzb[i2] || !this.zzB)) {
                    z = false;
                    break;
                }
            }
        }
        zzysVar.zzy(j, z);
        if (!z && !zZzg) {
            if (zzysVar.zzm()) {
                for (zzzl zzzlVar2 : this.zzx) {
                    zzzlVar2.zzB();
                }
                this.zzm.zze();
                return j;
            }
            this.zzm.zzb();
            for (zzzl zzzlVar3 : this.zzx) {
                zzzlVar3.zzg(false);
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzv(long j, zznq zznqVar) {
        long j2;
        boolean z;
        long j3;
        boolean z2;
        zzZ();
        if (!this.zzE.zzb()) {
            return 0L;
        }
        zzahp zzahpVarZzc = this.zzE.zzc(j);
        zzahs zzahsVar = zzahpVarZzc.zza;
        zzahs zzahsVar2 = zzahpVarZzc.zzb;
        long j4 = zznqVar.zzd;
        if (j4 == 0) {
            return j;
        }
        String str = zzfq.zza;
        long j5 = j - j4;
        long j6 = Long.MAX_VALUE;
        long j7 = (((j ^ j5) > 0L ? 1 : ((j ^ j5) == 0L ? 0 : -1)) >= 0) | (((j4 ^ j) > 0L ? 1 : ((j4 ^ j) == 0L ? 0 : -1)) >= 0) ? j5 : ((j5 >>> 63) ^ 1) + Long.MAX_VALUE;
        long j8 = Long.MIN_VALUE;
        if (j7 != Long.MIN_VALUE) {
            if (j7 == Long.MAX_VALUE) {
                if (j5 != Long.MAX_VALUE) {
                    j7 = Long.MIN_VALUE;
                } else {
                    j7 = Long.MAX_VALUE;
                }
            }
        } else if (j5 == Long.MIN_VALUE) {
            j5 = Long.MIN_VALUE;
            if (j7 == Long.MAX_VALUE) {
                if (j5 != Long.MAX_VALUE) {
                    j7 = Long.MIN_VALUE;
                } else {
                    j7 = Long.MAX_VALUE;
                }
            }
        } else {
            j7 = Long.MIN_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            if (j == Long.MIN_VALUE) {
            }
            j2 = zzahsVar.zzb;
            if (j7 <= j2 || j2 > j6) {
                z = false;
            } else {
                z = true;
            }
            j3 = zzahsVar2.zzb;
            z2 = j7 > j3 && j3 <= j6;
            if (!z && z2) {
                if (Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                    return j2;
                }
                return j3;
            }
            if (!z) {
                if (z2) {
                    return j3;
                }
                return j7;
            }
            return j2;
        }
        j8 = j;
        if (j == Long.MAX_VALUE) {
            int i2 = (j8 > Long.MAX_VALUE ? 1 : (j8 == Long.MAX_VALUE ? 0 : -1));
        } else {
            j6 = j;
        }
        j2 = zzahsVar.zzb;
        if (j7 <= j2) {
            z = false;
        } else {
            z = false;
        }
        j3 = zzahsVar2.zzb;
        if (j7 > j3) {
        }
        if (!z) {
        }
        if (!z) {
            if (z2) {
                return j3;
            }
            return j7;
        }
        return j2;
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzw() {
        this.zzz = true;
        this.zzr.post(this.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzagr
    public final void zzx(final zzahr zzahrVar) {
        this.zzr.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzyu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzG(zzahrVar);
            }
        });
    }

    public final zzaia zzy() {
        return zzU(new zzyy(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final void zzz(zzv zzvVar) {
        this.zzr.post(this.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
    }
}
