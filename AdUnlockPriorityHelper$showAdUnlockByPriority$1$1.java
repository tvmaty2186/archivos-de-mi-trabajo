package com.newleaf.app.android.victor.player.newunlock;

import android.app.Activity;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.on4;
import defpackage.uc;
import defpackage.ws1;
import defpackage.xc;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.newunlock.AdUnlockPriorityHelper$showAdUnlockByPriority$1$1", f = "AdUnlockPriorityHelper.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 7, 8}, l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 138, 150, 166, 207, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, PsExtractor.VIDEO_STREAM_MASK, 242}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "chapterId", "$i$f$forEach", "it", "$i$a$-forEach-AdUnlockPriorityHelper$showAdUnlockByPriority$1$1$1", "$this$forEach$iv", "element$iv", "chapterId", "$i$f$forEach", "it", "$i$a$-forEach-AdUnlockPriorityHelper$showAdUnlockByPriority$1$1$1", "$this$forEach$iv", "element$iv", "$i$f$forEach", "it", "$i$a$-forEach-AdUnlockPriorityHelper$showAdUnlockByPriority$1$1$1", "$this$forEach$iv", "element$iv", "rewardAd", "$i$f$forEach", "it", "$i$a$-forEach-AdUnlockPriorityHelper$showAdUnlockByPriority$1$1$1", "rewardAd", "rewardAd"}, nl = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 144, 156, 167, 208, 225, 233, 232, 243}, s = {"L$0", "L$8", "L$9", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "L$0", "L$8", "I$2", "I$3", "I$4", "L$0", "L$8", "L$9", "I$2", "I$3", "I$4", "L$0", "L$0"}, v = 2)
final class AdUnlockPriorityHelper$showAdUnlockByPriority$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ uc $adListener;
    final /* synthetic */ xc $adLoadHelper;
    final /* synthetic */ Map<String, Object> $algorithmAdProperties;
    final /* synthetic */ on4 $episodeEntity;
    final /* synthetic */ int $placeId;
    final /* synthetic */ String $playTraceId;
    final /* synthetic */ AdReportInfo $reportInfo;
    final /* synthetic */ int $rewardConvertFree;
    final /* synthetic */ List<Integer> $types;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdUnlockPriorityHelper$showAdUnlockByPriority$1$1(List<Integer> list, Activity activity, on4 on4Var, String str, xc xcVar, AdReportInfo adReportInfo, int i2, uc ucVar, Map<String, ? extends Object> map, int i3, Continuation<? super AdUnlockPriorityHelper$showAdUnlockByPriority$1$1> continuation) {
        super(2, continuation);
        this.$types = list;
        this.$activity = activity;
        this.$episodeEntity = on4Var;
        this.$playTraceId = str;
        this.$adLoadHelper = xcVar;
        this.$reportInfo = adReportInfo;
        this.$rewardConvertFree = i2;
        this.$adListener = ucVar;
        this.$algorithmAdProperties = map;
        this.$placeId = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdUnlockPriorityHelper$showAdUnlockByPriority$1$1(this.$types, this.$activity, this.$episodeEntity, this.$playTraceId, this.$adLoadHelper, this.$reportInfo, this.$rewardConvertFree, this.$adListener, this.$algorithmAdProperties, this.$placeId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdUnlockPriorityHelper$showAdUnlockByPriority$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x03bb A[PHI: r8
      0x03bb: PHI (r8v13 int) = (r8v12 int), (r8v21 int) binds: [B:24:0x0157, B:105:0x03ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:109:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:113:0x0400  */
    /* JADX WARN: Code duplicated, block: B:116:0x0414  */
    /* JADX WARN: Code duplicated, block: B:121:0x049b  */
    /* JADX WARN: Code duplicated, block: B:23:0x014b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x049b -> B:122:0x04a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x02e9 -> B:88:0x02f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0313 -> B:92:0x0308). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r52) {
        /*
            Method dump skipped, instruction units count: 2030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.newunlock.AdUnlockPriorityHelper$showAdUnlockByPriority$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
