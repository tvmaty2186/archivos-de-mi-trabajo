package com.newleaf.app.android.victor.hall.plantgrass;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.or7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final /* synthetic */ class PlantGrassSeriesDetailActivity$detailAdapter$2$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public PlantGrassSeriesDetailActivity$detailAdapter$2$1$1(Object obj) {
        super(1, obj, b.class, "updateDescriptionExpanded", "updateDescriptionExpanded(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ObservableArrayList observableArrayList = ((b) this.receiver).g;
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
            if (t instanceof or7) {
                break;
            } else {
                i2++;
            }
        }
        Object objR = CollectionsKt.R(i2, observableArrayList);
        or7 or7Var = objR instanceof or7 ? (or7) objR : null;
        if (or7Var == null || or7Var.l == z) {
            return;
        }
        String str = or7Var.a;
        String str2 = or7Var.b;
        String str3 = or7Var.c;
        String str4 = or7Var.d;
        String str5 = or7Var.e;
        String str6 = or7Var.f;
        String str7 = or7Var.g;
        int i4 = or7Var.f3835h;
        int i5 = or7Var.f3836i;
        long j = or7Var.j;
        boolean z2 = or7Var.k;
        str.getClass();
        observableArrayList.set(i2, new or7(str, str2, str3, str4, str5, str6, str7, i4, i5, j, z2, z));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.a;
    }
}
