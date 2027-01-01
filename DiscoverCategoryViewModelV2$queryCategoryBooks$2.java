package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$queryCategoryBooks$2", f = "DiscoverCategoryViewModelV2.kt", i = {2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, l = {634, 636, 920, 652, 924}, m = "invokeSuspend", n = {"$i$f$runOnMain", "conditions", "lastBookId", "page", "tabId", "bsId", "conditions", "lastBookId", "resp", "page", "tabId", "bsId", "$i$f$runOnMain"}, nl = {635, 640, 923, EventTypeExtended.EVENT_TYPE_EXTENDED_SK_OVERLAY_DISMISSING_VALUE, 927}, s = {"I$0", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3"}, v = 2)
final class DiscoverCategoryViewModelV2$queryCategoryBooks$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $canUseFilterCache;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ RequestScene $requestScene;
    final /* synthetic */ RefreshScene $scene;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModelV2$queryCategoryBooks$2(boolean z, b bVar, RequestScene requestScene, RefreshScene refreshScene, boolean z2, Continuation<? super DiscoverCategoryViewModelV2$queryCategoryBooks$2> continuation) {
        super(2, continuation);
        this.$canUseFilterCache = z;
        this.this$0 = bVar;
        this.$requestScene = requestScene;
        this.$scene = refreshScene;
        this.$isRefresh = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverCategoryViewModelV2$queryCategoryBooks$2(this.$canUseFilterCache, this.this$0, this.$requestScene, this.$scene, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$queryCategoryBooks$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[LOOP:3: B:57:0x010e->B:116:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7 A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7 A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00fc A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0107 A[EDGE_INSN: B:55:0x0107->B:61:0x011f BREAK  A[LOOP:3: B:57:0x010e->B:116:?]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0110 A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0129  */
    /* JADX WARN: Code duplicated, block: B:64:0x012d A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013d A[Catch: Exception -> 0x00da, TryCatch #0 {Exception -> 0x00da, blocks: (B:37:0x00b0, B:39:0x00b7, B:41:0x00c9, B:43:0x00d7, B:46:0x00dd, B:47:0x00e8, B:49:0x00ee, B:51:0x00fc, B:53:0x0101, B:61:0x011f, B:72:0x0164, B:64:0x012d, B:66:0x013d, B:70:0x0153, B:71:0x015d, B:56:0x0109, B:58:0x0110, B:73:0x0177, B:75:0x0190), top: B:103:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f9  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r0 == r11) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0235, code lost:
    
        if (defpackage.ki1.S(r6, r12, r21) == r11) goto L100;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00a3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$queryCategoryBooks$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
