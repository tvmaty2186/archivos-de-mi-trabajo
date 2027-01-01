package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.k5c;
import defpackage.v10;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzadu extends zzwf implements zzaej {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private zzez zzA;
    private boolean zzB;
    private int zzC;
    private int zzD;
    private long zzE;
    private int zzF;
    private int zzG;
    private int zzH;

    @Nullable
    private zznp zzI;
    private long zzJ;
    private boolean zzK;
    private long zzL;
    private int zzM;
    private zzbv zzN;

    @Nullable
    private zzbv zzO;
    private int zzP;
    private int zzQ;

    @Nullable
    private zzaeh zzR;
    private long zzS;
    private boolean zzT;
    private int zzU;
    private final Context zze;
    private final boolean zzf;
    private final zzafe zzg;
    private final boolean zzh;
    private final zzaek zzi;
    private final zzaei zzj;
    private final zzadl zzk;

    @Nullable
    private final zzacz zzl;
    private final long zzm;

    @Nullable
    private final zzael zzn;
    private final PriorityQueue zzo;
    private zzads zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private boolean zzt;
    private zzafk zzu;
    private boolean zzv;
    private int zzw;
    private List zzx;

    @Nullable
    private Surface zzy;

    @Nullable
    private zzadw zzz;

    public zzadu(zzadr zzadrVar) {
        super(zzadrVar.zze().getApplicationContext(), 2, zzadrVar.zzg(), zzadrVar.zzf(), false, 0.0f);
        Context applicationContext = zzadrVar.zze().getApplicationContext();
        this.zze = applicationContext;
        this.zzu = null;
        this.zzg = new zzafe(zzadrVar.zzh(), zzadrVar.zzi());
        this.zzf = this.zzu == null;
        zzaek zzaekVar = new zzaek(applicationContext, this, 0L, true);
        this.zzi = zzaekVar;
        zzaekVar.zza(50000L);
        this.zzj = new zzaei();
        this.zzk = new zzadl(new zzadj() { // from class: com.google.android.gms.internal.ads.zzadt
            @Override // com.google.android.gms.internal.ads.zzadj
            public final /* synthetic */ void zza(float f) {
                this.zza.zzbq(f);
            }
        });
        int i2 = zzal.zza;
        this.zzh = "NVIDIA".equals(Build.MANUFACTURER);
        this.zzA = zzez.zza;
        this.zzC = 1;
        this.zzD = 0;
        this.zzN = zzbv.zza;
        this.zzQ = 0;
        this.zzO = null;
        this.zzP = -1000;
        this.zzS = C.TIME_UNSET;
        this.zzl = new zzacz();
        this.zzo = new PriorityQueue();
        this.zzm = -15000L;
        this.zzn = new zzael(1.0f);
        this.zzI = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r3.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP8) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a4, code lost:
    
        if (r3.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_MP4V) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bc, code lost:
    
        if (r3.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c5, code lost:
    
        if (r3.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H263) != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int zzay(com.google.android.gms.internal.ads.zzvy r8, com.google.android.gms.internal.ads.zzv r9) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadu.zzay(com.google.android.gms.internal.ads.zzvy, com.google.android.gms.internal.ads.zzv):int");
    }

    private final boolean zzbA(zzvy zzvyVar) {
        if (this.zzu != null) {
            return true;
        }
        Surface surface = this.zzy;
        return (surface != null && surface.isValid()) || zzbu(zzvyVar) || zzaE(zzvyVar);
    }

    @Nullable
    private final Surface zzbB(zzvy zzvyVar) {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            return zzafkVar.zzk();
        }
        Surface surface = this.zzy;
        if (surface != null) {
            return surface;
        }
        if (zzbu(zzvyVar)) {
            return null;
        }
        zzgvz.zzh(zzaE(zzvyVar));
        zzadw zzadwVar = this.zzz;
        if (zzadwVar != null) {
            if (zzadwVar.zza != zzvyVar.zzf) {
                zzbC();
            }
        }
        if (this.zzz == null) {
            this.zzz = zzadw.zzb(this.zze, zzvyVar.zzf);
        }
        return this.zzz;
    }

    private final void zzbC() {
        zzadw zzadwVar = this.zzz;
        if (zzadwVar != null) {
            zzadwVar.release();
            this.zzz = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzbD, reason: merged with bridge method [inline-methods] */
    public final void zzbr() {
        this.zzg.zzg(this.zzy);
        this.zzB = true;
    }

    private final void zzbE() {
        zzbv zzbvVar = this.zzO;
        if (zzbvVar != null) {
            this.zzg.zzf(zzbvVar);
        }
    }

    public static int zzbo(zzvy zzvyVar, zzv zzvVar) {
        int i2 = zzvVar.zzq;
        if (i2 == -1) {
            return zzay(zzvyVar, zzvVar);
        }
        List list = zzvVar.zzs;
        int size = list.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += ((byte[]) list.get(i3)).length;
        }
        return i2 + length;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0132  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0146  */
    /* JADX WARN: Code duplicated, block: B:111:0x0150  */
    /* JADX WARN: Code duplicated, block: B:114:0x015a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x016e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0196  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:165:0x0204  */
    /* JADX WARN: Code duplicated, block: B:168:0x020e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0218  */
    /* JADX WARN: Code duplicated, block: B:174:0x0222  */
    /* JADX WARN: Code duplicated, block: B:177:0x022c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0236  */
    /* JADX WARN: Code duplicated, block: B:183:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x024a  */
    /* JADX WARN: Code duplicated, block: B:189:0x0254  */
    /* JADX WARN: Code duplicated, block: B:192:0x025e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0268  */
    /* JADX WARN: Code duplicated, block: B:198:0x0272  */
    /* JADX WARN: Code duplicated, block: B:201:0x027c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0286  */
    /* JADX WARN: Code duplicated, block: B:207:0x0290  */
    /* JADX WARN: Code duplicated, block: B:210:0x029a  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:228:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:231:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:240:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:243:0x0308  */
    /* JADX WARN: Code duplicated, block: B:246:0x0312  */
    /* JADX WARN: Code duplicated, block: B:249:0x031c  */
    /* JADX WARN: Code duplicated, block: B:252:0x0326  */
    /* JADX WARN: Code duplicated, block: B:255:0x0330  */
    /* JADX WARN: Code duplicated, block: B:258:0x033a  */
    /* JADX WARN: Code duplicated, block: B:261:0x0344  */
    /* JADX WARN: Code duplicated, block: B:264:0x034e  */
    /* JADX WARN: Code duplicated, block: B:267:0x0358  */
    /* JADX WARN: Code duplicated, block: B:270:0x0362  */
    /* JADX WARN: Code duplicated, block: B:273:0x036c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0376  */
    /* JADX WARN: Code duplicated, block: B:279:0x0380  */
    /* JADX WARN: Code duplicated, block: B:282:0x038a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0394  */
    /* JADX WARN: Code duplicated, block: B:288:0x039e  */
    /* JADX WARN: Code duplicated, block: B:291:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:294:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:297:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:300:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:303:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:306:0x03da  */
    /* JADX WARN: Code duplicated, block: B:309:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:312:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:315:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x0402  */
    /* JADX WARN: Code duplicated, block: B:321:0x040c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0416  */
    /* JADX WARN: Code duplicated, block: B:327:0x0420  */
    /* JADX WARN: Code duplicated, block: B:330:0x042a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0434  */
    /* JADX WARN: Code duplicated, block: B:336:0x043e  */
    /* JADX WARN: Code duplicated, block: B:339:0x0448  */
    /* JADX WARN: Code duplicated, block: B:342:0x0452  */
    /* JADX WARN: Code duplicated, block: B:345:0x045c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0466  */
    /* JADX WARN: Code duplicated, block: B:351:0x0470  */
    /* JADX WARN: Code duplicated, block: B:354:0x047a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0484  */
    /* JADX WARN: Code duplicated, block: B:360:0x048e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0498  */
    /* JADX WARN: Code duplicated, block: B:366:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:369:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:372:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:375:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:378:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:381:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:384:0x04de  */
    /* JADX WARN: Code duplicated, block: B:387:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:390:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:393:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:396:0x0506  */
    /* JADX WARN: Code duplicated, block: B:399:0x0510  */
    /* JADX WARN: Code duplicated, block: B:402:0x051a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0524  */
    /* JADX WARN: Code duplicated, block: B:408:0x052e  */
    /* JADX WARN: Code duplicated, block: B:411:0x0538  */
    /* JADX WARN: Code duplicated, block: B:414:0x0542  */
    /* JADX WARN: Code duplicated, block: B:417:0x054c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:420:0x0556  */
    /* JADX WARN: Code duplicated, block: B:423:0x0560  */
    /* JADX WARN: Code duplicated, block: B:426:0x056a  */
    /* JADX WARN: Code duplicated, block: B:429:0x0574  */
    /* JADX WARN: Code duplicated, block: B:432:0x057e  */
    /* JADX WARN: Code duplicated, block: B:435:0x0588  */
    /* JADX WARN: Code duplicated, block: B:438:0x0592  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[Catch: all -> 0x0070, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:441:0x059c  */
    /* JADX WARN: Code duplicated, block: B:444:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:447:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:450:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:453:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:456:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:459:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:462:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:465:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:468:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082 A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:471:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:474:0x0608  */
    /* JADX WARN: Code duplicated, block: B:477:0x0611  */
    /* JADX WARN: Code duplicated, block: B:480:0x061a  */
    /* JADX WARN: Code duplicated, block: B:483:0x0623  */
    /* JADX WARN: Code duplicated, block: B:486:0x062c  */
    /* JADX WARN: Code duplicated, block: B:489:0x0635  */
    /* JADX WARN: Code duplicated, block: B:492:0x063e  */
    /* JADX WARN: Code duplicated, block: B:495:0x0647  */
    /* JADX WARN: Code duplicated, block: B:498:0x0650  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:501:0x065a A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:505:0x0664  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1 A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0672, B:10:0x0013, B:12:0x001c, B:508:0x066e, B:43:0x0077, B:46:0x0082, B:78:0x00e1, B:501:0x065a), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0128  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:327:0x0420
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final boolean zzbt(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 2290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadu.zzbt(java.lang.String):boolean");
    }

    public static final boolean zzbu(zzvy zzvyVar) {
        return Build.VERSION.SDK_INT >= 35 && zzvyVar.zzh;
    }

    private static List zzbv(Context context, zzwh zzwhVar, zzv zzvVar, boolean z, boolean z2) throws zzwj {
        String str = zzvVar.zzp;
        if (str == null) {
            return zzgzb.zzi();
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzadq.zza(context)) {
            List listZzd = zzwp.zzd(zzwhVar, zzvVar, z, z2);
            if (!listZzd.isEmpty()) {
                return listZzd;
            }
        }
        return zzwp.zzc(zzwhVar, zzvVar, z, z2);
    }

    private final void zzbw(@Nullable Object obj) throws zzjr {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.zzy == surface) {
            if (surface != null) {
                zzbE();
                Surface surface2 = this.zzy;
                if (surface2 == null || !this.zzB) {
                    return;
                }
                this.zzg.zzg(surface2);
                return;
            }
            return;
        }
        this.zzy = surface;
        if (this.zzu == null) {
            this.zzi.zze(surface);
        }
        boolean z = false;
        this.zzB = false;
        int iZze = zze();
        zzvu zzvuVarZzaK = zzaK();
        if (zzvuVarZzaK != null) {
            if (this.zzu == null) {
                zzvy zzvyVarZzaN = zzaN();
                zzvyVarZzaN.getClass();
                if (!zzbA(zzvyVarZzaN) || this.zzq) {
                    zzaO();
                    zzaG();
                } else {
                    Surface surfaceZzbB = zzbB(zzvyVarZzaN);
                    if (surfaceZzbB != null) {
                        zzvuVarZzaK.zzn(surfaceZzbB);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            g0.e();
                            return;
                        }
                        zzvuVarZzaK.zzo();
                    }
                    z = true;
                }
            } else {
                z = true;
            }
        }
        if (surface != null) {
            zzbE();
        } else {
            this.zzO = null;
            zzafk zzafkVar = this.zzu;
            if (zzafkVar != null) {
                zzafkVar.zzq();
            }
        }
        if (iZze == 2) {
            zzafk zzafkVar2 = this.zzu;
            if (zzafkVar2 != null) {
                zzafkVar2.zzw(z);
            } else {
                this.zzi.zzk(z);
            }
        }
    }

    private final boolean zzbx(zzjc zzjcVar) {
        if (zzcX() || zzjcVar.zzd() || zzP() == C.TIME_UNSET) {
            return true;
        }
        return zzP() - (zzjcVar.zzd - zzbi()) <= 100000;
    }

    private final boolean zzby(zzjc zzjcVar) {
        return zzjcVar.zzd < zzH();
    }

    private final void zzbz(long j, long j2, zzv zzvVar) {
        zzaeh zzaehVar = this.zzR;
        if (zzaehVar != null) {
            zzaehVar.zzcT(j, j2, zzvVar, zzaM());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzA(long j, boolean z, boolean z2) throws zzjr {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null && !z) {
            zzafkVar.zzg(true);
        }
        if (z2) {
            this.zzJ = j;
        }
        super.zzA(j, z, z2);
        if (this.zzu == null) {
            this.zzi.zzn();
        }
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
        if (z) {
            zzafk zzafkVar2 = this.zzu;
            if (zzafkVar2 != null) {
                zzafkVar2.zzw(false);
            } else {
                this.zzi.zzk(false);
            }
        }
        this.zzG = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzB() {
        this.zzF = 0;
        this.zzE = zzM().zzb();
        this.zzL = 0L;
        this.zzM = 0;
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zza();
        } else {
            this.zzi.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzC() {
        if (this.zzF > 0) {
            long jZzb = zzM().zzb();
            this.zzg.zzd(this.zzF, jZzb - this.zzE);
            this.zzF = 0;
            this.zzE = jZzb;
        }
        int i2 = this.zzM;
        if (i2 != 0) {
            this.zzg.zze(this.zzL, i2);
            this.zzL = 0L;
            this.zzM = 0;
        }
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzb();
        } else {
            this.zzi.zzd();
        }
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzD() {
        this.zzO = null;
        this.zzB = false;
        this.zzK = zzaR();
        try {
            super.zzD();
        } finally {
            zzafe zzafeVar = this.zzg;
            zzafeVar.zzi(((zzwf) this).zza);
            zzafeVar.zzf(zzbv.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzE() {
        try {
            super.zzE();
        } finally {
            this.zzv = false;
            this.zzS = C.TIME_UNSET;
            this.zzt = false;
            zzbC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzje
    public final void zzF() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null || !this.zzf) {
            return;
        }
        zzafkVar.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzni, com.google.android.gms.internal.ads.zznk
    public final String zzV() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final boolean zzX(long j) {
        if (zzbh() == C.TIME_UNSET || j < this.zzJ) {
            return false;
        }
        long jZzba = zzba();
        return jZzba == C.TIME_UNSET || j > jZzba;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final void zzY(float f, float f2) throws zzjr {
        super.zzY(f, f2);
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzm(f);
        } else {
            this.zzi.zzp(f);
        }
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzc(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzni
    public final void zzZ() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null) {
            this.zzi.zzi();
            return;
        }
        int i2 = this.zzw;
        if (i2 == 0 || i2 == 1) {
            this.zzw = 0;
        } else {
            zzafkVar.zzt();
        }
    }

    public final void zzaA(zzvu zzvuVar, int i2, long j) {
        Trace.beginSection("dropVideoBuffer");
        zzvuVar.zzc(i2, false);
        Trace.endSection();
        zzaB(0, 1);
    }

    public final void zzaB(int i2, int i3) {
        zzji zzjiVar = ((zzwf) this).zza;
        zzjiVar.zzh += i2;
        int i4 = i2 + i3;
        zzjiVar.zzg += i4;
        this.zzF += i4;
        int i5 = this.zzG + i4;
        this.zzG = i5;
        zzjiVar.zzi = Math.max(i5, zzjiVar.zzi);
    }

    public final void zzaC(long j) {
        zzji zzjiVar = ((zzwf) this).zza;
        zzjiVar.zzk += j;
        zzjiVar.zzl++;
        this.zzL += j;
        this.zzM++;
    }

    public final void zzaD(zzvu zzvuVar, int i2, long j, long j2) {
        Trace.beginSection("releaseOutputBuffer");
        zzvuVar.zzd(i2, j2);
        Trace.endSection();
        ((zzwf) this).zza.zze++;
        this.zzG = 0;
        if (this.zzu == null) {
            zzbv zzbvVar = this.zzN;
            if (!zzbvVar.equals(zzbv.zza) && !zzbvVar.equals(this.zzO)) {
                this.zzO = zzbvVar;
                this.zzg.zzf(zzbvVar);
            }
            if (!this.zzi.zzg() || this.zzy == null) {
                return;
            }
            zzbr();
        }
    }

    public final boolean zzaE(zzvy zzvyVar) {
        if (zzbt(zzvyVar.zza)) {
            return false;
        }
        return !zzvyVar.zzf || zzadw.zza(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaI(zzvy zzvyVar) {
        return zzbA(zzvyVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaQ() {
        zzvy zzvyVarZzaN = zzaN();
        if (this.zzu != null && zzvyVarZzaN != null) {
            String str = zzvyVarZzaN.zza;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.zzaQ();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaR() {
        boolean z;
        if (!super.zzaR()) {
            return false;
        }
        zzv zzvVarZzaL = zzaL();
        long jZzP = zzP();
        if (jZzP != C.TIME_UNSET) {
            if (zzaS() + 1 + jZzP > Long.MAX_VALUE - (zzbi() + jZzP)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return this.zzI == null || this.zzK || (zzvVarZzaL != null && zzvVarZzaL.zzr > 0) || z || zzbg() != C.TIME_UNSET;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaT() {
        super.zzaT();
        this.zzo.clear();
        this.zzH = 0;
        this.zzU = 0;
        this.zzK = false;
        zzacz zzaczVar = this.zzl;
        if (zzaczVar != null) {
            zzaczVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzvw zzaV(Throwable th, @Nullable zzvy zzvyVar) {
        return new zzadn(th, zzvyVar, this.zzy);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaW(zzv zzvVar) throws zzjr {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null || zzafkVar.zze()) {
            return true;
        }
        try {
            zzafkVar.zzd(zzvVar);
            return true;
        } catch (zzafj e) {
            throw zzQ(e, zzvVar, false, 7000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaX(zzjc zzjcVar) throws zzjr {
        zzacz zzaczVar;
        zzi zziVar;
        zzvy zzvyVarZzaN = zzaN();
        zzvyVarZzaN.getClass();
        String str = zzvyVarZzaN.zzb;
        ByteBuffer byteBuffer = zzjcVar.zzc;
        if (byteBuffer != null) {
            boolean zEquals = str.equals(MimeTypes.VIDEO_AV1);
            if (!byteBuffer.isReadOnly()) {
                zzv zzvVarZzaL = zzaL();
                boolean z = (zzvVarZzaL == null || (zziVar = zzvVarZzaL.zzG) == null || zziVar.zzf <= 8) ? false : true;
                boolean zEquals2 = str.equals("video/hevc");
                if (this.zzt) {
                    if (zEquals) {
                        zzacy.zza(byteBuffer);
                        zzaczVar = this.zzl;
                        if (zzaczVar != null) {
                            zzaczVar.zzb(byteBuffer);
                        }
                    } else if (zEquals2) {
                        zzadm.zzb(byteBuffer);
                    }
                } else if (z && this.zzr) {
                    if (zEquals) {
                        zzacy.zzb(byteBuffer);
                        zzaczVar = this.zzl;
                        if (zzaczVar != null) {
                            zzaczVar.zzb(byteBuffer);
                        }
                    } else if (zEquals2) {
                        zzadm.zza(byteBuffer);
                    }
                } else if (zEquals) {
                    zzaczVar = this.zzl;
                    if (zzaczVar != null) {
                        zzaczVar.zzb(byteBuffer);
                    }
                }
            } else if (zEquals) {
                zzaczVar = this.zzl;
                if (zzaczVar != null && zzjcVar.zzc()) {
                    zzaczVar.zzb(byteBuffer);
                }
            }
        }
        this.zzU = 0;
        int iZzaY = zzaY(zzjcVar);
        if (Build.VERSION.SDK_INT < 34 || (iZzaY & 32) == 0) {
            this.zzH++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final int zzaY(zzjc zzjcVar) {
        return (Build.VERSION.SDK_INT < 34 || this.zzI == null || !zzby(zzjcVar) || zzbx(zzjcVar)) ? 0 : 32;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzaZ(zzjc zzjcVar) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (zzbx(zzjcVar)) {
            return false;
        }
        boolean zZzby = zzby(zzjcVar);
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            long jZzb = zzaelVar.zzb(zzjcVar.zzd);
            if (jZzb == C.TIME_UNSET || jZzb >= this.zzm) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((!zZzby && !z) || zzjcVar.zze()) {
            return false;
        }
        if (!zzjcVar.zzf()) {
            zzacz zzaczVar = this.zzl;
            if (zzaczVar != null) {
                zzvy zzvyVarZzaN = zzaN();
                zzvyVarZzaN.getClass();
                if (zzvyVarZzaN.zzb.equals(MimeTypes.VIDEO_AV1) && (byteBuffer = zzjcVar.zzc) != null) {
                    boolean z3 = zZzby || this.zzU <= 0;
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer.flip();
                    int iZza = zzaczVar.zza(byteBufferAsReadOnlyBuffer, z3);
                    if (iZza == 0) {
                        zzjcVar.zza();
                    } else if (iZza != byteBufferAsReadOnlyBuffer.limit()) {
                        zzads zzadsVar = this.zzp;
                        zzadsVar.getClass();
                        if (zzadsVar.zzc + iZza < byteBufferAsReadOnlyBuffer.capacity() && !zzjcVar.zzl()) {
                            ByteBuffer byteBuffer2 = zzjcVar.zzc;
                            byteBuffer2.getClass();
                            byteBuffer2.position(iZza);
                        }
                    }
                }
            }
            if (z2) {
                if (!zZzby) {
                    this.zzU++;
                }
                this.zzo.add(Long.valueOf(zzjcVar.zzd));
            }
            return z2;
        }
        zzjcVar.zza();
        z2 = true;
        if (z2) {
            if (!zZzby) {
                this.zzU++;
            }
            this.zzo.add(Long.valueOf(zzjcVar.zzd));
        }
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final void zzaa(long j, long j2) throws Throwable {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            try {
                zzafkVar.zzv(j, j2);
            } catch (zzafj e) {
                throw zzQ(e, e.zza, false, 7001);
            }
        }
        super.zzaa(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzab() {
        boolean zZzbc = zzbc();
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            return zzafkVar.zzh(zZzbc);
        }
        if (zZzbc && zzaK() == null) {
            return true;
        }
        return this.zzi.zzj(zZzbc);
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzni
    public final boolean zzac() {
        if (!super.zzac()) {
            return false;
        }
        zzafk zzafkVar = this.zzu;
        return zzafkVar == null || zzafkVar.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final int zzaf(zzwh zzwhVar, zzv zzvVar) throws zzwj {
        boolean z;
        String str = zzvVar.zzp;
        if (!zzas.zzb(str)) {
            return 128;
        }
        Context context = this.zze;
        int i2 = 0;
        boolean z2 = zzvVar.zzt != null;
        List listZzbv = zzbv(context, zzwhVar, zzvVar, z2, false);
        if (z2 && listZzbv.isEmpty()) {
            listZzbv = zzbv(context, zzwhVar, zzvVar, false, false);
        }
        if (listZzbv.isEmpty()) {
            return 129;
        }
        if (!zzwf.zzbl(zzvVar)) {
            return 130;
        }
        zzvy zzvyVar = (zzvy) listZzbv.get(0);
        boolean zZzc = zzvyVar.zzc(context, zzvVar);
        if (!zZzc) {
            int i3 = 1;
            while (true) {
                if (i3 >= listZzbv.size()) {
                    z = true;
                    break;
                }
                zzvy zzvyVar2 = (zzvy) listZzbv.get(i3);
                if (zzvyVar2.zzc(context, zzvVar)) {
                    zZzc = true;
                    z = false;
                    zzvyVar = zzvyVar2;
                    break;
                }
                i3++;
            }
        } else {
            z = true;
            break;
        }
        int i4 = true != zZzc ? 3 : 4;
        int i5 = true != zzvyVar.zze(zzvVar) ? 8 : 16;
        int i6 = true != zzvyVar.zzg ? 0 : 64;
        int i7 = true != z ? 0 : 128;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzadq.zza(context)) {
            i7 = 256;
        }
        if (zZzc) {
            List listZzbv2 = zzbv(context, zzwhVar, zzvVar, z2, true);
            if (!listZzbv2.isEmpty()) {
                zzvy zzvyVar3 = (zzvy) zzwp.zze(context, listZzbv2, zzvVar).get(0);
                if (zzvyVar3.zzc(context, zzvVar) && zzvyVar3.zze(zzvVar)) {
                    i2 = 32;
                }
            }
        }
        return i4 | i5 | i2 | i6 | i7;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final List zzag(zzwh zzwhVar, zzv zzvVar, boolean z) throws zzwj {
        Context context = this.zze;
        return zzwp.zze(context, zzbv(context, zzwhVar, zzvVar, false, false), zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzvr zzai(zzvy zzvyVar, zzv zzvVar, @Nullable MediaCrypto mediaCrypto, float f) {
        zzads zzadsVar;
        Point pointZzi;
        int i2;
        zzv[] zzvVarArr;
        byte b;
        boolean z;
        Pair pairZze;
        int iZzay;
        zzv[] zzvVarArrZzJ = zzJ();
        int length = zzvVarArrZzJ.length;
        int iZzbo = zzbo(zzvyVar, zzvVar);
        int i3 = zzvVar.zzx;
        int i4 = zzvVar.zzw;
        if (length == 1) {
            if (iZzbo != -1 && (iZzay = zzay(zzvyVar, zzvVar)) != -1) {
                iZzbo = Math.min((int) (iZzbo * 1.5f), iZzay);
            }
            zzadsVar = new zzads(i4, i3, iZzbo);
        } else {
            int iMax = i3;
            int iMax2 = i4;
            int i5 = 0;
            boolean z2 = false;
            while (i5 < length) {
                zzv zzvVarZzQ = zzvVarArrZzJ[i5];
                zzi zziVar = zzvVar.zzG;
                if (zziVar != null && zzvVarZzQ.zzG == null) {
                    zzt zztVarZza = zzvVarZzQ.zza();
                    zztVarZza.zzF(zziVar);
                    zzvVarZzQ = zztVarZza.zzQ();
                }
                if (zzvyVar.zzf(zzvVar, zzvVarZzQ).zzd != 0) {
                    int i6 = zzvVarZzQ.zzw;
                    b = -1;
                    if (i6 != -1) {
                        zzvVarArr = zzvVarArrZzJ;
                        if (zzvVarZzQ.zzx != -1) {
                            z = false;
                        }
                        z2 |= z;
                        iMax2 = Math.max(iMax2, i6);
                        iMax = Math.max(iMax, zzvVarZzQ.zzx);
                        iZzbo = Math.max(iZzbo, zzbo(zzvyVar, zzvVarZzQ));
                    } else {
                        zzvVarArr = zzvVarArrZzJ;
                    }
                    z = true;
                    z2 |= z;
                    iMax2 = Math.max(iMax2, i6);
                    iMax = Math.max(iMax, zzvVarZzQ.zzx);
                    iZzbo = Math.max(iZzbo, zzbo(zzvyVar, zzvVarZzQ));
                } else {
                    zzvVarArr = zzvVarArrZzJ;
                    b = -1;
                }
                i5++;
                zzvVarArrZzJ = zzvVarArr;
            }
            if (z2) {
                zzeh.zzc("MediaCodecVideoRenderer", k5c.g(iMax2, iMax, "Resolutions unknown. Codec max resolution: ", "x", new StringBuilder(String.valueOf(iMax2).length() + 44 + String.valueOf(iMax).length())));
                boolean z3 = i3 > i4;
                int i7 = z3 ? i3 : i4;
                int i8 = true != z3 ? i3 : i4;
                int[] iArr = zzb;
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        float f2 = i8;
                        float f3 = i7;
                        int i10 = iArr[i9];
                        int i11 = i9;
                        float f4 = i10;
                        if (i10 > i7 && (i2 = (int) (f4 * (f2 / f3))) > i8) {
                            int i12 = i7;
                            int i13 = true != z3 ? i10 : i2;
                            if (true != z3) {
                                i10 = i2;
                            }
                            pointZzi = zzvyVar.zzi(i13, i10);
                            float f5 = zzvVar.zzA;
                            if (pointZzi != null) {
                                if (zzvyVar.zzg(pointZzi.x, pointZzi.y, f5)) {
                                    break;
                                }
                            }
                            i9 = i11 + 1;
                            i7 = i12;
                            i8 = i8;
                            z3 = z3;
                        }
                    }
                    pointZzi = null;
                    break;
                }
                if (pointZzi != null) {
                    iMax2 = Math.max(iMax2, pointZzi.x);
                    iMax = Math.max(iMax, pointZzi.y);
                    zzt zztVarZza2 = zzvVar.zza();
                    zztVarZza2.zzv(iMax2);
                    zztVarZza2.zzw(iMax);
                    iZzbo = Math.max(iZzbo, zzay(zzvyVar, zztVarZza2.zzQ()));
                    zzeh.zzc("MediaCodecVideoRenderer", k5c.g(iMax2, iMax, "Codec max resolution adjusted to: ", "x", new StringBuilder(v10.a(iMax2, 35) + String.valueOf(iMax).length())));
                }
            }
            zzadsVar = new zzads(iMax2, iMax, iZzbo);
        }
        String str = zzvyVar.zzc;
        this.zzp = zzadsVar;
        boolean z4 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(TJAdUnitConstants.String.WIDTH, i4);
        mediaFormat.setInteger(TJAdUnitConstants.String.HEIGHT, i3);
        zzek.zza(mediaFormat, zzvVar.zzs);
        float f6 = zzvVar.zzA;
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        zzek.zzb(mediaFormat, "rotation-degrees", zzvVar.zzB);
        zzi zziVar2 = zzvVar.zzG;
        if (zziVar2 != null) {
            zzek.zzb(mediaFormat, "color-transfer", zziVar2.zzd);
            zzek.zzb(mediaFormat, "color-standard", zziVar2.zzb);
            zzek.zzb(mediaFormat, "color-range", zziVar2.zzc);
            byte[] bArr = zziVar2.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzvVar.zzp) && (pairZze = zzdr.zze(zzvVar)) != null) {
            zzek.zzb(mediaFormat, "profile", ((Integer) pairZze.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzadsVar.zza);
        mediaFormat.setInteger("max-height", zzadsVar.zzb);
        zzek.zzb(mediaFormat, "max-input-size", zzadsVar.zzc);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzP));
        }
        zzbk(mediaFormat);
        Surface surfaceZzbB = zzbB(zzvyVar);
        if (this.zzu != null && !zzfq.zzV(this.zze)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return zzvr.zzb(zzvyVar, mediaFormat, zzvVar, surfaceZzbB, null);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final zzjj zzaj(zzvy zzvyVar, zzv zzvVar, zzv zzvVar2, boolean z) {
        int i2;
        int i3;
        int i4;
        zzjj zzjjVarZzf = zzvyVar.zzf(zzvVar, zzvVar2);
        int i5 = zzjjVarZzf.zze;
        zzads zzadsVar = this.zzp;
        zzadsVar.getClass();
        if (zzvVar2.zzw > zzadsVar.zza || zzvVar2.zzx > zzadsVar.zzb) {
            i5 |= 256;
        }
        if (zzbo(zzvyVar, zzvVar2) > zzadsVar.zzc) {
            i5 |= 64;
        }
        if (this.zzD != Integer.MIN_VALUE && (i4 = Build.VERSION.SDK_INT) < 31 && (i4 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f = zzvVar.zzA;
            if (f != -1.0f) {
                float f2 = zzvVar2.zzA;
                if (f2 != -1.0f && (!zzvyVar.zzf || !z)) {
                    float fMax = Math.max(f2, f) / Math.min(f2, f);
                    if (Math.abs(fMax - Math.round(fMax)) > 0.01f) {
                        i5 |= 65536;
                    }
                }
            }
        }
        String str = zzvyVar.zza;
        if (i5 != 0) {
            i3 = 0;
            i2 = i5;
        } else {
            i2 = 0;
            i3 = zzjjVarZzf.zzd;
        }
        return new zzjj(str, zzvVar, zzvVar2, i3, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final float zzal(float f, zzv zzvVar, zzv[] zzvVarArr) {
        zzvy zzvyVarZzaN;
        float fZzc = -1.0f;
        for (zzv zzvVar2 : zzvVarArr) {
            float f2 = zzvVar2.zzA;
            if (f2 != -1.0f) {
                fZzc = Math.max(fZzc, f2);
            }
        }
        if (fZzc == -1.0f && zzaK() != null) {
            zzadl zzadlVar = this.zzk;
            if (zzadlVar.zzc() != C.TIME_UNSET) {
                fZzc = 1.0E9f / zzadlVar.zzc();
            }
        }
        float f3 = fZzc == -1.0f ? -1.0f : fZzc * f;
        if (this.zzI == null || (zzvyVarZzaN = zzaN()) == null) {
            return f3;
        }
        float fZzh = zzvyVarZzaN.zzh(zzvVar.zzw, zzvVar.zzx);
        return f3 != -1.0f ? Math.max(f3, fZzh) : fZzh;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzam(String str, zzvr zzvrVar, long j, long j2) {
        boolean z;
        this.zzg.zzb(str, j, j2);
        this.zzq = zzbt(str);
        zzvy zzvyVarZzaN = zzaN();
        zzvyVarZzaN.getClass();
        boolean z2 = true;
        if (Build.VERSION.SDK_INT >= 29 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9.equals(zzvyVarZzaN.zzb)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzb = zzvyVarZzaN.zzb();
            int length = codecProfileLevelArrZzb.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                } else {
                    if (codecProfileLevelArrZzb[i2].profile == 16384) {
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
        } else {
            z = false;
            break;
        }
        this.zzs = z;
        if (Build.VERSION.SDK_INT < 37) {
            zzvy zzvyVarZzaN2 = zzaN();
            zzvyVarZzaN2.getClass();
            if (!zzvyVarZzaN2.zzb.equals(MimeTypes.VIDEO_AV1)) {
                zzvy zzvyVarZzaN3 = zzaN();
                zzvyVarZzaN3.getClass();
                if (!zzvyVarZzaN3.zzb.equals("video/hevc")) {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        this.zzr = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzan(String str) {
        this.zzg.zzh(str);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzao(Exception exc) {
        zzeh.zzf("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    @Nullable
    public final zzjj zzap(zzme zzmeVar) throws zzjr {
        zzjj zzjjVarZzap = super.zzap(zzmeVar);
        this.zzt = false;
        zzv zzvVar = zzmeVar.zzb;
        zzvVar.getClass();
        this.zzg.zzc(zzvVar, zzjjVarZzap);
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
        return zzjjVarZzap;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzaq(zzv zzvVar, @Nullable MediaFormat mediaFormat) {
        zzvu zzvuVarZzaK = zzaK();
        if (zzvuVarZzaK != null) {
            zzvuVarZzaK.zzq(this.zzC);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(TJAdUnitConstants.String.WIDTH);
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(TJAdUnitConstants.String.HEIGHT);
        float f = zzvVar.zzD;
        int i2 = zzvVar.zzB;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer2;
            integer2 = integer;
            integer = i3;
        }
        this.zzN = new zzbv(integer, integer2, f);
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null || !this.zzT) {
            this.zzk.zza(zzvVar.zzA);
        } else {
            if (integer <= 0 || integer2 <= 0) {
                return;
            }
            zzt zztVarZza = zzvVar.zza();
            zztVarZza.zzv(integer);
            zztVarZza.zzw(integer2);
            zztVarZza.zzC(f);
            zzv zzvVarZzQ = zztVarZza.zzQ();
            int i4 = this.zzw;
            List listZzi = this.zzx;
            if (listZzi == null) {
                listZzi = zzgzb.zzi();
            }
            zzafkVar.zzs(1, zzvVarZzQ, zzbj(), i4, listZzi);
            this.zzw = 2;
        }
        this.zzT = false;
    }

    @Override // com.google.android.gms.internal.ads.zzaej
    public final boolean zzar(long j, long j2, long j3, boolean z, boolean z2) throws zzjr {
        int iZzS;
        if (this.zzu != null && this.zzf) {
            j2 -= -this.zzS;
        }
        if (j >= -500000 || z || (iZzS = zzS(j2)) == 0) {
            return false;
        }
        this.zzJ = j2;
        zzaek zzaekVar = this.zzi;
        PriorityQueue priorityQueue = this.zzo;
        boolean zZzl = zzaekVar.zzl();
        Iterator it = priorityQueue.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() < zzH() || zZzl) {
                i3++;
            } else {
                i2++;
            }
        }
        priorityQueue.clear();
        zzji zzjiVar = ((zzwf) this).zza;
        if (z2) {
            int i4 = zzjiVar.zzd + iZzS;
            zzjiVar.zzf += this.zzH;
            zzjiVar.zzd = i4 + i2 + i3;
        } else {
            zzjiVar.zzj++;
            zzaB(iZzS + i2, this.zzH);
            ((zzwf) this).zza.zzd += i3;
        }
        zzaP();
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzg(false);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzas() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzi();
            long jZzbj = this.zzS;
            if (jZzbj == C.TIME_UNSET) {
                jZzbj = zzbj();
                this.zzS = jZzbj;
            }
            this.zzu.zzo(-jZzbj);
        } else {
            this.zzi.zzb(2);
        }
        this.zzT = true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0107  */
    @Override // com.google.android.gms.internal.ads.zzwf
    public final boolean zzat(long j, long j2, @Nullable zzvu zzvuVar, @Nullable ByteBuffer byteBuffer, int i2, int i3, int i4, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjr {
        zzvuVar.getClass();
        long jZzbi = j3 - zzbi();
        zzaek zzaekVar = this.zzi;
        boolean zZzl = zzaekVar.zzl();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.zzo;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            this.zzk.zzb(1000 * l.longValue());
            if (l.longValue() < zzH() || zZzl) {
                i6++;
            } else {
                i5++;
            }
        }
        zzaB(i5, 0);
        ((zzwf) this).zza.zzd += i6;
        zzadl zzadlVar = this.zzk;
        zzadlVar.zzb(j3 * 1000);
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            if (!z || z2) {
                return zzafkVar.zzu(j3, new zzadp(this, zzvuVar, i2, jZzbi));
            }
            zzaz(zzvuVar, i2, jZzbi);
            return true;
        }
        long jZzbj = zzbj();
        long jZzc = zzadlVar.zzc();
        long jZzd = zzadlVar.zzd();
        zzaei zzaeiVar = this.zzj;
        int iZzm = zzaekVar.zzm(j3, j, j2, jZzbj, z, z2, jZzc, jZzd, zzaeiVar);
        zzael zzaelVar = this.zzn;
        if (zzaelVar == null) {
            if (iZzm != 0) {
                long jZzc2 = zzM().zzc();
                zzbz(jZzbi, jZzc2, zzvVar);
                zzaD(zzvuVar, i2, jZzbi, jZzc2);
                zzaC(zzaeiVar.zza());
                return true;
            }
            if (iZzm != 1) {
                long jZzb = zzaeiVar.zzb();
                long jZza = zzaeiVar.zza();
                zzbz(jZzbi, jZzb, zzvVar);
                zzaD(zzvuVar, i2, jZzbi, jZzb);
                zzaC(jZza);
                return true;
            }
            if (iZzm != 2) {
                zzaA(zzvuVar, i2, jZzbi);
                zzaC(zzaeiVar.zza());
                return true;
            }
            if (iZzm == 3) {
                zzaz(zzvuVar, i2, jZzbi);
                zzaC(zzaeiVar.zza());
                return true;
            }
        } else if (iZzm != 5 && iZzm != 4) {
            zzaelVar.zza(j3, zzaeiVar.zza());
            if (iZzm != 0) {
                long jZzc3 = zzM().zzc();
                zzbz(jZzbi, jZzc3, zzvVar);
                zzaD(zzvuVar, i2, jZzbi, jZzc3);
                zzaC(zzaeiVar.zza());
                return true;
            }
            if (iZzm != 1) {
                long jZzb2 = zzaeiVar.zzb();
                long jZza2 = zzaeiVar.zza();
                zzbz(jZzbi, jZzb2, zzvVar);
                zzaD(zzvuVar, i2, jZzbi, jZzb2);
                zzaC(jZza2);
                return true;
            }
            if (iZzm != 2) {
                zzaA(zzvuVar, i2, jZzbi);
                zzaC(zzaeiVar.zza());
                return true;
            }
            if (iZzm == 3) {
                zzaz(zzvuVar, i2, jZzbi);
                zzaC(zzaeiVar.zza());
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzau(zzjg zzjgVar) {
        this.zzg.zzk(zzjgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzav() {
        zzafk zzafkVar = this.zzu;
        if (zzafkVar != null) {
            zzafkVar.zzi();
        } else if (zzbg() != C.TIME_UNSET) {
            zzbg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    @TargetApi(29)
    public final void zzax(zzjc zzjcVar) throws zzjr {
        ByteBuffer byteBuffer = zzjcVar.zze;
        if (byteBuffer != null && byteBuffer.remaining() >= 7) {
            byte b = byteBuffer.get();
            short s = byteBuffer.getShort();
            short s2 = byteBuffer.getShort();
            byte b2 = byteBuffer.get();
            byte b3 = byteBuffer.get();
            byteBuffer.position(0);
            if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
                if (this.zzs) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    zzvu zzvuVarZzaK = zzaK();
                    zzvuVarZzaK.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    zzvuVarZzaK.zzp(bundle);
                    return;
                }
                return;
            }
            if (Build.VERSION.SDK_INT < 37 || !zzdr.zzk(byteBuffer)) {
                return;
            }
            byteBuffer.position(5);
            int iRemaining = byteBuffer.remaining();
            byte[] bArr2 = new byte[iRemaining];
            byteBuffer.get(bArr2);
            byteBuffer.position(0);
            boolean z = iRemaining > 0;
            this.zzt = z;
            if (z) {
                Bundle bundle2 = new Bundle();
                bundle2.putByteArray("hdr-st2094-50-info", bArr2);
                zzvu zzvuVarZzaK2 = zzaK();
                zzvuVarZzaK2.getClass();
                zzvuVarZzaK2.zzp(bundle2);
            }
        }
    }

    public final void zzaz(zzvu zzvuVar, int i2, long j) {
        Trace.beginSection("skipVideoBuffer");
        zzvuVar.zzc(i2, false);
        Trace.endSection();
        ((zzwf) this).zza.zzf++;
    }

    @Override // com.google.android.gms.internal.ads.zzwf
    public final void zzbb(long j) {
        super.zzbb(j);
        this.zzH--;
    }

    public final /* synthetic */ void zzbq(float f) {
        this.zzi.zzf(f);
        zzbf();
    }

    public final /* synthetic */ Surface zzbs() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje, com.google.android.gms.internal.ads.zznd
    public final void zzx(int i2, @Nullable Object obj) throws zzjr {
        if (i2 == 1) {
            zzbw(obj);
            return;
        }
        if (i2 == 7) {
            obj.getClass();
            zzaeh zzaehVar = (zzaeh) obj;
            this.zzR = zzaehVar;
            zzafk zzafkVar = this.zzu;
            if (zzafkVar != null) {
                zzafkVar.zzl(zzaehVar);
                return;
            }
            return;
        }
        if (i2 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.zzQ != iIntValue) {
                this.zzQ = iIntValue;
                return;
            }
            return;
        }
        if (i2 == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.zzC = iIntValue2;
            zzvu zzvuVarZzaK = zzaK();
            if (zzvuVarZzaK != null) {
                zzvuVarZzaK.zzq(iIntValue2);
                return;
            }
            return;
        }
        if (i2 == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.zzD = iIntValue3;
            zzafk zzafkVar2 = this.zzu;
            if (zzafkVar2 != null) {
                zzafkVar2.zzr(iIntValue3);
                return;
            } else {
                this.zzi.zzo(iIntValue3);
                return;
            }
        }
        if (i2 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbr.zza)) {
                zzafk zzafkVar3 = this.zzu;
                if (zzafkVar3 == null || !zzafkVar3.zze()) {
                    return;
                }
                zzafkVar3.zzf();
                return;
            }
            this.zzx = list;
            zzafk zzafkVar4 = this.zzu;
            if (zzafkVar4 != null) {
                zzafkVar4.zzn(list);
                return;
            }
            return;
        }
        if (i2 == 14) {
            obj.getClass();
            zzez zzezVar = (zzez) obj;
            if (zzezVar.zza() == 0 || zzezVar.zzb() == 0) {
                return;
            }
            this.zzA = zzezVar;
            zzafk zzafkVar5 = this.zzu;
            if (zzafkVar5 != null) {
                Surface surface = this.zzy;
                surface.getClass();
                zzafkVar5.zzp(surface, zzezVar);
                return;
            }
            return;
        }
        switch (i2) {
            case 16:
                obj.getClass();
                this.zzP = ((Integer) obj).intValue();
                zzvu zzvuVarZzaK2 = zzaK();
                if (zzvuVarZzaK2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.zzP));
                    zzvuVarZzaK2.zzp(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.zzy;
                zzbw(null);
                obj.getClass();
                ((zzadu) obj).zzx(1, surface2);
                break;
            case 18:
                boolean z = this.zzI != null;
                zznp zznpVar = (zznp) obj;
                this.zzI = zznpVar;
                if (z != (zznpVar != null)) {
                    zzbf();
                }
                break;
            default:
                super.zzx(i2, obj);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzy(boolean z, boolean z2) throws zzjr {
        super.zzy(z, z2);
        zzK();
        this.zzg.zza(((zzwf) this).zza);
        if (!this.zzv) {
            if (this.zzx != null && this.zzu == null) {
                zzady zzadyVar = new zzady(this.zze, this.zzi);
                zzadyVar.zza(true);
                zzadyVar.zzc(-this.zzm);
                zzadyVar.zzb(zzM());
                zzaeg zzaegVarZzd = zzadyVar.zzd();
                zzaegVarZzd.zza(1);
                this.zzu = zzaegVarZzd.zzb(0);
            }
            this.zzv = true;
        }
        int i2 = !z2 ? 1 : 0;
        zzafk zzafkVar = this.zzu;
        if (zzafkVar == null) {
            zzaek zzaekVar = this.zzi;
            zzaekVar.zzh(zzM());
            zzaekVar.zzb(i2);
            return;
        }
        zzafkVar.zzc(new zzado(this), zzhey.zza());
        zzaeh zzaehVar = this.zzR;
        if (zzaehVar != null) {
            this.zzu.zzl(zzaehVar);
        }
        if (this.zzy != null && !this.zzA.equals(zzez.zza)) {
            this.zzu.zzp(this.zzy, this.zzA);
        }
        this.zzu.zzr(this.zzD);
        this.zzu.zzm(zzbd());
        List list = this.zzx;
        if (list != null) {
            this.zzu.zzn(list);
        }
        this.zzw = i2;
        zzaF();
    }

    @Override // com.google.android.gms.internal.ads.zzwf, com.google.android.gms.internal.ads.zzje
    public final void zzz(zzv[] zzvVarArr, long j, long j2, zzxt zzxtVar) throws zzjr {
        super.zzz(zzvVarArr, j, j2, zzxtVar);
        zzael zzaelVar = this.zzn;
        if (zzaelVar != null) {
            zzaelVar.zzd();
        }
    }
}
