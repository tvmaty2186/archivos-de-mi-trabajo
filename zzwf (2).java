package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tapjoy.TJAdUnitConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzwf extends zzje {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private float zzA;

    @Nullable
    private ArrayDeque zzB;

    @Nullable
    private zzwb zzC;

    @Nullable
    private zzvy zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private long zzJ;
    private boolean zzK;
    private long zzL;
    private int zzM;
    private int zzN;

    @Nullable
    private ByteBuffer zzO;
    private boolean zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private boolean zzX;
    private boolean zzY;
    private boolean zzZ;
    protected zzji zza;
    private long zzaa;
    private long zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private zzwe zzaf;
    private long zzag;
    private boolean zzah;
    private boolean zzai;
    private boolean zzaj;
    private long zzak;
    private zzjg zzal;
    private zzjg zzam;
    private zzgzl zzan;
    private final Context zzc;
    private final zzvs zzd;
    private final zzwh zze;
    private final zzjc zzf;
    private final zzjc zzg;
    private final zzjc zzh;
    private final zzvl zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzui zzl;
    private final AtomicInteger zzm;

    @Nullable
    private zzv zzn;
    private zzv zzo;

    @Nullable
    private zzuq zzp;

    @Nullable
    private zzuq zzq;
    private zznh zzr;

    @Nullable
    private MediaCrypto zzs;
    private long zzt;
    private float zzu;
    private float zzv;

    @Nullable
    private zzvu zzw;

    @Nullable
    private zzv zzx;

    @Nullable
    private MediaFormat zzy;
    private boolean zzz;

    public zzwf(Context context, int i2, zzvs zzvsVar, zzwh zzwhVar, boolean z, float f) {
        super(i2);
        this.zzc = context.getApplicationContext();
        this.zzd = zzvsVar;
        zzwhVar.getClass();
        this.zze = zzwhVar;
        this.zzm = new AtomicInteger();
        this.zzf = new zzjc(0, 0);
        this.zzg = new zzjc(0, 0);
        this.zzh = new zzjc(2, 0);
        zzvl zzvlVar = new zzvl();
        this.zzi = zzvlVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzu = 1.0f;
        this.zzv = 1.0f;
        this.zzt = C.TIME_UNSET;
        this.zzk = new ArrayDeque();
        this.zzaf = zzwe.zza;
        zzvlVar.zzk(0);
        zzvlVar.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzui();
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzU = 0;
        this.zzM = -1;
        this.zzN = -1;
        this.zzL = C.TIME_UNSET;
        this.zzaa = C.TIME_UNSET;
        this.zzab = C.TIME_UNSET;
        this.zzag = C.TIME_UNSET;
        this.zzJ = C.TIME_UNSET;
        this.zzV = 0;
        this.zzW = 0;
        this.zza = new zzji();
        this.zzaj = false;
        this.zzak = 0L;
        this.zzan = zzgzl.zzh();
        zzjg zzjgVar = zzjg.zza;
        this.zzal = zzjgVar;
        this.zzam = zzjgVar;
    }

    private final void zzaA() {
        try {
            zzvu zzvuVar = this.zzw;
            if (zzvuVar == null) {
                throw null;
            }
            zzvuVar.zzk();
            zzaT();
        } catch (Throwable th) {
            zzaT();
            throw th;
        }
    }

    private final void zzaB() {
        this.zzaa = C.TIME_UNSET;
        this.zzab = C.TIME_UNSET;
        zzbw().zzm(C.TIME_UNSET);
        this.zzag = C.TIME_UNSET;
    }

    private final boolean zzaC(int i2) throws zzjr {
        zzme zzmeVarZzI = zzI();
        zzjc zzjcVar = this.zzf;
        zzjcVar.zza();
        int iZzR = zzR(zzmeVarZzI, zzjcVar, i2 | 4);
        if (iZzR == -5) {
            zzap(zzmeVarZzI);
            return true;
        }
        if (iZzR != -4 || !zzjcVar.zzb()) {
            return false;
        }
        this.zzac = true;
        zzbu();
        return false;
    }

    private final boolean zzaD(long j) {
        return this.zzt == C.TIME_UNSET || zzM().zzb() - j < this.zzt;
    }

    private final boolean zzaE() {
        return this.zzN >= 0;
    }

    private final void zzar() {
        this.zzQ = false;
        zzay();
    }

    private final void zzay() {
        zzaB();
        this.zzS = false;
        this.zzi.zza();
        this.zzh.zza();
        this.zzR = false;
        this.zzl.zzb();
    }

    private final boolean zzaz() {
        if (this.zzw == null) {
            return false;
        }
        if (zzaQ()) {
            zzaO();
            return true;
        }
        if (zzaR()) {
            zzaA();
            return false;
        }
        if (!this.zzX) {
            return false;
        }
        this.zzaj = true;
        return false;
    }

    public static boolean zzbl(zzv zzvVar) {
        return zzvVar.zzQ == 0;
    }

    private final void zzbo() {
        this.zzM = -1;
        this.zzg.zzc = null;
    }

    private final void zzbp() {
        this.zzN = -1;
        this.zzO = null;
    }

    private final long zzbq() {
        return zzbw().zza() ? this.zzab : this.zzaa;
    }

    private final void zzbr(@Nullable zzv zzvVar) {
        if (this.zzw == null || this.zzW == 3 || zze() == 0) {
            return;
        }
        float f = this.zzv;
        zzvVar.getClass();
        float fZzal = zzal(f, zzvVar, zzJ());
        float f2 = this.zzA;
        if (f2 == fZzal || fZzal == -1.0f) {
            return;
        }
        if (f2 != -1.0f || fZzal > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fZzal);
            zzvu zzvuVar = this.zzw;
            zzvuVar.getClass();
            zzvuVar.zzp(bundle);
            this.zzA = fZzal;
        }
    }

    private final boolean zzbs() throws zzjr {
        if (this.zzX) {
            this.zzV = 1;
            if (zzaQ()) {
                this.zzW = 3;
                return false;
            }
            this.zzW = 2;
        } else {
            zzbx();
        }
        return true;
    }

    private final void zzbt() throws zzjr {
        if (this.zzX) {
            this.zzV = 1;
            this.zzW = 3;
        } else {
            zzaO();
            zzaG();
        }
    }

    private final void zzbu() throws zzjr {
        int i2 = this.zzW;
        if (i2 == 1) {
            zzaA();
            return;
        }
        if (i2 == 2) {
            zzaA();
            zzbx();
        } else if (i2 != 3) {
            this.zzad = true;
            zzav();
        } else {
            zzaO();
            zzaG();
        }
    }

    private final void zzbv(zzwe zzweVar) {
        this.zzaf = zzweVar;
        if (zzweVar.zze() != C.TIME_UNSET) {
            this.zzah = true;
            zzaw(zzweVar.zze());
        }
    }

    private final zzwe zzbw() {
        ArrayDeque arrayDeque = this.zzk;
        return !arrayDeque.isEmpty() ? (zzwe) arrayDeque.getLast() : this.zzaf;
    }

    private final void zzbx() throws zzjr {
        zzuq zzuqVar = this.zzq;
        zzuqVar.getClass();
        this.zzp = zzuqVar;
        this.zzV = 0;
        this.zzW = 0;
    }

    private final boolean zzby(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzv zzvVar = this.zzo;
        return (zzvVar != null && Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_OPUS) && zzhc.zzf(j, j2)) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzA(long j, boolean z, boolean z2) throws zzjr {
        ArrayDeque arrayDeque = this.zzk;
        if (!arrayDeque.isEmpty()) {
            this.zzaf = (zzwe) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.zzac = false;
            this.zzad = false;
            if (this.zzQ) {
                zzay();
            } else {
                zzaP();
            }
            if (this.zzaf.zzf().zzc() > 0) {
                this.zzae = true;
            }
            this.zzaf.zzf().zzb();
            this.zzaf.zzk(false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzD() {
        this.zzn = null;
        zzbv(zzwe.zza);
        this.zzk.clear();
        if (this.zzQ) {
            zzar();
        } else {
            zzaz();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzE() {
        try {
            zzar();
            zzaO();
        } finally {
            this.zzq = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzG(zzbf zzbfVar) {
        zzbw().zzh(zzP());
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final long zzW(long j, long j2) {
        return zzak(j, j2, this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public void zzY(float f, float f2) throws zzjr {
        this.zzu = f;
        this.zzv = f2;
        zzbr(this.zzx);
    }

    public final void zzaF() {
        this.zzai = true;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02a1 A[Catch: zzwb -> 0x0084, TryCatch #5 {zzwb -> 0x0084, blocks: (B:25:0x0057, B:27:0x005e, B:29:0x0062, B:31:0x0078, B:36:0x0089, B:40:0x0095, B:42:0x009d, B:44:0x00a1, B:46:0x00a5, B:48:0x00ae, B:146:0x0288, B:148:0x02a1, B:150:0x02aa, B:153:0x02b1, B:154:0x02b3, B:149:0x02a4, B:156:0x02b5, B:157:0x02b6, B:159:0x02bb, B:160:0x02bc, B:161:0x02c6, B:38:0x008c, B:39:0x0094, B:163:0x02c9), top: B:176:0x0057, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02a4 A[Catch: zzwb -> 0x0084, TryCatch #5 {zzwb -> 0x0084, blocks: (B:25:0x0057, B:27:0x005e, B:29:0x0062, B:31:0x0078, B:36:0x0089, B:40:0x0095, B:42:0x009d, B:44:0x00a1, B:46:0x00a5, B:48:0x00ae, B:146:0x0288, B:148:0x02a1, B:150:0x02aa, B:153:0x02b1, B:154:0x02b3, B:149:0x02a4, B:156:0x02b5, B:157:0x02b6, B:159:0x02bb, B:160:0x02bc, B:161:0x02c6, B:38:0x008c, B:39:0x0094, B:163:0x02c9), top: B:176:0x0057, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:183:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.google.android.gms.internal.ads.zzvs] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.gms.internal.ads.zzvy] */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.google.android.gms.internal.ads.zzvr] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zzwf] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzaG() throws zzjr {
        zzv zzvVar;
        boolean z;
        ?? r10;
        zzwb zzwbVar;
        zzwb zzwbVar2;
        long j;
        int i2;
        boolean z2;
        if (this.zzw != null || this.zzQ || (zzvVar = this.zzn) == null) {
            return;
        }
        boolean z3 = true;
        if (zzaH(zzvVar)) {
            zzar();
            String str = zzvVar.zzp;
            if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                this.zzi.zzn(32);
            } else {
                this.zzi.zzn(1);
            }
            this.zzQ = true;
            return;
        }
        zzuq zzuqVar = this.zzq;
        this.zzp = zzuqVar;
        if (zzuqVar != null) {
            zzgvz.zzh(true);
            zzuq zzuqVar2 = this.zzp;
            int i3 = zzal.zza;
            zzuqVar2.zza();
        }
        try {
            zzv zzvVar2 = this.zzn;
            MediaCrypto mediaCrypto = null;
            if (zzvVar2 == null) {
                throw null;
            }
            if (this.zzB == null) {
                try {
                    List listZzag = zzag(this.zze, zzvVar2, false);
                    listZzag.isEmpty();
                    this.zzB = new ArrayDeque();
                    if (!listZzag.isEmpty()) {
                        this.zzB.add((zzvy) listZzag.get(0));
                    }
                    this.zzC = null;
                } catch (zzwj e) {
                    throw new zzwb(zzvVar2, (Throwable) e, false, -49998);
                }
            }
            if (this.zzB.isEmpty()) {
                throw new zzwb(zzvVar2, (Throwable) null, false, -49999);
            }
            ArrayDeque arrayDeque = this.zzB;
            if (arrayDeque == null) {
                throw null;
            }
            while (this.zzw == null) {
                zzvy zzvyVar = (zzvy) arrayDeque.peekFirst();
                if (zzvyVar == null) {
                    throw mediaCrypto;
                }
                zzaW(zzvVar2);
                if (!zzaI(zzvyVar)) {
                    return;
                }
                try {
                    this.zzD = zzvyVar;
                    zzv zzvVar3 = this.zzn;
                    if (zzvVar3 == null) {
                        throw mediaCrypto;
                    }
                    String str2 = zzvyVar.zza;
                    float fZzal = zzal(this.zzv, zzvVar3, zzJ());
                    if (fZzal <= 0.0f) {
                        fZzal = -1.0f;
                    }
                    long jZzb = zzM().zzb();
                    z = z3;
                    try {
                        ?? Zzai = zzai(zzvyVar, zzvVar3, mediaCrypto, fZzal);
                        int i4 = Build.VERSION.SDK_INT;
                        if (i4 >= 31) {
                            LogSessionId logSessionIdZza = zzL().zza();
                            j = jZzb;
                            if (!logSessionIdZza.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                                Zzai.zzb.setString("log-session-id", logSessionIdZza.getStringId());
                            }
                        } else {
                            j = jZzb;
                        }
                        try {
                            StringBuilder sb = new StringBuilder(str2.length() + 12);
                            sb.append("createCodec:");
                            sb.append(str2);
                            Trace.beginSection(sb.toString());
                            zzvu zzvuVarZzc = this.zzd.zzc(Zzai);
                            this.zzw = zzvuVarZzc;
                            this.zzK = zzvuVarZzc.zzm(new zzwd(this, null));
                            Trace.endSection();
                            long jZzb2 = zzM().zzb();
                            if (!zzvyVar.zzc(this.zzc, zzvVar3)) {
                                String strZze = zzv.zze(zzvVar3);
                                String str3 = zzfq.zza;
                                Locale locale = Locale.US;
                                zzeh.zzc("MediaCodecRenderer", "Format exceeds selected codec's capabilities [" + strZze + ", " + str2 + "]");
                            }
                            this.zzA = fZzal;
                            this.zzx = zzvVar3;
                            int i5 = zzal.zza;
                            if (i4 > 25 || !"OMX.Exynos.avc.dec.secure".equals(str2)) {
                                i2 = 0;
                            } else {
                                String str4 = Build.MODEL;
                                if (str4.startsWith("SM-T585") || str4.startsWith("SM-A510") || str4.startsWith("SM-A520") || str4.startsWith("SM-J700")) {
                                    i2 = 2;
                                } else {
                                    i2 = 0;
                                }
                            }
                            this.zzE = i2;
                            this.zzF = (i4 == 29 && "c2.android.aac.decoder".equals(str2)) ? z : false;
                            String str5 = zzvyVar.zza;
                            if (i4 <= 25 && "OMX.rk.video_decoder.avc".equals(str5)) {
                                z2 = z;
                            } else if ((i4 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str5) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str5) || "OMX.bcm.vdec.avc.tunnel".equals(str5) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str5) || "OMX.bcm.vdec.hevc.tunnel".equals(str5) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str5))) && !("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && zzvyVar.zzf)) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            this.zzI = z2;
                            if (this.zzw == null) {
                                throw null;
                            }
                            if (zze() == 2) {
                                this.zzL = zzM().zzb() + 1000;
                            }
                            this.zza.zza++;
                            long j2 = jZzb2 - j;
                            if (i4 >= 31 && !this.zzan.isEmpty()) {
                                zzvu zzvuVar = this.zzw;
                                if (zzvuVar == null) {
                                    throw null;
                                }
                                zzvuVar.zzr(new ArrayList(this.zzan));
                            }
                            Zzai = zzvyVar;
                            try {
                                zzam(str2, Zzai, jZzb2, j2);
                            } catch (Exception e2) {
                                e = e2;
                                r10 = Zzai;
                                zzeh.zzd("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r10.zza), e);
                                arrayDeque.removeFirst();
                                zzwbVar = new zzwb(zzvVar2, (Throwable) e, false, (zzvy) r10);
                                zzao(zzwbVar);
                                zzwbVar2 = this.zzC;
                                if (zzwbVar2 == null) {
                                    this.zzC = zzwbVar;
                                } else {
                                    this.zzC = zzwbVar2.zza(zzwbVar);
                                }
                                if (!arrayDeque.isEmpty()) {
                                    throw this.zzC;
                                }
                            }
                            z3 = z;
                            mediaCrypto = null;
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        r10 = zzvyVar;
                    }
                } catch (Exception e4) {
                    e = e4;
                    z = z3;
                }
                r10 = zzvyVar;
                zzeh.zzd("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r10.zza), e);
                arrayDeque.removeFirst();
                zzwbVar = new zzwb(zzvVar2, (Throwable) e, false, (zzvy) r10);
                zzao(zzwbVar);
                zzwbVar2 = this.zzC;
                if (zzwbVar2 == null) {
                    this.zzC = zzwbVar;
                } else {
                    this.zzC = zzwbVar2.zza(zzwbVar);
                }
                if (!arrayDeque.isEmpty()) {
                    throw this.zzC;
                }
                z3 = z;
                mediaCrypto = null;
            }
            this.zzB = mediaCrypto;
        } catch (zzwb e5) {
            throw zzQ(e5, zzvVar, false, 4001);
        }
    }

    public final boolean zzaH(zzv zzvVar) {
        return this.zzq == null && zzah(zzvVar);
    }

    public boolean zzaI(zzvy zzvyVar) {
        return true;
    }

    public final boolean zzaJ() {
        return this.zzQ;
    }

    @Nullable
    public final zzvu zzaK() {
        return this.zzw;
    }

    @Nullable
    public final zzv zzaL() {
        return this.zzx;
    }

    @Nullable
    public final MediaFormat zzaM() {
        return this.zzy;
    }

    @Nullable
    public final zzvy zzaN() {
        return this.zzD;
    }

    public final void zzaO() {
        try {
            zzvu zzvuVar = this.zzw;
            if (zzvuVar != null) {
                zzvuVar.zzl();
                this.zza.zzb++;
                zzvy zzvyVar = this.zzD;
                if (zzvyVar == null) {
                    throw null;
                }
                zzan(zzvyVar.zza);
            }
            this.zzw = null;
            this.zzs = null;
            this.zzp = null;
            zzaU();
        } catch (Throwable th) {
            this.zzw = null;
            this.zzs = null;
            this.zzp = null;
            zzaU();
            throw th;
        }
    }

    public final boolean zzaP() throws zzjr {
        boolean zZzaz = zzaz();
        if (zZzaz) {
            zzaG();
        }
        return zZzaz;
    }

    public boolean zzaQ() {
        int i2 = this.zzW;
        if (i2 == 3 || (this.zzF && !this.zzZ)) {
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        try {
            zzbx();
            return false;
        } catch (zzjr e) {
            zzeh.zzd("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean zzaR() {
        return this.zzX;
    }

    public final long zzaS() {
        return this.zzak;
    }

    public void zzaT() {
        zzbo();
        zzbp();
        zzaB();
        this.zzL = C.TIME_UNSET;
        this.zzY = false;
        this.zzJ = C.TIME_UNSET;
        this.zzX = false;
        this.zzG = false;
        this.zzH = false;
        this.zzP = false;
        this.zzV = 0;
        this.zzW = 0;
        this.zzU = this.zzT ? 1 : 0;
        this.zzaj = false;
        this.zzak = 0L;
    }

    public final void zzaU() {
        zzaT();
        this.zzB = null;
        this.zzD = null;
        this.zzx = null;
        this.zzy = null;
        this.zzz = false;
        this.zzZ = false;
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzF = false;
        this.zzI = false;
        this.zzK = false;
        this.zzT = false;
        this.zzU = 0;
    }

    public zzvw zzaV(Throwable th, @Nullable zzvy zzvyVar) {
        return new zzvw(th, zzvyVar);
    }

    public boolean zzaW(zzv zzvVar) throws zzjr {
        return true;
    }

    public int zzaY(zzjc zzjcVar) {
        return 0;
    }

    public boolean zzaZ(zzjc zzjcVar) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0194 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a4 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01ca A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x036c A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x038d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0392 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:232:0x03af A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:240:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:243:0x03f1 A[Catch: CryptoException -> 0x0010, IllegalStateException -> 0x0076, TryCatch #1 {CryptoException -> 0x0010, blocks: (B:3:0x0003, B:5:0x0007, B:12:0x0014, B:14:0x0019, B:17:0x0021, B:23:0x003d, B:25:0x005c, B:27:0x006a, B:38:0x0087, B:33:0x0080, B:257:0x041e, B:261:0x042d, B:263:0x0437, B:265:0x0442, B:267:0x0447, B:270:0x044f, B:272:0x0453, B:274:0x045b, B:275:0x0466, B:278:0x046b, B:280:0x046f, B:283:0x0489, B:284:0x048e, B:241:0x03eb, B:243:0x03f1, B:248:0x0401, B:251:0x0407, B:252:0x0411, B:254:0x0416), top: B:419:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:246:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:248:0x0401 A[Catch: CryptoException -> 0x0010, IllegalStateException -> 0x0076, TryCatch #1 {CryptoException -> 0x0010, blocks: (B:3:0x0003, B:5:0x0007, B:12:0x0014, B:14:0x0019, B:17:0x0021, B:23:0x003d, B:25:0x005c, B:27:0x006a, B:38:0x0087, B:33:0x0080, B:257:0x041e, B:261:0x042d, B:263:0x0437, B:265:0x0442, B:267:0x0447, B:270:0x044f, B:272:0x0453, B:274:0x045b, B:275:0x0466, B:278:0x046b, B:280:0x046f, B:283:0x0489, B:284:0x048e, B:241:0x03eb, B:243:0x03f1, B:248:0x0401, B:251:0x0407, B:252:0x0411, B:254:0x0416), top: B:419:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x041c  */
    /* JADX WARN: Code duplicated, block: B:260:0x0425 A[LOOP:0: B:127:0x0200->B:260:0x0425, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:398:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:400:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:404:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:407:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:409:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:412:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:413:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:429:0x0424 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x067d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:436:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:486:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:? A[LOOP:5: B:64:0x00d6->B:490:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, EDGE_INSN: B:70:0x00e9->B:110:0x01c4 BREAK  A[LOOP:5: B:64:0x00d6->B:490:?], TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0107 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x011f A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x012e A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TRY_ENTER, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0132 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0181 A[Catch: IllegalStateException -> 0x009c, CryptoException -> 0x00a1, TryCatch #12 {CryptoException -> 0x00a1, IllegalStateException -> 0x009c, blocks: (B:120:0x01dc, B:45:0x0099, B:55:0x00ac, B:57:0x00b0, B:60:0x00b9, B:63:0x00c7, B:64:0x00d6, B:68:0x00e3, B:70:0x00e9, B:110:0x01c4, B:112:0x01ca, B:113:0x01cd, B:115:0x01d3, B:117:0x01d7, B:71:0x00f4, B:73:0x00fa, B:74:0x0107, B:76:0x0117, B:79:0x0128, B:82:0x012e, B:84:0x0132, B:86:0x013c, B:88:0x0146, B:89:0x0163, B:90:0x016b, B:91:0x016c, B:93:0x0173, B:95:0x017b, B:97:0x0181, B:98:0x0188, B:100:0x0194, B:101:0x019d, B:106:0x01b8, B:108:0x01be, B:104:0x01a4, B:78:0x011f, B:109:0x01c1, B:124:0x01eb, B:126:0x01f2, B:127:0x0200, B:129:0x0204, B:131:0x0210, B:135:0x021b, B:137:0x0221, B:139:0x0229, B:141:0x0233, B:143:0x023b, B:145:0x0241, B:147:0x0247, B:150:0x0251, B:151:0x025e, B:153:0x0264, B:155:0x0270, B:164:0x0281, B:165:0x0289, B:166:0x0291, B:167:0x0299, B:168:0x02a1, B:169:0x02a9, B:171:0x02b5, B:172:0x02ba, B:173:0x02c0, B:174:0x02c1, B:176:0x02c5, B:178:0x02c9, B:180:0x02cd, B:181:0x02d0, B:183:0x02d6, B:185:0x02e5, B:187:0x02ec, B:189:0x02f7, B:190:0x02fe, B:192:0x0302, B:194:0x0307, B:195:0x030b, B:197:0x0315, B:198:0x0324, B:200:0x0334, B:202:0x0338, B:204:0x033c, B:206:0x034a, B:211:0x0355, B:213:0x0359, B:214:0x0363, B:207:0x034d, B:209:0x0351, B:215:0x0364, B:217:0x036c, B:219:0x0376, B:223:0x038e, B:225:0x0392, B:230:0x03a3, B:232:0x03af, B:238:0x03c4), top: B:424:0x0028 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.media.MediaFormat, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zzwf] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // com.google.android.gms.internal.ads.zzni
    public void zzaa(long j, long j2) throws Throwable {
        boolean z;
        ?? r4;
        boolean z2;
        ?? r2;
        zzvw zzvwVarZzaV;
        int i2;
        StackTraceElement[] stackTrace;
        ?? r3;
        boolean z3;
        zzme zzmeVarZzI;
        zzjc zzjcVar;
        int iZzR;
        byte b;
        zzv zzvVar;
        long jZzH;
        zzv zzvVar2;
        boolean z4;
        boolean z5;
        boolean z6;
        ByteBuffer byteBuffer;
        int i3;
        MediaCodec.BufferInfo bufferInfo;
        long j3;
        int i4;
        long j4;
        boolean z7;
        zzv zzvVar3;
        Throwable th;
        boolean z8;
        boolean z9 = true;
        try {
            try {
                if (this.zzad) {
                    zzav();
                    return;
                }
                byte b2 = 2;
                int i5 = 2;
                r4 = 2;
                if (this.zzn == null && !zzaC(2)) {
                    return;
                }
                zzaG();
                byte b3 = -5;
                ?? r6 = 0;
                try {
                    try {
                        try {
                            if (this.zzQ) {
                                try {
                                    try {
                                        Trace.beginSection("bypassRender");
                                        while (true) {
                                            zzgvz.zzh(this.zzad ^ z9);
                                            zzvl zzvlVar = this.zzi;
                                            try {
                                                if (zzvlVar.zzq()) {
                                                    ByteBuffer byteBuffer2 = zzvlVar.zzc;
                                                    int i6 = this.zzN;
                                                    int iZzp = zzvlVar.zzp();
                                                    long j5 = zzvlVar.zzd;
                                                    boolean zZzby = zzby(zzH(), zzvlVar.zzo());
                                                    boolean zZzb = zzvlVar.zzb();
                                                    zzv zzvVar4 = this.zzo;
                                                    if (zzvVar4 == null) {
                                                        throw r6;
                                                    }
                                                    if (zzat(j, j2, null, byteBuffer2, i6, 0, iZzp, j5, zZzby, zZzb, zzvVar4)) {
                                                        zzbb(zzvlVar.zzo());
                                                        zzvlVar.zza();
                                                        r3 = 0;
                                                    } else {
                                                        z9 = true;
                                                    }
                                                    z3 = false;
                                                    break;
                                                }
                                                r3 = r6;
                                                if (this.zzac) {
                                                    z9 = true;
                                                    this.zzad = true;
                                                    z3 = false;
                                                    break;
                                                }
                                                z9 = true;
                                                if (this.zzR) {
                                                    zzgvz.zzh(zzvlVar.zzr(this.zzh));
                                                    z3 = false;
                                                    this.zzR = false;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (this.zzS) {
                                                    if (!zzvlVar.zzq()) {
                                                        zzar();
                                                        this.zzS = z3;
                                                        zzaG();
                                                        if (!this.zzQ) {
                                                            break;
                                                        }
                                                        zzgvz.zzh(!this.zzac);
                                                        zzmeVarZzI = zzI();
                                                        zzjcVar = this.zzh;
                                                        zzjcVar.zza();
                                                        while (true) {
                                                            zzjcVar.zza();
                                                            iZzR = zzR(zzmeVarZzI, zzjcVar, z3 ? 1 : 0);
                                                            b = -5;
                                                            if (iZzR != -5) {
                                                                zzap(zzmeVarZzI);
                                                                break;
                                                            }
                                                            if (iZzR != -4) {
                                                                if (zzcX()) {
                                                                    break;
                                                                }
                                                                zzbw().zzm(this.zzaa);
                                                                break;
                                                            }
                                                            if (zzjcVar.zzb()) {
                                                                this.zzac = true;
                                                                zzbw().zzm(this.zzaa);
                                                                break;
                                                            }
                                                            this.zzaa = Math.max(this.zzaa, zzjcVar.zzd);
                                                            if (zzcX()) {
                                                                zzbw().zzm(this.zzaa);
                                                            } else {
                                                                zzbw().zzm(this.zzaa);
                                                            }
                                                            if (this.zzae) {
                                                                zzvVar2 = this.zzn;
                                                                if (zzvVar2 != null) {
                                                                    throw r3;
                                                                }
                                                                this.zzo = zzvVar2;
                                                                if (Objects.equals(zzvVar2.zzp, MimeTypes.AUDIO_OPUS)) {
                                                                    int iZze = zzhc.zze((byte[]) this.zzo.zzs.get(z3 ? 1 : 0));
                                                                    zzt zztVarZza = this.zzo.zza();
                                                                    zztVarZza.zzL(iZze);
                                                                    this.zzo = zztVarZza.zzQ();
                                                                }
                                                                zzaq(this.zzo, r3);
                                                                this.zzae = z3;
                                                            }
                                                            zzjcVar.zzm();
                                                            zzvVar = this.zzo;
                                                            if (zzvVar != null) {
                                                                if (zzjcVar.zze()) {
                                                                    zzjcVar.zza = this.zzo;
                                                                    zzax(zzjcVar);
                                                                }
                                                                if (zzhc.zzf(zzH(), zzjcVar.zzd)) {
                                                                    this.zzl.zza(zzjcVar, this.zzo.zzs);
                                                                }
                                                            }
                                                            if (!zzvlVar.zzq()) {
                                                                jZzH = zzH();
                                                                if (zzby(jZzH, zzvlVar.zzo()) == zzby(jZzH, zzjcVar.zzd)) {
                                                                }
                                                                this.zzR = true;
                                                                break;
                                                            }
                                                            if (!zzvlVar.zzr(zzjcVar)) {
                                                                this.zzR = true;
                                                                break;
                                                            }
                                                        }
                                                        if (zzvlVar.zzq()) {
                                                            zzvlVar.zzm();
                                                        }
                                                        if (!zzvlVar.zzq()) {
                                                            break;
                                                            break;
                                                        }
                                                        continue;
                                                    } else {
                                                        b = -5;
                                                    }
                                                    r6 = r3;
                                                } else {
                                                    zzgvz.zzh(!this.zzac);
                                                    zzmeVarZzI = zzI();
                                                    zzjcVar = this.zzh;
                                                    zzjcVar.zza();
                                                    while (true) {
                                                        zzjcVar.zza();
                                                        iZzR = zzR(zzmeVarZzI, zzjcVar, z3 ? 1 : 0);
                                                        b = -5;
                                                        if (iZzR != -5) {
                                                            zzap(zzmeVarZzI);
                                                            break;
                                                        }
                                                        if (iZzR != -4) {
                                                            if (zzcX()) {
                                                                break;
                                                            }
                                                            zzbw().zzm(this.zzaa);
                                                            break;
                                                        }
                                                        if (zzjcVar.zzb()) {
                                                            this.zzac = true;
                                                            zzbw().zzm(this.zzaa);
                                                            break;
                                                        }
                                                        this.zzaa = Math.max(this.zzaa, zzjcVar.zzd);
                                                        if (zzcX() || this.zzg.zzd()) {
                                                            zzbw().zzm(this.zzaa);
                                                        }
                                                        if (this.zzae) {
                                                            zzvVar2 = this.zzn;
                                                            if (zzvVar2 != null) {
                                                                throw r3;
                                                            }
                                                            this.zzo = zzvVar2;
                                                            if (Objects.equals(zzvVar2.zzp, MimeTypes.AUDIO_OPUS) && !this.zzo.zzs.isEmpty()) {
                                                                int iZze2 = zzhc.zze((byte[]) this.zzo.zzs.get(z3 ? 1 : 0));
                                                                zzt zztVarZza2 = this.zzo.zza();
                                                                zztVarZza2.zzL(iZze2);
                                                                this.zzo = zztVarZza2.zzQ();
                                                            }
                                                            zzaq(this.zzo, r3);
                                                            this.zzae = z3;
                                                        }
                                                        zzjcVar.zzm();
                                                        zzvVar = this.zzo;
                                                        if (zzvVar != null && Objects.equals(zzvVar.zzp, MimeTypes.AUDIO_OPUS)) {
                                                            if (zzjcVar.zze()) {
                                                                zzjcVar.zza = this.zzo;
                                                                zzax(zzjcVar);
                                                            }
                                                            if (zzhc.zzf(zzH(), zzjcVar.zzd)) {
                                                                this.zzl.zza(zzjcVar, this.zzo.zzs);
                                                            }
                                                        }
                                                        if (!zzvlVar.zzq()) {
                                                            jZzH = zzH();
                                                            if (zzby(jZzH, zzvlVar.zzo()) == zzby(jZzH, zzjcVar.zzd)) {
                                                            }
                                                            this.zzR = true;
                                                            break;
                                                        }
                                                        if (!zzvlVar.zzr(zzjcVar)) {
                                                            this.zzR = true;
                                                            break;
                                                        }
                                                    }
                                                    if (zzvlVar.zzq()) {
                                                        zzvlVar.zzm();
                                                    }
                                                    if (!zzvlVar.zzq() && !this.zzac && !this.zzS) {
                                                        break;
                                                    }
                                                    r6 = r3;
                                                }
                                            } catch (IllegalStateException e) {
                                                e = e;
                                                z9 = true;
                                                b3 = 0;
                                                z = z9;
                                                b2 = b3;
                                                z2 = e instanceof MediaCodec.CodecException;
                                                if (!z2) {
                                                    stackTrace = e.getStackTrace();
                                                    if (stackTrace.length > 0) {
                                                    }
                                                    throw e;
                                                }
                                                zzao(e);
                                                if (z2) {
                                                    r2 = b2;
                                                } else {
                                                    r2 = b2;
                                                }
                                                if (r2 != 0) {
                                                    zzaO();
                                                }
                                                zzvwVarZzaV = zzaV(e, this.zzD);
                                                if (zzvwVarZzaV.zza == 1101) {
                                                    i2 = 4006;
                                                } else {
                                                    i2 = 4003;
                                                }
                                                throw zzQ(zzvwVarZzaV, this.zzn, r2, i2);
                                            }
                                        }
                                        Trace.endSection();
                                    } catch (IllegalStateException e2) {
                                        e = e2;
                                    }
                                } catch (MediaCodec.CryptoException e3) {
                                    e = e3;
                                    b3 = 0;
                                    r4 = b3;
                                    throw zzQ(e, this.zzn, r4, zzfq.zzJ(e.getErrorCode()));
                                }
                            } else {
                                byte b4 = -5;
                                Throwable th2 = null;
                                boolean z10 = false;
                                if (this.zzw != null) {
                                    long jZzb = zzM().zzb();
                                    Trace.beginSection("drainAndFeed");
                                    long j6 = jZzb;
                                    while (true) {
                                        zzvu zzvuVar = this.zzw;
                                        if (zzvuVar == null) {
                                            throw th2;
                                        }
                                        if (zzaE()) {
                                            if (this.zzaf.zza() || this.zzaf.zzg() == C.TIME_UNSET || this.zzj.presentationTimeUs - this.zzaf.zze() < this.zzaf.zzg()) {
                                                z4 = z10;
                                            } else {
                                                z4 = z9;
                                            }
                                            if (!this.zzaj || this.zzj.presentationTimeUs < zzH() || z4) {
                                                z5 = z9;
                                            } else {
                                                z5 = z10;
                                            }
                                            this.zzP = z5;
                                            if (this.zzaf.zzl() != C.TIME_UNSET || this.zzaf.zzl() > this.zzj.presentationTimeUs || z4) {
                                                z6 = z10;
                                            } else {
                                                z6 = z9;
                                            }
                                            byteBuffer = this.zzO;
                                            i3 = this.zzN;
                                            bufferInfo = this.zzj;
                                            j3 = j6;
                                            i4 = bufferInfo.flags;
                                            j4 = bufferInfo.presentationTimeUs;
                                            z7 = this.zzP;
                                            zzvVar3 = this.zzo;
                                            if (zzvVar3 == null) {
                                                throw th2;
                                            }
                                            th = th2;
                                            if (zzat(j, j2, zzvuVar, byteBuffer, i3, i4, 1, j4, z7, z6, zzvVar3)) {
                                                zzbb(bufferInfo.presentationTimeUs);
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                if (!z8 && this.zzY && z6) {
                                                    this.zzJ = zzM().zza();
                                                }
                                                zzbp();
                                                if (z8) {
                                                    zzbu();
                                                } else {
                                                    j6 = j3;
                                                    if (!zzaD(j6)) {
                                                        break;
                                                    }
                                                    th2 = th;
                                                    z9 = true;
                                                    i5 = 2;
                                                    z10 = false;
                                                    b4 = -5;
                                                }
                                            }
                                            j6 = j3;
                                            break;
                                        }
                                        MediaCodec.BufferInfo bufferInfo2 = this.zzj;
                                        int iZzf = zzvuVar.zzf(bufferInfo2);
                                        if (iZzf >= 0) {
                                            bufferInfo2.presentationTimeUs -= this.zzak;
                                            if (!this.zzH) {
                                                if (bufferInfo2.size == 0 && (bufferInfo2.flags & 4) != 0) {
                                                    zzbu();
                                                    th = th2;
                                                    break;
                                                }
                                                this.zzN = iZzf;
                                                ByteBuffer byteBufferZzj = zzvuVar.zzj(iZzf);
                                                this.zzO = byteBufferZzj;
                                                if (byteBufferZzj != null) {
                                                    byteBufferZzj.position(bufferInfo2.offset);
                                                    this.zzO.limit(bufferInfo2.offset + bufferInfo2.size);
                                                }
                                                zzv zzvVar5 = (zzv) this.zzaf.zzf().zze(bufferInfo2.presentationTimeUs);
                                                if (zzvVar5 == null && this.zzah && this.zzy != null) {
                                                    zzvVar5 = (zzv) this.zzaf.zzf().zzd();
                                                }
                                                if (zzvVar5 == null) {
                                                    if (this.zzz && this.zzo != null) {
                                                    }
                                                    if (this.zzaf.zza()) {
                                                        z4 = z10;
                                                    } else {
                                                        z4 = z10;
                                                    }
                                                    if (this.zzaj) {
                                                        z5 = z9;
                                                    } else {
                                                        z5 = z9;
                                                    }
                                                    this.zzP = z5;
                                                    if (this.zzaf.zzl() != C.TIME_UNSET) {
                                                        z6 = z10;
                                                    } else {
                                                        z6 = z10;
                                                    }
                                                    byteBuffer = this.zzO;
                                                    i3 = this.zzN;
                                                    bufferInfo = this.zzj;
                                                    j3 = j6;
                                                    i4 = bufferInfo.flags;
                                                    j4 = bufferInfo.presentationTimeUs;
                                                    z7 = this.zzP;
                                                    zzvVar3 = this.zzo;
                                                    if (zzvVar3 == null) {
                                                        throw th2;
                                                    }
                                                    th = th2;
                                                    if (zzat(j, j2, zzvuVar, byteBuffer, i3, i4, 1, j4, z7, z6, zzvVar3)) {
                                                        zzbb(bufferInfo.presentationTimeUs);
                                                        if ((bufferInfo.flags & 4) != 0) {
                                                            z8 = true;
                                                        } else {
                                                            z8 = false;
                                                        }
                                                        if (!z8) {
                                                            this.zzJ = zzM().zza();
                                                        }
                                                        zzbp();
                                                        if (z8) {
                                                            zzbu();
                                                        } else {
                                                            j6 = j3;
                                                            if (!zzaD(j6)) {
                                                                break;
                                                                break;
                                                            }
                                                            th2 = th;
                                                            z9 = true;
                                                            i5 = 2;
                                                            z10 = false;
                                                            b4 = -5;
                                                        }
                                                    }
                                                    j6 = j3;
                                                    break;
                                                }
                                                this.zzo = zzvVar5;
                                                zzv zzvVar6 = this.zzo;
                                                if (zzvVar6 == null) {
                                                    throw th2;
                                                }
                                                zzaq(zzvVar6, this.zzy);
                                                this.zzz = z10;
                                                this.zzah = z10;
                                                if (this.zzaf.zza()) {
                                                    z4 = z10;
                                                } else {
                                                    z4 = z10;
                                                }
                                                if (this.zzaj) {
                                                    z5 = z9;
                                                } else {
                                                    z5 = z9;
                                                }
                                                this.zzP = z5;
                                                if (this.zzaf.zzl() != C.TIME_UNSET) {
                                                    z6 = z10;
                                                } else {
                                                    z6 = z10;
                                                }
                                                byteBuffer = this.zzO;
                                                i3 = this.zzN;
                                                bufferInfo = this.zzj;
                                                j3 = j6;
                                                i4 = bufferInfo.flags;
                                                j4 = bufferInfo.presentationTimeUs;
                                                z7 = this.zzP;
                                                zzvVar3 = this.zzo;
                                                if (zzvVar3 == null) {
                                                    throw th2;
                                                }
                                                th = th2;
                                                if (zzat(j, j2, zzvuVar, byteBuffer, i3, i4, 1, j4, z7, z6, zzvVar3)) {
                                                    zzbb(bufferInfo.presentationTimeUs);
                                                    if ((bufferInfo.flags & 4) != 0) {
                                                        z8 = true;
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    if (!z8) {
                                                        this.zzJ = zzM().zza();
                                                    }
                                                    zzbp();
                                                    if (z8) {
                                                        zzbu();
                                                    } else {
                                                        j6 = j3;
                                                        if (!zzaD(j6)) {
                                                            break;
                                                            break;
                                                        }
                                                        th2 = th;
                                                        z9 = true;
                                                        i5 = 2;
                                                        z10 = false;
                                                        b4 = -5;
                                                    }
                                                }
                                                j6 = j3;
                                                break;
                                            }
                                            this.zzH = z10;
                                            zzvuVar.zzc(iZzf, z10);
                                            th = th2;
                                            if (!zzaD(j6)) {
                                                break;
                                                break;
                                            }
                                            th2 = th;
                                            z9 = true;
                                            i5 = 2;
                                            z10 = false;
                                            b4 = -5;
                                        } else {
                                            if (iZzf != -2) {
                                                if (this.zzI && (this.zzac || this.zzV == i5)) {
                                                    zzbu();
                                                }
                                                long j7 = this.zzJ;
                                                if (j7 != C.TIME_UNSET && j7 + 100 < zzM().zza()) {
                                                    zzbu();
                                                }
                                                th = th2;
                                                break;
                                            }
                                            this.zzZ = z9;
                                            zzvu zzvuVar2 = this.zzw;
                                            if (zzvuVar2 == null) {
                                                throw th2;
                                            }
                                            MediaFormat mediaFormatZzg = zzvuVar2.zzg();
                                            if (this.zzE != 0 && mediaFormatZzg.getInteger(TJAdUnitConstants.String.WIDTH) == 32 && mediaFormatZzg.getInteger(TJAdUnitConstants.String.HEIGHT) == 32) {
                                                this.zzH = z9;
                                            } else {
                                                if (Build.VERSION.SDK_INT >= 29 && !this.zzan.isEmpty()) {
                                                    zzgzl<String> zzgzlVar = this.zzan;
                                                    zzjg zzjgVar = zzjg.zza;
                                                    zzjf zzjfVar = new zzjf();
                                                    for (String str : zzgzlVar) {
                                                        if (mediaFormatZzg.containsKey(str)) {
                                                            int valueTypeForKey = mediaFormatZzg.getValueTypeForKey(str);
                                                            if (valueTypeForKey == z9) {
                                                                zzjfVar.zza(str, mediaFormatZzg.getInteger(str));
                                                            } else if (valueTypeForKey == i5) {
                                                                zzjfVar.zzb(str, mediaFormatZzg.getLong(str));
                                                            } else if (valueTypeForKey == 3) {
                                                                zzjfVar.zzc(str, mediaFormatZzg.getFloat(str));
                                                            } else if (valueTypeForKey == 4) {
                                                                zzjfVar.zzd(str, mediaFormatZzg.getString(str));
                                                            } else if (valueTypeForKey == 5) {
                                                                zzjfVar.zze(str, mediaFormatZzg.getByteBuffer(str));
                                                            }
                                                        }
                                                    }
                                                    zzjg zzjgVarZzg = zzjfVar.zzg();
                                                    if (!zzjgVarZzg.equals(this.zzam)) {
                                                        this.zzam = zzjgVarZzg;
                                                        zzau(zzjgVarZzg);
                                                    }
                                                }
                                                this.zzy = mediaFormatZzg;
                                                this.zzz = z9;
                                            }
                                            th = th2;
                                            if (!zzaD(j6)) {
                                                break;
                                                break;
                                            }
                                            th2 = th;
                                            z9 = true;
                                            i5 = 2;
                                            z10 = false;
                                            b4 = -5;
                                        }
                                        z2 = e instanceof MediaCodec.CodecException;
                                        if (!z2) {
                                            stackTrace = e.getStackTrace();
                                            if (stackTrace.length > 0 || !stackTrace[b2].getClassName().equals("android.media.MediaCodec")) {
                                                throw e;
                                            }
                                        }
                                        zzao(e);
                                        if (z2 || !((MediaCodec.CodecException) e).isRecoverable()) {
                                            r2 = b2;
                                        } else {
                                            r2 = z;
                                        }
                                        if (r2 != 0) {
                                            zzaO();
                                        }
                                        zzvwVarZzaV = zzaV(e, this.zzD);
                                        if (zzvwVarZzaV.zza == 1101) {
                                            i2 = 4006;
                                        } else {
                                            i2 = 4003;
                                        }
                                        throw zzQ(zzvwVarZzaV, this.zzn, r2, i2);
                                    }
                                    do {
                                        zzwe zzweVarZzbw = zzbw();
                                        zzzm zzzmVarZzcW = zzcW();
                                        if (zzzmVarZzcW == null) {
                                            throw th;
                                        }
                                        zzweVarZzbw.zzi(zzzmVarZzcW.zzg());
                                        zzvu zzvuVar3 = this.zzw;
                                        if (zzvuVar3 != null && this.zzV != 2 && !this.zzac) {
                                            if (this.zzM < 0) {
                                                int iZze3 = zzvuVar3.zze();
                                                this.zzM = iZze3;
                                                if (iZze3 >= 0) {
                                                    zzjc zzjcVar2 = this.zzg;
                                                    zzjcVar2.zzc = zzvuVar3.zzh(iZze3);
                                                    zzjcVar2.zza();
                                                }
                                            }
                                            z = true;
                                            if (this.zzV == 1) {
                                                if (!this.zzI) {
                                                    this.zzY = true;
                                                    zzvuVar3.zza(this.zzM, 0, 0, 0L, 4);
                                                    zzbo();
                                                }
                                                this.zzV = 2;
                                                break;
                                            }
                                            try {
                                                if (this.zzG) {
                                                    this.zzG = false;
                                                    ByteBuffer byteBuffer3 = this.zzg.zzc;
                                                    if (byteBuffer3 == null) {
                                                        throw th;
                                                    }
                                                    byteBuffer3.put(zzb);
                                                    zzvuVar3.zza(this.zzM, 0, 38, 0L, 0);
                                                    zzbo();
                                                    this.zzX = true;
                                                } else {
                                                    if (this.zzU == 1) {
                                                        int i7 = 0;
                                                        while (true) {
                                                            zzv zzvVar7 = this.zzx;
                                                            if (zzvVar7 == null) {
                                                                throw th;
                                                            }
                                                            if (i7 >= zzvVar7.zzs.size()) {
                                                                this.zzU = 2;
                                                                break;
                                                            }
                                                            byte[] bArr = (byte[]) this.zzx.zzs.get(i7);
                                                            ByteBuffer byteBuffer4 = this.zzg.zzc;
                                                            if (byteBuffer4 == null) {
                                                                throw th;
                                                            }
                                                            byteBuffer4.put(bArr);
                                                            i7++;
                                                        }
                                                    }
                                                    ByteBuffer byteBuffer5 = this.zzg.zzc;
                                                    if (byteBuffer5 == null) {
                                                        throw th;
                                                    }
                                                    int iPosition = byteBuffer5.position();
                                                    final zzme zzmeVarZzI2 = zzI();
                                                    try {
                                                        zzvuVar3.zzi(new Runnable() { // from class: com.google.android.gms.internal.ads.zzwc
                                                            @Override // java.lang.Runnable
                                                            public final /* synthetic */ void run() {
                                                                this.zza.zzbm(zzmeVarZzI2);
                                                            }
                                                        });
                                                        int i8 = this.zzm.get();
                                                        if (i8 == -3) {
                                                            if (!zzcX()) {
                                                                break;
                                                            }
                                                            zzbw().zzm(zzbq());
                                                            break;
                                                        }
                                                        if (i8 == -5) {
                                                            if (this.zzU == 2) {
                                                                this.zzg.zza();
                                                                this.zzU = 1;
                                                            }
                                                            zzap(zzmeVarZzI2);
                                                        } else {
                                                            zzjc zzjcVar3 = this.zzg;
                                                            if (zzjcVar3.zzb()) {
                                                                zzbw().zzm(zzbq());
                                                                if (this.zzU == 2) {
                                                                    zzjcVar3.zza();
                                                                    this.zzU = 1;
                                                                }
                                                                this.zzac = true;
                                                                if (this.zzX) {
                                                                    if (!this.zzI) {
                                                                        this.zzY = true;
                                                                        zzvuVar3.zza(this.zzM, 0, 0, 0L, 4);
                                                                        zzbo();
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
                                                                zzbu();
                                                                break;
                                                            }
                                                            if (this.zzX || zzjcVar3.zzc()) {
                                                                long j8 = zzjcVar3.zzd;
                                                                if (!zzaZ(zzjcVar3)) {
                                                                    boolean zZzl = zzjcVar3.zzl();
                                                                    if (zZzl) {
                                                                        zzjcVar3.zzb.zzc(iPosition);
                                                                    }
                                                                    if (this.zzae) {
                                                                        zzwe zzweVarZzbw2 = zzbw();
                                                                        zzfm zzfmVarZzf = zzweVarZzbw2.zzf();
                                                                        zzv zzvVar8 = this.zzn;
                                                                        if (zzvVar8 == null) {
                                                                            throw th;
                                                                        }
                                                                        zzfmVarZzf.zza(j8, zzvVar8);
                                                                        zzweVarZzbw2.zzk(true);
                                                                        this.zzae = false;
                                                                    }
                                                                    this.zzaa = Math.max(this.zzaa, j8);
                                                                    long jZzP = zzP();
                                                                    if (jZzP == C.TIME_UNSET || j8 - zzbw().zze() < jZzP) {
                                                                        this.zzab = Math.max(this.zzab, j8);
                                                                    }
                                                                    if (zzcX() || zzjcVar3.zzd()) {
                                                                        zzbw().zzm(zzbq());
                                                                    }
                                                                    zzjcVar3.zzm();
                                                                    if (zzjcVar3.zze()) {
                                                                        zzax(zzjcVar3);
                                                                    }
                                                                    if (this.zzaj) {
                                                                        long j9 = this.zzaa;
                                                                        if (j8 <= j9) {
                                                                            this.zzak = (j9 - j8) + 1 + this.zzak;
                                                                        }
                                                                        this.zzaa = j8;
                                                                        this.zzab = j8;
                                                                        this.zzaj = false;
                                                                    }
                                                                    zzaX(zzjcVar3);
                                                                    int iZzaY = zzaY(zzjcVar3);
                                                                    long j10 = j8 + this.zzak;
                                                                    if (zZzl) {
                                                                        zzvuVar3.zzb(this.zzM, 0, zzjcVar3.zzb, j10, iZzaY);
                                                                    } else {
                                                                        int i9 = this.zzM;
                                                                        ByteBuffer byteBuffer6 = zzjcVar3.zzc;
                                                                        if (byteBuffer6 == null) {
                                                                            throw th;
                                                                        }
                                                                        zzvuVar3.zza(i9, 0, byteBuffer6.limit(), j10, iZzaY);
                                                                    }
                                                                    zzbo();
                                                                    this.zzX = true;
                                                                    this.zzU = 0;
                                                                    this.zza.zzc++;
                                                                }
                                                            } else {
                                                                zzjcVar3.zza();
                                                                this.zza.zzd++;
                                                                if (this.zzU == 2) {
                                                                    this.zzU = 1;
                                                                }
                                                            }
                                                        }
                                                    } catch (zzjb e4) {
                                                        zzao(e4);
                                                        zzaC(0);
                                                        zzaA();
                                                    }
                                                }
                                            } catch (IllegalStateException e5) {
                                                e = e5;
                                                b2 = 0;
                                                z2 = e instanceof MediaCodec.CodecException;
                                                if (!z2) {
                                                    stackTrace = e.getStackTrace();
                                                    if (stackTrace.length > 0) {
                                                    }
                                                    throw e;
                                                }
                                                zzao(e);
                                                if (z2) {
                                                    r2 = b2;
                                                } else {
                                                    r2 = b2;
                                                }
                                                if (r2 != 0) {
                                                    zzaO();
                                                }
                                                zzvwVarZzaV = zzaV(e, this.zzD);
                                                if (zzvwVarZzaV.zza == 1101) {
                                                    i2 = 4006;
                                                } else {
                                                    i2 = 4003;
                                                }
                                                throw zzQ(zzvwVarZzaV, this.zzn, r2, i2);
                                            }
                                        }
                                        break;
                                    } while (zzaD(j6));
                                    Trace.endSection();
                                } else {
                                    this.zza.zzd += zzS(j);
                                    zzaC(1);
                                }
                            }
                            this.zza.zza();
                        } catch (IllegalStateException e6) {
                            e = e6;
                            b2 = 0;
                            z = true;
                        }
                    } catch (MediaCodec.CryptoException e7) {
                        e = e7;
                    } catch (IllegalStateException e8) {
                        e = e8;
                    }
                } catch (MediaCodec.CryptoException e9) {
                    e = e9;
                    throw zzQ(e, this.zzn, r4, zzfq.zzJ(e.getErrorCode()));
                } catch (IllegalStateException e10) {
                    e = e10;
                }
            } catch (MediaCodec.CryptoException e11) {
                e = e11;
                r4 = 0;
            }
        } catch (IllegalStateException e12) {
            e = e12;
            z = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public boolean zzab() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public boolean zzac() {
        return this.zzad;
    }

    @Override // com.google.android.gms.internal.ads.zznk
    public final int zzae(zzv zzvVar) throws zzjr {
        try {
            return zzaf(this.zze, zzvVar);
        } catch (zzwj e) {
            throw zzQ(e, zzvVar, false, 4002);
        }
    }

    public abstract int zzaf(zzwh zzwhVar, zzv zzvVar) throws zzwj;

    public abstract List zzag(zzwh zzwhVar, zzv zzvVar, boolean z) throws zzwj;

    public boolean zzah(zzv zzvVar) {
        return false;
    }

    public abstract zzvr zzai(zzvy zzvyVar, zzv zzvVar, @Nullable MediaCrypto mediaCrypto, float f);

    public zzjj zzaj(zzvy zzvyVar, zzv zzvVar, zzv zzvVar2, boolean z) {
        throw null;
    }

    public long zzak(long j, long j2, boolean z) {
        return super.zzW(j, j2);
    }

    public float zzal(float f, zzv zzvVar, zzv[] zzvVarArr) {
        throw null;
    }

    public void zzam(String str, zzvr zzvrVar, long j, long j2) {
        throw null;
    }

    public void zzan(String str) {
        throw null;
    }

    public void zzao(Exception exc) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf  */
    @Nullable
    public zzjj zzap(zzme zzmeVar) throws zzjr {
        int i2;
        Pair pairZze;
        String str;
        boolean z = true;
        this.zzae = true;
        zzv zzvVarZzQ = zzmeVar.zzb;
        zzvVarZzQ.getClass();
        String str2 = zzvVarZzQ.zzp;
        if (str2 == null) {
            throw zzQ(new IllegalArgumentException("Sample MIME type is null."), zzvVarZzQ, false, 4005);
        }
        if (str2.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1) || str2.equals(MimeTypes.VIDEO_VP9) || str2.equals(MimeTypes.AUDIO_E_AC3) || str2.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
            if (!zzvVarZzQ.zzs.isEmpty()) {
                zzt zztVarZza = zzvVarZzQ.zza();
                zztVarZza.zzr(null);
                zzvVarZzQ = zztVarZza.zzQ();
            }
        } else if (str2.equals("video/dolby-vision")) {
            int i3 = zzdr.zza;
            if (str2.equals("video/dolby-vision") && (pairZze = zzdr.zze(zzvVarZzQ)) != null) {
                int iIntValue = ((Integer) pairZze.first).intValue();
                if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
                    str = "video/hevc";
                } else if (iIntValue == 512) {
                    str = "video/avc";
                } else if (iIntValue != 1024) {
                    str = null;
                } else {
                    str = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                }
            } else {
                str = null;
            }
            if (Objects.equals(str, com.unity3d.services.core.device.MimeTypes.VIDEO_AV1)) {
                if (!zzvVarZzQ.zzs.isEmpty()) {
                    zzt zztVarZza2 = zzvVarZzQ.zza();
                    zztVarZza2.zzr(null);
                    zzvVarZzQ = zztVarZza2.zzQ();
                }
            }
        }
        zzv zzvVar = zzvVarZzQ;
        this.zzq = zzmeVar.zza;
        this.zzn = zzvVar;
        if (this.zzQ) {
            this.zzS = true;
            return null;
        }
        zzvu zzvuVar = this.zzw;
        if (zzvuVar == null) {
            this.zzB = null;
            zzaG();
            return null;
        }
        zzvy zzvyVar = this.zzD;
        zzvyVar.getClass();
        zzv zzvVar2 = this.zzx;
        zzvVar2.getClass();
        zzuq zzuqVar = this.zzp;
        zzuq zzuqVar2 = this.zzq;
        if (zzuqVar != zzuqVar2) {
            zzbt();
            return new zzjj(zzvyVar.zza, zzvVar2, zzvVar, 0, 128);
        }
        zzjj zzjjVarZzaj = zzaj(zzvyVar, zzvVar2, zzvVar, zzbw().zzj());
        int i4 = zzjjVarZzaj.zzd;
        if (i4 != 0) {
            if (i4 == 1) {
                zzbr(zzvVar);
                this.zzx = zzvVar;
                if (zzuqVar2 != zzuqVar) {
                    if (!zzbs()) {
                        i2 = 2;
                    }
                } else if (this.zzX) {
                    this.zzV = 1;
                    if (zzaQ()) {
                        this.zzW = 3;
                        i2 = 2;
                    } else {
                        this.zzW = 1;
                    }
                }
            } else if (i4 != 2) {
                zzbr(zzvVar);
                this.zzx = zzvVar;
                if (zzuqVar2 != zzuqVar && !zzbs()) {
                    i2 = 2;
                }
            } else {
                zzbr(zzvVar);
                this.zzT = true;
                this.zzU = 1;
                int i5 = this.zzE;
                if (i5 != 2 && (i5 != 1 || zzvVar.zzw != zzvVar2.zzw || zzvVar.zzx != zzvVar2.zzx)) {
                    z = false;
                }
                this.zzG = z;
                this.zzx = zzvVar;
                if (zzuqVar2 != zzuqVar && !zzbs()) {
                    i2 = 2;
                }
            }
            return (i4 != 0 || (this.zzw == zzvuVar && this.zzW != 3)) ? zzjjVarZzaj : new zzjj(zzvyVar.zza, zzvVar2, zzvVar, 0, i2);
        }
        zzbt();
        i2 = 0;
        if (i4 != 0) {
        }
    }

    public void zzaq(zzv zzvVar, @Nullable MediaFormat mediaFormat) throws zzjr {
        throw null;
    }

    public abstract boolean zzat(long j, long j2, @Nullable zzvu zzvuVar, @Nullable ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjr;

    public abstract void zzau(zzjg zzjgVar);

    public void zzav() throws zzjr {
        throw null;
    }

    public void zzax(zzjc zzjcVar) throws zzjr {
        throw null;
    }

    public final long zzba() {
        return this.zzag;
    }

    public void zzbb(long j) {
        this.zzag = Math.max(j, this.zzag);
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || j < ((zzwe) arrayDeque.peek()).zzc()) {
                return;
            }
            zzwe zzweVar = (zzwe) arrayDeque.poll();
            zzweVar.getClass();
            zzbv(zzweVar);
            zzas();
        }
    }

    public final boolean zzbc() {
        if (this.zzn == null) {
            return false;
        }
        if (zzT() || zzaE()) {
            return true;
        }
        return this.zzL != C.TIME_UNSET && zzM().zzb() < this.zzL;
    }

    public final float zzbd() {
        return this.zzu;
    }

    @Nullable
    public final zznh zzbe() {
        return this.zzr;
    }

    public final void zzbf() {
        zzbr(this.zzx);
    }

    public final long zzbg() {
        return this.zzaf.zzl();
    }

    public final long zzbh() {
        return this.zzaa;
    }

    public final long zzbi() {
        return this.zzaf.zze();
    }

    public final long zzbj() {
        return this.zzaf.zzd();
    }

    public final void zzbk(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.zzal.zzb(mediaFormat);
        }
    }

    public final /* synthetic */ void zzbm(zzme zzmeVar) {
        this.zzm.set(zzR(zzmeVar, this.zzg, 0));
    }

    public final /* synthetic */ zznh zzbn() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznk
    public final int zzu() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznd
    public void zzx(int i2, @Nullable Object obj) throws zzjr {
        if (i2 != 11) {
            return;
        }
        zznh zznhVar = (zznh) obj;
        zznhVar.getClass();
        this.zzr = zznhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public void zzy(boolean z, boolean z2) throws zzjr {
        this.zza = new zzji();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // com.google.android.gms.internal.ads.zzje
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzz(com.google.android.gms.internal.ads.zzv[] r14, long r15, long r17, com.google.android.gms.internal.ads.zzxt r19) throws com.google.android.gms.internal.ads.zzjr {
        /*
            r13 = this;
            long r7 = r13.zzP()
            com.google.android.gms.internal.ads.zzzm r14 = r13.zzcW()
            r14.getClass()
            int r9 = r14.zzg()
            com.google.android.gms.internal.ads.zzwe r14 = r13.zzaf
            long r0 = r14.zze()
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 != 0) goto L37
            com.google.android.gms.internal.ads.zzwe r0 = new com.google.android.gms.internal.ads.zzwe
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9, r10)
            r13.zzbv(r0)
            boolean r14 = r13.zzai
            if (r14 == 0) goto L6d
            r13.zzas()
            return
        L37:
            java.util.ArrayDeque r14 = r13.zzk
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L6e
            long r0 = r13.zzaa
            int r2 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r2 == 0) goto L4f
            long r2 = r13.zzag
            int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r4 == 0) goto L6e
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L6e
        L4f:
            com.google.android.gms.internal.ads.zzwe r0 = new com.google.android.gms.internal.ads.zzwe
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9, r10)
            r13.zzbv(r0)
            com.google.android.gms.internal.ads.zzwe r14 = r13.zzaf
            long r0 = r14.zze()
            int r14 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r14 == 0) goto L6d
            r13.zzas()
        L6d:
            return
        L6e:
            com.google.android.gms.internal.ads.zzwe r0 = new com.google.android.gms.internal.ads.zzwe
            long r1 = r13.zzaa
            r10 = 0
            r3 = r15
            r5 = r17
            r0.<init>(r1, r3, r5, r7, r9, r10)
            r14.add(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwf.zzz(com.google.android.gms.internal.ads.zzv[], long, long, com.google.android.gms.internal.ads.zzxt):void");
    }

    public void zzas() {
    }

    public void zzaX(zzjc zzjcVar) throws zzjr {
    }

    public void zzaw(long j) {
    }
}
