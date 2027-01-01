package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.do3;
import defpackage.k5c;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzala implements zzago {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final byte[] zze;
    private static final UUID zzf;
    private static final Map zzg;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private boolean zzE;
    private boolean zzF;

    @Nullable
    private zzaku zzG;

    @Nullable
    private zzakz zzH;
    private boolean zzI;
    private int zzJ;
    private long zzK;
    private final SparseArray zzL;
    private boolean zzM;
    private long zzN;
    private int zzO;
    private long zzP;
    private long zzQ;
    private int zzR;
    private boolean zzS;
    private long zzT;
    private long zzU;
    private long zzV;
    private boolean zzW;
    private long zzX;
    private boolean zzY;
    private long zzZ;
    private boolean zzaa;
    private int zzab;
    private long zzac;
    private long zzad;
    private int zzae;
    private int zzaf;
    private int[] zzag;
    private int zzah;
    private int zzai;
    private int zzaj;
    private int zzak;
    private boolean zzal;
    private long zzam;
    private int zzan;
    private int zzao;
    private int zzap;
    private boolean zzaq;
    private boolean zzar;
    private boolean zzas;
    private int zzat;
    private byte zzau;
    private boolean zzav;
    private zzagr zzaw;
    private final zzaks zzax;
    private final zzalc zzh;
    private final SparseArray zzi;
    private final LongSparseArray zzj;
    private final boolean zzk;
    private final boolean zzl;
    private final boolean zzm;
    private final zzaof zzn;
    private final zzey zzo;
    private final zzey zzp;
    private final zzey zzq;
    private final zzey zzr;
    private final zzey zzs;
    private final zzey zzt;
    private final zzey zzu;
    private final zzey zzv;
    private final zzey zzw;
    private final zzey zzx;
    private ByteBuffer zzy;
    private long zzz;

    static {
        String str = zzfq.zza;
        zzc = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzd = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zze = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zzf = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        k5c.z(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        k5c.z(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        zzg = Collections.unmodifiableMap(map);
    }

    public zzala(zzaks zzaksVar, int i2, zzaof zzaofVar) {
        this.zzA = -1L;
        this.zzB = C.TIME_UNSET;
        this.zzC = C.TIME_UNSET;
        this.zzD = C.TIME_UNSET;
        this.zzN = C.TIME_UNSET;
        this.zzO = -1;
        this.zzP = -1L;
        this.zzQ = -1L;
        this.zzR = -1;
        this.zzT = -1L;
        this.zzU = -1L;
        this.zzV = -1L;
        this.zzX = -1L;
        this.zzZ = C.TIME_UNSET;
        this.zzax = zzaksVar;
        zzaksVar.zza(new zzakv(this, null));
        this.zzn = zzaofVar;
        this.zzL = new SparseArray();
        this.zzk = 1 == ((i2 & 1) ^ 1);
        this.zzm = (i2 & 2) == 0;
        this.zzl = true;
        this.zzh = new zzalc();
        this.zzj = new LongSparseArray();
        this.zzi = new SparseArray();
        this.zzq = new zzey(4);
        this.zzr = new zzey(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzs = new zzey(4);
        this.zzo = new zzey(zzgv.zza);
        this.zzp = new zzey(4);
        this.zzt = new zzey();
        this.zzu = new zzey();
        this.zzv = new zzey(8);
        this.zzw = new zzey();
        this.zzx = new zzey();
        this.zzag = new int[1];
        this.zzF = true;
    }

    private final long zzA(long j) throws zzat {
        long j2 = this.zzB;
        if (j2 != C.TIME_UNSET) {
            return zzfq.zzw(j, j2, 1000L, RoundingMode.DOWN);
        }
        throw zzat.zzb("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static int[] zzB(@Nullable int[] iArr, int i2) {
        if (iArr == null) {
            return new int[i2];
        }
        int length = iArr.length;
        return length >= i2 ? iArr : new int[Math.max(length + length, i2)];
    }

    private final void zzC() {
        if (!this.zzF) {
            return;
        }
        if (this.zzV != -1 && !this.zzY) {
            return;
        }
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i2 >= sparseArray.size()) {
                zzagr zzagrVar = this.zzaw;
                zzagrVar.getClass();
                zzagrVar.zzw();
                this.zzF = false;
                return;
            }
            if (((zzakz) sparseArray.valueAt(i2)).zzW) {
                return;
            } else {
                i2++;
            }
        }
    }

    private final void zzD(zzakz zzakzVar) {
        zzakzVar.zzc(this.zzj);
        zzakzVar.zzb(this.zzL, this.zzD, this.zzA, this.zzz);
    }

    private final void zzq(int i2) throws zzat {
        if (this.zzG != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 35);
        sb.append("Element ");
        sb.append(i2);
        sb.append(" must be in an EditionEntry");
        throw zzat.zzb(sb.toString(), null);
    }

    private final void zzr(int i2) throws zzat {
        if (this.zzH != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 32);
        sb.append("Element ");
        sb.append(i2);
        sb.append(" must be in a TrackEntry");
        throw zzat.zzb(sb.toString(), null);
    }

    private final void zzs(int i2) throws zzat {
        if (this.zzM) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 26);
        sb.append("Element ");
        sb.append(i2);
        sb.append(" must be in a Cues");
        throw zzat.zzb(sb.toString(), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[LOOP:0: B:36:0x00ad->B:41:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0092, code lost:
    
        if (r2.equals("S_TEXT/SSA") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        if (r2.equals("S_TEXT/ASS") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009b, code lost:
    
        r2 = zzy(r11, "%01d:%02d:%02d:%02d", 10000);
        r3 = 21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzt(com.google.android.gms.internal.ads.zzakz r18, long r19, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzala.zzt(com.google.android.gms.internal.ads.zzakz, long, int, int, int):void");
    }

    private final void zzu(zzagp zzagpVar, int i2) throws IOException {
        zzey zzeyVar = this.zzq;
        if (zzeyVar.zze() >= i2) {
            return;
        }
        if (zzeyVar.zzj() < i2) {
            int iZzj = zzeyVar.zzj();
            zzeyVar.zzc(Math.max(iZzj + iZzj, i2));
        }
        zzagpVar.zzc(zzeyVar.zzi(), zzeyVar.zze(), i2 - zzeyVar.zze());
        zzeyVar.zzf(i2);
    }

    private final int zzv(zzagp zzagpVar, zzakz zzakzVar, int i2, boolean z) throws IOException {
        int i3;
        String str = zzakzVar.zzc;
        if ("S_TEXT/UTF8".equals(str)) {
            zzx(zzagpVar, zzb, i2);
            int i4 = this.zzao;
            zzw();
            return i4;
        }
        if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            zzx(zzagpVar, zzd, i2);
            int i5 = this.zzao;
            zzw();
            return i5;
        }
        if ("S_TEXT/WEBVTT".equals(str)) {
            zzx(zzagpVar, zze, i2);
            int i6 = this.zzao;
            zzw();
            return i6;
        }
        if (zzakzVar.zzW) {
            zzv zzvVar = zzakzVar.zzaa;
            zzvVar.getClass();
            zzv zzvVarZzi = zzagn.zzi(zzagpVar, i2, zzvVar);
            zzakzVar.zzaa = zzvVarZzi;
            zzakzVar.zzZ.zzD(zzvVarZzi);
            zzakzVar.zzW = false;
            zzC();
        }
        zzaia zzaiaVar = zzakzVar.zzZ;
        if (!this.zzaq) {
            if (zzakzVar.zzi) {
                this.zzaj &= -1073741825;
                if (!this.zzar) {
                    zzey zzeyVar = this.zzq;
                    zzagpVar.zzc(zzeyVar.zzi(), 0, 1);
                    this.zzan++;
                    if ((zzeyVar.zzi()[0] & 128) == 128) {
                        throw zzat.zzb("Extension bit is set in signal byte", null);
                    }
                    this.zzau = zzeyVar.zzi()[0];
                    this.zzar = true;
                }
                byte b = this.zzau;
                if ((b & 1) == 1) {
                    int i7 = b & 2;
                    this.zzaj |= 1073741824;
                    if (!this.zzav) {
                        zzey zzeyVar2 = this.zzv;
                        zzagpVar.zzc(zzeyVar2.zzi(), 0, 8);
                        this.zzan += 8;
                        this.zzav = true;
                        zzey zzeyVar3 = this.zzq;
                        zzeyVar3.zzi()[0] = (byte) ((i7 != 2 ? 0 : 128) | 8);
                        zzeyVar3.zzh(0);
                        zzaiaVar.zzd(zzeyVar3, 1, 1);
                        this.zzao++;
                        zzeyVar2.zzh(0);
                        zzaiaVar.zzd(zzeyVar2, 8, 1);
                        this.zzao += 8;
                    }
                    if (i7 == 2) {
                        if (!this.zzas) {
                            zzey zzeyVar4 = this.zzq;
                            zzagpVar.zzc(zzeyVar4.zzi(), 0, 1);
                            this.zzan++;
                            zzeyVar4.zzh(0);
                            this.zzat = zzeyVar4.zzs();
                            this.zzas = true;
                        }
                        int i8 = this.zzat * 4;
                        zzey zzeyVar5 = this.zzq;
                        zzeyVar5.zza(i8);
                        zzagpVar.zzc(zzeyVar5.zzi(), 0, i8);
                        this.zzan += i8;
                        int i9 = (this.zzat >> 1) + 1;
                        int i10 = (i9 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzy;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.zzy = ByteBuffer.allocate(i10);
                        }
                        this.zzy.position(0);
                        this.zzy.putShort((short) i9);
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            i3 = this.zzat;
                            if (i11 >= i3) {
                                break;
                            }
                            int iZzH = zzeyVar5.zzH();
                            int i13 = iZzH - i12;
                            int i14 = i11 % 2;
                            ByteBuffer byteBuffer2 = this.zzy;
                            if (i14 == 0) {
                                byteBuffer2.putShort((short) i13);
                            } else {
                                byteBuffer2.putInt(i13);
                            }
                            i11++;
                            i12 = iZzH;
                        }
                        int i15 = (i2 - this.zzan) - i12;
                        int i16 = i3 & 1;
                        ByteBuffer byteBuffer3 = this.zzy;
                        if (i16 == 1) {
                            byteBuffer3.putInt(i15);
                        } else {
                            byteBuffer3.putShort((short) i15);
                            this.zzy.putInt(0);
                        }
                        zzey zzeyVar6 = this.zzw;
                        zzeyVar6.zzb(this.zzy.array(), i10);
                        zzaiaVar.zzd(zzeyVar6, i10, 1);
                        this.zzao += i10;
                    }
                }
            } else {
                byte[] bArr = zzakzVar.zzj;
                if (bArr != null) {
                    this.zzt.zzb(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(zzakzVar.zzc) ? zzakzVar.zzh > 0 : z) {
                this.zzaj |= 268435456;
                this.zzx.zza(0);
                int iZze = (this.zzt.zze() + i2) - this.zzan;
                zzey zzeyVar7 = this.zzq;
                zzeyVar7.zza(4);
                zzeyVar7.zzi()[0] = (byte) ((iZze >> 24) & 255);
                zzeyVar7.zzi()[1] = (byte) ((iZze >> 16) & 255);
                zzeyVar7.zzi()[2] = (byte) ((iZze >> 8) & 255);
                zzeyVar7.zzi()[3] = (byte) (iZze & 255);
                zzaiaVar.zzd(zzeyVar7, 4, 2);
                this.zzao += 4;
            }
            this.zzaq = true;
        }
        zzey zzeyVar8 = this.zzt;
        int iZze2 = zzeyVar8.zze() + i2;
        String str2 = zzakzVar.zzc;
        if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
            if (zzakzVar.zzV != null) {
                zzgvz.zzh(zzeyVar8.zze() == 0);
                zzakzVar.zzV.zzb(zzagpVar);
            }
            while (true) {
                int i17 = this.zzan;
                if (i17 >= iZze2) {
                    break;
                }
                int iZzz = zzz(zzagpVar, zzaiaVar, iZze2 - i17);
                this.zzan += iZzz;
                this.zzao += iZzz;
            }
        } else {
            zzey zzeyVar9 = this.zzp;
            byte[] bArrZzi = zzeyVar9.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[2] = 0;
            int i18 = zzakzVar.zzab;
            int i19 = 4 - i18;
            while (this.zzan < iZze2) {
                int i20 = this.zzap;
                if (i20 == 0) {
                    int iMin = Math.min(i18, zzeyVar8.zzd());
                    zzagpVar.zzc(bArrZzi, i19 + iMin, i18 - iMin);
                    if (iMin > 0) {
                        zzeyVar8.zzm(bArrZzi, i19, iMin);
                    }
                    this.zzan += i18;
                    zzeyVar9.zzh(0);
                    this.zzap = zzeyVar9.zzH();
                    zzey zzeyVar10 = this.zzo;
                    zzeyVar10.zzh(0);
                    zzaiaVar.zzc(zzeyVar10, 4);
                    this.zzao += 4;
                } else {
                    int iZzz2 = zzz(zzagpVar, zzaiaVar, i20);
                    this.zzan += iZzz2;
                    this.zzao += iZzz2;
                    this.zzap -= iZzz2;
                }
            }
        }
        if ("A_VORBIS".equals(zzakzVar.zzc)) {
            zzey zzeyVar11 = this.zzr;
            zzeyVar11.zzh(0);
            zzaiaVar.zzc(zzeyVar11, 4);
            this.zzao += 4;
        }
        int i21 = this.zzao;
        zzw();
        return i21;
    }

    private final void zzw() {
        this.zzan = 0;
        this.zzao = 0;
        this.zzap = 0;
        this.zzaq = false;
        this.zzar = false;
        this.zzas = false;
        this.zzat = 0;
        this.zzau = (byte) 0;
        this.zzav = false;
        this.zzt.zza(0);
    }

    private final void zzx(zzagp zzagpVar, byte[] bArr, int i2) throws IOException {
        int length = bArr.length;
        int i3 = length + i2;
        zzey zzeyVar = this.zzu;
        if (zzeyVar.zzj() < i3) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i3 + i2);
            zzeyVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, zzeyVar.zzi(), 0, length);
        }
        zzagpVar.zzc(zzeyVar.zzi(), length, i2);
        zzeyVar.zzh(0);
        zzeyVar.zzf(i3);
    }

    private static byte[] zzy(long j, String str, long j2) {
        zzgvz.zza(j != C.TIME_UNSET);
        Locale locale = Locale.US;
        int i2 = (int) (j / 3600000000L);
        Integer numValueOf = Integer.valueOf(i2);
        long j3 = j - (((long) i2) * 3600000000L);
        int i3 = (int) (j3 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i3);
        long j4 = j3 - (((long) i3) * 60000000);
        int i4 = (int) (j4 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i4), Integer.valueOf((int) ((j4 - (((long) i4) * 1000000)) / j2)));
        String str3 = zzfq.zza;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    private final int zzz(zzagp zzagpVar, zzaia zzaiaVar, int i2) throws IOException {
        zzey zzeyVar = this.zzt;
        int iZzd = zzeyVar.zzd();
        if (iZzd <= 0) {
            return zzaiaVar.zza(zzagpVar, i2, false);
        }
        int iMin = Math.min(i2, iZzd);
        zzaiaVar.zzc(zzeyVar, iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return new zzalb().zza(zzagpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        if (this.zzm) {
            zzagrVar = new zzaoi(zzagrVar, this.zzn);
        }
        this.zzaw = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        int i2 = 0;
        this.zzaa = false;
        while (!this.zzaa) {
            boolean zZzc = this.zzax.zzc(zzagpVar);
            if (zZzc) {
                long jZzn = zzagpVar.zzn();
                if (this.zzW) {
                    this.zzX = jZzn;
                    zzahoVar.zza = this.zzV;
                    this.zzW = false;
                    return 1;
                }
                if (this.zzY) {
                    long j = this.zzX;
                    if (j != -1) {
                        zzahoVar.zza = j;
                        this.zzX = -1L;
                        return 1;
                    }
                }
                long jZzn2 = zzagpVar.zzn();
                if (this.zzS) {
                    this.zzU = jZzn2;
                    zzahoVar.zza = this.zzT;
                    this.zzS = false;
                    return 1;
                }
                if (this.zzI) {
                    long j2 = this.zzU;
                    if (j2 != -1) {
                        zzahoVar.zza = j2;
                        this.zzU = -1L;
                        return 1;
                    }
                }
            }
            if (!zZzc) {
                while (true) {
                    SparseArray sparseArray = this.zzi;
                    if (i2 >= sparseArray.size()) {
                        return -1;
                    }
                    zzakz zzakzVar = (zzakz) sparseArray.valueAt(i2);
                    zzakzVar.zzd();
                    zzaib zzaibVar = zzakzVar.zzV;
                    if (zzaibVar != null) {
                        zzaibVar.zzd(zzakzVar.zzZ, zzakzVar.zzk);
                    }
                    i2++;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzZ = C.TIME_UNSET;
        int i2 = 0;
        this.zzab = 0;
        this.zzax.zzb();
        this.zzh.zza();
        zzw();
        this.zzM = false;
        this.zzN = C.TIME_UNSET;
        this.zzO = -1;
        this.zzP = -1L;
        this.zzQ = -1L;
        if (!this.zzI) {
            this.zzL.clear();
        }
        while (true) {
            SparseArray sparseArray = this.zzi;
            if (i2 >= sparseArray.size()) {
                return;
            }
            zzaib zzaibVar = ((zzakz) sparseArray.valueAt(i2)).zzV;
            if (zzaibVar != null) {
                zzaibVar.zza();
            }
            i2++;
        }
    }

    public final void zzh(int i2, long j, long j2) throws zzat {
        zzagr zzagrVar = this.zzaw;
        zzagrVar.getClass();
        if (i2 == 128) {
            zzq(i2);
            this.zzG.zzh = null;
            zzq(i2);
            this.zzG.zzi = null;
            return;
        }
        if (i2 == 160) {
            this.zzal = false;
            this.zzam = 0L;
            return;
        }
        if (i2 == 174) {
            zzakz zzakzVar = new zzakz();
            this.zzH = zzakzVar;
            zzakzVar.zza = this.zzE;
            return;
        }
        if (i2 == 187) {
            if (this.zzI) {
                return;
            }
            zzs(i2);
            this.zzN = C.TIME_UNSET;
            return;
        }
        if (i2 == 19899) {
            this.zzJ = -1;
            this.zzK = -1L;
            return;
        }
        if (i2 == 20533) {
            zzr(i2);
            this.zzH.zzi = true;
            return;
        }
        if (i2 == 408125543) {
            long j3 = this.zzA;
            if (j3 != -1 && j3 != j) {
                throw zzat.zzb("Multiple Segment elements not supported", null);
            }
            this.zzA = j;
            this.zzz = j2;
            return;
        }
        if (i2 == 475249515) {
            if (this.zzI) {
                return;
            }
            this.zzM = true;
            return;
        }
        if (i2 != 524531317) {
            if (i2 == 182) {
                this.zzG = new zzaku();
                return;
            }
            if (i2 == 183 && !this.zzI) {
                zzs(i2);
                this.zzO = -1;
                this.zzP = -1L;
                this.zzQ = -1L;
                return;
            }
            return;
        }
        if (this.zzV != -1 && !this.zzY) {
            this.zzW = true;
        }
        if (this.zzI) {
            return;
        }
        if (this.zzk && this.zzT != -1) {
            this.zzS = true;
        } else {
            zzagrVar.zzx(new zzahq(this.zzD, 0L));
            this.zzI = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:264:0x03ac  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void zzi(int i2) throws zzat {
        String str;
        int i3;
        int i4;
        this.zzaw.getClass();
        if (i2 == 128) {
            zzaku zzakuVar = this.zzG;
            zzakuVar.getClass();
            if (zzakuVar.zzf != null || (str = zzakuVar.zzh) == null) {
                return;
            }
            zzakuVar.zzf = str;
            String str2 = zzakuVar.zzi;
            if (str2 != null) {
                zzakuVar.zzg = str2;
                return;
            }
            return;
        }
        int i5 = 0;
        if (i2 == 160) {
            if (this.zzab == 2) {
                zzakz zzakzVar = (zzakz) this.zzi.get(this.zzah);
                zzakzVar.zzd();
                if (this.zzam > 0 && "A_OPUS".equals(zzakzVar.zzc)) {
                    zzey zzeyVar = this.zzx;
                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzam).array();
                    zzeyVar.zzb(bArrArray, bArrArray.length);
                }
                int i6 = 0;
                for (int i7 = 0; i7 < this.zzaf; i7++) {
                    i6 += this.zzag[i7];
                }
                int i8 = 0;
                while (i8 < this.zzaf) {
                    long j = this.zzac + ((long) ((zzakzVar.zzg * i8) / 1000));
                    int i9 = this.zzaj;
                    if (i8 == 0) {
                        if (!this.zzal) {
                            i9 |= 1;
                        }
                        i3 = 0;
                    } else {
                        i3 = i8;
                    }
                    int i10 = this.zzag[i3];
                    int i11 = i6 - i10;
                    zzt(zzakzVar, j, i9, i10, i11);
                    i8 = i3 + 1;
                    i6 = i11;
                }
                this.zzab = 0;
                return;
            }
            return;
        }
        if (i2 == 174) {
            zzakz zzakzVar2 = this.zzH;
            zzakzVar2.getClass();
            String str3 = zzakzVar2.zzc;
            if (str3 == null) {
                throw zzat.zzb("CodecId is missing in TrackEntry element", null);
            }
            switch (str3.hashCode()) {
                case -2095576542:
                    if (str3.equals("V_MPEG4/ISO/AP")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -2095575984:
                    if (str3.equals("V_MPEG4/ISO/SP")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -1985379776:
                    if (str3.equals("A_MS/ACM")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -1784763192:
                    if (str3.equals("A_TRUEHD")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -1730367663:
                    if (str3.equals("A_VORBIS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -1482641358:
                    if (str3.equals("A_MPEG/L2")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -1482641357:
                    if (str3.equals("A_MPEG/L3")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -1373388978:
                    if (str3.equals("V_MS/VFW/FOURCC")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -933872740:
                    if (str3.equals("S_DVBSUB")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -538363189:
                    if (str3.equals("V_MPEG4/ISO/ASP")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -538363109:
                    if (str3.equals("V_MPEG4/ISO/AVC")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -425012669:
                    if (str3.equals("S_VOBSUB")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case -356037306:
                    if (str3.equals("A_DTS/LOSSLESS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 62923557:
                    if (str3.equals("A_AAC")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 62923603:
                    if (str3.equals("A_AC3")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 62927045:
                    if (str3.equals("A_DTS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 82318131:
                    if (str3.equals("V_AV1")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 82338133:
                    if (str3.equals("V_VP8")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 82338134:
                    if (str3.equals("V_VP9")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 99146302:
                    if (str3.equals("S_HDMV/PGS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 444813526:
                    if (str3.equals("V_THEORA")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 542569478:
                    if (str3.equals("A_DTS/EXPRESS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 635596514:
                    if (str3.equals("A_PCM/FLOAT/IEEE")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 725948237:
                    if (str3.equals("A_PCM/INT/BIG")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 725957860:
                    if (str3.equals("A_PCM/INT/LIT")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 738597099:
                    if (str3.equals("S_TEXT/ASS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 738614379:
                    if (str3.equals("S_TEXT/SSA")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 855502857:
                    if (str3.equals("V_MPEGH/ISO/HEVC")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1045209816:
                    if (str3.equals("S_TEXT/WEBVTT")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1422270023:
                    if (str3.equals("S_TEXT/UTF8")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1809237540:
                    if (str3.equals("V_MPEG2")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1950640843:
                    if (str3.equals("A_ALAC")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1950749482:
                    if (str3.equals("A_EAC3")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1950789798:
                    if (str3.equals("A_FLAC")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
                case 1951062397:
                    if (str3.equals("A_OPUS")) {
                        zzakzVar2.zza(zzakzVar2.zzd);
                        zzakzVar2.zzZ = this.zzaw.zzt(zzakzVar2.zzd, zzakzVar2.zzf);
                        this.zzi.put(zzakzVar2.zzd, zzakzVar2);
                    }
                    break;
            }
            this.zzH = null;
            return;
        }
        if (i2 != 17849) {
            if (i2 == 19899) {
                int i12 = this.zzJ;
                if (i12 != -1) {
                    long j2 = this.zzK;
                    if (j2 != -1) {
                        if (i12 == 475249515) {
                            this.zzT = j2;
                            return;
                        } else {
                            if (i12 == 374648427) {
                                this.zzV = j2;
                                return;
                            }
                            return;
                        }
                    }
                }
                throw zzat.zzb("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i2 == 25152) {
                zzr(i2);
                zzakz zzakzVar3 = this.zzH;
                if (zzakzVar3.zzi) {
                    if (zzakzVar3.zzk == null) {
                        throw zzat.zzb("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    zzakzVar3.zzm = new zzq(null, new zzp(zzg.zza, null, "video/webm", this.zzH.zzk.zzb));
                    return;
                }
                return;
            }
            if (i2 == 28032) {
                zzr(i2);
                zzakz zzakzVar4 = this.zzH;
                if (zzakzVar4.zzi && zzakzVar4.zzj != null) {
                    throw zzat.zzb("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i2 == 357149030) {
                if (this.zzB == C.TIME_UNSET) {
                    this.zzB = 1000000L;
                }
                long j3 = this.zzC;
                if (j3 != C.TIME_UNSET) {
                    this.zzD = zzA(j3);
                    return;
                }
                return;
            }
            if (i2 == 374648427) {
                SparseArray sparseArray = this.zzi;
                if (sparseArray.size() == 0) {
                    throw zzat.zzb("No valid tracks were found", null);
                }
                boolean z = !this.zzk || this.zzT == -1 || this.zzI;
                int i13 = -1;
                int i14 = -1;
                int i15 = -1;
                int i16 = -1;
                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                    zzakz zzakzVar5 = (zzakz) sparseArray.valueAt(i17);
                    int i18 = zzakzVar5.zzf;
                    if (i18 == 2) {
                        if (zzakzVar5.zzY) {
                            i13 = zzakzVar5.zzd;
                        }
                        if (i14 == -1) {
                            i14 = zzakzVar5.zzd;
                        }
                    } else if (i18 == 1) {
                        if (zzakzVar5.zzY) {
                            i15 = zzakzVar5.zzd;
                        }
                        if (i16 == -1) {
                            i16 = zzakzVar5.zzd;
                        }
                    }
                    if (z && !zzakzVar5.zzW) {
                        zzD(zzakzVar5);
                        zzakzVar5.zzd();
                        zzaia zzaiaVar = zzakzVar5.zzZ;
                        zzv zzvVar = zzakzVar5.zzaa;
                        zzvVar.getClass();
                        zzaiaVar.zzD(zzvVar);
                    }
                }
                if (i13 != -1) {
                    this.zzR = i13;
                } else if (i14 != -1) {
                    this.zzR = i14;
                } else if (i15 != -1) {
                    this.zzR = i15;
                } else if (i16 != -1) {
                    this.zzR = i16;
                } else {
                    this.zzR = sparseArray.size() > 0 ? ((zzakz) sparseArray.valueAt(0)).zzd : -1;
                }
                this.zzY = true;
                if (z) {
                    zzC();
                    return;
                }
                return;
            }
            if (i2 != 475249515) {
                if (i2 == 182) {
                    zzaku zzakuVar2 = this.zzG;
                    zzakuVar2.getClass();
                    long j4 = zzakuVar2.zza;
                    if (j4 != 0) {
                        this.zzj.put(j4, zzakuVar2);
                    }
                    this.zzG = null;
                    return;
                }
                if (i2 == 183 && !this.zzI) {
                    zzs(i2);
                    if (this.zzN == C.TIME_UNSET || (i4 = this.zzO) == -1 || this.zzP == -1) {
                        return;
                    }
                    SparseArray sparseArray2 = this.zzL;
                    List arrayList = (List) sparseArray2.get(i4);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray2.put(this.zzO, arrayList);
                    }
                    arrayList.add(new zzakx(this.zzN, this.zzA + this.zzP, this.zzQ, null));
                    return;
                }
                return;
            }
            if (this.zzI) {
                return;
            }
            int i19 = 0;
            while (true) {
                SparseArray sparseArray3 = this.zzL;
                if (i19 < sparseArray3.size()) {
                    if (!((List) sparseArray3.valueAt(i19)).isEmpty()) {
                        if (this.zzD != C.TIME_UNSET) {
                            for (int i20 = 0; i20 < sparseArray3.size(); i20++) {
                                Collections.sort((List) sparseArray3.valueAt(i20));
                            }
                            this.zzaw.zzx(new zzaky(sparseArray3, this.zzD, this.zzR, this.zzA, this.zzz));
                            break;
                        }
                        break;
                    }
                    i19++;
                }
                this.zzaw.zzx(new zzahq(this.zzD, 0L));
                break;
            }
            this.zzI = true;
            this.zzM = false;
            while (true) {
                SparseArray sparseArray4 = this.zzi;
                if (i5 >= sparseArray4.size()) {
                    zzC();
                    return;
                }
                zzakz zzakzVar6 = (zzakz) sparseArray4.valueAt(i5);
                if (!zzakzVar6.zzW) {
                    zzD(zzakzVar6);
                    zzakzVar6.zzd();
                    zzaia zzaiaVar2 = zzakzVar6.zzZ;
                    zzv zzvVar2 = zzakzVar6.zzaa;
                    zzvVar2.getClass();
                    zzaiaVar2.zzD(zzvVar2);
                }
                i5++;
            }
        } else {
            while (true) {
                SparseArray sparseArray5 = this.zzi;
                if (i5 >= sparseArray5.size()) {
                    return;
                }
                zzD((zzakz) sparseArray5.valueAt(i5));
                i5++;
            }
        }
    }

    public final void zzj(int i2, long j) throws zzat {
        boolean z;
        if (i2 == 136) {
            z = j == 1;
            zzr(i2);
            this.zzH.zzY = z;
            return;
        }
        if (i2 == 137) {
            zzq(i2);
            this.zzG.zze = j;
            return;
        }
        if (i2 == 145) {
            zzq(i2);
            this.zzG.zzb = j;
            return;
        }
        if (i2 == 146) {
            zzq(i2);
            this.zzG.zzc = j;
            return;
        }
        if (i2 == 240) {
            if (this.zzI) {
                return;
            }
            zzs(i2);
            if (this.zzQ == -1) {
                this.zzQ = j;
                return;
            }
            return;
        }
        if (i2 == 241) {
            if (this.zzI) {
                return;
            }
            zzs(i2);
            if (this.zzP == -1) {
                this.zzP = j;
                return;
            }
            return;
        }
        if (i2 == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 35);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw zzat.zzb(sb.toString(), null);
        }
        if (i2 == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 35);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw zzat.zzb(sb2.toString(), null);
        }
        if (i2 == 29636) {
            zzq(i2);
            this.zzG.zza = j;
            return;
        }
        if (i2 == 29637) {
            zzr(i2);
            this.zzH.zze = j;
            return;
        }
        switch (i2) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                int i3 = (int) j;
                if (i3 == 1) {
                    zzr(i2);
                    this.zzH.zzf = 2;
                    return;
                }
                if (i3 == 2) {
                    zzr(i2);
                    this.zzH.zzf = 1;
                    return;
                } else if (i3 == 17) {
                    zzr(i2);
                    this.zzH.zzf = 3;
                    return;
                } else if (i3 != 33) {
                    zzr(i2);
                    this.zzH.zzf = -1;
                    return;
                } else {
                    zzr(i2);
                    this.zzH.zzf = 5;
                    return;
                }
            case 152:
                z = j == 1;
                zzq(i2);
                this.zzG.zzd = z;
                return;
            case 155:
                this.zzad = zzA(j);
                return;
            case 159:
                zzr(i2);
                this.zzH.zzP = (int) j;
                return;
            case 176:
                zzr(i2);
                this.zzH.zzn = (int) j;
                return;
            case 179:
                if (this.zzI) {
                    return;
                }
                zzs(i2);
                this.zzN = zzA(j);
                return;
            case 186:
                zzr(i2);
                this.zzH.zzo = (int) j;
                return;
            case 215:
                zzr(i2);
                this.zzH.zzd = (int) j;
                return;
            case 231:
                this.zzZ = zzA(j);
                return;
            case 238:
                this.zzak = (int) j;
                return;
            case 247:
                if (this.zzI) {
                    return;
                }
                zzs(i2);
                this.zzO = (int) j;
                return;
            case 251:
                this.zzal = true;
                return;
            case 16871:
                zzr(i2);
                this.zzH.zzf((int) j);
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 30);
                sb3.append("ContentCompAlgo ");
                sb3.append(j);
                sb3.append(" not supported");
                throw zzat.zzb(sb3.toString(), null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw zzat.zzb(do3.l(new StringBuilder(String.valueOf(j).length() + 33), j, "DocTypeReadVersion ", " not supported"), null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(j).length() + 30);
                sb4.append("EBMLReadVersion ");
                sb4.append(j);
                sb4.append(" not supported");
                throw zzat.zzb(sb4.toString(), null);
            case 18401:
                if (j != 5) {
                    throw zzat.zzb(do3.l(new StringBuilder(String.valueOf(j).length() + 29), j, "ContentEncAlgo ", " not supported"), null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw zzat.zzb(do3.l(new StringBuilder(String.valueOf(j).length() + 36), j, "AESSettingsCipherMode ", " not supported"), null);
                }
                return;
            case 21420:
                this.zzK = j + this.zzA;
                return;
            case 21432:
                int i4 = (int) j;
                zzr(i2);
                if (i4 == 0) {
                    this.zzH.zzy = 0;
                    return;
                }
                if (i4 == 1) {
                    this.zzH.zzy = 2;
                    return;
                } else if (i4 == 3) {
                    this.zzH.zzy = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.zzH.zzy = 3;
                    return;
                }
            case 21680:
                zzr(i2);
                this.zzH.zzq = (int) j;
                return;
            case 21682:
                zzr(i2);
                this.zzH.zzs = (int) j;
                return;
            case 21690:
                zzr(i2);
                this.zzH.zzr = (int) j;
                return;
            case 21930:
                z = j == 1;
                zzr(i2);
                this.zzH.zzX = z;
                return;
            case 21938:
                zzr(i2);
                this.zzH.zzp = (int) j;
                return;
            case 21998:
                zzr(i2);
                this.zzH.zzh = (int) j;
                return;
            case 22186:
                zzr(i2);
                this.zzH.zzT = j;
                return;
            case 22203:
                zzr(i2);
                this.zzH.zzU = j;
                return;
            case 25188:
                zzr(i2);
                this.zzH.zzQ = (int) j;
                return;
            case 30114:
                this.zzam = j;
                return;
            case 30321:
                int i5 = (int) j;
                zzr(i2);
                if (i5 == 0) {
                    this.zzH.zzt = 0;
                    return;
                }
                if (i5 == 1) {
                    this.zzH.zzt = 1;
                    return;
                } else if (i5 == 2) {
                    this.zzH.zzt = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.zzH.zzt = 3;
                    return;
                }
            case 2352003:
                zzr(i2);
                this.zzH.zzg = (int) j;
                return;
            case 2807729:
                this.zzB = j;
                return;
            default:
                switch (i2) {
                    case 21945:
                        int i6 = (int) j;
                        zzr(i2);
                        if (i6 == 1) {
                            this.zzH.zzB = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            this.zzH.zzB = 1;
                            return;
                        }
                    case 21946:
                        zzr(i2);
                        int iZzc = zzi.zzc((int) j);
                        if (iZzc != -1) {
                            this.zzH.zzA = iZzc;
                            return;
                        }
                        return;
                    case 21947:
                        zzr(i2);
                        int iZzb = zzi.zzb((int) j);
                        if (iZzb != -1) {
                            this.zzH.zzz = iZzb;
                            return;
                        }
                        return;
                    case 21948:
                        zzr(i2);
                        this.zzH.zzC = (int) j;
                        return;
                    case 21949:
                        zzr(i2);
                        this.zzH.zzD = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    public final void zzk(int i2, double d) throws zzat {
        if (i2 == 181) {
            zzr(i2);
            this.zzH.zzS = (int) d;
            return;
        }
        if (i2 == 17545) {
            this.zzC = (long) d;
            return;
        }
        switch (i2) {
            case 21969:
                zzr(i2);
                this.zzH.zzE = (float) d;
                break;
            case 21970:
                zzr(i2);
                this.zzH.zzF = (float) d;
                break;
            case 21971:
                zzr(i2);
                this.zzH.zzG = (float) d;
                break;
            case 21972:
                zzr(i2);
                this.zzH.zzH = (float) d;
                break;
            case 21973:
                zzr(i2);
                this.zzH.zzI = (float) d;
                break;
            case 21974:
                zzr(i2);
                this.zzH.zzJ = (float) d;
                break;
            case 21975:
                zzr(i2);
                this.zzH.zzK = (float) d;
                break;
            case 21976:
                zzr(i2);
                this.zzH.zzL = (float) d;
                break;
            case 21977:
                zzr(i2);
                this.zzH.zzM = (float) d;
                break;
            case 21978:
                zzr(i2);
                this.zzH.zzN = (float) d;
                break;
            default:
                switch (i2) {
                    case 30323:
                        zzr(i2);
                        this.zzH.zzu = (float) d;
                        break;
                    case 30324:
                        zzr(i2);
                        this.zzH.zzv = (float) d;
                        break;
                    case 30325:
                        zzr(i2);
                        this.zzH.zzw = (float) d;
                        break;
                }
                break;
        }
    }

    public final void zzl(int i2, String str) throws zzat {
        if (i2 == 133) {
            zzq(i2);
            this.zzG.zzh = str;
            return;
        }
        if (i2 == 134) {
            zzr(i2);
            this.zzH.zzc = str;
            return;
        }
        if (i2 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                this.zzE = Objects.equals(str, "webm");
                return;
            }
            StringBuilder sb = new StringBuilder(str.length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw zzat.zzb(sb.toString(), null);
        }
        if (i2 == 17276) {
            zzq(i2);
            this.zzG.zzi = str;
        } else if (i2 == 21358) {
            zzr(i2);
            this.zzH.zzb = str;
        } else {
            if (i2 != 2274716) {
                return;
            }
            zzr(i2);
            this.zzH.zzg(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cd A[PHI: r1
      0x02cd: PHI (r1v8 int) = (r1v0 int), (r1v14 int) binds: [B:113:0x02ba, B:118:0x02cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d4  */
    public final void zzm(int i2, int i3, zzagp zzagpVar) throws IOException {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        int i15;
        int i16 = i2;
        int i17 = 2;
        int i18 = 1;
        int i19 = 0;
        if (i16 != 161 && i16 != 163) {
            if (i16 == 165) {
                if (this.zzab != 2) {
                    return;
                }
                zzakz zzakzVar = (zzakz) this.zzi.get(this.zzah);
                if (this.zzak != 4 || !"V_VP9".equals(zzakzVar.zzc)) {
                    zzagpVar.zzf(i3);
                    return;
                }
                zzey zzeyVar = this.zzx;
                zzeyVar.zza(i3);
                zzagpVar.zzc(zzeyVar.zzi(), 0, i3);
                if (this.zzl || !zzdr.zzj(zzeyVar.zzi(), i3)) {
                    return;
                }
                zzeyVar.zza(0);
                return;
            }
            if (i16 == 16877) {
                zzr(i2);
                zzakz zzakzVar2 = this.zzH;
                if (zzakzVar2.zze() != 1685485123 && zzakzVar2.zze() != 1685480259) {
                    zzagpVar.zzf(i3);
                    return;
                }
                byte[] bArr = new byte[i3];
                zzakzVar2.zzO = bArr;
                zzagpVar.zzc(bArr, 0, i3);
                return;
            }
            if (i16 == 16981) {
                zzr(i2);
                byte[] bArr2 = new byte[i3];
                this.zzH.zzj = bArr2;
                zzagpVar.zzc(bArr2, 0, i3);
                return;
            }
            if (i16 == 18402) {
                byte[] bArr3 = new byte[i3];
                zzagpVar.zzc(bArr3, 0, i3);
                zzr(i2);
                this.zzH.zzk = new zzahz(1, bArr3, 0, 0);
                return;
            }
            if (i16 == 21419) {
                zzey zzeyVar2 = this.zzs;
                Arrays.fill(zzeyVar2.zzi(), (byte) 0);
                zzagpVar.zzc(zzeyVar2.zzi(), 4 - i3, i3);
                zzeyVar2.zzh(0);
                this.zzJ = (int) zzeyVar2.zzz();
                return;
            }
            if (i16 == 25506) {
                zzr(i2);
                byte[] bArr4 = new byte[i3];
                this.zzH.zzl = bArr4;
                zzagpVar.zzc(bArr4, 0, i3);
                return;
            }
            if (i16 != 30322) {
                StringBuilder sb = new StringBuilder(String.valueOf(i16).length() + 15);
                sb.append("Unexpected id: ");
                sb.append(i16);
                throw zzat.zzb(sb.toString(), null);
            }
            zzr(i2);
            byte[] bArr5 = new byte[i3];
            this.zzH.zzx = bArr5;
            zzagpVar.zzc(bArr5, 0, i3);
            return;
        }
        int i20 = 8;
        if (this.zzab == 0) {
            zzalc zzalcVar = this.zzh;
            this.zzah = (int) zzalcVar.zzb(zzagpVar, false, true, 8);
            this.zzai = zzalcVar.zzc();
            this.zzad = C.TIME_UNSET;
            this.zzab = 1;
            this.zzq.zza(0);
        }
        zzakz zzakzVar3 = (zzakz) this.zzi.get(this.zzah);
        if (zzakzVar3 == null) {
            zzagpVar.zzf(i3 - this.zzai);
            this.zzab = 0;
            return;
        }
        zzakzVar3.zzd();
        if (this.zzab == 1) {
            zzu(zzagpVar, 3);
            zzey zzeyVar3 = this.zzq;
            int i21 = (zzeyVar3.zzi()[2] & 6) >> 1;
            if (i21 == 0) {
                this.zzaf = 1;
                int[] iArrZzB = zzB(this.zzag, 1);
                this.zzag = iArrZzB;
                iArrZzB[0] = (i3 - this.zzai) - 3;
            } else {
                zzu(zzagpVar, 4);
                int i22 = (zzeyVar3.zzi()[3] & 255) + 1;
                this.zzaf = i22;
                int[] iArrZzB2 = zzB(this.zzag, i22);
                this.zzag = iArrZzB2;
                if (i21 == 2) {
                    int i23 = (i3 - this.zzai) - 4;
                    int i24 = this.zzaf;
                    Arrays.fill(iArrZzB2, 0, i24, i23 / i24);
                } else {
                    if (i21 == 1) {
                        int i25 = 0;
                        int i26 = 0;
                        int i27 = 4;
                        while (true) {
                            i12 = this.zzaf - 1;
                            iArr = this.zzag;
                            if (i25 >= i12) {
                                break;
                            }
                            iArr[i25] = 0;
                            while (true) {
                                i13 = i27 + 1;
                                zzu(zzagpVar, i13);
                                int i28 = zzeyVar3.zzi()[i27] & 255;
                                int[] iArr2 = this.zzag;
                                i14 = iArr2[i25] + i28;
                                iArr2[i25] = i14;
                                if (i28 != 255) {
                                    break;
                                } else {
                                    i27 = i13;
                                }
                            }
                            i26 += i14;
                            i25++;
                            i27 = i13;
                        }
                        iArr[i12] = ((i3 - this.zzai) - i27) - i26;
                    } else {
                        if (i21 != 3) {
                            throw zzat.zzb("Unexpected lacing value: 2", null);
                        }
                        int i29 = 0;
                        int i30 = 0;
                        int i31 = 4;
                        while (true) {
                            int i32 = this.zzaf - 1;
                            i5 = i19;
                            int[] iArr3 = this.zzag;
                            if (i29 >= i32) {
                                i6 = i17;
                                i7 = i18;
                                iArr3[i32] = ((i3 - this.zzai) - i31) - i30;
                                break;
                            }
                            iArr3[i29] = i5;
                            int i33 = i31 + 1;
                            zzu(zzagpVar, i33);
                            if (zzeyVar3.zzi()[i31] == 0) {
                                throw zzat.zzb("No valid varint length mask found", null);
                            }
                            int i34 = i5;
                            while (true) {
                                if (i34 >= i20) {
                                    i8 = i17;
                                    i9 = i18;
                                    i10 = i20;
                                    j = 0;
                                    i11 = i33;
                                    break;
                                }
                                i10 = i20;
                                int i35 = i18 << (7 - i34);
                                if ((zzeyVar3.zzi()[i31] & i35) != 0) {
                                    int i36 = i33 + i34;
                                    zzu(zzagpVar, i36);
                                    int i37 = i31 + 1;
                                    int i38 = zzeyVar3.zzi()[i31] & 255 & (~i35);
                                    int i39 = i17;
                                    j = i38;
                                    i8 = i39;
                                    int i40 = i37;
                                    while (i40 < i36) {
                                        j = (j << i10) | ((long) (zzeyVar3.zzi()[i40] & 255));
                                        i18 = i18;
                                        i40++;
                                        i36 = i36;
                                    }
                                    i9 = i18;
                                    i11 = i36;
                                    if (i29 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i34 * 7) + 6)) - 1;
                                    break;
                                }
                                i34++;
                                i20 = i10;
                            }
                            if (j < -2147483648L || j > 2147483647L) {
                                throw zzat.zzb("EBML lacing sample size out of range.", null);
                            }
                            int[] iArr4 = this.zzag;
                            int i41 = (int) j;
                            if (i29 != 0) {
                                i41 += iArr4[i29 - 1];
                            }
                            iArr4[i29] = i41;
                            i30 += i41;
                            i29++;
                            i19 = i5;
                            i17 = i8;
                            i20 = i10;
                            i18 = i9;
                            i31 = i11;
                        }
                    }
                    this.zzac = this.zzZ + zzA((zzeyVar3.zzi()[i5] << 8) | (zzeyVar3.zzi()[i7] & 255));
                    if (zzakzVar3.zzf == i7) {
                        i15 = 1;
                    } else if (i16 == 163) {
                        i15 = i5;
                    } else if ((zzeyVar3.zzi()[i6] & 128) == 128) {
                        i16 = 163;
                        i15 = 1;
                    } else {
                        i15 = i5;
                        i16 = 163;
                    }
                    this.zzaj = i15;
                    this.zzab = i6;
                    this.zzae = i5;
                    i4 = 163;
                }
            }
            i6 = 2;
            i7 = 1;
            i5 = 0;
            this.zzac = this.zzZ + zzA((zzeyVar3.zzi()[i5] << 8) | (zzeyVar3.zzi()[i7] & 255));
            if (zzakzVar3.zzf == i7) {
                i15 = 1;
            } else if (i16 == 163) {
                i15 = i5;
            } else if ((zzeyVar3.zzi()[i6] & 128) == 128) {
                i16 = 163;
                i15 = 1;
            } else {
                i15 = i5;
                i16 = 163;
            }
            this.zzaj = i15;
            this.zzab = i6;
            this.zzae = i5;
            i4 = 163;
        } else {
            i4 = 163;
        }
        if (i16 == i4) {
            while (true) {
                int i42 = this.zzae;
                if (i42 >= this.zzaf) {
                    this.zzab = 0;
                    return;
                }
                int iZzv = zzv(zzagpVar, zzakzVar3, this.zzag[i42], false);
                zzakz zzakzVar4 = zzakzVar3;
                zzt(zzakzVar4, this.zzac + ((long) ((this.zzae * zzakzVar3.zzg) / 1000)), this.zzaj, iZzv, 0);
                this.zzae++;
                zzakzVar3 = zzakzVar4;
            }
        } else {
            while (true) {
                int i43 = this.zzae;
                if (i43 >= this.zzaf) {
                    return;
                }
                int[] iArr5 = this.zzag;
                iArr5[i43] = zzv(zzagpVar, zzakzVar3, iArr5[i43], true);
                this.zzae++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    @Deprecated
    public zzala() {
        this(new zzaks(), 2, zzaof.zza);
    }

    public zzala(zzaof zzaofVar, int i2) {
        this(new zzaks(), 0, zzaofVar);
    }
}
