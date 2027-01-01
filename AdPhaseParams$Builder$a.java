package io.bidmachine.rendering.model;

import defpackage.yc3;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final /* synthetic */ class AdPhaseParams$Builder$a extends FunctionReferenceImpl implements Function2 {
    public static final AdPhaseParams$Builder$a a = new AdPhaseParams$Builder$a();

    public AdPhaseParams$Builder$a() {
        super(2, yc3.class, "mergeWith", "mergeWith(Lio/bidmachine/rendering/model/EventParams;)Lio/bidmachine/rendering/model/EventParams;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final yc3 invoke(yc3 yc3Var, yc3 yc3Var2) {
        yc3Var.getClass();
        yc3Var2.getClass();
        String str = yc3Var.b;
        String str2 = yc3Var.d;
        yc3Var2.getClass();
        EventType eventType = yc3Var.a;
        if (eventType != yc3Var2.a || !Intrinsics.b(str2, yc3Var2.d)) {
            return yc3Var;
        }
        List list = yc3Var.c;
        eventType.getClass();
        str2.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        if (str == null || StringsKt.V(str)) {
            str = yc3Var2.b;
        }
        List list2 = yc3Var2.c;
        list2.getClass();
        arrayList.addAll(list2);
        return new yc3(eventType, str2, str, arrayList);
    }
}
