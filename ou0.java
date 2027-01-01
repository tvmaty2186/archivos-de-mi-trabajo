package defpackage;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.node.e;
import androidx.compose.ui.platform.AndroidComposeView;
import com.facebook.binaryresource.a;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import com.newleaf.app.android.victor.proxy.ProxySWork;
import io.bidmachine.media3.common.b;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Objects;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ou0 implements ew2, vb8 {
    public static final sp3 f = new sp3(3);
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ou0(eg0 eg0Var) {
        Object objH;
        this.e = eg0Var;
        try {
            px8 px8Var = Result.Companion;
            Class<?> cls = Class.forName("android.app.QueuedWork");
            Method declaredMethod = cls.getDeclaredMethod("getHandler", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            objInvoke.getClass();
            this.d = ((Handler) objInvoke).getLooper();
            Field declaredField = cls.getDeclaredField("sWork");
            declaredField.setAccessible(true);
            this.c = declaredField;
            Field declaredField2 = cls.getDeclaredField("sLock");
            declaredField2.setAccessible(true);
            this.b = declaredField2.get(null);
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        eg0 eg0Var2 = (eg0) this.e;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            this.a = true;
            ((my5) eg0Var2.b).k(thM809exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    public static aa1 h(ou0 ou0Var, File file) {
        aa1 aa1Var;
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf <= 0) {
            aa1Var = null;
        } else {
            String strSubstring = name.substring(iLastIndexOf);
            String str = ".cnt";
            if (!".cnt".equals(strSubstring)) {
                str = ".tmp".equals(strSubstring) ? ".tmp" : null;
            }
            if (str == null) {
                aa1Var = null;
            } else {
                String strSubstring2 = name.substring(0, iLastIndexOf);
                if (str.equals(".tmp")) {
                    int iLastIndexOf2 = strSubstring2.lastIndexOf(46);
                    if (iLastIndexOf2 <= 0) {
                        aa1Var = null;
                    } else {
                        strSubstring2 = strSubstring2.substring(0, iLastIndexOf2);
                    }
                }
                aa1Var = new aa1(str, strSubstring2, 1);
            }
        }
        if (aa1Var != null && new File(ou0Var.k(aa1Var.c)).equals(file.getParentFile())) {
            return aa1Var;
        }
        return null;
    }

    @Override // defpackage.ew2
    public a a(String str, jl9 jl9Var) {
        File fileJ = j(str);
        if (!fileJ.exists()) {
            return null;
        }
        ((ib9) this.e).getClass();
        fileJ.setLastModified(System.currentTimeMillis());
        return new a(fileJ);
    }

    @Override // defpackage.ew2
    public void b() {
        in7.K0((File) this.b, new eg0((Object) this, (byte) 0));
    }

    @Override // defpackage.ew2
    public com.facebook.cache.disk.a c(Object obj, String str) throws IOException {
        p57 p57Var = (p57) this.d;
        File file = new File(k(str));
        if (!file.exists()) {
            try {
                n39.t(file);
            } catch (FileUtils$CreateDirectoryException e) {
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                p57Var.getClass();
                throw e;
            }
        }
        try {
            return new com.facebook.cache.disk.a(this, str, File.createTempFile(str.concat("."), ".tmp", file));
        } catch (IOException e2) {
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            p57Var.getClass();
            throw e2;
        }
    }

    @Override // defpackage.ew2
    public boolean d(String str, jl9 jl9Var) {
        return j(str).exists();
    }

    @Override // defpackage.ew2
    public long e(k72 k72Var) {
        File file = k72Var.b.a;
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // defpackage.ew2
    public Collection f() {
        j72 j72Var = new j72(this);
        in7.K0((File) this.c, j72Var);
        return Collections.unmodifiableList((ArrayList) j72Var.b);
    }

    @Override // defpackage.ew2
    public void g() {
        File[] fileArrListFiles = ((File) this.b).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                in7.e0(file);
            }
        }
    }

    public void i() {
        Object obj;
        Object objM806constructorimpl;
        if (this.a || (obj = this.b) == null || ((Field) this.c) == null || ((Looper) this.d) == null) {
            return;
        }
        eg0 eg0Var = (eg0) this.e;
        synchronized (obj) {
            try {
                px8 px8Var = Result.Companion;
                Field field = (Field) this.c;
                field.getClass();
                Object obj2 = field.get(null);
                obj2.getClass();
                Looper looper = (Looper) this.d;
                looper.getClass();
                ProxySWork proxySWork = new ProxySWork((LinkedList) obj2, looper, this);
                Field field2 = (Field) this.c;
                field2.getClass();
                eg0.e(field2, proxySWork);
                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (thM809exceptionOrNullimpl != null) {
                this.a = true;
                ((my5) eg0Var.b).k(thM809exceptionOrNullimpl);
            }
        }
    }

    @Override // defpackage.ew2
    public boolean isExternal() {
        return this.a;
    }

    public File j(String str) {
        return new File(ij6.q(js1.n(k(str)), File.separator, str, ".cnt"));
    }

    public String k(String str) {
        String strValueOf = String.valueOf(Math.abs(str.hashCode() % 100));
        StringBuilder sb = new StringBuilder();
        sb.append((File) this.c);
        return dv9.l(sb, File.separator, strValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int l(ee6 ee6Var, AndroidComposeView androidComposeView, boolean z) {
        Object[] objArr;
        int i2;
        b72 b72Var = (b72) this.c;
        Object obj = this.e;
        lj4 lj4Var = (lj4) obj;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            hm9 hm9VarB = ((fo4) this.d).B(ee6Var, androidComposeView);
            LinkedHashMap linkedHashMap = (LinkedHashMap) hm9VarB.c;
            Collection collectionValues = linkedHashMap.values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                objArr = false;
            } else {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        c28 c28Var = (c28) it.next();
                        if (c28Var.d || c28Var.g) {
                            objArr = true;
                        }
                    } else {
                        objArr = false;
                    }
                }
            }
            for (c28 c28Var2 : linkedHashMap.values()) {
                if (objArr == false || l55.s(c28Var2)) {
                    boolean z2 = c28Var2.f399h == 1;
                    zo5 zo5Var = e.R;
                    ((e) this.b).m(c28Var2.c, (lj4) obj, z2, true);
                    if (!lj4Var.isEmpty()) {
                        b72Var.k(c28Var2.a, lj4Var);
                        lj4Var.clear();
                    }
                }
            }
            ((du4) b72Var.c).t();
            boolean zV = b72Var.v(hm9VarB, z);
            if (!hm9VarB.b) {
                Collection<c28> collectionValues2 = linkedHashMap.values();
                if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                    for (c28 c28Var3 : collectionValues2) {
                        c28Var3.getClass();
                        if (!vc7.a(vc7.d(c28Var3.c, c28Var3.f), vc7.b) && c28Var3.b()) {
                            i2 = 2;
                            int i3 = (zV ? 1 : 0) | i2;
                            this.a = false;
                            return i3;
                        }
                    }
                }
            }
            i2 = 0;
            int i4 = (zV ? 1 : 0) | i2;
            this.a = false;
            return i4;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }

    public void m() {
        ((LinkedHashMap) ((fo4) this.d).a).clear();
        du4 du4Var = (du4) ((b72) this.c).c;
        es6 es6Var = (es6) du4Var.a;
        int i2 = es6Var.c;
        if (i2 > 0) {
            Object[] objArr = es6Var.a;
            int i3 = 0;
            do {
                ((y57) objArr[i3]).v();
                i3++;
            } while (i3 < i2);
        }
        ((es6) du4Var.a).e();
    }

    @Override // defpackage.ew2
    public long remove(String str) {
        File fileJ = j(str);
        if (!fileJ.exists()) {
            return 0L;
        }
        long length = fileJ.length();
        if (fileJ.delete()) {
            return length;
        }
        return -1L;
    }

    public ou0(e eVar) {
        eVar.getClass();
        this.b = eVar;
        this.c = new b72(eVar.B);
        this.d = new fo4(17);
        this.e = new lj4();
    }

    public ou0(bi3 bi3Var, b bVar, sda sdaVar, x1a x1aVar, boolean z) {
        this.b = bi3Var;
        this.c = bVar;
        this.d = sdaVar;
        this.e = x1aVar;
        this.a = z;
    }

    public ou0(File file, int i2, p57 p57Var) {
        this.b = file;
        boolean zContains = false;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                try {
                    zContains = file.getCanonicalPath().contains(externalStorageDirectory.toString());
                } catch (IOException unused) {
                    CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                    p57Var.getClass();
                }
            }
        } catch (Exception unused2) {
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            p57Var.getClass();
        }
        this.a = zContains;
        File file2 = new File((File) this.b, dv9.h("v2.ols100.", i2));
        this.c = file2;
        this.d = p57Var;
        File file3 = (File) this.b;
        if (file3.exists()) {
            if (!file2.exists()) {
                in7.e0(file3);
                try {
                    n39.t(file2);
                } catch (FileUtils$CreateDirectoryException unused3) {
                    p57 p57Var2 = (p57) this.d;
                    CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory3 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                    Objects.toString(file2);
                    p57Var2.getClass();
                }
            }
        } else {
            n39.t(file2);
        }
        this.e = ib9.e;
    }
}
