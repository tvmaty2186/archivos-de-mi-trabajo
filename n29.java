package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public interface n29 extends AutoCloseable {
    boolean N();

    void a0(int i2, String str);

    void e(int i2, long j);

    void f(int i2, byte[] bArr);

    void g(int i2);

    byte[] getBlob(int i2);

    int getColumnCount();

    String getColumnName(int i2);

    long getLong(int i2);

    boolean isNull(int i2);

    default boolean o0() {
        return getLong(0) != 0;
    }

    void reset();

    String t0(int i2);
}
