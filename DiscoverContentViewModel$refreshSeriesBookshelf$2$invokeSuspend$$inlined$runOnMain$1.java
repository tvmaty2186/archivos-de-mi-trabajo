package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.j2b;
import defpackage.m55;
import defpackage.pd9;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ pd9 $shelf$inlined;
    final /* synthetic */ pd9 $updated$inlined;
    final /* synthetic */ long $version$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, pd9 pd9Var, long j, pd9 pd9Var2) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$shelf$inlined = pd9Var;
        this.$version$inlined = j;
        this.$updated$inlined = pd9Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$shelf$inlined, this.$version$inlined, this.$updated$inlined);
        discoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$refreshSeriesBookshelf$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Long l = (Long) this.this$0.S.get(this.$shelf$inlined.a);
        long j = this.$version$inlined;
        if (l != null && l.longValue() == j) {
            ObservableArrayList observableArrayList = this.this$0.f2035i;
            int size = observableArrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    i2 = -1;
                    break;
                }
                T t = observableArrayList.get(i3);
                i3++;
                if (t == this.$shelf$inlined) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                pd9 pd9Var = this.$updated$inlined;
                if (pd9Var == null) {
                    this.this$0.f2035i.remove(i2);
                    this.this$0.L.setValue(Boxing.boxBoolean(true));
                } else {
                    pd9 pd9Var2 = this.$shelf$inlined;
                    String str = pd9Var.e;
                    pd9Var2.getClass();
                    pd9Var2.e = str;
                    pd9 pd9Var3 = this.$shelf$inlined;
                    List list = this.$updated$inlined.f;
                    pd9Var3.getClass();
                    list.getClass();
                    pd9Var3.f = list;
                    pd9 pd9Var4 = this.$shelf$inlined;
                    ArrayList arrayList = this.$updated$inlined.g;
                    pd9Var4.getClass();
                    pd9Var4.g = arrayList;
                    this.this$0.M.setValue(Boxing.boxInt(i2));
                }
            }
        }
        return Unit.a;
    }
}
