package defpackage;

import android.database.Cursor;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a3a extends b3a {
    public int[] d;
    public long[] e;
    public double[] f;
    public String[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[][] f24h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Cursor f25i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3a(s2a s2aVar, String str) {
        super(s2aVar, str);
        s2aVar.getClass();
        str.getClass();
        this.d = new int[0];
        this.e = new long[0];
        this.f = new double[0];
        this.g = new String[0];
        this.f24h = new byte[0][];
    }

    public static void m(Cursor cursor, int i2) {
        if (i2 < 0 || i2 >= cursor.getColumnCount()) {
            l8c.x(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.n29
    public final boolean N() {
        d();
        k();
        Cursor cursor = this.f25i;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        j2b.h("Required value was null.");
        return false;
    }

    @Override // defpackage.n29
    public final void a0(int i2, String str) {
        str.getClass();
        d();
        h(3, i2);
        this.d[i2] = 3;
        this.g[i2] = str;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.c) {
            d();
            this.d = new int[0];
            this.e = new long[0];
            this.f = new double[0];
            this.g = new String[0];
            this.f24h = new byte[0][];
            reset();
        }
        this.c = true;
    }

    @Override // defpackage.n29
    public final void e(int i2, long j) {
        d();
        h(1, i2);
        this.d[i2] = 1;
        this.e[i2] = j;
    }

    @Override // defpackage.n29
    public final void f(int i2, byte[] bArr) {
        bArr.getClass();
        d();
        h(4, i2);
        this.d[i2] = 4;
        this.f24h[i2] = bArr;
    }

    @Override // defpackage.n29
    public final void g(int i2) {
        d();
        h(5, i2);
        this.d[i2] = 5;
    }

    @Override // defpackage.n29
    public final byte[] getBlob(int i2) {
        d();
        Cursor cursorN = n();
        m(cursorN, i2);
        byte[] blob = cursorN.getBlob(i2);
        blob.getClass();
        return blob;
    }

    @Override // defpackage.n29
    public final int getColumnCount() {
        d();
        k();
        Cursor cursor = this.f25i;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.n29
    public final String getColumnName(int i2) {
        d();
        k();
        Cursor cursor = this.f25i;
        if (cursor == null) {
            j2b.h("Required value was null.");
            return null;
        }
        m(cursor, i2);
        String columnName = cursor.getColumnName(i2);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.n29
    public final long getLong(int i2) {
        d();
        Cursor cursorN = n();
        m(cursorN, i2);
        return cursorN.getLong(i2);
    }

    public final void h(int i2, int i3) {
        int i4 = i3 + 1;
        int[] iArr = this.d;
        if (iArr.length < i4) {
            this.d = Arrays.copyOf(iArr, i4);
        }
        if (i2 == 1) {
            long[] jArr = this.e;
            if (jArr.length < i4) {
                this.e = Arrays.copyOf(jArr, i4);
                return;
            }
            return;
        }
        if (i2 == 2) {
            double[] dArr = this.f;
            if (dArr.length < i4) {
                this.f = Arrays.copyOf(dArr, i4);
                return;
            }
            return;
        }
        if (i2 == 3) {
            String[] strArr = this.g;
            if (strArr.length < i4) {
                this.g = (String[]) Arrays.copyOf(strArr, i4);
                return;
            }
            return;
        }
        if (i2 != 4) {
            return;
        }
        byte[][] bArr = this.f24h;
        if (bArr.length < i4) {
            this.f24h = (byte[][]) Arrays.copyOf(bArr, i4);
        }
    }

    @Override // defpackage.n29
    public final boolean isNull(int i2) {
        d();
        Cursor cursorN = n();
        m(cursorN, i2);
        return cursorN.isNull(i2);
    }

    public final void k() {
        if (this.f25i == null) {
            this.f25i = this.a.Q(new qp9(this));
        }
    }

    public final Cursor n() {
        Cursor cursor = this.f25i;
        if (cursor != null) {
            return cursor;
        }
        l8c.x(21, "no row");
        throw null;
    }

    @Override // defpackage.b3a, defpackage.n29
    public final void reset() {
        d();
        Cursor cursor = this.f25i;
        if (cursor != null) {
            cursor.close();
        }
        this.f25i = null;
    }

    @Override // defpackage.n29
    public final String t0(int i2) {
        d();
        Cursor cursorN = n();
        m(cursorN, i2);
        String string = cursorN.getString(i2);
        string.getClass();
        return string;
    }
}
