package com.google.android.gms.internal.fido;

import defpackage.dv9;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.zg0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhs implements Closeable {
    private final InputStream zza;
    private zzhr zzb;
    private final byte[] zzc = new byte[8];
    private final zzht zzd = zzht.zza();

    public zzhs(InputStream inputStream) {
        this.zza = inputStream;
    }

    private final long zzh() throws IOException {
        byte bZza = this.zzb.zza();
        zzhr zzhrVar = this.zzb;
        if (bZza < 24) {
            long jZza = zzhrVar.zza();
            this.zzb = null;
            return jZza;
        }
        if (zzhrVar.zza() == 24) {
            int i2 = this.zza.read();
            if (i2 != -1) {
                this.zzb = null;
                return ((long) i2) & 255;
            }
            zg0.g();
            return 0L;
        }
        if (this.zzb.zza() == 25) {
            zzk(this.zzc, 2);
            byte[] bArr = this.zzc;
            return ((((long) bArr[0]) & 255) << 8) | (((long) bArr[1]) & 255);
        }
        if (this.zzb.zza() == 26) {
            zzk(this.zzc, 4);
            byte[] bArr2 = this.zzc;
            return ((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | ((((long) bArr2[2]) & 255) << 8) | (((long) bArr2[3]) & 255);
        }
        if (this.zzb.zza() != 27) {
            ho3.h(jl5.e(this.zzb.zza(), this.zzb.zzc(), "invalid additional information ", " for major type "));
            return 0L;
        }
        zzk(this.zzc, 8);
        byte[] bArr3 = this.zzc;
        return ((bArr3[0] & 255) << 56) | ((bArr3[1] & 255) << 48) | ((bArr3[2] & 255) << 40) | ((bArr3[3] & 255) << 32) | ((bArr3[4] & 255) << 24) | ((bArr3[5] & 255) << 16) | ((bArr3[6] & 255) << 8) | (bArr3[7] & 255);
    }

    private final void zzi() throws IOException {
        zzd();
        if (this.zzb.zza() != 31) {
            return;
        }
        j2b.h(dv9.h("expected definite length but found ", this.zzb.zza()));
    }

    private final void zzj(byte b) throws IOException {
        zzd();
        if (this.zzb.zzb() == b) {
            return;
        }
        j2b.h(jl5.e((b >> 5) & 7, this.zzb.zzc(), "expected major type ", " but found "));
    }

    private final void zzk(byte[] bArr, int i2) throws IOException {
        int i3 = 0;
        while (i3 != i2) {
            int i4 = this.zza.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                zg0.g();
                return;
            }
            i3 += i4;
        }
        this.zzb = null;
    }

    private final byte[] zzl() throws IOException {
        zzi();
        long jZzh = zzh();
        if (jZzh < 0 || jZzh > 2147483647L) {
            zg0.v("the maximum supported byte/text string length is 2147483647 bytes");
            return null;
        }
        if (this.zza.available() < jZzh) {
            zg0.g();
            return null;
        }
        int i2 = (int) jZzh;
        byte[] bArr = new byte[i2];
        zzk(bArr, i2);
        return bArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
        this.zzd.zzb();
    }

    public final long zza() throws IOException {
        zzj((byte) -128);
        zzi();
        long jZzh = zzh();
        if (jZzh < 0) {
            zg0.v("the maximum supported array length is 9223372036854775807");
            return 0L;
        }
        if (jZzh > 0) {
            this.zzd.zzg(jZzh);
        }
        return jZzh;
    }

    public final long zzb() throws IOException {
        boolean z;
        zzd();
        if (this.zzb.zzb() == 0) {
            z = true;
        } else {
            if (this.zzb.zzb() != 32) {
                j2b.h(dv9.h("expected major type 0 or 1 but found ", this.zzb.zzc()));
                return 0L;
            }
            z = false;
        }
        long jZzh = zzh();
        if (jZzh >= 0) {
            return z ? jZzh : ~jZzh;
        }
        zg0.v("the maximum supported unsigned/negative integer is 9223372036854775807");
        return 0L;
    }

    public final long zzc() throws IOException {
        zzj((byte) -96);
        zzi();
        long jZzh = zzh();
        if (jZzh < 0 || jZzh > 4611686018427387903L) {
            zg0.v("the maximum supported map length is 4611686018427387903L");
            return 0L;
        }
        if (jZzh > 0) {
            this.zzd.zzg(jZzh + jZzh);
        }
        return jZzh;
    }

    public final zzhr zzd() throws IOException {
        if (this.zzb == null) {
            int i2 = this.zza.read();
            if (i2 == -1) {
                this.zzd.zzb();
                return null;
            }
            zzhr zzhrVar = new zzhr(i2);
            this.zzb = zzhrVar;
            byte bZzb = zzhrVar.zzb();
            if (bZzb == -128 || bZzb == -96 || bZzb == -64) {
                this.zzd.zzd();
                this.zzd.zzf();
            } else {
                if (bZzb != -32) {
                    if (bZzb != 0 && bZzb != 32) {
                        if (bZzb == 64) {
                            this.zzd.zze(-1L);
                        } else {
                            if (bZzb != 96) {
                                j2b.h(dv9.h("invalid major type: ", this.zzb.zzc()));
                                return null;
                            }
                            this.zzd.zze(-2L);
                        }
                    }
                    this.zzd.zzf();
                } else if (this.zzb.zza() == 31) {
                    this.zzd.zzc();
                }
                this.zzd.zzd();
                this.zzd.zzf();
            }
        }
        return this.zzb;
    }

    public final String zze() throws IOException {
        zzj((byte) 96);
        return new String(zzl(), StandardCharsets.UTF_8);
    }

    public final boolean zzf() throws IOException {
        zzj((byte) -32);
        if (this.zzb.zza() > 24) {
            j2b.h("expected simple value");
            return false;
        }
        int iZzh = (int) zzh();
        if (iZzh == 20) {
            return false;
        }
        if (iZzh == 21) {
            return true;
        }
        j2b.h("expected FALSE or TRUE");
        return false;
    }

    public final byte[] zzg() throws IOException {
        zzj((byte) 64);
        return zzl();
    }
}
