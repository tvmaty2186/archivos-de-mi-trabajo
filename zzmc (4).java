package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.kd4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzmc implements Handler.Callback, zzxq, zzabq, zzmy, zzjo, zznc, zzcc, zzaeh {
    private static final long zza = zzfq.zzs(10000);
    private boolean zzA;
    private zznq zzB;
    private boolean zzD;
    private boolean zzE;

    @Nullable
    private zzmb zzF;
    private int zzG;
    private zzna zzH;
    private zzlz zzI;
    private boolean zzJ;
    private boolean zzL;
    private boolean zzM;
    private boolean zzO;
    private boolean zzR;
    private int zzS;

    @Nullable
    private zzmb zzT;
    private long zzU;
    private long zzV;
    private int zzW;
    private boolean zzX;

    @Nullable
    private zzjr zzY;
    private zzkb zzaa;
    private boolean zzac;
    private final zzjk zzae;
    private final zznm[] zzb;
    private final zznk[] zzc;
    private final boolean[] zzd;
    private final zzabr zze;
    private final zzabs zzf;
    private final zzmg zzg;
    private final zzea zzh;
    private final zznb zzi;
    private final Looper zzj;
    private final zzbe zzk;
    private final zzbd zzl;
    private final long zzm;
    private final zzjp zzn;
    private final ArrayList zzo;
    private final zzdp zzp;
    private final zzma zzq;
    private final zzmn zzr;
    private final zzmz zzs;
    private final long zzt;
    private final zzqn zzu;
    private final boolean zzv;
    private final zznu zzw;
    private final zzea zzx;
    private final boolean zzy;
    private final zzcd zzz;
    private long zzab = C.TIME_UNSET;
    private int zzP = 0;
    private boolean zzQ = false;
    private boolean zzK = false;
    private float zzad = 1.0f;
    private zznp zzC = zznp.zza;
    private long zzZ = C.TIME_UNSET;
    private long zzN = C.TIME_UNSET;

    public zzmc(Context context, zzni[] zzniVarArr, zzni[] zzniVarArr2, zzabr zzabrVar, zzabs zzabsVar, zzmg zzmgVar, zzaca zzacaVar, int i2, boolean z, zznu zznuVar, zznq zznqVar, zzjk zzjkVar, long j, boolean z2, boolean z3, boolean z4, Looper looper, zzdp zzdpVar, zzma zzmaVar, zzqn zzqnVar, @Nullable zznb zznbVar, zzkb zzkbVar, final zzaeh zzaehVar, boolean z5) {
        this.zzq = zzmaVar;
        this.zze = zzabrVar;
        this.zzf = zzabsVar;
        this.zzg = zzmgVar;
        this.zzB = zznqVar;
        this.zzae = zzjkVar;
        this.zzt = j;
        this.zzv = z3;
        this.zzp = zzdpVar;
        this.zzu = zzqnVar;
        this.zzaa = zzkbVar;
        this.zzw = zznuVar;
        this.zzA = z5;
        this.zzm = zzmgVar.zzf(zzqnVar);
        zzmgVar.zzg(zzqnVar);
        zzbf zzbfVar = zzbf.zza;
        zzna zznaVarZza = zzna.zza(zzabsVar);
        this.zzH = zznaVarZza;
        this.zzI = new zzlz(zznaVarZza);
        int length = zzniVarArr.length;
        this.zzc = new zznk[2];
        this.zzd = new boolean[2];
        zznj zznjVarZzi = zzabrVar.zzi();
        this.zzb = new zznm[2];
        boolean z6 = false;
        for (int i3 = 0; i3 < 2; i3++) {
            zzniVarArr[i3].zzc(i3, zzqnVar, zzdpVar);
            this.zzc[i3] = zzniVarArr[i3].zzb();
            this.zzc[i3].zzv(zznjVarZzi);
            zzni zzniVar = zzniVarArr2[i3];
            if (zzniVar != null) {
                zzniVar.zzc(i3, zzqnVar, zzdpVar);
                z6 = true;
            }
            this.zzb[i3] = new zznm(zzniVarArr[i3], zzniVarArr2[i3], i3);
        }
        this.zzy = z6;
        this.zzn = new zzjp(this, zzdpVar);
        this.zzo = new ArrayList();
        this.zzk = new zzbe();
        this.zzl = new zzbd();
        zzabrVar.zzb(this, zzacaVar);
        this.zzX = true;
        zzea zzeaVarZzd = zzdpVar.zzd(looper, null);
        this.zzx = zzeaVarZzd;
        this.zzr = new zzmn(zznuVar, zzeaVarZzd, new zzlv(this), zzkbVar, 2);
        this.zzs = new zzmz(this, zznuVar, zzeaVarZzd, zzqnVar, zzacaVar);
        zznb zznbVar2 = new zznb(null);
        this.zzi = zznbVar2;
        Looper looperZza = zznbVar2.zza();
        this.zzj = looperZza;
        zzea zzeaVarZzd2 = zzdpVar.zzd(looperZza, this);
        this.zzh = zzeaVarZzd2;
        this.zzz = new zzcd(context, looperZza, this);
        zzeaVarZzd2.zzd(35, new zzaeh() { // from class: com.google.android.gms.internal.ads.zzlq
            @Override // com.google.android.gms.internal.ads.zzaeh
            public final /* synthetic */ void zzcT(long j2, long j3, zzv zzvVar, MediaFormat mediaFormat) {
                this.zza.zzcT(j2, j3, zzvVar, mediaFormat);
            }
        }).zza();
        zzeaVarZzd2.zzd(39, new zzva(this) { // from class: com.google.android.gms.internal.ads.zzlr
        }).zza();
    }

    public static final /* synthetic */ void zzA(zzne zzneVar) {
        try {
            zzaG(zzneVar);
        } catch (zzjr e) {
            zzeh.zzf("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            kd4.k(e);
        }
    }

    private final void zzB(IOException iOException, int i2) {
        zzmn zzmnVar = this.zzr;
        zzjr zzjrVarZza = zzjr.zza(iOException, i2);
        zzmk zzmkVarZzm = zzmnVar.zzm();
        if (zzmkVarZzm != null) {
            zzjrVarZza = zzjrVarZza.zzd(zzmkVarZzm.zzg.zza);
        }
        zzeh.zzf("ExoPlayerImplInternal", "Playback error", zzjrVarZza);
        zzX(false, false);
        this.zzH = this.zzH.zzf(zzjrVarZza);
    }

    private final void zzC(int i2) {
        zzna zznaVar = this.zzH;
        if (zznaVar.zze != i2) {
            if (i2 != 2) {
                this.zzZ = C.TIME_UNSET;
            }
            this.zzH = zznaVar.zze(i2);
        }
    }

    private final void zzD(int i2) {
        this.zzI.zzb(this.zzH);
        if (this.zzI.zzd()) {
            if (!this.zzH.zza.zzg()) {
                zzna zznaVar = this.zzH;
                boolean z = zznaVar.zza.zze(zznaVar.zzb.zza) != -1;
                Locale locale = Locale.US;
                zzna zznaVar2 = this.zzH;
                zzgvz.zzi(z, String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", zznaVar2.zzb.zza, zznaVar2.zza.getClass().getName(), Integer.valueOf(this.zzH.zza.zza()), Integer.valueOf(i2)));
            }
            this.zzq.zza(this.zzI);
            this.zzI = new zzlz(this.zzH);
        }
    }

    private final void zzE(float f) throws zzjr {
        this.zzad = f;
        float fZza = this.zzz.zza() * f;
        int i2 = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i2 >= 2) {
                return;
            }
            zznmVarArr[i2].zzL(fZza);
            i2++;
        }
    }

    private final void zzF(boolean z, int i2, boolean z2, int i3) throws zzjr {
        this.zzI.zza(z2 ? 1 : 0);
        zzH(z, i2, i3);
    }

    private final void zzG() throws zzjr {
        zzna zznaVar = this.zzH;
        zzH(zznaVar.zzl, zznaVar.zzn, zznaVar.zzm);
    }

    private final void zzH(boolean z, int i2, int i3) throws zzjr {
        zzI(z, this.zzz.zzc(z, this.zzH.zze), i2, i3);
    }

    private final void zzI(boolean z, int i2, int i3, int i4) throws zzjr {
        boolean z2;
        if (!z) {
            z2 = false;
        } else if (i2 != -1) {
            z2 = true;
        } else {
            i2 = -1;
            z2 = false;
        }
        if (i2 == -1) {
            i4 = 2;
        } else if (i4 == 2) {
            i4 = 1;
        }
        boolean z3 = this.zzD;
        if (i2 == 0) {
            i3 = 1;
        } else if (i3 == 1) {
            i3 = z3 ? 4 : 0;
        }
        zzna zznaVar = this.zzH;
        if (zznaVar.zzl == z2 && zznaVar.zzn == i3 && zznaVar.zzm == i4) {
            return;
        }
        this.zzH = zznaVar.zzi(z2, i4, i3);
        zzaE(false, false);
        zzmn zzmnVar = this.zzr;
        for (zzmk zzmkVarZzm = zzmnVar.zzm(); zzmkVarZzm != null; zzmkVarZzm = zzmkVarZzm.zzp()) {
            for (zzabk zzabkVar : zzmkVarZzm.zzr().zzc) {
            }
        }
        if (!zzaz()) {
            zzL();
            zzM();
            boolean z4 = this.zzH.zzp;
            zzmnVar.zzf(this.zzU);
            return;
        }
        int i5 = this.zzH.zze;
        if (i5 == 3) {
            this.zzn.zza();
            zzK();
            this.zzh.zzh(2);
        } else if (i5 == 2) {
            this.zzh.zzh(2);
        }
    }

    private final void zzJ(boolean z) throws zzjr {
        zzxt zzxtVar = this.zzr.zzm().zzg.zza;
        long jZzU = zzU(zzxtVar, this.zzH.zzt, true, false);
        if (jZzU != this.zzH.zzt) {
            zzna zznaVar = this.zzH;
            this.zzH = zzaq(zzxtVar, jZzU, zznaVar.zzc, zznaVar.zzd, z, 5);
        }
    }

    private final void zzK() throws zzjr {
        zzmk zzmkVarZzm = this.zzr.zzm();
        if (zzmkVarZzm == null) {
            return;
        }
        zzabs zzabsVarZzr = zzmkVarZzm.zzr();
        int i2 = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i2 >= 2) {
                return;
            }
            if (zzabsVarZzr.zza(i2)) {
                zznmVarArr[i2].zzv();
            }
            i2++;
        }
    }

    private final void zzL() throws zzjr {
        this.zzn.zzb();
        int i2 = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i2 >= 2) {
                return;
            }
            zznmVarArr[i2].zzw();
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a7, code lost:
    
        r13 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzM() throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzM():void");
    }

    private final void zzN(zzav zzavVar) {
        this.zzh.zzk(16);
        this.zzn.zzi(zzavVar);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0264 A[LOOP:14: B:126:0x0262->B:127:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x0372  */
    /* JADX WARN: Code duplicated, block: B:283:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:310:0x058a  */
    /* JADX WARN: Code duplicated, block: B:313:0x059d  */
    /* JADX WARN: Code duplicated, block: B:321:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:323:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:325:0x05ca A[LOOP:9: B:324:0x05c8->B:325:0x05ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:331:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:334:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:336:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:355:0x063b  */
    /* JADX WARN: Code duplicated, block: B:361:0x064f  */
    /* JADX WARN: Code duplicated, block: B:407:0x05f7 A[EDGE_INSN: B:407:0x05f7->B:338:0x05f7 BREAK  A[LOOP:10: B:332:0x05e4->B:337:0x05f3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x05f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0140 A[EDGE_INSN: B:72:0x0140->B:147:0x02aa BREAK  A[LOOP:11: B:81:0x0167->B:84:0x0171]] */
    /* JADX WARN: Instruction removed from duplicated block: B:323:0x05c0, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    private final void zzO() throws Throwable {
        zzea zzeaVar;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        long j;
        int i3;
        boolean z4;
        boolean z5;
        int i4;
        int i5;
        zznm[] zznmVarArr;
        zzna zznaVar;
        zzmk zzmkVarZzm;
        int i6;
        boolean zZzi;
        zznm[] zznmVarArr2;
        zzmn zzmnVar;
        long j2;
        zzabs zzabsVar;
        int i7;
        boolean z6;
        zzmk zzmkVarZzm2;
        zzmk zzmkVarZzp;
        boolean z7;
        zznm[] zznmVarArr3;
        zzmk zzmkVarZzr;
        zzabs zzabsVar2;
        zzmn zzmnVar2;
        zzml zzmlVarZzh;
        zzea zzeaVar2 = this.zzh;
        long jUptimeMillis = SystemClock.uptimeMillis();
        zzeaVar2.zzk(2);
        zzna zznaVar2 = this.zzH;
        int i8 = zznaVar2.zze;
        boolean z8 = true;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        if (zznaVar2.zza.zzg() || !this.zzs.zzb()) {
            zzeaVar = zzeaVar2;
            z = true;
            i2 = 3;
        } else {
            zzmn zzmnVar3 = this.zzr;
            zzmnVar3.zzf(this.zzU);
            if (zzmnVar3.zzg() && (zzmlVarZzh = zzmnVar3.zzh(this.zzU, this.zzH)) != null) {
                zzmk zzmkVarZzi = zzmnVar3.zzi(zzmlVarZzh);
                if (!zzmkVarZzi.zzd) {
                    zzmkVarZzi.zzs(this, zzmlVarZzh.zzb);
                } else if (zzmkVarZzi.zze) {
                    zzeaVar2.zzd(8, zzmkVarZzi.zza).zza();
                }
                if (zzmnVar3.zzm() == zzmkVarZzi) {
                    zzV(zzmlVarZzh.zzb, true);
                }
                zzau(false);
            }
            if (this.zzO) {
                this.zzO = zzaH(zzmnVar3.zzk());
                zzap();
            } else {
                zzao();
            }
            if (this.zzL || !this.zzy || this.zzac || zzaB() || (zzmkVarZzr = zzmnVar3.zzr()) == null || zzmkVarZzr != zzmnVar3.zzo() || zzmkVarZzr.zzp() == null || !zzmkVarZzr.zzp().zze || zzax(zzmkVarZzr.zzp()) > 10000000) {
                z = true;
                zzmnVar = zzmnVar3;
            } else {
                zzmnVar3.zzt();
                zzmk zzmkVarZzr2 = zzmnVar3.zzr();
                if (zzmkVarZzr2 != null) {
                    zzabs zzabsVarZzr = zzmkVarZzr2.zzr();
                    zzmn zzmnVar4 = zzmnVar3;
                    int i9 = 0;
                    while (true) {
                        zznm[] zznmVarArr4 = this.zzb;
                        if (i9 >= 2) {
                            break;
                        }
                        if (zzabsVarZzr.zza(i9) && zznmVarArr4[i9].zza() && !zznmVarArr4[i9].zzc()) {
                            zznmVarArr4[i9].zzb();
                            zzabsVar2 = zzabsVarZzr;
                            zzmnVar2 = zzmnVar4;
                            zzat(zzmkVarZzr2, i9, false, zzmkVarZzr2.zzc());
                        } else {
                            zzabsVar2 = zzabsVarZzr;
                            zzmnVar2 = zzmnVar4;
                        }
                        i9++;
                        zzmnVar4 = zzmnVar2;
                        zzabsVarZzr = zzabsVar2;
                        z8 = z8;
                    }
                    z = z8;
                    zzmnVar = zzmnVar4;
                    if (zzaB()) {
                        this.zzab = zzmkVarZzr2.zza.zzs();
                        if (!zzmkVarZzr2.zzd()) {
                            zzmnVar.zzv(zzmkVarZzr2);
                            zzau(false);
                            zzao();
                        }
                    }
                } else {
                    z = true;
                    zzmnVar = zzmnVar3;
                }
            }
            zzmk zzmkVarZzo = zzmnVar.zzo();
            if (zzmkVarZzo == null) {
                zzeaVar = zzeaVar2;
                j2 = C.TIME_UNSET;
                break;
            }
            if (zzmkVarZzo.zzp() != null && !this.zzL) {
                zzmk zzmkVarZzo2 = zzmnVar.zzo();
                if (!zzmkVarZzo2.zze) {
                    zzeaVar = zzeaVar2;
                    j2 = C.TIME_UNSET;
                    break;
                }
                zznm[] zznmVarArr5 = this.zzb;
                int i10 = 0;
                while (true) {
                    if (i10 >= 2) {
                        if ((!zzaB() || zzmnVar.zzr() != zzmnVar.zzo()) && ((zzmkVarZzo.zzp().zze || this.zzU >= zzmkVarZzo.zzp().zzc()) && (!zzmkVarZzo.zzp().zze || zzax(zzmkVarZzo.zzp()) <= 10000000))) {
                            zzabs zzabsVarZzr2 = zzmkVarZzo.zzr();
                            zzmk zzmkVarZzs = zzmnVar.zzs();
                            zzabs zzabsVarZzr3 = zzmkVarZzs.zzr();
                            zzbf zzbfVar = this.zzH.zza;
                            zzxt zzxtVar = zzmkVarZzs.zzg.zza;
                            zzxt zzxtVar2 = zzmkVarZzo.zzg.zza;
                            zzeaVar = zzeaVar2;
                            zzabs zzabsVar3 = zzabsVarZzr3;
                            j2 = C.TIME_UNSET;
                            zzah(zzbfVar, zzxtVar, zzbfVar, zzxtVar2, C.TIME_UNSET, false);
                            if (zzmkVarZzs.zze && (((z6 = this.zzy) && this.zzab != C.TIME_UNSET) || zzmkVarZzs.zza.zzs() != C.TIME_UNSET)) {
                                this.zzab = C.TIME_UNSET;
                                if (z6 && !this.zzac) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= 2) {
                                            zzabsVar = zzabsVar3;
                                            for (i7 = 0; i7 < 2; i7++) {
                                                zznmVarArr5[i7].zzi(zzabsVarZzr2, zzabsVar, zzmkVarZzs.zzc());
                                            }
                                            break;
                                            break;
                                        }
                                        zzabs zzabsVar4 = zzabsVar3;
                                        if (zzabsVar4.zza(i11)) {
                                            zznmVarArr5[i11].zze();
                                            zzabk[] zzabkVarArr = zzabsVar4.zzc;
                                            if (zzas.zzd(zzabkVarArr[i11].zzc().zzp, zzabkVarArr[i11].zzc().zzk) || zznmVarArr5[i11].zzc()) {
                                            }
                                        }
                                        i11++;
                                        zzabsVar3 = zzabsVar4;
                                    }
                                }
                                long jZzc = zzmkVarZzs.zzc();
                                for (int i12 = 0; i12 < 2; i12++) {
                                    zznmVarArr5[i12].zzj(jZzc);
                                }
                                if (!zzmkVarZzs.zzd()) {
                                    zzmnVar.zzv(zzmkVarZzs);
                                    zzau(false);
                                    zzao();
                                    break;
                                }
                                break;
                            }
                            zzabsVar = zzabsVar3;
                            while (i7 < 2) {
                                zznmVarArr5[i7].zzi(zzabsVarZzr2, zzabsVar, zzmkVarZzs.zzc());
                            }
                            break;
                        }
                    } else if (zznmVarArr5[i10].zzr(zzmkVarZzo2)) {
                        i10++;
                    }
                    zzeaVar = zzeaVar2;
                    j2 = C.TIME_UNSET;
                    break;
                }
            } else {
                zzeaVar = zzeaVar2;
                j2 = C.TIME_UNSET;
                if (zzmkVarZzo.zzg.zzi || this.zzL) {
                    zznm[] zznmVarArr6 = this.zzb;
                    for (int i13 = 0; i13 < 2; i13++) {
                        zznm zznmVar = zznmVarArr6[i13];
                        if (zznmVar.zzp(zzmkVarZzo) && zznmVar.zzg(zzmkVarZzo)) {
                            long j3 = zzmkVarZzo.zzg.zze;
                            zznmVar.zzh(zzmkVarZzo, (j3 == C.TIME_UNSET || j3 == Long.MIN_VALUE) ? -9223372036854775807L : zzmkVarZzo.zza() + j3);
                        }
                    }
                }
            }
            zzmk zzmkVarZzo3 = zzmnVar.zzo();
            if (zzmkVarZzo3 != null && zzmnVar.zzm() != zzmkVarZzo3 && !zzaI(zzmkVarZzo3)) {
                zzmk zzmkVarZzo4 = zzmnVar.zzo();
                zzabs zzabsVarZzr4 = zzmkVarZzo4.zzr();
                zznm[] zznmVarArr7 = this.zzb;
                ?? r3 = z;
                int i14 = 0;
                while (i14 < 2) {
                    zznm zznmVar2 = zznmVarArr7[i14];
                    int iZzd = zznmVar2.zzd();
                    int iZzH = zznmVar2.zzH(zzmkVarZzo4, zzabsVarZzr4, this.zzn);
                    this.zzS -= iZzd - zznmVar2.zzd();
                    i14++;
                    r3 &= iZzH & 1;
                }
                if (r3 != 0) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        if (zzabsVarZzr4.zza(i15) && !zznmVarArr7[i15].zzp(zzmkVarZzo4)) {
                            zzat(zzmkVarZzo4, i15, false, zzmkVarZzo4.zzc());
                        }
                    }
                    zzaJ(zzmnVar.zzo());
                }
            }
            boolean z9 = false;
            while (zzaz() && !this.zzL && (zzmkVarZzm2 = zzmnVar.zzm()) != null && (zzmkVarZzp = zzmkVarZzm2.zzp()) != null && this.zzU >= zzmkVarZzp.zzc() && zzaI(zzmkVarZzp)) {
                if (z9) {
                    zzD(-1);
                }
                this.zzac = false;
                zzmk zzmkVarZzu = zzmnVar.zzu();
                zzmkVarZzu.getClass();
                if (this.zzH.zzb.zza.equals(zzmkVarZzu.zzg.zza.zza)) {
                    zzxt zzxtVar3 = this.zzH.zzb;
                    if (zzxtVar3.zzb == -1) {
                        zzxt zzxtVar4 = zzmkVarZzu.zzg.zza;
                        if (zzxtVar4.zzb != -1 || zzxtVar3.zze == zzxtVar4.zze) {
                            z7 = false;
                        } else {
                            z7 = z;
                        }
                    } else {
                        z7 = false;
                    }
                } else {
                    z7 = false;
                }
                zzml zzmlVar = zzmkVarZzu.zzg;
                zzxt zzxtVar5 = zzmlVar.zza;
                long j4 = zzmlVar.zzb;
                this.zzH = zzaq(zzxtVar5, j4, zzmlVar.zzd, j4, !z7, 0);
                zzal();
                zzM();
                int i16 = 0;
                while (true) {
                    zznmVarArr3 = this.zzb;
                    if (i16 >= 2) {
                        break;
                    }
                    if (this.zzy && zznmVarArr3[i16].zzc() && zzmkVarZzu == zzmnVar.zzq(i16)) {
                        zznmVarArr3[i16].zzB();
                    }
                    i16++;
                }
                if (this.zzH.zze == 3) {
                    zzK();
                }
                zzabs zzabsVarZzr5 = zzmnVar.zzm().zzr();
                for (int i17 = 0; i17 < 2; i17++) {
                    if (zzabsVarZzr5.zza(i17)) {
                        zznmVarArr3[i17].zzl();
                    }
                }
                z9 = z;
                j2 = C.TIME_UNSET;
            }
            i2 = 3;
            long j5 = this.zzaa.zzb;
        }
        zzmn zzmnVar5 = this.zzr;
        zzmk zzmkVarZzm3 = zzmnVar5.zzm();
        if (zzmkVarZzm3 == null) {
            zzS(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        zzM();
        if (zzmkVarZzm3.zze) {
            this.zzV = zzfq.zzt(SystemClock.elapsedRealtime());
            boolean z10 = false;
            zzmkVarZzm3.zza.zzp(this.zzH.zzt - this.zzm, false);
            int i18 = 0;
            z2 = z;
            z3 = z2;
            while (true) {
                zznmVarArr2 = this.zzb;
                if (i18 >= 2) {
                    break;
                }
                zznm zznmVar3 = zznmVarArr2[i18];
                if (zznmVar3.zzd() == 0) {
                    zzP(i18, z10);
                } else {
                    zznmVar3.zzs(this.zzU, this.zzV);
                    z2 = (z2 && zznmVar3.zzo()) ? z : false;
                    boolean zZzt = zznmVar3.zzt(zzmkVarZzm3);
                    zzP(i18, zZzt);
                    z3 = (z3 && zZzt) ? z : false;
                    if (!zZzt) {
                        zzaA(i18);
                    }
                }
                i18++;
                z10 = false;
            }
            if (this.zzE) {
                zzea zzeaVar3 = zzeaVar;
                if (!zzeaVar3.zzb(37)) {
                    int i19 = 0;
                    while (true) {
                        if (i19 >= 2) {
                            zzeaVar3.zzc(37).zza();
                            break;
                        }
                        zznm zznmVar4 = zznmVarArr2[i19];
                        if (zznmVar4.zzN()) {
                            if (zznmVar4.zze() == 2) {
                                if (!zznmVar4.zzo()) {
                                    break;
                                }
                            } else {
                                zznmVar4.zze();
                            }
                        }
                        i19++;
                    }
                }
            }
        } else {
            zzmkVarZzm3.zza.zzm();
            z2 = z;
            z3 = z2;
        }
        long j6 = zzmkVarZzm3.zzg.zze;
        if (z2 && zzmkVarZzm3.zze) {
            j = C.TIME_UNSET;
            if (j6 == C.TIME_UNSET || j6 <= this.zzH.zzt) {
                if (this.zzL) {
                    this.zzL = false;
                    zzF(false, this.zzH.zzn, false, 5);
                }
                if (zzmkVarZzm3.zzg.zzi) {
                    zzC(4);
                    zzL();
                    j = -9223372036854775807L;
                }
            }
            i3 = 2;
            if (this.zzH.zze == 2) {
                i5 = 0;
                while (true) {
                    zznmVarArr = this.zzb;
                    if (i5 < i3) {
                        break;
                    }
                    if (zznmVarArr[i5].zzp(zzmkVarZzm3)) {
                        zzaA(i5);
                    }
                    i5++;
                    i3 = 2;
                }
                zznaVar = this.zzH;
                if (zznaVar.zzg && zznaVar.zzs < 500000 && zzaH(zzmnVar5.zzk()) && zzaz()) {
                    if (this.zzZ == j) {
                        this.zzZ = SystemClock.elapsedRealtime();
                    } else if (SystemClock.elapsedRealtime() - this.zzZ >= 4000) {
                        throw new zzfi(0, 4000);
                    }
                    z4 = false;
                } else {
                    z4 = false;
                    this.zzZ = j;
                }
            } else {
                z4 = false;
                this.zzZ = j;
            }
            if (zzaz() || this.zzH.zze != i2) {
                z5 = z4;
            } else {
                z5 = z;
            }
            zzna zznaVar3 = this.zzH;
            boolean z11 = zznaVar3.zzp;
            i4 = zznaVar3.zze;
            if (i4 != 4 && (z5 || i4 == 2 || (i4 == i2 && this.zzS != 0))) {
                zzS(jUptimeMillis);
            }
            Trace.endSection();
        }
        j = C.TIME_UNSET;
        zzna zznaVar4 = this.zzH;
        if (zznaVar4.zze != 2) {
            j = j;
            if (this.zzH.zze == i2 && (this.zzS != 0 ? !z3 : !zzaf())) {
                zzaE(zzaz(), false);
                zzC(2);
                if (this.zzM) {
                    for (zzmkVarZzm = zzmnVar5.zzm(); zzmkVarZzm != null; zzmkVarZzm = zzmkVarZzm.zzp()) {
                        for (zzabk zzabkVar : zzmkVarZzm.zzr().zzc) {
                        }
                    }
                    this.zzae.zzc();
                }
                zzL();
            }
        } else {
            if (this.zzS == 0) {
                zZzi = zzaf();
            } else {
                if (z3) {
                    if (zznaVar4.zzg) {
                        zzmk zzmkVarZzm4 = zzmnVar5.zzm();
                        long jZze = zzR(this.zzH.zza, zzmkVarZzm4.zzg.zza) ? this.zzae.zze() : j;
                        zzmk zzmkVarZzk = zzmnVar5.zzk();
                        boolean z12 = (zzmkVarZzk.zzd() && zzmkVarZzk.zzg.zzi) ? z : false;
                        boolean z13 = (!zzmkVarZzk.zzg.zza.zzb() || zzmkVarZzk.zze) ? false : z;
                        if (!z12 && !z13) {
                            zZzi = this.zzg.zzi(new zzmf(this.zzu, this.zzH.zza, zzmkVarZzm4.zzg.zza, this.zzU - zzmkVarZzm4.zza(), zzaw(zzmkVarZzk.zzf()), this.zzn.zzj().zzb, this.zzH.zzl, this.zzM, jZze, this.zzN));
                        }
                        zzC(i2);
                        this.zzY = null;
                        if (zzaz()) {
                            zzaE(false, false);
                            this.zzn.zza();
                            zzK();
                        }
                    }
                    j = j;
                    zzC(i2);
                    this.zzY = null;
                    if (zzaz()) {
                        zzaE(false, false);
                        this.zzn.zza();
                        zzK();
                    }
                } else {
                    j = j;
                }
                if (this.zzH.zze == i2) {
                    zzaE(zzaz(), false);
                    zzC(2);
                    if (this.zzM) {
                        while (zzmkVarZzm != null) {
                            while (i6 < r5) {
                            }
                        }
                        this.zzae.zzc();
                    }
                    zzL();
                }
            }
            if (zZzi) {
                zzC(i2);
                this.zzY = null;
                if (zzaz()) {
                    zzaE(false, false);
                    this.zzn.zza();
                    zzK();
                }
            } else if (this.zzH.zze == i2) {
                zzaE(zzaz(), false);
                zzC(2);
                if (this.zzM) {
                    while (zzmkVarZzm != null) {
                        while (i6 < r5) {
                        }
                    }
                    this.zzae.zzc();
                }
                zzL();
            }
        }
        i3 = 2;
        if (this.zzH.zze == 2) {
            i5 = 0;
            while (true) {
                zznmVarArr = this.zzb;
                if (i5 < i3) {
                    break;
                    break;
                }
                if (zznmVarArr[i5].zzp(zzmkVarZzm3)) {
                    zzaA(i5);
                }
                i5++;
                i3 = 2;
            }
            zznaVar = this.zzH;
            if (zznaVar.zzg) {
                z4 = false;
                this.zzZ = j;
            } else {
                z4 = false;
                this.zzZ = j;
            }
        } else {
            z4 = false;
            this.zzZ = j;
        }
        if (zzaz()) {
            z5 = z4;
        } else {
            z5 = z4;
        }
        zzna zznaVar5 = this.zzH;
        boolean z14 = zznaVar5.zzp;
        i4 = zznaVar5.zze;
        if (i4 != 4) {
            zzS(jUptimeMillis);
        }
        Trace.endSection();
    }

    private final void zzP(final int i2, final boolean z) {
        boolean[] zArr = this.zzd;
        if (zArr[i2] != z) {
            zArr[i2] = z;
            this.zzx.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzls
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzv(i2, z);
                }
            });
        }
    }

    private final long zzQ(zzbf zzbfVar, Object obj, long j) {
        int i2 = zzbfVar.zzo(obj, this.zzl).zzc;
        zzbe zzbeVar = this.zzk;
        zzbfVar.zzb(i2, zzbeVar, 0L);
        if (zzbeVar.zzf == C.TIME_UNSET || !zzbeVar.zzb() || !zzbeVar.zzi) {
            return C.TIME_UNSET;
        }
        long j2 = zzbeVar.zzg;
        String str = zzfq.zza;
        return zzfq.zzt((j2 == C.TIME_UNSET ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - zzbeVar.zzf) - j;
    }

    private final boolean zzR(zzbf zzbfVar, zzxt zzxtVar) {
        if (!zzxtVar.zzb() && !zzbfVar.zzg()) {
            int i2 = zzbfVar.zzo(zzxtVar.zza, this.zzl).zzc;
            zzbe zzbeVar = this.zzk;
            zzbfVar.zzb(i2, zzbeVar, 0L);
            if (zzbeVar.zzb() && zzbeVar.zzi && zzbeVar.zzf != C.TIME_UNSET) {
                return true;
            }
        }
        return false;
    }

    private final void zzS(long j) {
        boolean zZzx = zzx();
        zzna zznaVar = this.zzH;
        long jMin = 1000;
        boolean z = false;
        if (zZzx) {
            jMin = zznaVar.zze != 3 ? zza : 1000L;
            zznm[] zznmVarArr = this.zzb;
            for (int i2 = 0; i2 < 2; i2++) {
                jMin = Math.min(jMin, zzfq.zzs(zznmVarArr[i2].zzk(this.zzU, this.zzV)));
            }
            if (this.zzH.zzm()) {
                zzmn zzmnVar = this.zzr;
                zzmk zzmkVarZzp = zzmnVar.zzm() != null ? zzmnVar.zzm().zzp() : null;
                if (zzmkVarZzp != null) {
                    if (this.zzU + (zzfq.zzt(jMin) * this.zzH.zzo.zzb) >= zzmkVarZzp.zzc()) {
                        jMin = Math.min(jMin, zza);
                    }
                }
            }
        } else if (zznaVar.zze != 3 || zzaz()) {
            jMin = zza;
        }
        if (zzaz() && jMin > zza) {
            z = true;
        }
        zzna zznaVar2 = this.zzH;
        if (zznaVar2.zzq != z) {
            this.zzH = new zzna(zznaVar2.zza, zznaVar2.zzb, zznaVar2.zzc, zznaVar2.zzd, zznaVar2.zze, zznaVar2.zzf, zznaVar2.zzg, zznaVar2.zzh, zznaVar2.zzi, zznaVar2.zzj, zznaVar2.zzk, zznaVar2.zzl, zznaVar2.zzm, zznaVar2.zzn, zznaVar2.zzo, zznaVar2.zzr, zznaVar2.zzs, zznaVar2.zzt, zznaVar2.zzu, false, z);
        }
        this.zzh.zzj(2, j + jMin);
    }

    private final void zzT(zzmb zzmbVar) throws Throwable {
        long j;
        zzxt zzxtVarZzB;
        boolean z;
        long jLongValue;
        long j2;
        boolean z2;
        long j3;
        long j4;
        long jZzv;
        zzna zznaVar;
        int i2;
        boolean z3;
        long j5;
        long j6;
        long jZzU;
        boolean z4;
        zzna zznaVar2;
        zzxt zzxtVar;
        zzbf zzbfVar;
        long j7;
        if (this.zzE) {
            if (this.zzF != null) {
                this.zzG++;
                this.zzI.zza(1);
            }
            this.zzF = zzmbVar;
            return;
        }
        this.zzI.zza(1);
        zzbf zzbfVar2 = this.zzH.zza;
        int i3 = this.zzP;
        boolean z5 = this.zzQ;
        zzbe zzbeVar = this.zzk;
        zzbd zzbdVar = this.zzl;
        Pair pairZzaF = zzaF(zzbfVar2, zzmbVar, true, i3, z5, zzbeVar, zzbdVar);
        long jMax = C.TIME_UNSET;
        if (pairZzaF == null) {
            Pair pairZzZ = zzZ(this.zzH.zza);
            zzxt zzxtVar2 = (zzxt) pairZzZ.first;
            jLongValue = ((Long) pairZzZ.second).longValue();
            z = !this.zzH.zza.zzg();
            zzxtVarZzB = zzxtVar2;
            j = -9223372036854775807L;
        } else {
            Object obj = pairZzaF.first;
            long jLongValue2 = ((Long) pairZzaF.second).longValue();
            long j8 = zzmbVar.zzc;
            long j9 = j8 == C.TIME_UNSET ? -9223372036854775807L : jLongValue2;
            zzmn zzmnVar = this.zzr;
            j = -9223372036854775807L;
            zzna zznaVar3 = this.zzH;
            zzxtVarZzB = zzmnVar.zzB(zznaVar3, zznaVar3.zza, obj, jLongValue2, true, false);
            if (zzxtVarZzB.zzb()) {
                this.zzH.zza.zzo(zzxtVarZzB.zza, zzbdVar);
                int i4 = zzxtVarZzB.zzb;
                if (zzbdVar.zzd(i4) == zzxtVarZzB.zzc) {
                    zzbdVar.zzi();
                }
                long j10 = zzbdVar.zzg.zza(i4).zza;
                z = true;
                jMax = Math.max(j9, 0L);
                jLongValue = 0;
            } else {
                z = j8 == C.TIME_UNSET;
                jMax = j9;
                jLongValue = jLongValue2;
            }
        }
        try {
            if (!this.zzH.zza.zzg()) {
                zzna zznaVar4 = this.zzH;
                if (pairZzaF == null) {
                    if (zznaVar4.zze != 1) {
                        zzC(4);
                    }
                    zzY(false, true, false, true);
                } else {
                    try {
                        try {
                            try {
                                if (zzxtVarZzB.equals(zznaVar4.zzb)) {
                                    try {
                                        zzmk zzmkVarZzm = this.zzr.zzm();
                                        if (zzmkVarZzm == null || !zzmkVarZzm.zze || jLongValue == 0) {
                                            jZzv = jLongValue;
                                        } else {
                                            zzxr zzxrVar = zzmkVarZzm.zza;
                                            long j11 = zzbeVar.zzm;
                                            if (this.zzD && j11 != j) {
                                                Double d = this.zzC.zzc;
                                            }
                                            jZzv = zzxrVar.zzv(jLongValue, this.zzB);
                                        }
                                        j4 = jMax;
                                        try {
                                            if (zzfq.zzs(jZzv) == zzfq.zzs(this.zzH.zzt) && ((i2 = (zznaVar = this.zzH).zze) == 2 || i2 == 3)) {
                                                jLongValue = zznaVar.zzt;
                                                z3 = z;
                                                j5 = jLongValue;
                                                j6 = j4;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            j2 = j4;
                                            z2 = z;
                                            j3 = jLongValue;
                                            this.zzH = zzaq(zzxtVarZzB, j3, j2, j3, z2, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j4 = jMax;
                                        j2 = j4;
                                        z2 = z;
                                        j3 = jLongValue;
                                        this.zzH = zzaq(zzxtVarZzB, j3, j2, j3, z2, 2);
                                        throw th;
                                    }
                                } else {
                                    j4 = jMax;
                                    jZzv = jLongValue;
                                }
                                zzah(zzbfVar, zzxtVar, zzbfVar, zznaVar2.zzb, j7, true);
                                zzxtVarZzB = zzxtVar;
                                j6 = j7;
                                j5 = jZzU;
                                z3 = z4;
                            } catch (Throwable th3) {
                                th = th3;
                                zzxtVarZzB = zzxtVar;
                                j2 = j7;
                                j3 = jZzU;
                                z2 = z4;
                                this.zzH = zzaq(zzxtVarZzB, j3, j2, j3, z2, 2);
                                throw th;
                            }
                            zzbfVar = zznaVar2.zza;
                            z = true;
                            j7 = j4;
                        } catch (Throwable th4) {
                            th = th4;
                            zzxtVarZzB = zzxtVar;
                            j2 = j4;
                            j3 = jZzU;
                            z2 = z4;
                            this.zzH = zzaq(zzxtVarZzB, j3, j2, j3, z2, 2);
                            throw th;
                        }
                        zznaVar2 = this.zzH;
                        zzxtVar = zzxtVarZzB;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    jZzU = zzU(zzxtVarZzB, jZzv, zzak(), this.zzH.zze == 4);
                    z4 = z | (jLongValue != jZzU);
                }
                this.zzH = zzaq(zzxtVarZzB, j5, j6, j5, z3, 2);
            }
            this.zzT = zzmbVar;
            z3 = z;
            j6 = jMax;
            j5 = jLongValue;
            this.zzH = zzaq(zzxtVarZzB, j5, j6, j5, z3, 2);
        } catch (Throwable th6) {
            th = th6;
            j2 = jMax;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    private final long zzU(zzxt zzxtVar, long j, boolean z, boolean z2) throws zzjr {
        zzL();
        boolean z3 = true;
        zzaE(false, true);
        if (z2 || this.zzH.zze == 3) {
            zzC(2);
        }
        zzmn zzmnVar = this.zzr;
        zzmk zzmkVarZzm = zzmnVar.zzm();
        zzmk zzmkVarZzp = zzmkVarZzm;
        while (zzmkVarZzp != null && !zzxtVar.equals(zzmkVarZzp.zzg.zza)) {
            zzmkVarZzp = zzmkVarZzp.zzp();
        }
        if (z || zzmkVarZzm != zzmkVarZzp || (zzmkVarZzp != null && zzmkVarZzp.zza() + j < 0)) {
            zzab();
            if (zzmkVarZzp != null) {
                while (zzmnVar.zzm() != zzmkVarZzp) {
                    zzmnVar.zzu();
                }
                zzmnVar.zzv(zzmkVarZzp);
                zzmkVarZzp.zzb(1000000000000L);
                zzar();
                zzaJ(zzmkVarZzp);
            }
        }
        zzac();
        if (this.zzD) {
            zznm[] zznmVarArr = this.zzb;
            for (int i2 = 0; i2 < 2; i2++) {
                zznm zznmVar = zznmVarArr[i2];
                if (zznmVar.zzN()) {
                    if (zznmVar.zze() == 2) {
                        this.zzE = true;
                        break;
                    }
                    zznmVar.zze();
                }
            }
        }
        if (zzmkVarZzp != null) {
            zzmnVar.zzv(zzmkVarZzp);
            if (!zzmkVarZzp.zze) {
                zzmkVarZzp.zzg = zzmkVarZzp.zzg.zza(j, C.TIME_UNSET);
            } else if (zzmkVarZzp.zzf) {
                if (this.zzD) {
                    boolean z4 = this.zzC.zzi;
                    if (this.zzH.zza.zzg() || !zzmkVarZzp.zzg.zza.equals(this.zzH.zzb)) {
                        zzxr zzxrVar = zzmkVarZzp.zza;
                        j = zzxrVar.zzu(j);
                        zzxrVar.zzp(j - this.zzm, false);
                    } else {
                        long jZza = zzmkVarZzp.zza() + j;
                        zznm[] zznmVarArr2 = this.zzb;
                        boolean zZzF = true;
                        for (int i3 = 0; i3 < 2; i3++) {
                            zznm zznmVar2 = zznmVarArr2[i3];
                            if (zznmVar2.zzN()) {
                                zZzF &= zznmVar2.zzF(zzmkVarZzp, jZza);
                            }
                        }
                        if (zZzF) {
                            zzxr zzxrVar2 = zzmkVarZzp.zza;
                            long j2 = this.zzH.zzt;
                            zznq zznqVar = zznq.zzb;
                            if (zzxrVar2.zzv(j2, zznqVar) == zzxrVar2.zzv(j, zznqVar)) {
                                z3 = false;
                            } else {
                                zzxr zzxrVar3 = zzmkVarZzp.zza;
                                j = zzxrVar3.zzu(j);
                                zzxrVar3.zzp(j - this.zzm, false);
                            }
                        } else {
                            zzxr zzxrVar4 = zzmkVarZzp.zza;
                            j = zzxrVar4.zzu(j);
                            zzxrVar4.zzp(j - this.zzm, false);
                        }
                    }
                } else {
                    zzxr zzxrVar5 = zzmkVarZzp.zza;
                    j = zzxrVar5.zzu(j);
                    zzxrVar5.zzp(j - this.zzm, false);
                }
            }
            zzV(j, z3);
            zzao();
        } else {
            zzmnVar.zzy();
            zzV(j, true);
        }
        zzau(false);
        this.zzh.zzh(2);
        return j;
    }

    private final void zzV(long j, boolean z) throws zzjr {
        zzmk zzmkVarZzm = this.zzr.zzm();
        long jZza = j + (zzmkVarZzm == null ? 1000000000000L : zzmkVarZzm.zza());
        this.zzU = jZza;
        this.zzn.zzc(jZza);
        zznm[] zznmVarArr = this.zzb;
        for (int i2 = 0; i2 < 2; i2++) {
            zznmVarArr[i2].zzE(zzmkVarZzm, this.zzU, z);
        }
        for (zzmk zzmkVarZzm2 = r0.zzm(); zzmkVarZzm2 != null; zzmkVarZzm2 = zzmkVarZzm2.zzp()) {
            for (zzabk zzabkVar : zzmkVarZzm2.zzr().zzc) {
            }
        }
    }

    private final void zzW() throws zzjr {
        int i2 = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i2 >= 2) {
                return;
            }
            zznmVarArr[i2].zzz(this.zzD ? this.zzC : null);
            i2++;
        }
    }

    private final void zzX(boolean z, boolean z2) {
        zzY(!this.zzR, false, true, false);
        this.zzI.zza(z2 ? 1 : 0);
        this.zzg.zzc(this.zzu);
        this.zzz.zzc(this.zzH.zzl, 1);
        zzC(1);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad A[PHI: r2 r7 r9
      0x00ad: PHI (r2v2 com.google.android.gms.internal.ads.zzxt) = (r2v1 com.google.android.gms.internal.ads.zzxt), (r2v11 com.google.android.gms.internal.ads.zzxt) binds: [B:31:0x0083, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r7v3 long) = (r7v2 long), (r7v11 long) binds: [B:31:0x0083, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00ad: PHI (r9v2 long) = (r9v1 long), (r9v7 long) binds: [B:31:0x0083, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f1 A[PHI: r3
      0x00f1: PHI (r3v3 com.google.android.gms.internal.ads.zzbf) = 
      (r3v2 com.google.android.gms.internal.ads.zzbf)
      (r3v2 com.google.android.gms.internal.ads.zzbf)
      (r3v12 com.google.android.gms.internal.ads.zzbf)
      (r3v12 com.google.android.gms.internal.ads.zzbf)
     binds: [B:37:0x00ba, B:39:0x00be, B:41:0x00cf, B:43:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    private final void zzY(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        zzxt zzxtVar;
        zzbf zzbfVar;
        this.zzh.zzk(2);
        zzna zznaVar = this.zzH;
        if (zznaVar.zzq) {
            this.zzH = zznaVar.zzj(SystemClock.elapsedRealtime());
        }
        this.zzE = false;
        if (this.zzF != null) {
            this.zzI.zza(1);
            this.zzF = null;
        }
        this.zzY = null;
        zzaE(false, true);
        this.zzn.zzb();
        this.zzU = 1000000000000L;
        try {
            zzab();
        } catch (zzjr | RuntimeException e) {
            zzeh.zzf("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            zznm[] zznmVarArr = this.zzb;
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    zznmVarArr[i2].zzG();
                } catch (RuntimeException e2) {
                    zzeh.zzf("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.zzS = 0;
        zzna zznaVar2 = this.zzH;
        zzxt zzxtVar2 = zznaVar2.zzb;
        long jLongValue = zznaVar2.zzt;
        long j = (this.zzH.zzb.zzb() || zzaD(this.zzH, this.zzl)) ? this.zzH.zzc : this.zzH.zzt;
        if (z2) {
            this.zzT = null;
            Pair pairZzZ = zzZ(this.zzH.zza);
            zzxtVar2 = (zzxt) pairZzZ.first;
            jLongValue = ((Long) pairZzZ.second).longValue();
            boolean zEquals = zzxtVar2.equals(this.zzH.zzb);
            j = C.TIME_UNSET;
            z5 = zEquals ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        zzmn zzmnVar = this.zzr;
        zzmnVar.zzy();
        this.zzO = false;
        zzbf zzbfVarZzx = this.zzH.zza;
        if (z3 && (zzbfVarZzx instanceof zzng)) {
            zzbfVarZzx = ((zzng) zzbfVarZzx).zzx(this.zzs.zzq());
            if (zzxtVar2.zzb != -1) {
                Object obj = zzxtVar2.zza;
                zzbd zzbdVar = this.zzl;
                zzbfVarZzx.zzo(obj, zzbdVar);
                zzbe zzbeVar = this.zzk;
                zzbfVarZzx.zzb(zzbdVar.zzc, zzbeVar, 0L);
                if (zzbeVar.zzb()) {
                    zzbfVar = zzbfVarZzx;
                    zzxtVar = new zzxt(obj, zzxtVar2.zzd);
                } else {
                    zzxtVar = zzxtVar2;
                    zzbfVar = zzbfVarZzx;
                }
            } else {
                zzxtVar = zzxtVar2;
                zzbfVar = zzbfVarZzx;
            }
        } else {
            zzxtVar = zzxtVar2;
            zzbfVar = zzbfVarZzx;
        }
        zzna zznaVar3 = this.zzH;
        int i3 = zznaVar3.zze;
        zzjr zzjrVar = z4 ? null : zznaVar3.zzf;
        zzzx zzzxVar = z5 ? zzzx.zza : zznaVar3.zzh;
        zzabs zzabsVar = z5 ? this.zzf : zznaVar3.zzi;
        List listZzi = z5 ? zzgzb.zzi() : zznaVar3.zzj;
        zzna zznaVar4 = this.zzH;
        this.zzH = new zzna(zzbfVar, zzxtVar, j3, j2, i3, zzjrVar, false, zzzxVar, zzabsVar, listZzi, zzxtVar, zznaVar4.zzl, zznaVar4.zzm, zznaVar4.zzn, zznaVar4.zzo, j2, 0L, j2, 0L, false, false);
        if (z3) {
            zzmnVar.zzj();
            this.zzs.zzg();
        }
    }

    private final Pair zzZ(zzbf zzbfVar) {
        long j = 0;
        if (zzbfVar.zzg()) {
            return Pair.create(zzna.zzb(), 0L);
        }
        int iZzk = zzbfVar.zzk(this.zzQ);
        zzbe zzbeVar = this.zzk;
        zzbd zzbdVar = this.zzl;
        Pair pairZzm = zzbfVar.zzm(zzbeVar, zzbdVar, iZzk, C.TIME_UNSET);
        zzxt zzxtVarZzB = this.zzr.zzB(this.zzH, zzbfVar, pairZzm.first, 0L, true, false);
        long jLongValue = ((Long) pairZzm.second).longValue();
        if (zzxtVarZzB.zzb()) {
            zzbfVar.zzo(zzxtVarZzB.zza, zzbdVar);
            if (zzxtVarZzB.zzc == zzbdVar.zzd(zzxtVarZzB.zzb)) {
                zzbdVar.zzi();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(zzxtVarZzB, Long.valueOf(j));
    }

    private final void zzaA(int i2) throws Throwable {
        zznm zznmVar = this.zzb[i2];
        try {
            zzmk zzmkVarZzm = this.zzr.zzm();
            if (zzmkVarZzm == null) {
                throw null;
            }
            zznmVar.zzu(zzmkVarZzm);
        } catch (IOException e) {
            e = e;
            zznmVar.zze();
            throw e;
        } catch (RuntimeException e2) {
            e = e2;
            zznmVar.zze();
            throw e;
        }
    }

    private final boolean zzaB() {
        if (!this.zzy) {
            return false;
        }
        zznm[] zznmVarArr = this.zzb;
        for (int i2 = 0; i2 < 2; i2++) {
            if (zznmVarArr[i2].zzc()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaC, reason: merged with bridge method [inline-methods] */
    public final boolean zzx() {
        if (!this.zzv) {
            if (!this.zzD) {
                return false;
            }
            boolean z = this.zzC.zzg;
        }
        return true;
    }

    private static boolean zzaD(zzna zznaVar, zzbd zzbdVar) {
        zzxt zzxtVar = zznaVar.zzb;
        zzbf zzbfVar = zznaVar.zza;
        return zzbfVar.zzg() || zzbfVar.zzo(zzxtVar.zza, zzbdVar).zzf;
    }

    private final void zzaE(boolean z, boolean z2) {
        this.zzM = z;
        long jElapsedRealtime = C.TIME_UNSET;
        if (z && !z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.zzN = jElapsedRealtime;
    }

    @Nullable
    private static Pair zzaF(zzbf zzbfVar, zzmb zzmbVar, boolean z, int i2, boolean z2, zzbe zzbeVar, zzbd zzbdVar) {
        zzbf zzbfVar2;
        zzbf zzbfVar3 = zzmbVar.zza;
        if (zzbfVar.zzg()) {
            return null;
        }
        if (true == zzbfVar3.zzg()) {
            zzbfVar2 = zzbfVar3;
            zzbfVar2 = zzbfVar;
        }
        try {
            zzbfVar2 = zzbfVar3;
            Pair pairZzm = zzbfVar2.zzm(zzbeVar, zzbdVar, zzmbVar.zzb, zzmbVar.zzc);
            zzbf zzbfVar4 = zzbfVar2;
            if (zzbfVar.equals(zzbfVar4)) {
                return pairZzm;
            }
            int iZze = zzbfVar.zze(pairZzm.first);
            Object obj = pairZzm.first;
            if (iZze != -1) {
                return (zzbfVar4.zzo(obj, zzbdVar).zzf && zzbfVar4.zzb(zzbdVar.zzc, zzbeVar, 0L).zzn == zzbfVar4.zze(pairZzm.first)) ? zzbfVar.zzm(zzbeVar, zzbdVar, zzbfVar.zzo(pairZzm.first, zzbdVar).zzc, zzmbVar.zzc) : pairZzm;
            }
            int iZzs = zzs(zzbeVar, zzbdVar, i2, z2, obj, zzbfVar4, zzbfVar);
            if (iZzs != -1) {
                return zzbfVar.zzm(zzbeVar, zzbdVar, iZzs, C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private static final void zzaG(zzne zzneVar) throws zzjr {
        zzneVar.zzh();
        try {
            zzneVar.zza().zzx(zzneVar.zzc(), zzneVar.zze());
        } finally {
            zzneVar.zzi(true);
        }
    }

    private static final boolean zzaH(@Nullable zzmk zzmkVar) {
        if (zzmkVar != null) {
            try {
                if (zzmkVar.zze) {
                    zzzm[] zzzmVarArr = zzmkVar.zzc;
                    for (int i2 = 0; i2 < 2; i2++) {
                        zzzm zzzmVar = zzzmVarArr[i2];
                        if (zzzmVar != null) {
                            zzzmVar.zzd();
                        }
                    }
                } else {
                    zzmkVar.zza.zzm();
                }
                if (zzmkVar.zzg() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private static final boolean zzaI(zzmk zzmkVar) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (!zzmkVar.zzu(i2)) {
                return false;
            }
        }
        return true;
    }

    private static final void zzaJ(zzmk zzmkVar) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzmkVar.zzt(i2);
        }
    }

    private final void zzaa(zzbf zzbfVar, zzbf zzbfVar2) {
        if (zzbfVar.zzg() && zzbfVar2.zzg()) {
            return;
        }
        ArrayList arrayList = this.zzo;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzly) arrayList.get(size)).zzb;
            String str = zzfq.zza;
            throw null;
        }
    }

    private final void zzab() throws zzjr {
        int i2 = 0;
        while (true) {
            zznm[] zznmVarArr = this.zzb;
            if (i2 >= 2) {
                this.zzab = C.TIME_UNSET;
                return;
            }
            int iZzd = zznmVarArr[i2].zzd();
            zznmVarArr[i2].zzA(this.zzn);
            zzP(i2, false);
            this.zzS -= iZzd;
            i2++;
        }
    }

    private final void zzac() {
        if (this.zzy && zzaB()) {
            zznm[] zznmVarArr = this.zzb;
            for (int i2 = 0; i2 < 2; i2++) {
                zznm zznmVar = zznmVarArr[i2];
                int iZzd = zznmVar.zzd();
                zznmVar.zzC(this.zzn);
                this.zzS -= iZzd - zznmVar.zzd();
            }
            this.zzab = C.TIME_UNSET;
        }
    }

    private final void zzad() throws zzjr {
        zzae();
        zzJ(true);
    }

    private final void zzae() throws zzjr {
        zzmc zzmcVar;
        int i2;
        zzjp zzjpVar = this.zzn;
        float f = zzjpVar.zzj().zzb;
        zzmn zzmnVar = this.zzr;
        zzmk zzmkVarZzm = zzmnVar.zzm();
        zzmk zzmkVarZzp = zzmnVar.zzp();
        zzabs zzabsVar = null;
        boolean z = true;
        while (zzmkVarZzm != null && zzmkVarZzm.zze) {
            zzna zznaVar = this.zzH;
            zzabs zzabsVarZzk = zzmkVarZzm.zzk(f, zznaVar.zza, zznaVar.zzl);
            zzabs zzabsVar2 = zzmkVarZzm == zzmnVar.zzm() ? zzabsVarZzk : zzabsVar;
            zzabs zzabsVarZzr = zzmkVarZzm.zzr();
            boolean z2 = false;
            if (zzabsVarZzr != null) {
                zzabk[] zzabkVarArr = zzabsVarZzk.zzc;
                if (zzabsVarZzr.zzc.length == zzabkVarArr.length) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= zzabkVarArr.length) {
                            if (zzmkVarZzm != zzmkVarZzp) {
                                z2 = true;
                            }
                            z &= z2;
                            zzmkVarZzm = zzmkVarZzm.zzp();
                            zzabsVar = zzabsVar2;
                        } else if (zzabsVarZzk.zzb(zzabsVarZzr, i3)) {
                            i3++;
                        }
                    }
                }
            }
            if (z) {
                zzmk zzmkVarZzm2 = zzmnVar.zzm();
                int iZzv = zzmnVar.zzv(zzmkVarZzm2) & 1;
                zznm[] zznmVarArr = this.zzb;
                boolean[] zArr = new boolean[2];
                zzabsVar2.getClass();
                long jZzm = zzmkVarZzm2.zzm(zzabsVar2, this.zzH.zzt, 1 == iZzv, zArr);
                zzna zznaVar2 = this.zzH;
                if (zznaVar2.zze != 4 && jZzm != zznaVar2.zzt) {
                    z2 = true;
                }
                zzna zznaVar3 = this.zzH;
                i2 = 2;
                zzmcVar = this;
                zzmcVar.zzH = zzaq(zznaVar3.zzb, jZzm, zznaVar3.zzc, zznaVar3.zzd, z2, 5);
                if (z2) {
                    zzmcVar.zzV(jZzm, true);
                }
                zzmcVar.zzac();
                boolean[] zArr2 = new boolean[2];
                for (int i4 = 0; i4 < 2; i4++) {
                    int iZzd = zznmVarArr[i4].zzd();
                    zArr2[i4] = zznmVarArr[i4].zzN();
                    zznmVarArr[i4].zzD(zzmkVarZzm2.zzc[i4], zzjpVar, zzmcVar.zzU, zArr[i4]);
                    if (iZzd - zznmVarArr[i4].zzd() > 0) {
                        zzmcVar.zzP(i4, false);
                    }
                    zzmcVar.zzS -= iZzd - zznmVarArr[i4].zzd();
                }
                zzmcVar.zzas(zArr2, zzmcVar.zzU);
                zzaJ(zzmkVarZzm2);
            } else {
                zzmcVar = this;
                i2 = 2;
                zzmnVar.zzv(zzmkVarZzm);
                if (zzmkVarZzm.zze) {
                    long jMax = Math.max(zzmkVarZzm.zzg.zzb, zzmcVar.zzU - zzmkVarZzm.zza());
                    if (zzmcVar.zzy) {
                        int i5 = 0;
                        while (true) {
                            zznm[] zznmVarArr2 = zzmcVar.zzb;
                            if (i5 >= 2) {
                                break;
                            }
                            if (zzmnVar.zzq(i5) == zzmkVarZzm && zznmVarArr2[i5].zzq(zzmkVarZzm)) {
                                zzmcVar.zzac();
                                break;
                            }
                            i5++;
                        }
                    }
                    zzmkVarZzm.zzl(zzabsVarZzk, jMax, false);
                }
            }
            zzmcVar.zzau(true);
            if (zzmcVar.zzH.zze != 4) {
                zzmcVar.zzao();
                zzmcVar.zzM();
                zzmcVar.zzh.zzh(i2);
                return;
            }
            return;
        }
    }

    private final boolean zzaf() {
        zzmk zzmkVarZzm = this.zzr.zzm();
        long j = zzmkVarZzm.zzg.zze;
        if (zzmkVarZzm.zze) {
            return j == C.TIME_UNSET || this.zzH.zzt < j || !zzaz();
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private final void zzag(com.google.android.gms.internal.ads.zzbf r37, boolean r38) throws com.google.android.gms.internal.ads.zzjr {
        /*
            Method dump skipped, instruction units count: 1170
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzmc.zzag(com.google.android.gms.internal.ads.zzbf, boolean):void");
    }

    private final void zzah(zzbf zzbfVar, zzxt zzxtVar, zzbf zzbfVar2, zzxt zzxtVar2, long j, boolean z) throws zzjr {
        if (!zzR(zzbfVar, zzxtVar)) {
            zzav zzavVar = zzxtVar.zzb() ? zzav.zza : this.zzH.zzo;
            if (this.zzn.zzj().equals(zzavVar)) {
                return;
            }
            zzN(zzavVar);
            zzan(this.zzH.zzo, zzavVar.zzb, false, false);
            return;
        }
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zzl;
        int i2 = zzbfVar.zzo(obj, zzbdVar).zzc;
        zzbe zzbeVar = this.zzk;
        zzbfVar.zzb(i2, zzbeVar, 0L);
        zzjk zzjkVar = this.zzae;
        zzaf zzafVar = zzbeVar.zzj;
        String str = zzfq.zza;
        zzjkVar.zza(zzafVar);
        if (j != C.TIME_UNSET) {
            zzjkVar.zzb(zzQ(zzbfVar, obj, j));
            return;
        }
        if (!Objects.equals(!zzbfVar2.zzg() ? zzbfVar2.zzb(zzbfVar2.zzo(zzxtVar2.zza, zzbdVar).zzc, zzbeVar, 0L).zzb : null, zzbeVar.zzb) || z) {
            zzjkVar.zzb(C.TIME_UNSET);
        }
    }

    private final long zzai(@Nullable zzmk zzmkVar, int i2) {
        if (zzmkVar == null) {
            return 0L;
        }
        if (zzmkVar.zze) {
            zznm[] zznmVarArr = this.zzb;
            if (zznmVarArr[i2].zzp(zzmkVar)) {
                return zznmVarArr[i2].zzf(zzmkVar);
            }
        }
        return zzmkVar.zza();
    }

    private final void zzaj() {
        zzmn zzmnVar = this.zzr;
        zzmnVar.zzw();
        zzmk zzmkVarZzl = zzmnVar.zzl();
        if (zzmkVarZzl != null) {
            if (!zzmkVarZzl.zzd || zzmkVarZzl.zze) {
                zzxr zzxrVar = zzmkVarZzl.zza;
                if (zzxrVar.zze()) {
                    return;
                }
                if (this.zzg.zzj(this.zzu, this.zzH.zza, zzmkVarZzl.zzg.zza, zzmkVarZzl.zze ? zzxrVar.zzb() : 0L)) {
                    if (!zzmkVarZzl.zzd) {
                        zzmkVarZzl.zzs(this, zzmkVarZzl.zzg.zzb);
                        return;
                    }
                    zzmh zzmhVar = new zzmh();
                    zzmhVar.zza(this.zzU - zzmkVarZzl.zza());
                    zzmhVar.zzb(this.zzn.zzj().zzb);
                    zzmhVar.zzc(this.zzN);
                    zzmkVarZzl.zzj(new zzmi(zzmhVar, null));
                }
            }
        }
    }

    private final boolean zzak() {
        for (int i2 = 0; i2 < 2; i2++) {
            zzmn zzmnVar = this.zzr;
            if (zzmnVar.zzm() != zzmnVar.zzn(i2)) {
                return true;
            }
        }
        return false;
    }

    private final void zzal() {
        zzmk zzmkVarZzm = this.zzr.zzm();
        boolean z = false;
        if (zzmkVarZzm != null && zzmkVarZzm.zzg.zzh && this.zzK) {
            z = true;
        }
        this.zzL = z;
    }

    private final void zzam(zzav zzavVar, boolean z) throws zzjr {
        zzan(zzavVar, zzavVar.zzb, true, z);
    }

    private final void zzan(zzav zzavVar, float f, boolean z, boolean z2) throws zzjr {
        int i2;
        if (z) {
            if (z2) {
                this.zzI.zza(1);
            }
            zzna zznaVar = this.zzH;
            if (zznaVar.zzq) {
                this.zzH = zznaVar.zzj(SystemClock.elapsedRealtime());
            }
            zzna zznaVar2 = this.zzH;
            this.zzH = new zzna(zznaVar2.zza, zznaVar2.zzb, zznaVar2.zzc, zznaVar2.zzd, zznaVar2.zze, zznaVar2.zzf, zznaVar2.zzg, zznaVar2.zzh, zznaVar2.zzi, zznaVar2.zzj, zznaVar2.zzk, zznaVar2.zzl, zznaVar2.zzm, zznaVar2.zzn, zzavVar, zznaVar2.zzr, zznaVar2.zzs, zznaVar2.zzt, zznaVar2.zzu, false, zznaVar2.zzq);
        }
        float f2 = zzavVar.zzb;
        zzmk zzmkVarZzm = this.zzr.zzm();
        while (true) {
            i2 = 0;
            if (zzmkVarZzm == null) {
                break;
            }
            zzabk[] zzabkVarArr = zzmkVarZzm.zzr().zzc;
            int length = zzabkVarArr.length;
            while (i2 < length) {
                zzabk zzabkVar = zzabkVarArr[i2];
                i2++;
            }
            zzmkVarZzm = zzmkVarZzm.zzp();
        }
        zznm[] zznmVarArr = this.zzb;
        while (i2 < 2) {
            zznmVarArr[i2].zzm(f, f2);
            i2++;
        }
    }

    private final void zzao() {
        long jZza;
        zzmn zzmnVar = this.zzr;
        boolean zZzh = false;
        if (zzaH(zzmnVar.zzk())) {
            zzmk zzmkVarZzk = zzmnVar.zzk();
            long jZzaw = zzaw(zzmkVarZzk.zzg());
            zzmk zzmkVarZzm = zzmnVar.zzm();
            long jZza2 = this.zzU;
            if (zzmkVarZzk == zzmkVarZzm) {
                jZza = zzmkVarZzk.zza();
            } else {
                jZza2 -= zzmkVarZzk.zza();
                jZza = zzmkVarZzk.zzg.zzb;
            }
            zzmf zzmfVar = new zzmf(this.zzu, this.zzH.zza, zzmkVarZzk.zzg.zza, jZza2 - jZza, jZzaw, this.zzn.zzj().zzb, this.zzH.zzl, this.zzM, zzR(this.zzH.zza, zzmkVarZzk.zzg.zza) ? this.zzae.zze() : C.TIME_UNSET, this.zzN);
            zzmg zzmgVar = this.zzg;
            boolean zZzh2 = zzmgVar.zzh(zzmfVar);
            zzmk zzmkVarZzm2 = zzmnVar.zzm();
            if (zZzh2 || !zzmkVarZzm2.zze || jZzaw >= 500000 || this.zzm <= 0) {
                zZzh = zZzh2;
            } else {
                zzmkVarZzm2.zza.zzp(this.zzH.zzt, false);
                zZzh = zzmgVar.zzh(zzmfVar);
            }
        }
        this.zzO = zZzh;
        if (zZzh) {
            zzmk zzmkVarZzk2 = zzmnVar.zzk();
            zzmkVarZzk2.getClass();
            zzmh zzmhVar = new zzmh();
            zzmhVar.zza(this.zzU - zzmkVarZzk2.zza());
            zzmhVar.zzb(this.zzn.zzj().zzb);
            zzmhVar.zzc(this.zzN);
            zzmkVarZzk2.zzj(new zzmi(zzmhVar, null));
        }
        zzap();
    }

    private final void zzap() {
        zzmk zzmkVarZzk = this.zzr.zzk();
        boolean z = true;
        if (!this.zzO && (zzmkVarZzk == null || !zzmkVarZzk.zza.zze())) {
            z = false;
        }
        zzna zznaVar = this.zzH;
        if (z != zznaVar.zzg) {
            this.zzH = zznaVar.zzg(z);
        }
    }

    @CheckResult
    private final zzna zzaq(zzxt zzxtVar, long j, long j2, long j3, boolean z, int i2) {
        List list;
        zzzx zzzxVar;
        zzabs zzabsVar;
        zzmk zzmkVarZzm;
        int i3 = 0;
        this.zzX = (!this.zzX && j == this.zzH.zzt && zzxtVar.equals(this.zzH.zzb)) ? false : true;
        zzal();
        zzna zznaVar = this.zzH;
        zzzx zzzxVar2 = zznaVar.zzh;
        zzabs zzabsVar2 = zznaVar.zzi;
        List listZzi = zznaVar.zzj;
        if (this.zzs.zzb()) {
            zzmn zzmnVar = this.zzr;
            zzmk zzmkVarZzm2 = zzmnVar.zzm();
            zzzx zzzxVarZzq = zzmkVarZzm2 == null ? zzzx.zza : zzmkVarZzm2.zzq();
            zzabs zzabsVarZzr = zzmkVarZzm2 == null ? this.zzf : zzmkVarZzm2.zzr();
            zzabk[] zzabkVarArr = zzabsVarZzr.zzc;
            zzgyy zzgyyVar = new zzgyy();
            int length = zzabkVarArr.length;
            int i4 = 0;
            boolean z2 = false;
            while (i4 < length) {
                zzabk zzabkVar = zzabkVarArr[i4];
                if (zzabkVar != null) {
                    zzap zzapVar = zzabkVar.zzb(0).zzl;
                    if (zzapVar == null) {
                        zzgyyVar.zzf(new zzap(C.TIME_UNSET, new zzao[0]));
                    } else {
                        zzgyyVar.zzf(zzapVar);
                        z2 = true;
                    }
                }
                i4++;
                zzmkVarZzm2 = zzmkVarZzm2;
                zzmnVar = zzmnVar;
            }
            zzmn zzmnVar2 = zzmnVar;
            zzmk zzmkVar = zzmkVarZzm2;
            zzgzb zzgzbVarZzi = z2 ? zzgyyVar.zzi() : zzgzb.zzi();
            if (zzmkVar != null) {
                zzml zzmlVar = zzmkVar.zzg;
                if (zzmlVar.zzd != j2) {
                    zzmkVar.zzg = zzmlVar.zzb(j2);
                }
            }
            if (!zzak() && (zzmkVarZzm = zzmnVar2.zzm()) != null) {
                zzabs zzabsVarZzr2 = zzmkVarZzm.zzr();
                while (true) {
                    zznm[] zznmVarArr = this.zzb;
                    if (i3 >= 2) {
                        break;
                    }
                    if (zzabsVarZzr2.zza(i3)) {
                        if (zznmVarArr[i3].zze() != 1) {
                            break;
                        }
                        int i5 = zzabsVarZzr2.zzb[i3].zzb;
                    }
                    i3++;
                }
            }
            list = zzgzbVarZzi;
            zzzxVar = zzzxVarZzq;
            zzabsVar = zzabsVarZzr;
        } else {
            if (!zzxtVar.equals(this.zzH.zzb)) {
                zzabsVar2 = this.zzf;
                zzzxVar2 = zzzx.zza;
                listZzi = zzgzb.zzi();
            }
            list = listZzi;
            zzzxVar = zzzxVar2;
            zzabsVar = zzabsVar2;
        }
        if (z) {
            this.zzI.zzc(i2);
        }
        return this.zzH.zzc(zzxtVar, j, j2, j3, zzav(), SystemClock.elapsedRealtime(), zzzxVar, zzabsVar, list);
    }

    private final void zzar() throws zzjr {
        zzgvz.zzh(!zzak());
        zzas(new boolean[2], this.zzr.zzo().zzc());
    }

    private final void zzas(boolean[] zArr, long j) throws zzjr {
        zznm[] zznmVarArr;
        zzmc zzmcVar;
        long j2;
        zzgvz.zzh(!zzak());
        zzmk zzmkVarZzo = this.zzr.zzo();
        zzabs zzabsVarZzr = zzmkVarZzo.zzr();
        int i2 = 0;
        while (true) {
            zznmVarArr = this.zzb;
            if (i2 >= 2) {
                break;
            }
            if (!zzabsVarZzr.zza(i2)) {
                zznmVarArr[i2].zzG();
            }
            i2++;
        }
        int i3 = 0;
        while (i3 < 2) {
            if (!zzabsVarZzr.zza(i3) || zznmVarArr[i3].zzp(zzmkVarZzo)) {
                zzmcVar = this;
                j2 = j;
            } else {
                zzmcVar = this;
                j2 = j;
                zzmcVar.zzat(zzmkVarZzo, i3, zArr[i3], j2);
            }
            i3++;
            this = zzmcVar;
            j = j2;
        }
    }

    private final void zzat(zzmk zzmkVar, int i2, boolean z, long j) throws zzjr {
        zznm zznmVar = this.zzb[i2];
        if (zznmVar.zzN()) {
            return;
        }
        boolean z2 = zzmkVar == this.zzr.zzm();
        zzabs zzabsVarZzr = zzmkVar.zzr();
        zznl zznlVar = zzabsVarZzr.zzb[i2];
        zzabk zzabkVar = zzabsVarZzr.zzc[i2];
        boolean z3 = zzaz() && this.zzH.zze == 3;
        boolean z4 = !z && z3;
        this.zzS++;
        zznmVar.zzx(zznlVar, zzabkVar, zzmkVar.zzc[i2], this.zzU, z4, z2, j, zzmkVar.zza(), zzmkVar.zzg.zza, this.zzn);
        zznmVar.zzy(11, new zzlp(this), zzmkVar);
        if (z3 && z2) {
            zznmVar.zzv();
        }
    }

    private final void zzau(boolean z) {
        zzmk zzmkVarZzk = this.zzr.zzk();
        zzxt zzxtVar = zzmkVarZzk == null ? this.zzH.zzb : zzmkVarZzk.zzg.zza;
        boolean zEquals = this.zzH.zzk.equals(zzxtVar);
        if (!zEquals) {
            this.zzH = this.zzH.zzh(zzxtVar);
        }
        zzna zznaVar = this.zzH;
        zznaVar.zzr = zzmkVarZzk == null ? zznaVar.zzt : zzmkVarZzk.zzf();
        this.zzH.zzs = zzav();
        if ((!zEquals || z) && zzmkVarZzk != null && zzmkVarZzk.zze) {
            zzay(zzmkVarZzk.zzg.zza, zzmkVarZzk.zzq(), zzmkVarZzk.zzr());
        }
    }

    private final long zzav() {
        return zzaw(this.zzH.zzr);
    }

    private final long zzaw(long j) {
        zzmk zzmkVarZzk = this.zzr.zzk();
        if (zzmkVarZzk == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.zzU - zzmkVarZzk.zza()));
    }

    private final long zzax(zzmk zzmkVar) {
        zzgvz.zzh(zzmkVar.zze);
        return (long) ((zzmkVar.zzc() - this.zzU) / this.zzn.zzj().zzb);
    }

    private final void zzay(zzxt zzxtVar, zzzx zzzxVar, zzabs zzabsVar) {
        long jZza;
        zzmn zzmnVar = this.zzr;
        zzmk zzmkVarZzk = zzmnVar.zzk();
        zzmkVarZzk.getClass();
        zzmk zzmkVarZzm = zzmnVar.zzm();
        long jZza2 = this.zzU;
        if (zzmkVarZzk == zzmkVarZzm) {
            jZza = zzmkVarZzk.zza();
        } else {
            jZza2 -= zzmkVarZzk.zza();
            jZza = zzmkVarZzk.zzg.zzb;
        }
        this.zzg.zzb(new zzmf(this.zzu, this.zzH.zza, zzxtVar, jZza2 - jZza, zzaw(zzmkVarZzk.zzf()), this.zzn.zzj().zzb, this.zzH.zzl, this.zzM, zzR(this.zzH.zza, zzmkVarZzk.zzg.zza) ? this.zzae.zze() : C.TIME_UNSET, this.zzN), zzzxVar, zzabsVar.zzc);
    }

    private final boolean zzaz() {
        zzna zznaVar = this.zzH;
        return zznaVar.zzl && zznaVar.zzn == 0;
    }

    public static int zzs(zzbe zzbeVar, zzbd zzbdVar, int i2, boolean z, Object obj, zzbf zzbfVar, zzbf zzbfVar2) {
        zzbf zzbfVar3 = zzbfVar;
        Object obj2 = zzbfVar3.zzb(zzbfVar3.zzo(obj, zzbdVar).zzc, zzbeVar, 0L).zzb;
        for (int i3 = 0; i3 < zzbfVar2.zza(); i3++) {
            if (zzbfVar2.zzb(i3, zzbeVar, 0L).zzb.equals(obj2)) {
                return i3;
            }
        }
        int iZze = zzbfVar3.zze(obj);
        int iZzc = zzbfVar3.zzc();
        int iZze2 = -1;
        int i4 = 0;
        while (i4 < iZzc && iZze2 == -1) {
            zzbf zzbfVar4 = zzbfVar3;
            int iZzl = zzbfVar4.zzl(iZze, zzbdVar, zzbeVar, i2, z);
            if (iZzl == -1) {
                iZze2 = -1;
                break;
            }
            iZze2 = zzbfVar2.zze(zzbfVar4.zzf(iZzl));
            i4++;
            zzbfVar3 = zzbfVar4;
            iZze = iZzl;
        }
        if (iZze2 == -1) {
            return -1;
        }
        return zzbfVar2.zzd(iZze2, zzbdVar, false).zzc;
    }

    /* JADX WARN: Code duplicated, block: B:263:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:265:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:268:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:270:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:276:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:279:0x05f1 A[LOOP:9: B:277:0x05eb->B:279:0x05f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:293:0x063e  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z;
        zzjr zzjrVar;
        int i2;
        zzmn zzmnVar;
        zzmk zzmkVarZzm;
        zzxt zzxtVar;
        try {
            zzd zzdVar = null;
            try {
                switch (message.what) {
                    case 1:
                        z = true;
                        boolean z2 = message.arg1 != 0;
                        int i3 = message.arg2;
                        zzF(z2, i3 >> 4, true, i3 & 15);
                        zzD(message.what);
                        return z;
                    case 2:
                        z = true;
                        zzO();
                        zzD(message.what);
                        return z;
                    case 3:
                        z = true;
                        zzT((zzmb) message.obj);
                        zzD(message.what);
                        return z;
                    case 4:
                        z = true;
                        zzN((zzav) message.obj);
                        zzam(this.zzn.zzj(), true);
                        zzD(message.what);
                        return z;
                    case 5:
                        z = true;
                        this.zzB = (zznq) message.obj;
                        zzD(message.what);
                        return z;
                    case 6:
                        z = true;
                        zzX(false, true);
                        zzD(message.what);
                        return z;
                    case 7:
                        zzdt zzdtVar = (zzdt) message.obj;
                        try {
                            zzY(true, false, true, false);
                            int i4 = 0;
                            while (true) {
                                zznm[] zznmVarArr = this.zzb;
                                if (i4 >= 2) {
                                    this.zzg.zzd(this.zzu);
                                    this.zzz.zzd();
                                    this.zze.zzd();
                                    zzC(1);
                                    return true;
                                }
                                this.zzc[i4].zzw();
                                zznmVarArr[i4].zzI();
                                i4++;
                            }
                        } finally {
                            this.zzh.zzl(null);
                            this.zzi.zzb();
                            zzdtVar.zza();
                        }
                        break;
                    case 8:
                        zzxr zzxrVar = (zzxr) message.obj;
                        zzmn zzmnVar2 = this.zzr;
                        if (zzmnVar2.zzd(zzxrVar)) {
                            zzmk zzmkVarZzk = zzmnVar2.zzk();
                            if (zzmkVarZzk == null) {
                                throw null;
                            }
                            if (!zzmkVarZzk.zze) {
                                float f = this.zzn.zzj().zzb;
                                zzna zznaVar = this.zzH;
                                zzmkVarZzk.zzh(f, zznaVar.zza, zznaVar.zzl);
                            }
                            zzay(zzmkVarZzk.zzg.zza, zzmkVarZzk.zzq(), zzmkVarZzk.zzr());
                            if (zzmkVarZzk == zzmnVar2.zzm()) {
                                zzV(zzmkVarZzk.zzg.zzb, true);
                                zzar();
                                zzaJ(zzmkVarZzk);
                                zzna zznaVar2 = this.zzH;
                                zzxt zzxtVar2 = zznaVar2.zzb;
                                long j = zzmkVarZzk.zzg.zzb;
                                z = true;
                                this.zzH = zzaq(zzxtVar2, j, zznaVar2.zzc, j, false, 5);
                            } else {
                                z = true;
                            }
                            zzao();
                        } else {
                            z = true;
                            zzmk zzmkVarZzx = zzmnVar2.zzx(zzxrVar);
                            if (zzmkVarZzx != null) {
                                zzgvz.zzh(!zzmkVarZzx.zze);
                                float f2 = this.zzn.zzj().zzb;
                                zzna zznaVar3 = this.zzH;
                                zzmkVarZzx.zzh(f2, zznaVar3.zza, zznaVar3.zzl);
                                if (zzmnVar2.zze(zzxrVar)) {
                                    zzaj();
                                }
                            }
                        }
                        zzD(message.what);
                        return z;
                    case 9:
                        zzxr zzxrVar2 = (zzxr) message.obj;
                        zzmn zzmnVar3 = this.zzr;
                        if (zzmnVar3.zzd(zzxrVar2)) {
                            zzmnVar3.zzf(this.zzU);
                            zzao();
                        } else if (zzmnVar3.zze(zzxrVar2)) {
                            zzaj();
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 10:
                        this.zze.zzc((zzbl) message.obj);
                        zzae();
                        z = true;
                        zzD(message.what);
                        return z;
                    case 11:
                        int i5 = message.arg1;
                        this.zzP = i5;
                        int iZza = this.zzr.zza(this.zzH.zza, i5);
                        if ((iZza & 1) != 0) {
                            zzJ(true);
                        } else if ((iZza & 2) != 0) {
                            zzac();
                        }
                        zzau(false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 12:
                        boolean z3 = message.arg1 != 0;
                        this.zzQ = z3;
                        int iZzb = this.zzr.zzb(this.zzH.zza, z3);
                        if ((iZzb & 1) != 0) {
                            zzJ(true);
                        } else if ((iZzb & 2) != 0) {
                            zzac();
                        }
                        zzau(false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 13:
                        boolean z4 = message.arg1 != 0;
                        zzdt zzdtVar2 = (zzdt) message.obj;
                        if (this.zzR != z4) {
                            this.zzR = z4;
                            if (!z4) {
                                zznm[] zznmVarArr2 = this.zzb;
                                for (int i6 = 0; i6 < 2; i6++) {
                                    zznmVarArr2[i6].zzG();
                                }
                            }
                        }
                        if (zzdtVar2 != null) {
                            zzdtVar2.zza();
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 14:
                        zzne zzneVar = (zzne) message.obj;
                        if (zzneVar.zzf() == this.zzj) {
                            zzaG(zzneVar);
                            int i7 = this.zzH.zze;
                            if (i7 == 3 || i7 == 2) {
                                this.zzh.zzh(2);
                            }
                        } else {
                            this.zzh.zzd(15, zzneVar).zza();
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 15:
                        final zzne zzneVar2 = (zzne) message.obj;
                        Looper looperZzf = zzneVar2.zzf();
                        if (looperZzf.getThread().isAlive()) {
                            this.zzp.zzd(looperZzf, null).zzm(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzlu
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    zzmc.zzA(zzneVar2);
                                }
                            });
                        } else {
                            zzeh.zzc("TAG", "Trying to send message on a dead thread.");
                            zzneVar2.zzi(false);
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 16:
                        zzam((zzav) message.obj, false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 17:
                        zzlw zzlwVar = (zzlw) message.obj;
                        this.zzI.zza(1);
                        if (zzlwVar.zzb() != -1) {
                            this.zzT = new zzmb(new zzng(zzlwVar.zza(), zzlwVar.zzd()), zzlwVar.zzb(), zzlwVar.zzc());
                        }
                        zzag(this.zzs.zzl(zzlwVar.zza(), zzlwVar.zzd()), false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 18:
                        zzlw zzlwVar2 = (zzlw) message.obj;
                        int iZzc = message.arg1;
                        this.zzI.zza(1);
                        zzmz zzmzVar = this.zzs;
                        if (iZzc == -1) {
                            iZzc = zzmzVar.zzc();
                        }
                        zzag(zzmzVar.zzm(iZzc, zzlwVar2.zza(), zzlwVar2.zzd()), false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 19:
                        zzlx zzlxVar = (zzlx) message.obj;
                        this.zzI.zza(1);
                        zzmz zzmzVar2 = this.zzs;
                        int i8 = zzlxVar.zza;
                        zzag(zzmzVar2.zzo(0, 0, 0, null), false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 20:
                        int i9 = message.arg1;
                        int i10 = message.arg2;
                        zzzp zzzpVar = (zzzp) message.obj;
                        this.zzI.zza(1);
                        zzag(this.zzs.zzn(i9, i10, zzzpVar), false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 21:
                        zzzp zzzpVar2 = (zzzp) message.obj;
                        this.zzI.zza(1);
                        zzag(this.zzs.zzp(zzzpVar2), false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 22:
                        zzag(this.zzs.zzh(), true);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 23:
                        this.zzK = message.arg1 != 0;
                        zzal();
                        if (this.zzL && zzak()) {
                            zzJ(true);
                            zzau(false);
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 24:
                        this.zzA = message.arg1 != 0;
                        z = true;
                        zzD(message.what);
                        return z;
                    case 25:
                        zzad();
                        z = true;
                        zzD(message.what);
                        return z;
                    case 26:
                        zzad();
                        z = true;
                        zzD(message.what);
                        return z;
                    case 27:
                        int i11 = message.arg1;
                        int i12 = message.arg2;
                        List list = (List) message.obj;
                        this.zzI.zza(1);
                        zzag(this.zzs.zza(i11, i12, list), false);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 28:
                        zzkb zzkbVar = (zzkb) message.obj;
                        this.zzaa = zzkbVar;
                        this.zzr.zzc(this.zzH.zza, zzkbVar);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 29:
                        this.zzI.zza(1);
                        zzY(false, false, false, true);
                        this.zzg.zza(this.zzu);
                        zzC(true != this.zzH.zza.zzg() ? 2 : 4);
                        zzG();
                        this.zzs.zzd();
                        this.zzh.zzh(2);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 30:
                        Pair pair = (Pair) message.obj;
                        Object obj = pair.first;
                        zzdt zzdtVar3 = (zzdt) pair.second;
                        zznm[] zznmVarArr3 = this.zzb;
                        for (int i13 = 0; i13 < 2; i13++) {
                            zznmVarArr3[i13].zzJ(obj);
                        }
                        int i14 = this.zzH.zze;
                        if (i14 == 3 || i14 == 2) {
                            this.zzh.zzh(2);
                        }
                        if (zzdtVar3 != null) {
                            zzdtVar3.zza();
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 31:
                        zzd zzdVar2 = (zzd) message.obj;
                        int i15 = message.arg1;
                        this.zze.zzg(zzdVar2);
                        zzcd zzcdVar = this.zzz;
                        if (i15 != 0) {
                            zzdVar = zzdVar2;
                        }
                        zzcdVar.zzb(zzdVar);
                        zzG();
                        z = true;
                        zzD(message.what);
                        return z;
                    case 32:
                        zzE(((Float) message.obj).floatValue());
                        z = true;
                        zzD(message.what);
                        return z;
                    case 33:
                        int i16 = message.arg1;
                        zzna zznaVar4 = this.zzH;
                        zzI(zznaVar4.zzl, i16, zznaVar4.zzn, zznaVar4.zzm);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 34:
                        zzE(this.zzad);
                        z = true;
                        zzD(message.what);
                        return z;
                    case 35:
                        zzaeh zzaehVar = (zzaeh) message.obj;
                        zznm[] zznmVarArr4 = this.zzb;
                        for (int i17 = 0; i17 < 2; i17++) {
                            zznmVarArr4[i17].zzK(zzaehVar);
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 36:
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        if (!zBooleanValue) {
                            if (this.zzF != null && this.zzE && !this.zzh.zzb(37)) {
                                this.zzG++;
                            }
                            final int i18 = this.zzG;
                            if (i18 > 0) {
                                this.zzx.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzlt
                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.zza.zzw(i18);
                                    }
                                });
                            }
                            this.zzG = 0;
                            this.zzE = false;
                            this.zzh.zzk(37);
                            zzmb zzmbVar = this.zzF;
                            if (zzmbVar != null) {
                                zzT(zzmbVar);
                                this.zzF = null;
                                this.zzE = false;
                            }
                        }
                        this.zzD = zBooleanValue;
                        zzW();
                        z = true;
                        zzD(message.what);
                        return z;
                    case 37:
                        this.zzE = false;
                        zzmb zzmbVar2 = this.zzF;
                        if (zzmbVar2 != null) {
                            zzT(zzmbVar2);
                            this.zzF = null;
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 38:
                        this.zzC = (zznp) message.obj;
                        zzW();
                        z = true;
                        zzD(message.what);
                        return z;
                    case 39:
                        zznm[] zznmVarArr5 = this.zzb;
                        for (int i19 = 0; i19 < 2; i19++) {
                            zznmVarArr5[i19].zze();
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    case 40:
                        int i20 = message.arg1;
                        zznm[] zznmVarArr6 = this.zzb;
                        for (int i21 = 0; i21 < 2; i21++) {
                            zznmVarArr6[i21].zzM(i20);
                        }
                        z = true;
                        zzD(message.what);
                        return z;
                    default:
                        return false;
                }
            } catch (zzat e) {
                e = e;
                zzB(e, e.zzb == 1 ? true != e.zza ? 3003 : 3001 : 1000);
            } catch (zzhx e2) {
                e = e2;
                zzB(e, e.zza);
            } catch (zzjr e3) {
                e = e3;
                if (e.zzc == 1 && e.zzh == null) {
                    zznm[] zznmVarArr7 = this.zzb;
                    int i22 = e.zze;
                    zzmn zzmnVar4 = this.zzr;
                    zznm zznmVar = zznmVarArr7[i22];
                    zzmk zzmkVarZzm2 = zzmnVar4.zzm();
                    while (zzmkVarZzm2 != null && !zznmVar.zzp(zzmkVarZzm2)) {
                        zzmkVarZzm2 = zzmkVarZzm2.zzp();
                    }
                    if (zzmkVarZzm2 == null) {
                        zzmkVarZzm2 = zzmnVar4.zzo();
                    }
                    if (zzmkVarZzm2 != null) {
                        e = e.zzd(zzmkVarZzm2.zzg.zza);
                    }
                }
                if (e.zzc != 1 || (zzxtVar = e.zzh) == null) {
                    zzjrVar = this.zzY;
                    if (zzjrVar != null) {
                        zzjrVar.addSuppressed(e);
                        e = this.zzY;
                    }
                    if (e.zzc == 1) {
                        zzmnVar = this.zzr;
                        if (zzmnVar.zzm() != zzmnVar.zzp()) {
                            zzmkVarZzm = zzmnVar.zzm();
                            while (zzmkVarZzm != null && !Objects.equals(zzmkVarZzm.zzg.zza, e.zzh)) {
                                zzmkVarZzm = zzmkVarZzm.zzp();
                            }
                            if (zzmkVarZzm == null) {
                                zzmkVarZzm = zzmnVar.zzo();
                            }
                            while (zzmnVar.zzm() != zzmkVarZzm) {
                                zzmnVar.zzu();
                            }
                            zzmk zzmkVarZzm3 = zzmnVar.zzm();
                            zzmkVarZzm3.getClass();
                            zzD(message.what);
                            zzml zzmlVar = zzmkVarZzm3.zzg;
                            zzxt zzxtVar3 = zzmlVar.zza;
                            long j2 = zzmlVar.zzb;
                            this.zzH = zzaq(zzxtVar3, j2, zzmlVar.zzd, j2, true, 0);
                        }
                    }
                    if (e.zzi || !(this.zzY == null || (i2 = e.zza) == 5004 || i2 == 5003)) {
                        zzeh.zzf("ExoPlayerImplInternal", "Playback error", e);
                        zzY(true, false, true, false);
                        this.zzI.zza(0);
                        this.zzg.zzc(this.zzu);
                        this.zzz.zzc(this.zzH.zzl, 1);
                        zzC(1);
                        this.zzH = this.zzH.zzf(e);
                    } else {
                        zzeh.zzd("ExoPlayerImplInternal", "Recoverable renderer error", e);
                        if (this.zzY == null) {
                            this.zzY = e;
                        }
                        zzea zzeaVar = this.zzh;
                        zzeaVar.zzg(zzeaVar.zzd(25, e));
                    }
                } else {
                    int i23 = e.zze;
                    zzmn zzmnVar5 = this.zzr;
                    if (zzmnVar5.zzq(i23) != null && zzmnVar5.zzq(i23).zzg.zza.equals(zzxtVar) && this.zzb[i23].zzq(zzmnVar5.zzq(i23))) {
                        this.zzac = true;
                        zzac();
                        zzmk zzmkVarZzq = zzmnVar5.zzq(i23);
                        zzmk zzmkVarZzm4 = zzmnVar5.zzm();
                        if (zzmnVar5.zzm() != zzmkVarZzq) {
                            while (zzmkVarZzm4 != null && zzmkVarZzm4.zzp() != zzmkVarZzq) {
                                zzmkVarZzm4 = zzmkVarZzm4.zzp();
                            }
                        }
                        zzmnVar5.zzv(zzmkVarZzm4);
                        if (this.zzH.zze != 4) {
                            zzao();
                            this.zzh.zzh(2);
                        }
                    } else {
                        zzjrVar = this.zzY;
                        if (zzjrVar != null) {
                            zzjrVar.addSuppressed(e);
                            e = this.zzY;
                        }
                        if (e.zzc == 1) {
                            zzmnVar = this.zzr;
                            if (zzmnVar.zzm() != zzmnVar.zzp()) {
                                zzmkVarZzm = zzmnVar.zzm();
                                while (zzmkVarZzm != null) {
                                    zzmkVarZzm = zzmkVarZzm.zzp();
                                }
                                if (zzmkVarZzm == null) {
                                    zzmkVarZzm = zzmnVar.zzo();
                                }
                                while (zzmnVar.zzm() != zzmkVarZzm) {
                                    zzmnVar.zzu();
                                }
                                zzmk zzmkVarZzm5 = zzmnVar.zzm();
                                zzmkVarZzm5.getClass();
                                zzD(message.what);
                                zzml zzmlVar2 = zzmkVarZzm5.zzg;
                                zzxt zzxtVar4 = zzmlVar2.zza;
                                long j3 = zzmlVar2.zzb;
                                this.zzH = zzaq(zzxtVar4, j3, zzmlVar2.zzd, j3, true, 0);
                            }
                        }
                        if (e.zzi) {
                            zzeh.zzf("ExoPlayerImplInternal", "Playback error", e);
                            zzY(true, false, true, false);
                            this.zzI.zza(0);
                            this.zzg.zzc(this.zzu);
                            this.zzz.zzc(this.zzH.zzl, 1);
                            zzC(1);
                            this.zzH = this.zzH.zzf(e);
                        } else {
                            zzeh.zzf("ExoPlayerImplInternal", "Playback error", e);
                            zzY(true, false, true, false);
                            this.zzI.zza(0);
                            this.zzg.zzc(this.zzu);
                            this.zzz.zzc(this.zzH.zzl, 1);
                            zzC(1);
                            this.zzH = this.zzH.zzf(e);
                        }
                    }
                }
            } catch (zzup e4) {
                e = e4;
                zzB(e, e.zza);
            } catch (zzwu e5) {
                e = e5;
                zzB(e, 1002);
            } catch (IOException e6) {
                e = e6;
                zzB(e, 2000);
            } catch (RuntimeException e7) {
                e = e7;
                int i24 = 1004;
                if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                    i24 = 1000;
                }
                zzjr zzjrVarZzc = zzjr.zzc(e, i24);
                zzeh.zzf("ExoPlayerImplInternal", "Playback error", zzjrVarZzc);
                zzY(true, false, true, false);
                this.zzI.zza(0);
                this.zzg.zzc(this.zzu);
                this.zzz.zzc(this.zzH.zzl, 1);
                zzC(1);
                this.zzH = this.zzH.zzf(zzjrVarZzc);
            }
        } catch (zzat e8) {
            e = e8;
            z = true;
        } catch (zzhx e9) {
            e = e9;
            z = true;
        } catch (zzjr e10) {
            e = e10;
            z = true;
        } catch (zzup e11) {
            e = e11;
            z = true;
        } catch (zzwu e12) {
            e = e12;
            z = true;
        } catch (IOException e13) {
            e = e13;
            z = true;
        } catch (RuntimeException e14) {
            e = e14;
            z = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zza(float f) {
        this.zzh.zzh(34);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    public final void zzb(int i2) {
        this.zzh.zze(33, i2, 0).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzjo
    public final void zzc(zzav zzavVar) {
        this.zzh.zzd(16, zzavVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaeh
    public final void zzcT(long j, long j2, zzv zzvVar, @Nullable MediaFormat mediaFormat) {
        if (this.zzE) {
            this.zzh.zzc(37).zza();
        }
    }

    public final void zzd() {
        this.zzh.zzc(29).zza();
    }

    public final void zze(boolean z, int i2, int i3) {
        this.zzh.zze(1, z ? 1 : 0, (i3 << 4) | 1).zza();
    }

    public final void zzf(zzbf zzbfVar, int i2, long j) {
        this.zzh.zzd(3, new zzmb(zzbfVar, i2, j)).zza();
    }

    public final void zzg(zznp zznpVar) {
        this.zzh.zzd(38, zznpVar).zza();
    }

    public final void zzh() {
        this.zzh.zzc(6).zza();
    }

    public final void zzi(zzd zzdVar, boolean z) {
        this.zzh.zzf(31, 0, 0, zzdVar).zza();
    }

    public final void zzj(float f) {
        this.zzh.zzd(32, Float.valueOf(f)).zza();
    }

    public final void zzk(int i2, boolean z) {
        zzea zzeaVar = this.zzh;
        zzdz zzdzVarZze = zzeaVar.zze(40, i2, 0);
        if (z) {
            zzeaVar.zzg(zzdzVarZze);
        } else {
            zzdzVarZze.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zznc
    public final void zzl(zzne zzneVar) {
        if (!this.zzJ && this.zzj.getThread().isAlive()) {
            this.zzh.zzd(14, zzneVar).zza();
        } else {
            zzeh.zzc("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzneVar.zzi(false);
        }
    }

    public final boolean zzm(@Nullable Object obj, long j) {
        if (this.zzJ || !this.zzj.getThread().isAlive()) {
            return true;
        }
        zzdt zzdtVar = new zzdt(this.zzp);
        this.zzh.zzd(30, new Pair(obj, zzdtVar)).zza();
        if (j != C.TIME_UNSET) {
            return zzdtVar.zze(j);
        }
        return true;
    }

    public final boolean zzn() {
        if (this.zzJ || !this.zzj.getThread().isAlive()) {
            return true;
        }
        this.zzJ = true;
        zzdt zzdtVar = new zzdt(this.zzp);
        this.zzh.zzd(7, zzdtVar).zza();
        return zzdtVar.zze(this.zzt);
    }

    public final Looper zzo() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzmy
    public final void zzp() {
        zzea zzeaVar = this.zzh;
        zzeaVar.zzk(2);
        zzeaVar.zzh(22);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        this.zzh.zzd(8, zzxrVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzabq
    public final void zzr(@Nullable zzbl zzblVar) {
        this.zzh.zzd(10, zzblVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        this.zzh.zzd(9, (zzxr) zzzoVar).zza();
    }

    public final /* synthetic */ zzmk zzu(zzml zzmlVar, long j) {
        zzabv zzabvVarZze = this.zzg.zze(this.zzu);
        long j2 = this.zzaa.zzb;
        zzabs zzabsVar = this.zzf;
        zzmz zzmzVar = this.zzs;
        return new zzmk(this.zzc, j, this.zze, zzabvVarZze, zzmzVar, zzmlVar, zzabsVar, C.TIME_UNSET, false);
    }

    public final /* synthetic */ void zzv(int i2, boolean z) {
        this.zzw.zzB(i2, this.zzb[i2].zze(), z);
    }

    public final /* synthetic */ void zzw(int i2) {
        this.zzw.zzW(i2);
    }

    public final /* synthetic */ zzea zzy() {
        return this.zzh;
    }

    public final void zzz(List list, int i2, long j, zzzp zzzpVar) {
        this.zzh.zzd(17, new zzlw(list, zzzpVar, i2, j, null)).zza();
    }
}
