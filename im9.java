package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface im9 extends Closeable, Flushable {
    void close();

    @Override // java.io.Flushable
    void flush();

    pda timeout();

    void write(bt0 bt0Var, long j);
}
