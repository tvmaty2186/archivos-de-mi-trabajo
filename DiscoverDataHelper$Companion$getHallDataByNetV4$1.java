package com.newleaf.app.android.victor.hall.discover.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverDataHelper$Companion", f = "DiscoverDataHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {201}, m = "getHallDataByNetV4", n = {"currentTagId", "totalMd5", "firstChannelMd5", "refreshScene", "page", "lastShelfId", "shelfOrderMd5", "showSessionId", "$this$tryCatch$iv", "it", "firstChannelId", "secondChannelId", "$i$f$tryCatch", "$i$a$-tryCatch-DiscoverDataHelper$Companion$getHallDataByNetV4$2", "isFirstReq", "noContinueWatch", "actionType"}, nl = {216}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"}, v = 2)
final class DiscoverDataHelper$Companion$getHallDataByNetV4$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverDataHelper$Companion$getHallDataByNetV4$1(a aVar, Continuation<? super DiscoverDataHelper$Companion$getHallDataByNetV4$1> continuation) {
        super(continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(0, 0, null, null, null, null, null, null, null, null, this);
    }
}
