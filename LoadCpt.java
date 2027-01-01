package com.mbridge.msdk.config.component.load;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.config.component.load.downloader.DownloadProgress;
import com.mbridge.msdk.config.component.load.downloader.d;
import com.mbridge.msdk.config.component.load.downloader.e;
import com.mbridge.msdk.config.component.load.downloader.f;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.oi5;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class LoadCpt extends com.mbridge.msdk.config.component.base.a {
    com.mbridge.msdk.config.component.load.model.a k;
    private final String g = "LoadCpt";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f1218h = "1000001";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f1219i = "1000002";
    final String j = "1000003";
    int l = 0;
    final f m = new a();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        if (str.equals(c.c("310"))) {
            a(i());
        } else if (str.equals(c.c("311"))) {
            h();
        }
    }

    private List<b> f() {
        ArrayList arrayList = new ArrayList();
        try {
            com.mbridge.msdk.config.component.common.file.b bVarB = com.mbridge.msdk.config.component.common.file.a.b(this.k.f(), this.k.b());
            if (bVarB == null) {
                HashMap map = new HashMap();
                map.put(c.c("code"), "1000002");
                map.put(c.c("reason"), "Get local file path error");
                arrayList.addAll(a(b("912005", map)));
                return arrayList;
            }
            try {
                new URL(this.k.f());
                int iD = (int) (this.k.d() * 100.0f);
                com.mbridge.msdk.config.component.load.model.a aVar = this.k;
                com.mbridge.msdk.config.component.load.downloader.b bVar = new com.mbridge.msdk.config.component.load.downloader.b(aVar, aVar.f(), this.k.b(), bVarB.a(), iD);
                bVar.a(this.k.a());
                e.a().a(bVar).b(this.k.h()).a(this.k.h()).c(this.k.h()).a(2).withHttpRetryCounter(this.k.g()).a(this.m).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).build().m();
                return arrayList;
            } catch (Exception e) {
                q0.b("LoadCpt", e.getMessage());
                HashMap map2 = new HashMap();
                map2.put(c.c("code"), "1000002");
                map2.put(c.c("reason"), "Illegal Uri");
                arrayList.addAll(a(b("912005", map2)));
                return arrayList;
            }
        } catch (Throwable th) {
            q0.b("LoadCpt", th.getMessage());
            HashMap map3 = new HashMap();
            map3.put(c.c("code"), "");
            map3.put(c.c("reason"), th.getMessage());
            arrayList.addAll(a(b("912005", map3)));
            return arrayList;
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "912001";
        this.k = new com.mbridge.msdk.config.component.load.model.a(map);
        g();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        if (!TextUtils.isEmpty(this.k.c())) {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new oi5(2, this, this.k.c()));
            arrayList.addAll(a(b("912007", null)));
            return arrayList;
        }
        HashMap map = new HashMap();
        map.put(c.c("code"), "1000001");
        map.put(c.c("reason"), "Input parameter error");
        arrayList.addAll(a(b("912005", map)));
        return arrayList;
    }

    public void g() {
        try {
            if (e.a().b()) {
                return;
            }
            e.a().a(new d.b().a(this.k.e()).a());
        } catch (Throwable th) {
            q0.b("LoadCpt", th.getMessage());
        }
    }

    public void h() {
        if (this.k != null) {
            String strB = e.a().b(this.k.f());
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            e.a().a(strB);
        }
    }

    public List<b> i() {
        ArrayList arrayList = new ArrayList();
        if (this.k != null) {
            arrayList.addAll(f());
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements f {
        public a() {
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.f
        public void a(com.mbridge.msdk.config.component.load.downloader.b bVar, com.mbridge.msdk.config.component.load.downloader.a aVar) {
            HashMap map = new HashMap();
            map.put(c.c("percent"), String.valueOf(bVar.d()));
            map.put(c.c("file_size"), String.valueOf(bVar.c()));
            map.put(c.c("code"), "1000002");
            map.put(c.c("reason"), aVar.a().getMessage());
            map.put(c.c("result"), 0);
            LoadCpt loadCpt = LoadCpt.this;
            loadCpt.b(loadCpt.a("912005", (Map<String, Object>) new HashMap(map)));
            LoadCpt loadCpt2 = LoadCpt.this;
            loadCpt2.b(loadCpt2.a("912008", (Map<String, Object>) new HashMap(map)));
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.f
        public void b(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            HashMap map = new HashMap();
            map.put(c.c("file_size"), String.valueOf(bVar.c()));
            LoadCpt loadCpt = LoadCpt.this;
            loadCpt.b(loadCpt.a("912002", (Map<String, Object>) map));
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.f
        public void d(com.mbridge.msdk.config.component.load.downloader.b bVar) {
            HashMap map = new HashMap();
            map.put(c.c("percent"), String.valueOf(bVar.d()));
            map.put(c.c("file_size"), String.valueOf(bVar.c()));
            map.put(c.c("file_path"), bVar.h());
            map.put(c.c("md5"), bVar.j());
            map.put(c.c("hit_cache"), Integer.valueOf(bVar.k() ? 1 : 0));
            map.put(c.c("result"), 1);
            try {
                com.mbridge.msdk.config.component.common.file.b bVarF = com.mbridge.msdk.config.component.common.file.a.f(LoadCpt.this.k.f());
                if (bVarF != null && bVarF.b().contains("zip") && bVar.d() >= 100) {
                    if (TextUtils.isEmpty(bVarF.d())) {
                        map.put(c.c("file_path"), bVarF.d());
                    } else {
                        if (!com.mbridge.msdk.config.component.common.file.a.f(bVar.h(), com.mbridge.msdk.config.component.common.file.a.d(LoadCpt.this.k.f(), LoadCpt.this.k.b()))) {
                            LoadCpt.this.a("912005", "1000003", "Unzip file failed");
                            return;
                        }
                        map.put(c.c("file_path"), com.mbridge.msdk.config.component.common.file.a.e(LoadCpt.this.k.f(), LoadCpt.this.k.b()));
                    }
                }
                LoadCpt loadCpt = LoadCpt.this;
                loadCpt.b(loadCpt.a("912004", (Map<String, Object>) new HashMap(map)));
                LoadCpt loadCpt2 = LoadCpt.this;
                loadCpt2.b(loadCpt2.a("912008", (Map<String, Object>) new HashMap(map)));
                if (bVar.k()) {
                    return;
                }
                LoadCpt.this.a("912006", (HashMap<String, Object>) new HashMap(map));
            } catch (Exception e) {
                LoadCpt.this.a("912005", "1000002", e.getMessage());
                HashMap map2 = new HashMap(map);
                map2.put(c.c("result"), 0);
                map2.put(c.c("reason"), e.getMessage());
                LoadCpt loadCpt3 = LoadCpt.this;
                loadCpt3.b(loadCpt3.a("912008", (Map<String, Object>) map2));
            }
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.f
        public void c(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.f
        public void a(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.f
        public void a(com.mbridge.msdk.config.component.load.downloader.b bVar, DownloadProgress downloadProgress) {
            int currentDownloadRate = downloadProgress.getCurrentDownloadRate();
            if (bVar.k()) {
                return;
            }
            LoadCpt loadCpt = LoadCpt.this;
            if (currentDownloadRate == loadCpt.l) {
                return;
            }
            loadCpt.l = currentDownloadRate;
            HashMap map = new HashMap();
            map.put(c.c("percent"), String.valueOf(currentDownloadRate));
            map.put(c.c("file_size"), String.valueOf(downloadProgress.getTotal()));
            LoadCpt loadCpt2 = LoadCpt.this;
            loadCpt2.b(loadCpt2.a("912003", (Map<String, Object>) map));
        }
    }
}
