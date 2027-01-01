package com.unity3d.ads.core.domain;

import android.graphics.Bitmap;
import android.view.View;
import android.webkit.WebView;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.do3;
import defpackage.ehb;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.m96;
import defpackage.ns1;
import defpackage.px8;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xh5;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 92\u00020\u0001:\u00019BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b \u0010!J(\u0010%\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001fH\u0086@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010*R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/unity3d/ads/core/domain/WebViewScreenCapture;", "", "Lns1;", "ioDispatcher", "mainDispatcher", "Lcom/unity3d/ads/core/domain/AndroidViewCapturer;", "viewCapturer", "Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;", "uploader", "", "cacheTtlMs", "Lkotlin/Function0;", "elapsedRealtimeMs", "Lws1;", "backgroundScope", "<init>", "(Lns1;Lns1;Lcom/unity3d/ads/core/domain/AndroidViewCapturer;Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;JLkotlin/jvm/functions/Function0;Lws1;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Landroid/view/View;", "resolveTargetView", "(Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetView", "Landroid/graphics/Bitmap;", "getOrCapture", "(Landroid/view/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "scheduleEviction", "()V", "", "threshold", "", "getBlackPixelPercentage", "(Lcom/unity3d/ads/core/data/model/AdObject;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quality", "samplingRate", "", "captureScreenshot", "(Lcom/unity3d/ads/core/data/model/AdObject;IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lns1;", "Lcom/unity3d/ads/core/domain/AndroidViewCapturer;", "Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;", "J", "Lkotlin/jvm/functions/Function0;", "Lws1;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cachedBitmap", "Landroid/graphics/Bitmap;", "Ljava/lang/ref/WeakReference;", "cachedViewRef", "Ljava/lang/ref/WeakReference;", "cacheTimestamp", "Lxh5;", "evictionJob", "Lxh5;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewScreenCapture {
    public static final long CACHE_TTL_MS = 2000;
    public static final int DEFAULT_QUALITY = 50;
    public static final double DEFAULT_SAMPLING_RATE = 1.0d;
    public static final int DEFAULT_THRESHOLD = 10;
    public static final int PNG_QUALITY = 100;

    @NotNull
    private final ws1 backgroundScope;
    private long cacheTimestamp;
    private final long cacheTtlMs;

    @Nullable
    private Bitmap cachedBitmap;

    @Nullable
    private WeakReference<View> cachedViewRef;

    @NotNull
    private final Function0<Long> elapsedRealtimeMs;

    @Nullable
    private xh5 evictionJob;

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final ns1 mainDispatcher;

    @NotNull
    private final Mutex mutex;

    @NotNull
    private final AndroidScreenshotUploader uploader;

    @NotNull
    private final AndroidViewCapturer viewCapturer;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", i = {0, 0, 1, 1}, l = {67, 67}, m = "captureScreenshot", n = {"quality", "samplingRate", "quality", "samplingRate"}, s = {"I$0", "D$0", "I$0", "D$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        int I$0;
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
            return WebViewScreenCapture.this.captureScreenshot(null, 0, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2", f = "WebViewScreenCapture.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ String $id;
        final /* synthetic */ boolean $isPng;
        final /* synthetic */ int $quality;
        final /* synthetic */ double $samplingRate;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WebViewScreenCapture this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(double d, Bitmap bitmap, boolean z, int i2, WebViewScreenCapture webViewScreenCapture, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$samplingRate = d;
            this.$bitmap = bitmap;
            this.$isPng = z;
            this.$quality = i2;
            this.this$0 = webViewScreenCapture;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$samplingRate, this.$bitmap, this.$isPng, this.$quality, this.this$0, this.$id, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapCreateScaledBitmap;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    double d = this.$samplingRate;
                    Bitmap bitmap = this.$bitmap;
                    boolean z = this.$isPng;
                    int i3 = this.$quality;
                    WebViewScreenCapture webViewScreenCapture = this.this$0;
                    String str = this.$id;
                    px8 px8Var = Result.Companion;
                    if (d >= 1.0d) {
                        bitmapCreateScaledBitmap = bitmap;
                    } else {
                        int iB = m96.b(((double) bitmap.getWidth()) * d);
                        if (iB < 1) {
                            iB = 1;
                        }
                        int iB2 = m96.b(((double) bitmap.getHeight()) * d);
                        if (iB2 < 1) {
                            iB2 = 1;
                        }
                        bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iB, iB2, true);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (z) {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    } else {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
                    }
                    if (bitmapCreateScaledBitmap != bitmap) {
                        bitmapCreateScaledBitmap.recycle();
                    }
                    AndroidScreenshotUploader androidScreenshotUploader = webViewScreenCapture.uploader;
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArray.getClass();
                    String str2 = z ? "image/png" : "image/jpeg";
                    this.label = 1;
                    if (androidScreenshotUploader.invoke(str, byteArray, str2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", i = {0, 1}, l = {49, 49, 50}, m = "getBlackPixelPercentage", n = {"threshold", "threshold"}, s = {"I$0", "I$0"})
    public static final class C29371 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C29371(Continuation<? super C29371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.getBlackPixelPercentage(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)D"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2", f = "WebViewScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29382 extends SuspendLambda implements Function2<ws1, Continuation<? super Double>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $threshold;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29382(Bitmap bitmap, int i2, Continuation<? super C29382> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$threshold = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29382(this.$bitmap, this.$threshold, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Double> continuation) {
            return ((C29382) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int width = this.$bitmap.getWidth();
            int height = this.$bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                return Boxing.boxDouble(0.0d);
            }
            int[] iArr = new int[width * height];
            this.$bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            return Boxing.boxDouble(WebViewScreenCaptureKt.countBlackPixelRatio(iArr, this.$threshold));
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$getOrCapture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", i = {0, 0, 1, 1, 1}, l = {172, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "getOrCapture", n = {"targetView", "$this$withLock_u24default$iv", "targetView", "$this$withLock_u24default$iv", "now"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0"})
    public static final class C29391 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C29391(Continuation<? super C29391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.getOrCapture(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture", f = "WebViewScreenCapture.kt", i = {}, l = {104}, m = "resolveTargetView", n = {}, s = {})
    public static final class C29401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29401(Continuation<? super C29401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewScreenCapture.this.resolveTargetView(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lws1;)Landroid/view/View;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2", f = "WebViewScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29412 extends SuspendLambda implements Function2<ws1, Continuation<? super View>, Object> {
        final /* synthetic */ AdObject $adObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C29412(AdObject adObject, Continuation<? super C29412> continuation) {
            super(2, continuation);
            this.$adObject = adObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29412(this.$adObject, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super View> continuation) {
            return ((C29412) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WebView webView;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            AdPlayer adPlayer = this.$adObject.getAdPlayer();
            WebViewContainer webViewContainer = adPlayer != null ? adPlayer.getWebViewContainer() : null;
            AndroidWebViewContainer androidWebViewContainer = webViewContainer instanceof AndroidWebViewContainer ? (AndroidWebViewContainer) webViewContainer : null;
            if (androidWebViewContainer == null || (webView = androidWebViewContainer.getWebView()) == null) {
                j2b.h("No web view container available to capture");
                return null;
            }
            if (this.$adObject.getAdType() != DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER) {
                return webView.getRootView();
            }
            Object parent = webView.getParent();
            View view = parent instanceof View ? (View) parent : null;
            return view == null ? webView : view;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1", f = "WebViewScreenCapture.kt", i = {1}, l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 172}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class C29421 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C29421(Continuation<? super C29421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewScreenCapture.this.new C29421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C29421) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            WebViewScreenCapture webViewScreenCapture;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                long j = WebViewScreenCapture.this.cacheTtlMs;
                this.label = 1;
                if (l8c.e(j, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                kotlin.b.b(obj);
            } else {
                if (i2 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                webViewScreenCapture = (WebViewScreenCapture) this.L$1;
                mutex = (Mutex) this.L$0;
                kotlin.b.b(obj);
            }
            try {
                webViewScreenCapture.cachedBitmap = null;
                webViewScreenCapture.cachedViewRef = null;
                Unit unit = Unit.a;
                return Unit.a;
            } finally {
                mutex.b(null);
            }
            Mutex mutex2 = WebViewScreenCapture.this.mutex;
            WebViewScreenCapture webViewScreenCapture2 = WebViewScreenCapture.this;
            this.L$0 = mutex2;
            this.L$1 = webViewScreenCapture2;
            this.label = 2;
            if (mutex2.a(this) != coroutine_suspended) {
                mutex = mutex2;
                webViewScreenCapture = webViewScreenCapture2;
                webViewScreenCapture.cachedBitmap = null;
                webViewScreenCapture.cachedViewRef = null;
                Unit unit2 = Unit.a;
                return Unit.a;
            }
            return coroutine_suspended;
        }
    }

    public WebViewScreenCapture(ns1 ns1Var, ns1 ns1Var2, AndroidViewCapturer androidViewCapturer, AndroidScreenshotUploader androidScreenshotUploader, long j, Function0 function0, ws1 ws1Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(ns1Var, ns1Var2, androidViewCapturer, androidScreenshotUploader, (i2 & 16) != 0 ? 2000L : j, (i2 & 32) != 0 ? new ehb(21) : function0, (i2 & 64) != 0 ? abc.b(f.plus(rv.b(), ns1Var)) : ws1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOrCapture(View view, Continuation<? super Bitmap> continuation) throws Throwable {
        C29391 c29391;
        Mutex mutex;
        Mutex mutex2;
        View view2;
        long j;
        if (continuation instanceof C29391) {
            c29391 = (C29391) continuation;
            int i2 = c29391.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29391.label = i2 - Integer.MIN_VALUE;
            } else {
                c29391 = new C29391(continuation);
            }
        } else {
            c29391 = new C29391(continuation);
        }
        Object obj = c29391.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29391.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                mutex = this.mutex;
                c29391.L$0 = view;
                c29391.L$1 = mutex;
                c29391.label = 1;
                if (mutex.a(c29391) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = c29391.J$0;
                mutex2 = (Mutex) c29391.L$1;
                view2 = (View) c29391.L$0;
                try {
                    kotlin.b.b(obj);
                    this.cachedBitmap = (Bitmap) obj;
                    this.cachedViewRef = new WeakReference<>(view2);
                    this.cacheTimestamp = j;
                    scheduleEviction();
                    Bitmap bitmap = (Bitmap) obj;
                    mutex2.b(null);
                    return bitmap;
                } catch (Throwable th) {
                    th = th;
                    mutex2.b(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) c29391.L$1;
            View view3 = (View) c29391.L$0;
            kotlin.b.b(obj);
            mutex = mutex3;
            view = view3;
            long jLongValue = ((Number) this.elapsedRealtimeMs.invoke()).longValue();
            Bitmap bitmap2 = this.cachedBitmap;
            if (bitmap2 != null) {
                WeakReference<View> weakReference = this.cachedViewRef;
                if ((weakReference != null ? weakReference.get() : null) == view && jLongValue - this.cacheTimestamp < this.cacheTtlMs) {
                    mutex.b(null);
                    return bitmap2;
                }
            }
            AndroidViewCapturer androidViewCapturer = this.viewCapturer;
            c29391.L$0 = view;
            c29391.L$1 = mutex;
            c29391.J$0 = jLongValue;
            c29391.label = 2;
            Object objInvoke = androidViewCapturer.invoke(view, c29391);
            if (objInvoke != coroutine_suspended) {
                view2 = view;
                mutex2 = mutex;
                obj = objInvoke;
                j = jLongValue;
                this.cachedBitmap = (Bitmap) obj;
                this.cachedViewRef = new WeakReference<>(view2);
                this.cacheTimestamp = j;
                scheduleEviction();
                Bitmap bitmap3 = (Bitmap) obj;
                mutex2.b(null);
                return bitmap3;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object resolveTargetView(AdObject adObject, Continuation<? super View> continuation) throws Throwable {
        C29401 c29401;
        if (continuation instanceof C29401) {
            c29401 = (C29401) continuation;
            int i2 = c29401.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29401.label = i2 - Integer.MIN_VALUE;
            } else {
                c29401 = new C29401(continuation);
            }
        } else {
            c29401 = new C29401(continuation);
        }
        Object objS = c29401.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29401.label;
        if (i3 == 0) {
            kotlin.b.b(objS);
            ns1 ns1Var = this.mainDispatcher;
            C29412 c29412 = new C29412(adObject, null);
            c29401.label = 1;
            objS = ki1.S(ns1Var, c29412, c29401);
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
        objS.getClass();
        return objS;
    }

    private final void scheduleEviction() {
        xh5 xh5Var = this.evictionJob;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        this.evictionJob = ki1.C(this.backgroundScope, null, null, new C29421(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object captureScreenshot(@NotNull AdObject adObject, int i2, double d, @NotNull Continuation<? super String> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        double d2;
        Object objResolveTargetView;
        WebViewScreenCapture webViewScreenCapture;
        int i3;
        int i4;
        double d3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i5 = anonymousClass1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i5 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i6 = anonymousClass1.label;
        if (i6 == 0) {
            kotlin.b.b(obj);
            anonymousClass1.L$0 = this;
            anonymousClass1.I$0 = i2;
            d2 = d;
            anonymousClass1.D$0 = d2;
            anonymousClass1.label = 1;
            objResolveTargetView = resolveTargetView(adObject, anonymousClass1);
            if (objResolveTargetView != coroutine_suspended) {
                webViewScreenCapture = this;
                i3 = i2;
            }
            return coroutine_suspended;
        }
        if (i6 == 1) {
            d2 = anonymousClass1.D$0;
            int i7 = anonymousClass1.I$0;
            webViewScreenCapture = (WebViewScreenCapture) anonymousClass1.L$0;
            kotlin.b.b(obj);
            objResolveTargetView = obj;
            i3 = i7;
        } else {
            if (i6 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d3 = anonymousClass1.D$0;
            i4 = anonymousClass1.I$0;
            kotlin.b.b(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        String strD = do3.d();
        ki1.C(this.backgroundScope, null, null, new AnonymousClass2(d3, bitmap, i4 >= 100, i4, this, strD, null), 3);
        return strD;
        anonymousClass1.L$0 = null;
        anonymousClass1.I$0 = i3;
        anonymousClass1.D$0 = d2;
        anonymousClass1.label = 2;
        Object orCapture = webViewScreenCapture.getOrCapture((View) objResolveTargetView, anonymousClass1);
        if (orCapture != coroutine_suspended) {
            i4 = i3;
            obj = orCapture;
            d3 = d2;
            Bitmap bitmap2 = (Bitmap) obj;
            String strD2 = do3.d();
            ki1.C(this.backgroundScope, null, null, new AnonymousClass2(d3, bitmap2, i4 >= 100, i4, this, strD2, null), 3);
            return strD2;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getBlackPixelPercentage(@NotNull AdObject adObject, int i2, @NotNull Continuation<? super Double> continuation) throws Throwable {
        C29371 c29371;
        WebViewScreenCapture webViewScreenCapture;
        int i3;
        Object objS;
        if (continuation instanceof C29371) {
            c29371 = (C29371) continuation;
            int i4 = c29371.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c29371.label = i4 - Integer.MIN_VALUE;
            } else {
                c29371 = new C29371(continuation);
            }
        } else {
            c29371 = new C29371(continuation);
        }
        Object objResolveTargetView = c29371.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = c29371.label;
        if (i5 == 0) {
            kotlin.b.b(objResolveTargetView);
            c29371.L$0 = this;
            c29371.I$0 = i2;
            c29371.label = 1;
            objResolveTargetView = resolveTargetView(adObject, c29371);
            if (objResolveTargetView != coroutine_suspended) {
                webViewScreenCapture = this;
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            i2 = c29371.I$0;
            webViewScreenCapture = (WebViewScreenCapture) c29371.L$0;
            kotlin.b.b(objResolveTargetView);
        } else {
            if (i5 != 2) {
                if (i5 == 3) {
                    kotlin.b.b(objResolveTargetView);
                    return objResolveTargetView;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = c29371.I$0;
            kotlin.b.b(objResolveTargetView);
        }
        ns1 ns1Var = this.ioDispatcher;
        C29382 c29382 = new C29382((Bitmap) objResolveTargetView, i3, null);
        c29371.label = 3;
        objS = ki1.S(ns1Var, c29382, c29371);
        if (objS != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objS;
        c29371.L$0 = null;
        c29371.I$0 = i2;
        c29371.label = 2;
        objResolveTargetView = webViewScreenCapture.getOrCapture((View) objResolveTargetView, c29371);
        if (objResolveTargetView != coroutine_suspended) {
            i3 = i2;
            ns1 ns1Var2 = this.ioDispatcher;
            C29382 c29383 = new C29382((Bitmap) objResolveTargetView, i3, null);
            c29371.label = 3;
            objS = ki1.S(ns1Var2, c29383, c29371);
            if (objS != coroutine_suspended) {
                return objS;
            }
        }
        return coroutine_suspended;
    }

    public WebViewScreenCapture(@NotNull ns1 ns1Var, @NotNull ns1 ns1Var2, @NotNull AndroidViewCapturer androidViewCapturer, @NotNull AndroidScreenshotUploader androidScreenshotUploader, long j, @NotNull Function0<Long> function0, @NotNull ws1 ws1Var) {
        ns1Var.getClass();
        ns1Var2.getClass();
        androidViewCapturer.getClass();
        androidScreenshotUploader.getClass();
        function0.getClass();
        ws1Var.getClass();
        this.ioDispatcher = ns1Var;
        this.mainDispatcher = ns1Var2;
        this.viewCapturer = androidViewCapturer;
        this.uploader = androidScreenshotUploader;
        this.cacheTtlMs = j;
        this.elapsedRealtimeMs = function0;
        this.backgroundScope = ws1Var;
        this.mutex = rv.a();
    }
}
