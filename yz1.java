package defpackage;

import java.io.Closeable;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yz1 implements Closeable {
    public Provider a;
    public aa4 b;
    public Provider c;
    public cd3 d;
    public Provider e;
    public Provider f;
    public Provider g;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((m29) this.f.get()).close();
    }
}
