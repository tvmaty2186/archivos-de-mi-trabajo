package com.newleaf.app.android.victor.library.fragment;

import defpackage.hr7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class NewMyListWatchListFragment$initView$2$2 extends FunctionReferenceImpl implements Function1<hr7, Unit> {
    public NewMyListWatchListFragment$initView$2$2(Object obj) {
        super(1, obj, NewMyListWatchListFragment.class, "reportWatchListModuleShow", "reportWatchListModuleShow(Lcom/newleaf/app/android/victor/hall/bean/PlantGrassSeriesCombineItemModel;)V", 0);
    }

    public final void invoke(hr7 hr7Var) {
        hr7Var.getClass();
        NewMyListWatchListFragment newMyListWatchListFragment = (NewMyListWatchListFragment) this.receiver;
        newMyListWatchListFragment.getClass();
        String id = hr7Var.f2952h.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (string.length() != 0 && newMyListWatchListFragment.f2115i.add(string)) {
            NewMyListWatchListFragment.x("show", hr7Var);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((hr7) obj);
        return Unit.a;
    }
}
