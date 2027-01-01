package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzlo extends zzf implements zzkc {
    public static final /* synthetic */ int zzd = 0;
    private final long zzA;
    private final zzdn zzB;
    private final zzfh zzC;

    @Nullable
    private final zzln zzD;
    private final zzke zzE;
    private final zzke zzF;
    private int zzG;
    private int zzH;
    private boolean zzI;
    private zznp zzJ;
    private zznq zzK;
    private zzkb zzL;
    private zzax zzM;
    private zzan zzN;

    @Nullable
    private Object zzO;

    @Nullable
    private Surface zzP;
    private int zzQ;
    private zzez zzR;
    private zzd zzS;
    private float zzT;
    private boolean zzU;
    private boolean zzV;
    private boolean zzW;
    private int zzX;
    private boolean zzY;
    private zzan zzZ;
    private zzna zzaa;
    private int zzab;
    private long zzac;
    private long zzad;
    private zzzp zzae;
    final zzabs zzb;
    final zzax zzc;
    private final zzdt zze = new zzdt(zzdp.zza);
    private final Context zzf;
    private final zzbb zzg;
    private final zzni[] zzh;
    private final zzni[] zzi;
    private final zzabr zzj;
    private final zzea zzk;
    private final zzma zzl;
    private final zzmc zzm;
    private final zzeg zzn;
    private final CopyOnWriteArraySet zzo;
    private final zzbd zzp;
    private final List zzq;
    private final boolean zzr;
    private final zznu zzs;
    private final Looper zzt;
    private final zzaca zzu;
    private final zzdp zzv;
    private final zzkk zzw;
    private final zzlj zzx;
    private final zzfw zzy;
    private final zzfy zzz;

    static {
        zzal.zzb("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public zzlo(zzka zzkaVar, @Nullable zzbb zzbbVar) {
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = zzfq.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 31 + String.valueOf(str).length() + 1);
            sb.append("Init ");
            sb.append(hexString);
            sb.append(" [AndroidXMedia3/1.11.0] [");
            sb.append(str);
            sb.append("]");
            zzeh.zzb("ExoPlayerImpl", sb.toString());
            this.zzf = zzkaVar.zza.getApplicationContext();
            this.zzs = (zznu) zzkaVar.zzh.apply(zzkaVar.zzb);
            this.zzX = zzkaVar.zzj;
            this.zzS = zzkaVar.zzk;
            this.zzQ = zzkaVar.zzl;
            this.zzU = false;
            this.zzA = zzkaVar.zzq;
            zzkk zzkkVar = new zzkk(this, null);
            this.zzw = zzkkVar;
            this.zzx = new zzlj(null);
            zzni[] zzniVarArrZza = ((zznn) zzkaVar.zzc.zza()).zza(new Handler(zzkaVar.zzi), zzkkVar, zzkkVar, zzkkVar, zzkkVar);
            this.zzh = zzniVarArrZza;
            int length = zzniVarArrZza.length;
            this.zzi = new zzni[2];
            int i2 = 0;
            while (true) {
                zzni[] zzniVarArr = this.zzi;
                int length2 = zzniVarArr.length;
                if (i2 >= 2) {
                    break;
                }
                zzni zzniVar = this.zzh[i2];
                zzniVarArr[i2] = null;
                i2++;
            }
            zzabr zzabrVar = (zzabr) zzkaVar.zze.zza();
            this.zzj = zzabrVar;
            zzaca zzacaVar = (zzaca) zzkaVar.zzg.zza();
            this.zzu = zzacaVar;
            this.zzr = zzkaVar.zzm;
            this.zzK = zzkaVar.zzn;
            this.zzJ = zzkaVar.zzo;
            Looper looper = zzkaVar.zzi;
            this.zzt = looper;
            zzdp zzdpVar = zzkaVar.zzb;
            this.zzv = zzdpVar;
            this.zzg = zzbbVar;
            this.zzad = C.TIME_UNSET;
            this.zzn = new zzeg(looper, zzdpVar, new zzec() { // from class: com.google.android.gms.internal.ads.zzli
                @Override // com.google.android.gms.internal.ads.zzec
                public final /* synthetic */ void zza(Object obj, zzs zzsVar) {
                    this.zza.zzJ((zzaz) obj, zzsVar);
                }
            });
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzo = copyOnWriteArraySet;
            this.zzq = new ArrayList();
            this.zzae = new zzzp(0);
            this.zzL = zzkb.zza;
            int length3 = this.zzh.length;
            zzabs zzabsVar = new zzabs(new zznl[2], new zzabk[2], zzbn.zza, null);
            this.zzb = zzabsVar;
            this.zzp = new zzbd();
            zzaw zzawVar = new zzaw();
            zzawVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzabrVar.zzf();
            zzawVar.zzb(29, true);
            zzawVar.zzb(23, false);
            zzawVar.zzb(25, false);
            zzawVar.zzb(33, false);
            zzawVar.zzb(26, false);
            zzawVar.zzb(34, false);
            zzax zzaxVarZze = zzawVar.zze();
            this.zzc = zzaxVarZze;
            zzaw zzawVar2 = new zzaw();
            zzawVar2.zzd(zzaxVarZze);
            zzawVar2.zza(4);
            zzawVar2.zza(10);
            this.zzM = zzawVar2.zze();
            this.zzk = zzdpVar.zzd(looper, null);
            zzma zzmaVar = new zzma() { // from class: com.google.android.gms.internal.ads.zzkl
                @Override // com.google.android.gms.internal.ads.zzma
                public final /* synthetic */ void zza(zzlz zzlzVar) {
                    this.zza.zzK(zzlzVar);
                }
            };
            this.zzl = zzmaVar;
            this.zzaa = zzna.zza(zzabsVar);
            this.zzs.zzx(zzbbVar, looper);
            final zzqn zzqnVar = new zzqn(zzkaVar.zzx);
            zzmc zzmcVar = new zzmc(this.zzf, this.zzh, this.zzi, zzabrVar, zzabsVar, (zzmg) zzkaVar.zzf.zza(), zzacaVar, 0, false, this.zzs, this.zzK, zzkaVar.zzA, zzkaVar.zzp, false, zzkaVar.zzy, false, looper, zzdpVar, zzmaVar, zzqnVar, null, this.zzL, this.zzx, zzkaVar.zzz);
            this.zzm = zzmcVar;
            Looper looperZzo = zzmcVar.zzo();
            this.zzT = 1.0f;
            zzan zzanVar = zzan.zza;
            this.zzN = zzanVar;
            this.zzZ = zzanVar;
            this.zzab = -1;
            int i3 = zzda.zza;
            this.zzV = true;
            zze(this.zzs);
            zzacaVar.zzf(new Handler(looper), this.zzs);
            copyOnWriteArraySet.add(this.zzw);
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 31) {
                final Context context = this.zzf;
                final boolean z = zzkaVar.zzv;
                zzdpVar.zzd(zzmcVar.zzo(), null).zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkd
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzqj zzqjVarZza = zzqj.zza(context);
                        if (zzqjVarZza == null) {
                            zzeh.zzc("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z) {
                            this.zzD(zzqjVarZza);
                        }
                        zzqnVar.zzb(zzqjVarZza.zzb());
                    }
                });
            }
            zzdn zzdnVar = new zzdn(0, looperZzo, looper, zzdpVar, new zzdm() { // from class: com.google.android.gms.internal.ads.zzkw
                @Override // com.google.android.gms.internal.ads.zzdm
                public final /* synthetic */ void zza(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    this.zza.zzL(((Integer) obj).intValue(), iIntValue);
                }
            });
            this.zzB = zzdnVar;
            zzdnVar.zzd(new Runnable() { // from class: com.google.android.gms.internal.ads.zzlb
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzM();
                }
            });
            new zzbz(zzkaVar.zza, looperZzo, zzkaVar.zzi, this.zzw, zzdpVar);
            boolean z2 = (zzkaVar.zzs == Integer.MAX_VALUE || zzkaVar.zzt == Integer.MAX_VALUE) ? false : true;
            zzfw zzfwVar = new zzfw(zzkaVar.zza, looperZzo, zzdpVar);
            this.zzy = zzfwVar;
            zzfwVar.zza(z2);
            this.zzz = new zzfy(zzkaVar.zza, looperZzo, zzdpVar);
            int i5 = zzm.zza;
            zzbv zzbvVar = zzbv.zza;
            this.zzR = zzez.zza;
            this.zzD = i4 >= 34 ? new zzln(this, zzkaVar.zza, null) : null;
            this.zzE = new zzke(this, 1, null);
            this.zzF = new zzke(this, 2, null);
            this.zzC = new zzfh(this, this.zzw, zzdpVar, zzkaVar.zzr, zzkaVar.zzs, zzkaVar.zzt, zzkaVar.zzu);
            zzmcVar.zzg(this.zzJ);
            zzmcVar.zzi(this.zzS, false);
            zzav(1, 3, this.zzS);
            zzav(2, 4, Integer.valueOf(this.zzQ));
            zzav(2, 5, 0);
            zzav(1, 9, Boolean.valueOf(this.zzU));
            zzav(6, 8, this.zzx);
            zzav(-1, 16, Integer.valueOf(this.zzX));
        } finally {
            this.zze.zza();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaf, reason: merged with bridge method [inline-methods] */
    public final void zzP(@Nullable zzjr zzjrVar) {
        zzna zznaVar = this.zzaa;
        zzna zznaVarZzam = zzam(zznaVar.zzh(zznaVar.zzb), SystemClock.elapsedRealtime());
        zznaVarZzam.zzr = zznaVarZzam.zzt;
        zznaVarZzam.zzs = 0L;
        zzna zznaVarZzan = zzan(zznaVarZzam, 1);
        if (zzjrVar != null) {
            zznaVarZzan = zznaVarZzan.zzf(zzjrVar);
        }
        this.zzG++;
        this.zzm.zzh();
        zzaj(zznaVarZzan, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    private final int zzag(zzna zznaVar) {
        zzbf zzbfVar = zznaVar.zza;
        return zzbfVar.zzg() ? this.zzab : zzbfVar.zzo(zznaVar.zzb.zza, this.zzp).zzc;
    }

    private final long zzah(zzna zznaVar) {
        zzxt zzxtVar = zznaVar.zzb;
        if (!zzxtVar.zzb()) {
            return zzfq.zzs(zzai(zznaVar));
        }
        zzbf zzbfVar = zznaVar.zza;
        zzbfVar.zzo(zzxtVar.zza, this.zzp);
        long j = zznaVar.zzc;
        if (j == C.TIME_UNSET) {
            long j2 = zzbfVar.zzb(zzag(zznaVar), this.zza, 0L).zzl;
            return zzfq.zzs(0L);
        }
        return zzfq.zzs(j) + zzfq.zzs(0L);
    }

    private final long zzai(zzna zznaVar) {
        zzbf zzbfVar = zznaVar.zza;
        if (zzbfVar.zzg()) {
            return zzfq.zzt(this.zzac);
        }
        long jZzl = zznaVar.zzq ? zznaVar.zzl(SystemClock.elapsedRealtime()) : zznaVar.zzt;
        if (zznaVar == this.zzaa) {
            long j = this.zzad;
            if (j == C.TIME_UNSET || jZzl >= j) {
                this.zzad = jZzl;
            } else {
                jZzl = j;
            }
        }
        zzxt zzxtVar = zznaVar.zzb;
        if (zzxtVar.zzb()) {
            return jZzl;
        }
        zzap(zzbfVar, zzxtVar, jZzl);
        return jZzl;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024d  */
    /* JADX WARN: Code duplicated, block: B:102:0x025a  */
    /* JADX WARN: Code duplicated, block: B:104:0x025f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0267  */
    /* JADX WARN: Code duplicated, block: B:107:0x026a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0272  */
    /* JADX WARN: Code duplicated, block: B:110:0x0279  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:114:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:118:0x0301  */
    /* JADX WARN: Code duplicated, block: B:120:0x0323  */
    /* JADX WARN: Code duplicated, block: B:122:0x0329  */
    /* JADX WARN: Code duplicated, block: B:123:0x0335  */
    /* JADX WARN: Code duplicated, block: B:126:0x033e  */
    /* JADX WARN: Code duplicated, block: B:128:0x034a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0358  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c  */
    /* JADX WARN: Code duplicated, block: B:135:0x037c  */
    /* JADX WARN: Code duplicated, block: B:138:0x038c  */
    /* JADX WARN: Code duplicated, block: B:141:0x039a  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:149:0x03be  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:158:0x040c  */
    /* JADX WARN: Code duplicated, block: B:160:0x041e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0422  */
    /* JADX WARN: Code duplicated, block: B:165:0x042f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0434  */
    /* JADX WARN: Code duplicated, block: B:168:0x0446  */
    /* JADX WARN: Code duplicated, block: B:169:0x0449  */
    /* JADX WARN: Code duplicated, block: B:172:0x0455  */
    /* JADX WARN: Code duplicated, block: B:173:0x0457  */
    /* JADX WARN: Code duplicated, block: B:175:0x0467  */
    /* JADX WARN: Code duplicated, block: B:178:0x0472  */
    /* JADX WARN: Code duplicated, block: B:180:0x0484  */
    /* JADX WARN: Code duplicated, block: B:182:0x0488  */
    /* JADX WARN: Code duplicated, block: B:185:0x0495  */
    /* JADX WARN: Code duplicated, block: B:188:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:191:0x04bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:201:0x04d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:215:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:219:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:224:0x0506 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x050c  */
    /* JADX WARN: Code duplicated, block: B:229:0x0514 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:231:0x051a  */
    /* JADX WARN: Code duplicated, block: B:234:0x052c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0153  */
    /* JADX WARN: Code duplicated, block: B:58:0x0159  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x0176  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184 A[LOOP:1: B:66:0x017e->B:68:0x0184, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01db  */
    /* JADX WARN: Code duplicated, block: B:82:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x020d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0235  */
    /* JADX WARN: Code duplicated, block: B:99:0x0247  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.gms.internal.ads.zzbf] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.google.android.gms.internal.ads.zzxt] */
    private final void zzaj(final zzna zznaVar, final int i2, boolean z, int i3, long j, int i4, boolean z2) {
        int i5;
        int i6;
        Pair pair;
        int i7;
        boolean zBooleanValue;
        final int iIntValue;
        final zzak zzakVar;
        zzam zzamVarZza;
        List list;
        int i8;
        zzap zzapVar;
        int i9;
        zzbf zzbfVarZzq;
        zzan zzanVarZzx;
        boolean zEquals;
        int i10;
        int i11;
        int i12;
        zzjr zzjrVar;
        zzjr zzjrVar2;
        zzabs zzabsVar;
        zzabs zzabsVar2;
        zzax zzaxVar;
        zzbb zzbbVar;
        zzf zzfVar;
        zzbf zzbfVarZzq2;
        zzbb zzbbVar2;
        boolean z3;
        zzbf zzbfVarZzq3;
        ?? r14;
        int iZzi;
        int i13;
        boolean z4;
        ?? Zzq;
        int iZzs;
        ?? r5;
        zzbf zzbfVarZzq4;
        long j2;
        zzbf zzbfVarZzq5;
        boolean z5;
        boolean zZzg;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i14;
        boolean z11;
        int i15;
        boolean z12;
        zzax zzaxVarZze;
        zzeg zzegVar;
        zzbd zzbdVar;
        int i16;
        int i17;
        Object obj;
        zzak zzakVar2;
        Object obj2;
        zzxt zzxtVar;
        boolean zZzb;
        long j3;
        long jZzak;
        long jZzak2;
        int iZzs2;
        int iZzr;
        int i18;
        Object obj3;
        zzak zzakVar3;
        Object obj4;
        long jZzs;
        long jZzs2;
        final int i19 = i3;
        zzna zznaVar2 = this.zzaa;
        this.zzaa = zznaVar;
        if (z) {
            this.zzad = C.TIME_UNSET;
        } else {
            ?? r6 = zznaVar2.zzb;
            zzxt zzxtVar2 = zznaVar.zzb;
            if (r6.equals(zzxtVar2)) {
                zzbf zzbfVar = zznaVar2.zza;
                if (!zzbfVar.zzg()) {
                    zzbf zzbfVar2 = zznaVar.zza;
                    if (!zzbfVar2.zzg()) {
                        Object obj5 = r6.zza;
                        zzbd zzbdVar2 = this.zzp;
                        boolean z13 = zzbfVar.zzo(obj5, zzbdVar2).zzf;
                        boolean z14 = zzbfVar2.zzo(zzxtVar2.zza, zzbdVar2).zzf;
                        if (z13 && !z14) {
                            this.zzad = C.TIME_UNSET;
                        }
                    }
                }
            } else {
                this.zzad = C.TIME_UNSET;
            }
        }
        zzbf zzbfVar3 = zznaVar.zza;
        if (!zzbfVar3.zzg()) {
            Object obj6 = zznaVar.zzb.zza;
            zzgvz.zzi(zzbfVar3.zze(obj6) != -1, String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", obj6, zzbfVar3.getClass().getName(), Integer.valueOf(zzbfVar3.zza())));
        }
        zzbf zzbfVar4 = zznaVar2.zza;
        boolean zEquals2 = zzbfVar4.equals(zzbfVar3);
        if (!zzbfVar3.zzg() || !zzbfVar4.zzg()) {
            i5 = 3;
            if (zzbfVar3.zzg() != zzbfVar4.zzg()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else {
                zzxt zzxtVar3 = zznaVar2.zzb;
                Object obj7 = zzxtVar3.zza;
                zzbd zzbdVar3 = this.zzp;
                int i20 = zzbfVar4.zzo(obj7, zzbdVar3).zzc;
                zzbe zzbeVar = this.zza;
                Object obj8 = zzbfVar4.zzb(i20, zzbeVar, 0L).zzb;
                i6 = 0;
                zzxt zzxtVar4 = zznaVar.zzb;
                if (!obj8.equals(zzbfVar3.zzb(zzbfVar3.zzo(zzxtVar4.zza, zzbdVar3).zzc, zzbeVar, 0L).zzb)) {
                    if (!z) {
                        if (!zEquals2) {
                            g0.e();
                            return;
                        }
                        i7 = 3;
                    } else if (i19 == 0) {
                        i19 = 0;
                        i7 = 1;
                    } else if (i19 == 1) {
                        i7 = 2;
                    } else {
                        if (!zEquals2) {
                            g0.e();
                            return;
                        }
                        i7 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
                } else if (!z || i19 != 0) {
                    pair = new Pair(Boolean.FALSE, -1);
                } else if (zzxtVar3.zzd < zzxtVar4.zzd) {
                    pair = new Pair(Boolean.TRUE, 0);
                    i19 = 0;
                } else {
                    i19 = 0;
                    pair = new Pair(Boolean.FALSE, -1);
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (zzbfVar3.zzg()) {
                    zzakVar = null;
                } else {
                    zzakVar = zzbfVar3.zzb(zzbfVar3.zzo(zznaVar.zzb.zza, this.zzp).zzc, this.zza, 0L).zzd;
                }
                this.zzZ = zzan.zza;
            } else {
                zzakVar = null;
            }
            if (zBooleanValue || !zznaVar2.zzj.equals(zznaVar.zzj)) {
                zzamVarZza = this.zzZ.zza();
                list = zznaVar.zzj;
                for (i8 = i6; i8 < list.size(); i8++) {
                    zzapVar = (zzap) list.get(i8);
                    for (i9 = i6; i9 < zzapVar.zza(); i9++) {
                        zzapVar.zzb(i9).zza(zzamVarZza);
                    }
                }
                this.zzZ = zzamVarZza.zzx();
            }
            zzbfVarZzq = zzq();
            if (zzbfVarZzq.zzg()) {
                zzanVarZzx = this.zzZ;
            } else {
                zzak zzakVar4 = zzbfVarZzq.zzb(zzs(), this.zza, 0L).zzd;
                zzam zzamVarZza2 = this.zzZ.zza();
                zzamVarZza2.zzw(zzakVar4.zzd);
                zzanVarZzx = zzamVarZza2.zzx();
            }
            zEquals = zzanVarZzx.equals(this.zzN);
            this.zzN = zzanVarZzx;
            if (zznaVar2.zzl != zznaVar.zzl) {
                i10 = 1;
            } else {
                i10 = i6;
            }
            if (zznaVar2.zze != zznaVar.zze) {
                i11 = 1;
            } else {
                i11 = i6;
            }
            if (i11 == 0 || i10 != 0) {
                zzat();
            }
            if (zznaVar2.zzg != zznaVar.zzg) {
                i12 = 1;
            } else {
                i12 = i6;
            }
            if (!zEquals2) {
                this.zzn.zze(i6, new zzeb() { // from class: com.google.android.gms.internal.ads.zzle
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj9) {
                        int i21 = zzlo.zzd;
                        ((zzaz) obj9).zzb(zznaVar.zza, i2);
                    }
                });
            }
            if (z) {
                zzbdVar = new zzbd();
                if (zzbfVar4.zzg()) {
                    i16 = i4;
                    i17 = i16;
                    obj = null;
                    zzakVar2 = null;
                    obj2 = null;
                } else {
                    Object obj9 = zznaVar2.zzb.zza;
                    zzbfVar4.zzo(obj9, zzbdVar);
                    int i21 = zzbdVar.zzc;
                    int iZze = zzbfVar4.zze(obj9);
                    zzbe zzbeVar2 = this.zza;
                    obj = zzbfVar4.zzb(i21, zzbeVar2, 0L).zzb;
                    zzakVar2 = zzbeVar2.zzd;
                    obj2 = obj9;
                    i16 = i21;
                    i17 = iZze;
                }
                zzxtVar = zznaVar2.zzb;
                if (i19 == 0) {
                    zZzb = zzxtVar.zzb();
                    j3 = zznaVar2.zzt;
                    if (zZzb) {
                        jZzak = j3;
                        jZzak2 = zzak(zznaVar2);
                    } else {
                        jZzak = j3;
                        jZzak2 = jZzak;
                    }
                } else if (zzxtVar.zzb()) {
                    jZzak = zzbdVar.zzh(zzxtVar.zzb, zzxtVar.zzc);
                    jZzak2 = zzak(zznaVar2);
                } else {
                    if (zzxtVar.zze != -1) {
                        jZzak = zzak(this.zzaa);
                    } else {
                        jZzak = zzbdVar.zzd;
                    }
                    jZzak2 = jZzak;
                }
                String str = zzfq.zza;
                zzxt zzxtVar5 = zznaVar2.zzb;
                final zzba zzbaVar = new zzba(obj, i16, zzakVar2, obj2, i17, zzfq.zzs(jZzak), zzfq.zzs(jZzak2), zzxtVar5.zzb, zzxtVar5.zzc);
                iZzs2 = zzs();
                iZzr = zzr();
                if (this.zzaa.zza.zzg()) {
                    i18 = iZzr;
                    obj3 = null;
                    zzakVar3 = null;
                    obj4 = null;
                } else {
                    zzna zznaVar3 = this.zzaa;
                    Object obj10 = zznaVar3.zzb.zza;
                    zznaVar3.zza.zzo(obj10, this.zzp);
                    int iZze2 = this.zzaa.zza.zze(obj10);
                    zzbf zzbfVar5 = this.zzaa.zza;
                    zzbe zzbeVar3 = this.zza;
                    i18 = iZze2;
                    obj3 = zzbfVar5.zzb(iZzs2, zzbeVar3, 0L).zzb;
                    zzakVar3 = zzbeVar3.zzd;
                    obj4 = obj10;
                }
                jZzs = zzfq.zzs(j);
                if (this.zzaa.zzb.zzb()) {
                    jZzs2 = zzfq.zzs(zzak(this.zzaa));
                } else {
                    jZzs2 = jZzs;
                }
                zzxt zzxtVar6 = this.zzaa.zzb;
                final zzba zzbaVar2 = new zzba(obj3, iZzs2, zzakVar3, obj4, i18, jZzs, jZzs2, zzxtVar6.zzb, zzxtVar6.zzc);
                this.zzn.zze(11, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlf
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzo(zzbaVar, zzbaVar2, i19);
                    }
                });
            } else {
                i10 = i10;
                zEquals = zEquals;
            }
            if (zBooleanValue) {
                this.zzn.zze(1, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlg
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzc(zzakVar, iIntValue);
                    }
                });
            }
            zzjrVar = zznaVar2.zzf;
            zzjrVar2 = zznaVar.zzf;
            if (zzjrVar != zzjrVar2) {
                zzegVar = this.zzn;
                zzegVar.zze(10, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlh
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzn(zznaVar.zzf);
                    }
                });
                if (zzjrVar2 != null) {
                    zzegVar.zze(10, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkm
                        @Override // com.google.android.gms.internal.ads.zzeb
                        public final /* synthetic */ void zza(Object obj11) {
                            int i22 = zzlo.zzd;
                            ((zzaz) obj11).zzm(zznaVar.zzf);
                        }
                    });
                }
            }
            zzabsVar = zznaVar2.zzi;
            zzabsVar2 = zznaVar.zzi;
            if (zzabsVar != zzabsVar2) {
                this.zzj.zzs(zzabsVar2.zze);
                this.zzn.zze(2, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkn
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzd(zznaVar.zzi.zzd);
                    }
                });
            }
            if (!zEquals) {
                final zzan zzanVar = this.zzN;
                this.zzn.zze(14, new zzeb() { // from class: com.google.android.gms.internal.ads.zzko
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zze(zzanVar);
                    }
                });
            }
            if (i12 != 0) {
                this.zzn.zze(i5, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkp
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzf(zznaVar.zzg);
                    }
                });
            }
            if (i11 == 0 || i10 != 0) {
                this.zzn.zze(-1, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkq
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        zzna zznaVar4 = zznaVar;
                        ((zzaz) obj11).zzh(zznaVar4.zzl, zznaVar4.zze);
                    }
                });
            }
            if (i11 != 0) {
                this.zzn.zze(4, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkr
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzi(zznaVar.zze);
                    }
                });
            }
            if (i10 == 0 || zznaVar2.zzm != zznaVar.zzm) {
                this.zzn.zze(5, new zzeb() { // from class: com.google.android.gms.internal.ads.zzks
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        zzna zznaVar4 = zznaVar;
                        ((zzaz) obj11).zzj(zznaVar4.zzl, zznaVar4.zzm);
                    }
                });
            }
            if (zznaVar2.zzn != zznaVar.zzn) {
                this.zzn.zze(6, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkt
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzk(zznaVar.zzn);
                    }
                });
            }
            if (zznaVar2.zzm() != zznaVar.zzm()) {
                this.zzn.zze(7, new zzeb() { // from class: com.google.android.gms.internal.ads.zzku
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzl(zznaVar.zzm());
                    }
                });
            }
            if (!zznaVar2.zzo.equals(zznaVar.zzo)) {
                this.zzn.zze(12, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkv
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        int i22 = zzlo.zzd;
                        ((zzaz) obj11).zzp(zznaVar.zzo);
                    }
                });
            }
            zzaxVar = this.zzM;
            zzbbVar = this.zzg;
            zzax zzaxVar2 = this.zzc;
            String str2 = zzfq.zza;
            boolean zZzx = zzbbVar.zzx();
            zzfVar = (zzf) zzbbVar;
            zzbfVarZzq2 = zzfVar.zzq();
            if (!zzbfVarZzq2.zzg()) {
                zzbbVar2 = zzbbVar;
                z3 = zzbfVarZzq2.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzh;
                zzbfVarZzq3 = zzfVar.zzq();
                if (zzbfVarZzq3.zzg()) {
                    i13 = -1;
                    r14 = 0;
                    z4 = false;
                } else {
                    int iZzs3 = zzfVar.zzs();
                    zzfVar.zzl();
                    zzfVar.zzm();
                    r14 = 0;
                    r14 = 0;
                    iZzi = zzbfVarZzq3.zzi(iZzs3, 0, false);
                    i13 = -1;
                    if (iZzi != -1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                Zzq = zzfVar.zzq();
                if (Zzq.zzg()) {
                    r5 = r14;
                } else {
                    iZzs = zzfVar.zzs();
                    zzfVar.zzl();
                    zzfVar.zzm();
                    if (Zzq.zzh(iZzs, r14, r14) != i13) {
                        r5 = 1;
                    } else {
                        r5 = r14;
                    }
                }
                zzbfVarZzq4 = zzfVar.zzq();
                if (!zzbfVarZzq4.zzg()) {
                    j2 = 0;
                    boolean z15 = zzbfVarZzq4.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzb();
                    zzbfVarZzq5 = zzfVar.zzq();
                    if (zzbfVarZzq5.zzg() && zzbfVarZzq5.zzb(zzfVar.zzs(), zzfVar.zza, j2).zzi) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zZzg = zzbbVar2.zzq().zzg();
                    zzaw zzawVar = new zzaw();
                    zzawVar.zzd(zzaxVar2);
                    boolean z16 = !zZzx;
                    zzawVar.zzb(4, z16);
                    if (z3 || zZzx) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    zzawVar.zzb(5, z6);
                    if (z4 || zZzx) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    zzawVar.zzb(6, z7);
                    if (!zZzg || (!(z4 || !z15 || z3) || zZzx)) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    zzawVar.zzb(7, z8);
                    if (r5 != 0 || zZzx) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                    zzawVar.zzb(8, z9);
                    if (!zZzg || ((r5 == 0 && !(z15 && z5)) || zZzx)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    zzawVar.zzb(9, z10);
                    zzawVar.zzb(10, z16);
                    if (z3 || zZzx) {
                        i14 = 11;
                        z11 = false;
                    } else {
                        i14 = 11;
                        z11 = true;
                    }
                    zzawVar.zzb(i14, z11);
                    if (z3 || zZzx) {
                        i15 = 12;
                        z12 = false;
                    } else {
                        i15 = 12;
                        z12 = true;
                    }
                    zzawVar.zzb(i15, z12);
                    zzaxVarZze = zzawVar.zze();
                    this.zzM = zzaxVarZze;
                    if (!zzaxVarZze.equals(zzaxVar)) {
                        this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                            @Override // com.google.android.gms.internal.ads.zzeb
                            public final /* synthetic */ void zza(Object obj11) {
                                this.zza.zzN((zzaz) obj11);
                            }
                        });
                    }
                    this.zzn.zzf();
                }
                j2 = 0;
                zzbfVarZzq5 = zzfVar.zzq();
                if (zzbfVarZzq5.zzg()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                zZzg = zzbbVar2.zzq().zzg();
                zzaw zzawVar2 = new zzaw();
                zzawVar2.zzd(zzaxVar2);
                boolean z17 = !zZzx;
                zzawVar2.zzb(4, z17);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                zzawVar2.zzb(5, z6);
                if (z4) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                zzawVar2.zzb(6, z7);
                if (zZzg) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                zzawVar2.zzb(7, z8);
                if (r5 != 0) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                zzawVar2.zzb(8, z9);
                if (zZzg) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                zzawVar2.zzb(9, z10);
                zzawVar2.zzb(10, z17);
                if (z3) {
                    i14 = 11;
                    z11 = false;
                } else {
                    i14 = 11;
                    z11 = false;
                }
                zzawVar2.zzb(i14, z11);
                if (z3) {
                    i15 = 12;
                    z12 = false;
                } else {
                    i15 = 12;
                    z12 = false;
                }
                zzawVar2.zzb(i15, z12);
                zzaxVarZze = zzawVar2.zze();
                this.zzM = zzaxVarZze;
                if (!zzaxVarZze.equals(zzaxVar)) {
                    this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                        @Override // com.google.android.gms.internal.ads.zzeb
                        public final /* synthetic */ void zza(Object obj11) {
                            this.zza.zzN((zzaz) obj11);
                        }
                    });
                }
                this.zzn.zzf();
            }
            zzbbVar2 = zzbbVar;
            zzbfVarZzq3 = zzfVar.zzq();
            if (zzbfVarZzq3.zzg()) {
                i13 = -1;
                r14 = 0;
                z4 = false;
            } else {
                int iZzs4 = zzfVar.zzs();
                zzfVar.zzl();
                zzfVar.zzm();
                r14 = 0;
                r14 = 0;
                iZzi = zzbfVarZzq3.zzi(iZzs4, 0, false);
                i13 = -1;
                if (iZzi != -1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            Zzq = zzfVar.zzq();
            if (Zzq.zzg()) {
                r5 = r14;
            } else {
                iZzs = zzfVar.zzs();
                zzfVar.zzl();
                zzfVar.zzm();
                if (Zzq.zzh(iZzs, r14, r14) != i13) {
                    r5 = 1;
                } else {
                    r5 = r14;
                }
            }
            zzbfVarZzq4 = zzfVar.zzq();
            if (!zzbfVarZzq4.zzg()) {
                j2 = 0;
                if (zzbfVarZzq4.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzb()) {
                }
                zzbfVarZzq5 = zzfVar.zzq();
                if (zzbfVarZzq5.zzg()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                zZzg = zzbbVar2.zzq().zzg();
                zzaw zzawVar3 = new zzaw();
                zzawVar3.zzd(zzaxVar2);
                boolean z18 = !zZzx;
                zzawVar3.zzb(4, z18);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                zzawVar3.zzb(5, z6);
                if (z4) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                zzawVar3.zzb(6, z7);
                if (zZzg) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                zzawVar3.zzb(7, z8);
                if (r5 != 0) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                zzawVar3.zzb(8, z9);
                if (zZzg) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                zzawVar3.zzb(9, z10);
                zzawVar3.zzb(10, z18);
                if (z3) {
                    i14 = 11;
                    z11 = false;
                } else {
                    i14 = 11;
                    z11 = false;
                }
                zzawVar3.zzb(i14, z11);
                if (z3) {
                    i15 = 12;
                    z12 = false;
                } else {
                    i15 = 12;
                    z12 = false;
                }
                zzawVar3.zzb(i15, z12);
                zzaxVarZze = zzawVar3.zze();
                this.zzM = zzaxVarZze;
                if (!zzaxVarZze.equals(zzaxVar)) {
                    this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                        @Override // com.google.android.gms.internal.ads.zzeb
                        public final /* synthetic */ void zza(Object obj11) {
                            this.zza.zzN((zzaz) obj11);
                        }
                    });
                }
                this.zzn.zzf();
            }
            j2 = 0;
            zzbfVarZzq5 = zzfVar.zzq();
            if (zzbfVarZzq5.zzg()) {
                z5 = false;
            } else {
                z5 = false;
            }
            zZzg = zzbbVar2.zzq().zzg();
            zzaw zzawVar4 = new zzaw();
            zzawVar4.zzd(zzaxVar2);
            boolean z19 = !zZzx;
            zzawVar4.zzb(4, z19);
            if (z3) {
                z6 = false;
            } else {
                z6 = false;
            }
            zzawVar4.zzb(5, z6);
            if (z4) {
                z7 = false;
            } else {
                z7 = false;
            }
            zzawVar4.zzb(6, z7);
            if (zZzg) {
                z8 = false;
            } else {
                z8 = false;
            }
            zzawVar4.zzb(7, z8);
            if (r5 != 0) {
                z9 = false;
            } else {
                z9 = false;
            }
            zzawVar4.zzb(8, z9);
            if (zZzg) {
                z10 = false;
            } else {
                z10 = false;
            }
            zzawVar4.zzb(9, z10);
            zzawVar4.zzb(10, z19);
            if (z3) {
                i14 = 11;
                z11 = false;
            } else {
                i14 = 11;
                z11 = false;
            }
            zzawVar4.zzb(i14, z11);
            if (z3) {
                i15 = 12;
                z12 = false;
            } else {
                i15 = 12;
                z12 = false;
            }
            zzawVar4.zzb(i15, z12);
            zzaxVarZze = zzawVar4.zze();
            this.zzM = zzaxVarZze;
            if (!zzaxVarZze.equals(zzaxVar)) {
                this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj11) {
                        this.zza.zzN((zzaz) obj11);
                    }
                });
            }
            this.zzn.zzf();
        }
        i5 = 3;
        pair = new Pair(Boolean.FALSE, -1);
        i6 = 0;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (zzbfVar3.zzg()) {
                zzakVar = zzbfVar3.zzb(zzbfVar3.zzo(zznaVar.zzb.zza, this.zzp).zzc, this.zza, 0L).zzd;
            } else {
                zzakVar = null;
            }
            this.zzZ = zzan.zza;
        } else {
            zzakVar = null;
        }
        if (zBooleanValue) {
            zzamVarZza = this.zzZ.zza();
            list = zznaVar.zzj;
            while (i8 < list.size()) {
                zzapVar = (zzap) list.get(i8);
                while (i9 < zzapVar.zza()) {
                    zzapVar.zzb(i9).zza(zzamVarZza);
                }
            }
            this.zzZ = zzamVarZza.zzx();
        } else {
            zzamVarZza = this.zzZ.zza();
            list = zznaVar.zzj;
            while (i8 < list.size()) {
                zzapVar = (zzap) list.get(i8);
                while (i9 < zzapVar.zza()) {
                    zzapVar.zzb(i9).zza(zzamVarZza);
                }
            }
            this.zzZ = zzamVarZza.zzx();
        }
        zzbfVarZzq = zzq();
        if (zzbfVarZzq.zzg()) {
            zzanVarZzx = this.zzZ;
        } else {
            zzak zzakVar5 = zzbfVarZzq.zzb(zzs(), this.zza, 0L).zzd;
            zzam zzamVarZza3 = this.zzZ.zza();
            zzamVarZza3.zzw(zzakVar5.zzd);
            zzanVarZzx = zzamVarZza3.zzx();
        }
        zEquals = zzanVarZzx.equals(this.zzN);
        this.zzN = zzanVarZzx;
        if (zznaVar2.zzl != zznaVar.zzl) {
            i10 = 1;
        } else {
            i10 = i6;
        }
        if (zznaVar2.zze != zznaVar.zze) {
            i11 = 1;
        } else {
            i11 = i6;
        }
        if (i11 == 0) {
            zzat();
        } else {
            zzat();
        }
        if (zznaVar2.zzg != zznaVar.zzg) {
            i12 = 1;
        } else {
            i12 = i6;
        }
        if (!zEquals2) {
            this.zzn.zze(i6, new zzeb() { // from class: com.google.android.gms.internal.ads.zzle
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj11) {
                    int i22 = zzlo.zzd;
                    ((zzaz) obj11).zzb(zznaVar.zza, i2);
                }
            });
        }
        if (z) {
            zzbdVar = new zzbd();
            if (zzbfVar4.zzg()) {
                Object obj11 = zznaVar2.zzb.zza;
                zzbfVar4.zzo(obj11, zzbdVar);
                int i22 = zzbdVar.zzc;
                int iZze3 = zzbfVar4.zze(obj11);
                zzbe zzbeVar4 = this.zza;
                obj = zzbfVar4.zzb(i22, zzbeVar4, 0L).zzb;
                zzakVar2 = zzbeVar4.zzd;
                obj2 = obj11;
                i16 = i22;
                i17 = iZze3;
            } else {
                i16 = i4;
                i17 = i16;
                obj = null;
                zzakVar2 = null;
                obj2 = null;
            }
            zzxtVar = zznaVar2.zzb;
            if (i19 == 0) {
                zZzb = zzxtVar.zzb();
                j3 = zznaVar2.zzt;
                if (zZzb) {
                    jZzak = j3;
                    jZzak2 = zzak(zznaVar2);
                } else {
                    jZzak = j3;
                    jZzak2 = jZzak;
                }
            } else if (zzxtVar.zzb()) {
                jZzak = zzbdVar.zzh(zzxtVar.zzb, zzxtVar.zzc);
                jZzak2 = zzak(zznaVar2);
            } else {
                if (zzxtVar.zze != -1) {
                    jZzak = zzak(this.zzaa);
                } else {
                    jZzak = zzbdVar.zzd;
                }
                jZzak2 = jZzak;
            }
            String str3 = zzfq.zza;
            zzxt zzxtVar7 = zznaVar2.zzb;
            final zzba zzbaVar3 = new zzba(obj, i16, zzakVar2, obj2, i17, zzfq.zzs(jZzak), zzfq.zzs(jZzak2), zzxtVar7.zzb, zzxtVar7.zzc);
            iZzs2 = zzs();
            iZzr = zzr();
            if (this.zzaa.zza.zzg()) {
                zzna zznaVar4 = this.zzaa;
                Object obj12 = zznaVar4.zzb.zza;
                zznaVar4.zza.zzo(obj12, this.zzp);
                int iZze4 = this.zzaa.zza.zze(obj12);
                zzbf zzbfVar6 = this.zzaa.zza;
                zzbe zzbeVar5 = this.zza;
                i18 = iZze4;
                obj3 = zzbfVar6.zzb(iZzs2, zzbeVar5, 0L).zzb;
                zzakVar3 = zzbeVar5.zzd;
                obj4 = obj12;
            } else {
                i18 = iZzr;
                obj3 = null;
                zzakVar3 = null;
                obj4 = null;
            }
            jZzs = zzfq.zzs(j);
            if (this.zzaa.zzb.zzb()) {
                jZzs2 = zzfq.zzs(zzak(this.zzaa));
            } else {
                jZzs2 = jZzs;
            }
            zzxt zzxtVar8 = this.zzaa.zzb;
            final zzba zzbaVar4 = new zzba(obj3, iZzs2, zzakVar3, obj4, i18, jZzs, jZzs2, zzxtVar8.zzb, zzxtVar8.zzc);
            this.zzn.zze(11, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlf
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzo(zzbaVar3, zzbaVar4, i19);
                }
            });
        } else {
            i10 = i10;
            zEquals = zEquals;
        }
        if (zBooleanValue) {
            this.zzn.zze(1, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlg
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzc(zzakVar, iIntValue);
                }
            });
        }
        zzjrVar = zznaVar2.zzf;
        zzjrVar2 = zznaVar.zzf;
        if (zzjrVar != zzjrVar2) {
            zzegVar = this.zzn;
            zzegVar.zze(10, new zzeb() { // from class: com.google.android.gms.internal.ads.zzlh
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzn(zznaVar.zzf);
                }
            });
            if (zzjrVar2 != null) {
                zzegVar.zze(10, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkm
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj13) {
                        int i23 = zzlo.zzd;
                        ((zzaz) obj13).zzm(zznaVar.zzf);
                    }
                });
            }
        }
        zzabsVar = zznaVar2.zzi;
        zzabsVar2 = zznaVar.zzi;
        if (zzabsVar != zzabsVar2) {
            this.zzj.zzs(zzabsVar2.zze);
            this.zzn.zze(2, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkn
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzd(zznaVar.zzi.zzd);
                }
            });
        }
        if (!zEquals) {
            final zzan zzanVar2 = this.zzN;
            this.zzn.zze(14, new zzeb() { // from class: com.google.android.gms.internal.ads.zzko
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zze(zzanVar2);
                }
            });
        }
        if (i12 != 0) {
            this.zzn.zze(i5, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkp
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzf(zznaVar.zzg);
                }
            });
        }
        if (i11 == 0) {
            this.zzn.zze(-1, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkq
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    zzna zznaVar5 = zznaVar;
                    ((zzaz) obj13).zzh(zznaVar5.zzl, zznaVar5.zze);
                }
            });
        } else {
            this.zzn.zze(-1, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkq
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    zzna zznaVar5 = zznaVar;
                    ((zzaz) obj13).zzh(zznaVar5.zzl, zznaVar5.zze);
                }
            });
        }
        if (i11 != 0) {
            this.zzn.zze(4, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkr
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzi(zznaVar.zze);
                }
            });
        }
        if (i10 == 0) {
            this.zzn.zze(5, new zzeb() { // from class: com.google.android.gms.internal.ads.zzks
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    zzna zznaVar5 = zznaVar;
                    ((zzaz) obj13).zzj(zznaVar5.zzl, zznaVar5.zzm);
                }
            });
        } else {
            this.zzn.zze(5, new zzeb() { // from class: com.google.android.gms.internal.ads.zzks
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    zzna zznaVar5 = zznaVar;
                    ((zzaz) obj13).zzj(zznaVar5.zzl, zznaVar5.zzm);
                }
            });
        }
        if (zznaVar2.zzn != zznaVar.zzn) {
            this.zzn.zze(6, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkt
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzk(zznaVar.zzn);
                }
            });
        }
        if (zznaVar2.zzm() != zznaVar.zzm()) {
            this.zzn.zze(7, new zzeb() { // from class: com.google.android.gms.internal.ads.zzku
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzl(zznaVar.zzm());
                }
            });
        }
        if (!zznaVar2.zzo.equals(zznaVar.zzo)) {
            this.zzn.zze(12, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkv
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    int i23 = zzlo.zzd;
                    ((zzaz) obj13).zzp(zznaVar.zzo);
                }
            });
        }
        zzaxVar = this.zzM;
        zzbbVar = this.zzg;
        zzax zzaxVar3 = this.zzc;
        String str4 = zzfq.zza;
        boolean zZzx2 = zzbbVar.zzx();
        zzfVar = (zzf) zzbbVar;
        zzbfVarZzq2 = zzfVar.zzq();
        if (!zzbfVarZzq2.zzg()) {
            zzbbVar2 = zzbbVar;
            if (zzbfVarZzq2.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzh) {
            }
            zzbfVarZzq3 = zzfVar.zzq();
            if (zzbfVarZzq3.zzg()) {
                i13 = -1;
                r14 = 0;
                z4 = false;
            } else {
                int iZzs5 = zzfVar.zzs();
                zzfVar.zzl();
                zzfVar.zzm();
                r14 = 0;
                r14 = 0;
                iZzi = zzbfVarZzq3.zzi(iZzs5, 0, false);
                i13 = -1;
                if (iZzi != -1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            Zzq = zzfVar.zzq();
            if (Zzq.zzg()) {
                r5 = r14;
            } else {
                iZzs = zzfVar.zzs();
                zzfVar.zzl();
                zzfVar.zzm();
                if (Zzq.zzh(iZzs, r14, r14) != i13) {
                    r5 = 1;
                } else {
                    r5 = r14;
                }
            }
            zzbfVarZzq4 = zzfVar.zzq();
            if (!zzbfVarZzq4.zzg()) {
                j2 = 0;
                if (zzbfVarZzq4.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzb()) {
                }
                zzbfVarZzq5 = zzfVar.zzq();
                if (zzbfVarZzq5.zzg()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                zZzg = zzbbVar2.zzq().zzg();
                zzaw zzawVar5 = new zzaw();
                zzawVar5.zzd(zzaxVar3);
                boolean z110 = !zZzx2;
                zzawVar5.zzb(4, z110);
                if (z3) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                zzawVar5.zzb(5, z6);
                if (z4) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                zzawVar5.zzb(6, z7);
                if (zZzg) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                zzawVar5.zzb(7, z8);
                if (r5 != 0) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                zzawVar5.zzb(8, z9);
                if (zZzg) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                zzawVar5.zzb(9, z10);
                zzawVar5.zzb(10, z110);
                if (z3) {
                    i14 = 11;
                    z11 = false;
                } else {
                    i14 = 11;
                    z11 = false;
                }
                zzawVar5.zzb(i14, z11);
                if (z3) {
                    i15 = 12;
                    z12 = false;
                } else {
                    i15 = 12;
                    z12 = false;
                }
                zzawVar5.zzb(i15, z12);
                zzaxVarZze = zzawVar5.zze();
                this.zzM = zzaxVarZze;
                if (!zzaxVarZze.equals(zzaxVar)) {
                    this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                        @Override // com.google.android.gms.internal.ads.zzeb
                        public final /* synthetic */ void zza(Object obj13) {
                            this.zza.zzN((zzaz) obj13);
                        }
                    });
                }
                this.zzn.zzf();
            }
            j2 = 0;
            zzbfVarZzq5 = zzfVar.zzq();
            if (zzbfVarZzq5.zzg()) {
                z5 = false;
            } else {
                z5 = false;
            }
            zZzg = zzbbVar2.zzq().zzg();
            zzaw zzawVar6 = new zzaw();
            zzawVar6.zzd(zzaxVar3);
            boolean z111 = !zZzx2;
            zzawVar6.zzb(4, z111);
            if (z3) {
                z6 = false;
            } else {
                z6 = false;
            }
            zzawVar6.zzb(5, z6);
            if (z4) {
                z7 = false;
            } else {
                z7 = false;
            }
            zzawVar6.zzb(6, z7);
            if (zZzg) {
                z8 = false;
            } else {
                z8 = false;
            }
            zzawVar6.zzb(7, z8);
            if (r5 != 0) {
                z9 = false;
            } else {
                z9 = false;
            }
            zzawVar6.zzb(8, z9);
            if (zZzg) {
                z10 = false;
            } else {
                z10 = false;
            }
            zzawVar6.zzb(9, z10);
            zzawVar6.zzb(10, z111);
            if (z3) {
                i14 = 11;
                z11 = false;
            } else {
                i14 = 11;
                z11 = false;
            }
            zzawVar6.zzb(i14, z11);
            if (z3) {
                i15 = 12;
                z12 = false;
            } else {
                i15 = 12;
                z12 = false;
            }
            zzawVar6.zzb(i15, z12);
            zzaxVarZze = zzawVar6.zze();
            this.zzM = zzaxVarZze;
            if (!zzaxVarZze.equals(zzaxVar)) {
                this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj13) {
                        this.zza.zzN((zzaz) obj13);
                    }
                });
            }
            this.zzn.zzf();
        }
        zzbbVar2 = zzbbVar;
        zzbfVarZzq3 = zzfVar.zzq();
        if (zzbfVarZzq3.zzg()) {
            i13 = -1;
            r14 = 0;
            z4 = false;
        } else {
            int iZzs6 = zzfVar.zzs();
            zzfVar.zzl();
            zzfVar.zzm();
            r14 = 0;
            r14 = 0;
            iZzi = zzbfVarZzq3.zzi(iZzs6, 0, false);
            i13 = -1;
            if (iZzi != -1) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        Zzq = zzfVar.zzq();
        if (Zzq.zzg()) {
            r5 = r14;
        } else {
            iZzs = zzfVar.zzs();
            zzfVar.zzl();
            zzfVar.zzm();
            if (Zzq.zzh(iZzs, r14, r14) != i13) {
                r5 = 1;
            } else {
                r5 = r14;
            }
        }
        zzbfVarZzq4 = zzfVar.zzq();
        if (!zzbfVarZzq4.zzg()) {
            j2 = 0;
            if (zzbfVarZzq4.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzb()) {
            }
            zzbfVarZzq5 = zzfVar.zzq();
            if (zzbfVarZzq5.zzg()) {
                z5 = false;
            } else {
                z5 = false;
            }
            zZzg = zzbbVar2.zzq().zzg();
            zzaw zzawVar7 = new zzaw();
            zzawVar7.zzd(zzaxVar3);
            boolean z112 = !zZzx2;
            zzawVar7.zzb(4, z112);
            if (z3) {
                z6 = false;
            } else {
                z6 = false;
            }
            zzawVar7.zzb(5, z6);
            if (z4) {
                z7 = false;
            } else {
                z7 = false;
            }
            zzawVar7.zzb(6, z7);
            if (zZzg) {
                z8 = false;
            } else {
                z8 = false;
            }
            zzawVar7.zzb(7, z8);
            if (r5 != 0) {
                z9 = false;
            } else {
                z9 = false;
            }
            zzawVar7.zzb(8, z9);
            if (zZzg) {
                z10 = false;
            } else {
                z10 = false;
            }
            zzawVar7.zzb(9, z10);
            zzawVar7.zzb(10, z112);
            if (z3) {
                i14 = 11;
                z11 = false;
            } else {
                i14 = 11;
                z11 = false;
            }
            zzawVar7.zzb(i14, z11);
            if (z3) {
                i15 = 12;
                z12 = false;
            } else {
                i15 = 12;
                z12 = false;
            }
            zzawVar7.zzb(i15, z12);
            zzaxVarZze = zzawVar7.zze();
            this.zzM = zzaxVarZze;
            if (!zzaxVarZze.equals(zzaxVar)) {
                this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                    @Override // com.google.android.gms.internal.ads.zzeb
                    public final /* synthetic */ void zza(Object obj13) {
                        this.zza.zzN((zzaz) obj13);
                    }
                });
            }
            this.zzn.zzf();
        }
        j2 = 0;
        zzbfVarZzq5 = zzfVar.zzq();
        if (zzbfVarZzq5.zzg()) {
            z5 = false;
        } else {
            z5 = false;
        }
        zZzg = zzbbVar2.zzq().zzg();
        zzaw zzawVar8 = new zzaw();
        zzawVar8.zzd(zzaxVar3);
        boolean z113 = !zZzx2;
        zzawVar8.zzb(4, z113);
        if (z3) {
            z6 = false;
        } else {
            z6 = false;
        }
        zzawVar8.zzb(5, z6);
        if (z4) {
            z7 = false;
        } else {
            z7 = false;
        }
        zzawVar8.zzb(6, z7);
        if (zZzg) {
            z8 = false;
        } else {
            z8 = false;
        }
        zzawVar8.zzb(7, z8);
        if (r5 != 0) {
            z9 = false;
        } else {
            z9 = false;
        }
        zzawVar8.zzb(8, z9);
        if (zZzg) {
            z10 = false;
        } else {
            z10 = false;
        }
        zzawVar8.zzb(9, z10);
        zzawVar8.zzb(10, z113);
        if (z3) {
            i14 = 11;
            z11 = false;
        } else {
            i14 = 11;
            z11 = false;
        }
        zzawVar8.zzb(i14, z11);
        if (z3) {
            i15 = 12;
            z12 = false;
        } else {
            i15 = 12;
            z12 = false;
        }
        zzawVar8.zzb(i15, z12);
        zzaxVarZze = zzawVar8.zze();
        this.zzM = zzaxVarZze;
        if (!zzaxVarZze.equals(zzaxVar)) {
            this.zzn.zze(13, new zzeb() { // from class: com.google.android.gms.internal.ads.zzkx
                @Override // com.google.android.gms.internal.ads.zzeb
                public final /* synthetic */ void zza(Object obj13) {
                    this.zza.zzN((zzaz) obj13);
                }
            });
        }
        this.zzn.zzf();
    }

    private static long zzak(zzna zznaVar) {
        zzbe zzbeVar = new zzbe();
        zzbd zzbdVar = new zzbd();
        zzbf zzbfVar = zznaVar.zza;
        zzbfVar.zzo(zznaVar.zzb.zza, zzbdVar);
        long j = zznaVar.zzc;
        if (j != C.TIME_UNSET) {
            return j;
        }
        long j2 = zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L).zzl;
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    private final zzna zzal(zzna zznaVar, zzbf zzbfVar, @Nullable Pair pair) {
        boolean z;
        zzgvz.zza(zzbfVar.zzg() || pair != null);
        zzbf zzbfVar2 = zznaVar.zza;
        long jZzah = zzah(zznaVar);
        zzna zznaVarZzd = zznaVar.zzd(zzbfVar);
        if (zzbfVar.zzg()) {
            zzxt zzxtVarZzb = zzna.zzb();
            long jZzt = zzfq.zzt(this.zzac);
            zzna zznaVarZzh = zznaVarZzd.zzc(zzxtVarZzb, jZzt, jZzt, jZzt, 0L, SystemClock.elapsedRealtime(), zzzx.zza, this.zzb, zzgzb.zzi()).zzh(zzxtVarZzb);
            zznaVarZzh.zzr = zznaVarZzh.zzt;
            return zznaVarZzh;
        }
        zzxt zzxtVar = zznaVarZzd.zzb;
        Object obj = zzxtVar.zza;
        String str = zzfq.zza;
        boolean zEquals = obj.equals(pair.first);
        zzxt zzxtVar2 = !zEquals ? new zzxt(pair.first, -1L) : zzxtVar;
        long jLongValue = ((Long) pair.second).longValue();
        long jZzt2 = zzfq.zzt(jZzah);
        if (zzbfVar2.zzg()) {
            z = true;
        } else {
            zzbd zzbdVar = this.zzp;
            zzbfVar2.zzo(obj, zzbdVar);
            if (zEquals && jZzt2 - jLongValue == 1) {
                zzbd zzbdVarZzo = zzbfVar2.zzo(obj, zzbdVar);
                z = true;
                if (jZzt2 == zzbdVarZzo.zzd) {
                    jZzt2--;
                }
            } else {
                z = true;
            }
        }
        if (!zEquals || jLongValue < jZzt2) {
            zzgvz.zzh(zzxtVar2.zzb() ^ z);
            zzxt zzxtVar3 = zzxtVar2;
            zzna zznaVarZzh2 = zznaVarZzd.zzc(zzxtVar3, jLongValue, jLongValue, jLongValue, 0L, SystemClock.elapsedRealtime(), !zEquals ? zzzx.zza : zznaVarZzd.zzh, !zEquals ? this.zzb : zznaVarZzd.zzi, !zEquals ? zzgzb.zzi() : zznaVarZzd.zzj).zzh(zzxtVar3);
            zznaVarZzh2.zzr = jLongValue;
            return zznaVarZzh2;
        }
        if (jLongValue != jZzt2) {
            zzgvz.zzh(zzxtVar2.zzb() ^ z);
            long jMax = Math.max(0L, zznaVarZzd.zzs - (jLongValue - jZzt2));
            long j = zznaVarZzd.zzr;
            if (zznaVarZzd.zzk.equals(zzxtVar)) {
                j = jLongValue + jMax;
            }
            zzna zznaVarZzc = zznaVarZzd.zzc(zzxtVar2, jLongValue, jLongValue, jLongValue, jMax, SystemClock.elapsedRealtime(), zznaVarZzd.zzh, zznaVarZzd.zzi, zznaVarZzd.zzj);
            zznaVarZzc.zzr = j;
            return zznaVarZzc;
        }
        int iZze = zzbfVar.zze(zznaVarZzd.zzk.zza);
        if (iZze != -1) {
            zzbd zzbdVar2 = this.zzp;
            if (zzbfVar.zzd(iZze, zzbdVar2, false).zzc == zzbfVar.zzo(zzxtVar2.zza, zzbdVar2).zzc) {
                return zznaVarZzd;
            }
        }
        Object obj2 = zzxtVar2.zza;
        zzbd zzbdVar3 = this.zzp;
        zzbfVar.zzo(obj2, zzbdVar3);
        long jZzh = zzxtVar2.zzb() ? zzbdVar3.zzh(zzxtVar2.zzb, zzxtVar2.zzc) : zzbdVar3.zzd;
        zzxt zzxtVar4 = zzxtVar2;
        zzna zznaVarZzh3 = zznaVarZzd.zzc(zzxtVar4, zznaVarZzd.zzt, zznaVarZzd.zzt, zznaVarZzd.zzd, jZzh - zznaVarZzd.zzt, SystemClock.elapsedRealtime(), zznaVarZzd.zzh, zznaVarZzd.zzi, zznaVarZzd.zzj).zzh(zzxtVar4);
        zznaVarZzh3.zzr = jZzh;
        return zznaVarZzh3;
    }

    private static zzna zzam(zzna zznaVar, long j) {
        return zznaVar.zzq ? zznaVar.zzj(j) : zznaVar;
    }

    private static zzna zzan(zzna zznaVar, int i2) {
        zzna zznaVarZze = zznaVar.zze(i2);
        return (i2 == 1 || i2 == 4) ? zznaVarZze.zzg(false) : zznaVarZze;
    }

    @Nullable
    private final Pair zzao(zzbf zzbfVar, int i2, long j) {
        if (zzbfVar.zzg()) {
            this.zzab = i2;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.zzac = j;
            return null;
        }
        if (i2 == -1 || i2 >= zzbfVar.zza()) {
            i2 = zzbfVar.zzk(false);
            long j2 = zzbfVar.zzb(i2, this.zza, 0L).zzl;
            j = zzfq.zzs(0L);
        }
        return zzbfVar.zzm(this.zza, this.zzp, i2, zzfq.zzt(j));
    }

    private final long zzap(zzbf zzbfVar, zzxt zzxtVar, long j) {
        zzbfVar.zzo(zzxtVar.zza, this.zzp);
        return j;
    }

    private final zzne zzaq(zznd zzndVar) {
        int iZzag = zzag(this.zzaa);
        zzbf zzbfVar = this.zzaa.zza;
        if (iZzag == -1) {
            iZzag = 0;
        }
        zzdp zzdpVar = this.zzv;
        zzmc zzmcVar = this.zzm;
        return new zzne(zzmcVar, zzndVar, zzbfVar, iZzag, zzdpVar, zzmcVar.zzo());
    }

    private final void zzar(@Nullable Object obj) {
        Object obj2 = this.zzO;
        boolean z = false;
        if (obj2 != null && obj2 != obj) {
            z = true;
        }
        boolean zZzm = this.zzm.zzm(obj, z ? this.zzA : C.TIME_UNSET);
        if (z) {
            Object obj3 = this.zzO;
            Surface surface = this.zzP;
            if (obj3 == surface) {
                surface.release();
                this.zzP = null;
            }
        }
        this.zzO = obj;
        if (zZzm) {
            return;
        }
        zzP(zzjr.zzc(new zzmd(3), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzas, reason: merged with bridge method [inline-methods] */
    public final void zzS(final int i2, final int i3) {
        if (i2 == this.zzR.zza() && i3 == this.zzR.zzb()) {
            return;
        }
        this.zzR = new zzez(i2, i3);
        zzeg zzegVar = this.zzn;
        zzegVar.zze(24, new zzeb() { // from class: com.google.android.gms.internal.ads.zzky
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                int i4 = zzlo.zzd;
                ((zzaz) obj).zzu(i2, i3);
            }
        });
        zzegVar.zzf();
        zzav(2, 14, new zzez(i2, i3));
    }

    private final void zzat() {
        int iZzh = zzh();
        if (iZzh != 2 && iZzh != 3) {
            this.zzy.zzb(false);
            this.zzz.zza(false);
        } else {
            zzau();
            boolean z = this.zzaa.zzp;
            this.zzy.zzb(zzk());
            this.zzz.zza(zzk());
        }
    }

    private final void zzau() {
        this.zze.zzd();
        Looper looper = this.zzt;
        if (Thread.currentThread() != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = zzfq.zza;
            Locale locale = Locale.US;
            String strI = jl5.i("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.zzV) {
                j2b.h(strI);
            } else {
                zzeh.zzd("ExoPlayerImpl", strI, this.zzW ? null : new IllegalStateException());
                this.zzW = true;
            }
        }
    }

    private final void zzav(int i2, int i3, @Nullable Object obj) {
        zzni[] zzniVarArr = this.zzh;
        int length = zzniVarArr.length;
        for (int i4 = 0; i4 < 2; i4++) {
            zzni zzniVar = zzniVarArr[i4];
            if (i2 == -1 || zzniVar.zza() == i2) {
                zzne zzneVarZzaq = zzaq(zzniVar);
                zzneVarZzaq.zzb(i3);
                zzneVarZzaq.zzd(obj);
                zzneVarZzaq.zzg();
            }
        }
        zzni[] zzniVarArr2 = this.zzi;
        int length2 = zzniVarArr2.length;
        for (int i5 = 0; i5 < 2; i5++) {
            zzni zzniVar2 = zzniVarArr2[i5];
            if (zzniVar2 != null && (i2 == -1 || zzniVar2.zza() == i2)) {
                zzne zzneVarZzaq2 = zzaq(zzniVar2);
                zzneVarZzaq2.zzb(i3);
                zzneVarZzaq2.zzd(obj);
                zzneVarZzaq2.zzg();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzA() {
        zzau();
        return zzah(this.zzaa);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzB(float f) {
        zzau();
        String str = zzfq.zza;
        final float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (this.zzT == fMax) {
            return;
        }
        this.zzT = fMax;
        this.zzm.zzj(fMax);
        zzeg zzegVar = this.zzn;
        zzegVar.zze(22, new zzeb() { // from class: com.google.android.gms.internal.ads.zzld
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                int i2 = zzlo.zzd;
                ((zzaz) obj).zzr(fMax);
            }
        });
        zzegVar.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzC(@Nullable Surface surface) {
        zzau();
        zzar(surface);
        int i2 = surface == null ? 0 : -1;
        zzS(i2, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzD(zznx zznxVar) {
        this.zzs.zzv(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzE(zznx zznxVar) {
        zzau();
        this.zzs.zzw(zznxVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final int zzF() {
        zzau();
        int length = this.zzh.length;
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0097  */
    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzG(zzxv zzxvVar) {
        zzau();
        List listSingletonList = Collections.singletonList(zzxvVar);
        zzau();
        zzau();
        zzag(this.zzaa);
        zzu();
        this.zzG++;
        List list = this.zzq;
        list.clear();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < listSingletonList.size(); i2++) {
            zzmw zzmwVar = new zzmw((zzxv) listSingletonList.get(i2), this.zzr);
            arrayList.add(zzmwVar);
            list.add(i2, new zzlk(zzmwVar.zzb, zzmwVar.zza));
        }
        this.zzae = this.zzae.zzg().zzf(0, arrayList.size());
        zzng zzngVar = new zzng(list, this.zzae);
        if (!zzngVar.zzg() && zzngVar.zza() < 0) {
            throw new zzw(zzngVar, -1, C.TIME_UNSET);
        }
        int iZzk = zzngVar.zzk(false);
        zzna zznaVarZzal = zzal(this.zzaa, zzngVar, zzao(zzngVar, iZzk, C.TIME_UNSET));
        int i3 = zznaVarZzal.zze;
        if (i3 == 1) {
            i3 = 1;
        } else if (zzngVar.zzg()) {
            i3 = 4;
        } else if (iZzk != -1) {
            if (iZzk >= zzngVar.zza()) {
                i3 = 4;
            } else {
                i3 = 2;
            }
        }
        zzna zznaVarZzan = zzan(zznaVarZzal, i3);
        this.zzm.zzz(arrayList, iZzk, zzfq.zzt(C.TIME_UNSET), this.zzae);
        zzaj(zznaVarZzan, 0, (this.zzaa.zzb.zza.equals(zznaVarZzan.zzb.zza) || this.zzaa.zza.zzg()) ? false : true, 4, zzai(zznaVarZzan), -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzkc
    public final void zzH() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfq.zza;
        String strZza = zzal.zza();
        StringBuilder sb = new StringBuilder(js1.c(String.valueOf(hexString).length(), 34, String.valueOf(str).length(), 3, String.valueOf(strZza).length()) + 1);
        dv9.x(sb, "Release ", hexString, " [AndroidXMedia3/1.11.0] [", str);
        sb.append("] [");
        sb.append(strZza);
        sb.append("]");
        zzeh.zzb("ExoPlayerImpl", sb.toString());
        zzau();
        this.zzy.zzb(false);
        this.zzz.zza(false);
        zzln zzlnVar = this.zzD;
        if (zzlnVar != null && Build.VERSION.SDK_INT >= 34) {
            zzlnVar.zza();
        }
        this.zzC.zza();
        if (!this.zzm.zzn()) {
            zzeg zzegVar = this.zzn;
            zzegVar.zze(10, zzlc.zza);
            zzegVar.zzf();
        }
        this.zzn.zzg();
        this.zzk.zzl(null);
        zzaca zzacaVar = this.zzu;
        zznu zznuVar = this.zzs;
        zzacaVar.zzg(zznuVar);
        zzna zznaVarZzam = zzam(this.zzaa, SystemClock.elapsedRealtime());
        this.zzaa = zznaVarZzam;
        zzna zznaVarZzan = zzan(zznaVarZzam, 1);
        this.zzaa = zznaVarZzan;
        zzna zznaVarZzh = zznaVarZzan.zzh(zznaVarZzan.zzb);
        this.zzaa = zznaVarZzh;
        zznaVarZzh.zzr = zznaVarZzh.zzt;
        this.zzaa.zzs = 0L;
        zznuVar.zzy();
        Surface surface = this.zzP;
        if (surface != null) {
            surface.release();
            this.zzP = null;
        }
        int i2 = zzda.zza;
        this.zzY = true;
        if (this.zzaa.zza.zzg()) {
            return;
        }
        zzna zznaVar = this.zzaa;
        boolean z = zznaVar.zza.zze(zznaVar.zzb.zza) != -1;
        Locale locale = Locale.US;
        zzna zznaVar2 = this.zzaa;
        zzgvz.zzi(z, String.format(locale, "periodUid %s not found in timeline %s with size %d", zznaVar2.zzb.zza, zznaVar2.zza.getClass().getName(), Integer.valueOf(this.zzaa.zza.zza())));
    }

    @Nullable
    public final zzjr zzI() {
        zzau();
        return this.zzaa.zzf;
    }

    public final /* synthetic */ void zzJ(zzaz zzazVar, zzs zzsVar) {
        zzazVar.zza(this.zzg, new zzay(zzsVar));
    }

    public final /* synthetic */ void zzK(final zzlz zzlzVar) {
        this.zzk.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzla
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzO(zzlzVar);
            }
        });
    }

    public final /* synthetic */ void zzL(int i2, final int i3) {
        zzau();
        this.zzm.zzk(i3, false);
        zzeb zzebVar = new zzeb() { // from class: com.google.android.gms.internal.ads.zzkz
            @Override // com.google.android.gms.internal.ads.zzeb
            public final /* synthetic */ void zza(Object obj) {
                int i4 = zzlo.zzd;
                ((zzaz) obj).zzq(i3);
            }
        };
        zzeg zzegVar = this.zzn;
        zzegVar.zze(21, zzebVar);
        zzegVar.zzf();
    }

    public final /* synthetic */ void zzM() {
        String str = zzfq.zza;
        int iGenerateAudioSessionId = zzcj.zza(this.zzf).generateAudioSessionId();
        if (iGenerateAudioSessionId == -1) {
            iGenerateAudioSessionId = 0;
        }
        zzdn zzdnVar = this.zzB;
        if (((Integer) zzdnVar.zza()).intValue() != iGenerateAudioSessionId) {
            zzdnVar.zzc(Integer.valueOf(iGenerateAudioSessionId));
            this.zzm.zzk(iGenerateAudioSessionId, true);
        }
    }

    public final /* synthetic */ void zzN(zzaz zzazVar) {
        zzazVar.zzg(this.zzM);
    }

    public final /* synthetic */ void zzO(zzlz zzlzVar) {
        int i2;
        long j;
        boolean z;
        int i3 = this.zzG - zzlzVar.zzb;
        this.zzG = i3;
        boolean z2 = true;
        if (zzlzVar.zzc) {
            this.zzH = zzlzVar.zzd;
            this.zzI = true;
        }
        if (i3 == 0) {
            zzbf zzbfVar = zzlzVar.zza.zza;
            int iZzs = -1;
            if (!this.zzaa.zza.zzg() && zzbfVar.zzg()) {
                this.zzab = -1;
                this.zzac = 0L;
            }
            if (!zzbfVar.zzg()) {
                List listZzw = ((zzng) zzbfVar).zzw();
                int size = listZzw.size();
                List list = this.zzq;
                zzgvz.zzh(size == list.size());
                for (int i4 = 0; i4 < listZzw.size(); i4++) {
                    ((zzlk) list.get(i4)).zzc((zzbf) listZzw.get(i4));
                }
            }
            boolean z3 = this.zzI;
            long j2 = C.TIME_UNSET;
            if (z3) {
                boolean z4 = zzlzVar.zza.zza.zzg() && this.zzaa.zza.zzg();
                boolean zZzc = zzlzVar.zza.zzb.zzc(this.zzaa.zzb);
                long j3 = zzlzVar.zza.zzd;
                long j4 = this.zzaa.zzt;
                if (z4 || (zZzc && j3 == j4)) {
                    z2 = false;
                }
                if (z2) {
                    iZzs = zzs();
                    if (zzbfVar.zzg() || zzlzVar.zza.zzb.zzb()) {
                        j2 = zzlzVar.zza.zzd;
                    } else {
                        zzna zznaVar = zzlzVar.zza;
                        zzxt zzxtVar = zznaVar.zzb;
                        long j5 = zznaVar.zzd;
                        zzap(zzbfVar, zzxtVar, j5);
                        j2 = j5;
                    }
                }
                z = z2;
                long j6 = j2;
                i2 = iZzs;
                j = j6;
            } else {
                i2 = -1;
                j = -9223372036854775807L;
                z = false;
            }
            this.zzI = false;
            zzaj(zzlzVar.zza, 1, z, this.zzH, j, i2, false);
        }
    }

    public final /* synthetic */ void zzQ(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzar(surface);
        this.zzP = surface;
    }

    public final /* synthetic */ void zzR(Object obj) {
        zzar(null);
    }

    public final /* synthetic */ void zzT(int i2, int i3, Object obj) {
        zzav(1, 19, obj);
    }

    public final /* synthetic */ zzeg zzU() {
        return this.zzn;
    }

    public final /* synthetic */ zznu zzV() {
        return this.zzs;
    }

    public final /* synthetic */ Looper zzW() {
        return this.zzt;
    }

    public final /* synthetic */ zzdp zzX() {
        return this.zzv;
    }

    public final /* synthetic */ zzdn zzY() {
        return this.zzB;
    }

    public final /* synthetic */ zzke zzZ() {
        return this.zzE;
    }

    public final /* synthetic */ zzke zzaa() {
        return this.zzF;
    }

    public final /* synthetic */ Object zzab() {
        return this.zzO;
    }

    public final /* synthetic */ boolean zzac() {
        return this.zzU;
    }

    public final /* synthetic */ void zzad(boolean z) {
        this.zzU = z;
    }

    public final /* synthetic */ boolean zzae() {
        return this.zzY;
    }

    @Override // com.google.android.gms.internal.ads.zzf
    public final void zzc(int i2, long j, int i3, boolean z) {
        zzau();
        if (i2 == -1) {
            return;
        }
        zzgvz.zza(i2 >= 0);
        zzbf zzbfVar = this.zzaa.zza;
        if (zzbfVar.zzg() || i2 < zzbfVar.zza()) {
            this.zzs.zzA();
            this.zzG++;
            if (zzx()) {
                zzeh.zzc("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzlz zzlzVar = new zzlz(this.zzaa);
                zzlzVar.zza(1);
                this.zzl.zza(zzlzVar);
                return;
            }
            zzna zznaVarZzan = this.zzaa;
            int i4 = zznaVarZzan.zze;
            if (i4 == 3 || (i4 == 4 && !zzbfVar.zzg())) {
                zznaVarZzan = zzan(this.zzaa, 2);
            }
            int iZzs = zzs();
            zzna zznaVarZzal = zzal(zznaVarZzan, zzbfVar, zzao(zzbfVar, i2, j));
            this.zzm.zzf(zzbfVar, i2, zzfq.zzt(j));
            zzaj(zznaVarZzal, 0, true, 1, zzai(zznaVarZzal), iZzs, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final Looper zzd() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zze(zzaz zzazVar) {
        zzazVar.getClass();
        this.zzn.zzc(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzf(zzaz zzazVar) {
        zzau();
        zzazVar.getClass();
        this.zzn.zzd(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzg() {
        zzau();
        zzna zznaVar = this.zzaa;
        if (zznaVar.zze != 1) {
            return;
        }
        zzna zznaVarZzf = zznaVar.zzf(null);
        zzna zznaVarZzan = zzan(zznaVarZzf, true != zznaVarZzf.zza.zzg() ? 2 : 4);
        this.zzG++;
        this.zzm.zzd();
        zzaj(zznaVarZzan, 1, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzh() {
        zzau();
        return this.zzaa.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzi() {
        zzau();
        return this.zzaa.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzj(boolean z) {
        zzau();
        zzna zznaVar = this.zzaa;
        int i2 = zznaVar.zzn;
        int i3 = 0;
        if (i2 == 1) {
            if (z) {
                i2 = 1;
            } else {
                i2 = 1;
                i3 = 1;
            }
        }
        if (zznaVar.zzl == z && i2 == i3 && zznaVar.zzm == 1) {
            return;
        }
        this.zzG++;
        zzna zznaVarZzi = zzam(zznaVar, SystemClock.elapsedRealtime()).zzi(z, 1, i3);
        this.zzm.zze(z, 1, i3);
        zzaj(zznaVarZzi, 0, false, 5, C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzk() {
        zzau();
        return this.zzaa.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzl() {
        zzau();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzm() {
        zzau();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzav zzn() {
        zzau();
        return this.zzaa.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzo() {
        zzau();
        zzP(null);
        new zzda(zzgzb.zzi(), this.zzaa.zzt);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzbn zzp() {
        zzau();
        return this.zzaa.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzbf zzq() {
        zzau();
        return this.zzaa.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzr() {
        zzau();
        if (!this.zzaa.zza.zzg()) {
            zzna zznaVar = this.zzaa;
            return zznaVar.zza.zze(zznaVar.zzb.zza);
        }
        int i2 = this.zzab;
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzs() {
        zzau();
        int iZzag = zzag(this.zzaa);
        if (iZzag == -1) {
            return 0;
        }
        return iZzag;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzt() {
        zzau();
        if (!zzx()) {
            zzbf zzbfVarZzq = zzq();
            return zzbfVarZzq.zzg() ? C.TIME_UNSET : zzfq.zzs(zzbfVarZzq.zzb(zzs(), this.zza, 0L).zzm);
        }
        zzna zznaVar = this.zzaa;
        zzxt zzxtVar = zznaVar.zzb;
        zzbf zzbfVar = zznaVar.zza;
        Object obj = zzxtVar.zza;
        zzbd zzbdVar = this.zzp;
        zzbfVar.zzo(obj, zzbdVar);
        return zzfq.zzs(zzbdVar.zzh(zzxtVar.zzb, zzxtVar.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzu() {
        zzau();
        return zzfq.zzs(zzai(this.zzaa));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzv() {
        zzau();
        if (zzx()) {
            zzna zznaVar = this.zzaa;
            return zznaVar.zzk.equals(zznaVar.zzb) ? zzfq.zzs(this.zzaa.zzr) : zzt();
        }
        zzau();
        if (this.zzaa.zza.zzg()) {
            return this.zzac;
        }
        zzna zznaVar2 = this.zzaa;
        long j = 0;
        if (zznaVar2.zzk.zzd != zznaVar2.zzb.zzd) {
            return zzfq.zzs(zznaVar2.zza.zzb(zzs(), this.zza, 0L).zzm);
        }
        long j2 = zznaVar2.zzr;
        if (this.zzaa.zzk.zzb()) {
            zzna zznaVar3 = this.zzaa;
            zznaVar3.zza.zzo(zznaVar3.zzk.zza, this.zzp).zzc(this.zzaa.zzk.zzb);
        } else {
            j = j2;
        }
        zzna zznaVar4 = this.zzaa;
        zzap(zznaVar4.zza, zznaVar4.zzk, j);
        return zzfq.zzs(j);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzw() {
        zzau();
        return zzfq.zzs(this.zzaa.zzs);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzx() {
        zzau();
        return this.zzaa.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzy() {
        zzau();
        if (zzx()) {
            return this.zzaa.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzz() {
        zzau();
        if (zzx()) {
            return this.zzaa.zzb.zzc;
        }
        return -1;
    }
}
