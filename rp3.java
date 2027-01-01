package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rp3 implements ci3 {
    public gi3 e;
    public dha f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Metadata f4064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public wp3 f4065i;
    public int j;
    public int k;
    public pp3 l;
    public int m;
    public long n;
    public final byte[] a = new byte[42];
    public final hl7 b = new hl7(new byte[32768], 0);
    public final boolean c = false;
    public final sp3 d = new sp3(1);
    public int g = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [boolean, byte, int] */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        int i2;
        int i3;
        int i4;
        wp3 wp3Var;
        n99 oa0Var;
        long j;
        long j2;
        boolean zH;
        int i5 = this.g;
        int i6 = 1;
        boolean z = false;
        if (i5 == 0) {
            boolean z2 = !this.c;
            ((z72) ei3Var).f = 0;
            z72 z72Var = (z72) ei3Var;
            long peekPosition = z72Var.getPeekPosition();
            Metadata metadataL = qhc.L(ei3Var, z2);
            z72Var.skipFully((int) (z72Var.getPeekPosition() - peekPosition));
            this.f4064h = metadataL;
            this.g = 1;
            return 0;
        }
        byte[] bArr = this.a;
        if (i5 == 1) {
            ((z72) ei3Var).peekFully(bArr, 0, bArr.length, false);
            ((z72) ei3Var).f = 0;
            this.g = 2;
            return 0;
        }
        int i7 = 24;
        int i8 = 3;
        if (i5 == 2) {
            byte[] bArr2 = new byte[4];
            ((z72) ei3Var).readFully(bArr2, 0, 4, false);
            if (((((long) bArr2[3]) & 255) | ((((long) bArr2[0]) & 255) << 24) | ((((long) bArr2[1]) & 255) << 16) | ((((long) bArr2[2]) & 255) << 8)) != 1716281667) {
                throw ParserException.createForMalformedContainer("Failed to read FLAC stream marker.", null);
            }
            this.g = 3;
            return 0;
        }
        int i9 = 7;
        if (i5 == 3) {
            ?? r15 = 0;
            wp3 wp3Var2 = this.f4065i;
            while (!z) {
                ((z72) ei3Var).f = r15;
                byte[] bArr3 = new byte[4];
                b31 b31Var = new b31(bArr3, 4, i8, (byte) r15);
                z72 z72Var2 = (z72) ei3Var;
                z72Var2.peekFully(bArr3, r15, 4, r15);
                boolean zH2 = b31Var.h();
                int i10 = b31Var.i(i9);
                int i11 = b31Var.i(i7) + 4;
                if (i10 == 0) {
                    byte[] bArr4 = new byte[38];
                    z72Var2.readFully(bArr4, r15, 38, r15);
                    wp3Var2 = new wp3(bArr4, 4, i6);
                    i2 = i6;
                    i3 = i7;
                    i4 = i8;
                } else {
                    if (wp3Var2 == null) {
                        gx8.c();
                        return 0;
                    }
                    Metadata metadata = (Metadata) wp3Var2.m;
                    if (i10 == i8) {
                        hl7 hl7Var = new hl7(i11);
                        z72Var2.readFully(hl7Var.a, r15, i11, r15);
                        i3 = i7;
                        i2 = i6;
                        wp3Var = new wp3(wp3Var2.b, wp3Var2.c, wp3Var2.d, wp3Var2.e, wp3Var2.f, wp3Var2.f4508h, wp3Var2.f4509i, wp3Var2.k, qhc.N(hl7Var), (Metadata) wp3Var2.m);
                        i4 = i8;
                    } else {
                        i2 = i6;
                        i3 = i7;
                        if (i10 == 4) {
                            hl7 hl7Var2 = new hl7(i11);
                            z72Var2.readFully(hl7Var2.a, 0, i11, false);
                            hl7Var2.B(4);
                            Metadata metadataA = ajb.a(Arrays.asList((String[]) ajb.b(hl7Var2, false, false).b));
                            if (metadata != null) {
                                metadataA = metadata.copyWithAppendedEntriesFrom(metadataA);
                            }
                            wp3Var = new wp3(wp3Var2.b, wp3Var2.c, wp3Var2.d, wp3Var2.e, wp3Var2.f, wp3Var2.f4508h, wp3Var2.f4509i, wp3Var2.k, (j72) wp3Var2.l, metadataA);
                            i4 = i8;
                        } else {
                            int i12 = i8;
                            if (i10 == 6) {
                                hl7 hl7Var3 = new hl7(i11);
                                z72Var2.readFully(hl7Var3.a, 0, i11, false);
                                hl7Var3.B(4);
                                Metadata metadata2 = new Metadata(ImmutableList.of(PictureFrame.fromPictureBlock(hl7Var3)));
                                if (metadata != null) {
                                    metadata2 = metadata.copyWithAppendedEntriesFrom(metadata2);
                                }
                                i4 = i12;
                                wp3Var = new wp3(wp3Var2.b, wp3Var2.c, wp3Var2.d, wp3Var2.e, wp3Var2.f, wp3Var2.f4508h, wp3Var2.f4509i, wp3Var2.k, (j72) wp3Var2.l, metadata2);
                            } else {
                                i4 = i12;
                                z72Var2.skipFully(i11);
                            }
                        }
                    }
                    wp3Var2 = wp3Var;
                }
                int i13 = iya.a;
                this.f4065i = wp3Var2;
                i8 = i4;
                z = zH2;
                i7 = i3;
                i6 = i2;
                i9 = 7;
                r15 = 0;
            }
            this.f4065i.getClass();
            this.j = Math.max(this.f4065i.d, 6);
            dha dhaVar = this.f;
            int i14 = iya.a;
            dhaVar.b(this.f4065i.d(bArr, this.f4064h));
            this.g = 4;
            return 0;
        }
        long j3 = 0;
        if (i5 == 4) {
            ((z72) ei3Var).f = 0;
            byte[] bArr5 = new byte[2];
            z72 z72Var3 = (z72) ei3Var;
            z72Var3.peekFully(bArr5, 0, 2, false);
            int i15 = (bArr5[1] & 255) | ((bArr5[0] & 255) << 8);
            if ((i15 >> 2) != 16382) {
                z72Var3.f = 0;
                throw ParserException.createForMalformedContainer("First frame does not start with sync code.", null);
            }
            z72Var3.f = 0;
            this.k = i15;
            gi3 gi3Var = this.e;
            int i16 = iya.a;
            long j4 = z72Var3.d;
            long j5 = z72Var3.c;
            this.f4065i.getClass();
            wp3 wp3Var3 = this.f4065i;
            if (((j72) wp3Var3.l) != null) {
                oa0Var = new oa0(wp3Var3, j4, 1);
            } else if (j5 == -1 || wp3Var3.k <= 0) {
                oa0Var = new oa0(wp3Var3.c());
            } else {
                int i17 = this.k;
                int i18 = wp3Var3.d;
                l52 l52Var = new l52(wp3Var3, 29);
                np3 np3Var = new np3(wp3Var3, i17);
                long jC = wp3Var3.c();
                long j6 = wp3Var3.k;
                int i19 = wp3Var3.e;
                if (i19 > 0) {
                    j = ((((long) i19) + ((long) i18)) / 2) + 1;
                } else {
                    int i20 = wp3Var3.b;
                    j = (((((i20 != wp3Var3.c || i20 <= 0) ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : i20) * ((long) wp3Var3.f4508h)) * ((long) wp3Var3.f4509i)) / 8) + 64;
                }
                pp3 pp3Var = new pp3(l52Var, np3Var, jC, j6, j4, j5, j, Math.max(6, i18));
                this.l = pp3Var;
                oa0Var = (il0) pp3Var.c;
            }
            gi3Var.h(oa0Var);
            this.g = 5;
            return 0;
        }
        if (i5 != 5) {
            g0.e();
            return 0;
        }
        this.f.getClass();
        this.f4065i.getClass();
        pp3 pp3Var2 = this.l;
        if (pp3Var2 != null && ((jl0) pp3Var2.e) != null) {
            return pp3Var2.u(ei3Var, sp3Var);
        }
        if (this.n == -1) {
            wp3 wp3Var4 = this.f4065i;
            ((z72) ei3Var).f = 0;
            z72 z72Var4 = (z72) ei3Var;
            z72Var4.c(1, false);
            byte[] bArr6 = new byte[1];
            z72Var4.peekFully(bArr6, 0, 1, false);
            boolean z3 = (bArr6[0] & 1) == 1;
            z72Var4.c(2, false);
            i9 = z3 ? 7 : 6;
            hl7 hl7Var4 = new hl7(i9);
            byte[] bArr7 = hl7Var4.a;
            int i21 = 0;
            while (i21 < i9) {
                int iA = z72Var4.a(i21, i9 - i21, bArr7);
                if (iA == -1) {
                    break;
                }
                i21 += iA;
            }
            hl7Var4.z(i21);
            z72Var4.f = 0;
            try {
                long jW = hl7Var4.w();
                if (!z3) {
                    jW *= (long) wp3Var4.c;
                }
                j3 = jW;
            } catch (NumberFormatException unused) {
                i6 = 0;
            }
            long j7 = j3;
            if (i6 == 0) {
                throw ParserException.createForMalformedContainer(null, null);
            }
            this.n = j7;
        } else {
            hl7 hl7Var5 = this.b;
            int i22 = hl7Var5.c;
            if (i22 < 32768) {
                int i23 = ((z72) ei3Var).read(hl7Var5.a, i22, 32768 - i22);
                i6 = i23 != -1 ? 0 : 1;
                if (i6 == 0) {
                    hl7Var5.z(i22 + i23);
                } else if (hl7Var5.a() == 0) {
                    long j8 = this.n * 1000000;
                    wp3 wp3Var5 = this.f4065i;
                    int i24 = iya.a;
                    this.f.c(j8 / ((long) wp3Var5.f), 1, this.m, 0, null);
                    return -1;
                }
            } else {
                i6 = 0;
            }
            int i25 = hl7Var5.b;
            int i26 = this.m;
            int i27 = this.j;
            if (i26 < i27) {
                hl7Var5.B(Math.min(i27 - i26, hl7Var5.a()));
            }
            this.f4065i.getClass();
            int i28 = hl7Var5.b;
            while (true) {
                int i29 = hl7Var5.c - 16;
                sp3 sp3Var2 = this.d;
                if (i28 > i29) {
                    if (i6 != 0) {
                        while (true) {
                            int i30 = hl7Var5.c;
                            if (i28 <= i30 - this.j) {
                                hl7Var5.A(i28);
                                try {
                                    zH = yzb.h(hl7Var5, this.f4065i, this.k, sp3Var2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    zH = false;
                                }
                                if (hl7Var5.b > hl7Var5.c) {
                                    zH = false;
                                }
                                if (zH) {
                                    hl7Var5.A(i28);
                                    j2 = sp3Var2.b;
                                    break;
                                }
                                i28++;
                            } else {
                                hl7Var5.A(i30);
                            }
                        }
                    } else {
                        hl7Var5.A(i28);
                    }
                    j2 = -1;
                    break;
                }
                hl7Var5.A(i28);
                if (yzb.h(hl7Var5, this.f4065i, this.k, sp3Var2)) {
                    hl7Var5.A(i28);
                    j2 = sp3Var2.b;
                    break;
                }
                i28++;
            }
            int i31 = hl7Var5.b - i25;
            hl7Var5.A(i25);
            this.f.d(i31, hl7Var5);
            int i32 = this.m + i31;
            this.m = i32;
            if (j2 != -1) {
                long j9 = this.n * 1000000;
                wp3 wp3Var6 = this.f4065i;
                int i33 = iya.a;
                this.f.c(j9 / ((long) wp3Var6.f), 1, i32, 0, null);
                this.m = 0;
                this.n = j2;
            }
            if (hl7Var5.a() < 16) {
                int iA2 = hl7Var5.a();
                byte[] bArr8 = hl7Var5.a;
                System.arraycopy(bArr8, hl7Var5.b, bArr8, 0, iA2);
                hl7Var5.A(0);
                hl7Var5.z(iA2);
            }
        }
        return 0;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.e = gi3Var;
        this.f = gi3Var.mo564track(0, 1);
        gi3Var.endTracks();
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        qhc.L(ei3Var, false);
        byte[] bArr = new byte[4];
        ((z72) ei3Var).peekFully(bArr, 0, 4, false);
        return ((((long) bArr[3]) & 255) | ((((((long) bArr[0]) & 255) << 24) | ((((long) bArr[1]) & 255) << 16)) | ((((long) bArr[2]) & 255) << 8))) == 1716281667;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            pp3 pp3Var = this.l;
            if (pp3Var != null) {
                pp3Var.C(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.x(0);
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
