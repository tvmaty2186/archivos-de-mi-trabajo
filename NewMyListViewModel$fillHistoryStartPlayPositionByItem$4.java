package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.database.CacheBookEntity;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$fillHistoryStartPlayPositionByItem$4", f = "NewMyListViewModel.kt", i = {0}, l = {548}, m = "invokeSuspend", n = {"startTime"}, nl = {552}, s = {"J$0"}, v = 2)
final class NewMyListViewModel$fillHistoryStartPlayPositionByItem$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ LibraryBookBean $item;
    final /* synthetic */ Function0<Unit> $onChanged;
    final /* synthetic */ String $requestKey;
    long J$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListViewModel$fillHistoryStartPlayPositionByItem$4(LibraryBookBean libraryBookBean, e eVar, String str, Function0<Unit> function0, String str2, Continuation<? super NewMyListViewModel$fillHistoryStartPlayPositionByItem$4> continuation) {
        super(2, continuation);
        this.$item = libraryBookBean;
        this.this$0 = eVar;
        this.$requestKey = str;
        this.$onChanged = function0;
        this.$bookId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMyListViewModel$fillHistoryStartPlayPositionByItem$4(this.$item, this.this$0, this.$requestKey, this.$onChanged, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NewMyListViewModel$fillHistoryStartPlayPositionByItem$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        StartPlay start_play;
        List<String> vtt_lang;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = this.$bookId;
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1 newMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1 = new NewMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1(str, null);
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = ki1.S(u82Var, newMyListViewModel$fillHistoryStartPlayPositionByItem$4$recordList$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            List list = (List) obj;
            CacheBookEntity cacheBookEntity = (CacheBookEntity) CollectionsKt.firstOrNull(list);
            String str2 = cacheBookEntity != null ? cacheBookEntity.subtitleLang : null;
            if (str2 != null && str2.length() != 0 && (start_play = this.$item.getStart_play()) != null) {
                ArrayList arrayList = new ArrayList();
                LibraryBookBean libraryBookBean = this.$item;
                arrayList.add(str2);
                StartPlay start_play2 = libraryBookBean.getStart_play();
                if (start_play2 != null && (vtt_lang = start_play2.getVtt_lang()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : vtt_lang) {
                        String str3 = (String) obj2;
                        if (str3.length() > 0 && !Intrinsics.b(str3, str2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList.addAll(arrayList2);
                }
                start_play.setVtt_lang(arrayList);
            }
            CacheBookEntity cacheBookEntity2 = (CacheBookEntity) CollectionsKt.firstOrNull(list);
            Long lBoxLong = cacheBookEntity2 != null ? Boxing.boxLong(cacheBookEntity2.playedTime) : null;
            System.currentTimeMillis();
            this.this$0.Q.remove(this.$requestKey);
            if (!Intrinsics.b(this.$item.getStartPlayPosition(), lBoxLong)) {
                this.$item.setStartPlayPosition(lBoxLong);
                Function0<Unit> function0 = this.$onChanged;
                if (function0 != null) {
                    function0.invoke();
                }
            } else if (this.$item.getStartPlayPosition() == null) {
                this.$item.setStartPlayPosition(Boxing.boxLong(0L));
                Function0<Unit> function1 = this.$onChanged;
                if (function1 != null) {
                    function1.invoke();
                }
            }
        } catch (CancellationException e) {
            this.this$0.Q.remove(this.$requestKey);
            throw e;
        } catch (Exception unused) {
            this.this$0.Q.remove(this.$requestKey);
        }
        return Unit.a;
    }
}
