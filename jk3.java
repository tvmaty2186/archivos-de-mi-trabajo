package defpackage;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jk3 extends ky3 {
    public final Function1 a;
    public boolean b;

    public jk3(im9 im9Var, Function1 function1) {
        super(im9Var);
        this.a = function1;
    }

    @Override // defpackage.ky3, defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        try {
            super.close();
        } catch (IOException e) {
            this.b = true;
            this.a.invoke(e);
        }
    }

    @Override // defpackage.ky3, defpackage.im9, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e) {
            this.b = true;
            this.a.invoke(e);
        }
    }

    @Override // defpackage.ky3, defpackage.im9
    public final void write(bt0 bt0Var, long j) throws EOFException {
        if (this.b) {
            bt0Var.skip(j);
            return;
        }
        try {
            super.write(bt0Var, j);
        } catch (IOException e) {
            this.b = true;
            this.a.invoke(e);
        }
    }
}
