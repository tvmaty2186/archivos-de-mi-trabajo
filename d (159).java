package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.au0;
import defpackage.f6c;
import defpackage.hz4;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.s62;
import defpackage.u82;
import defpackage.y02;
import defpackage.yzb;
import defpackage.zy5;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final void a(au0 au0Var, File file) {
        if (file.exists()) {
            file.delete();
        }
        f.h(au0Var).delete();
        f.g(au0Var).delete();
    }

    public static final void b(au0 au0Var, boolean z, long j) {
        au0Var.getClass();
        yzb.F("rn_bundle_unzip", kotlin.collections.b.k(kotlin.collections.b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)), kotlin.collections.b.h(new Pair("success", Long.valueOf(z ? 1L : 0L)), new Pair("cost", Long.valueOf(j)))));
    }

    public static long c(File file) {
        long jC = 0;
        if (file.exists()) {
            if (file.isFile()) {
                return file.length();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    file2.getClass();
                    jC += c(file2);
                }
                return jC;
            }
        }
        return 0L;
    }

    public static hz4 d(au0 au0Var, String str, String str2, Throwable th) {
        zy5.a.e("CMSRN-Installer", "install fail " + au0Var + " code=" + str + " msg=" + str2);
        f6c.M(str, kotlin.collections.b.h(new Pair("biz", au0Var.a), new Pair("entry", au0Var.b), new Pair("version", au0Var.c), new Pair("cause", str2)));
        return new hz4(str, th);
    }

    public static Object e(au0 au0Var, File file, String str, String str2, ContinuationImpl continuationImpl) {
        pa2 pa2Var = ow2.a;
        return ki1.S(u82.b, new BundleInstaller$install$2(au0Var, str2, str, file, null), continuationImpl);
    }

    public static void f(au0 au0Var) {
        Object objH;
        au0Var.getClass();
        try {
            px8 px8Var = Result.Companion;
            File fileJ = f.j(au0Var);
            long jC = c(fileJ);
            if (jC > 104857600) {
                Pair pair = new Pair("android_stage", "bundle_installer_size_check");
                Pair pair2 = new Pair("biz", au0Var.a);
                Pair pair3 = new Pair("entry", au0Var.b);
                Pair pair4 = new Pair("version", au0Var.c);
                Pair pair5 = new Pair("installed_dir", fileJ.getAbsolutePath());
                Pair pair6 = new Pair("installed_size_bytes", Long.valueOf(jC));
                Pair pair7 = new Pair("threshold_bytes", 104857600L);
                File fileA = f.a(au0Var);
                if (!fileA.exists()) {
                    fileA = null;
                }
                Long lValueOf = fileA != null ? Long.valueOf(fileA.length()) : null;
                s62.D(null, "storage", "install_check", "system", "bundle_size_exceeded", "installed bundle size exceeded 100MB", null, null, null, null, null, kotlin.collections.b.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("bundle_file_size_bytes", Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L))), 16257);
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.e("CMSRN-Installer", "installed bundle size check fail " + au0Var + " msg=" + thM809exceptionOrNullimpl.getMessage());
        }
    }
}
