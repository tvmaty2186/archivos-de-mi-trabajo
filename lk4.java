package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lk4 implements cha {
    public static final b f;
    public static final b g;
    public final cha a;
    public final b b;
    public b c;
    public byte[] d;
    public int e;

    static {
        mx3 mx3Var = new mx3();
        mx3Var.m = rk6.p(MimeTypes.APPLICATION_ID3);
        f = new b(mx3Var);
        mx3 mx3Var2 = new mx3();
        mx3Var2.m = rk6.p(MimeTypes.APPLICATION_EMSG);
        g = new b(mx3Var2);
    }

    public lk4(cha chaVar, int i2) {
        this.a = chaVar;
        if (i2 == 1) {
            this.b = f;
        } else {
            if (i2 != 3) {
                zg0.p(dv9.h("Unknown metadataType: ", i2));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // defpackage.cha
    public final void a(gl7 gl7Var, int i2, int i3) {
        int i4 = this.e + i2;
        byte[] bArr = this.d;
        if (bArr.length < i4) {
            this.d = Arrays.copyOf(bArr, (i4 / 2) + i4);
        }
        gl7Var.e(this.d, this.e, i2);
        this.e += i2;
    }

    @Override // defpackage.cha
    public final int b(q12 q12Var, int i2, boolean z) throws EOFException {
        int i3 = this.e + i2;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            this.d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        int i4 = q12Var.read(this.d, this.e, i2);
        if (i4 != -1) {
            this.e += i4;
            return i4;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    @Override // defpackage.cha
    public final void c(long j, int i2, int i3, int i4, aha ahaVar) {
        this.c.getClass();
        int i5 = this.e - i4;
        gl7 gl7Var = new gl7(Arrays.copyOfRange(this.d, i5 - i3, i5));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i5, bArr, 0, i4);
        this.e = i4;
        String str = this.c.n;
        b bVar = this.b;
        String str2 = bVar.n;
        String str3 = bVar.n;
        if (!Objects.equals(str, str2)) {
            if (!MimeTypes.APPLICATION_EMSG.equals(this.c.n)) {
                te6.J0("Ignoring sample for unsupported format: " + this.c.n);
                return;
            }
            vc3 vc3VarK0 = hw.k0(gl7Var);
            b wrappedMetadataFormat = vc3VarK0.getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !Objects.equals(str3, wrappedMetadataFormat.n)) {
                te6.J0("Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + vc3VarK0.getWrappedMetadataFormat());
                return;
            }
            byte[] wrappedMetadataBytes = vc3VarK0.getWrappedMetadataBytes();
            wrappedMetadataBytes.getClass();
            gl7Var = new gl7(wrappedMetadataBytes);
        }
        int iA = gl7Var.a();
        cha chaVar = this.a;
        chaVar.a(gl7Var, iA, 0);
        chaVar.c(j, i2, iA, 0, ahaVar);
    }

    @Override // defpackage.cha
    public final void d(b bVar) {
        this.c = bVar;
        this.a.d(this.b);
    }
}
