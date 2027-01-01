package io.ktor.http.cio;

import android.support.v4.media.session.PlaybackStateCompat;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import defpackage.abc;
import defpackage.aj1;
import defpackage.b88;
import defpackage.bw0;
import defpackage.ed6;
import defpackage.gq9;
import defpackage.ho3;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.ks1;
import defpackage.lz;
import defpackage.m55;
import defpackage.r32;
import defpackage.ws1;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValue;
import io.ktor.http.HeaderValueWithParameters;
import io.ktor.http.HttpHeaderValueParserKt;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.InternalAPI;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/CIOMultipartDataBase;", "Lio/ktor/http/content/MultiPartData;", "Lws1;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CIOMultipartDataBase implements MultiPartData, ws1 {
    public final CoroutineContext a;
    public PartData b;
    public final b88 c;

    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, String str, Long l) throws IOException {
        char c;
        coroutineContext.getClass();
        byteReadChannel.getClass();
        this.a = coroutineContext;
        bw0 bw0Var = MultipartKt.a;
        ContentType.MultiPart.a.getClass();
        boolean z = true;
        if (!StringsKt.h0(str, "multipart/", true)) {
            throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) str));
        }
        int length = str.length();
        int i2 = 0;
        char c2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            char cCharAt = str.charAt(i2);
            if (c2 != 0) {
                if (c2 == 1) {
                    if (cCharAt != '=') {
                        if (cCharAt != ';') {
                            if (cCharAt != ',') {
                                if (cCharAt != ' ') {
                                    if (i3 == 0 && StringsKt.g0(i2, str)) {
                                        break;
                                    } else {
                                        i3++;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                c2 = 0;
                            }
                        } else {
                            i3 = 0;
                        }
                    } else {
                        c2 = 2;
                    }
                } else if (c2 != 2) {
                    if (c2 != 3) {
                        if (c2 == 4) {
                            c2 = 3;
                        }
                    } else if (cCharAt == '\"') {
                        c2 = 1;
                        i3 = 0;
                    } else if (cCharAt == '\\') {
                        c2 = 4;
                    }
                } else if (cCharAt == '\"') {
                    c2 = 3;
                } else if (cCharAt == ',') {
                    c2 = 0;
                } else if (cCharAt == ';') {
                    c2 = 1;
                    i3 = 0;
                }
            } else if (cCharAt == ';') {
                c2 = 1;
                i3 = 0;
            }
            i2++;
        }
        if (i2 == -1) {
            ho3.h("Failed to parse multipart: Content-Type's boundary parameter is missing");
            throw null;
        }
        int i4 = i2 + 9;
        byte[] bArr = new byte[74];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        MultipartKt.c(ref$IntRef, bArr, (byte) 13);
        MultipartKt.c(ref$IntRef, bArr, (byte) 10);
        MultipartKt.c(ref$IntRef, bArr, (byte) 45);
        MultipartKt.c(ref$IntRef, bArr, (byte) 45);
        int length2 = str.length();
        char c3 = 0;
        while (i4 < length2) {
            char cCharAt2 = str.charAt(i4);
            int i5 = cCharAt2 & 65535;
            if (i5 > 127) {
                String string = Integer.toString(i5, CharsKt.checkRadix(16));
                string.getClass();
                ed6.g("Failed to parse multipart: wrong boundary byte 0x", string, " - should be 7bit character");
                throw null;
            }
            if (c3 == 0) {
                c = ';';
                if (cCharAt2 == ' ') {
                    continue;
                } else if (cCharAt2 == '\"') {
                    c3 = 2;
                } else {
                    if (cCharAt2 == ',' || cCharAt2 == ';') {
                        break;
                    }
                    MultipartKt.c(ref$IntRef, bArr, (byte) i5);
                    c3 = 1;
                }
                i4++;
                z = true;
            } else if (c3 == z) {
                if (cCharAt2 != ' ' && cCharAt2 != ',') {
                    c = ';';
                    if (cCharAt2 == ';') {
                        break;
                    }
                    MultipartKt.c(ref$IntRef, bArr, (byte) i5);
                    i4++;
                    z = true;
                } else {
                    break;
                }
            } else {
                if (c3 == 2) {
                    if (cCharAt2 == '\"') {
                        break;
                    } else if (cCharAt2 != '\\') {
                        MultipartKt.c(ref$IntRef, bArr, (byte) i5);
                    } else {
                        c3 = 3;
                    }
                } else if (c3 == 3) {
                    MultipartKt.c(ref$IntRef, bArr, (byte) i5);
                    c3 = 2;
                }
                c = ';';
                i4++;
                z = true;
            }
        }
        int i6 = ref$IntRef.element;
        if (i6 == 4) {
            ho3.h("Empty multipart boundary is not allowed");
            throw null;
        }
        MultipartKt$parseMultipart$1 multipartKt$parseMultipart$1 = new MultipartKt$parseMultipart$1(byteReadChannel, new bw0(lz.j(0, i6, bArr), 0), PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, l, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        b88 b88Var = new b88(ks1.b(this, emptyCoroutineContext), r32.a(0, 4, bufferOverflow));
        coroutineStart.invoke(multipartKt$parseMultipart$1, b88Var, b88Var);
        this.c = b88Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (r6 == r1) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0063 -> B:29:0x0066). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.MultiPartData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.b.b(r6)
            return r6
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L33:
            kotlin.b.b(r6)
            goto L66
        L37:
            kotlin.b.b(r6)
            io.ktor.http.content.PartData r6 = r5.b
            if (r6 == 0) goto L43
            kotlin.jvm.functions.Function0 r6 = r6.a
            r6.invoke()
        L43:
            b88 r6 = r5.c
            kotlinx.coroutines.channels.a r6 = r6.f
            java.lang.Object r6 = r6.l()
            java.lang.Object r6 = defpackage.t41.a(r6)
            io.ktor.http.cio.MultipartEvent r6 = (io.ktor.http.cio.MultipartEvent) r6
            if (r6 != 0) goto L5d
            r0.label = r3
            java.lang.Object r5 = r5.f(r0)
            if (r5 != r1) goto L5c
            goto L65
        L5c:
            return r5
        L5d:
            r0.label = r4
            java.lang.Object r6 = r5.b(r6, r0)
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            io.ktor.http.content.PartData r6 = (io.ktor.http.content.PartData) r6
            if (r6 == 0) goto L43
            r5.b = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(MultipartEvent multipartEvent, ContinuationImpl continuationImpl) {
        CIOMultipartDataBase$eventToData$1 cIOMultipartDataBase$eventToData$1;
        if (continuationImpl instanceof CIOMultipartDataBase$eventToData$1) {
            cIOMultipartDataBase$eventToData$1 = (CIOMultipartDataBase$eventToData$1) continuationImpl;
            int i2 = cIOMultipartDataBase$eventToData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cIOMultipartDataBase$eventToData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cIOMultipartDataBase$eventToData$1 = new CIOMultipartDataBase$eventToData$1(this, continuationImpl);
            }
        } else {
            cIOMultipartDataBase$eventToData$1 = new CIOMultipartDataBase$eventToData$1(this, continuationImpl);
        }
        Object objE = cIOMultipartDataBase$eventToData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cIOMultipartDataBase$eventToData$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objE);
                if (!(multipartEvent instanceof MultipartEvent.MultipartPart)) {
                    multipartEvent.a();
                    return null;
                }
                cIOMultipartDataBase$eventToData$1.L$0 = multipartEvent;
                cIOMultipartDataBase$eventToData$1.label = 1;
                objE = e((MultipartEvent.MultipartPart) multipartEvent, cIOMultipartDataBase$eventToData$1);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objE);
            }
            return (PartData) objE;
        } catch (Throwable th) {
            multipartEvent.a();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(final MultipartEvent.MultipartPart multipartPart, ContinuationImpl continuationImpl) throws Throwable {
        CIOMultipartDataBase$partToData$1 cIOMultipartDataBase$partToData$1;
        ContentDisposition contentDisposition;
        final MultipartEvent.MultipartPart multipartPart2;
        HttpHeadersMap httpHeadersMap;
        gq9 gq9Var;
        if (continuationImpl instanceof CIOMultipartDataBase$partToData$1) {
            cIOMultipartDataBase$partToData$1 = (CIOMultipartDataBase$partToData$1) continuationImpl;
            int i2 = cIOMultipartDataBase$partToData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cIOMultipartDataBase$partToData$1.label = i2 - Integer.MIN_VALUE;
            } else {
                cIOMultipartDataBase$partToData$1 = new CIOMultipartDataBase$partToData$1(this, continuationImpl);
            }
        } else {
            cIOMultipartDataBase$partToData$1 = new CIOMultipartDataBase$partToData$1(this, continuationImpl);
        }
        Object objM = cIOMultipartDataBase$partToData$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cIOMultipartDataBase$partToData$1.label;
        final int i4 = 1;
        if (i3 == 0) {
            kotlin.b.b(objM);
            aj1 aj1Var = multipartPart.a;
            cIOMultipartDataBase$partToData$1.L$0 = multipartPart;
            cIOMultipartDataBase$partToData$1.label = 1;
            objM = aj1Var.m(cIOMultipartDataBase$partToData$1);
            if (objM != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            multipartPart = (MultipartEvent.MultipartPart) cIOMultipartDataBase$partToData$1.L$0;
            kotlin.b.b(objM);
        } else {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpHeadersMap = (HttpHeadersMap) cIOMultipartDataBase$partToData$1.L$1;
            multipartPart2 = (MultipartEvent.MultipartPart) cIOMultipartDataBase$partToData$1.L$0;
            kotlin.b.b(objM);
        }
        gq9Var = (gq9) objM;
        try {
            gq9Var.getClass();
            iw6.S(gq9Var);
            final int i5 = 0;
            PartData.FormItem formItem = new PartData.FormItem(new Function0() { // from class: mw0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws Throwable {
                    int i6 = i5;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart2;
                    switch (i6) {
                        case 0:
                            multipartPart3.a();
                            break;
                        default:
                            multipartPart3.a();
                            break;
                    }
                    return Unit.a;
                }
            }, new CIOHeaders(httpHeadersMap));
            abc.t(gq9Var, null);
            return formItem;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(gq9Var, th);
                throw th2;
            }
        }
        HttpHeadersMap httpHeadersMap2 = (HttpHeadersMap) objM;
        CharSequence charSequenceA = httpHeadersMap2.a(HttpHeaders.CONTENT_DISPOSITION);
        if (charSequenceA != null) {
            ContentDisposition.Companion companion = ContentDisposition.d;
            String string = charSequenceA.toString();
            companion.getClass();
            string.getClass();
            int i6 = HeaderValueWithParameters.c;
            HeaderValue headerValue = (HeaderValue) CollectionsKt.V(HttpHeaderValueParserKt.a(string));
            contentDisposition = new ContentDisposition(headerValue.a, headerValue.b);
        } else {
            contentDisposition = null;
        }
        String strA = contentDisposition != null ? contentDisposition.a("filename") : null;
        ByteChannel byteChannel = multipartPart.b;
        if (strA != null) {
            PartData.FileItem fileItem = new PartData.FileItem(new Function0() { // from class: mw0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws Throwable {
                    int i7 = i4;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart;
                    switch (i7) {
                        case 0:
                            multipartPart3.a();
                            break;
                        default:
                            multipartPart3.a();
                            break;
                    }
                    return Unit.a;
                }
            }, new CIOHeaders(httpHeadersMap2));
            ContentDisposition contentDisposition2 = (ContentDisposition) fileItem.c.getValue();
            if (contentDisposition2 != null) {
                contentDisposition2.a("filename");
            }
            return fileItem;
        }
        cIOMultipartDataBase$partToData$1.L$0 = multipartPart;
        cIOMultipartDataBase$partToData$1.L$1 = httpHeadersMap2;
        cIOMultipartDataBase$partToData$1.label = 2;
        Object objP = ByteReadChannelOperationsKt.p(byteChannel, cIOMultipartDataBase$partToData$1);
        if (objP != coroutine_suspended) {
            multipartPart2 = multipartPart;
            httpHeadersMap = httpHeadersMap2;
            objM = objP;
            gq9Var = (gq9) objM;
            gq9Var.getClass();
            iw6.S(gq9Var);
            final int i7 = 0;
            PartData.FormItem formItem2 = new PartData.FormItem(new Function0() { // from class: mw0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws Throwable {
                    int i8 = i7;
                    MultipartEvent.MultipartPart multipartPart3 = multipartPart2;
                    switch (i8) {
                        case 0:
                            multipartPart3.a();
                            break;
                        default:
                            multipartPart3.a();
                            break;
                    }
                    return Unit.a;
                }
            }, new CIOHeaders(httpHeadersMap));
            abc.t(gq9Var, null);
            return formItem2;
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a A[Catch: ClosedReceiveChannelException -> 0x005a, PHI: r7
      0x004a: PHI (r7v2 java.lang.Object) = (r7v7 java.lang.Object), (r7v1 java.lang.Object) binds: [B:20:0x0047, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ClosedReceiveChannelException -> 0x005a, blocks: (B:12:0x0029, B:25:0x0055, B:19:0x003a, B:22:0x004a, B:16:0x0033), top: B:29:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0052 -> B:25:0x0055). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            goto L55
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L33:
            kotlin.b.b(r7)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            goto L4a
        L37:
            kotlin.b.b(r7)
        L3a:
            b88 r7 = r6.c     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            r0.label = r5     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            kotlinx.coroutines.channels.a r7 = r7.f     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            r7.getClass()     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            java.lang.Object r7 = kotlinx.coroutines.channels.a.H(r7, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            if (r7 != r1) goto L4a
            goto L54
        L4a:
            io.ktor.http.cio.MultipartEvent r7 = (io.ktor.http.cio.MultipartEvent) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            r0.label = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            java.lang.Object r7 = r6.b(r7, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            if (r7 != r1) goto L55
        L54:
            return r1
        L55:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L5a
            if (r7 == 0) goto L3a
            return r7
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.f(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public final CoroutineContext getA() {
        return this.a;
    }
}
