package defpackage;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uq6 extends tu8 {
    public static final cg6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final cg6 f4312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f4313i;
    public static final byte[] j;
    public static final byte[] k;
    public final ByteString c;
    public final List d;
    public final cg6 e;
    public long f;

    static {
        Pattern pattern = cg6.e;
        g = xz8.E("multipart/mixed");
        xz8.E("multipart/alternative");
        xz8.E("multipart/digest");
        xz8.E("multipart/parallel");
        f4312h = xz8.E("multipart/form-data");
        f4313i = new byte[]{58, 32};
        j = new byte[]{13, 10};
        k = new byte[]{45, 45};
    }

    public uq6(ByteString byteString, cg6 cg6Var, List list) {
        byteString.getClass();
        cg6Var.getClass();
        list.getClass();
        this.c = byteString;
        this.d = list;
        Pattern pattern = cg6.e;
        this.e = xz8.E(cg6Var + "; boundary=" + byteString.utf8());
        this.f = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a(kt0 kt0Var, boolean z) throws EOFException {
        bt0 bt0Var;
        kt0 bt0Var2;
        if (z) {
            bt0Var2 = new bt0();
            bt0Var = bt0Var2;
        } else {
            bt0Var = 0;
            bt0Var2 = kt0Var;
        }
        List list = this.d;
        int size = list.size();
        long j2 = 0;
        int i2 = 0;
        while (true) {
            ByteString byteString = this.c;
            byte[] bArr = k;
            byte[] bArr2 = j;
            if (i2 >= size) {
                bt0Var2.getClass();
                bt0Var2.write(bArr);
                bt0Var2.J(byteString);
                bt0Var2.write(bArr);
                bt0Var2.write(bArr2);
                if (!z) {
                    return j2;
                }
                bt0Var.getClass();
                long j3 = j2 + bt0Var.b;
                bt0Var.k();
                return j3;
            }
            tq6 tq6Var = (tq6) list.get(i2);
            zh4 zh4Var = tq6Var.a;
            tu8 tu8Var = tq6Var.b;
            bt0Var2.getClass();
            bt0Var2.write(bArr);
            bt0Var2.J(byteString);
            bt0Var2.write(bArr2);
            if (zh4Var != null) {
                int size2 = zh4Var.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    bt0Var2.writeUtf8(zh4Var.e(i3)).write(f4313i).writeUtf8(zh4Var.l(i3)).write(bArr2);
                }
            }
            cg6 cg6VarContentType = tu8Var.contentType();
            if (cg6VarContentType != null) {
                bt0Var2.writeUtf8("Content-Type: ").writeUtf8(cg6VarContentType.a).write(bArr2);
            }
            long jContentLength = tu8Var.contentLength();
            if (jContentLength != -1) {
                bt0Var2.writeUtf8("Content-Length: ").writeDecimalLong(jContentLength).write(bArr2);
            } else if (z) {
                bt0Var.getClass();
                bt0Var.k();
                return -1L;
            }
            bt0Var2.write(bArr2);
            if (z) {
                j2 += jContentLength;
            } else {
                tu8Var.writeTo(bt0Var2);
            }
            bt0Var2.write(bArr2);
            i2++;
        }
    }

    @Override // defpackage.tu8
    public final long contentLength() throws EOFException {
        long j2 = this.f;
        if (j2 != -1) {
            return j2;
        }
        long jA = a(null, true);
        this.f = jA;
        return jA;
    }

    @Override // defpackage.tu8
    public final cg6 contentType() {
        return this.e;
    }

    @Override // defpackage.tu8
    public final void writeTo(kt0 kt0Var) throws EOFException {
        kt0Var.getClass();
        a(kt0Var, false);
    }
}
