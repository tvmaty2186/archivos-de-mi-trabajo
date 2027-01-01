package com.vungle.ads.internal.load;

import android.content.Context;
import android.webkit.URLUtil;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.PlacementMismatchError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.l2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.v;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.network.r;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.q0;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.do3;
import defpackage.ij6;
import defpackage.iub;
import defpackage.y02;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class i {
    public long A;
    public final Context a;
    public final VungleApiClient b;
    public final com.vungle.ads.internal.executor.a c;
    public final com.vungle.ads.internal.omsdk.c d;
    public final com.vungle.ads.internal.downloader.n e;
    public final PathProvider f;
    public final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLong f2515i;
    public final LinkedHashSet j;
    public a k;
    public final AtomicBoolean l;
    public AtomicBoolean m;
    public AtomicBoolean n;
    public final ArrayList o;
    public i0 p;
    public AtomicBoolean q;
    public AtomicBoolean r;
    public final l2 s;
    public k2 t;
    public k2 u;
    public l2 v;
    public l2 w;
    public l2 x;
    public l2 y;
    public s z;

    public i(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.n nVar, PathProvider pathProvider, b bVar) {
        context.getClass();
        vungleApiClient.getClass();
        dVar.getClass();
        cVar.getClass();
        nVar.getClass();
        pathProvider.getClass();
        bVar.getClass();
        this.a = context;
        this.b = vungleApiClient;
        this.c = dVar;
        this.d = cVar;
        this.e = nVar;
        this.f = pathProvider;
        this.g = bVar;
        this.f2514h = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new h(context));
        this.f2515i = new AtomicLong(0L);
        this.j = new LinkedHashSet();
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new ArrayList();
        this.q = new AtomicBoolean(true);
        this.r = new AtomicBoolean(true);
        this.s = new l2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.t = new k2(Sdk.SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.u = new k2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.v = new l2(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.w = new l2(Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.x = new l2(Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
        this.y = new l2(Sdk.SDKMetric.SDKMetricType.AD_PRELOAD_TO_READY_DURATION_MS);
    }

    public static final void h(i iVar) throws Throwable {
        iVar.w.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, iVar.w, iVar.z, 4);
        iVar.j();
    }

    public static final void i(i iVar) {
        iVar.getClass();
        iVar.s.e();
        iVar.k();
    }

    public final void a(i0 i0Var, k2 k2Var) throws Throwable {
        com.vungle.ads.internal.model.i iVarC;
        Integer numF;
        List listE;
        i0Var.getClass();
        this.p = i0Var;
        if (i0Var != null) {
            i0Var.E();
        }
        i0Var.a(this.z);
        s sVar = this.z;
        if (sVar != null) {
            sVar.d(i0Var.h());
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            sVar2.c(i0Var.n());
        }
        s sVar3 = this.z;
        if (sVar3 != null) {
            sVar3.b(i0Var.l());
        }
        s sVar4 = this.z;
        if (sVar4 != null) {
            sVar4.f(i0Var.t());
        }
        s sVar5 = this.z;
        if (sVar5 != null) {
            sVar5.h(i0Var.u());
        }
        s sVar6 = this.z;
        if (sVar6 != null) {
            sVar6.c(Boolean.valueOf(i0Var.B()));
        }
        s sVar7 = this.z;
        if (sVar7 != null) {
            sVar7.b(Boolean.valueOf(i0Var.b()));
        }
        s sVar8 = this.z;
        if (sVar8 != null) {
            sVar8.a(Boolean.valueOf(i0Var.y()));
        }
        s sVar9 = this.z;
        if (sVar9 != null) {
            sVar9.e(i0Var.o());
        }
        this.s.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.s, this.z, 4);
        w2 w2VarF = i0Var.f();
        if (w2VarF != null) {
            ConfigManager.INSTANCE.a(this.a, w2VarF, q0.AD_RESPONSE, k2Var);
        }
        VungleError vungleErrorA = a(i0Var);
        if (vungleErrorA != null) {
            a(vungleErrorA.setLogEntry$vungle_ads_release(this.z).logError$vungle_ads_release());
            return;
        }
        File fileB = this.f.b(i0Var.h());
        if (fileB == null || !fileB.isDirectory() || !fileB.exists()) {
            a(new AssetWriteError(y02.l(fileB, "Invalid directory. ")).setLogEntry$vungle_ads_release(this.z).logError$vungle_ads_release());
            return;
        }
        i0 i0Var2 = this.p;
        if (i0Var2 != null && i0Var2.C()) {
            try {
                this.d.b();
                this.d.a(this.f.getVmDir());
            } catch (Exception e) {
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to inject OMSDK: ");
                sbA.append(e.getMessage());
                t.b("BaseAdLoader", sbA.toString());
                new OmSdkJsError(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED, do3.g(e, com.iab.omid.library.vungle.internal.l.a("Failed to inject OMSDK: "))).setLogEntry$vungle_ads_release(this.z).logErrorNoReturnValue$vungle_ads_release();
            }
        }
        Lazy lazyA = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new e(this.a));
        com.vungle.ads.internal.model.i iVarC2 = i0Var.c();
        if (iVarC2 != null && (listE = iVarC2.e()) != null) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                ((r) lazyA.getValue()).a(new com.vungle.ads.internal.network.p((String) it.next()).b("load_ad").a(this.z).a(), false);
            }
        }
        if (!this.o.isEmpty()) {
            this.o.clear();
        }
        this.o.addAll(i0Var.a(fileB));
        if (this.o.isEmpty()) {
            i0Var.F();
            this.v.e();
            this.v.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, this.v, this.z, 4);
            j();
            return;
        }
        this.v.e();
        this.w.e();
        this.x.e();
        this.f2515i.set(this.o.size());
        i0 i0Var3 = this.p;
        int i2 = 0;
        int iIntValue = (i0Var3 == null || (iVarC = i0Var3.c()) == null || (numF = iVarC.f()) == null) ? 0 : numF.intValue();
        if (iIntValue > 5) {
            iIntValue = 5;
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            com.vungle.ads.internal.model.b bVar = (com.vungle.ads.internal.model.b) obj;
            if (bVar.o()) {
                this.j.add(bVar.h());
            }
        }
        ArrayList arrayList2 = this.o;
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            com.vungle.ads.internal.model.b bVar2 = (com.vungle.ads.internal.model.b) obj2;
            com.vungle.ads.internal.downloader.l lVar = new com.vungle.ads.internal.downloader.l(bVar2.d ? com.vungle.ads.internal.downloader.k.CRITICAL : com.vungle.ads.internal.downloader.k.HIGHEST, bVar2, this.z, iIntValue);
            if (bVar2.k()) {
                lVar.g();
                c cVar = new c(this);
                String strH = bVar2.h();
                com.vungle.ads.internal.downloader.t.a((com.vungle.ads.internal.downloader.t) this.f2514h.getValue(), strH, bVar2.c(), new d(this, strH, cVar, lVar));
            } else {
                ((com.vungle.ads.internal.downloader.i) this.e).a(lVar, new c(this));
            }
        }
    }

    public abstract void i();

    public final void j() {
        i0 i0Var = this.p;
        if (i0Var == null || this.n.get() || !this.m.compareAndSet(false, true)) {
            return;
        }
        if (i0Var.H()) {
            this.y.e();
            String strValueOf = String.valueOf(i0Var.p());
            boolean z = u.a;
            t.c("BaseAdLoader", "start preloading");
            long jCurrentTimeMillis = System.currentTimeMillis() - this.A;
            ReentrantLock reentrantLock = f0.a;
            f0.a(this.a, i0Var, this.g.c(), strValueOf, i0Var.v(), new f(this, i0Var), Long.valueOf(jCurrentTimeMillis));
        } else {
            i();
            a aVar = this.k;
            if (aVar != null) {
                aVar.onSuccess(i0Var);
            }
        }
        ((com.vungle.ads.internal.task.r) ((com.vungle.ads.internal.task.g) kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new g(this.a)).getValue())).a(com.vungle.ads.internal.task.j.a());
    }

    public abstract void k();

    public final b b() {
        return this.g;
    }

    public final i0 c() {
        return this.p;
    }

    public final Context d() {
        return this.a;
    }

    public final s e() {
        return this.z;
    }

    public final PathProvider f() {
        return this.f;
    }

    public final com.vungle.ads.internal.executor.a g() {
        return this.c;
    }

    public final VungleApiClient h() {
        return this.b;
    }

    public static final void a(i iVar, b bVar) throws Throwable {
        iVar.getClass();
        boolean z = u.a;
        t.a("BaseAdLoader", "All download completed " + bVar);
        i0 i0Var = iVar.p;
        if (i0Var != null) {
            i0Var.f = true;
        }
        iVar.j();
        iVar.v.d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, iVar.v, iVar.z, 4);
        iVar.x.d();
        AnalyticsClient.a(analyticsClient, iVar.x, iVar.z, 4);
    }

    public static final boolean a(i iVar, com.vungle.ads.internal.model.b bVar, i0 i0Var) {
        iVar.getClass();
        if (i0Var != null && bVar.j() && bVar.c.length() != 0) {
            File file = new File(bVar.c);
            if (file.exists() && file.length() == bVar.f2516h) {
                File fileB = iVar.f.b(i0Var.h());
                if (fileB != null && fileB.isDirectory()) {
                    com.vungle.ads.internal.util.m mVar = com.vungle.ads.internal.util.n.a;
                    return true;
                }
                boolean z = u.a;
                t.b("BaseAdLoader", "Unable to access Destination Directory");
            }
        }
        return false;
    }

    public final void a(s sVar) {
        this.z = sVar;
    }

    public final void a(com.vungle.ads.internal.s sVar) {
        sVar.getClass();
        this.k = sVar;
        this.A = System.currentTimeMillis();
        ((com.vungle.ads.internal.executor.d) this.c).b().execute(new iub(this, 24));
    }

    public final void a() {
        this.l.set(true);
        ((com.vungle.ads.internal.downloader.i) this.e).a();
    }

    public final void a(VungleError vungleError) {
        boolean z;
        vungleError.getClass();
        if (this.m.get()) {
            return;
        }
        boolean z2 = true;
        if (this.n.compareAndSet(false, true)) {
            i0 i0Var = this.p;
            if (i0Var != null && i0Var.A()) {
                ArrayList arrayList = this.o;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((com.vungle.ads.internal.model.b) obj).l()) {
                        arrayList2.add(obj);
                    } else {
                        arrayList3.add(obj);
                    }
                }
                Pair pair = new Pair(arrayList2, arrayList3);
                List list = (List) pair.component1();
                List list2 = (List) pair.component2();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        } else if (((com.vungle.ads.internal.model.b) it.next()).j()) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (!((com.vungle.ads.internal.model.b) it2.next()).j()) {
                            z2 = false;
                            break;
                        }
                    }
                }
                if (z && z2) {
                    this.n.set(false);
                    j();
                    return;
                }
            }
            a aVar = this.k;
            if (aVar != null) {
                aVar.onFailure(vungleError);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0167  */
    /* JADX WARN: Code duplicated, block: B:104:0x0175  */
    /* JADX WARN: Code duplicated, block: B:106:0x0185  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ae A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0122  */
    /* JADX WARN: Code duplicated, block: B:80:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x012f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    public VungleError a(i0 i0Var) {
        VungleError invalidTemplateURLError;
        Iterator it;
        String str;
        com.vungle.ads.internal.model.o oVar;
        String str2;
        com.vungle.ads.internal.model.o oVar2;
        com.vungle.ads.internal.model.o oVar3;
        i0Var.getClass();
        com.vungle.ads.internal.model.i iVarC = i0Var.c();
        if (iVarC != null && iVarC.i() != null) {
            com.vungle.ads.internal.model.i iVarC2 = i0Var.c();
            Integer numB = iVarC2 != null ? iVarC2.b() : null;
            com.vungle.ads.internal.model.i iVarC3 = i0Var.c();
            Integer numI = iVarC3 != null ? iVarC3.i() : null;
            com.vungle.ads.internal.model.i iVarC4 = i0Var.c();
            String str3 = "Response error: " + numI + ", Request failed with error: " + numB + ", " + (iVarC4 != null ? iVarC4.d() : null);
            if ((numB != null && numB.intValue() == 10001) || ((numB != null && numB.intValue() == 10002) || ((numB != null && numB.intValue() == 20001) || ((numB != null && numB.intValue() == 30001) || (numB != null && numB.intValue() == 30002))))) {
                Sdk.SDKError.Reason reasonForNumber = Sdk.SDKError.Reason.forNumber(numB.intValue());
                reasonForNumber.getClass();
                return new AdPayloadError(reasonForNumber, str3);
            }
            return new AdPayloadError(Sdk.SDKError.Reason.PLACEMENT_SLEEP, str3);
        }
        String strB = this.g.c().b();
        i0 i0Var2 = this.p;
        if (!Intrinsics.b(strB, i0Var2 != null ? i0Var2.D() : null)) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Waterfall request and responses placement don't match ");
            i0 i0Var3 = this.p;
            return new PlacementMismatchError(ij6.i('.', i0Var3 != null ? i0Var3.D() : null, sbA));
        }
        com.vungle.ads.internal.model.i iVarK = i0Var.k();
        v vVar = iVarK != null ? iVarK.u : null;
        if (vVar == null) {
            invalidTemplateURLError = new AdResponseEmptyError("Missing template settings");
        } else {
            Map map = vVar.b;
            if (i0Var.A()) {
                if (((map == null || (oVar3 = (com.vungle.ads.internal.model.o) map.get("MAIN_IMAGE")) == null) ? null : oVar3.a) == null) {
                    if (((map == null || (oVar2 = (com.vungle.ads.internal.model.o) map.get("MAIN_VIDEO")) == null) ? null : oVar2.a) == null) {
                        invalidTemplateURLError = new NativeAssetError("Unable to load null main asset.");
                    } else {
                        oVar = (com.vungle.ads.internal.model.o) map.get("VUNGLE_PRIVACY_ICON_URL");
                        if (oVar != null) {
                            str2 = oVar.a;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            invalidTemplateURLError = new NativeAssetError("Unable to load null privacy image.");
                        } else if (map != null) {
                            it = map.entrySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    str = ((com.vungle.ads.internal.model.o) entry.getValue()).a;
                                    if (str == null) {
                                    }
                                    StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                    sbA2.append((String) entry.getKey());
                                    invalidTemplateURLError = new InvalidAssetUrlError(sbA2.toString());
                                } else {
                                    invalidTemplateURLError = null;
                                }
                            }
                        } else {
                            invalidTemplateURLError = null;
                        }
                    }
                } else {
                    oVar = (com.vungle.ads.internal.model.o) map.get("VUNGLE_PRIVACY_ICON_URL");
                    if (oVar != null) {
                        str2 = oVar.a;
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        invalidTemplateURLError = new NativeAssetError("Unable to load null privacy image.");
                    } else if (map != null) {
                        it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it.next();
                                str = ((com.vungle.ads.internal.model.o) entry2.getValue()).a;
                                if (str == null && str.length() != 0) {
                                    if (str == null || str.length() == 0 || (!URLUtil.isHttpsUrl(str) && !URLUtil.isHttpUrl(str))) {
                                        invalidTemplateURLError = new InvalidAssetUrlError(com.iab.omid.library.vungle.d.a("Invalid asset URL ", str));
                                    }
                                } else {
                                    StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                    sbA3.append((String) entry2.getKey());
                                    invalidTemplateURLError = new InvalidAssetUrlError(sbA3.toString());
                                }
                            } else {
                                invalidTemplateURLError = null;
                            }
                        }
                    } else {
                        invalidTemplateURLError = null;
                    }
                }
            } else {
                com.vungle.ads.internal.model.i iVarK2 = i0Var.k();
                String str4 = iVarK2 != null ? iVarK2.n : null;
                if (str4 != null && str4.length() != 0) {
                    if (str4 == null || str4.length() == 0 || !(URLUtil.isHttpsUrl(str4) || URLUtil.isHttpUrl(str4))) {
                        invalidTemplateURLError = new InvalidTemplateURLError(com.iab.omid.library.vungle.d.a("Failed to load vm url: ", str4));
                    } else if (map != null) {
                        it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry entry3 = (Map.Entry) it.next();
                                str = ((com.vungle.ads.internal.model.o) entry3.getValue()).a;
                                if (str == null) {
                                }
                                StringBuilder sbA4 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                sbA4.append((String) entry3.getKey());
                                invalidTemplateURLError = new InvalidAssetUrlError(sbA4.toString());
                            } else {
                                invalidTemplateURLError = null;
                            }
                        }
                    } else {
                        invalidTemplateURLError = null;
                    }
                } else {
                    invalidTemplateURLError = new InvalidTemplateURLError("Failed to prepare null vmURL for downloading.");
                }
            }
        }
        if (invalidTemplateURLError != null) {
            return invalidTemplateURLError;
        }
        if (i0Var.x()) {
            StringBuilder sbA5 = com.iab.omid.library.vungle.internal.l.a("The ad markup has expired for playback. Ad expiry: ");
            com.vungle.ads.internal.model.i iVarC5 = i0Var.c();
            sbA5.append(iVarC5 != null ? iVarC5.c() : null);
            sbA5.append(", device: ");
            sbA5.append(System.currentTimeMillis());
            return new AdExpiredError(sbA5.toString());
        }
        String strH = i0Var.h();
        if (strH == null || strH.length() == 0) {
            return new InvalidEventIdError("Event id is invalid.");
        }
        return null;
    }
}
