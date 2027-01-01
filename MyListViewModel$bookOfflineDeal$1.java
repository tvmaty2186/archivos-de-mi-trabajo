package com.newleaf.app.android.victor.library.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.database.CollectRepository;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import defpackage.b46;
import defpackage.cd1;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rs6;
import defpackage.us6;
import defpackage.ws1;
import defpackage.yg4;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$bookOfflineDeal$1", f = "MyListViewModel.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE}, s = {}, v = 2)
final class MyListViewModel$bookOfflineDeal$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ d this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$bookOfflineDeal$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListViewModel$bookOfflineDeal$1$2", f = "MyListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ d this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(d dVar, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = dVar;
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$id, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            m55.getCOROUTINE_SUSPENDED();
            Object obj4 = null;
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            d dVar = this.this$0;
            String str = this.$id;
            ObservableArrayList observableArrayList = dVar.o;
            int size = observableArrayList.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i3 = -1;
                    obj2 = null;
                    break;
                }
                obj2 = observableArrayList.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                if ((obj2 instanceof LibraryBookBean) && Intrinsics.b(((LibraryBookBean) obj2).getBook_id(), str)) {
                    break;
                }
                i3 = i5;
            }
            LibraryBookBean libraryBookBean = (LibraryBookBean) obj2;
            if (libraryBookBean != null) {
                d dVar2 = this.this$0;
                ObservableArrayList observableArrayList2 = dVar2.o;
                observableArrayList2.remove(libraryBookBean);
                if (observableArrayList2.isEmpty()) {
                    dVar2.n(true);
                } else {
                    observableArrayList2.notifyChanged(i3);
                }
            }
            ObservableArrayList observableArrayList3 = this.this$0.n;
            String str2 = this.$id;
            int size2 = observableArrayList3.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    obj3 = null;
                    break;
                }
                obj3 = observableArrayList3.get(i6);
                i6++;
                us6 us6Var = (us6) obj3;
                if ((us6Var instanceof rs6) && Intrinsics.b(((rs6) us6Var).a.getBook_id(), str2)) {
                    break;
                }
            }
            us6 us6Var2 = (us6) obj3;
            if (us6Var2 != null) {
                d dVar3 = this.this$0;
                dVar3.n.remove(us6Var2);
                ObservableArrayList observableArrayList4 = dVar3.n;
                ArrayList arrayList = new ArrayList();
                int size3 = observableArrayList4.size();
                int i7 = 0;
                while (i7 < size3) {
                    T t = observableArrayList4.get(i7);
                    i7++;
                    if (t instanceof rs6) {
                        arrayList.add(t);
                    }
                }
                if (arrayList.isEmpty()) {
                    dVar3.n(true);
                }
            }
            ObservableArrayList observableArrayList5 = this.this$0.p;
            String str3 = this.$id;
            int size4 = observableArrayList5.size();
            while (i2 < size4) {
                Object obj5 = observableArrayList5.get(i2);
                i2++;
                LibraryBookBean libraryBookBean2 = (LibraryBookBean) obj5;
                if (libraryBookBean2 != null && TextUtils.equals(libraryBookBean2.getBook_id(), str3)) {
                    obj4 = obj5;
                    break;
                }
            }
            LibraryBookBean libraryBookBean3 = (LibraryBookBean) obj4;
            if (libraryBookBean3 != null) {
                this.this$0.p.remove(libraryBookBean3);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListViewModel$bookOfflineDeal$1(String str, d dVar, Continuation<? super MyListViewModel$bookOfflineDeal$1> continuation) {
        super(2, continuation);
        this.$id = str;
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyListViewModel$bookOfflineDeal$1(this.$id, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyListViewModel$bookOfflineDeal$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            try {
                CollectRepository.INSTANCE.getInstance().delCollectData(this.$id);
                HistoryRepository.INSTANCE.getInstance().delete(this.$id);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$id, null);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
