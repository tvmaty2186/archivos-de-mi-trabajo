package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bna {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final ve9 b;
    public volatile int c = 0;

    public bna(ve9 ve9Var, int i2) {
        this.b = ve9Var;
        this.a = i2;
    }

    public final int a(int i2) {
        ak6 ak6VarB = b();
        int iA = ak6VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ak6VarB.d;
        int i3 = iA + ak6VarB.a;
        return byteBuffer.getInt((i2 * 4) + byteBuffer.getInt(i3) + i3 + 4);
    }

    public final ak6 b() {
        ThreadLocal threadLocal = d;
        ak6 ak6Var = (ak6) threadLocal.get();
        if (ak6Var == null) {
            ak6Var = new ak6();
            threadLocal.set(ak6Var);
        }
        bk6 bk6Var = (bk6) this.b.b;
        int iA = bk6Var.a(6);
        if (iA != 0) {
            int i2 = iA + bk6Var.a;
            int i3 = (this.a * 4) + ((ByteBuffer) bk6Var.d).getInt(i2) + i2 + 4;
            int i4 = ((ByteBuffer) bk6Var.d).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) bk6Var.d;
            ak6Var.d = byteBuffer;
            if (byteBuffer != null) {
                ak6Var.a = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                ak6Var.b = i5;
                ak6Var.c = ((ByteBuffer) ak6Var.d).getShort(i5);
                return ak6Var;
            }
            ak6Var.a = 0;
            ak6Var.b = 0;
            ak6Var.c = 0;
        }
        return ak6Var;
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ak6 ak6VarB = b();
        int iA = ak6VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) ak6VarB.d).getInt(iA + ak6VarB.a) : 0));
        sb.append(", codepoints:");
        ak6 ak6VarB2 = b();
        int iA2 = ak6VarB2.a(16);
        if (iA2 != 0) {
            int i3 = iA2 + ak6VarB2.a;
            i2 = ((ByteBuffer) ak6VarB2.d).getInt(((ByteBuffer) ak6VarB2.d).getInt(i3) + i3);
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append(Integer.toHexString(a(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
