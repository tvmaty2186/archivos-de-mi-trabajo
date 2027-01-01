package com.newleaf.app.android.victor.library.viewmodel;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rs6;
import defpackage.us6;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$deleteItem$2", f = "MyListViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {392, TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE}, m = "invokeSuspend", n = {"idsBuilder", "isDeleteAll", "idsBuilder", "ret", "bookIds", "isDeleteAll"}, nl = {391, 434}, s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 2)
final class MyListViewModel$deleteItem$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$deleteItem$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$deleteItem$2$3", f = "MyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isDeleteAll;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(boolean z, d dVar, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$isDeleteAll = z;
            this.this$0 = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$isDeleteAll, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            boolean z = this.$isDeleteAll;
            d dVar = this.this$0;
            if (z) {
                ObservableArrayList observableArrayList = dVar.n;
                ArrayList arrayList = new ArrayList();
                int size = observableArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    T t = observableArrayList.get(i2);
                    i2++;
                    if (t instanceof rs6) {
                        arrayList.add(t);
                    }
                }
                this.this$0.n.removeAll(CollectionsKt.t0(arrayList));
                this.this$0.n.notifyChanged();
                this.this$0.p.setNewData(EmptyList.INSTANCE);
            } else {
                ObservableArrayList observableArrayList2 = dVar.n;
                ArrayList arrayList2 = new ArrayList();
                int size2 = observableArrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    T t2 = observableArrayList2.get(i3);
                    i3++;
                    us6 us6Var = (us6) t2;
                    if ((us6Var instanceof rs6) && dVar.f2122h.contains(((rs6) us6Var).a)) {
                        arrayList2.add(t2);
                    }
                }
                this.this$0.n.removeAll(CollectionsKt.t0(arrayList2));
                this.this$0.n.notifyChanged();
                Set setT0 = CollectionsKt.t0(this.this$0.f2122h);
                ObservableArrayList observableArrayList3 = this.this$0.p;
                ArrayList arrayList3 = new ArrayList();
                int size3 = observableArrayList3.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj2 = observableArrayList3.get(i4);
                    i4++;
                    if (!setT0.contains((LibraryBookBean) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                this.this$0.p.setNewData(arrayList3);
            }
            this.this$0.f2122h.clear();
            if (this.this$0.p.isEmpty()) {
                this.this$0.f2123i.setValue(Boxing.boxInt(1));
                this.this$0.n(true);
            }
            this.this$0.f2123i.setValue(Boxing.boxInt(12));
            this.this$0.j.setValue(Boxing.boxBoolean(false));
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListViewModel$deleteItem$2(d dVar, Continuation<? super MyListViewModel$deleteItem$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyListViewModel$deleteItem$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyListViewModel$deleteItem$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0173, code lost:
    
        if (defpackage.ki1.S(r9, r11, r20) == r1) goto L42;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$deleteItem$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
