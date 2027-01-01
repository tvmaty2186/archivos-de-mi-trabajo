package io.bidmachine.util.cache;

import com.mbridge.msdk.foundation.tools.SameMD5;
import defpackage.abc;
import defpackage.ad6;
import defpackage.b72;
import defpackage.bd6;
import defpackage.c33;
import defpackage.d33;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr0;
import defpackage.nc2;
import defpackage.ns1;
import defpackage.px8;
import defpackage.qub;
import defpackage.rv;
import defpackage.ty2;
import defpackage.uy2;
import defpackage.ws1;
import defpackage.wya;
import defpackage.y02;
import defpackage.y20;
import defpackage.yc6;
import defpackage.yz0;
import defpackage.zc6;
import java.io.File;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public static final yc6 l;
    public final File a;
    public final io.bidmachine.util.download.b b;
    public final io.bidmachine.util.file.a c;
    public final io.bidmachine.util.b d;
    public final wya e;
    public final Lazy f;
    public volatile yc6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3270h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.sync.a f3271i;
    public final Object j;
    public final LinkedHashMap k;

    static {
        y20 y20Var = new y20(true, true, true);
        c33 c33Var = d33.b;
        l = new yc6(y20Var, new mr0(rv.p0(10, DurationUnit.SECONDS), rv.p0(10, DurationUnit.MINUTES)), new b72(new zc6(new bd6(500L, 0.8d), new bd6(5242880L, 0.4d)), kotlin.collections.a.b(new ad6(0.1d, 0.0d, 1.0d, new bd6(d33.f(rv.p0(3, DurationUnit.DAYS)), 1.0d), new bd6(0L, 0.0d), new bd6(0L, 0.0d), new bd6(0L, 0.0d)))));
    }

    public a(File file, io.bidmachine.util.download.b bVar, io.bidmachine.util.file.a aVar, io.bidmachine.util.b bVar2, wya wyaVar) {
        aVar.getClass();
        bVar2.getClass();
        this.a = file;
        this.b = bVar;
        this.c = aVar;
        this.d = bVar2;
        this.e = wyaVar;
        this.f = kotlin.a.b(new Function0<ws1>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$scope$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ws1 invoke() {
                return abc.b(f.plus(rv.b(), this.this$0.d.a()));
            }
        });
        this.g = l;
        this.f3270h = kotlin.a.b(new Function0<b>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$mediaFileMetadataManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final b invoke() {
                a aVar2 = this.this$0;
                return new b(aVar2.d, aVar2.e);
            }
        });
        this.f3271i = rv.a();
        this.j = new Object();
        this.k = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(a aVar, List list, ContinuationImpl continuationImpl) throws Throwable {
        MediaFileCacheManager$getMediaFileInternal$1 mediaFileCacheManager$getMediaFileInternal$1;
        aVar.getClass();
        if (continuationImpl instanceof MediaFileCacheManager$getMediaFileInternal$1) {
            mediaFileCacheManager$getMediaFileInternal$1 = (MediaFileCacheManager$getMediaFileInternal$1) continuationImpl;
            int i2 = mediaFileCacheManager$getMediaFileInternal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$getMediaFileInternal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$getMediaFileInternal$1 = new MediaFileCacheManager$getMediaFileInternal$1(aVar, continuationImpl);
            }
        } else {
            mediaFileCacheManager$getMediaFileInternal$1 = new MediaFileCacheManager$getMediaFileInternal$1(aVar, continuationImpl);
        }
        Object objS = mediaFileCacheManager$getMediaFileInternal$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mediaFileCacheManager$getMediaFileInternal$1.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarA = aVar.d.a();
            MediaFileCacheManager$getMediaFileInternal$2 mediaFileCacheManager$getMediaFileInternal$2 = new MediaFileCacheManager$getMediaFileInternal$2(list, aVar, null);
            mediaFileCacheManager$getMediaFileInternal$1.label = 1;
            objS = ki1.S(ns1VarA, mediaFileCacheManager$getMediaFileInternal$2, mediaFileCacheManager$getMediaFileInternal$1);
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

    public static final b b(a aVar) {
        return (b) aVar.f3270h.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(uy2 uy2Var, Function2 function2, ContinuationImpl continuationImpl) {
        MediaFileCacheManager$awaitDownloadTask$1 mediaFileCacheManager$awaitDownloadTask$1;
        String str;
        ty2 ty2Var;
        ty2 ty2Var2;
        if (continuationImpl instanceof MediaFileCacheManager$awaitDownloadTask$1) {
            mediaFileCacheManager$awaitDownloadTask$1 = (MediaFileCacheManager$awaitDownloadTask$1) continuationImpl;
            int i2 = mediaFileCacheManager$awaitDownloadTask$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$awaitDownloadTask$1.label = i2 - Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$awaitDownloadTask$1 = new MediaFileCacheManager$awaitDownloadTask$1(this, continuationImpl);
            }
        } else {
            mediaFileCacheManager$awaitDownloadTask$1 = new MediaFileCacheManager$awaitDownloadTask$1(this, continuationImpl);
        }
        Object obj = mediaFileCacheManager$awaitDownloadTask$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mediaFileCacheManager$awaitDownloadTask$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            String str2 = uy2Var.a;
            nc2 nc2Var = uy2Var.b;
            mediaFileCacheManager$awaitDownloadTask$1.L$0 = function2;
            mediaFileCacheManager$awaitDownloadTask$1.L$1 = str2;
            mediaFileCacheManager$awaitDownloadTask$1.label = 1;
            Object objM = nc2Var.m(mediaFileCacheManager$awaitDownloadTask$1);
            if (objM != coroutine_suspended) {
                str = str2;
                obj = objM;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            str = (String) mediaFileCacheManager$awaitDownloadTask$1.L$1;
            function2 = (Function2) mediaFileCacheManager$awaitDownloadTask$1.L$0;
            kotlin.b.b(obj);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ty2Var2 = (ty2) mediaFileCacheManager$awaitDownloadTask$1.L$0;
            kotlin.b.b(obj);
        }
        ty2Var = ty2Var2;
        px8 px8Var = Result.Companion;
        return Result.m806constructorimpl(ty2Var.b);
        Object value = ((Result) obj).getValue();
        if (Result.m812isFailureimpl(value)) {
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
            if (thM809exceptionOrNullimpl == null) {
                thM809exceptionOrNullimpl = new Exception(jl5.h("Unknown error while download ", str));
            }
            return y02.h(thM809exceptionOrNullimpl);
        }
        if (Result.m812isFailureimpl(value)) {
            value = null;
        }
        ty2Var = (ty2) value;
        if (ty2Var == null || !ty2Var.b.exists()) {
            return qub.d(new Exception(yz0.h("Download task (", str, ") completed, but file not found")));
        }
        if (function2 != null) {
            mediaFileCacheManager$awaitDownloadTask$1.L$0 = ty2Var;
            mediaFileCacheManager$awaitDownloadTask$1.L$1 = null;
            mediaFileCacheManager$awaitDownloadTask$1.label = 2;
            if (function2.invoke(ty2Var, mediaFileCacheManager$awaitDownloadTask$1) != coroutine_suspended) {
                ty2Var2 = ty2Var;
                ty2Var = ty2Var2;
            }
            return coroutine_suspended;
        }
        px8 px8Var2 = Result.Companion;
        return Result.m806constructorimpl(ty2Var.b);
    }

    public final Object d(yc6 yc6Var, SuspendLambda suspendLambda) throws Throwable {
        Object objS = ki1.S(this.d.a(), new MediaFileCacheManager$withContextAndLock$2(this.f3271i, new MediaFileCacheManager$cleanup$2(yc6Var, this, null), null), suspendLambda);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(List list, ContinuationImpl continuationImpl) throws Throwable {
        MediaFileCacheManager$getMediaFile$3 mediaFileCacheManager$getMediaFile$3;
        if (continuationImpl instanceof MediaFileCacheManager$getMediaFile$3) {
            mediaFileCacheManager$getMediaFile$3 = (MediaFileCacheManager$getMediaFile$3) continuationImpl;
            int i2 = mediaFileCacheManager$getMediaFile$3.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mediaFileCacheManager$getMediaFile$3.label = i2 - Integer.MIN_VALUE;
            } else {
                mediaFileCacheManager$getMediaFile$3 = new MediaFileCacheManager$getMediaFile$3(this, continuationImpl);
            }
        } else {
            mediaFileCacheManager$getMediaFile$3 = new MediaFileCacheManager$getMediaFile$3(this, continuationImpl);
        }
        Object objS = mediaFileCacheManager$getMediaFile$3.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = mediaFileCacheManager$getMediaFile$3.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1VarA = this.d.a();
            MediaFileCacheManager$getMediaFile$4 mediaFileCacheManager$getMediaFile$4 = new MediaFileCacheManager$getMediaFile$4(this, list, null);
            mediaFileCacheManager$getMediaFile$3.label = 1;
            objS = ki1.S(ns1VarA, mediaFileCacheManager$getMediaFile$4, mediaFileCacheManager$getMediaFile$3);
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

    public final Object f(String str, Continuation continuation) {
        return ki1.S(this.d.a(), new MediaFileCacheManager$getMediaFileMetadata$4(this, str, null), continuation);
    }

    public final File g(String str) {
        byte[] bArrDigest;
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(bytes);
            bArrDigest = messageDigest.digest();
        } catch (Throwable unused) {
            bArrDigest = null;
        }
        String string = bArrDigest == null ? null : new BigInteger(bArrDigest).abs().toString(36);
        if (string != null) {
            return new File(this.a, string);
        }
        return null;
    }

    public final void h(final File file, final Object obj) {
        file.getClass();
        obj.getClass();
        this.e.a("MediaFileCacheManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$holdMediaFile$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Hold media file " + file.getName() + ", holder: " + obj;
            }
        });
        synchronized (this.j) {
            try {
                Set linkedHashSet = (Set) this.k.get(file.getPath());
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    LinkedHashMap linkedHashMap = this.k;
                    String path = file.getPath();
                    path.getClass();
                    linkedHashMap.put(path, linkedHashSet);
                }
                linkedHashSet.add(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.a("MediaFileCacheManager", new MediaFileCacheManager$printHolderStat$1(this));
    }

    public final void i() {
        yc6 yc6Var = this.g;
        if (yc6Var.a.c) {
            this.e.a("MediaFileCacheManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$onLowDiskSpace$1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Cleanup is triggered by low disk space event";
                }
            });
            ki1.C((ws1) this.f.getValue(), null, null, new MediaFileCacheManager$onLowDiskSpace$2(this, yc6Var, null), 3);
        }
    }

    public final void j() {
        yc6 yc6Var = this.g;
        if (yc6Var.a.a) {
            this.e.a("MediaFileCacheManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$onSessionStarted$1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "Cleanup is triggered by new session event";
                }
            });
            ki1.C((ws1) this.f.getValue(), null, null, new MediaFileCacheManager$onSessionStarted$2(this, yc6Var, null), 3);
        }
    }

    public final void k(final Object obj) {
        obj.getClass();
        this.e.a("MediaFileCacheManager", new Function0<String>() { // from class: io.bidmachine.util.cache.MediaFileCacheManager$unholdMediaFiles$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Unhold holder's media files, holder: " + obj;
            }
        });
        synchronized (this.j) {
            try {
                for (String str : CollectionsKt.q0(this.k.keySet())) {
                    Set set = (Set) this.k.get(str);
                    if (set != null) {
                        set.remove(obj);
                    }
                    if (set != null && set.isEmpty()) {
                        this.k.remove(str);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e.a("MediaFileCacheManager", new MediaFileCacheManager$printHolderStat$1(this));
    }
}
