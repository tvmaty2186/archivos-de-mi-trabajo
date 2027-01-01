package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.webReward.RewardWebActivity;
import defpackage.d0;
import defpackage.ga;
import defpackage.kt7;
import defpackage.w34;
import defpackage.zy5;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class PlayStatisticsPlayerBinding$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PlayStatisticsPlayerBinding$1(Object obj) {
        super(0, obj, c.class, "openRewardPage", "openRewardPage()V", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m488invoke() {
        c cVar = (c) this.receiver;
        h hVar = cVar.b;
        if (cVar.f2237i || hVar.q != null) {
            return;
        }
        cVar.a();
        kt7 kt7Var = cVar.g.o;
        String str = kt7Var != null ? kt7Var.f3527i : null;
        if (str != null) {
            String str2 = StringsKt.V(str) ? null : str;
            if (str2 != null) {
                hVar.q = new Pair(cVar.k, cVar.f2236h.a());
                cVar.c();
                ga gaVar = cVar.m;
                int i2 = RewardWebActivity.H;
                gaVar.b(w34.H(cVar.a, new d0(str2, 8)));
                return;
            }
        }
        zy5 zy5Var = zy5.a;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m488invoke();
        return Unit.a;
    }
}
