package com.unity3d.ads.core.domain;

import android.util.Base64;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.RequestType;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0086B¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;", "", "Lns1;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/HttpClientProvider;", "httpClientProvider", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lns1;Lcom/unity3d/ads/core/domain/HttpClientProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/log/Logger;)V", "", "id", "", "bytes", "contentType", "", "invoke", "(Ljava/lang/String;[BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lns1;", "Lcom/unity3d/ads/core/domain/HttpClientProvider;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/log/Logger;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidScreenshotUploader {

    @NotNull
    public static final String CONTENT_TYPE_HEADER = "Content-Type";

    @NotNull
    public static final String SCREENSHOT_PATH = "adviewer/screenshots";

    @NotNull
    public static final String SESSION_TOKEN_HEADER = "uads_session_token";
    private static final int UPLOAD_TIMEOUT_MS = 10000;

    @NotNull
    private final HttpClientProvider httpClientProvider;

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final Logger logger;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2", f = "AndroidScreenshotUploader.kt", i = {0}, l = {50, 50}, m = "invokeSuspend", n = {"request"}, s = {"L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Object>, Object> {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ String $contentType;
        final /* synthetic */ String $id;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, byte[] bArr, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$bytes = bArr;
            this.$contentType = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreenshotUploader.this.new AnonymousClass2(this.$id, this.$bytes, this.$contentType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<Object> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objInvoke;
            HttpRequest httpRequest;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    String strEncodeToString = Base64.encodeToString(AndroidScreenshotUploader.this.sessionRepository.getSessionToken().toByteArray(), 2);
                    HttpRequest httpRequest2 = new HttpRequest(AndroidScreenshotUploader.this.sessionRepository.getGatewayUrl(), "adviewer/screenshots/" + this.$id, RequestType.POST, this.$bytes, kotlin.collections.b.h(new Pair("Content-Type", kotlin.collections.a.b(this.$contentType)), new Pair("uads_session_token", kotlin.collections.a.b(strEncodeToString))), null, null, this.$contentType, null, null, 10000, 10000, 10000, 0, false, null, null, 0, 254816, null);
                    HttpClientProvider httpClientProvider = AndroidScreenshotUploader.this.httpClientProvider;
                    this.L$0 = httpRequest2;
                    this.label = 1;
                    objInvoke = httpClientProvider.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        httpRequest = httpRequest2;
                    }
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        kotlin.b.b(obj);
                        return obj;
                    }
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                HttpRequest httpRequest3 = (HttpRequest) this.L$0;
                kotlin.b.b(obj);
                httpRequest = httpRequest3;
                objInvoke = obj;
                this.L$0 = null;
                this.label = 2;
                Object objExecute$default = HttpClient.DefaultImpls.execute$default((HttpClient) objInvoke, httpRequest, false, this, 2, null);
                return objExecute$default == coroutine_suspended ? coroutine_suspended : objExecute$default;
            } catch (Exception e) {
                AndroidScreenshotUploader.this.logger.error("Screenshot upload failed for " + this.$id, e);
                return Unit.a;
            }
        }
    }

    public AndroidScreenshotUploader(@NotNull ns1 ns1Var, @NotNull HttpClientProvider httpClientProvider, @NotNull SessionRepository sessionRepository, @NotNull Logger logger) {
        ns1Var.getClass();
        httpClientProvider.getClass();
        sessionRepository.getClass();
        logger.getClass();
        this.ioDispatcher = ns1Var;
        this.httpClientProvider = httpClientProvider;
        this.sessionRepository = sessionRepository;
        this.logger = logger;
    }

    @Nullable
    public final Object invoke(@NotNull String str, @NotNull byte[] bArr, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objS = ki1.S(this.ioDispatcher, new AnonymousClass2(str, bArr, str2, null), continuation);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}
