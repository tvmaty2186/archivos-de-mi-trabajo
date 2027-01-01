package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wc4 implements fq9 {
    public byte a;
    public final in8 b;
    public final Inflater c;
    public final mx4 d;
    public final CRC32 e;

    public wc4(fq9 fq9Var) {
        fq9Var.getClass();
        in8 in8Var = new in8(fq9Var);
        this.b = in8Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new mx4(in8Var, inflater);
        this.e = new CRC32();
    }

    public static void a(String str, int i2, int i3) throws IOException {
        if (i3 != i2) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i3), Integer.valueOf(i2)}, 3)));
        }
    }

    public final void b(long j, bt0 bt0Var, long j2) {
        ba9 ba9Var = bt0Var.a;
        ba9Var.getClass();
        while (true) {
            int i2 = ba9Var.c;
            int i3 = ba9Var.b;
            if (j < i2 - i3) {
                break;
            }
            j -= (long) (i2 - i3);
            ba9Var = ba9Var.f;
            ba9Var.getClass();
        }
        while (j2 > 0) {
            int i4 = (int) (((long) ba9Var.b) + j);
            int iMin = (int) Math.min(ba9Var.c - i4, j2);
            this.e.update(ba9Var.a, i4, iMin);
            j2 -= (long) iMin;
            ba9Var = ba9Var.f;
            ba9Var.getClass();
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    @Override // defpackage.fq9
    public final long read(bt0 bt0Var, long j) throws IOException {
        wc4 wc4Var = this;
        bt0Var.getClass();
        if (j < 0) {
            gha.i(y02.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b = wc4Var.a;
        CRC32 crc32 = wc4Var.e;
        in8 in8Var = wc4Var.b;
        if (b == 0) {
            in8Var.require(10L);
            bt0 bt0Var2 = in8Var.b;
            byte bR = bt0Var2.r(3L);
            boolean z = ((bR >> 1) & 1) == 1;
            if (z) {
                wc4Var.b(0L, bt0Var2, 10L);
            }
            a("ID1ID2", 8075, in8Var.readShort());
            in8Var.skip(8L);
            if (((bR >> 2) & 1) == 1) {
                in8Var.require(2L);
                if (z) {
                    b(0L, bt0Var2, 2L);
                }
                long shortLe = bt0Var2.readShortLe() & 65535;
                in8Var.require(shortLe);
                if (z) {
                    b(0L, bt0Var2, shortLe);
                }
                in8Var.skip(shortLe);
            }
            if (((bR >> 3) & 1) == 1) {
                long jIndexOf = in8Var.indexOf((byte) 0, 0L, Long.MAX_VALUE);
                if (jIndexOf == -1) {
                    zg0.g();
                    return 0L;
                }
                if (z) {
                    b(0L, bt0Var2, jIndexOf + 1);
                }
                in8Var.skip(jIndexOf + 1);
            }
            if (((bR >> 4) & 1) == 1) {
                long jIndexOf2 = in8Var.indexOf((byte) 0, 0L, Long.MAX_VALUE);
                if (jIndexOf2 == -1) {
                    zg0.g();
                    return 0L;
                }
                if (z) {
                    wc4Var = this;
                    wc4Var.b(0L, bt0Var2, jIndexOf2 + 1);
                } else {
                    wc4Var = this;
                }
                in8Var.skip(jIndexOf2 + 1);
            } else {
                wc4Var = this;
            }
            if (z) {
                a("FHCRC", in8Var.readShortLe(), (short) crc32.getValue());
                crc32.reset();
            }
            wc4Var.a = (byte) 1;
        }
        if (wc4Var.a == 1) {
            long j2 = bt0Var.b;
            long j3 = wc4Var.d.read(bt0Var, j);
            if (j3 != -1) {
                wc4Var.b(j2, bt0Var, j3);
                return j3;
            }
            wc4Var.a = (byte) 2;
        }
        if (wc4Var.a == 2) {
            a("CRC", in8Var.readIntLe(), (int) crc32.getValue());
            a("ISIZE", in8Var.readIntLe(), (int) wc4Var.c.getBytesWritten());
            wc4Var.a = (byte) 3;
            if (!in8Var.exhausted()) {
                ho3.h("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        return this.b.a.timeout();
    }
}
