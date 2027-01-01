package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.thrid.okio.s;
import com.mbridge.msdk.thrid.okio.t;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class h implements Closeable {
    static final Logger e = Logger.getLogger(e.class.getName());
    private final com.mbridge.msdk.thrid.okio.e a;
    private final a b;
    private final boolean c;
    final d.a d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface b {
        void a();

        void a(int i2, int i3, int i4, boolean z);

        void a(int i2, int i3, List<c> list) throws IOException;

        void a(int i2, long j);

        void a(int i2, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar);

        void a(int i2, com.mbridge.msdk.thrid.okhttp.internal.http2.b bVar, com.mbridge.msdk.thrid.okio.f fVar);

        void a(boolean z, int i2, int i3);

        void a(boolean z, int i2, int i3, List<c> list);

        void a(boolean z, int i2, com.mbridge.msdk.thrid.okio.e eVar, int i3) throws IOException;

        void a(boolean z, m mVar);
    }

    public h(com.mbridge.msdk.thrid.okio.e eVar, boolean z) {
        this.a = eVar;
        this.c = z;
        a aVar = new a(eVar);
        this.b = aVar;
        this.d = new d.a(4096, aVar);
    }

    private void b(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 < 8) {
            throw e.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i2));
        }
        if (i3 != 0) {
            throw e.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i4 = this.a.readInt();
        int i5 = this.a.readInt();
        int i6 = i2 - 8;
        com.mbridge.msdk.thrid.okhttp.internal.http2.b bVarA = com.mbridge.msdk.thrid.okhttp.internal.http2.b.a(i5);
        if (bVarA == null) {
            throw e.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i5));
        }
        com.mbridge.msdk.thrid.okio.f fVarB = com.mbridge.msdk.thrid.okio.f.e;
        if (i6 > 0) {
            fVarB = this.a.b(i6);
        }
        bVar.a(i4, bVarA, fVarB);
    }

    private void c(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i3 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar, i3);
            i2 -= 5;
        }
        bVar.a(z, i3, -1, a(a(i2, b2, s), s, b2, i3));
    }

    private void d(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 != 8) {
            throw e.b("TYPE_PING length != 8: %s", Integer.valueOf(i2));
        }
        if (i3 != 0) {
            throw e.b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.a((b2 & 1) != 0, this.a.readInt(), this.a.readInt());
    }

    private void e(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 != 5) {
            throw e.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i2));
        }
        if (i3 == 0) {
            throw e.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar, i3);
    }

    private void f(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i3 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
        bVar.a(i3, this.a.readInt() & Integer.MAX_VALUE, a(a(i2 - 4, b2, s), s, b2, i3));
    }

    private void g(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 != 4) {
            throw e.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i2));
        }
        if (i3 == 0) {
            throw e.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i4 = this.a.readInt();
        com.mbridge.msdk.thrid.okhttp.internal.http2.b bVarA = com.mbridge.msdk.thrid.okhttp.internal.http2.b.a(i4);
        if (bVarA == null) {
            throw e.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i4));
        }
        bVar.a(i3, bVarA);
    }

    private void h(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i3 != 0) {
            throw e.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i2 != 0) {
                throw e.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.a();
            return;
        }
        if (i2 % 6 != 0) {
            throw e.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i2));
        }
        m mVar = new m();
        for (int i4 = 0; i4 < i2; i4 += 6) {
            int i5 = this.a.readShort() & 65535;
            int i6 = this.a.readInt();
            if (i5 == 2) {
                if (i6 != 0 && i6 != 1) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i5 == 3) {
                i5 = 4;
            } else if (i5 != 4) {
                if (i5 == 5 && (i6 < 16384 || i6 > 16777215)) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i6));
                }
            } else {
                if (i6 < 0) {
                    throw e.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                i5 = 7;
            }
            mVar.a(i5, i6);
        }
        bVar.a(false, mVar);
    }

    private void i(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i2 != 4) {
            throw e.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i2));
        }
        long j = ((long) this.a.readInt()) & 2147483647L;
        if (j == 0) {
            throw e.b("windowSizeIncrement was 0", Long.valueOf(j));
        }
        bVar.a(i3, j);
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.a.e(9L);
            int iA = a(this.a);
            if (iA < 0 || iA > 16384) {
                throw e.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
            }
            byte b2 = (byte) (this.a.readByte() & 255);
            if (z && b2 != 4) {
                throw e.b("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
            }
            byte b3 = (byte) (this.a.readByte() & 255);
            int i2 = this.a.readInt() & Integer.MAX_VALUE;
            Logger logger = e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, i2, iA, b2, b3));
            }
            switch (b2) {
                case 0:
                    a(bVar, iA, b3, i2);
                    return true;
                case 1:
                    c(bVar, iA, b3, i2);
                    return true;
                case 2:
                    e(bVar, iA, b3, i2);
                    return true;
                case 3:
                    g(bVar, iA, b3, i2);
                    return true;
                case 4:
                    h(bVar, iA, b3, i2);
                    return true;
                case 5:
                    f(bVar, iA, b3, i2);
                    return true;
                case 6:
                    d(bVar, iA, b3, i2);
                    return true;
                case 7:
                    b(bVar, iA, b3, i2);
                    return true;
                case 8:
                    i(bVar, iA, b3, i2);
                    return true;
                default:
                    this.a.skip(iA);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a implements s {
        private final com.mbridge.msdk.thrid.okio.e a;
        int b;
        byte c;
        int d;
        int e;
        short f;

        public a(com.mbridge.msdk.thrid.okio.e eVar) {
            this.a = eVar;
        }

        private void d() throws IOException {
            int i2 = this.d;
            int iA = h.a(this.a);
            this.e = iA;
            this.b = iA;
            byte b = (byte) (this.a.readByte() & 255);
            this.c = (byte) (this.a.readByte() & 255);
            Logger logger = h.e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.a(true, this.d, this.b, b, this.c));
            }
            int i3 = this.a.readInt() & Integer.MAX_VALUE;
            this.d = i3;
            if (b != 9) {
                throw e.b("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            }
            if (i3 != i2) {
                throw e.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            while (true) {
                int i2 = this.e;
                com.mbridge.msdk.thrid.okio.e eVar = this.a;
                if (i2 != 0) {
                    long jB = eVar.b(cVar, Math.min(j, i2));
                    if (jB == -1) {
                        return -1L;
                    }
                    this.e = (int) (((long) this.e) - jB);
                    return jB;
                }
                eVar.skip(this.f);
                this.f = (short) 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                d();
            }
        }

        @Override // com.mbridge.msdk.thrid.okio.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.mbridge.msdk.thrid.okio.s
        public t b() {
            return this.a.b();
        }
    }

    public void a(b bVar) throws IOException {
        if (this.c) {
            if (!a(true, bVar)) {
                throw e.b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        com.mbridge.msdk.thrid.okio.e eVar = this.a;
        com.mbridge.msdk.thrid.okio.f fVar = e.a;
        com.mbridge.msdk.thrid.okio.f fVarB = eVar.b(fVar.j());
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(com.mbridge.msdk.thrid.okhttp.internal.c.a("<< CONNECTION %s", fVarB.g()));
        }
        if (!fVar.equals(fVarB)) {
            throw e.b("Expected a connection header but was %s", fVarB.m());
        }
    }

    private List<c> a(int i2, short s, byte b2, int i3) throws IOException {
        a aVar = this.b;
        aVar.e = i2;
        aVar.b = i2;
        aVar.f = s;
        aVar.c = b2;
        aVar.d = i3;
        this.d.f();
        return this.d.c();
    }

    private void a(b bVar, int i2, byte b2, int i3) throws IOException {
        if (i3 == 0) {
            throw e.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) == 0) {
            short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
            bVar.a(z, i3, this.a, a(i2, b2, s));
            this.a.skip(s);
            return;
        }
        throw e.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
    }

    private void a(b bVar, int i2) throws IOException {
        int i3 = this.a.readInt();
        bVar.a(i2, i3 & Integer.MAX_VALUE, (this.a.readByte() & 255) + 1, (Integer.MIN_VALUE & i3) != 0);
    }

    public static int a(com.mbridge.msdk.thrid.okio.e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    public static int a(int i2, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i2--;
        }
        if (s <= i2) {
            return (short) (i2 - s);
        }
        throw e.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i2));
    }
}
