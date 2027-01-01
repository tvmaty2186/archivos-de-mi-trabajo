package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h93 implements q94 {
    public volatile Object a;
    public final Object b;

    public h93() {
        this.b = new AtomicBoolean(false);
    }

    public jv2 a() {
        if (((jv2) this.a) == null) {
            synchronized (this) {
                try {
                    if (((jv2) this.a) == null) {
                        e61 e61Var = (e61) this.b;
                        b72 b72Var = (b72) e61Var.c;
                        String str = (String) b72Var.c;
                        File cacheDir = ((Context) b72Var.b).getCacheDir();
                        dw2 dw2Var = null;
                        File file = cacheDir == null ? null : new File(cacheDir, str);
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            dw2Var = new dw2(file, e61Var.b);
                        }
                        this.a = dw2Var;
                    }
                    if (((jv2) this.a) == null) {
                        this.a = new lv2();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (jv2) this.a;
    }

    @Override // defpackage.q94
    public Object get() {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        Object obj = ((q94) this.b).get();
                        in7.q(obj, "Argument must not be null");
                        this.a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    public /* synthetic */ h93(Object obj) {
        this.b = obj;
    }
}
