package com.google.android.gms.internal.ads;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.k5c;
import defpackage.v10;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzasi implements zzasj {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 130, 143, 157, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 190, 209, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzagr zzc;
    private final zzaia zzd;
    private final zzasn zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzey zzh;
    private final int zzi;
    private final zzv zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzasi(zzagr zzagrVar, zzaia zzaiaVar, zzasn zzasnVar) throws zzat {
        this.zzc = zzagrVar;
        this.zzd = zzaiaVar;
        this.zze = zzasnVar;
        int iMax = Math.max(1, zzasnVar.zzc / 10);
        this.zzi = iMax;
        zzey zzeyVar = new zzey(zzasnVar.zzf);
        zzeyVar.zzu();
        int iZzu = zzeyVar.zzu();
        this.zzf = iZzu;
        int i2 = zzasnVar.zzb;
        int i3 = zzasnVar.zzd;
        int iB = v10.b(i3 - (i2 * 4), 8, zzasnVar.zze * i2, 1);
        if (iZzu != iB) {
            throw zzat.zzb(k5c.g(iB, iZzu, "Expected frames per block: ", "; got: ", new StringBuilder(String.valueOf(iB).length() + 34 + String.valueOf(iZzu).length())), null);
        }
        String str = zzfq.zza;
        int i4 = ((iMax + iZzu) - 1) / iZzu;
        this.zzg = new byte[i3 * i4];
        this.zzh = new zzey((iZzu + iZzu) * i2 * i4);
        int i5 = ((zzasnVar.zzc * zzasnVar.zzd) * 8) / iZzu;
        zzt zztVar = new zzt();
        zztVar.zzo(MimeTypes.AUDIO_RAW);
        zztVar.zzi(i5);
        zztVar.zzj(i5);
        zztVar.zzp((iMax + iMax) * i2);
        zztVar.zzH(zzasnVar.zzb);
        zztVar.zzI(zzfx.zzb(zzasnVar.zzg));
        zztVar.zzJ(zzasnVar.zzc);
        zztVar.zzK(2);
        this.zzj = zztVar.zzQ();
    }

    private final void zzd(int i2) {
        long jZzw = this.zzl + zzfq.zzw(this.zzn, 1000000L, this.zze.zzc, RoundingMode.DOWN);
        int iZzf = zzf(i2);
        this.zzd.zze(jZzw, 1, iZzf, this.zzm - iZzf, null);
        this.zzn += (long) i2;
        this.zzm -= iZzf;
    }

    private final int zze(int i2) {
        int i3 = this.zze.zzb;
        return i2 / (i3 + i3);
    }

    private final int zzf(int i2) {
        return (i2 + i2) * this.zze.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zza(long j) {
        this.zzk = 0;
        this.zzl = j;
        this.zzm = 0;
        this.zzn = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zzb(int i2, long j) {
        zzasq zzasqVar = new zzasq(this.zze, this.zzf, i2, j);
        this.zzc.zzx(zzasqVar);
        zzaia zzaiaVar = this.zzd;
        zzaiaVar.zzD(this.zzj);
        zzaiaVar.zzU(zzasqVar.zza());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f A[LOOP:0: B:6:0x0024->B:12:0x003f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:4:0x0021). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.google.android.gms.internal.ads.zzasj
    public final boolean zzc(com.google.android.gms.internal.ads.zzagp r25, long r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzasi.zzc(com.google.android.gms.internal.ads.zzagp, long):boolean");
    }
}
