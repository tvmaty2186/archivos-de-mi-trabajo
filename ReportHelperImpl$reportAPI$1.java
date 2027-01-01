package com.newleaf.app.android.victor.report.kissreport;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl", f = "ReportHelperImpl.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {234, 273, 276}, m = "reportAPI", n = {TJAdUnitConstants.String.BEACON_PARAMS, "maps", "badIds", "p", "param", "isNowReport", TJAdUnitConstants.String.BEACON_PARAMS, "maps", "badIds", "json", "compress", "base64Str", "reportHost", "signedBody", "isNowReport", TJAdUnitConstants.String.BEACON_PARAMS, "maps", "badIds", "json", "compress", "base64Str", "reportHost", TtmlNode.TAG_BODY, "isNowReport"}, nl = {237, 278, 278}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0"}, v = 2)
final class ReportHelperImpl$reportAPI$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportHelperImpl$reportAPI$1(b bVar, Continuation<? super ReportHelperImpl$reportAPI$1> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return b.b(this.this$0, null, false, this);
    }
}
