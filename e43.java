package defpackage;

import com.facebook.binaryresource.a;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e43 implements ew2 {
    public final int a;
    public final l2a b;
    public final String c;
    public final p57 d;
    public volatile j72 e;

    public e43(int i2, o62 o62Var, String str, p57 p57Var) {
        this.a = i2;
        this.d = p57Var;
        this.b = o62Var;
        this.c = str;
        Object obj = null;
        this.e = new j72(obj, 8, obj, false);
    }

    @Override // defpackage.ew2
    public final a a(String str, jl9 jl9Var) {
        return i().a(str, jl9Var);
    }

    @Override // defpackage.ew2
    public final void b() {
        try {
            i().b();
        } catch (IOException e) {
            xi3.e(e43.class, "purgeUnexpectedResources", e);
        }
    }

    @Override // defpackage.ew2
    public final com.facebook.cache.disk.a c(Object obj, String str) {
        return i().c(obj, str);
    }

    @Override // defpackage.ew2
    public final boolean d(String str, jl9 jl9Var) {
        return i().d(str, jl9Var);
    }

    @Override // defpackage.ew2
    public final long e(k72 k72Var) {
        return i().e(k72Var);
    }

    @Override // defpackage.ew2
    public final Collection f() {
        return i().f();
    }

    @Override // defpackage.ew2
    public final void g() {
        i().g();
    }

    public final void h() throws FileUtils$CreateDirectoryException {
        File file = new File((File) this.b.get(), this.c);
        try {
            n39.t(file);
            String absolutePath = file.getAbsolutePath();
            xi3.a.getClass();
            if (nl4.z(3)) {
                nl4.C(3, e43.class.getSimpleName(), "Created cache directory " + absolutePath);
            }
            this.e = new j72(file, 8, new ou0(file, this.a, this.d), false);
        } catch (FileUtils$CreateDirectoryException e) {
            p57 p57Var = this.d;
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            p57Var.getClass();
            throw e;
        }
    }

    public final synchronized ew2 i() {
        ew2 ew2Var;
        File file;
        j72 j72Var = this.e;
        if (((ew2) j72Var.b) == null || (file = (File) j72Var.c) == null || !file.exists()) {
            if (((ew2) this.e.b) != null && ((File) this.e.c) != null) {
                in7.e0((File) this.e.c);
            }
            h();
        }
        ew2Var = (ew2) this.e.b;
        ew2Var.getClass();
        return ew2Var;
    }

    @Override // defpackage.ew2
    public final boolean isExternal() {
        try {
            return i().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // defpackage.ew2
    public final long remove(String str) {
        return i().remove(str);
    }
}
