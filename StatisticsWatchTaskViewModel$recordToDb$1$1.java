package com.newleaf.app.android.victor.view.floatview;

import com.newleaf.app.android.victor.database.BookWatchRecordEntity;
import com.newleaf.app.android.victor.database.BookWatchRecordRepository;
import com.newleaf.app.android.victor.database.InteractBookWatchRecordEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.manager.l;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.slb;
import defpackage.ws1;
import defpackage.xxa;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.StatisticsWatchTaskViewModel$recordToDb$1$1", f = "StatisticsWatchTaskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class StatisticsWatchTaskViewModel$recordToDb$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ slb $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticsWatchTaskViewModel$recordToDb$1$1(slb slbVar, Continuation<? super StatisticsWatchTaskViewModel$recordToDb$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = slbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StatisticsWatchTaskViewModel$recordToDb$1$1(this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((StatisticsWatchTaskViewModel$recordToDb$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String clip_id;
        InteractClipEntity interactClipEntity;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        slb slbVar = this.$viewModel;
        if (slbVar.c != null) {
            String strA = slbVar.a();
            String strB = this.$viewModel.b();
            com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVar = this.$viewModel.c;
            if (aVar == null || (interactClipEntity = aVar.t) == null || (clip_id = interactClipEntity.getClip_id()) == null) {
                clip_id = "";
            }
            String str = clip_id;
            ConcurrentHashMap concurrentHashMap = c.r;
            l lVar = xxa.a;
            Long l = (Long) concurrentHashMap.get(lVar.A() + strA + strB + str);
            long jLongValue = l != null ? l.longValue() : 0L;
            BookWatchRecordRepository.Companion companion = BookWatchRecordRepository.INSTANCE;
            InteractBookWatchRecordEntity itemInteract = companion.getInstance().getItemInteract(lVar.A(), strA, strB, str);
            if (itemInteract == null) {
                Boxing.boxLong(companion.getInstance().insertInteract(new InteractBookWatchRecordEntity(dv9.k(lVar.A(), strA, strB, str), lVar.A(), strA, strB, str, jLongValue)));
            } else {
                BookWatchRecordRepository companion2 = companion.getInstance();
                itemInteract.setValidWatchTime(jLongValue);
                companion2.updateInteract(itemInteract);
            }
        } else {
            String strA2 = slbVar.a();
            String strB2 = this.$viewModel.b();
            ConcurrentHashMap concurrentHashMap2 = c.r;
            l lVar2 = xxa.a;
            Long l2 = (Long) concurrentHashMap2.get(lVar2.A() + strA2 + strB2);
            long jLongValue2 = l2 != null ? l2.longValue() : 0L;
            BookWatchRecordRepository.Companion companion3 = BookWatchRecordRepository.INSTANCE;
            BookWatchRecordEntity item = companion3.getInstance().getItem(lVar2.A(), strA2, strB2);
            if (item == null) {
                Boxing.boxLong(companion3.getInstance().insert(new BookWatchRecordEntity(js1.i(lVar2.A(), strA2, strB2), lVar2.A(), strA2, strB2, jLongValue2)));
            } else {
                BookWatchRecordRepository companion4 = companion3.getInstance();
                item.setValidWatchTime(jLongValue2);
                companion4.update(item);
            }
        }
        return Unit.a;
    }
}
