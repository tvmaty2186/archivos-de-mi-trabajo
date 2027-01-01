package io.ktor.http.cio;

import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {45, 60}, m = "parseRequest", n = {"input", "builder", "range", "builder", TJAdUnitConstants.String.METHOD, "uri", "version"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
final class HttpParserKt$parseRequest$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public HttpParserKt$parseRequest$1(Continuation<? super HttpParserKt$parseRequest$1> continuation) {
        super(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008e A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b1 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0104 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010c A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002d, B:47:0x00e5, B:50:0x00ea, B:24:0x007d, B:27:0x0086, B:29:0x008e, B:37:0x00b7, B:39:0x00c4, B:41:0x00ca, B:43:0x00d0, B:52:0x00fc, B:53:0x0103, B:54:0x0104, B:55:0x010b, B:56:0x010c, B:57:0x012e, B:33:0x00a4, B:35:0x00ac, B:36:0x00b1, B:20:0x0065), top: B:61:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x012f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0079 -> B:16:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpParserKt$parseRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
