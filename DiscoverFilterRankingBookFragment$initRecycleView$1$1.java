package com.newleaf.app.android.victor.hall.discover.newhall;

import defpackage.pb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class DiscoverFilterRankingBookFragment$initRecycleView$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public DiscoverFilterRankingBookFragment$initRecycleView$1$1(Object obj) {
        super(1, obj, pb.class, "collect", "collect(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.a;
    }

    public final void invoke(String str) {
        ((pb) this.receiver).a(str);
    }
}
