package io.ktor.websocket;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.fb9;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", f = "DefaultWebSocketSession.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7}, l = {TTAdConstant.LANDING_PAGE_TYPE_CODE, 207, 260, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 216, 231, 246, 260, 260, 260, 260}, m = "invokeSuspend", n = {"$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "frame", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv", "$this$launch", "firstFrame", "frameBody", "closeFramePresented", "$this$consume$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$6", "L$0", "L$1", "L$2", "L$3", "L$6"})
final class DefaultWebSocketSessionImpl$runIncomingProcessor$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ fb9 $ponger;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ DefaultWebSocketSessionImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultWebSocketSessionImpl$runIncomingProcessor$1(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, fb9 fb9Var, Continuation<? super DefaultWebSocketSessionImpl$runIncomingProcessor$1> continuation) {
        super(2, continuation);
        this.this$0 = defaultWebSocketSessionImpl;
        this.$ponger = fb9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultWebSocketSessionImpl$runIncomingProcessor$1 defaultWebSocketSessionImpl$runIncomingProcessor$1 = new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this.this$0, this.$ponger, continuation);
        defaultWebSocketSessionImpl$runIncomingProcessor$1.L$0 = obj;
        return defaultWebSocketSessionImpl$runIncomingProcessor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DefaultWebSocketSessionImpl$runIncomingProcessor$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0172  */
    /* JADX WARN: Code duplicated, block: B:44:0x0185 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:112:0x03bd, B:42:0x017d, B:44:0x0185, B:46:0x0193, B:47:0x01af, B:49:0x01b3, B:51:0x01bb, B:53:0x01c7, B:54:0x01c9, B:57:0x01e7, B:68:0x022c, B:70:0x0230, B:72:0x0236, B:75:0x0251, B:76:0x0255, B:78:0x0259, B:81:0x0274, B:82:0x0278, B:114:0x03c5, B:14:0x006c, B:22:0x00c2, B:25:0x00e8, B:30:0x0105, B:33:0x012a), top: B:161:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0193 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:112:0x03bd, B:42:0x017d, B:44:0x0185, B:46:0x0193, B:47:0x01af, B:49:0x01b3, B:51:0x01bb, B:53:0x01c7, B:54:0x01c9, B:57:0x01e7, B:68:0x022c, B:70:0x0230, B:72:0x0236, B:75:0x0251, B:76:0x0255, B:78:0x0259, B:81:0x0274, B:82:0x0278, B:114:0x03c5, B:14:0x006c, B:22:0x00c2, B:25:0x00e8, B:30:0x0105, B:33:0x012a), top: B:161:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x022b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0255 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:112:0x03bd, B:42:0x017d, B:44:0x0185, B:46:0x0193, B:47:0x01af, B:49:0x01b3, B:51:0x01bb, B:53:0x01c7, B:54:0x01c9, B:57:0x01e7, B:68:0x022c, B:70:0x0230, B:72:0x0236, B:75:0x0251, B:76:0x0255, B:78:0x0259, B:81:0x0274, B:82:0x0278, B:114:0x03c5, B:14:0x006c, B:22:0x00c2, B:25:0x00e8, B:30:0x0105, B:33:0x012a), top: B:161:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0259 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:112:0x03bd, B:42:0x017d, B:44:0x0185, B:46:0x0193, B:47:0x01af, B:49:0x01b3, B:51:0x01bb, B:53:0x01c7, B:54:0x01c9, B:57:0x01e7, B:68:0x022c, B:70:0x0230, B:72:0x0236, B:75:0x0251, B:76:0x0255, B:78:0x0259, B:81:0x0274, B:82:0x0278, B:114:0x03c5, B:14:0x006c, B:22:0x00c2, B:25:0x00e8, B:30:0x0105, B:33:0x012a), top: B:161:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0272  */
    /* JADX WARN: Code duplicated, block: B:81:0x0274 A[Catch: all -> 0x0048, TryCatch #3 {all -> 0x0048, blocks: (B:9:0x0043, B:112:0x03bd, B:42:0x017d, B:44:0x0185, B:46:0x0193, B:47:0x01af, B:49:0x01b3, B:51:0x01bb, B:53:0x01c7, B:54:0x01c9, B:57:0x01e7, B:68:0x022c, B:70:0x0230, B:72:0x0236, B:75:0x0251, B:76:0x0255, B:78:0x0259, B:81:0x0274, B:82:0x0278, B:114:0x03c5, B:14:0x006c, B:22:0x00c2, B:25:0x00e8, B:30:0x0105, B:33:0x012a), top: B:161:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, io.ktor.websocket.Frame] */
    /* JADX WARN: Type inference failed for: r0v51, types: [io.ktor.websocket.Frame, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r3v33, types: [io.ktor.websocket.WebSocketExtension] */
    /* JADX WARN: Type inference failed for: r5v20, types: [fb9, kotlinx.coroutines.channels.a] */
    /* JADX WARN: Type inference failed for: r5v25, types: [T, java.lang.Object] */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0311 -> B:104:0x0319). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x03b5 -> B:112:0x03bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0234 -> B:104:0x0319). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
