package com.newleaf.app.android.victor.hall.category;

import com.newleaf.app.android.victor.hall.bean.FilterBookParams;
import com.newleaf.app.android.victor.report.kissreport.c;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import java.util.LinkedHashMap;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.category.CategoryViewModel$reportClickFilter$2", f = "CategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class CategoryViewModel$reportClickFilter$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $sortType;
    final /* synthetic */ List<FilterBookParams> $tagInfo;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewModel$reportClickFilter$2(int i2, List<FilterBookParams> list, Continuation<? super CategoryViewModel$reportClickFilter$2> continuation) {
        super(2, continuation);
        this.$sortType = i2;
        this.$tagInfo = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoryViewModel$reportClickFilter$2(this.$sortType, this.$tagInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CategoryViewModel$reportClickFilter$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = lt8.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = this.$sortType;
        List<FilterBookParams> list = this.$tagInfo;
        linkedHashMap.put("_action", "tag_click");
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "categories");
        linkedHashMap.put("sort_id", Boxing.boxInt(i2));
        linkedHashMap.put("tag_info", list);
        Unit unit = Unit.a;
        cVar.I("m_custom_event", "category_tag_click", linkedHashMap);
        return Unit.a;
    }
}
