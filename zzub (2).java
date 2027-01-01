package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.gha;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.jl5;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzub implements zzsm {
    private long zzA;
    private int zzB;
    private int zzC;
    private long zzD;
    private boolean zzE;
    private boolean zzF;
    private long zzG;
    private long zzH;
    private float zzI;

    @Nullable
    private ByteBuffer zzJ;
    private int zzK;

    @Nullable
    private ByteBuffer zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private int zzQ;
    private boolean zzR;
    private zze zzS;

    @Nullable
    private AudioDeviceInfo zzT;
    private int zzU;
    private long zzV;
    private boolean zzW;
    private boolean zzX;
    private long zzY;
    private long zzZ;

    @Nullable
    private final Context zza;
    private Handler zzaa;
    private final zztw zzab;
    private final zztq zzb;
    private final zzun zzc;
    private final zzcw zzd;
    private final zzum zze;
    private final zzgzb zzf;
    private final ArrayDeque zzg;

    @Nullable
    private zzts zzh;
    private final zzua zzi;
    private final zzua zzj;

    @Nullable
    private zzqn zzk;

    @Nullable
    private zzsj zzl;

    @Nullable
    private zztv zzm;
    private zztv zzn;
    private zzck zzo;
    private final zzrn zzp;
    private zzrk zzq;

    @Nullable
    private zzrd zzr;
    private zzd zzs;

    @Nullable
    private zztz zzt;
    private zztz zzu;
    private zzav zzv;
    private boolean zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public /* synthetic */ zzub(zztu zztuVar, byte[] bArr) {
        this.zza = zztuVar.zzb() == null ? null : zztuVar.zzb().getApplicationContext();
        this.zzs = zzd.zza;
        this.zzab = zztuVar.zzd();
        this.zzp = zztuVar.zzc();
        zztq zztqVar = new zztq();
        this.zzb = zztqVar;
        zzun zzunVar = new zzun();
        this.zzc = zzunVar;
        this.zzd = new zzcw();
        this.zze = new zzum();
        this.zzf = zzgzb.zzk(zzunVar, zztqVar);
        this.zzI = 1.0f;
        this.zzQ = 0;
        this.zzS = new zze(0, 0.0f);
        zzav zzavVar = zzav.zza;
        this.zzu = new zztz(zzavVar, 0L, 0L, null);
        this.zzv = zzavVar;
        this.zzw = false;
        this.zzg = new ArrayDeque();
        this.zzi = new zzua(this);
        this.zzj = new zzua(this);
        int iZzah = -1;
        if (Build.VERSION.SDK_INT >= 34 && zztuVar.zzb() != null) {
            iZzah = zzah(zztuVar.zzb().getDeviceId());
        }
        this.zzU = iZzah;
    }

    public static int zzF(int i2, ByteBuffer byteBuffer) {
        int i3;
        int i4;
        byte b;
        int i5;
        int i6;
        if (i2 == 20) {
            return zzhc.zzb(byteBuffer);
        }
        if (i2 != 30) {
            switch (i2) {
                case 5:
                case 6:
                    break;
                case 7:
                case 8:
                    break;
                case 9:
                    int iZzb = zzahm.zzb(zzfq.zzO(byteBuffer, byteBuffer.position()));
                    if (iZzb != -1) {
                        return iZzb;
                    }
                    gx8.c();
                    return 0;
                case 10:
                    return 1024;
                case 11:
                case 12:
                    return VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
                default:
                    switch (i2) {
                        case 14:
                            int iPosition = byteBuffer.position();
                            int iLimit = byteBuffer.limit() - 10;
                            int i7 = iPosition;
                            while (true) {
                                if (i7 > iLimit) {
                                    i6 = -1;
                                    break;
                                }
                                if ((zzfq.zzO(byteBuffer, i7 + 4) & (-2)) == -126718022) {
                                    i6 = i7 - iPosition;
                                    break;
                                }
                                i7++;
                            }
                            if (i6 == -1) {
                                return 0;
                            }
                            return (40 << ((byteBuffer.get((byteBuffer.position() + i6) + ((byteBuffer.get((byteBuffer.position() + i6) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                        case 15:
                            return 512;
                        case 16:
                            return 1024;
                        case 17:
                            byte[] bArr = new byte[16];
                            int iPosition2 = byteBuffer.position();
                            byteBuffer.get(bArr);
                            byteBuffer.position(iPosition2);
                            return zzafr.zzb(new zzet(bArr, 16)).zzc;
                        case 18:
                            break;
                        default:
                            j2b.h(jl5.j(new StringBuilder(String.valueOf(i2).length() + 27), "Unexpected audio encoding: ", i2));
                            return 0;
                    }
                    break;
            }
            return zzafo.zze(byteBuffer);
        }
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition3 = byteBuffer.position();
        byte b2 = byteBuffer.get(iPosition3);
        if (b2 != -2) {
            if (b2 != -1) {
                if (b2 != 31) {
                    i4 = (byteBuffer.get(iPosition3 + 4) & 1) << 6;
                    i5 = byteBuffer.get(iPosition3 + 5) & 252;
                } else {
                    i4 = (byteBuffer.get(iPosition3 + 5) & 7) << 4;
                    b = byteBuffer.get(iPosition3 + 6);
                }
                i3 = (i5 >> 2) | i4;
            } else {
                i4 = (byteBuffer.get(iPosition3 + 4) & 7) << 4;
                b = byteBuffer.get(iPosition3 + 7);
            }
            i5 = b & 60;
            i3 = (i5 >> 2) | i4;
        } else {
            i3 = ((byteBuffer.get(iPosition3 + 5) & 1) << 6) | ((byteBuffer.get(iPosition3 + 4) & 252) >> 2);
        }
        return (i3 + 1) * 32;
    }

    private final void zzR(long j) {
        long j2;
        this.zzo = this.zzn.zzk();
        if (j == C.TIME_UNSET) {
            j2 = 0;
        } else {
            j2 = j - this.zzH;
            if (this.zzn.zzl() != zzbf.zza && this.zzn.zzm() != null) {
                this.zzn.zzl().zzo(this.zzn.zzm(), new zzbd());
            }
        }
        zzck zzckVar = this.zzo;
        zzcm zzcmVar = new zzcm();
        zzcmVar.zzb(this.zzn.zzl());
        zzcmVar.zzc(this.zzn.zzm());
        zzcmVar.zza(j2);
        zzckVar.zzb(zzcmVar.zzd());
    }

    private final zzrd zzS(zzrm zzrmVar) throws zzsi {
        try {
            return ((zztn) this.zzp).zzf(zzrmVar);
        } catch (zzrj e) {
            zzsi zzsiVar = new zzsi(0, zzrmVar.zzb, zzrmVar.zzc, zzrmVar.zza, zzrmVar.zze, this.zzn.zzf(), false, e);
            zzsj zzsjVar = this.zzl;
            if (zzsjVar == null) {
                throw zzsiVar;
            }
            zzsjVar.zza(zzsiVar);
            throw zzsiVar;
        }
    }

    private final void zzT(long j) throws Exception {
        zzW(j);
        if (this.zzL != null) {
            return;
        }
        if (!this.zzo.zzc()) {
            ByteBuffer byteBuffer = this.zzJ;
            if (byteBuffer != null) {
                zzV(byteBuffer);
                zzW(j);
                return;
            }
            return;
        }
        while (!this.zzo.zzg()) {
            do {
                ByteBuffer byteBufferZze = this.zzo.zze();
                if (byteBufferZze.hasRemaining()) {
                    zzV(byteBufferZze);
                    zzW(j);
                } else {
                    ByteBuffer byteBuffer2 = this.zzJ;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.zzo.zzd(this.zzJ);
                    }
                }
            } while (this.zzL == null);
            return;
        }
    }

    private final boolean zzU() throws Exception {
        if (!this.zzo.zzc()) {
            zzW(Long.MIN_VALUE);
            return this.zzL == null;
        }
        this.zzo.zzf();
        zzT(Long.MIN_VALUE);
        if (!this.zzo.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer = this.zzL;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0283  */
    /* JADX WARN: Code duplicated, block: B:101:0x028a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0291  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[PHI: r11
      0x00b5: PHI (r11v55 double) = (r11v50 double), (r11v62 double) binds: [B:46:0x00f1, B:34:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb A[PHI: r11
      0x00bb: PHI (r11v51 double) = (r11v50 double), (r11v62 double) binds: [B:46:0x00f1, B:34:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00da A[PHI: r11
      0x00da: PHI (r11v26 float) = (r11v21 float), (r11v59 float) binds: [B:57:0x018b, B:41:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 A[PHI: r11
      0x00e0: PHI (r11v22 float) = (r11v21 float), (r11v59 float) binds: [B:57:0x018b, B:41:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01be  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0204 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:92:0x020f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0217  */
    /* JADX WARN: Code duplicated, block: B:94:0x022f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0242  */
    /* JADX WARN: Code duplicated, block: B:96:0x024f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0266  */
    /* JADX WARN: Code duplicated, block: B:98:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x027b  */
    private final void zzV(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        double d;
        float fMax;
        float f2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        double dZzm;
        double d2;
        zzgvz.zzh(this.zzL == null);
        if (byteBuffer.hasRemaining()) {
            if (this.zzn.zze()) {
                int iZzv = (int) zzfq.zzv(zzfq.zzt(20L), this.zzn.zzj().zzb);
                long jZzae = zzae();
                long j = iZzv;
                if (jZzae < j) {
                    int i13 = this.zzn.zzj().zza;
                    int iZzi = this.zzn.zzi();
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int iPosition = byteBuffer.position();
                    int i14 = (int) jZzae;
                    while (byteBuffer.hasRemaining() && i14 < iZzv) {
                        if (i13 != 2) {
                            if (i13 == 3) {
                                i4 = (byteBuffer.get() & 255) << 24;
                            } else if (i13 != 4) {
                                if (i13 != 21) {
                                    if (i13 == 22) {
                                        i9 = byteBuffer.get() & 255;
                                        i10 = (byteBuffer.get() & 255) << 8;
                                        i11 = (byteBuffer.get() & 255) << 16;
                                        i12 = (byteBuffer.get() & 255) << 24;
                                    } else if (i13 == 268435456) {
                                        i2 = (byteBuffer.get() & 255) << 24;
                                        i3 = (byteBuffer.get() & 255) << 16;
                                    } else if (i13 == 1342177280) {
                                        i6 = (byteBuffer.get() & 255) << 24;
                                        i7 = (byteBuffer.get() & 255) << 16;
                                        i8 = (byteBuffer.get() & 255) << 8;
                                    } else if (i13 != 1610612736) {
                                        if (i13 == 1879048192) {
                                            dZzm = zzfq.zzm(byteBuffer.getDouble(), -1.0d, 1.0d);
                                            if (dZzm < 0.0d) {
                                                d2 = (-dZzm) * (-2.147483648E9d);
                                            } else {
                                                d2 = dZzm * 2.147483647E9d;
                                            }
                                        } else if (i13 == 1895825408) {
                                            fMax = Math.max(-1.0f, Math.min(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt())), 1.0f));
                                            if (fMax < 0.0f) {
                                                f2 = (-fMax) * (-2.1474836E9f);
                                            } else {
                                                f2 = fMax * 2.1474836E9f;
                                            }
                                            i4 = (int) f2;
                                        } else {
                                            if (i13 != 1912602624) {
                                                g0.e();
                                                return;
                                            }
                                            dZzm = zzfq.zzm(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong())), -1.0d, 1.0d);
                                            if (dZzm < 0.0d) {
                                                d2 = (-dZzm) * (-2.147483648E9d);
                                            } else {
                                                d2 = dZzm * 2.147483647E9d;
                                            }
                                        }
                                        i4 = (int) d2;
                                    } else {
                                        i9 = (byteBuffer.get() & 255) << 24;
                                        i10 = (byteBuffer.get() & 255) << 16;
                                        i11 = (byteBuffer.get() & 255) << 8;
                                        i12 = byteBuffer.get() & 255;
                                    }
                                    i4 = i9 | i10 | i11 | i12;
                                } else {
                                    i6 = (byteBuffer.get() & 255) << 8;
                                    i7 = (byteBuffer.get() & 255) << 16;
                                    i8 = (byteBuffer.get() & 255) << 24;
                                }
                                i4 = i6 | i7 | i8;
                            } else {
                                fMax = Math.max(-1.0f, Math.min(byteBuffer.getFloat(), 1.0f));
                                if (fMax < 0.0f) {
                                    f2 = (-fMax) * (-2.1474836E9f);
                                } else {
                                    f2 = fMax * 2.1474836E9f;
                                }
                                i4 = (int) f2;
                            }
                            i5 = (int) ((((long) i4) * ((long) i14)) / j);
                            if (i13 != 2) {
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i13 != 3) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i13 != 4) {
                                if (i13 != 21) {
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                } else if (i13 != 22) {
                                    byteBufferOrder.put((byte) i5);
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                } else if (i13 != 268435456) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                } else if (i13 != 1342177280) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                } else if (i13 != 1610612736) {
                                    byteBufferOrder.put((byte) (i5 >> 24));
                                    byteBufferOrder.put((byte) (i5 >> 16));
                                    byteBufferOrder.put((byte) (i5 >> 8));
                                    byteBufferOrder.put((byte) i5);
                                } else if (i13 != 1879048192) {
                                    if (i13 != 1895825408) {
                                        if (i5 < 0) {
                                            f = (-i5) / (-2.1474836E9f);
                                        } else {
                                            f = i5 / 2.1474836E9f;
                                        }
                                        byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f)));
                                    } else {
                                        if (i13 == 1912602624) {
                                            g0.e();
                                            return;
                                        }
                                        if (i5 < 0) {
                                            d = (-i5) / (-2.147483648E9d);
                                        } else {
                                            d = ((double) i5) / 2.147483647E9d;
                                        }
                                        byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d)));
                                    }
                                } else if (i5 < 0) {
                                    byteBufferOrder.putDouble((-i5) / (-2.147483648E9d));
                                } else {
                                    byteBufferOrder.putDouble(((double) i5) / 2.147483647E9d);
                                }
                            } else if (i5 < 0) {
                                byteBufferOrder.putFloat((-i5) / (-2.1474836E9f));
                            } else {
                                byteBufferOrder.putFloat(i5 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() == iPosition + iZzi) {
                                i14++;
                                iPosition = byteBuffer.position();
                            }
                        } else {
                            i2 = (byteBuffer.get() & 255) << 16;
                            i3 = (byteBuffer.get() & 255) << 24;
                        }
                        i4 = i2 | i3;
                        i5 = (int) ((((long) i4) * ((long) i14)) / j);
                        if (i13 != 2) {
                            byteBufferOrder.put((byte) (i5 >> 16));
                            byteBufferOrder.put((byte) (i5 >> 24));
                        } else if (i13 != 3) {
                            byteBufferOrder.put((byte) (i5 >> 24));
                        } else if (i13 != 4) {
                            if (i13 != 21) {
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i13 != 22) {
                                byteBufferOrder.put((byte) i5);
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 24));
                            } else if (i13 != 268435456) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                            } else if (i13 != 1342177280) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 8));
                            } else if (i13 != 1610612736) {
                                byteBufferOrder.put((byte) (i5 >> 24));
                                byteBufferOrder.put((byte) (i5 >> 16));
                                byteBufferOrder.put((byte) (i5 >> 8));
                                byteBufferOrder.put((byte) i5);
                            } else if (i13 != 1879048192) {
                                if (i13 != 1895825408) {
                                    if (i5 < 0) {
                                        f = (-i5) / (-2.1474836E9f);
                                    } else {
                                        f = i5 / 2.1474836E9f;
                                    }
                                    byteBufferOrder.putInt(Integer.reverseBytes(Float.floatToIntBits(f)));
                                } else {
                                    if (i13 == 1912602624) {
                                        g0.e();
                                        return;
                                    }
                                    if (i5 < 0) {
                                        d = (-i5) / (-2.147483648E9d);
                                    } else {
                                        d = ((double) i5) / 2.147483647E9d;
                                    }
                                    byteBufferOrder.putLong(Long.reverseBytes(Double.doubleToLongBits(d)));
                                }
                            } else if (i5 < 0) {
                                byteBufferOrder.putDouble((-i5) / (-2.147483648E9d));
                            } else {
                                byteBufferOrder.putDouble(((double) i5) / 2.147483647E9d);
                            }
                        } else if (i5 < 0) {
                            byteBufferOrder.putFloat((-i5) / (-2.1474836E9f));
                        } else {
                            byteBufferOrder.putFloat(i5 / 2.1474836E9f);
                        }
                        if (byteBuffer.position() == iPosition + iZzi) {
                            i14++;
                            iPosition = byteBuffer.position();
                        }
                    }
                    byteBufferOrder.put(byteBuffer);
                    byteBufferOrder.flip();
                    byteBuffer2 = byteBufferOrder;
                } else {
                    byteBuffer2 = byteBuffer;
                }
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.zzL = byteBuffer2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    private final void zzW(long j) throws Exception {
        zzsj zzsjVar;
        if (this.zzL == null || this.zzj.zzb()) {
            return;
        }
        int iRemaining = this.zzL.remaining();
        boolean z = true;
        try {
            boolean zZzc = this.zzr.zzc(this.zzL, this.zzK, j);
            this.zzV = SystemClock.elapsedRealtime();
            this.zzj.zzc();
            if (this.zzr.zzg()) {
                if (this.zzA > 0) {
                    this.zzX = false;
                }
                if (this.zzP && (zzsjVar = this.zzl) != null && !zZzc) {
                }
            }
            int iRemaining2 = iRemaining - this.zzL.remaining();
            if (this.zzn.zze()) {
                this.zzz += (long) iRemaining2;
            }
            zztv zztvVar = this.zzn;
            if (zZzc) {
                if (!zztvVar.zze()) {
                    zzgvz.zzh(this.zzL == this.zzJ);
                    this.zzA = ((((long) this.zzB) * ((long) this.zzK)) - this.zzD) + this.zzA;
                    this.zzD = 0L;
                }
                this.zzL = null;
                return;
            }
            if (zztvVar.zze() || iRemaining2 <= 0) {
                return;
            }
            zzgvz.zzh(this.zzC > 0);
            long jZzw = zzfq.zzw(this.zzC - this.zzL.remaining(), ((long) this.zzB) * ((long) this.zzK), this.zzC, RoundingMode.CEILING);
            this.zzA += jZzw - this.zzD;
            this.zzD = jZzw;
        } catch (zzrc e) {
            boolean z2 = e.zzb;
            if (!z2) {
                z = false;
            } else if (zzae() <= 0) {
                if (this.zzr.zzg()) {
                    zzX();
                } else {
                    z = false;
                }
            }
            zzsl zzslVar = new zzsl(e.zza, this.zzn.zzf(), z);
            zzsj zzsjVar2 = this.zzl;
            if (zzsjVar2 != null) {
                zzsjVar2.zza(zzslVar);
            }
            if (z2) {
                throw zzslVar;
            }
            this.zzj.zza(zzslVar);
        }
    }

    private final void zzX() {
        this.zzn.zzj();
    }

    private final void zzY() {
        if (zzad()) {
            this.zzr.zzf(this.zzI);
        }
    }

    private final void zzZ() {
        if (this.zzn != null) {
            zztv zztvVar = this.zzm;
            if (zztvVar != null) {
                this.zzn = zztvVar;
                this.zzm = null;
            }
            try {
                this.zzn = this.zzn.zza(this.zzp.zzb(zzaf(this.zzn.zzg(), -1)));
            } catch (zzre e) {
                gha.q(new zzsh(e, this.zzn.zzf()));
                return;
            }
        }
        zzC();
    }

    private final void zzaa(zzav zzavVar) {
        zztz zztzVar = new zztz(zzavVar, C.TIME_UNSET, C.TIME_UNSET, null);
        if (zzad()) {
            this.zzt = zztzVar;
        } else {
            this.zzu = zztzVar;
        }
    }

    private final void zzab(long j) {
        zzav zzavVar;
        boolean z;
        if (zzac()) {
            zztw zztwVar = this.zzab;
            zzavVar = this.zzv;
            zztwVar.zzb(zzavVar);
        } else {
            zzavVar = zzav.zza;
        }
        zzav zzavVar2 = zzavVar;
        this.zzv = zzavVar2;
        if (zzac()) {
            zztw zztwVar2 = this.zzab;
            z = this.zzw;
            zztwVar2.zzc(z);
        } else {
            z = false;
        }
        this.zzw = z;
        this.zzg.add(new zztz(zzavVar2, Math.max(0L, j), this.zzn.zzc(zzae()), null));
        zzR(j);
        zzsj zzsjVar = this.zzl;
        if (zzsjVar != null) {
            ((zzug) zzsjVar).zza.zzaB().zzh(this.zzw);
        }
    }

    private final boolean zzac() {
        if (!this.zzn.zze()) {
            return false;
        }
        int i2 = this.zzn.zzf().zzL;
        return true;
    }

    private final boolean zzad() {
        return this.zzr != null;
    }

    private final long zzae() {
        if (!this.zzn.zze()) {
            return this.zzA;
        }
        long j = this.zzz;
        long jZzi = this.zzn.zzi();
        String str = zzfq.zza;
        return ((j + jZzi) - 1) / jZzi;
    }

    private final zzrg zzaf(zzv zzvVar, int i2) {
        zzrf zzrfVar = new zzrf(zzvVar);
        zzrfVar.zza(this.zzs);
        zzrfVar.zzb(this.zzT);
        zzrfVar.zzc(this.zzQ);
        zzrfVar.zze(-1);
        zzrfVar.zzd(this.zzU);
        return new zzrg(zzrfVar, null);
    }

    private final void zzag() {
        if (this.zzN) {
            return;
        }
        this.zzN = true;
        if (this.zzr.zzg()) {
            this.zzO = false;
        }
        this.zzr.zzd();
    }

    private static int zzah(int i2) {
        if (i2 == 0 || i2 == -1) {
            return -1;
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzA(float f) {
        if (this.zzI != f) {
            this.zzI = f;
            zzY();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzB() {
        this.zzP = false;
        if (zzad()) {
            this.zzr.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzC() {
        if (zzad()) {
            this.zzx = 0L;
            this.zzy = 0L;
            this.zzz = 0L;
            this.zzA = 0L;
            this.zzX = false;
            this.zzB = 0;
            this.zzC = 0;
            this.zzD = 0L;
            this.zzu = new zztz(this.zzv, 0L, 0L, null);
            this.zzG = 0L;
            this.zzt = null;
            this.zzg.clear();
            this.zzJ = null;
            this.zzK = 0;
            this.zzL = null;
            this.zzN = false;
            this.zzM = false;
            this.zzO = false;
            this.zzc.zzr();
            zzR(C.TIME_UNSET);
            this.zzh = null;
            zztv zztvVar = this.zzm;
            if (zztvVar != null) {
                this.zzn = zztvVar;
                this.zzm = null;
            }
            this.zzr.zze();
            this.zzr = null;
        }
        this.zzj.zzc();
        this.zzi.zzc();
        this.zzY = 0L;
        this.zzZ = 0L;
        Handler handler = this.zzaa;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzD() {
        zzC();
        zzgzb zzgzbVar = this.zzf;
        int size = zzgzbVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((zzcp) zzgzbVar.get(i2)).zzj();
        }
        this.zzd.zzj();
        this.zze.zzj();
        zzck zzckVar = this.zzo;
        if (zzckVar != null) {
            zzckVar.zzh();
        }
        this.zzP = false;
        this.zzW = false;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzE() {
        this.zzp.zze();
    }

    public final /* synthetic */ void zzG() {
        if (this.zzZ >= 300000) {
            ((zzug) this.zzl).zza.zzaD(true);
            this.zzZ = 0L;
        }
    }

    public final /* synthetic */ void zzH() {
        zzsj zzsjVar = this.zzl;
        if (zzsjVar != null) {
            ((zzug) zzsjVar).zza.zzU();
        }
    }

    public final /* synthetic */ zzts zzI() {
        return this.zzh;
    }

    public final /* synthetic */ zzsj zzJ() {
        return this.zzl;
    }

    public final /* synthetic */ zztv zzK() {
        return this.zzn;
    }

    public final /* synthetic */ zzrd zzL() {
        return this.zzr;
    }

    public final /* synthetic */ boolean zzM() {
        return this.zzN;
    }

    public final /* synthetic */ void zzN(boolean z) {
        this.zzO = true;
    }

    public final /* synthetic */ boolean zzO() {
        return this.zzP;
    }

    public final /* synthetic */ long zzP() {
        return this.zzV;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zza(zzsj zzsjVar) {
        this.zzl = zzsjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzb(@Nullable zzqn zzqnVar) {
        this.zzk = zzqnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzc(zzdp zzdpVar) {
        this.zzp.zzd(zzdpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzd(zzv zzvVar) {
        return zze(zzvVar) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final int zze(zzv zzvVar) {
        boolean z;
        int i2 = zzvVar.zzL;
        if (!zzfq.zzE(i2) || i2 == 2) {
            z = false;
        } else {
            zzt zztVarZza = zzvVar.zza();
            zztVarZza.zzK(2);
            zzvVar = zztVarZza.zzQ();
            z = true;
        }
        int i3 = this.zzp.zza(zzaf(zzvVar, -1)).zzd;
        if (i3 == 1) {
            return 1;
        }
        if (i3 != 2) {
            return 0;
        }
        return z ? 1 : 2;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final zzra zzf(zzv zzvVar) {
        if (this.zzW) {
            return zzra.zza;
        }
        zzri zzriVarZza = this.zzp.zza(zzaf(zzvVar, -1));
        zzqz zzqzVar = new zzqz();
        zzqzVar.zza(zzriVarZza.zza);
        zzqzVar.zzb(zzriVarZza.zzb);
        zzqzVar.zzc(zzriVarZza.zzc);
        return zzqzVar.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final long zzg(boolean z) {
        ArrayDeque arrayDeque;
        long j;
        if (!zzad() || this.zzF) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.zzr.zzk(), this.zzn.zzc(zzae()));
        while (true) {
            arrayDeque = this.zzg;
            if (arrayDeque.isEmpty() || jMin < ((zztz) arrayDeque.getFirst()).zzc) {
                break;
            }
            this.zzu = (zztz) arrayDeque.remove();
        }
        zztz zztzVar = this.zzu;
        long j2 = jMin - zztzVar.zzc;
        long jZzy = zzfq.zzy(j2, zztzVar.zza.zzb);
        if (arrayDeque.isEmpty()) {
            long jZzd = this.zzab.zzd(j2);
            zztz zztzVar2 = this.zzu;
            j = zztzVar2.zzb + jZzd;
            zztzVar2.zzd = jZzd - jZzy;
        } else {
            zztz zztzVar3 = this.zzu;
            j = zztzVar3.zzb + jZzy + zztzVar3.zzd;
        }
        long jZze = this.zzab.zze();
        long jZzc = j + this.zzn.zzc(jZze);
        long j3 = this.zzY;
        if (jZze > j3) {
            long jZzc2 = this.zzn.zzc(jZze - j3);
            this.zzY = jZze;
            this.zzZ += jZzc2;
            if (this.zzaa == null) {
                this.zzaa = new Handler(Looper.myLooper());
            }
            this.zzaa.removeCallbacksAndMessages(null);
            this.zzaa.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzty
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzG();
                }
            }, 100L);
        }
        return jZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzh(zzsf zzsfVar) throws zzsh {
        int i2;
        zzv zzvVar;
        zzck zzckVar;
        int iZzI;
        if (this.zzq == null && this.zza != null) {
            zzrk zzrkVar = new zzrk() { // from class: com.google.android.gms.internal.ads.zztx
                @Override // com.google.android.gms.internal.ads.zzrk
                public final /* synthetic */ void zza() {
                    this.zza.zzH();
                }
            };
            this.zzq = zzrkVar;
            this.zzp.zzc(zzrkVar);
        }
        zzv zzvVar2 = zzsfVar.zza;
        if (MimeTypes.AUDIO_RAW.equals(zzvVar2.zzp)) {
            int i3 = zzvVar2.zzL;
            zzgvz.zza(zzfq.zzE(i3));
            int i4 = zzvVar2.zzI;
            int iZzI2 = zzfq.zzI(i3) * i4;
            zzgyy zzgyyVar = new zzgyy();
            zzgyyVar.zzh(this.zzf);
            zzgyyVar.zzf(this.zzd);
            zzgyyVar.zzg(this.zzab.zza());
            zzck zzckVar2 = new zzck(zzgyyVar.zzi());
            if (zzckVar2.equals(this.zzo)) {
                zzckVar2 = this.zzo;
            }
            this.zzc.zzq(zzvVar2.zzM, zzvVar2.zzN);
            this.zzb.zzq(zzsfVar.zzc);
            try {
                zzcl zzclVarZza = zzckVar2.zza(new zzcl(zzvVar2.zzK, i4, i3));
                zzt zztVarZza = zzvVar2.zza();
                int i5 = zzclVarZza.zzd;
                zztVarZza.zzK(i5);
                zztVarZza.zzJ(zzclVarZza.zzb);
                int i6 = zzclVarZza.zzc;
                zztVarZza.zzH(i6);
                zztVarZza.zzI(i6 == zzvVar2.zzI ? zzvVar2.zzJ : -1);
                zzv zzvVarZzQ = zztVarZza.zzQ();
                zzckVar = zzckVar2;
                iZzI = zzfq.zzI(i5) * i6;
                i2 = iZzI2;
                zzvVar = zzvVarZzQ;
            } catch (zzco e) {
                throw new zzsh(e, zzvVar2);
            }
        } else {
            i2 = -1;
            zzvVar = zzvVar2;
            zzckVar = new zzck(zzgzb.zzi());
            iZzI = -1;
        }
        zzrg zzrgVarZzaf = zzaf(zzvVar, -1);
        try {
            zzrm zzrmVarZzb = this.zzp.zzb(zzrgVarZzaf);
            if (zzrmVarZzb.zza == 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(false).length() + 36);
                sb.append("Invalid output encoding (isOffload=false)");
                throw new zzsh(sb.toString(), zzrgVarZzaf.zza);
            }
            if (zzrmVarZzb.zzc == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(false).length() + 42);
                sb2.append("Invalid output channel config (isOffload=false)");
                throw new zzsh(sb2.toString(), zzrgVarZzaf.zza);
            }
            this.zzW = false;
            zzbf zzbfVar = zzsfVar.zzd;
            zzxt zzxtVar = zzsfVar.zze;
            zztv zztvVar = new zztv(zzvVar2, zzvVar, i2, iZzI, zzrmVarZzb, zzckVar, zzbfVar, zzxtVar != null ? zzxtVar.zza : null, null);
            if (zzad()) {
                this.zzm = zztvVar;
            } else {
                this.zzn = zztvVar;
            }
        } catch (zzre e2) {
            throw new zzsh(e2, zzvVar2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzi() {
        this.zzP = true;
        if (zzad()) {
            this.zzr.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzj() {
        this.zzE = true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzk(ByteBuffer byteBuffer, long j, int i2) throws Exception {
        int iZzf;
        zzrd zzrdVarZzS;
        zzrd zzrdVar;
        ByteBuffer byteBuffer2 = this.zzJ;
        zzgvz.zza(byteBuffer2 == null || byteBuffer == byteBuffer2);
        byte[] bArr = null;
        if (this.zzm != null) {
            if (!zzU()) {
                return false;
            }
            if (this.zzr != null) {
                zzrm zzrmVarZzj = this.zzn.zzj();
                zzaf(this.zzm.zzg(), -1);
                if (this.zzm.zzj().equals(zzrmVarZzj)) {
                    this.zzn = this.zzm;
                    this.zzm = null;
                    zzrdVar = this.zzr;
                    if (zzrdVar != null && zzrdVar.zzg()) {
                        this.zzn.zzj();
                    }
                } else {
                    zzag();
                    if (zzn()) {
                        return false;
                    }
                    zzC();
                }
            } else {
                this.zzn = this.zzm;
                this.zzm = null;
                zzrdVar = this.zzr;
                if (zzrdVar != null) {
                    this.zzn.zzj();
                }
            }
            zzab(j);
        }
        if (!zzad()) {
            try {
                if (this.zzi.zzb()) {
                    return false;
                }
                try {
                    zzrdVarZzS = zzS(this.zzn.zzj());
                } catch (zzsi e) {
                    int i3 = this.zzn.zzj().zze;
                    boolean zZzE = zzfq.zzE(this.zzn.zzj().zza);
                    zztv zztvVar = this.zzn;
                    if (zZzE) {
                        iZzf = zztvVar.zzj().zzb * this.zzn.zzi();
                    } else {
                        int i4 = zztvVar.zzf().zzj;
                        zztv zztvVar2 = this.zzn;
                        if (i4 != -1) {
                            iZzf = zztvVar2.zzf().zzj / 8;
                        } else {
                            iZzf = zzags.zzf(zztvVar2.zzj().zza);
                            if (iZzf == -2147483647) {
                                iZzf = 1000000;
                            }
                        }
                    }
                    int iMax = Math.max(iZzf, AudioTrack.getMinBufferSize(this.zzn.zzj().zzb, this.zzn.zzj().zzc, this.zzn.zzj().zza));
                    int iZzi = this.zzn.zzi() != -1 ? this.zzn.zzi() : 1;
                    while (true) {
                        if (i3 <= iMax) {
                            zzX();
                            throw e;
                        }
                        int iMax2 = Math.max(iMax, i3 / 2);
                        int i5 = iMax2 % iZzi;
                        int i6 = i5 != 0 ? (iZzi - i5) + iMax2 : iMax2;
                        zzrl zzrlVar = new zzrl(this.zzn.zzj(), null);
                        zzrlVar.zze(i6);
                        zzrm zzrmVar = new zzrm(zzrlVar, null);
                        try {
                            zzrd zzrdVarZzS2 = zzS(zzrmVar);
                            this.zzn = this.zzn.zza(zzrmVar);
                            zzrdVarZzS = zzrdVarZzS2;
                            break;
                        } catch (zzsi e2) {
                            e.addSuppressed(e2);
                            i3 = i6;
                        }
                    }
                }
                this.zzr = zzrdVarZzS;
                zzts zztsVar = new zzts(this, this.zzn.zzj(), bArr);
                this.zzh = zztsVar;
                this.zzr.zzm(zztsVar);
                if (this.zzr.zzg()) {
                    this.zzn.zzj();
                }
                zzqn zzqnVar = this.zzk;
                if (zzqnVar != null) {
                    this.zzr.zzn(zzqnVar);
                }
                zzY();
                int i7 = this.zzS.zza;
                AudioDeviceInfo audioDeviceInfo = this.zzT;
                if (audioDeviceInfo != null) {
                    this.zzr.zzo(audioDeviceInfo);
                }
                this.zzF = true;
                int iZzh = this.zzr.zzh();
                int i8 = this.zzQ;
                this.zzQ = iZzh;
                zzsj zzsjVar = this.zzl;
                if (zzsjVar != null) {
                    ((zzug) zzsjVar).zza.zzaB().zzk(this.zzn.zzd());
                    if (iZzh != i8) {
                        this.zzR = true;
                        zztv zztvVar3 = this.zzn;
                        zzrl zzrlVar2 = new zzrl(zztvVar3.zzj(), null);
                        zzrlVar2.zzg(this.zzQ);
                        this.zzn = zztvVar3.zza(new zzrm(zzrlVar2, null));
                        zztv zztvVar4 = this.zzm;
                        if (zztvVar4 != null) {
                            zzrl zzrlVar3 = new zzrl(zztvVar4.zzj(), null);
                            zzrlVar3.zzg(this.zzQ);
                            this.zzm = zztvVar4.zza(new zzrm(zzrlVar3, null));
                        }
                        zzsj zzsjVar2 = this.zzl;
                        int i9 = this.zzQ;
                        if (Build.VERSION.SDK_INT >= 35) {
                            zzuh zzuhVar = ((zzug) zzsjVar2).zza;
                            if (zzuhVar.zzaC() != null) {
                                zzuhVar.zzaC().zza(i9);
                            }
                        }
                        ((zzug) zzsjVar2).zza.zzaB().zzm(i9);
                    }
                }
            } catch (zzsi e3) {
                this.zzi.zza(e3);
                return false;
            }
        }
        this.zzi.zzc();
        if (this.zzF) {
            this.zzG = Math.max(0L, j);
            this.zzE = false;
            this.zzF = false;
            zzab(j);
            if (this.zzP) {
                zzi();
            }
        }
        if (this.zzJ == null) {
            zzgvz.zza(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.zzn.zze() && this.zzB == 0) {
                int iZzF = zzF(this.zzn.zzj().zza, byteBuffer);
                this.zzB = iZzF;
                if (iZzF == 0) {
                    return true;
                }
            }
            if (this.zzt != null) {
                if (!zzU()) {
                    return false;
                }
                zzab(j);
                this.zzt = null;
            }
            long j2 = this.zzG;
            zztv zztvVar5 = this.zzn;
            long jZzb = j2 + zztvVar5.zzb((zztvVar5.zze() ? this.zzx / ((long) this.zzn.zzh()) : this.zzy) - this.zzc.zzs());
            if (!this.zzE && Math.abs(jZzb - j) > 200000) {
                zzsj zzsjVar3 = this.zzl;
                if (zzsjVar3 != null) {
                    zzsjVar3.zza(new zzsk(j, jZzb));
                }
                this.zzE = true;
            }
            if (this.zzE) {
                if (!zzU()) {
                    return false;
                }
                long j3 = j - jZzb;
                this.zzG += j3;
                this.zzE = false;
                zzab(j);
                zzsj zzsjVar4 = this.zzl;
                if (zzsjVar4 != null && j3 != 0) {
                    ((zzug) zzsjVar4).zza.zzar();
                }
            }
            if (this.zzn.zze()) {
                this.zzx += (long) byteBuffer.remaining();
            } else {
                this.zzy = (((long) this.zzB) * ((long) i2)) + this.zzy;
            }
            this.zzJ = byteBuffer;
            this.zzK = i2;
            this.zzC = byteBuffer.remaining();
            this.zzD = 0L;
        }
        zzT(j);
        if (!this.zzJ.hasRemaining()) {
            this.zzJ = null;
            this.zzK = 0;
            return true;
        }
        if (!this.zzr.zzl()) {
            return false;
        }
        zzeh.zzc("DefaultAudioSink", "Resetting stalled audio output");
        zzC();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzl() throws zzsl {
        if (!this.zzM && zzad() && zzU()) {
            zzag();
            this.zzM = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzm() {
        if (zzad()) {
            return this.zzM && !zzn();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final boolean zzn() {
        if (!zzad()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29 && this.zzr.zzg() && this.zzO) {
            return false;
        }
        long jZzae = zzae();
        long jZzk = this.zzr.zzk();
        zzrd zzrdVar = this.zzr;
        zzrdVar.getClass();
        return jZzae > zzfq.zzv(jZzk, zzrdVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzo(zzav zzavVar) {
        float f = zzavVar.zzb;
        String str = zzfq.zza;
        zzav zzavVar2 = new zzav(Math.max(0.1f, Math.min(f, 8.0f)), Math.max(0.1f, Math.min(zzavVar.zzc, 8.0f)));
        this.zzv = zzavVar2;
        zzaa(zzavVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final zzav zzp() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzq(boolean z) {
        this.zzw = z;
        zzaa(this.zzv);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzr(zzd zzdVar) {
        if (this.zzs.equals(zzdVar)) {
            return;
        }
        this.zzs = zzdVar;
        zzZ();
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    @Nullable
    public final zzqp zzs() {
        zzrn zzrnVar = this.zzp;
        if (zzrnVar instanceof zztn) {
            return ((zztn) zzrnVar).zzg();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzt(int i2) {
        if (this.zzR) {
            if (this.zzQ != i2) {
                return;
            } else {
                this.zzR = false;
            }
        }
        if (this.zzQ != i2) {
            this.zzQ = i2;
            zzZ();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzu(zze zzeVar) {
        if (this.zzS.equals(zzeVar)) {
            return;
        }
        if (this.zzr != null) {
            int i2 = this.zzS.zza;
        }
        this.zzS = zzeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzv(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzT = audioDeviceInfo;
        zzrd zzrdVar = this.zzr;
        if (zzrdVar != null) {
            zzrdVar.zzo(audioDeviceInfo);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzw(int i2) {
        int i3 = this.zzU;
        int iZzah = zzah(i2);
        if (i3 == iZzah) {
            return;
        }
        this.zzU = iZzah;
        zzZ();
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzx(long j) {
        this.zzH = j;
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final long zzy() {
        if (!zzad()) {
            return C.TIME_UNSET;
        }
        if (this.zzn.zze()) {
            return this.zzn.zzc(this.zzr.zzj());
        }
        long jZzj = this.zzr.zzj();
        int iZzf = zzags.zzf(this.zzn.zzj().zza);
        zzgvz.zzh(iZzf != -2147483647);
        return zzfq.zzw(jZzj, 1000000L, iZzf, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzsm
    public final void zzz(int i2, int i3) {
        zzrd zzrdVar = this.zzr;
        if (zzrdVar != null) {
            zzrdVar.zzg();
        }
    }
}
