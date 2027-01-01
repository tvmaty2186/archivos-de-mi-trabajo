package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.StaggeredPageList;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.dd1;
import defpackage.hr7;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.od8;
import defpackage.ql4;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1", f = "ForYouPlaylistViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ StaggeredPageList $data$inlined;
    final /* synthetic */ int $nextPage$inlined;
    final /* synthetic */ boolean $refresh$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, boolean z, e eVar, StaggeredPageList staggeredPageList, int i2) {
        super(2, continuation);
        this.$refresh$inlined = z;
        this.this$0 = eVar;
        this.$data$inlined = staggeredPageList;
        this.$nextPage$inlined = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1 forYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1 = new ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$refresh$inlined, this.this$0, this.$data$inlined, this.$nextPage$inlined);
        forYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return forYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouPlaylistViewModel$load$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$refresh$inlined) {
            ExecutorService executorService = od8.a;
            od8.d(PvPage.ForYouPlaylistTab, this.this$0.k, 4);
            this.this$0.u.clear();
            this.this$0.g.clear();
        }
        ArrayList arrayListM = ql4.M("for_you", null, Boxing.boxInt(10019), String.valueOf(this.this$0.k), "-1", 0, this.this$0.g.size(), this.$data$inlined.getLists(), 34);
        ArrayList arrayList = new ArrayList();
        int size = arrayListM.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayListM.get(i2);
            i2++;
            if (obj2 instanceof hr7) {
                arrayList.add(obj2);
            }
        }
        ObservableArrayList observableArrayList = this.this$0.g;
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            hr7 hr7Var = (hr7) obj3;
            int i4 = hr7Var.b;
            String str = hr7Var.a;
            Integer num = hr7Var.d;
            Integer num2 = hr7Var.e;
            String str2 = hr7Var.f;
            String str3 = hr7Var.g;
            SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
            str.getClass();
            seriesCombineInfo.getClass();
            arrayList2.add(new hr7(str, i4, i4, num, num2, str2, str3, seriesCombineInfo));
        }
        observableArrayList.addAll(arrayList2);
        e eVar = this.this$0;
        eVar.q = this.$nextPage$inlined;
        eVar.r = this.$data$inlined.getLastBookId();
        this.this$0.s = this.$data$inlined.getLastPlayListId();
        this.this$0.t = this.$data$inlined.getShowSessionId();
        this.this$0.o = this.$data$inlined.isFinished() != 1;
        e eVar2 = this.this$0;
        if (!eVar2.o && !eVar2.g.isEmpty() && !(CollectionsKt.W(this.this$0.g) instanceof o57)) {
            this.this$0.g.add(new o57(null, 3));
        }
        e eVar3 = this.this$0;
        eVar3.n = true;
        eVar3.m = false;
        eVar3.j();
        e eVar4 = this.this$0;
        eVar4.f2051h.setValue(eVar4.g.isEmpty() ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
        this.this$0.f2052i.setValue(Boxing.boxBoolean(true));
        return Unit.a;
    }
}
