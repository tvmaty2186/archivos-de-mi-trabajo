package net;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "net.VictorApiUtils", f = "VictorApiUtils.kt", i = {0, 0, 1, 1}, l = {293, Sdk.SDKError.Reason.AD_EXPIRED_VALUE}, m = "requestPlayListCollect", n = {"playListId", "isCollect", "playListId", "isCollect"}, nl = {294, Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 2)
final class VictorApiUtils$requestPlayListCollect$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VictorApiUtils$requestPlayListCollect$1(a aVar, Continuation<? super VictorApiUtils$requestPlayListCollect$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return a.a(this.this$0, false, null, this);
    }
}
