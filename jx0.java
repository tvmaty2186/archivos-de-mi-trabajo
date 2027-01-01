package defpackage;

import java.io.IOException;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.DiskLruCache;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class jx0 implements CacheRequest {
    public final DiskLruCache.Editor a;
    public final im9 b;
    public final ix0 c;
    public boolean d;
    public final /* synthetic */ kx0 e;

    public jx0(kx0 kx0Var, DiskLruCache.Editor editor) {
        this.e = kx0Var;
        this.a = editor;
        im9 im9VarNewSink = editor.newSink(1);
        this.b = im9VarNewSink;
        this.c = new ix0(kx0Var, this, im9VarNewSink);
    }

    @Override // okhttp3.internal.cache.CacheRequest
    public final void abort() {
        synchronized (this.e) {
            if (this.d) {
                return;
            }
            this.d = true;
            Util.closeQuietly(this.b);
            try {
                this.a.abort();
            } catch (IOException unused) {
            }
        }
    }

    @Override // okhttp3.internal.cache.CacheRequest
    public final im9 body() {
        return this.c;
    }
}
