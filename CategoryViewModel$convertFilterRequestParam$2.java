package com.newleaf.app.android.victor.hall.category;

import android.util.Base64;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterBookParams;
import com.newleaf.app.android.victor.hall.bean.FilterTagItemParams;
import defpackage.b21;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.l21;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.z11;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Ll21;", "<anonymous>", "(Lws1;)Ll21;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$convertFilterRequestParam$2", f = "CategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CategoryViewModel$convertFilterRequestParam$2 extends SuspendLambda implements Function2<ws1, Continuation<? super l21>, Object> {
    final /* synthetic */ List<b21> $this_convertFilterRequestParam;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$convertFilterRequestParam$2(List<b21> list, b bVar, Continuation<? super CategoryViewModel$convertFilterRequestParam$2> continuation) {
        super(2, continuation);
        this.$this_convertFilterRequestParam = list;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryViewModel$convertFilterRequestParam$2(this.$this_convertFilterRequestParam, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super l21> continuation) {
        return ((CategoryViewModel$convertFilterRequestParam$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        boolean z;
        ArrayList arrayList;
        z11 z11Var;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        List<b21> list = this.$this_convertFilterRequestParam;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((b21) next).a);
        b21 b21Var = (b21) next;
        int i2 = (b21Var == null || (z11Var = b21Var.d) == null) ? 0 : z11Var.a;
        for (b21 b21Var2 : list) {
            List listJ = this.this$0.u ? b21Var2.e : cd1.j(b21Var2.d);
            if (listJ.isEmpty()) {
                z = true;
            } else {
                List list2 = listJ;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (Intrinsics.b(((z11) it2.next()).b, "ID_ALL")) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
            DiscoverCategoryInfo discoverCategoryInfo = b21Var2.b;
            if (discoverCategoryInfo != null) {
                int sortNum = discoverCategoryInfo.getSortNum();
                int categoryType = discoverCategoryInfo.getCategoryType();
                if (z) {
                    arrayList = null;
                } else {
                    List list3 = listJ;
                    ArrayList arrayList3 = new ArrayList(dd1.o(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        String str = ((z11) it3.next()).b;
                        if (str == null) {
                            str = "";
                        }
                        arrayList3.add(new FilterTagItemParams(str));
                    }
                    arrayList = new ArrayList(arrayList3);
                }
                arrayList2.add(new FilterBookParams(sortNum, categoryType, z, arrayList));
            }
        }
        try {
            String json = qc4.a.toJson(arrayList2);
            json.getClass();
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            bytes.getClass();
            String strEncodeToString = Base64.encodeToString(bytes, 0);
            strEncodeToString.getClass();
            return new l21(strEncodeToString, i2, CollectionsKt.q0(arrayList2));
        } catch (Exception unused) {
            return new l21("", i2, arrayList2);
        }
    }
}
