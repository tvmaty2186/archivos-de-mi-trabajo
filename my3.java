package defpackage;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class my3 implements fq9 {

    @NotNull
    private final fq9 delegate;

    public my3(fq9 fq9Var) {
        fq9Var.getClass();
        this.delegate = fq9Var;
    }

    @ff2
    @NotNull
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final fq9 m826deprecated_delegate() {
        return this.delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    @NotNull
    public final fq9 delegate() {
        return this.delegate;
    }

    @Override // defpackage.fq9
    public long read(@NotNull bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        return this.delegate.read(bt0Var, j);
    }

    @Override // defpackage.fq9, defpackage.im9
    @NotNull
    public pda timeout() {
        return this.delegate.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
