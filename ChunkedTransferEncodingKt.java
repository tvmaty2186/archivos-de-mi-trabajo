package io.ktor.http.cio;

import io.ktor.utils.io.core.StringsKt;
import io.ktor.utils.io.pool.DefaultPool;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000*\n\u0010\u0003\"\u00020\u00022\u00020\u0002¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/WriterJob;", "DecoderJob", "Lio/ktor/utils/io/ReaderJob;", "EncoderJob", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChunkedTransferEncodingKt {
    public static final ChunkedTransferEncodingKt$ChunkSizeBufferPool$1 a = new DefaultPool<StringBuilder>() { // from class: io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1
        @Override // io.ktor.utils.io.pool.DefaultPool
        public final Object a(Object obj) {
            StringBuilder sb = (StringBuilder) obj;
            sb.setLength(0);
            return sb;
        }

        @Override // io.ktor.utils.io.pool.DefaultPool
        public final Object d() {
            return new StringBuilder(128);
        }
    };
    public static final byte[] b;
    public static final byte[] c;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1] */
    static {
        Charset charset = Charsets.UTF_8;
        b = StringsKt.b("\r\n", charset);
        c = StringsKt.b("0\r\n\r\n", charset);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d0 A[PHI: r9 r10
      0x00d0: PHI (r9v5 int) = (r9v4 int), (r9v12 int) binds: [B:34:0x00cd, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]
      0x00d0: PHI (r10v7 io.ktor.utils.io.ByteWriteChannel) = (r10v6 io.ktor.utils.io.ByteWriteChannel), (r10v15 io.ktor.utils.io.ByteWriteChannel) binds: [B:34:0x00cd, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00da, code lost:
    
        if (r10.c(r0) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(io.ktor.utils.io.ByteWriteChannel r9, byte[] r10, int r11, int r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.a(io.ktor.utils.io.ByteWriteChannel, byte[], int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:35:0x00db A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e7 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x010c  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129 A[Catch: all -> 0x0059, PHI: r1 r3 r8 r11 r13 r15 r16
      0x0129: PHI (r1v9 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2) = 
      (r1v2 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
      (r1v10 io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2)
     binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r3v12 ??) = (r3v31 ??), (r3v32 ??) binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r8v6 long) = (r8v3 long), (r8v7 long) binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r11v8 long) = (r11v5 long), (r11v11 long) binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r13v7 io.ktor.utils.io.ByteReadChannel) = (r13v5 io.ktor.utils.io.ByteReadChannel), (r13v9 io.ktor.utils.io.ByteReadChannel) binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r15v9 io.ktor.utils.io.ByteWriteChannel) = (r15v7 io.ktor.utils.io.ByteWriteChannel), (r15v10 io.ktor.utils.io.ByteWriteChannel) binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r16v5 long) = (r16v3 long), (r16v6 long) binds: [B:20:0x006f, B:50:0x0125] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0152  */
    /* JADX WARN: Code duplicated, block: B:60:0x0161 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:58:0x0159, B:60:0x0161, B:66:0x0174, B:67:0x017b, B:70:0x0181, B:71:0x019c), top: B:95:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0174 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:58:0x0159, B:60:0x0161, B:66:0x0174, B:67:0x017b, B:70:0x0181, B:71:0x019c), top: B:95:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0181 A[Catch: all -> 0x017c, TryCatch #3 {all -> 0x017c, blocks: (B:58:0x0159, B:60:0x0161, B:66:0x0174, B:67:0x017b, B:70:0x0181, B:71:0x019c), top: B:95:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x019d A[Catch: all -> 0x0059, TRY_ENTER, TryCatch #1 {all -> 0x0059, blocks: (B:15:0x0051, B:33:0x00d3, B:35:0x00db, B:37:0x00e1, B:39:0x00e7, B:45:0x00fa, B:49:0x0114, B:52:0x0129, B:54:0x0135, B:42:0x00f2, B:72:0x019d, B:73:0x01a4, B:20:0x006f, B:23:0x0087, B:26:0x009d), top: B:91:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Appendable, java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r7v0, types: [io.ktor.http.cio.ChunkedTransferEncodingKt$ChunkSizeBufferPool$1, io.ktor.utils.io.pool.DefaultPool] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Appendable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0152 -> B:16:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(io.ktor.utils.io.ByteReadChannel r20, io.ktor.utils.io.ByteWriteChannel r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.b(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:115:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[LOOP:0: B:113:0x0098->B:117:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x00cf, TryCatch #6 {all -> 0x00cf, blocks: (B:35:0x0098, B:37:0x009e, B:39:0x00a4, B:41:0x00ae, B:79:0x016f, B:81:0x0173, B:84:0x017e, B:93:0x01aa), top: B:113:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #6 {all -> 0x00cf, blocks: (B:35:0x0098, B:37:0x009e, B:39:0x00a4, B:41:0x00ae, B:79:0x016f, B:81:0x0173, B:84:0x017e, B:93:0x01aa), top: B:113:0x0098 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd A[Catch: all -> 0x0105, TryCatch #1 {all -> 0x0105, blocks: (B:49:0x00d7, B:51:0x00dd, B:53:0x00ef, B:55:0x00fc, B:58:0x010b, B:76:0x0163, B:77:0x016a), top: B:104:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef A[Catch: all -> 0x0105, TryCatch #1 {all -> 0x0105, blocks: (B:49:0x00d7, B:51:0x00dd, B:53:0x00ef, B:55:0x00fc, B:58:0x010b, B:76:0x0163, B:77:0x016a), top: B:104:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00fc A[Catch: all -> 0x0105, TryCatch #1 {all -> 0x0105, blocks: (B:49:0x00d7, B:51:0x00dd, B:53:0x00ef, B:55:0x00fc, B:58:0x010b, B:76:0x0163, B:77:0x016a), top: B:104:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010b A[Catch: all -> 0x0105, TRY_LEAVE, TryCatch #1 {all -> 0x0105, blocks: (B:49:0x00d7, B:51:0x00dd, B:53:0x00ef, B:55:0x00fc, B:58:0x010b, B:76:0x0163, B:77:0x016a), top: B:104:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:66:0x013f A[Catch: all -> 0x014a, TryCatch #4 {all -> 0x014a, blocks: (B:63:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x014f, B:72:0x0156, B:73:0x0157, B:74:0x015e), top: B:110:0x0131 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0145 A[Catch: all -> 0x014a, TryCatch #4 {all -> 0x014a, blocks: (B:63:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x014f, B:72:0x0156, B:73:0x0157, B:74:0x015e), top: B:110:0x0131 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x014f A[Catch: all -> 0x014a, TryCatch #4 {all -> 0x014a, blocks: (B:63:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x014f, B:72:0x0156, B:73:0x0157, B:74:0x015e), top: B:110:0x0131 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0157 A[Catch: all -> 0x014a, TryCatch #4 {all -> 0x014a, blocks: (B:63:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x014f, B:72:0x0156, B:73:0x0157, B:74:0x015e), top: B:110:0x0131 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0163 A[Catch: all -> 0x0105, TRY_ENTER, TryCatch #1 {all -> 0x0105, blocks: (B:49:0x00d7, B:51:0x00dd, B:53:0x00ef, B:55:0x00fc, B:58:0x010b, B:76:0x0163, B:77:0x016a), top: B:104:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00fc -> B:110:0x0131). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0121 -> B:62:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x016b -> B:113:0x0098). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:76:0x0163
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(io.ktor.utils.io.ByteReadChannel r17, io.ktor.utils.io.ByteWriteChannel r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.c(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
