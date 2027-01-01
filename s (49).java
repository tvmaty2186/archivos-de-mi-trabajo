package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.util.u;
import defpackage.px8;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class s implements e {
    public final /* synthetic */ String a;
    public final /* synthetic */ t b;
    public final /* synthetic */ File c;
    public final /* synthetic */ String d;

    public s(String str, t tVar, File file, String str2) {
        this.a = str;
        this.b = tVar;
        this.c = file;
        this.d = str2;
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(File file, l lVar) {
        file.getClass();
        lVar.getClass();
        ReentrantLock reentrantLock = this.b.c;
        t tVar = this.b;
        String str = this.a;
        reentrantLock.lock();
        try {
            Object obj = (List) tVar.f2510i.remove(str);
            if (obj == null) {
                obj = EmptyList.INSTANCE;
            }
            Pair pair = new Pair(obj, Boolean.valueOf(tVar.e));
            reentrantLock.unlock();
            List<Function1> list = (List) pair.component1();
            if (((Boolean) pair.component2()).booleanValue()) {
                this.c.delete();
                return;
            }
            File file2 = new File(this.d);
            if (this.c.renameTo(file2)) {
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template download succeeded: ");
                sbA.append(this.a);
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", sbA.toString());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Result.m805boximpl(Result.m806constructorimpl(file2)));
                }
                return;
            }
            this.c.delete();
            if (file2.exists()) {
                boolean z2 = u.a;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Template download succeeded: ");
                sbA2.append(this.a);
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", sbA2.toString());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((Function1) it2.next()).invoke(Result.m805boximpl(Result.m806constructorimpl(file2)));
                }
                return;
            }
            boolean z3 = u.a;
            StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("Template download failed to promote: ");
            sbA3.append(this.a);
            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbA3.toString());
            String str2 = this.a;
            for (Function1 function1 : list) {
                px8 px8Var = Result.Companion;
                function1.invoke(Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(new Exception(com.iab.omid.library.vungle.d.a("Failed to promote template: ", str2))))));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(l lVar) {
        lVar.getClass();
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template download started: ");
        sbA.append(this.a);
        com.vungle.ads.internal.util.t.a("TemplateDownloadManager", sbA.toString());
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(d dVar, l lVar) {
        dVar.getClass();
        lVar.getClass();
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(c cVar, l lVar) {
        lVar.getClass();
        ReentrantLock reentrantLock = this.b.c;
        t tVar = this.b;
        String str = this.a;
        reentrantLock.lock();
        try {
            Object obj = (List) tVar.f2510i.remove(str);
            if (obj == null) {
                obj = EmptyList.INSTANCE;
            }
            Pair pair = new Pair(obj, Boolean.valueOf(tVar.e));
            reentrantLock.unlock();
            List<Function1> list = (List) pair.component1();
            boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
            this.c.delete();
            if (zBooleanValue) {
                return;
            }
            Throwable thA = cVar.a();
            if (thA == null) {
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template download failed: ");
                sbA.append(this.a);
                thA = new Exception(sbA.toString());
            }
            boolean z = u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Template download failed: ");
            sbA2.append(this.a);
            sbA2.append(", error: ");
            sbA2.append(thA.getMessage());
            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbA2.toString());
            for (Function1 function1 : list) {
                px8 px8Var = Result.Companion;
                function1.invoke(Result.m805boximpl(Result.m806constructorimpl(new Result.Failure(thA))));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
