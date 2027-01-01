package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.y;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.cio.FileChannelsKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final y a;
    public final com.moloco.sdk.internal.error.b b;
    public final HttpClient c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.LegacyMediaDownloader$downloadMedia$2", f = "LegacyMediaDownloader.kt", i = {0, 1, 2, 2, 3, 3}, l = {42, 52, 63, 63}, m = "invokeSuspend", n = {"httpRequestComplete", "httpRequestComplete", "response", "httpRequestComplete", "response", "httpRequestComplete"}, s = {"I$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super h>, Object> {
        public int a;
        public Object b;
        public int c;
        public final /* synthetic */ String e;
        public final /* synthetic */ File f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, File file, Continuation<? super a> continuation) {
            super(2, continuation);
            this.e = str;
            this.f = file;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super h> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.e, this.f, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:54:0x014e  */
        /* JADX WARN: Code duplicated, block: B:55:0x014f A[Catch: Exception -> 0x0029, TimeoutCancellationException -> 0x01af, PHI: r2 r4 r8
          0x014f: PHI (r2v18 io.ktor.client.statement.HttpResponse) = (r2v14 io.ktor.client.statement.HttpResponse), (r2v21 io.ktor.client.statement.HttpResponse) binds: [B:17:0x003d, B:53:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x014f: PHI (r4v12 java.lang.Object) = (r4v6 java.lang.Object), (r4v19 java.lang.Object) binds: [B:17:0x003d, B:53:0x014c] A[DONT_GENERATE, DONT_INLINE]
          0x014f: PHI (r8v5 int) = (r8v4 int), (r8v7 int) binds: [B:17:0x003d, B:53:0x014c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {TimeoutCancellationException -> 0x01af, blocks: (B:16:0x003a, B:55:0x014f, B:40:0x00cb, B:44:0x00db, B:46:0x0109, B:50:0x0115, B:52:0x0142), top: B:78:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0164  */
        /* JADX WARN: Code duplicated, block: B:68:0x01db  */
        /* JADX WARN: Code duplicated, block: B:69:0x01de  */
        /* JADX WARN: Code duplicated, block: B:72:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:73:0x0207  */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x01e5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:73:0x0207, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v21 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1 */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r8v6 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r4;
            String str;
            int i2;
            Object objA;
            Object objA2;
            HttpResponse httpResponse;
            Object objA3;
            int i3;
            HttpResponse httpResponse2;
            Object objB;
            int i4;
            int i5;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i6 = this.c;
            ?? r8 = 1;
            int i7 = 1;
            try {
                try {
                    try {
                        if (i6 == 0) {
                            kotlin.b.b(obj);
                            r4 = 0;
                            i2 = 0;
                            try {
                                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                                d.this.getClass();
                                MolocoLogger.info$default(molocoLogger, "LegacyMediaDownloader", "Fetching asset from network: " + this.e, null, false, 12, null);
                                y yVar = d.this.a;
                                this.a = 0;
                                this.c = 1;
                                objA = yVar.a(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, this);
                                if (objA != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            } catch (TimeoutCancellationException unused) {
                                com.moloco.sdk.internal.error.b bVar = d.this.b;
                                if (r4 != 0) {
                                    str = "HTTP_REQUEST_COMPLETE_TIMEOUT";
                                } else {
                                    str = "HTTP_REQUEST_NOT_COMPLETE_TIMEOUT";
                                }
                                bVar.a(str, new com.moloco.sdk.internal.error.a(null));
                                if (r4 != 0) {
                                    MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
                                    d.this.getClass();
                                    MolocoLogger.error$default(molocoLogger2, "LegacyMediaDownloader", "Timeout occurred after request had completed: " + this.e, null, false, 12, null);
                                } else {
                                    MolocoLogger molocoLogger3 = MolocoLogger.INSTANCE;
                                    d.this.getClass();
                                    MolocoLogger.error$default(molocoLogger3, "LegacyMediaDownloader", "Timeout occurred when still waiting for request to complete: " + this.e, null, false, 12, null);
                                }
                                throw new p();
                            }
                        }
                        try {
                            if (i6 != 1) {
                                if (i6 == 2) {
                                    int i8 = this.a;
                                    kotlin.b.b(obj);
                                    objA2 = obj;
                                    httpResponse = (HttpResponse) objA2;
                                    i4 = httpResponse.getC().a;
                                    if (400 > i4 && i4 < 500) {
                                        MolocoLogger molocoLogger4 = MolocoLogger.INSTANCE;
                                        d.this.getClass();
                                        MolocoLogger.error$default(molocoLogger4, "LegacyMediaDownloader", "Failed to fetch media from url: " + this.e + ", status: " + httpResponse.getC(), null, false, 12, null);
                                        return f.e;
                                    }
                                    i5 = httpResponse.getC().a;
                                    if (500 > i5 && i5 < 600) {
                                        MolocoLogger molocoLogger5 = MolocoLogger.INSTANCE;
                                        d.this.getClass();
                                        MolocoLogger.error$default(molocoLogger5, "LegacyMediaDownloader", "Failed to fetch media from url: " + this.e + ", status: " + httpResponse.getC(), null, false, 12, null);
                                        return f.f1732h;
                                    }
                                    this.b = httpResponse;
                                    this.a = 1;
                                    this.c = 3;
                                    objA3 = HttpResponseKt.a(httpResponse, this);
                                    if (objA3 == coroutine_suspended) {
                                        ByteWriteChannel byteWriteChannelA = FileChannelsKt.a(this.f);
                                        this.b = httpResponse;
                                        this.a = i7;
                                        this.c = 4;
                                        objB = ByteReadChannelOperationsKt.b((ByteReadChannel) objA3, byteWriteChannelA, this);
                                        if (objB != coroutine_suspended) {
                                            httpResponse2 = httpResponse;
                                            i3 = i7;
                                            long jLongValue = ((Number) objB).longValue();
                                            MolocoLogger molocoLogger6 = MolocoLogger.INSTANCE;
                                            d.this.getClass();
                                            MolocoLogger.info$default(molocoLogger6, "LegacyMediaDownloader", "Downloaded full response: " + HttpMessagePropertiesKt.b(httpResponse2) + " and saved to disk: " + jLongValue + " bytes, file size: " + this.f.length(), null, false, 12, null);
                                            return new g(this.f);
                                        }
                                    }
                                    return coroutine_suspended;
                                }
                                if (i6 == 3) {
                                    i7 = this.a;
                                    httpResponse = (HttpResponse) this.b;
                                    kotlin.b.b(obj);
                                    objA3 = obj;
                                    ByteWriteChannel byteWriteChannelA2 = FileChannelsKt.a(this.f);
                                    this.b = httpResponse;
                                    this.a = i7;
                                    this.c = 4;
                                    objB = ByteReadChannelOperationsKt.b((ByteReadChannel) objA3, byteWriteChannelA2, this);
                                    if (objB != coroutine_suspended) {
                                        httpResponse2 = httpResponse;
                                        i3 = i7;
                                        long jLongValue2 = ((Number) objB).longValue();
                                        MolocoLogger molocoLogger7 = MolocoLogger.INSTANCE;
                                        d.this.getClass();
                                        MolocoLogger.info$default(molocoLogger7, "LegacyMediaDownloader", "Downloaded full response: " + HttpMessagePropertiesKt.b(httpResponse2) + " and saved to disk: " + jLongValue2 + " bytes, file size: " + this.f.length(), null, false, 12, null);
                                        return new g(this.f);
                                    }
                                    return coroutine_suspended;
                                }
                                if (i6 != 4) {
                                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                i3 = this.a;
                                httpResponse2 = (HttpResponse) this.b;
                                try {
                                    kotlin.b.b(obj);
                                    objB = obj;
                                    long jLongValue3 = ((Number) objB).longValue();
                                    MolocoLogger molocoLogger8 = MolocoLogger.INSTANCE;
                                    d.this.getClass();
                                    MolocoLogger.info$default(molocoLogger8, "LegacyMediaDownloader", "Downloaded full response: " + HttpMessagePropertiesKt.b(httpResponse2) + " and saved to disk: " + jLongValue3 + " bytes, file size: " + this.f.length(), null, false, 12, null);
                                    return new g(this.f);
                                } catch (TimeoutCancellationException unused2) {
                                    r4 = i3;
                                    com.moloco.sdk.internal.error.b bVar2 = d.this.b;
                                    if (r4 != 0) {
                                        str = "HTTP_REQUEST_COMPLETE_TIMEOUT";
                                    } else {
                                        str = "HTTP_REQUEST_NOT_COMPLETE_TIMEOUT";
                                    }
                                    bVar2.a(str, new com.moloco.sdk.internal.error.a(null));
                                    if (r4 != 0) {
                                        MolocoLogger molocoLogger9 = MolocoLogger.INSTANCE;
                                        d.this.getClass();
                                        MolocoLogger.error$default(molocoLogger9, "LegacyMediaDownloader", "Timeout occurred after request had completed: " + this.e, null, false, 12, null);
                                    } else {
                                        MolocoLogger molocoLogger10 = MolocoLogger.INSTANCE;
                                        d.this.getClass();
                                        MolocoLogger.error$default(molocoLogger10, "LegacyMediaDownloader", "Timeout occurred when still waiting for request to complete: " + this.e, null, false, 12, null);
                                    }
                                    throw new p();
                                }
                            }
                            int i9 = this.a;
                            kotlin.b.b(obj);
                            i2 = i9;
                            objA = obj;
                        } catch (TimeoutCancellationException unused3) {
                            r8 = "Fetching asset from network: ";
                            r4 = r8;
                            com.moloco.sdk.internal.error.b bVar3 = d.this.b;
                            if (r4 != 0) {
                                str = "HTTP_REQUEST_COMPLETE_TIMEOUT";
                            } else {
                                str = "HTTP_REQUEST_NOT_COMPLETE_TIMEOUT";
                            }
                            bVar3.a(str, new com.moloco.sdk.internal.error.a(null));
                            if (r4 != 0) {
                                MolocoLogger molocoLogger11 = MolocoLogger.INSTANCE;
                                d.this.getClass();
                                MolocoLogger.error$default(molocoLogger11, "LegacyMediaDownloader", "Timeout occurred after request had completed: " + this.e, null, false, 12, null);
                            } else {
                                MolocoLogger molocoLogger12 = MolocoLogger.INSTANCE;
                                d.this.getClass();
                                MolocoLogger.error$default(molocoLogger12, "LegacyMediaDownloader", "Timeout occurred when still waiting for request to complete: " + this.e, null, false, 12, null);
                            }
                            throw new p();
                        }
                        if (!((Boolean) objA).booleanValue()) {
                            return f.n;
                        }
                        if (this.f.exists()) {
                            MolocoLogger molocoLogger13 = MolocoLogger.INSTANCE;
                            d.this.getClass();
                            MolocoLogger.info$default(molocoLogger13, "LegacyMediaDownloader", "Deleting existing file and re-downloading it", null, false, 12, null);
                            this.f.delete();
                        }
                        d dVar = d.this;
                        String str2 = this.e;
                        this.a = i2;
                        this.c = 2;
                        objA2 = d.a(dVar, str2, this);
                        if (objA2 != coroutine_suspended) {
                            httpResponse = (HttpResponse) objA2;
                            i4 = httpResponse.getC().a;
                            if (400 > i4) {
                            }
                            i5 = httpResponse.getC().a;
                            if (500 > i5) {
                            }
                            this.b = httpResponse;
                            this.a = 1;
                            this.c = 3;
                            objA3 = HttpResponseKt.a(httpResponse, this);
                            if (objA3 == coroutine_suspended) {
                                ByteWriteChannel byteWriteChannelA3 = FileChannelsKt.a(this.f);
                                this.b = httpResponse;
                                this.a = i7;
                                this.c = 4;
                                objB = ByteReadChannelOperationsKt.b((ByteReadChannel) objA3, byteWriteChannelA3, this);
                                if (objB != coroutine_suspended) {
                                    httpResponse2 = httpResponse;
                                    i3 = i7;
                                    long jLongValue4 = ((Number) objB).longValue();
                                    MolocoLogger molocoLogger14 = MolocoLogger.INSTANCE;
                                    d.this.getClass();
                                    MolocoLogger.info$default(molocoLogger14, "LegacyMediaDownloader", "Downloaded full response: " + HttpMessagePropertiesKt.b(httpResponse2) + " and saved to disk: " + jLongValue4 + " bytes, file size: " + this.f.length(), null, false, 12, null);
                                    return new g(this.f);
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (TimeoutCancellationException unused4) {
                        r8 = i2;
                        r4 = r8;
                        com.moloco.sdk.internal.error.b bVar4 = d.this.b;
                        if (r4 != 0) {
                            str = "HTTP_REQUEST_COMPLETE_TIMEOUT";
                        } else {
                            str = "HTTP_REQUEST_NOT_COMPLETE_TIMEOUT";
                        }
                        bVar4.a(str, new com.moloco.sdk.internal.error.a(null));
                        if (r4 != 0) {
                            MolocoLogger molocoLogger15 = MolocoLogger.INSTANCE;
                            d.this.getClass();
                            MolocoLogger.error$default(molocoLogger15, "LegacyMediaDownloader", "Timeout occurred after request had completed: " + this.e, null, false, 12, null);
                        } else {
                            MolocoLogger molocoLogger16 = MolocoLogger.INSTANCE;
                            d.this.getClass();
                            MolocoLogger.error$default(molocoLogger16, "LegacyMediaDownloader", "Timeout occurred when still waiting for request to complete: " + this.e, null, false, 12, null);
                        }
                        throw new p();
                    }
                } catch (TimeoutCancellationException unused5) {
                }
            } catch (Exception e) {
                MolocoLogger molocoLogger17 = MolocoLogger.INSTANCE;
                d.this.getClass();
                MolocoLogger.error$default(molocoLogger17, "LegacyMediaDownloader", "Failed to fetch media from url: " + this.e, e, false, 8, null);
                return k.a(e);
            }
        }
    }

    public d(y yVar, com.moloco.sdk.internal.error.b bVar, HttpClient httpClient) {
        yVar.getClass();
        bVar.getClass();
        httpClient.getClass();
        this.a = yVar;
        this.b = bVar;
        this.c = httpClient;
    }

    public static final Object a(d dVar, String str, a aVar) {
        HttpClient httpClient = dVar.c;
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        AttributeKey attributeKey = HttpRequestKt.a;
        str.getClass();
        URLParserKt.b(httpRequestBuilder.a, str);
        HttpRequestRetryKt.a(httpRequestBuilder, new com.moloco.sdk.acm.db.b(dVar, 9));
        HttpMethod.b.getClass();
        httpRequestBuilder.d(HttpMethod.c);
        return new HttpStatement(httpRequestBuilder, httpClient).b(aVar);
    }
}
