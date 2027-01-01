package com.newleaf.app.android.victor.download;

import defpackage.az2;
import defpackage.dv9;
import defpackage.gz2;
import defpackage.nt2;
import defpackage.oy2;
import defpackage.zy5;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final Lazy a = kotlin.a.b(new nt2(24));

    public static void a(String str) throws Throwable {
        str.getClass();
        zy5.a.f("CMSRN-FileDownloader", "cancel id=".concat(str));
        c().b(str);
    }

    public static void b(gz2 gz2Var, oy2 oy2Var) {
        a aVar;
        gz2Var.getClass();
        zy5 zy5Var = zy5.a;
        int i2 = 0;
        boolean z = true;
        zy5Var.f("CMSRN-FileDownloader", "enqueue " + d(gz2Var) + " listener=" + (oy2Var != null));
        c cVarC = c();
        cVarC.getClass();
        zy5Var.f("CMSRN-DownloadController", "enqueue request " + c.e(gz2Var) + " listener=" + (oy2Var != null));
        synchronized (cVarC.c) {
            try {
                aVar = (a) cVarC.b.get(gz2Var.b());
                if (aVar != null) {
                    if (oy2Var != null) {
                        aVar.b.add(oy2Var);
                    }
                    z = false;
                } else {
                    aVar = new a(gz2Var, DownloadQueueController$DispatchMode.QUEUED, 26);
                    if (oy2Var != null) {
                        aVar.b.add(oy2Var);
                    }
                    cVarC.b.put(gz2Var.b(), aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            String strB = gz2Var.b();
            String str = gz2Var.a;
            int size = aVar.b.size();
            StringBuilder sbO = dv9.o("enqueue attachExisting id=", strB, " url=", str, " listeners=");
            sbO.append(size);
            zy5Var.f("CMSRN-DownloadController", sbO.toString());
            return;
        }
        zy5Var.f("CMSRN-DownloadController", "enqueue submitToEngine " + c.e(gz2Var) + " listeners=" + aVar.b.size());
        try {
            c.k(gz2Var, "queue", "enqueue", new az2(cVarC, gz2Var, i2));
        } catch (Throwable th2) {
            synchronized (cVarC.c) {
                aVar.f = false;
                cVarC.b.remove(gz2Var.b(), aVar);
                throw th2;
            }
        }
    }

    public static c c() {
        return (c) a.getValue();
    }

    public static String d(gz2 gz2Var) {
        String str = gz2Var.a;
        String absolutePath = gz2Var.c().getAbsolutePath();
        int i2 = gz2Var.d;
        Object obj = gz2Var.e;
        if (obj == null) {
            obj = "";
        }
        StringBuilder sbO = dv9.o("url=", str, " file=", absolutePath, " priority=");
        sbO.append(i2);
        sbO.append(" tag=");
        sbO.append(obj);
        return sbO.toString();
    }

    public static void e(String str) {
        str.getClass();
        zy5 zy5Var = zy5.a;
        zy5Var.f("CMSRN-FileDownloader", "pauseQueue owner=".concat(str));
        c cVarC = c();
        cVarC.getClass();
        zy5Var.f("CMSRN-DownloadController", "pauseQueue owner=" + str + " tasks=" + cVarC.b.size());
        cVarC.a(str, null, "pauseQueue");
    }

    public static void f(String str) throws Throwable {
        str.getClass();
        zy5 zy5Var = zy5.a;
        zy5Var.f("CMSRN-FileDownloader", "resumeQueue owner=".concat(str));
        c cVarC = c();
        cVarC.getClass();
        zy5Var.f("CMSRN-DownloadController", "resumeQueue owner=" + str + " tasks=" + cVarC.b.size());
        Throwable thG = cVarC.g(str, null, "resumeQueue", null);
        if (thG != null) {
            throw thG;
        }
    }
}
