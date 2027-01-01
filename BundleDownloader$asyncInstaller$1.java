package com.newleaf.app.android.victor.cmsrn.bundle;

import com.tapjoy.TJKeyValueStorageKt;
import defpackage.au0;
import defpackage.j2b;
import defpackage.jz4;
import defpackage.m55;
import defpackage.y44;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lau0;", TJKeyValueStorageKt.KEY, "Ljava/io/File;", "zipFile", "", "expectedZipMd5", "expectedJsMd5", "Ljz4;", "<anonymous>", "(Lau0;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljz4;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleDownloader$asyncInstaller$1", f = "BundleDownloader.kt", i = {0, 0, 0, 0}, l = {129}, m = "invokeSuspend", n = {TJKeyValueStorageKt.KEY, "zipFile", "expectedZipMd5", "expectedJsMd5"}, nl = {-1}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
final class BundleDownloader$asyncInstaller$1 extends SuspendLambda implements y44 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    public BundleDownloader$asyncInstaller$1(Continuation<? super BundleDownloader$asyncInstaller$1> continuation) {
        super(5, continuation);
    }

    @Override // defpackage.y44
    public final Object invoke(au0 au0Var, File file, String str, String str2, Continuation<? super jz4> continuation) {
        BundleDownloader$asyncInstaller$1 bundleDownloader$asyncInstaller$1 = new BundleDownloader$asyncInstaller$1(continuation);
        bundleDownloader$asyncInstaller$1.L$0 = au0Var;
        bundleDownloader$asyncInstaller$1.L$1 = file;
        bundleDownloader$asyncInstaller$1.L$2 = str;
        bundleDownloader$asyncInstaller$1.L$3 = str2;
        return bundleDownloader$asyncInstaller$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        au0 au0Var = (au0) this.L$0;
        File file = (File) this.L$1;
        String str = (String) this.L$2;
        String str2 = (String) this.L$3;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        ConcurrentHashMap concurrentHashMap = d.a;
        this.L$0 = SpillingKt.nullOutSpilledVariable(au0Var);
        this.L$1 = SpillingKt.nullOutSpilledVariable(file);
        this.L$2 = SpillingKt.nullOutSpilledVariable(str);
        this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
        this.label = 1;
        Object objE = d.e(au0Var, file, str, str2, this);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }
}
