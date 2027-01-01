package com.unity3d.ads.core.data.repository;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.data.repository.AndroidCacheRepository;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a67;
import defpackage.abc;
import defpackage.aj1;
import defpackage.bn6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.om3;
import defpackage.pn3;
import defpackage.qn3;
import defpackage.ss1;
import defpackage.t76;
import defpackage.u44;
import defpackage.um3;
import defpackage.ws1;
import defpackage.xca;
import defpackage.yca;
import defpackage.zi1;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018Jj\u0010)\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2,\b\u0002\u0010'\u001a&\b\u0001\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\"H\u0082@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u001bH\u0002¢\u0006\u0004\b.\u0010/J^\u00100\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2*\u0010'\u001a&\b\u0001\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\"H\u0096@¢\u0006\u0004\b0\u00101J(\u00105\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u001b2\u0006\u00104\u001a\u000203H\u0096@¢\u0006\u0004\b5\u00106J \u00107\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u00102\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b7\u00108J\u0018\u0010:\u001a\u00020(2\u0006\u00109\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u0002032\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u0018\u0010@\u001a\u0002032\u0006\u00109\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b@\u0010;J\u0015\u0010A\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020%H\u0096@¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020#H\u0096@¢\u0006\u0004\bE\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010GR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010GR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010HR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010IR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010JR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010KR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010LR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010MR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001b\u0010Y\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010S\u001a\u0004\bX\u0010U¨\u0006Z"}, d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidCacheRepository;", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "Lns1;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/GetCacheDirectory;", "getCacheDirectory", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "localCacheDataSource", "remoteCacheDataSource", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "cleanupDirectory", "Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;", "downloadPriorityQueue", "Lcom/unity3d/ads/core/domain/CreateFile;", "createFile", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/GetAssetFileName;", "getAssetFileName", "<init>", "(Lns1;Lcom/unity3d/ads/core/domain/GetCacheDirectory;Lcom/unity3d/ads/core/data/datasource/CacheDataSource;Lcom/unity3d/ads/core/data/datasource/CacheDataSource;Landroid/content/Context;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/services/core/network/domain/CleanupDirectory;Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;Lcom/unity3d/ads/core/domain/CreateFile;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/GetAssetFileName;)V", "Ljava/io/File;", "cacheDirectory", "", "url", "Lorg/json/JSONArray;", "headers", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "intervalMs", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "", "", "onProgress", "Lcom/unity3d/ads/core/data/model/CacheResult;", "getFileInternal", "(Ljava/io/File;Ljava/lang/String;Lorg/json/JSONArray;IILu44;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileFromRemote", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dirName", "initCacheDir", "(Ljava/lang/String;)Ljava/io/File;", "getFile", "(Ljava/lang/String;Lorg/json/JSONArray;IILu44;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "", "forceRemote", "getWebviewFile", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebviewFileFromDisk", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileName", "retrieveFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/model/CachedFile;", "cachedFile", "removeFile", "(Lcom/unity3d/ads/core/data/model/CachedFile;)Z", "doesFileExist", "getFilename", "(Ljava/lang/String;)Ljava/lang/String;", "clearCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCacheSize", "Lcom/unity3d/ads/core/domain/GetCacheDirectory;", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "Landroid/content/Context;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;", "Lcom/unity3d/ads/core/domain/CreateFile;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/GetAssetFileName;", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lws1;", "cacheDir$delegate", "Lkotlin/Lazy;", "getCacheDir", "()Ljava/io/File;", "cacheDir", "webviewCacheDir$delegate", "getWebviewCacheDir", "webviewCacheDir", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidCacheRepository implements CacheRepository {

    /* JADX INFO: renamed from: cacheDir$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cacheDir;

    @NotNull
    private final CleanupDirectory cleanupDirectory;

    @NotNull
    private final Context context;

    @NotNull
    private final CreateFile createFile;

    @NotNull
    private final DownloadPriorityQueue downloadPriorityQueue;

    @NotNull
    private final GetAssetFileName getAssetFileName;

    @NotNull
    private final GetCacheDirectory getCacheDirectory;

    @NotNull
    private final CacheDataSource localCacheDataSource;

    @NotNull
    private final CacheDataSource remoteCacheDataSource;

    @NotNull
    private final ws1 scope;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: webviewCacheDir$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy webviewCacheDir;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2", f = "AndroidCacheRepository.kt", i = {0, 0}, l = {144}, m = "invokeSuspend", n = {"shouldCleanCache", "nativeClearCacheStartTime"}, s = {"Z$0", "J$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        long J$0;
        boolean Z$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidCacheRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0071  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ae A[Catch: all -> 0x009c, TryCatch #1 {all -> 0x009c, blocks: (B:18:0x0094, B:28:0x00ba, B:23:0x00a2, B:25:0x00ae, B:27:0x00b2), top: B:57:0x005f }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00b2 A[Catch: all -> 0x009c, LOOP:0: B:26:0x00b0->B:27:0x00b2, LOOP_END, TryCatch #1 {all -> 0x009c, blocks: (B:18:0x0094, B:28:0x00ba, B:23:0x00a2, B:25:0x00ae, B:27:0x00b2), top: B:57:0x005f }] */
        /* JADX WARN: Code duplicated, block: B:44:0x01a2 A[Catch: Exception -> 0x0194, TryCatch #0 {Exception -> 0x0194, blocks: (B:36:0x015d, B:39:0x016e, B:47:0x01ad, B:42:0x0196, B:44:0x01a2, B:46:0x01a5), top: B:55:0x015d }] */
        /* JADX WARN: Code duplicated, block: B:46:0x01a5 A[Catch: Exception -> 0x0194, LOOP:1: B:45:0x01a3->B:46:0x01a5, LOOP_END, TryCatch #0 {Exception -> 0x0194, blocks: (B:36:0x015d, B:39:0x016e, B:47:0x01ad, B:42:0x0196, B:44:0x01a2, B:46:0x01a5), top: B:55:0x015d }] */
        /* JADX WARN: Instruction removed from duplicated block: B:25:0x00ae, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:44:0x01a2, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean cleanCache;
            long jB;
            Object cacheSize;
            long j;
            File[] fileArrListFiles;
            File[] fileArrListFiles2;
            int i2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                b.b(obj);
                cleanCache = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getDebugSettings().getCleanCache();
                yca.a.getClass();
                bn6.a.getClass();
                jB = bn6.b();
                AndroidCacheRepository androidCacheRepository = AndroidCacheRepository.this;
                this.Z$0 = cleanCache;
                this.J$0 = jB;
                this.label = 1;
                cacheSize = androidCacheRepository.getCacheSize(this);
                if (cacheSize == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j2 = this.J$0;
                boolean z = this.Z$0;
                b.b(obj);
                jB = j2;
                cacheSize = obj;
                cleanCache = z;
            }
            long jLongValue = ((Number) cacheSize).longValue();
            try {
                if (cleanCache) {
                    j = 1024;
                    fileArrListFiles2 = AndroidCacheRepository.this.getCacheDir().listFiles();
                    if (fileArrListFiles2 != null) {
                        for (File file : fileArrListFiles2) {
                            file.delete();
                        }
                    }
                } else {
                    try {
                        if (AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedAssetsConfiguration()) {
                            NativeConfigurationOuterClass.CachedAssetsConfiguration cachedAssetsConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedAssetsConfiguration();
                            j = 1024;
                            AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.getCacheDir(), cachedAssetsConfiguration.getMaxCachedAssetSizeMb(), cachedAssetsConfiguration.getMaxCachedAssetAgeMs());
                        } else {
                            j = 1024;
                            fileArrListFiles2 = AndroidCacheRepository.this.getCacheDir().listFiles();
                            if (fileArrListFiles2 != null) {
                                while (i2 < r9) {
                                    file.delete();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = 1024;
                        SendDiagnosticEvent sendDiagnosticEvent = AndroidCacheRepository.this.sendDiagnosticEvent;
                        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_ASSETS_FAILURE_TIME;
                        double dElapsedMillis = TimeExtensionsKt.elapsedMillis(new xca(jB));
                        Map mapC = t76.c(new Pair("size_kb", Boxing.boxInt((int) (jLongValue / j))));
                        Pair pair = new Pair("reason", th.getClass().getSimpleName());
                        String message = th.getMessage();
                        if (message == null) {
                            message = th.getClass().getSimpleName();
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, Boxing.boxDouble(dElapsedMillis), kotlin.collections.b.h(pair, new Pair("reason_debug", message)), mapC, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, PsExtractor.VIDEO_STREAM_MASK, (Object) null);
                    }
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_ASSETS_SUCCESS_TIME, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(new xca(jB))), (Map) null, t76.c(new Pair("size_kb", Boxing.boxInt((int) (jLongValue / j)))), (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 244, (Object) null);
            } catch (Throwable th2) {
                th = th2;
            }
            yca.a.getClass();
            bn6.a.getClass();
            long jB2 = bn6.b();
            if (cleanCache) {
                fileArrListFiles = AndroidCacheRepository.this.getWebviewCacheDir().listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(new xca(jB2))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            } else {
                try {
                    if (AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedWebviewFilesConfiguration()) {
                        NativeConfigurationOuterClass.CachedAssetsConfiguration cachedWebviewFilesConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedWebviewFilesConfiguration();
                        AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.getWebviewCacheDir(), cachedWebviewFilesConfiguration.getMaxCachedAssetSizeMb(), cachedWebviewFilesConfiguration.getMaxCachedAssetAgeMs());
                    } else {
                        fileArrListFiles = AndroidCacheRepository.this.getWebviewCacheDir().listFiles();
                        if (fileArrListFiles != null) {
                            while (i < r2) {
                                file2.delete();
                            }
                        }
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(new xca(jB2))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                } catch (Exception e) {
                    SendDiagnosticEvent sendDiagnosticEvent2 = AndroidCacheRepository.this.sendDiagnosticEvent;
                    DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_FAILURE_TIME;
                    Double dBoxDouble = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(new xca(jB2)));
                    Pair pair2 = new Pair("reason", e.getClass().getSimpleName());
                    String message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = e.getClass().getSimpleName();
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, diagnosticEventType2, dBoxDouble, kotlin.collections.b.h(pair2, new Pair("reason_debug", message2)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository", f = "AndroidCacheRepository.kt", i = {}, l = {135}, m = "doesFileExist", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheRepository.this.doesFileExist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2", f = "AndroidCacheRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29172 extends SuspendLambda implements Function2<ws1, Continuation<? super Long>, Object> {
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<File, Boolean> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, File.class, "isFile", "isFile()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(File file) {
                file.getClass();
                return Boolean.valueOf(file.isFile());
            }
        }

        public C29172(Continuation<? super C29172> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidCacheRepository.this.new C29172(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Long> continuation) {
            return ((C29172) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            om3 om3VarJ = um3.j(AndroidCacheRepository.this.getCacheDir(), FileWalkDirection.TOP_DOWN);
            AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
            anonymousClass1.getClass();
            pn3 pn3Var = new pn3(new qn3(om3VarJ, true, anonymousClass1));
            long length = 0;
            while (pn3Var.hasNext()) {
                length += ((File) pn3Var.next()).length();
            }
            return Boxing.boxLong(length);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2", f = "AndroidCacheRepository.kt", i = {0}, l = {120, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend", n = {"fileResult"}, s = {"L$0"})
    public static final class C29182 extends SuspendLambda implements Function2<ws1, Continuation<? super CacheResult>, Object> {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1", f = "AndroidCacheRepository.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ File $cacheDirectory;
            final /* synthetic */ zi1 $fileResult;
            final /* synthetic */ String $filename;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, zi1 zi1Var, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$fileResult = zi1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$fileResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AnonymousClass1 anonymousClass1;
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    b.b(obj);
                    CacheDataSource cacheDataSource = this.this$0.remoteCacheDataSource;
                    File file = this.$cacheDirectory;
                    String str = this.$filename;
                    String str2 = this.$url;
                    Integer numBoxInt = Boxing.boxInt(0);
                    this.label = 1;
                    anonymousClass1 = this;
                    obj = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, str, str2, numBoxInt, 0, null, anonymousClass1, 48, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                    anonymousClass1 = this;
                }
                ((aj1) anonymousClass1.$fileResult).e0((CacheResult) obj);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29182(String str, File file, Continuation<? super C29182> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$cacheDirectory = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidCacheRepository.this.new C29182(this.$url, this.$cacheDirectory, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CacheResult> continuation) {
            return ((C29182) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            zi1 zi1Var;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                String filename = AndroidCacheRepository.this.getFilename(this.$url);
                aj1 aj1Var = new aj1();
                DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, filename, this.$url, aj1Var, null);
                this.L$0 = aj1Var;
                this.label = 1;
                if (downloadPriorityQueue.invoke(0, anonymousClass1, this) != coroutine_suspended) {
                    zi1Var = aj1Var;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zi1Var = (zi1) this.L$0;
            b.b(obj);
            this.L$0 = null;
            this.label = 2;
            Object objM = ((aj1) zi1Var).m(this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/core/data/model/CacheResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2", f = "AndroidCacheRepository.kt", i = {0, 1}, l = {91, 98, 111}, m = "invokeSuspend", n = {"filename", "fileResult"}, s = {"L$0", "L$0"})
    public static final class C29192 extends SuspendLambda implements Function2<ws1, Continuation<? super CacheResult>, Object> {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ int $intervalMs;
        final /* synthetic */ u44 $onProgress;
        final /* synthetic */ int $priority;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1", f = "AndroidCacheRepository.kt", i = {}, l = {100, 107}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ File $cacheDirectory;
            final /* synthetic */ zi1 $fileResult;
            final /* synthetic */ String $filename;
            final /* synthetic */ int $intervalMs;
            final /* synthetic */ u44 $onProgress;
            final /* synthetic */ int $priority;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, int i2, zi1 zi1Var, int i3, u44 u44Var, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$priority = i2;
                this.$fileResult = zi1Var;
                this.$intervalMs = i3;
                this.$onProgress = u44Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$priority, this.$fileResult, this.$intervalMs, this.$onProgress, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
            
                if (r15 == r0) goto L19;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                    int r1 = r14.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1f
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L13
                    kotlin.b.b(r15)
                    r10 = r14
                    goto L73
                L13:
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    defpackage.j2b.h(r14)
                    r14 = 0
                    return r14
                L1a:
                    kotlin.b.b(r15)
                    r10 = r14
                    goto L44
                L1f:
                    kotlin.b.b(r15)
                    com.unity3d.ads.core.data.repository.AndroidCacheRepository r15 = r14.this$0
                    com.unity3d.ads.core.data.datasource.CacheDataSource r4 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getLocalCacheDataSource$p(r15)
                    java.io.File r5 = r14.$cacheDirectory
                    java.lang.String r6 = r14.$filename
                    java.lang.String r7 = r14.$url
                    int r15 = r14.$priority
                    java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r15)
                    r14.label = r3
                    r9 = 0
                    r10 = 0
                    r12 = 48
                    r13 = 0
                    r11 = r14
                    java.lang.Object r15 = com.unity3d.ads.core.data.datasource.CacheDataSource.DefaultImpls.getFile$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                    r10 = r11
                    if (r15 != r0) goto L44
                    goto L72
                L44:
                    com.unity3d.ads.core.data.model.CacheResult r15 = (com.unity3d.ads.core.data.model.CacheResult) r15
                    boolean r14 = r15 instanceof com.unity3d.ads.core.data.model.CacheResult.Success
                    if (r14 == 0) goto L54
                    zi1 r14 = r10.$fileResult
                    aj1 r14 = (defpackage.aj1) r14
                    r14.e0(r15)
                    kotlin.Unit r14 = kotlin.Unit.a
                    return r14
                L54:
                    com.unity3d.ads.core.data.repository.AndroidCacheRepository r14 = r10.this$0
                    com.unity3d.ads.core.data.datasource.CacheDataSource r3 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getRemoteCacheDataSource$p(r14)
                    java.io.File r4 = r10.$cacheDirectory
                    java.lang.String r5 = r10.$filename
                    java.lang.String r6 = r10.$url
                    int r14 = r10.$priority
                    java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
                    int r8 = r10.$intervalMs
                    u44 r9 = r10.$onProgress
                    r10.label = r2
                    java.lang.Object r15 = r3.getFile(r4, r5, r6, r7, r8, r9, r10)
                    if (r15 != r0) goto L73
                L72:
                    return r0
                L73:
                    com.unity3d.ads.core.data.model.CacheResult r15 = (com.unity3d.ads.core.data.model.CacheResult) r15
                    zi1 r14 = r10.$fileResult
                    aj1 r14 = (defpackage.aj1) r14
                    r14.e0(r15)
                    kotlin.Unit r14 = kotlin.Unit.a
                    return r14
                */
                throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository.C29192.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29192(String str, File file, int i2, int i3, u44 u44Var, Continuation<? super C29192> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$cacheDirectory = file;
            this.$priority = i2;
            this.$intervalMs = i3;
            this.$onProgress = u44Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidCacheRepository.this.new C29192(this.$url, this.$cacheDirectory, this.$priority, this.$intervalMs, this.$onProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super CacheResult> continuation) {
            return ((C29192) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00af A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object file$default;
            String str;
            zi1 zi1Var;
            Object objM;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                String filename = AndroidCacheRepository.this.getFilename(this.$url);
                CacheDataSource cacheDataSource = AndroidCacheRepository.this.localCacheDataSource;
                File file = this.$cacheDirectory;
                String str2 = this.$url;
                Integer numBoxInt = Boxing.boxInt(this.$priority);
                this.L$0 = filename;
                this.label = 1;
                file$default = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, filename, str2, numBoxInt, 0, null, this, 48, null);
                if (file$default != coroutine_suspended) {
                    str = filename;
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                String str3 = (String) this.L$0;
                b.b(obj);
                str = str3;
                file$default = obj;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zi1Var = (zi1) this.L$0;
                b.b(obj);
            }
            this.L$0 = null;
            this.label = 3;
            objM = ((aj1) zi1Var).m(this);
            if (objM != coroutine_suspended) {
                return coroutine_suspended;
            }
            return objM;
            CacheResult cacheResult = (CacheResult) file$default;
            if (cacheResult instanceof CacheResult.Success) {
                return cacheResult;
            }
            aj1 aj1Var = new aj1();
            DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
            int i3 = this.$priority;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, str, this.$url, i3, aj1Var, this.$intervalMs, this.$onProgress, null);
            this.L$0 = aj1Var;
            this.label = 2;
            if (downloadPriorityQueue.invoke(i3, anonymousClass1, this) != coroutine_suspended) {
                zi1Var = aj1Var;
                this.L$0 = null;
                this.label = 3;
                objM = ((aj1) zi1Var).m(this);
                if (objM != coroutine_suspended) {
                    return objM;
                }
            }
            return coroutine_suspended;
        }
    }

    public AndroidCacheRepository(@NotNull ns1 ns1Var, @NotNull GetCacheDirectory getCacheDirectory, @NotNull CacheDataSource cacheDataSource, @NotNull CacheDataSource cacheDataSource2, @NotNull Context context, @NotNull SessionRepository sessionRepository, @NotNull CleanupDirectory cleanupDirectory, @NotNull DownloadPriorityQueue downloadPriorityQueue, @NotNull CreateFile createFile, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull GetAssetFileName getAssetFileName) {
        ns1Var.getClass();
        getCacheDirectory.getClass();
        cacheDataSource.getClass();
        cacheDataSource2.getClass();
        context.getClass();
        sessionRepository.getClass();
        cleanupDirectory.getClass();
        downloadPriorityQueue.getClass();
        createFile.getClass();
        sendDiagnosticEvent.getClass();
        getAssetFileName.getClass();
        this.getCacheDirectory = getCacheDirectory;
        this.localCacheDataSource = cacheDataSource;
        this.remoteCacheDataSource = cacheDataSource2;
        this.context = context;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.downloadPriorityQueue = downloadPriorityQueue;
        this.createFile = createFile;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getAssetFileName = getAssetFileName;
        this.scope = abc.G(abc.G(abc.b(ns1Var), new ss1("CacheRepository")), a67.a);
        final int i2 = 0;
        this.cacheDir = a.b(new Function0(this) { // from class: pk
            public final /* synthetic */ AndroidCacheRepository b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                AndroidCacheRepository androidCacheRepository = this.b;
                switch (i3) {
                    case 0:
                        return AndroidCacheRepository.cacheDir_delegate$lambda$0(androidCacheRepository);
                    default:
                        return AndroidCacheRepository.webviewCacheDir_delegate$lambda$1(androidCacheRepository);
                }
            }
        });
        final int i3 = 1;
        this.webviewCacheDir = a.b(new Function0(this) { // from class: pk
            public final /* synthetic */ AndroidCacheRepository b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                AndroidCacheRepository androidCacheRepository = this.b;
                switch (i4) {
                    case 0:
                        return AndroidCacheRepository.cacheDir_delegate$lambda$0(androidCacheRepository);
                    default:
                        return AndroidCacheRepository.webviewCacheDir_delegate$lambda$1(androidCacheRepository);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File cacheDir_delegate$lambda$0(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_DIR_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDir() {
        return (File) this.cacheDir.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileFromRemote(File file, String str, Continuation<? super CacheResult> continuation) {
        return ki1.S(this.scope.getB(), new C29182(str, file, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, JSONArray jSONArray, int i2, int i3, u44 u44Var, Continuation<? super CacheResult> continuation) {
        return ki1.S(this.scope.getB(), new C29192(str, file, i2, i3, u44Var, null), continuation);
    }

    public static /* synthetic */ Object getFileInternal$default(AndroidCacheRepository androidCacheRepository, File file, String str, JSONArray jSONArray, int i2, int i3, u44 u44Var, Continuation continuation, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        int i5 = i3;
        if ((i4 & 32) != 0) {
            u44Var = null;
        }
        return androidCacheRepository.getFileInternal(file, str, jSONArray, i2, i5, u44Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getWebviewCacheDir() {
        return (File) this.webviewCacheDir.getValue();
    }

    private final File initCacheDir(String dirName) {
        boolean useFilesDir = this.sessionRepository.getFeatureFlags().getUseFilesDir();
        Context context = this.context;
        File filesDir = useFilesDir ? context.getFilesDir() : context.getCacheDir();
        GetCacheDirectory getCacheDirectory = this.getCacheDirectory;
        filesDir.getClass();
        File fileInvoke = getCacheDirectory.invoke(filesDir, dirName);
        fileInvoke.mkdirs();
        return fileInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File webviewCacheDir_delegate$lambda$1(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_WEBVIEW_DIR_NAME);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object clearCache(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objS = ki1.S(this.scope.getB(), new AnonymousClass2(null), continuation);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object doesFileExist(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRetrieveFile = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(objRetrieveFile);
            anonymousClass1.label = 1;
            objRetrieveFile = retrieveFile(str, anonymousClass1);
            if (objRetrieveFile == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objRetrieveFile);
        }
        return Boxing.boxBoolean(objRetrieveFile instanceof CacheResult.Success);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object getCacheSize(@NotNull Continuation<? super Long> continuation) {
        return ki1.S(this.scope.getB(), new C29172(null), continuation);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object getFile(@NotNull String str, @Nullable JSONArray jSONArray, int i2, int i3, @Nullable u44 u44Var, @NotNull Continuation<? super CacheResult> continuation) {
        return getFileInternal(getCacheDir(), str, jSONArray, i2, i3, u44Var, continuation);
    }

    @NotNull
    public final String getFilename(@NotNull String url) {
        url.getClass();
        return this.getAssetFileName.invoke(url);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object getWebviewFile(@NotNull String str, @NotNull String str2, boolean z, @NotNull Continuation<? super CacheResult> continuation) {
        File fileInvoke = this.createFile.invoke(getWebviewCacheDir(), str2);
        fileInvoke.mkdirs();
        return z ? getFileFromRemote(fileInvoke, str, continuation) : getFileInternal$default(this, fileInvoke, str, null, 0, 0, null, continuation, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object getWebviewFileFromDisk(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super CacheResult> continuation) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, this.createFile.invoke(getWebviewCacheDir(), str2), getFilename(str), str, Boxing.boxInt(0), 0, null, continuation, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public boolean removeFile(@NotNull CachedFile cachedFile) {
        cachedFile.getClass();
        File file = cachedFile.getFile();
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            return file.delete();
        }
        return false;
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    @Nullable
    public Object retrieveFile(@NotNull String str, @NotNull Continuation<? super CacheResult> continuation) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, getCacheDir(), str, null, null, 0, null, continuation, 60, null);
    }
}
