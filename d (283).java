package com.mbridge.msdk.config.component.load.downloader.core;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.load.downloader.DownloadProgress;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    private long a;
    private com.mbridge.msdk.config.component.load.downloader.b b;
    private int c;
    private long d;
    private Map<String, String> e;
    private Future f;
    private HashMap<String, List<String>> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.f f1222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f1223i;
    private int j;
    private int l;
    private int m;
    private long n;
    private String p;
    private String q;
    private long r;
    private volatile int k = 0;
    private long o = 0;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b a;

        public a(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f1222h != null) {
                    d.this.f1222h.a(this.a);
                }
                d.this.a();
            } catch (Exception e) {
                q0.b("DownloadRequest", e.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b implements Runnable {
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b a;
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.a b;

        public b(com.mbridge.msdk.config.component.load.downloader.b bVar, com.mbridge.msdk.config.component.load.downloader.a aVar) {
            this.a = bVar;
            this.b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i2 = d.this.k;
                int i3 = d.this.j;
                d dVar = d.this;
                if (i2 >= i3) {
                    dVar.b(4);
                    if (d.this.f1222h != null) {
                        d.this.f1222h.a(this.a, this.b);
                    }
                    d.this.a();
                    return;
                }
                dVar.b(7);
                d.this.k++;
                com.mbridge.msdk.config.component.load.downloader.core.f.a().b(d.this);
                com.mbridge.msdk.config.component.load.downloader.core.f.a().a(d.this);
            } catch (Exception e) {
                q0.b("DownloadRequest", e.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class c implements Runnable {
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b a;
        final /* synthetic */ DownloadProgress b;

        public c(com.mbridge.msdk.config.component.load.downloader.b bVar, DownloadProgress downloadProgress) {
            this.a = bVar;
            this.b = downloadProgress;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f1222h != null) {
                    d.this.f1222h.a(this.a, this.b);
                }
            } catch (Exception e) {
                q0.b("DownloadRequest", e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.core.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class RunnableC0214d implements Runnable {
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b a;

        public RunnableC0214d(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f1222h != null) {
                    d.this.f1222h.c(this.a);
                }
            } catch (Exception e) {
                q0.b("DownloadRequest", e.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class e implements Runnable {
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b a;

        public e(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.f1222h != null) {
                    d.this.f1222h.b(this.a);
                }
            } catch (Exception e) {
                q0.b("DownloadRequest", e.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class f implements Runnable {
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b a;

        public f(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (d.this.e != null && !d.this.e.isEmpty()) {
                    String str = (String) d.this.e.get("responseHeaders");
                    if (!TextUtils.isEmpty(str)) {
                        this.a.a("responseHeaders", str);
                    }
                }
                if (d.this.f1222h != null) {
                    d.this.f1222h.d(this.a);
                }
                d.this.a();
            } catch (Exception e) {
                q0.b("DownloadRequest", e.getMessage());
            }
        }
    }

    public d(com.mbridge.msdk.config.component.load.downloader.core.e eVar) {
        this.g = eVar.f;
        this.c = eVar.c;
        this.f1223i = eVar.g;
        this.a = eVar.a;
        this.p = eVar.j;
        this.b = eVar.b;
        this.r = eVar.k;
        this.f1222h = eVar.d;
        this.j = eVar.f1224h;
        this.n = eVar.f1225i;
        this.e = eVar.e;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b bVar, com.mbridge.msdk.config.component.load.downloader.a aVar) {
        if (this.m != 5) {
            b(4);
            i.b().a().getDownloadResultTasks().execute(new b(bVar, aVar));
            q0.b("DownloadRequest", aVar.a().getMessage());
            l.c().b().a(com.mbridge.msdk.config.component.load.downloader.database.b.a(bVar.f(), bVar.h(), bVar.g(), 0L, 0L, k(), f(), bVar.d(), this.q, 4, "", bVar.b(), bVar.a()), bVar.h());
        }
    }

    public void b(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        i.b().a().getDownloadResultTasks().execute(new a(bVar));
    }

    public void c(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        if (this.m != 5) {
            i.b().a().getDownloadResultTasks().execute(new e(bVar));
            l.c().b().a(com.mbridge.msdk.config.component.load.downloader.database.b.a(bVar.f(), bVar.h(), System.currentTimeMillis(), 0L, System.currentTimeMillis(), k(), f(), 0, this.q, 0, "", bVar.b(), bVar.a()), bVar.h());
        }
    }

    public void d(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        if (this.m != 5) {
            i.b().a().getDownloadResultTasks().execute(new RunnableC0214d(bVar));
            l.c().b().a(com.mbridge.msdk.config.component.load.downloader.database.b.a(bVar.f(), bVar.h(), System.currentTimeMillis(), 0L, System.currentTimeMillis(), k(), f(), 0, this.q, 2, "", bVar.b(), bVar.a()));
        }
    }

    public void e(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        if (this.m != 5) {
            b(1);
            i.b().a().getDownloadResultTasks().execute(new f(bVar));
            l.c().b().a(com.mbridge.msdk.config.component.load.downloader.database.b.a(bVar.f(), bVar.h(), bVar.g(), bVar.i(), System.currentTimeMillis(), k(), f(), bVar.d(), this.q, 1, bVar.j(), bVar.b(), bVar.a()), bVar.h());
        }
    }

    public long f() {
        return this.d;
    }

    public long g() {
        return this.f1223i;
    }

    public int h() {
        return this.l;
    }

    public int i() {
        return this.m;
    }

    public long j() {
        return this.n;
    }

    public long k() {
        return this.o;
    }

    public long l() {
        return this.r;
    }

    public void m() {
        com.mbridge.msdk.config.component.load.downloader.core.f.a().a(this);
    }

    public long b() {
        return this.a;
    }

    public void b(int i2) {
        this.m = i2;
    }

    public void b(long j) {
        this.o = j;
    }

    public int d() {
        return this.c;
    }

    public com.mbridge.msdk.config.component.load.downloader.b c() {
        return this.b;
    }

    public String e() {
        com.mbridge.msdk.config.component.load.downloader.b bVar = this.b;
        if (bVar != null) {
            return bVar.f();
        }
        return null;
    }

    public static d a(com.mbridge.msdk.config.component.load.downloader.core.e eVar) {
        return new d(eVar);
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        this.m = 5;
        Future future = this.f;
        if (future != null) {
            future.cancel(false);
        }
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(int i2) {
        this.l = i2;
    }

    public void a(String str) {
        this.q = str;
    }

    public void a(Future future) {
        this.f = future;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f1222h = null;
        com.mbridge.msdk.config.component.load.downloader.core.f.a().b(this);
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b bVar, DownloadProgress downloadProgress) {
        if (this.m != 5) {
            i.b().a().getDownloadResultTasks().execute(new c(bVar, downloadProgress));
        }
    }
}
