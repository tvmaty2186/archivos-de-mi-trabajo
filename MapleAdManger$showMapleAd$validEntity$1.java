package com.newleaf.app.android.victor.ad.mapleAd;

import com.newleaf.app.android.victor.database.MapleAdEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/newleaf/app/android/victor/database/MapleAdEntity;", "<anonymous>", "(Lws1;)Lcom/newleaf/app/android/victor/database/MapleAdEntity;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.ad.mapleAd.MapleAdManger$showMapleAd$validEntity$1", f = "MapleAdManger.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class MapleAdManger$showMapleAd$validEntity$1 extends SuspendLambda implements Function2<ws1, Continuation<? super MapleAdEntity>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $freezeType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapleAdManger$showMapleAd$validEntity$1(String str, boolean z, Continuation<? super MapleAdManger$showMapleAd$validEntity$1> continuation) {
        super(2, continuation);
        this.$chapterId = str;
        this.$freezeType = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MapleAdManger$showMapleAd$validEntity$1(this.$chapterId, this.$freezeType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super MapleAdEntity> continuation) {
        return ((MapleAdManger$showMapleAd$validEntity$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        a aVar = a.a;
        return a.b(this.$chapterId, this.$freezeType);
    }
}
