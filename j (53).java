package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.a0;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.internal.n0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d.a;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qub;
import defpackage.rv;
import defpackage.u82;
import defpackage.ws1;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j {
    public final int a;
    public final boolean b;
    public final double c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$getMediaFile$2", f = "MediaCacheRepository.kt", i = {0, 1, 1, 1}, l = {372, 160}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "dstFile", "tmpFile"}, s = {"L$0", "L$0", "L$2", "L$3"})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super h>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public final /* synthetic */ String f;
        public final /* synthetic */ i g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, i iVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f = str;
            this.g = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super h> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f, this.g, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:70:0x019f A[Catch: all -> 0x0035, Exception -> 0x0038, TryCatch #0 {all -> 0x0035, blocks: (B:7:0x002e, B:68:0x0199, B:70:0x019f, B:72:0x01b3, B:75:0x01d5, B:87:0x01f4), top: B:93:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x01b3 A[Catch: all -> 0x0035, Exception -> 0x0038, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:7:0x002e, B:68:0x0199, B:70:0x019f, B:72:0x01b3, B:75:0x01d5, B:87:0x01f4), top: B:93:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x01d5 A[Catch: all -> 0x0035, Exception -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:7:0x002e, B:68:0x0199, B:70:0x019f, B:72:0x01b3, B:75:0x01d5, B:87:0x01f4), top: B:93:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x01de  */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x01b3, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            i iVar;
            String str;
            Mutex mutex2;
            Object objPutIfAbsent;
            Mutex mutex3;
            Object objS;
            File file;
            Mutex mutex4;
            File file2;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVar;
            h hVar;
            MolocoLogger molocoLogger;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            try {
                try {
                    if (i2 == 0) {
                        kotlin.b.b(obj);
                        if (this.f.length() == 0) {
                            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.k;
                        }
                        ConcurrentHashMap concurrentHashMap = this.g.f;
                        String str2 = this.f;
                        Object objA = concurrentHashMap.get(str2);
                        if (objA == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str2, (objA = rv.a()))) != null) {
                            objA = objPutIfAbsent;
                        }
                        Mutex mutex5 = (Mutex) objA;
                        i iVar2 = this.g;
                        String str3 = this.f;
                        this.a = mutex5;
                        this.b = iVar2;
                        this.c = str3;
                        this.e = 1;
                        if (mutex5.a(this) != coroutine_suspended) {
                            iVar = iVar2;
                            str = str3;
                            mutex2 = mutex5;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        file = (File) this.d;
                        file2 = (File) this.c;
                        String str4 = (String) this.b;
                        Mutex mutex6 = (Mutex) this.a;
                        try {
                            kotlin.b.b(obj);
                            objS = obj;
                            mutex4 = mutex6;
                            hVar = (h) objS;
                            if (hVar instanceof g) {
                                mutex4.b(null);
                                return hVar;
                            }
                            molocoLogger = MolocoLogger.INSTANCE;
                            MolocoLogger.debug$default(molocoLogger, "MediaCacheRepository", "Renaming tmp file to dst file", false, 4, null);
                            if (!file.renameTo(file2)) {
                                g gVar = new g(file2);
                                mutex4.b(null);
                                return gVar;
                            }
                            MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Renaming to dst file failed, dstFile exists: " + file2.exists(), null, false, 12, null);
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.p;
                            mutex4.b(null);
                            return fVar2;
                        } catch (Exception e) {
                            e = e;
                            str = str4;
                            mutex3 = mutex6;
                            Exception exc = e;
                            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to fetch media from url: " + str, exc, false, 8, null);
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVarA = k.a(exc);
                            mutex3.b(null);
                            return fVarA;
                        }
                    }
                    str = (String) this.c;
                    iVar = (i) this.b;
                    Mutex mutex7 = (Mutex) this.a;
                    kotlin.b.b(obj);
                    mutex2 = mutex7;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.e eVar = iVar.d;
                    n0 n0VarA = eVar.a();
                    if (n0VarA instanceof l0) {
                        n0VarA = eVar.c();
                    } else if (!(n0VarA instanceof m0)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (n0VarA instanceof l0) {
                        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to retrieve storageDir with error code: " + ((a0) ((l0) n0VarA).a).b, null, false, 12, null);
                        switch (((a0) ((l0) n0VarA).a).b) {
                            case 100:
                                fVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.c;
                                break;
                            case 101:
                                fVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.b;
                                break;
                            case 102:
                                fVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.a;
                                break;
                            default:
                                fVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.d;
                                break;
                        }
                        mutex2.b(null);
                        return fVar;
                    }
                    if (!(n0VarA instanceof m0)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    File file3 = (File) ((m0) n0VarA).a;
                    String strE = d0.e(str);
                    File file4 = new File(file3, strE);
                    if (file4.exists()) {
                        if (!file4.exists() || !com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c.i(file4).exists()) {
                            MolocoLogger.info$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Found asset in cache: ".concat(str), null, false, 12, null);
                            g gVar2 = new g(file4);
                            mutex2.b(null);
                            return gVar2;
                        }
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Media file was partially downloaded by ChunkedMediaDownloader. Deleting the file and redownloading", null, false, 12, null);
                        file4.delete();
                    }
                    File file5 = new File(file3, strE.concat("TEMP"));
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Asset not found in cache. Downloading to tmp file[already exists == " + file5.exists() + ']', false, 4, null);
                    if (file5.exists()) {
                        file5.delete();
                    }
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.d dVar = iVar.b;
                    this.a = mutex2;
                    this.b = str;
                    this.c = file4;
                    this.d = file5;
                    this.e = 2;
                    pa2 pa2Var = ow2.a;
                    objS = ki1.S(u82.b, dVar.new a(str, file5, null), this);
                    if (objS != coroutine_suspended) {
                        file = file5;
                        mutex4 = mutex2;
                        file2 = file4;
                        hVar = (h) objS;
                        if (hVar instanceof g) {
                            mutex4.b(null);
                            return hVar;
                        }
                        molocoLogger = MolocoLogger.INSTANCE;
                        MolocoLogger.debug$default(molocoLogger, "MediaCacheRepository", "Renaming tmp file to dst file", false, 4, null);
                        if (!file.renameTo(file2)) {
                            g gVar3 = new g(file2);
                            mutex4.b(null);
                            return gVar3;
                        }
                        MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Renaming to dst file failed, dstFile exists: " + file2.exists(), null, false, 12, null);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVar3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.p;
                        mutex4.b(null);
                        return fVar3;
                    }
                    return coroutine_suspended;
                } catch (Exception e2) {
                    e = e2;
                    mutex3 = mutex2;
                    Exception exc2 = e;
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to fetch media from url: " + str, exc2, false, 8, null);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVarA2 = k.a(exc2);
                    mutex3.b(null);
                    return fVarA2;
                } catch (Throwable th) {
                    th = th;
                    mutex = mutex2;
                    mutex.b(null);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                mutex = "Failed to retrieve storageDir with error code: ";
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2", f = "MediaCacheRepository.kt", i = {0}, l = {372}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public final /* synthetic */ String f;
        public final /* synthetic */ i g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f1735h;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFile$2$1$1", f = "MediaCacheRepository.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            public int a;
            public final /* synthetic */ i b;
            public final /* synthetic */ String c;
            public final /* synthetic */ File d;
            public final /* synthetic */ String e;
            public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(i iVar, String str, File file, String str2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = iVar;
                this.c = str;
                this.d = file;
                this.e = str2;
                this.f = cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, this.c, this.d, this.e, this.f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.a;
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.c cVar = this.b.c;
                    String str = this.c;
                    File file = this.d;
                    String str2 = this.e;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar2 = this.f;
                    this.a = 1;
                    pa2 pa2Var = ow2.a;
                    if (ki1.S(u82.b, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b.C0335b(cVar, str, file, cVar2, str2, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                this.b.g.remove(this.c);
                this.b.f1734h.remove(this.c);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, i iVar, String str2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f = str;
            this.g = iVar;
            this.f1735h = str2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f, this.g, this.f1735h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            String str;
            String str2;
            i iVar;
            Object objPutIfAbsent;
            Object objPutIfAbsent2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.e;
            if (i2 == 0) {
                kotlin.b.b(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Streaming media for: " + this.f, null, false, 12, null);
                if (this.f.length() == 0) {
                    return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f.k);
                }
                ConcurrentHashMap concurrentHashMap = this.g.f;
                String str3 = this.f;
                Object objA = concurrentHashMap.get(str3);
                if (objA == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str3, (objA = rv.a()))) != null) {
                    objA = objPutIfAbsent;
                }
                mutex = (Mutex) objA;
                i iVar2 = this.g;
                String str4 = this.f;
                String str5 = this.f1735h;
                this.a = mutex;
                this.b = iVar2;
                this.c = str4;
                this.d = str5;
                this.e = 1;
                if (mutex.a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str5;
                str2 = str4;
                iVar = iVar2;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str6 = (String) this.d;
                String str7 = (String) this.c;
                i iVar3 = (i) this.b;
                Mutex mutex2 = (Mutex) this.a;
                kotlin.b.b(obj);
                str = str6;
                str2 = str7;
                iVar = iVar3;
                mutex = mutex2;
            }
            try {
                n0 n0VarC = iVar.c();
                HashSet hashSet = iVar.g;
                ConcurrentHashMap concurrentHashMap2 = iVar.f1734h;
                if (n0VarC instanceof l0) {
                    Object obj2 = ((l0) n0VarC).a;
                    mutex.b(null);
                    return obj2;
                }
                if (!(n0VarC instanceof m0)) {
                    throw new NoWhenBranchMatchedException();
                }
                File file = new File((File) ((m0) n0VarC).a, d0.e(str2));
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Going to download the media file to location: " + file.getAbsolutePath(), null, false, 12, null);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) concurrentHashMap2.get(str2);
                boolean zContains = hashSet.contains(str2);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.g gVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.i.a;
                if (zContains) {
                    MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Media file is already being downloaded, so returning in progress status for url: ".concat(str2), null, false, 12, null);
                    Object fVar = cVar != null ? cVar.a : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f(file, gVar);
                    mutex.b(null);
                    return fVar;
                }
                if (iVar.c.g(file)) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d(file);
                    mutex.b(null);
                    return dVar;
                }
                MolocoLogger.info$default(molocoLogger, "MediaCacheRepository", "Media file needs to be downloaded: ".concat(str2), null, false, 12, null);
                hashSet.add(str2);
                Object cVar2 = concurrentHashMap2.get(str2);
                if (cVar2 == null && (objPutIfAbsent2 = concurrentHashMap2.putIfAbsent(str2, (cVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.f(file, gVar))))) != null) {
                    cVar2 = objPutIfAbsent2;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c cVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.c) cVar2;
                ki1.C(iVar.e, null, null, new a(iVar, str2, file, str, cVar3, null), 3);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.h hVar = cVar3.a;
                mutex.b(null);
                return hVar;
            } catch (Throwable th) {
                mutex.b(null);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFileStatus$1", f = "MediaCacheRepository.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ File c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(File file, Continuation<? super d> continuation) {
            super(2, continuation);
            this.c = file;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((d) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.c, continuation);
            dVar.b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                ir3 ir3Var = (ir3) this.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.d(this.c);
                this.a = 1;
                if (ir3Var.emit(dVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$streamMediaFileStatus$cacheDir$1", f = "MediaCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class e extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ n0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(n0 n0Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.b = n0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((e) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ((l0) this.b).getClass();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.MediaCacheRepositoryImpl$tryCleanup$newCleanUpJob$1", f = "MediaCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class f extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(i iVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.b = iVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((f) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            n0 n0VarA = this.b.d.a();
            if (n0VarA instanceof m0) {
                i.b(this.b, (File) ((m0) n0VarA).a);
            } else {
                if (!(n0VarA instanceof l0)) {
                    l2c.g();
                    return null;
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to cleanup external cache directory", null, false, 12, null);
            }
            n0 n0VarC = this.b.d.c();
            if (n0VarC instanceof m0) {
                i.b(this.b, (File) ((m0) n0VarC).a);
            } else {
                if (!(n0VarC instanceof l0)) {
                    l2c.g();
                    return null;
                }
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", "Failed to cleanup internal cache directory", null, false, 12, null);
            }
            return Unit.a;
        }
    }

    public j(int i2, boolean z, double d2) {
        this.a = i2;
        this.b = z;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a == jVar.a && this.b == jVar.b && Double.compare(this.c, jVar.c) == 0;
    }

    public final int hashCode() {
        return Integer.hashCode(209715200) + ((Double.hashCode(this.c) + qub.a(Integer.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "MediaConfig(chunkSize=" + this.a + ", isStreamingEnabled=" + this.b + ", minStreamingPlayableDurationOnTimeoutSecs=" + this.c + ", mediaCacheDiskCleanUpLimit=209715200)";
    }
}
