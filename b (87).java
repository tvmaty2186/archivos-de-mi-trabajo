package io.bidmachine.util.download;

import android.content.Context;
import defpackage.abc;
import defpackage.d33;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nc2;
import defpackage.ns1;
import defpackage.rv;
import defpackage.u44;
import defpackage.uy2;
import defpackage.vy2;
import defpackage.ws1;
import defpackage.wy2;
import defpackage.wya;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public final File a;
    public final u44 b;
    public final io.bidmachine.util.b c;
    public final io.bidmachine.util.log.a d;
    public final Context e;
    public final Lazy f;
    public final Lazy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f3273i;
    public final nc2 j;

    public b(Context context, File file, io.bidmachine.util.b bVar, wya wyaVar) {
        DownloadManagerImpl$1 downloadManagerImpl$1 = new u44() { // from class: io.bidmachine.util.download.DownloadManagerImpl$1
            @Override // defpackage.u44
            @NotNull
            public final a invoke(@NotNull Context context2, @NotNull File file2, @NotNull io.bidmachine.util.log.a aVar) {
                context2.getClass();
                file2.getClass();
                aVar.getClass();
                return new a(context2, file2, aVar);
            }
        };
        context.getClass();
        downloadManagerImpl$1.getClass();
        bVar.getClass();
        this.a = file;
        this.b = downloadManagerImpl$1;
        this.c = bVar;
        this.d = wyaVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.e = applicationContext;
        Lazy lazyB = kotlin.a.b(new Function0<ws1>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ws1 invoke() {
                return abc.b(f.plus(rv.b(), this.this$0.c.a()));
            }
        });
        this.f = lazyB;
        this.g = kotlin.a.b(new Function0<vy2>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$contentFetcher$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final vy2 invoke() {
                b bVar2 = this.this$0;
                return (vy2) bVar2.b.invoke(bVar2.e, bVar2.a, bVar2.d);
            }
        });
        this.f3272h = new Object();
        this.f3273i = new LinkedHashMap();
        this.j = ki1.g((ws1) lazyB.getValue(), bVar.a(), null, new DownloadManagerImpl$cleanupNotCompletedDownloads$1(this, null), 2);
    }

    public final uy2 a(final String str, File file, d33 d33Var) {
        str.getClass();
        synchronized (this.f3272h) {
            String path = file.getPath();
            path.getClass();
            wy2 wy2Var = new wy2(str, path);
            uy2 uy2Var = (uy2) this.f3273i.get(wy2Var);
            if (uy2Var != null) {
                this.d.a("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$download$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "Active download detected: " + str;
                    }
                });
                return uy2Var;
            }
            uy2 uy2Var2 = new uy2(str, ki1.g((ws1) this.f.getValue(), null, null, new DownloadManagerImpl$runDownload$1(this, str, file, d33Var, wy2Var, null), 3));
            this.f3273i.put(wy2Var, uy2Var2);
            return uy2Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, d33 d33Var, ContinuationImpl continuationImpl) throws Throwable {
        DownloadManagerImpl$getHeadCallData$1 downloadManagerImpl$getHeadCallData$1;
        if (continuationImpl instanceof DownloadManagerImpl$getHeadCallData$1) {
            downloadManagerImpl$getHeadCallData$1 = (DownloadManagerImpl$getHeadCallData$1) continuationImpl;
            int i2 = downloadManagerImpl$getHeadCallData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                downloadManagerImpl$getHeadCallData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                downloadManagerImpl$getHeadCallData$1 = new DownloadManagerImpl$getHeadCallData$1(this, continuationImpl);
            }
        } else {
            downloadManagerImpl$getHeadCallData$1 = new DownloadManagerImpl$getHeadCallData$1(this, continuationImpl);
        }
        Object objS = downloadManagerImpl$getHeadCallData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = downloadManagerImpl$getHeadCallData$1.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarA = this.c.a();
            DownloadManagerImpl$getHeadCallData$2 downloadManagerImpl$getHeadCallData$2 = new DownloadManagerImpl$getHeadCallData$2(this, str, d33Var, null);
            downloadManagerImpl$getHeadCallData$1.label = 1;
            objS = ki1.S(ns1VarA, downloadManagerImpl$getHeadCallData$2, downloadManagerImpl$getHeadCallData$1);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objS);
        }
        return ((Result) objS).getValue();
    }
}
