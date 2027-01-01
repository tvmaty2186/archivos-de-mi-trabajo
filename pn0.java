package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class pn0 implements im9 {
    @Override // defpackage.im9
    public final pda timeout() {
        return pda.NONE;
    }

    @Override // defpackage.im9
    public final void write(bt0 bt0Var, long j) throws EOFException {
        bt0Var.getClass();
        bt0Var.skip(j);
    }

    @Override // defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    @Override // defpackage.im9, java.io.Flushable
    public final void flush() {
    }
}
