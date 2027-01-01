package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.model.OnDownloadProgressEvent;
import defpackage.b88;
import defpackage.e88;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.m55;
import defpackage.u44;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "bytesDownloaded", "", "totalBytes"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1", f = "CommonAdViewerExposedFunctions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 extends SuspendLambda implements u44 {
    final /* synthetic */ e88 $$this$channelFlow;
    final /* synthetic */ String $downloadId;
    /* synthetic */ long J$0;
    /* synthetic */ long J$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(e88 e88Var, String str, Continuation<? super CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1> continuation) {
        super(3, continuation);
        this.$$this$channelFlow = e88Var;
        this.$downloadId = str;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).longValue(), ((Number) obj2).longValue(), (Continuation<? super Unit>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        long j = this.J$0;
        long j2 = this.J$1;
        Integer numBoxInt = j2 > 0 ? Boxing.boxInt(jg8.d((int) ((100 * j) / j2), 0, 100)) : null;
        e88 e88Var = this.$$this$channelFlow;
        String str = this.$downloadId;
        Long lBoxLong = Boxing.boxLong(j2);
        String lowerCase = "REMOTE".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        ((b88) e88Var).f(new OnDownloadProgressEvent(str, numBoxInt, j, lBoxLong, false, null, lowerCase));
        return Unit.a;
    }

    public final Object invoke(long j, long j2, Continuation<? super Unit> continuation) {
        CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1 = new CommonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1(this.$$this$channelFlow, this.$downloadId, continuation);
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.J$0 = j;
        commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.J$1 = j2;
        return commonAdViewerExposedFunctionsKt$downloadWithProgress$1$progressFlow$1$result$1.invokeSuspend(Unit.a);
    }
}
