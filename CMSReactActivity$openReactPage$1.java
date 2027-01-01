package com.newleaf.app.android.victor.cmsrn;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.tapjoy.TJKeyValueStorageKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.CMSReactActivity", f = "CMSReactActivity.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {232, 236, 237}, m = "openReactPage", n = {TJKeyValueStorageKt.KEY, "comp", "initialProps", TJKeyValueStorageKt.KEY, "comp", "initialProps", TJKeyValueStorageKt.KEY, "comp", "initialProps", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW}, nl = {236, 237, PsExtractor.VIDEO_STREAM_MASK}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
final class CMSReactActivity$openReactPage$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CMSReactActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMSReactActivity$openReactPage$1(CMSReactActivity cMSReactActivity, Continuation<? super CMSReactActivity$openReactPage$1> continuation) {
        super(continuation);
        this.this$0 = cMSReactActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.z(null, null, null, this);
    }
}
