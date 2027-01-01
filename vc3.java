package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vc3 implements tj6 {
    public static final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f4377h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        mx3 mx3Var = new mx3();
        mx3Var.m = rk6.p(MimeTypes.APPLICATION_ID3);
        g = new b(mx3Var);
        mx3 mx3Var2 = new mx3();
        mx3Var2.m = rk6.p(MimeTypes.APPLICATION_SCTE35);
        f4377h = new b(mx3Var2);
    }

    public vc3(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vc3.class != obj.getClass()) {
            return false;
        }
        vc3 vc3Var = (vc3) obj;
        return this.c == vc3Var.c && this.d == vc3Var.d && Objects.equals(this.a, vc3Var.a) && this.b.equals(vc3Var.b) && Arrays.equals(this.e, vc3Var.e);
    }

    @Override // defpackage.tj6
    public final byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.e;
        }
        return null;
    }

    @Override // defpackage.tj6
    public final b getWrappedMetadataFormat() {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f4377h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    public final int hashCode() {
        if (this.f == 0) {
            String str = this.a;
            int iD = y02.d((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
            long j = this.c;
            int i2 = (iD + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.d;
            this.f = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }
}
