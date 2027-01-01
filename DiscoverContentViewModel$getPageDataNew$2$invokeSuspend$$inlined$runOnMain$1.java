package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.StaggeredPageList;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.ff4;
import defpackage.gf4;
import defpackage.gx8;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.ke0;
import defpackage.m55;
import defpackage.vd4;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ StaggeredPageList $data$inlined;
    final /* synthetic */ ke0 $lsatShelfModel$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, BaseResp baseResp, StaggeredPageList staggeredPageList, ke0 ke0Var) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$resp$inlined = baseResp;
        this.$data$inlined = staggeredPageList;
        this.$lsatShelfModel$inlined = ke0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$data$inlined, this.$lsatShelfModel$inlined);
        discoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        boolean z;
        List<HallBookBean> lists;
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2;
        int i2;
        ke0 gf4Var;
        boolean z3;
        boolean z4;
        boolean z5;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        int i3 = c.Z;
        cVar.w = false;
        if (!this.$resp$inlined.isResponceOk()) {
            gx8.f(4, "-5", "data is empty");
            return null;
        }
        c cVar2 = this.this$0;
        StaggeredPageList staggeredPageList = this.$data$inlined;
        cVar2.J = staggeredPageList != null ? staggeredPageList.getBatchId() : 0;
        c cVar3 = this.this$0;
        StaggeredPageList staggeredPageList2 = this.$data$inlined;
        cVar3.K = staggeredPageList2 != null ? staggeredPageList2.getLastBookId() : null;
        c cVar4 = this.this$0;
        StaggeredPageList staggeredPageList3 = this.$data$inlined;
        cVar4.l = staggeredPageList3 != null ? staggeredPageList3.getShowSessionId() : null;
        boolean z6 = true;
        this.this$0.y++;
        StaggeredPageList staggeredPageList4 = this.$data$inlined;
        if (staggeredPageList4 == null || (lists = staggeredPageList4.getLists()) == null || !(!lists.isEmpty())) {
            z = false;
        } else {
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            e eVar = this.this$0.g;
            int iN = eVar != null ? eVar.n() : 0;
            List<HallBookBean> lists2 = this.$data$inlined.getLists();
            ke0 ke0Var = this.$lsatShelfModel$inlined;
            ke0Var.getClass();
            if (lists2 != null) {
                try {
                    if (!lists2.isEmpty()) {
                        int i4 = ke0Var.g;
                        int i5 = ke0Var.c;
                        int i6 = ke0Var.f3480h;
                        int i7 = ke0Var.d;
                        String str = ke0Var.f;
                        int i8 = ke0Var.f3481i;
                        boolean z7 = ke0Var.j;
                        boolean z8 = ke0Var.k;
                        boolean z9 = ke0Var instanceof gf4 ? ((gf4) ke0Var).m : false;
                        int i9 = ke0Var.a;
                        List<HallBookBean> list = lists2;
                        arrayList = null;
                        z = false;
                        try {
                            ArrayList arrayList3 = new ArrayList(dd1.o(list, 10));
                            int i10 = 0;
                            for (Object obj2 : list) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    z2 = z6;
                                    cd1.n();
                                    throw null;
                                }
                                HallBookBean hallBookBean = (HallBookBean) obj2;
                                boolean z10 = z8;
                                int i12 = i9 + i11;
                                z2 = z6;
                                if (i4 != 9) {
                                    if (i4 == 10) {
                                        z5 = z10;
                                        boolean z11 = z7;
                                        int i13 = i8;
                                        com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar2 = ip2.a;
                                        int i14 = i5;
                                        int i15 = i7;
                                        int i16 = iN;
                                        int i17 = i6;
                                        z4 = z11;
                                        gf4Var = com.newleaf.app.android.victor.hall.discover.viewmodel.a.u(i12, hallBookBean, i14, i15, "-1", str, i4, i13, i17, z4, z5, i16);
                                        i7 = i15;
                                        i2 = i13;
                                        i6 = i17;
                                        iN = i16;
                                        i5 = i14;
                                    } else if (i4 != 12) {
                                        boolean z12 = z7;
                                        try {
                                            z5 = z10;
                                            gf4Var = new vd4(i12, hallBookBean, i5, i7, str, i4, i6, iN);
                                            int i18 = i8;
                                            z4 = z12;
                                            i2 = i18;
                                        } catch (Exception unused) {
                                        }
                                    } else {
                                        z5 = z10;
                                        boolean z13 = z7;
                                        int i19 = i8;
                                        int i20 = i4;
                                        String str2 = str;
                                        gf4Var = new ff4(i12, hallBookBean, i5, i7, i20, str2, i6, iN, 1536);
                                        i4 = i20;
                                        str = str2;
                                        z4 = z13;
                                        i2 = i19;
                                    }
                                    z3 = z9;
                                } else {
                                    arrayList3 = arrayList3;
                                    i2 = i8;
                                    boolean z14 = z7;
                                    int i21 = iN;
                                    int i22 = i6;
                                    boolean z15 = z9;
                                    gf4Var = new gf4(i12, hallBookBean, i5, i7, str, i4, z14, z10, z15, i22, i21);
                                    z3 = z15;
                                    z4 = z14;
                                    i6 = i22;
                                    z5 = z10;
                                    iN = i21;
                                }
                                arrayList3.add(gf4Var);
                                z9 = z3;
                                z7 = z4;
                                z8 = z5;
                                arrayList3 = arrayList3;
                                i8 = i2;
                                i10 = i11;
                                z6 = z2;
                            }
                            z2 = z6;
                            arrayList2 = arrayList3;
                        } catch (Exception unused2) {
                            z2 = z6;
                        }
                    } else {
                        z = false;
                        z2 = true;
                        arrayList = null;
                    }
                } catch (Exception unused3) {
                }
                arrayList2 = arrayList;
            } else {
                z = false;
                z2 = true;
                arrayList = null;
                arrayList2 = arrayList;
            }
            if (arrayList2 != null && (!arrayList2.isEmpty()) == z2) {
                this.this$0.f2035i.addAll(arrayList2);
            }
        }
        StaggeredPageList staggeredPageList5 = this.$data$inlined;
        if (staggeredPageList5 == null || staggeredPageList5.isFinished() != 1) {
            this.this$0.r.setValue(Boxing.boxBoolean(true));
        } else {
            ObservableArrayList observableArrayList = this.this$0.f2035i;
            com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(CollectionsKt.W(observableArrayList), observableArrayList);
            this.this$0.r.setValue(Boxing.boxBoolean(z));
        }
        return Unit.a;
    }
}
