package defpackage;

import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mx0 extends Thread {
    public static final boolean g = vib.a;
    public final BlockingQueue a;
    public final BlockingQueue b;
    public final hv2 c;
    public final wt9 d;
    public volatile boolean e = false;
    public final pz f;

    public mx0(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, hv2 hv2Var, wt9 wt9Var) {
        this.a = priorityBlockingQueue;
        this.b = priorityBlockingQueue2;
        this.c = hv2Var;
        this.d = wt9Var;
        pz pzVar = new pz();
        pzVar.a = new HashMap();
        pzVar.b = this;
        this.f = pzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5 */
    private void a() throws InterruptedException {
        hx0 hx0VarB;
        ?? arrayList;
        ?? r9;
        jz0 jz0Var = (jz0) this.a.take();
        jz0Var.a("cache-queue-take");
        if (jz0Var.e()) {
            jz0Var.b("cache-discard-canceled");
            return;
        }
        hv2 hv2Var = this.c;
        String strD = jz0Var.d();
        synchronized (hv2Var) {
            gv2 gv2Var = (gv2) ((LinkedHashMap) hv2Var.c).get(strD);
            if (gv2Var != null) {
                File file = new File((File) hv2Var.d, hv2.a(strD));
                try {
                    tv0 tv0Var = new tv0(new BufferedInputStream(new FileInputStream(file)), file.length());
                    try {
                        gv2 gv2VarA = gv2.a(tv0Var);
                        if (TextUtils.equals(strD, gv2VarA.b)) {
                            hx0VarB = gv2Var.b(hv2.i(tv0Var, tv0Var.b - tv0Var.c));
                            tv0Var.close();
                        } else {
                            vib.a("%s: key=%s, found=%s", file.getAbsolutePath(), strD, gv2VarA.b);
                            gv2 gv2Var2 = (gv2) ((LinkedHashMap) hv2Var.c).remove(strD);
                            if (gv2Var2 != null) {
                                hv2Var.a -= gv2Var2.a;
                            }
                            tv0Var.close();
                        }
                    } catch (Throwable th) {
                        tv0Var.close();
                        throw th;
                    }
                } catch (IOException e) {
                    vib.a("%s: %s", file.getAbsolutePath(), e.toString());
                    synchronized (hv2Var) {
                        boolean zDelete = new File((File) hv2Var.d, hv2.a(strD)).delete();
                        gv2 gv2Var3 = (gv2) ((LinkedHashMap) hv2Var.c).remove(strD);
                        if (gv2Var3 != null) {
                            hv2Var.a -= gv2Var3.a;
                        }
                        if (!zDelete) {
                            vib.a("Could not delete cache entry for key=%s, filename=%s", strD, hv2.a(strD));
                        }
                    }
                }
            }
            hx0VarB = null;
        }
        if (hx0VarB == null) {
            jz0Var.a("cache-miss");
            if (pz.q(this.f, jz0Var)) {
                return;
            }
            this.b.put(jz0Var);
            return;
        }
        if (hx0VarB.e < System.currentTimeMillis()) {
            jz0Var.a("cache-hit-expired");
            jz0Var.m = hx0VarB;
            if (pz.q(this.f, jz0Var)) {
                return;
            }
            this.b.put(jz0Var);
            return;
        }
        jz0Var.a("cache-hit");
        byte[] bArr = hx0VarB.a;
        Map map = hx0VarB.g;
        if (map == null) {
            r9 = 0;
        } else {
            if (map.isEmpty()) {
                arrayList = Collections.EMPTY_LIST;
            } else {
                arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(new th4((String) entry.getKey(), (String) entry.getValue()));
                }
            }
            r9 = arrayList;
        }
        h20 h20VarH = jz0Var.h(new m07(200, bArr, map, r9, false));
        jz0Var.a("cache-hit-parsed");
        if (hx0VarB.f >= System.currentTimeMillis()) {
            this.d.Q(jz0Var, h20VarH, null);
            return;
        }
        jz0Var.a("cache-hit-refresh-needed");
        jz0Var.m = hx0VarB;
        h20VarH.a = true;
        boolean zQ = pz.q(this.f, jz0Var);
        wt9 wt9Var = this.d;
        if (zQ) {
            wt9Var.Q(jz0Var, h20VarH, null);
        } else {
            wt9Var.Q(jz0Var, h20VarH, new s5(7, this, jz0Var));
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (g) {
            vib.c("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        hv2 hv2Var = this.c;
        synchronized (hv2Var) {
            try {
                boolean zExists = ((File) hv2Var.d).exists();
                File file = (File) hv2Var.d;
                if (zExists) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            try {
                                long length = file2.length();
                                tv0 tv0Var = new tv0(new BufferedInputStream(new FileInputStream(file2)), length);
                                try {
                                    gv2 gv2VarA = gv2.a(tv0Var);
                                    gv2VarA.a = length;
                                    hv2Var.d(gv2VarA.b, gv2VarA);
                                    tv0Var.close();
                                } catch (Throwable th) {
                                    tv0Var.close();
                                    throw th;
                                }
                            } catch (IOException unused) {
                                file2.delete();
                            }
                        }
                    }
                } else if (!file.mkdirs()) {
                    vib.b("Unable to create cache dir %s", ((File) hv2Var.d).getAbsolutePath());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (true) {
            try {
                a();
            } catch (InterruptedException unused2) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                vib.b("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
