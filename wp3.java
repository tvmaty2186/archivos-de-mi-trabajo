package defpackage;

import com.google.android.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wp3 {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4509i;
    public final int j;
    public final long k;
    public final Object l;
    public final Object m;

    public wp3(byte[] bArr, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                b31 b31Var = new b31(bArr, bArr.length, 3, (byte) 0);
                b31Var.q(i2 * 8);
                this.b = b31Var.i(16);
                this.c = b31Var.i(16);
                this.d = b31Var.i(24);
                this.e = b31Var.i(24);
                int i4 = b31Var.i(20);
                this.f = i4;
                this.g = g(i4);
                this.f4508h = b31Var.i(3) + 1;
                int i5 = b31Var.i(5) + 1;
                this.f4509i = i5;
                this.j = b(i5);
                int i6 = b31Var.i(4);
                int i7 = b31Var.i(32);
                int i8 = iya.a;
                this.k = ((((long) i6) & 4294967295L) << 32) | (((long) i7) & 4294967295L);
                this.l = null;
                this.m = null;
                break;
            default:
                b31 b31Var2 = new b31(bArr, bArr.length, 2, (byte) 0);
                b31Var2.q(i2 * 8);
                this.b = b31Var2.i(16);
                this.c = b31Var2.i(16);
                this.d = b31Var2.i(24);
                this.e = b31Var2.i(24);
                int i9 = b31Var2.i(20);
                this.f = i9;
                this.g = f(i9);
                this.f4508h = b31Var2.i(3) + 1;
                int i10 = b31Var2.i(5) + 1;
                this.f4509i = i10;
                this.j = a(i10);
                this.k = b31Var2.k(36);
                this.l = null;
                this.m = null;
                break;
        }
    }

    public static int a(int i2) {
        if (i2 == 8) {
            return 1;
        }
        if (i2 == 12) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 20) {
            return 5;
        }
        if (i2 != 24) {
            return i2 != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int b(int i2) {
        if (i2 == 8) {
            return 1;
        }
        if (i2 == 12) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 != 20) {
            return i2 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int f(int i2) {
        switch (i2) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public static int g(int i2) {
        switch (i2) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long c() {
        switch (this.a) {
            case 0:
                long j = this.k;
                return j == 0 ? C.TIME_UNSET : (j * 1000000) / ((long) this.f);
            default:
                long j2 = this.k;
                return j2 == 0 ? C.TIME_UNSET : (j2 * 1000000) / ((long) this.f);
        }
    }

    public ox3 d(byte[] bArr, Metadata metadata) {
        bArr[4] = -128;
        int i2 = this.e;
        if (i2 <= 0) {
            i2 = -1;
        }
        Metadata metadata2 = (Metadata) this.m;
        if (metadata2 != null) {
            metadata = metadata2.copyWithAppendedEntriesFrom(metadata);
        }
        nx3 nx3Var = new nx3();
        nx3Var.k = MimeTypes.AUDIO_FLAC;
        nx3Var.l = i2;
        nx3Var.x = this.f4508h;
        nx3Var.y = this.f;
        nx3Var.m = Collections.singletonList(bArr);
        nx3Var.f3763i = metadata;
        return new ox3(nx3Var);
    }

    public b e(byte[] bArr, uj6 uj6Var) {
        bArr[4] = -128;
        int i2 = this.e;
        if (i2 <= 0) {
            i2 = -1;
        }
        uj6 uj6Var2 = (uj6) this.m;
        if (uj6Var2 != null) {
            uj6Var = uj6Var2.b(uj6Var);
        }
        mx3 mx3Var = new mx3();
        mx3Var.m = rk6.p(MimeTypes.AUDIO_FLAC);
        mx3Var.n = i2;
        mx3Var.C = this.f4508h;
        mx3Var.D = this.f;
        mx3Var.E = jya.A(this.f4509i);
        mx3Var.p = Collections.singletonList(bArr);
        mx3Var.k = uj6Var;
        return new b(mx3Var);
    }

    public wp3(int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, j72 j72Var, Metadata metadata) {
        this.a = 1;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = g(i6);
        this.f4508h = i7;
        this.f4509i = i8;
        this.j = b(i8);
        this.k = j;
        this.l = j72Var;
        this.m = metadata;
    }

    public wp3(int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, b72 b72Var, uj6 uj6Var) {
        this.a = 0;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = f(i6);
        this.f4508h = i7;
        this.f4509i = i8;
        this.j = a(i8);
        this.k = j;
        this.l = b72Var;
        this.m = uj6Var;
    }
}
