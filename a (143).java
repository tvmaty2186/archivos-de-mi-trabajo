package io.bidmachine.util.download;

import android.content.Context;
import defpackage.c33;
import defpackage.d33;
import defpackage.i07;
import defpackage.i93;
import defpackage.j2b;
import defpackage.ll4;
import defpackage.m55;
import defpackage.mz6;
import defpackage.px8;
import defpackage.rv;
import defpackage.sy2;
import defpackage.ty2;
import defpackage.ve9;
import defpackage.vy2;
import defpackage.y02;
import defpackage.zz0;
import io.bidmachine.util.network.Method;
import io.bidmachine.util.network.Redirect;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a implements vy2 {
    public final File a;
    public final io.bidmachine.util.log.a b;
    public final Context c;

    public a(Context context, File file, io.bidmachine.util.log.a aVar) {
        context.getClass();
        file.getClass();
        aVar.getClass();
        this.a = file;
        this.b = aVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.c = applicationContext;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object a(final String str, File file, d33 d33Var, ContinuationImpl continuationImpl) {
        DownloadManagerImpl$NetworkContentFetcher$get$1 downloadManagerImpl$NetworkContentFetcher$get$1;
        if (continuationImpl instanceof DownloadManagerImpl$NetworkContentFetcher$get$1) {
            downloadManagerImpl$NetworkContentFetcher$get$1 = (DownloadManagerImpl$NetworkContentFetcher$get$1) continuationImpl;
            int i2 = downloadManagerImpl$NetworkContentFetcher$get$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                downloadManagerImpl$NetworkContentFetcher$get$1.label = i2 - Integer.MIN_VALUE;
            } else {
                downloadManagerImpl$NetworkContentFetcher$get$1 = new DownloadManagerImpl$NetworkContentFetcher$get$1(this, continuationImpl);
            }
        } else {
            downloadManagerImpl$NetworkContentFetcher$get$1 = new DownloadManagerImpl$NetworkContentFetcher$get$1(this, continuationImpl);
        }
        DownloadManagerImpl$NetworkContentFetcher$get$1 downloadManagerImpl$NetworkContentFetcher$get$2 = downloadManagerImpl$NetworkContentFetcher$get$1;
        Object objS = downloadManagerImpl$NetworkContentFetcher$get$2.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = downloadManagerImpl$NetworkContentFetcher$get$2.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            downloadManagerImpl$NetworkContentFetcher$get$2.L$0 = this;
            downloadManagerImpl$NetworkContentFetcher$get$2.L$1 = str;
            downloadManagerImpl$NetworkContentFetcher$get$2.L$2 = file;
            downloadManagerImpl$NetworkContentFetcher$get$2.L$3 = d33Var;
            downloadManagerImpl$NetworkContentFetcher$get$2.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(downloadManagerImpl$NetworkContentFetcher$get$2));
            zz0Var.v();
            ve9 ve9Var = new ve9(zz0Var, new Function2<i07, File, Result<? extends ty2>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return Result.m805boximpl(m799invokegIAlus((i07) obj, (File) obj2));
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                public final Object m799invokegIAlus(@Nullable i07 i07Var, @Nullable File file2) {
                    io.bidmachine.util.log.a aVar = this.this$0.b;
                    final String str2 = str;
                    aVar.a("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Download success: " + str2;
                        }
                    });
                    d33 d33Var2 = i07Var != null ? i07Var.k : null;
                    if (file2 == null || d33Var2 == null) {
                        return Result.m806constructorimpl(null);
                    }
                    px8 px8Var = Result.Companion;
                    return Result.m806constructorimpl(new ty2(d33Var2.a, file2));
                }
            }, new Function2<i07, mz6, Result<? extends ty2>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return Result.m805boximpl(m800invokegIAlus((i07) obj, (mz6) obj2));
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                public final Object m800invokegIAlus(@Nullable i07 i07Var, @NotNull final mz6 mz6Var) {
                    mz6Var.getClass();
                    io.bidmachine.util.log.a aVar = this.this$0.b;
                    final String str2 = str;
                    aVar.c("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$listener$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Download failed (" + mz6Var.a.getMessage() + "): " + str2;
                        }
                    });
                    px8 px8Var = Result.Companion;
                    return y02.h(mz6Var.a);
                }
            });
            i93 i93Var = new i93(this.c, file, this.a);
            Method method = Method.Get;
            str.getClass();
            method.getClass();
            Redirect redirect = Redirect.Manual;
            HashMap map = new HashMap();
            Long lBoxLong = null;
            HashMap map2 = new HashMap();
            if (d33Var != null) {
                lBoxLong = Boxing.boxLong(d33.f(d33Var.a));
            }
            i07 i07Var = new i07(str, method, map, map2, redirect, lBoxLong, null, i93Var, ve9Var, null);
            ve9Var.e = i07Var;
            this.b.a("DownloadManager", new Function0<String>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$get$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Starting download " + str;
                }
            });
            i07Var.e(i07.u);
            objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(downloadManagerImpl$NetworkContentFetcher$get$2);
            }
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

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(String str, d33 d33Var, ContinuationImpl continuationImpl) {
        DownloadManagerImpl$NetworkContentFetcher$head$1 downloadManagerImpl$NetworkContentFetcher$head$1;
        if (continuationImpl instanceof DownloadManagerImpl$NetworkContentFetcher$head$1) {
            downloadManagerImpl$NetworkContentFetcher$head$1 = (DownloadManagerImpl$NetworkContentFetcher$head$1) continuationImpl;
            int i2 = downloadManagerImpl$NetworkContentFetcher$head$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                downloadManagerImpl$NetworkContentFetcher$head$1.label = i2 - Integer.MIN_VALUE;
            } else {
                downloadManagerImpl$NetworkContentFetcher$head$1 = new DownloadManagerImpl$NetworkContentFetcher$head$1(this, continuationImpl);
            }
        } else {
            downloadManagerImpl$NetworkContentFetcher$head$1 = new DownloadManagerImpl$NetworkContentFetcher$head$1(this, continuationImpl);
        }
        Object objS = downloadManagerImpl$NetworkContentFetcher$head$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = downloadManagerImpl$NetworkContentFetcher$head$1.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            downloadManagerImpl$NetworkContentFetcher$head$1.L$0 = str;
            downloadManagerImpl$NetworkContentFetcher$head$1.L$1 = d33Var;
            downloadManagerImpl$NetworkContentFetcher$head$1.label = 1;
            zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(downloadManagerImpl$NetworkContentFetcher$head$1));
            zz0Var.v();
            ve9 ve9Var = new ve9(zz0Var, new Function2<i07, Map<String, ? extends List<? extends String>>, Result<? extends sy2>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return Result.m805boximpl(m801invokegIAlus((i07) obj, (Map) obj2));
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                public final Object m801invokegIAlus(@Nullable i07 i07Var, @Nullable Map<String, ? extends List<String>> map) {
                    long jP0;
                    d33 d33Var2;
                    px8 px8Var = Result.Companion;
                    if (i07Var == null || (d33Var2 = i07Var.k) == null) {
                        c33 c33Var = d33.b;
                        jP0 = rv.p0(0, DurationUnit.MILLISECONDS);
                    } else {
                        jP0 = d33Var2.a;
                    }
                    if (map == null) {
                        map = kotlin.collections.b.d();
                    }
                    return Result.m806constructorimpl(new sy2(jP0, map));
                }
            }, new Function2<i07, mz6, Result<? extends sy2>>() { // from class: io.bidmachine.util.download.DownloadManagerImpl$NetworkContentFetcher$head$2$listener$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return Result.m805boximpl(m802invokegIAlus((i07) obj, (mz6) obj2));
                }

                @NotNull
                /* JADX INFO: renamed from: invoke-gIAlu-s, reason: not valid java name */
                public final Object m802invokegIAlus(@Nullable i07 i07Var, @NotNull mz6 mz6Var) {
                    mz6Var.getClass();
                    px8 px8Var = Result.Companion;
                    return y02.h(mz6Var.a);
                }
            });
            Method method = Method.Head;
            str.getClass();
            method.getClass();
            Redirect redirect = Redirect.Manual;
            i07 i07Var = new i07(str, method, new HashMap(), new HashMap(), redirect, d33Var != null ? Boxing.boxLong(d33.f(d33Var.a)) : null, null, new ll4(11), ve9Var, null);
            ve9Var.e = i07Var;
            i07Var.e(i07.u);
            objS = zz0Var.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(downloadManagerImpl$NetworkContentFetcher$head$1);
            }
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
