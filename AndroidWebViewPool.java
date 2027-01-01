package com.unity3d.ads.adplayer.webviewpool;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebViewClientCompat;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.aj1;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.ws1;
import defpackage.zi1;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000 32\u00020\u0001:\u00013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0013H\u0083@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fH\u0096@¢\u0006\u0004\b \u0010\u001fJ\u0018\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b!\u0010\u0010J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\"\u0010\u0010J\u0018\u0010#\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b#\u0010\u0010J\u0010\u0010%\u001a\u00020\fH\u0090@¢\u0006\u0004\b$\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/unity3d/ads/adplayer/webviewpool/AndroidWebViewPool;", "Lcom/unity3d/ads/adplayer/webviewpool/WebViewPool;", "Landroid/content/Context;", "context", "Lns1;", "mainDispatcher", "Lcom/unity3d/ads/core/domain/GetCachedAsset;", "getCachedAsset", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "<init>", "(Landroid/content/Context;Lns1;Lcom/unity3d/ads/core/domain/GetCachedAsset;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;)V", "Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;", "entry", "", "isHealthy", "(Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "destroyEntry", "Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "createClient", "()Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "client", "Landroid/webkit/WebView;", "createWebView", "(Lcom/unity3d/ads/adplayer/AndroidWebViewClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", TJAdUnitConstants.String.SIZE, "initialize", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireFreshEntry", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireForShow", "resetEntry", "enqueueRecycled", "release", "createFreshEntry$unity_ads_defaultRelease", "createFreshEntry", "Landroid/content/Context;", "Lns1;", "Lcom/unity3d/ads/core/domain/GetCachedAsset;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "freshViews", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "recycledViews", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "poolSize", "I", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AndroidWebViewPool implements WebViewPool {
    private static final long ACQUIRE_TIMEOUT_MS = 2000;
    private static final long HEALTH_CHECK_TIMEOUT_MS = 500;

    @NotNull
    private final Context context;

    @NotNull
    private final ConcurrentLinkedQueue<PoolEntry> freshViews;

    @NotNull
    private final GetCachedAsset getCachedAsset;

    @NotNull
    private final AtomicBoolean isInitialized;

    @NotNull
    private final ns1 mainDispatcher;
    private volatile int poolSize;

    @NotNull
    private final ConcurrentLinkedQueue<PoolEntry> recycledViews;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", i = {0}, l = {58, 69}, m = "acquireForShow$suspendImpl", n = {"$this"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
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
            return AndroidWebViewPool.acquireForShow$suspendImpl(AndroidWebViewPool.this, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireForShow$2", f = "AndroidWebViewPool.kt", i = {0, 0, 1}, l = {62, 63}, m = "invokeSuspend", n = {"queue", "entry", "queue"}, s = {"L$1", "L$2", "L$1"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super PoolEntry>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWebViewPool.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super PoolEntry> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x004d A[PHI: r9
          0x004d: PHI (r9v6 java.util.Iterator) = (r9v5 java.util.Iterator), (r9v13 java.util.Iterator) binds: [B:10:0x0032, B:15:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:13:0x0053  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0053 -> B:14:0x0059). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0093 -> B:14:0x0059). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L32
                if (r1 == r4) goto L22
                if (r1 != r3) goto L1c
                java.lang.Object r1 = r8.L$1
                java.util.concurrent.ConcurrentLinkedQueue r1 = (java.util.concurrent.ConcurrentLinkedQueue) r1
                java.lang.Object r5 = r8.L$0
                java.util.Iterator r5 = (java.util.Iterator) r5
                kotlin.b.b(r9)
                r9 = r5
                goto L59
            L1c:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r8)
                return r2
            L22:
                java.lang.Object r1 = r8.L$2
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r1
                java.lang.Object r5 = r8.L$1
                java.util.concurrent.ConcurrentLinkedQueue r5 = (java.util.concurrent.ConcurrentLinkedQueue) r5
                java.lang.Object r6 = r8.L$0
                java.util.Iterator r6 = (java.util.Iterator) r6
                kotlin.b.b(r9)
                goto L79
            L32:
                kotlin.b.b(r9)
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getFreshViews$p(r9)
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r1 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r1 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getRecycledViews$p(r1)
                java.util.concurrent.ConcurrentLinkedQueue[] r9 = new java.util.concurrent.ConcurrentLinkedQueue[]{r9, r1}
                java.util.List r9 = defpackage.cd1.i(r9)
                java.util.Iterator r9 = r9.iterator()
            L4d:
                boolean r1 = r9.hasNext()
                if (r1 == 0) goto L96
                java.lang.Object r1 = r9.next()
                java.util.concurrent.ConcurrentLinkedQueue r1 = (java.util.concurrent.ConcurrentLinkedQueue) r1
            L59:
                java.lang.Object r5 = r1.poll()
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r5 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r5
                if (r5 != 0) goto L62
                goto L4d
            L62:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r8.L$0 = r9
                r8.L$1 = r1
                r8.L$2 = r5
                r8.label = r4
                java.lang.Object r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$isHealthy(r6, r5, r8)
                if (r6 != r0) goto L73
                goto L92
            L73:
                r7 = r6
                r6 = r9
                r9 = r7
                r7 = r5
                r5 = r1
                r1 = r7
            L79:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L82
                return r1
            L82:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r8.L$0 = r6
                r8.L$1 = r5
                r8.L$2 = r2
                r8.label = r3
                java.lang.Object r9 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$destroyEntry(r9, r1, r8)
                if (r9 != r0) goto L93
            L92:
                return r0
            L93:
                r1 = r5
                r9 = r6
                goto L59
            L96:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireFreshEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/adplayer/webviewpool/PoolEntry;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$acquireFreshEntry$2", f = "AndroidWebViewPool.kt", i = {0}, l = {49, 50}, m = "invokeSuspend", n = {"entry"}, s = {"L$0"})
    public static final class C28972 extends SuspendLambda implements Function2<ws1, Continuation<? super PoolEntry>, Object> {
        Object L$0;
        int label;

        public C28972(Continuation<? super C28972> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWebViewPool.this.new C28972(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super PoolEntry> continuation) {
            return ((C28972) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0033  */
        /* JADX WARN: Code duplicated, block: B:15:0x0040 A[PHI: r1 r6
          0x0040: PHI (r1v2 com.unity3d.ads.adplayer.webviewpool.PoolEntry) = (r1v3 com.unity3d.ads.adplayer.webviewpool.PoolEntry), (r1v7 com.unity3d.ads.adplayer.webviewpool.PoolEntry) binds: [B:13:0x003d, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]
          0x0040: PHI (r6v5 java.lang.Object) = (r6v11 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x003d, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:17:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0049  */
        /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
        
            if (r6.destroyEntry(r1, r5) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0053 -> B:21:0x0056). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L19
                if (r1 != r3) goto L13
                kotlin.b.b(r6)
                goto L56
            L13:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r5)
                return r2
            L19:
                java.lang.Object r1 = r5.L$0
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r1
                kotlin.b.b(r6)
                goto L40
            L21:
                kotlin.b.b(r6)
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getFreshViews$p(r6)
                java.lang.Object r6 = r6.poll()
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r6 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r6
                r1 = r6
            L31:
                if (r1 == 0) goto L64
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r5.L$0 = r1
                r5.label = r4
                java.lang.Object r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$isHealthy(r6, r1, r5)
                if (r6 != r0) goto L40
                goto L55
            L40:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L49
                return r1
            L49:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                r5.L$0 = r2
                r5.label = r3
                java.lang.Object r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$destroyEntry(r6, r1, r5)
                if (r6 != r0) goto L56
            L55:
                return r0
            L56:
                com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.this
                java.util.concurrent.ConcurrentLinkedQueue r6 = com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.access$getFreshViews$p(r6)
                java.lang.Object r6 = r6.poll()
                r1 = r6
                com.unity3d.ads.adplayer.webviewpool.PoolEntry r1 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r1
                goto L31
            L64:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C28972.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$createWebView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Landroid/webkit/WebView;", "<anonymous>", "(Lws1;)Landroid/webkit/WebView;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$createWebView$2", f = "AndroidWebViewPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28982 extends SuspendLambda implements Function2<ws1, Continuation<? super WebView>, Object> {
        final /* synthetic */ AndroidWebViewClient $client;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28982(AndroidWebViewClient androidWebViewClient, Continuation<? super C28982> continuation) {
            super(2, continuation);
            this.$client = androidWebViewClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWebViewPool.this.new C28982(this.$client, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super WebView> continuation) {
            return ((C28982) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            WebView webView = new WebView(AndroidWebViewPool.this.context);
            AndroidWebViewClient androidWebViewClient = this.$client;
            WebSettings settings = webView.getSettings();
            settings.setAllowFileAccess(false);
            settings.setBlockNetworkImage(false);
            settings.setBlockNetworkLoads(false);
            settings.setBuiltInZoomControls(false);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(false);
            settings.setDisplayZoomControls(false);
            settings.setDomStorageEnabled(false);
            settings.setGeolocationEnabled(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setJavaScriptEnabled(true);
            settings.setLoadWithOverviewMode(false);
            settings.setLoadsImagesAutomatically(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setMixedContentMode(1);
            settings.setNeedInitialFocus(true);
            settings.setSupportMultipleWindows(false);
            settings.setSupportZoom(false);
            settings.setUseWideViewPort(true);
            webView.setWebViewClient(androidWebViewClient);
            webView.setHorizontalScrollBarEnabled(false);
            webView.setVerticalScrollBarEnabled(false);
            webView.setInitialScale(0);
            webView.setBackgroundColor(0);
            webView.setBackgroundResource(0);
            return webView;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$destroyEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$destroyEntry$2", f = "AndroidWebViewPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C28992 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ PoolEntry $entry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C28992(PoolEntry poolEntry, Continuation<? super C28992> continuation) {
            super(2, continuation);
            this.$entry = poolEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C28992(this.$entry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C28992) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.$entry.getWebView().destroy();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", i = {0, 0}, l = {41}, m = "initialize$suspendImpl", n = {"$this", TJAdUnitConstants.String.SIZE}, s = {"L$0", "I$0"})
    public static final class C29001 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C29001(Continuation<? super C29001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.initialize$suspendImpl(AndroidWebViewPool.this, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", i = {}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "isHealthy", n = {}, s = {})
    public static final class C29011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29011(Continuation<? super C29011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.this.isHealthy(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2", f = "AndroidWebViewPool.kt", i = {0}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
    public static final class C29022 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
        final /* synthetic */ PoolEntry $entry;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$isHealthy$2$1", f = "AndroidWebViewPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            final /* synthetic */ PoolEntry $entry;
            final /* synthetic */ zi1 $result;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PoolEntry poolEntry, zi1 zi1Var, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$entry = poolEntry;
                this.$result = zi1Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(zi1 zi1Var, String str) {
                ((aj1) zi1Var).e0(Boolean.valueOf(str != null));
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$entry, this.$result, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                WebView webView = this.$entry.getWebView();
                final zi1 zi1Var = this.$result;
                webView.evaluateJavascript("1", new ValueCallback() { // from class: com.unity3d.ads.adplayer.webviewpool.a
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj2) {
                        AndroidWebViewPool.C29022.AnonymousClass1.invokeSuspend$lambda$0(zi1Var, (String) obj2);
                    }
                });
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29022(PoolEntry poolEntry, Continuation<? super C29022> continuation) {
            super(2, continuation);
            this.$entry = poolEntry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWebViewPool.this.new C29022(this.$entry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
            return ((C29022) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            zi1 aj1Var;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                aj1Var = new aj1();
                ns1 ns1Var = AndroidWebViewPool.this.mainDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$entry, aj1Var, null);
                this.L$0 = aj1Var;
                this.label = 1;
                if (ki1.S(ns1Var, anonymousClass1, this) != coroutine_suspended) {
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
            aj1Var = (zi1) this.L$0;
            b.b(obj);
            this.L$0 = null;
            this.label = 2;
            Object objM = ((aj1) aj1Var).m(this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", i = {}, l = {113, 113}, m = "release$suspendImpl", n = {}, s = {})
    public static final class C29031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C29031(Continuation<? super C29031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.release$suspendImpl(AndroidWebViewPool.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool", f = "AndroidWebViewPool.kt", i = {0, 0, 0, 1, 1, 2, 2}, l = {83, 95, 97}, m = "resetEntry$suspendImpl", n = {"$this", "entry", "blankLoaded", "$this", "entry", "entry", "freshClient"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
    public static final class C29041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C29041(Continuation<? super C29041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewPool.resetEntry$suspendImpl(AndroidWebViewPool.this, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$2", f = "AndroidWebViewPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29052 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ PoolEntry $entry;
        final /* synthetic */ AndroidWebViewPool$resetEntry$resetClient$1 $resetClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29052(PoolEntry poolEntry, AndroidWebViewPool$resetEntry$resetClient$1 androidWebViewPool$resetEntry$resetClient$1, Continuation<? super C29052> continuation) {
            super(2, continuation);
            this.$entry = poolEntry;
            this.$resetClient = androidWebViewPool$resetEntry$resetClient$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29052(this.$entry, this.$resetClient, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C29052) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            ViewParent parent = this.$entry.getWebView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this.$entry.getWebView());
            }
            this.$entry.getWebView().removeJavascriptInterface("webviewbridge");
            this.$entry.getWebView().setWebViewClient(this.$resetClient);
            this.$entry.getWebView().loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.$entry.getWebView().clearHistory();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$3", f = "AndroidWebViewPool.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ zi1 $blankLoaded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(zi1 zi1Var, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$blankLoaded = zi1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$blankLoaded, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                zi1 zi1Var = this.$blankLoaded;
                this.label = 1;
                if (((aj1) zi1Var).m(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$4", f = "AndroidWebViewPool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ PoolEntry $entry;
        final /* synthetic */ AndroidWebViewClient $freshClient;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(PoolEntry poolEntry, AndroidWebViewClient androidWebViewClient, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$entry = poolEntry;
            this.$freshClient = androidWebViewClient;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$entry, this.$freshClient, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.$entry.getWebView().setWebViewClient(this.$freshClient);
            return Unit.a;
        }
    }

    public AndroidWebViewPool(@NotNull Context context, @NotNull ns1 ns1Var, @NotNull GetCachedAsset getCachedAsset, @NotNull SendDiagnosticEvent sendDiagnosticEvent) {
        context.getClass();
        ns1Var.getClass();
        getCachedAsset.getClass();
        sendDiagnosticEvent.getClass();
        this.context = context;
        this.mainDispatcher = ns1Var;
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.freshViews = new ConcurrentLinkedQueue<>();
        this.recycledViews = new ConcurrentLinkedQueue<>();
        this.isInitialized = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object acquireForShow$suspendImpl(AndroidWebViewPool androidWebViewPool, Continuation<? super PoolEntry> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = androidWebViewPool.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = androidWebViewPool.new AnonymousClass1(continuation);
        }
        Object objK = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            b.b(objK);
            AnonymousClass2 anonymousClass2 = androidWebViewPool.new AnonymousClass2(null);
            anonymousClass1.L$0 = androidWebViewPool;
            anonymousClass1.label = 1;
            objK = c.k(2000L, anonymousClass2, anonymousClass1);
            if (objK != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                b.b(objK);
                return objK;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        androidWebViewPool = (AndroidWebViewPool) anonymousClass1.L$0;
        b.b(objK);
        PoolEntry poolEntry = (PoolEntry) objK;
        if (poolEntry != null) {
            return poolEntry;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object objCreateFreshEntry$unity_ads_defaultRelease = androidWebViewPool.createFreshEntry$unity_ads_defaultRelease(anonymousClass1);
        return objCreateFreshEntry$unity_ads_defaultRelease == coroutine_suspended ? coroutine_suspended : objCreateFreshEntry$unity_ads_defaultRelease;
    }

    public static /* synthetic */ Object acquireFreshEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, Continuation<? super PoolEntry> continuation) {
        return c.k(2000L, androidWebViewPool.new C28972(null), continuation);
    }

    private final AndroidWebViewClient createClient() {
        return new AndroidWebViewClient(this.getCachedAsset, this.sendDiagnosticEvent);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object createFreshEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, Continuation<? super PoolEntry> continuation) {
        AndroidWebViewPool$createFreshEntry$1 androidWebViewPool$createFreshEntry$1;
        AndroidWebViewClient androidWebViewClient;
        if (continuation instanceof AndroidWebViewPool$createFreshEntry$1) {
            androidWebViewPool$createFreshEntry$1 = (AndroidWebViewPool$createFreshEntry$1) continuation;
            int i2 = androidWebViewPool$createFreshEntry$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                androidWebViewPool$createFreshEntry$1.label = i2 - Integer.MIN_VALUE;
            } else {
                androidWebViewPool$createFreshEntry$1 = new AndroidWebViewPool$createFreshEntry$1(androidWebViewPool, continuation);
            }
        } else {
            androidWebViewPool$createFreshEntry$1 = new AndroidWebViewPool$createFreshEntry$1(androidWebViewPool, continuation);
        }
        Object obj = androidWebViewPool$createFreshEntry$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = androidWebViewPool$createFreshEntry$1.label;
        if (i3 == 0) {
            b.b(obj);
            AndroidWebViewClient androidWebViewClientCreateClient = androidWebViewPool.createClient();
            androidWebViewPool$createFreshEntry$1.L$0 = androidWebViewClientCreateClient;
            androidWebViewPool$createFreshEntry$1.label = 1;
            Object objCreateWebView = androidWebViewPool.createWebView(androidWebViewClientCreateClient, androidWebViewPool$createFreshEntry$1);
            if (objCreateWebView == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objCreateWebView;
            androidWebViewClient = androidWebViewClientCreateClient;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            androidWebViewClient = (AndroidWebViewClient) androidWebViewPool$createFreshEntry$1.L$0;
            b.b(obj);
        }
        return new PoolEntry((WebView) obj, androidWebViewClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetJavaScriptEnabled"})
    public final Object createWebView(AndroidWebViewClient androidWebViewClient, Continuation<? super WebView> continuation) {
        return ki1.S(this.mainDispatcher, new C28982(androidWebViewClient, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object destroyEntry(PoolEntry poolEntry, Continuation<? super Unit> continuation) throws Throwable {
        Object objS = ki1.S(this.mainDispatcher, new C28992(poolEntry, null), continuation);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static /* synthetic */ Object enqueueRecycled$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, Continuation<? super Unit> continuation) throws Throwable {
        if (androidWebViewPool.recycledViews.size() < androidWebViewPool.poolSize) {
            androidWebViewPool.recycledViews.offer(poolEntry);
            return Unit.a;
        }
        Object objDestroyEntry = androidWebViewPool.destroyEntry(poolEntry, continuation);
        return objDestroyEntry == m55.getCOROUTINE_SUSPENDED() ? objDestroyEntry : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006a -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static /* synthetic */ java.lang.Object initialize$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6, int r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C29001
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1 r0 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C29001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1 r0 = new com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$initialize$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L3a
            int r6 = r0.I$1
            int r7 = r0.I$0
            java.lang.Object r2 = r0.L$1
            java.util.concurrent.ConcurrentLinkedQueue r2 = (java.util.concurrent.ConcurrentLinkedQueue) r2
            java.lang.Object r4 = r0.L$0
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r4 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool) r4
            kotlin.b.b(r8)
            r5 = r0
            r0 = r7
            r7 = r4
        L37:
            r4 = r2
            r2 = r5
            goto L6e
        L3a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L41:
            kotlin.b.b(r8)
            r6.poolSize = r7
            java.util.concurrent.atomic.AtomicBoolean r8 = r6.isInitialized
            r2 = 0
            boolean r8 = r8.compareAndSet(r2, r3)
            if (r8 != 0) goto L52
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L52:
            r8 = r7
            r7 = r6
            r6 = r2
        L55:
            if (r6 >= r8) goto L75
            java.util.concurrent.ConcurrentLinkedQueue<com.unity3d.ads.adplayer.webviewpool.PoolEntry> r2 = r7.freshViews
            r0.L$0 = r7
            r0.L$1 = r2
            r0.I$0 = r8
            r0.I$1 = r6
            r0.label = r3
            java.lang.Object r4 = r7.createFreshEntry$unity_ads_defaultRelease(r0)
            if (r4 != r1) goto L6a
            return r1
        L6a:
            r5 = r0
            r0 = r8
            r8 = r4
            goto L37
        L6e:
            r4.offer(r8)
            int r6 = r6 + r3
            r8 = r0
            r0 = r2
            goto L55
        L75:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.initialize$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isHealthy(PoolEntry poolEntry, Continuation<? super Boolean> continuation) {
        C29011 c29011;
        if (continuation instanceof C29011) {
            c29011 = (C29011) continuation;
            int i2 = c29011.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29011.label = i2 - Integer.MIN_VALUE;
            } else {
                c29011 = new C29011(continuation);
            }
        } else {
            c29011 = new C29011(continuation);
        }
        Object objK = c29011.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29011.label;
        if (i3 == 0) {
            b.b(objK);
            C29022 c29022 = new C29022(poolEntry, null);
            c29011.label = 1;
            objK = c.k(500L, c29022, c29011);
            if (objK == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objK);
        }
        Boolean bool = (Boolean) objK;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r6.enqueueRecycled((com.unity3d.ads.adplayer.webviewpool.PoolEntry) r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object release$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6, com.unity3d.ads.adplayer.webviewpool.PoolEntry r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C29031
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1 r0 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.C29031) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1 r0 = new com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$release$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r8)
            goto L56
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L33:
            java.lang.Object r6 = r0.L$0
            com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool r6 = (com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool) r6
            kotlin.b.b(r8)
            goto L49
        L3b:
            kotlin.b.b(r8)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r6.resetEntry(r7, r0)
            if (r8 != r1) goto L49
            goto L55
        L49:
            com.unity3d.ads.adplayer.webviewpool.PoolEntry r8 = (com.unity3d.ads.adplayer.webviewpool.PoolEntry) r8
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r6 = r6.enqueueRecycled(r8, r0)
            if (r6 != r1) goto L56
        L55:
            return r1
        L56:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool.release$suspendImpl(com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool, com.unity3d.ads.adplayer.webviewpool.PoolEntry, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$resetClient$1] */
    public static Object resetEntry$suspendImpl(AndroidWebViewPool androidWebViewPool, PoolEntry poolEntry, Continuation<? super PoolEntry> continuation) {
        C29041 c29041;
        AndroidWebViewPool androidWebViewPool2;
        zi1 zi1Var;
        PoolEntry poolEntry2;
        AndroidWebViewPool androidWebViewPool3;
        AndroidWebViewClient androidWebViewClientCreateClient;
        ns1 ns1Var;
        AnonymousClass4 anonymousClass4;
        PoolEntry poolEntry3;
        AndroidWebViewClient androidWebViewClient;
        if (continuation instanceof C29041) {
            c29041 = (C29041) continuation;
            int i2 = c29041.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29041.label = i2 - Integer.MIN_VALUE;
            } else {
                c29041 = androidWebViewPool.new C29041(continuation);
            }
        } else {
            c29041 = androidWebViewPool.new C29041(continuation);
        }
        Object obj = c29041.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29041.label;
        if (i3 == 0) {
            b.b(obj);
            final aj1 aj1Var = new aj1();
            ?? r2 = new WebViewClientCompat() { // from class: com.unity3d.ads.adplayer.webviewpool.AndroidWebViewPool$resetEntry$resetClient$1
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    view.getClass();
                    url.getClass();
                    if (Intrinsics.b(url, AndroidWebViewClient.BLANK_PAGE)) {
                        ((aj1) aj1Var).e0(Unit.a);
                    }
                }
            };
            ns1 ns1Var2 = androidWebViewPool.mainDispatcher;
            C29052 c29052 = new C29052(poolEntry, r2, null);
            c29041.L$0 = androidWebViewPool;
            c29041.L$1 = poolEntry;
            c29041.L$2 = aj1Var;
            c29041.label = 1;
            if (ki1.S(ns1Var2, c29052, c29041) != coroutine_suspended) {
                androidWebViewPool2 = androidWebViewPool;
                zi1Var = aj1Var;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            zi1Var = (zi1) c29041.L$2;
            poolEntry = (PoolEntry) c29041.L$1;
            androidWebViewPool2 = (AndroidWebViewPool) c29041.L$0;
            b.b(obj);
        } else {
            if (i3 == 2) {
                poolEntry2 = (PoolEntry) c29041.L$1;
                androidWebViewPool3 = (AndroidWebViewPool) c29041.L$0;
                b.b(obj);
                androidWebViewClientCreateClient = androidWebViewPool3.createClient();
                ns1Var = androidWebViewPool3.mainDispatcher;
                anonymousClass4 = new AnonymousClass4(poolEntry2, androidWebViewClientCreateClient, null);
                c29041.L$0 = poolEntry2;
                c29041.L$1 = androidWebViewClientCreateClient;
                c29041.label = 3;
                if (ki1.S(ns1Var, anonymousClass4, c29041) != coroutine_suspended) {
                    poolEntry3 = poolEntry2;
                    androidWebViewClient = androidWebViewClientCreateClient;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            androidWebViewClient = (AndroidWebViewClient) c29041.L$1;
            poolEntry3 = (PoolEntry) c29041.L$0;
            b.b(obj);
        }
        return new PoolEntry(poolEntry3.getWebView(), androidWebViewClient);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(zi1Var, null);
        c29041.L$0 = androidWebViewPool2;
        c29041.L$1 = poolEntry;
        c29041.L$2 = null;
        c29041.label = 2;
        if (c.k(500L, anonymousClass3, c29041) != coroutine_suspended) {
            poolEntry2 = poolEntry;
            androidWebViewPool3 = androidWebViewPool2;
            androidWebViewClientCreateClient = androidWebViewPool3.createClient();
            ns1Var = androidWebViewPool3.mainDispatcher;
            anonymousClass4 = new AnonymousClass4(poolEntry2, androidWebViewClientCreateClient, null);
            c29041.L$0 = poolEntry2;
            c29041.L$1 = androidWebViewClientCreateClient;
            c29041.label = 3;
            if (ki1.S(ns1Var, anonymousClass4, c29041) != coroutine_suspended) {
                poolEntry3 = poolEntry2;
                androidWebViewClient = androidWebViewClientCreateClient;
                return new PoolEntry(poolEntry3.getWebView(), androidWebViewClient);
            }
        }
        return coroutine_suspended;
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    @Nullable
    public Object acquireForShow(@NotNull Continuation<? super PoolEntry> continuation) {
        return acquireForShow$suspendImpl(this, continuation);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    @Nullable
    public Object acquireFreshEntry(@NotNull Continuation<? super PoolEntry> continuation) {
        return acquireFreshEntry$suspendImpl(this, continuation);
    }

    @Nullable
    public Object createFreshEntry$unity_ads_defaultRelease(@NotNull Continuation<? super PoolEntry> continuation) {
        return createFreshEntry$suspendImpl(this, continuation);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    @Nullable
    public Object enqueueRecycled(@NotNull PoolEntry poolEntry, @NotNull Continuation<? super Unit> continuation) {
        return enqueueRecycled$suspendImpl(this, poolEntry, continuation);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    @Nullable
    public Object initialize(int i2, @NotNull Continuation<? super Unit> continuation) {
        return initialize$suspendImpl(this, i2, continuation);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    @Nullable
    public Object release(@NotNull PoolEntry poolEntry, @NotNull Continuation<? super Unit> continuation) {
        return release$suspendImpl(this, poolEntry, continuation);
    }

    @Override // com.unity3d.ads.adplayer.webviewpool.WebViewPool
    @Nullable
    public Object resetEntry(@NotNull PoolEntry poolEntry, @NotNull Continuation<? super PoolEntry> continuation) {
        return resetEntry$suspendImpl(this, poolEntry, continuation);
    }
}
