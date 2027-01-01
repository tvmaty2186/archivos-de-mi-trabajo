package com.newleaf.app.android.victor.cmsrn.bundle;

import com.crazymaple.common.base.AppConfig;
import defpackage.au0;
import defpackage.do3;
import defpackage.oz;
import defpackage.px8;
import defpackage.vm3;
import defpackage.y02;
import defpackage.zy5;
import java.io.File;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public static final f a = new f();

    public static File a(au0 au0Var) {
        au0Var.getClass();
        return new File(j(au0Var), "index.bundle");
    }

    public static void b() {
        Object objH;
        Object objH2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        BundleStorage$cleanExpiredTmp$1 bundleStorage$cleanExpiredTmp$1 = new BundleStorage$cleanExpiredTmp$1(a);
        File file = new File(f(), ".tmp");
        try {
            px8 px8Var = Result.Companion;
            File[] fileArrListFiles = file.listFiles();
            List listN = fileArrListFiles != null ? oz.N(fileArrListFiles) : null;
            if (listN == null) {
                listN = EmptyList.INSTANCE;
            }
            objH = Result.m806constructorimpl(listN);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            zy5.a.h("CMSRN-Storage", "cleanExpiredTmp list failed: " + file + ", msg=" + thM809exceptionOrNullimpl.getMessage());
        }
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objH)) {
            objH = emptyList;
        }
        for (File file2 : (List) objH) {
            try {
                px8 px8Var3 = Result.Companion;
                file2.getClass();
                Long l = (Long) bundleStorage$cleanExpiredTmp$1.invoke((Object) file2);
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (jCurrentTimeMillis > jLongValue && jCurrentTimeMillis - jLongValue >= 604800000) {
                        if (vm3.k(file2)) {
                            zy5.a.f("CMSRN-Storage", "cleanExpiredTmp deleted: " + file2);
                        } else {
                            zy5.a.h("CMSRN-Storage", "cleanExpiredTmp failed: " + file2);
                        }
                    }
                } else {
                    zy5.a.h("CMSRN-Storage", "cleanExpiredTmp keep unreadable: " + file2);
                }
                objH2 = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                objH2 = y02.h(th2);
            }
            Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH2);
            if (thM809exceptionOrNullimpl2 != null) {
                zy5.a.h("CMSRN-Storage", "cleanExpiredTmp exception: " + file2 + ", msg=" + thM809exceptionOrNullimpl2.getMessage());
            }
        }
    }

    public static boolean c(au0 au0Var, File file) {
        au0Var.getClass();
        if (!au0Var.a()) {
            return false;
        }
        File fileJ = j(au0Var);
        if (fileJ.exists()) {
            if (new File(fileJ, "index.bundle").exists()) {
                vm3.k(file);
                return true;
            }
            zy5.a.h("CMSRN-Storage", y02.l(fileJ, "commitAtomically: stale target missing index.bundle, replacing: "));
            vm3.k(fileJ);
        }
        File parentFile = fileJ.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        boolean zRenameTo = file.renameTo(fileJ);
        if (!zRenameTo) {
            zy5.a.e("CMSRN-Storage", "commitAtomically renameTo failed: " + file + " -> " + fileJ);
            vm3.k(file);
        }
        return zRenameTo;
    }

    public static boolean d(au0 au0Var) {
        au0Var.getClass();
        if (!au0Var.a()) {
            return false;
        }
        File fileJ = j(au0Var);
        if (fileJ.exists()) {
            return vm3.k(fileJ);
        }
        return true;
    }

    public static Long e(File file) {
        Object objH;
        Object objH2;
        Object objH3;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Long.valueOf(file.lastModified()));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Long l = (Long) objH;
        if (l != null) {
            if (l.longValue() <= 0) {
                l = null;
            }
            if (l != null) {
                long jLongValue = l.longValue();
                try {
                    objH2 = Result.m806constructorimpl(Boolean.valueOf(file.isDirectory()));
                } catch (Throwable th2) {
                    px8 px8Var3 = Result.Companion;
                    objH2 = y02.h(th2);
                }
                if (Result.m812isFailureimpl(objH2)) {
                    objH2 = null;
                }
                Boolean bool = (Boolean) objH2;
                if (bool != null) {
                    if (!bool.booleanValue()) {
                        return l;
                    }
                    try {
                        objH3 = Result.m806constructorimpl(file.listFiles());
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        objH3 = y02.h(th3);
                    }
                    if (Result.m812isFailureimpl(objH3)) {
                        objH3 = null;
                    }
                    File[] fileArr = (File[]) objH3;
                    if (fileArr != null) {
                        for (File file2 : fileArr) {
                            file2.getClass();
                            Long lE = e(file2);
                            if (lE != null) {
                                jLongValue = Math.max(jLongValue, lE.longValue());
                            }
                        }
                        return Long.valueOf(jLongValue);
                    }
                }
            }
        }
        return null;
    }

    public static File f() {
        return new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "cmsrn");
    }

    public static File g(au0 au0Var) {
        au0Var.getClass();
        return new File(new File(f(), ".tmp"), do3.k(au0Var.a, "_", au0Var.b, "_", au0Var.c));
    }

    public static File h(au0 au0Var) {
        au0Var.getClass();
        return new File(g(au0Var), "download");
    }

    public static File i(au0 au0Var) {
        au0Var.getClass();
        return new File(g(au0Var), "unzip");
    }

    public static File j(au0 au0Var) {
        au0Var.getClass();
        String str = au0Var.a;
        String str2 = au0Var.b;
        str.getClass();
        str2.getClass();
        return new File(new File(new File(f(), str), str2), au0Var.c);
    }
}
