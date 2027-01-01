package com.newleaf.app.android.victor.library.viewmodel;

import androidx.core.app.NotificationCompat;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteItem$2", f = "NewMyListViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {651, 653, 668}, m = "invokeSuspend", n = {"idsBuilder", NotificationCompat.CATEGORY_SERVICE, "isDeleteAll", "idsBuilder", NotificationCompat.CATEGORY_SERVICE, "isDeleteAll", "idsBuilder", NotificationCompat.CATEGORY_SERVICE, "bookIds", "isDeleteAll", "requestSuccess", "deletedCount"}, nl = {653, 650, 697}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0"}, v = 2)
final class NewMyListViewModel$deleteItem$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteItem$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteItem$2$3", f = "NewMyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $deletedCount;
        final /* synthetic */ boolean $isDeleteAll;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(boolean z, e eVar, int i2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$isDeleteAll = z;
            this.this$0 = eVar;
            this.$deletedCount = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$isDeleteAll, this.this$0, this.$deletedCount, continuation);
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
            e eVar = this.this$0;
            if (z) {
                ObservableArrayList observableArrayList = eVar.t;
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
                this.this$0.t.removeAll(CollectionsKt.t0(arrayList));
                this.this$0.t.notifyChanged();
                this.this$0.v.setNewData(EmptyList.INSTANCE);
                this.this$0.x = 0;
            } else {
                ObservableArrayList observableArrayList2 = eVar.t;
                ArrayList arrayList2 = new ArrayList();
                int size2 = observableArrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    T t2 = observableArrayList2.get(i3);
                    i3++;
                    us6 us6Var = (us6) t2;
                    if ((us6Var instanceof rs6) && eVar.f2124h.contains(((rs6) us6Var).a)) {
                        arrayList2.add(t2);
                    }
                }
                this.this$0.t.removeAll(CollectionsKt.t0(arrayList2));
                this.this$0.t.notifyChanged();
                Set setT0 = CollectionsKt.t0(this.this$0.f2124h);
                ObservableArrayList observableArrayList3 = this.this$0.v;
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
                this.this$0.v.setNewData(arrayList3);
                e eVar2 = this.this$0;
                int i5 = eVar2.x - this.$deletedCount;
                if (i5 < 0) {
                    i5 = 0;
                }
                eVar2.x = i5;
            }
            e eVar3 = this.this$0;
            eVar3.z = false;
            eVar3.f2124h.clear();
            this.this$0.f2125i.setValue(Boxing.boxInt(12));
            this.this$0.j.setValue(Boxing.boxBoolean(false));
            this.this$0.o(true);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMyListViewModel$deleteItem$2(e eVar, Continuation<? super NewMyListViewModel$deleteItem$2> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMyListViewModel$deleteItem$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NewMyListViewModel$deleteItem$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01ab, code lost:
    
        if (defpackage.ki1.S(r6, r10, r20) == r1) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.NewMyListViewModel$deleteItem$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
