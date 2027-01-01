package com.vungle.ads.internal.load;

import com.vungle.ads.AssetRequestError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.PrivacyIconFallbackError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.m91;
import defpackage.yrb;
import java.io.File;
import java.io.IOException;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements com.vungle.ads.internal.downloader.e {
    public boolean a;
    public final /* synthetic */ i b;

    public c(i iVar) {
        this.b = iVar;
    }

    public static final void a(com.vungle.ads.internal.downloader.l lVar, i iVar, c cVar, com.vungle.ads.internal.downloader.c cVar2) {
        lVar.getClass();
        iVar.getClass();
        cVar.getClass();
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        if (bVarA.n()) {
            File fileB = com.vungle.ads.internal.downloader.j.b(iVar.f().getVmDir());
            if (fileB != null && fileB.exists()) {
                cVar.a(fileB, lVar);
                return;
            }
            new PrivacyIconFallbackError("Failed to inject default privacy icon").setLogEntry$vungle_ads_release(iVar.e()).logErrorNoReturnValue$vungle_ads_release();
        } else if (bVarA.i()) {
            File fileA = com.vungle.ads.internal.downloader.j.a(iVar.f().getVmDir());
            if (fileA != null && fileA.exists()) {
                cVar.a(fileA, lVar);
                return;
            }
            new NativeAssetError("Failed to inject default AI label").setLogEntry$vungle_ads_release(iVar.e()).logErrorNoReturnValue$vungle_ads_release();
        }
        bVarA.a(com.vungle.ads.internal.model.a.DOWNLOAD_FAILED);
        iVar.q.set(false);
        if (bVarA.o()) {
            iVar.r.set(false);
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to download assets ");
        sbA.append(bVarA.h());
        sbA.append(". error: ");
        sbA.append(cVar2);
        sbA.append(" errorType=");
        sbA.append(com.vungle.ads.internal.platform.e.a(cVar2 != null ? cVar2.a() : null));
        sbA.append(" proxyEnabled=");
        sbA.append(com.vungle.ads.internal.platform.e.e(iVar.d()));
        sbA.append(" privateDns=");
        sbA.append(com.vungle.ads.internal.platform.e.b(iVar.d()));
        sbA.append(" network=");
        sbA.append(com.vungle.ads.internal.platform.e.a(iVar.d()));
        new AssetRequestError(sbA.toString()).setLogEntry$vungle_ads_release(iVar.e()).logErrorNoReturnValue$vungle_ads_release();
        if (bVarA.o()) {
            iVar.j.remove(lVar.a().h());
            if (iVar.j.isEmpty()) {
                iVar.a();
                iVar.a(new AssetRequestError("Error: Failed to download required assets."));
                return;
            }
        }
        if (iVar.f2515i.decrementAndGet() <= 0) {
            iVar.a(new AssetRequestError("Error: Failed to download assets."));
        }
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(com.vungle.ads.internal.downloader.d dVar, com.vungle.ads.internal.downloader.l lVar) throws Throwable {
        dVar.getClass();
        lVar.getClass();
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        Integer numE = bVarA.e();
        boolean z = u.a;
        t.a("BaseAdLoader", "Download progress: " + dVar + " url: " + bVarA.h());
        if (this.a || numE == null || dVar.a() < numE.intValue()) {
            return;
        }
        this.a = true;
        if (new IntRange(1, 99, 1).h(numE.intValue())) {
            lVar.h();
        }
        t.c("BaseAdLoader", "Download progress: hit chunk percentage=" + numE + " for url: " + bVarA.h());
        if (bVarA.o()) {
            ((com.vungle.ads.internal.executor.d) this.b.g()).b().execute(new yrb(18, this.b, bVarA));
        }
    }

    public static final void a(i iVar, com.vungle.ads.internal.model.b bVar) {
        iVar.getClass();
        bVar.getClass();
        iVar.j.remove(bVar.h());
        if (iVar.j.isEmpty()) {
            if (iVar.r.get()) {
                i.h(iVar);
            } else {
                iVar.a();
                iVar.a(new AssetRequestError("Failed to download required assets."));
            }
        }
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(com.vungle.ads.internal.downloader.c cVar, com.vungle.ads.internal.downloader.l lVar) {
        lVar.getClass();
        boolean z = u.a;
        t.b("BaseAdLoader", "onError called: " + cVar);
        ((com.vungle.ads.internal.executor.d) this.b.g()).b().execute(new m91(lVar, this.b, this, cVar, 25));
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(com.vungle.ads.internal.downloader.l lVar) {
        lVar.getClass();
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onStart called: ");
        sbA.append(lVar.a().h());
        t.c("BaseAdLoader", sbA.toString());
        lVar.f();
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(File file, com.vungle.ads.internal.downloader.l lVar) {
        file.getClass();
        lVar.getClass();
        ((com.vungle.ads.internal.executor.d) this.b.g()).b().execute(new m91(file, this, lVar, this.b, 24));
    }

    public static final void a(File file, c cVar, com.vungle.ads.internal.downloader.l lVar, i iVar) throws Throwable {
        file.getClass();
        cVar.getClass();
        lVar.getClass();
        iVar.getClass();
        if (!file.exists()) {
            cVar.a(new com.vungle.ads.internal.downloader.c(-1, new IOException("Downloaded file not found!"), 3), lVar);
            return;
        }
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        bVarA.b(file.length());
        bVarA.a(com.vungle.ads.internal.model.a.DOWNLOAD_SUCCESS);
        Integer numE = bVarA.e();
        if (numE == null || numE.intValue() == 0 || numE.intValue() == 100) {
            lVar.h();
        }
        if (bVarA.k()) {
            lVar.i();
            iVar.u.a(Long.valueOf(file.length()));
            AnalyticsClient.INSTANCE.a(iVar.u, iVar.e(), bVarA.h());
        } else if (bVarA.m()) {
            iVar.t.a(Long.valueOf(file.length()));
            AnalyticsClient.INSTANCE.a(iVar.t, iVar.e(), bVarA.h());
        }
        i0 i0VarC = iVar.c();
        if (i0VarC != null) {
            i0VarC.a(file, bVarA.a());
        }
        if (bVarA.k() && !i.a(iVar, bVarA, iVar.c())) {
            iVar.q.set(false);
            if (bVarA.o()) {
                iVar.r.set(false);
            }
        }
        if (bVarA.o()) {
            iVar.j.remove(bVarA.h());
            if (iVar.j.isEmpty()) {
                if (iVar.r.get()) {
                    i.h(iVar);
                } else {
                    iVar.a();
                    iVar.a(new AssetRequestError("Failed to download required assets."));
                    return;
                }
            }
        }
        if (iVar.f2515i.decrementAndGet() <= 0) {
            if (iVar.q.get()) {
                i.a(iVar, iVar.b());
            } else {
                iVar.a(new AssetRequestError("Failed to download assets."));
            }
        }
    }
}
