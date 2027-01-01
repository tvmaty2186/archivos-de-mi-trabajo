package io.ktor.util;

import com.vungle.ads.internal.protos.Sdk;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.WriterScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.util.EncodersJvmKt$inflate$1", f = "EncodersJvm.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, l = {82, 99, 100, 110, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 135}, m = "invokeSuspend", n = {"$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class EncodersJvmKt$inflate$1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $gzip;
    final /* synthetic */ ByteReadChannel $source;
    byte B$0;
    byte B$1;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    short S$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EncodersJvmKt$inflate$1(boolean z, ByteReadChannel byteReadChannel, Continuation<? super EncodersJvmKt$inflate$1> continuation) {
        super(2, continuation);
        this.$gzip = z;
        this.$source = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EncodersJvmKt$inflate$1 encodersJvmKt$inflate$1 = new EncodersJvmKt$inflate$1(this.$gzip, this.$source, continuation);
        encodersJvmKt$inflate$1.L$0 = obj;
        return encodersJvmKt$inflate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((EncodersJvmKt$inflate$1) create(writerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0235 A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #3 {all -> 0x0039, blocks: (B:7:0x0031, B:94:0x02ed, B:88:0x02c8, B:90:0x02ce, B:95:0x0304, B:97:0x0308, B:99:0x0310, B:101:0x0330, B:104:0x0335, B:105:0x0359, B:106:0x035a, B:107:0x0361, B:108:0x0362, B:109:0x0385, B:110:0x0386, B:114:0x039a, B:115:0x03a1, B:74:0x0268, B:76:0x026e, B:78:0x0274, B:84:0x02b7, B:65:0x022b, B:68:0x0235, B:71:0x024e, B:73:0x0256, B:85:0x02bc, B:87:0x02c2, B:116:0x03a2, B:17:0x0082), top: B:129:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:70:0x024c  */
    /* JADX WARN: Code duplicated, block: B:71:0x024e A[Catch: all -> 0x0039, PHI: r2 r4 r5 r7 r8 r9 r10
      0x024e: PHI (r2v37 kotlin.jvm.internal.Ref$IntRef) = (r2v36 kotlin.jvm.internal.Ref$IntRef), (r2v38 kotlin.jvm.internal.Ref$IntRef) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r4v13 java.util.zip.CRC32) = (r4v12 java.util.zip.CRC32), (r4v14 java.util.zip.CRC32) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r5v10 java.lang.Object) = (r5v9 java.lang.Object), (r5v17 java.lang.Object) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r7v22 io.ktor.utils.io.WriterScope) = (r7v21 io.ktor.utils.io.WriterScope), (r7v23 io.ktor.utils.io.WriterScope) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r8v23 java.util.zip.Inflater) = (r8v21 java.util.zip.Inflater), (r8v24 java.util.zip.Inflater) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r9v26 java.nio.ByteBuffer) = (r9v23 java.nio.ByteBuffer), (r9v27 java.nio.ByteBuffer) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024e: PHI (r10v22 java.nio.ByteBuffer) = (r10v19 java.nio.ByteBuffer), (r10v23 java.nio.ByteBuffer) binds: [B:18:0x0085, B:69:0x024a] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0039, blocks: (B:7:0x0031, B:94:0x02ed, B:88:0x02c8, B:90:0x02ce, B:95:0x0304, B:97:0x0308, B:99:0x0310, B:101:0x0330, B:104:0x0335, B:105:0x0359, B:106:0x035a, B:107:0x0361, B:108:0x0362, B:109:0x0385, B:110:0x0386, B:114:0x039a, B:115:0x03a1, B:74:0x0268, B:76:0x026e, B:78:0x0274, B:84:0x02b7, B:65:0x022b, B:68:0x0235, B:71:0x024e, B:73:0x0256, B:85:0x02bc, B:87:0x02c2, B:116:0x03a2, B:17:0x0082), top: B:129:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0256 A[Catch: all -> 0x0039, TryCatch #3 {all -> 0x0039, blocks: (B:7:0x0031, B:94:0x02ed, B:88:0x02c8, B:90:0x02ce, B:95:0x0304, B:97:0x0308, B:99:0x0310, B:101:0x0330, B:104:0x0335, B:105:0x0359, B:106:0x035a, B:107:0x0361, B:108:0x0362, B:109:0x0385, B:110:0x0386, B:114:0x039a, B:115:0x03a1, B:74:0x0268, B:76:0x026e, B:78:0x0274, B:84:0x02b7, B:65:0x022b, B:68:0x0235, B:71:0x024e, B:73:0x0256, B:85:0x02bc, B:87:0x02c2, B:116:0x03a2, B:17:0x0082), top: B:129:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:76:0x026e A[Catch: all -> 0x0039, TryCatch #3 {all -> 0x0039, blocks: (B:7:0x0031, B:94:0x02ed, B:88:0x02c8, B:90:0x02ce, B:95:0x0304, B:97:0x0308, B:99:0x0310, B:101:0x0330, B:104:0x0335, B:105:0x0359, B:106:0x035a, B:107:0x0361, B:108:0x0362, B:109:0x0385, B:110:0x0386, B:114:0x039a, B:115:0x03a1, B:74:0x0268, B:76:0x026e, B:78:0x0274, B:84:0x02b7, B:65:0x022b, B:68:0x0235, B:71:0x024e, B:73:0x0256, B:85:0x02bc, B:87:0x02c2, B:116:0x03a2, B:17:0x0082), top: B:129:0x000a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0254 -> B:65:0x022b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0256 -> B:74:0x0268). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0293 -> B:82:0x029b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x02ec -> B:94:0x02ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 968
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt$inflate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
