package net;

import com.newleaf.app.android.victor.database.CollectBookEntity;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "net.VictorApiUtils$addCollectBook$job$2", f = "VictorApiUtils.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {}, v = 2)
final class VictorApiUtils$addCollectBook$job$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollectBookEntity $bookInfo;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ String $fromPosition;
    final /* synthetic */ boolean $isCollect;
    final /* synthetic */ String $pageName;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ int $position;
    final /* synthetic */ String $reportInfo;
    final /* synthetic */ Function1<Boolean, Unit> $result;
    final /* synthetic */ String $scene;
    final /* synthetic */ int $videoType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VictorApiUtils$addCollectBook$job$2(CollectBookEntity collectBookEntity, String str, int i2, boolean z, String str2, String str3, int i3, String str4, String str5, String str6, Function1<? super Boolean, Unit> function1, Continuation<? super VictorApiUtils$addCollectBook$job$2> continuation) {
        super(2, continuation);
        this.$bookInfo = collectBookEntity;
        this.$chapterId = str;
        this.$position = i2;
        this.$isCollect = z;
        this.$scene = str2;
        this.$pageName = str3;
        this.$videoType = i3;
        this.$fromPosition = str4;
        this.$playTraceId = str5;
        this.$reportInfo = str6;
        this.$result = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VictorApiUtils$addCollectBook$job$2(this.$bookInfo, this.$chapterId, this.$position, this.$isCollect, this.$scene, this.$pageName, this.$videoType, this.$fromPosition, this.$playTraceId, this.$reportInfo, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VictorApiUtils$addCollectBook$job$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x006c, code lost:
    
        if (r2 == r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008f, code lost:
    
        if (r2 == r1) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.VictorApiUtils$addCollectBook$job$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
