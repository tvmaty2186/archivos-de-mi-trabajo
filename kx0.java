package defpackage;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.a;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.io.FileSystem;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class kx0 implements Closeable, Flushable {
    public final DiskLruCache a;

    public kx0(File file, long j) {
        file.getClass();
        FileSystem fileSystem = FileSystem.SYSTEM;
        file.getClass();
        fileSystem.getClass();
        this.a = new DiskLruCache(fileSystem, file, 201105, 2, j, TaskRunner.INSTANCE);
    }

    public static void i(fx8 fx8Var, fx8 fx8Var2) {
        DiskLruCache.Editor editorEdit;
        a aVar = new a(fx8Var2);
        kx8 kx8Var = fx8Var.g;
        kx8Var.getClass();
        try {
            editorEdit = ((gx0) kx8Var).d.edit();
            if (editorEdit == null) {
                return;
            }
            try {
                aVar.c(editorEdit);
                editorEdit.commit();
            } catch (IOException unused) {
                if (editorEdit != null) {
                    try {
                        editorEdit.abort();
                    } catch (IOException unused2) {
                    }
                }
            }
        } catch (IOException unused3) {
            editorEdit = null;
        }
    }

    public final fx8 a(ou8 ou8Var) {
        ou8Var.getClass();
        vm4 vm4Var = ou8Var.a;
        try {
            DiskLruCache.Snapshot snapshot = this.a.get(qhc.F(vm4Var));
            if (snapshot != null) {
                try {
                    a aVar = new a(snapshot.getSource(0));
                    zh4 zh4Var = aVar.b;
                    String str = aVar.c;
                    vm4 vm4Var2 = aVar.a;
                    zh4 zh4Var2 = aVar.g;
                    String strC = zh4Var2.c("Content-Type");
                    String strC2 = zh4Var2.c(HttpHeaders.CONTENT_LENGTH);
                    mu8 mu8Var = new mu8();
                    vm4Var2.getClass();
                    mu8Var.a = vm4Var2;
                    mu8Var.f(null, str);
                    zh4Var.getClass();
                    mu8Var.c = zh4Var.i();
                    ou8 ou8VarB = mu8Var.b();
                    new ArrayList(20);
                    Protocol protocol = aVar.d;
                    protocol.getClass();
                    String str2 = aVar.f;
                    str2.getClass();
                    yh4 yh4VarI = zh4Var2.i();
                    gx0 gx0Var = new gx0(snapshot, strC, strC2);
                    int i2 = aVar.e;
                    if (i2 < 0) {
                        zg0.u(dv9.h("code < 0: ", i2));
                        return null;
                    }
                    zh4 zh4VarE = yh4VarI.e();
                    fx8 fx8Var = new fx8(ou8VarB, protocol, str2, i2, aVar.f3817h, zh4VarE, gx0Var, null, null, null, aVar.f3818i, aVar.j, null);
                    if (vm4Var2.equals(vm4Var) && str.equals(ou8Var.b)) {
                        Set<String> setD0 = qhc.d0(zh4VarE);
                        if (!(setD0 instanceof Collection) || !setD0.isEmpty()) {
                            for (String str3 : setD0) {
                                if (!Intrinsics.b(zh4Var.m(str3), ou8Var.c.m(str3))) {
                                }
                            }
                        }
                        return fx8Var;
                    }
                    kx8 kx8Var = fx8Var.g;
                    if (kx8Var == null) {
                        return null;
                    }
                    Util.closeQuietly(kx8Var);
                    return null;
                } catch (IOException unused) {
                    Util.closeQuietly(snapshot);
                    return null;
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    public final jx0 b(fx8 fx8Var) {
        DiskLruCache.Editor editorEdit$default;
        ou8 ou8Var = fx8Var.a;
        String str = ou8Var.b;
        if (HttpMethod.INSTANCE.invalidatesCache(str)) {
            try {
                c(ou8Var);
            } catch (IOException unused) {
            }
            return null;
        }
        if (Intrinsics.b(str, "GET") && !qhc.d0(fx8Var.f).contains(Marker.ANY_MARKER)) {
            a aVar = new a(fx8Var);
            try {
                editorEdit$default = DiskLruCache.edit$default(this.a, qhc.F(ou8Var.a), 0L, 2, null);
                if (editorEdit$default != null) {
                    try {
                        aVar.c(editorEdit$default);
                        return new jx0(this, editorEdit$default);
                    } catch (IOException unused2) {
                        if (editorEdit$default != null) {
                            try {
                                editorEdit$default.abort();
                            } catch (IOException unused3) {
                            }
                        }
                        return null;
                    }
                }
            } catch (IOException unused4) {
                editorEdit$default = null;
            }
        }
        return null;
    }

    public final void c(ou8 ou8Var) throws IOException {
        ou8Var.getClass();
        this.a.remove(qhc.F(ou8Var.a));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    public final synchronized void d() {
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        this.a.flush();
    }

    public final synchronized void h(CacheStrategy cacheStrategy) {
        if (cacheStrategy.getNetworkRequest() == null) {
            cacheStrategy.getCacheResponse();
        }
    }
}
