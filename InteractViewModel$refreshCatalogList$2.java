package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$refreshCatalogList$2", f = "InteractViewModel.kt", i = {1, 1, 1}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE, 633}, m = "invokeSuspend", n = {"catalogListResp", "episodeEntityList", "isEqual"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE, 653}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class InteractViewModel$refreshCatalogList$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ int $isAutoUnlock;
    final /* synthetic */ boolean $isBatchBuy;
    final /* synthetic */ boolean $needLoadCurData;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$refreshCatalogList$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$refreshCatalogList$2$2", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bookId;
        final /* synthetic */ String $chapterId;
        final /* synthetic */ List<InteractEntity> $episodeEntityList;
        final /* synthetic */ int $isAutoUnlock;
        final /* synthetic */ boolean $isBatchBuy;
        final /* synthetic */ boolean $isEqual;
        final /* synthetic */ boolean $needLoadCurData;
        int label;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(a aVar, List<InteractEntity> list, boolean z, boolean z2, boolean z3, String str, String str2, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = aVar;
            this.$episodeEntityList = list;
            this.$isEqual = z;
            this.$isBatchBuy = z2;
            this.$needLoadCurData = z3;
            this.$bookId = str;
            this.$chapterId = str2;
            this.$isAutoUnlock = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$episodeEntityList, this.$isEqual, this.$isBatchBuy, this.$needLoadCurData, this.$bookId, this.$chapterId, this.$isAutoUnlock, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            this.this$0.f2099h.setValue(this.$episodeEntityList);
            if (this.$isEqual || ji1.s(this.this$0.t())) {
                if (this.$isBatchBuy || this.$needLoadCurData) {
                    a.G(this.this$0, this.$bookId, this.$chapterId, 1, this.$isAutoUnlock, 112);
                }
                LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(0));
            } else {
                LiveEventBus.get("catalogue_data_update").post(Boxing.boxInt(1));
                rea.g(R.string.episode_offline_tips);
            }
            a aVar = this.this$0;
            aVar.M = aVar.N;
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$refreshCatalogList$2(a aVar, String str, boolean z, boolean z2, String str2, int i2, Continuation<? super InteractViewModel$refreshCatalogList$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$bookId = str;
        this.$isBatchBuy = z;
        this.$needLoadCurData = z2;
        this.$chapterId = str2;
        this.$isAutoUnlock = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractViewModel$refreshCatalogList$2(this.this$0, this.$bookId, this.$isBatchBuy, this.$needLoadCurData, this.$chapterId, this.$isAutoUnlock, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$refreshCatalogList$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00de, code lost:
    
        if (defpackage.ki1.S(r4, r7, r17) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$refreshCatalogList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
