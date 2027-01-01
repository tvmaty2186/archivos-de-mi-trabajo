package defpackage;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ky3 implements im9 {

    @NotNull
    private final im9 delegate;

    public ky3(im9 im9Var) {
        im9Var.getClass();
        this.delegate = im9Var;
    }

    @ff2
    @NotNull
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final im9 m824deprecated_delegate() {
        return this.delegate;
    }

    @Override // defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.delegate.close();
    }

    @NotNull
    public final im9 delegate() {
        return this.delegate;
    }

    @Override // defpackage.im9, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // defpackage.im9
    @NotNull
    public pda timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // defpackage.im9
    public void write(bt0 bt0Var, long j) {
        bt0Var.getClass();
        this.delegate.write(bt0Var, j);
    }
}
