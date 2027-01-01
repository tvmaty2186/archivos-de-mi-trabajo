package com.newleaf.app.android.victor.common.vote.v2;

import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.p24;
import defpackage.p57;
import defpackage.q24;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BaseVMFragment b;

    public /* synthetic */ f(BaseVMFragment baseVMFragment, int i2) {
        this.a = i2;
        this.b = baseVMFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        BaseVMFragment baseVMFragment = this.b;
        switch (i2) {
            case 0:
                VoteCurrentRankingFragment voteCurrentRankingFragment = (VoteCurrentRankingFragment) baseVMFragment;
                ki1.C(androidx.lifecycle.b.a(voteCurrentRankingFragment), null, null, new VoteCurrentRankingFragment$initView$1$1(voteCurrentRankingFragment, null), 3);
                ((p24) voteCurrentRankingFragment.k()).r.scrollToPosition(0);
                p57.p("return_top_click", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                break;
            default:
                VoteHistoryFragment voteHistoryFragment = (VoteHistoryFragment) baseVMFragment;
                ki1.C(androidx.lifecycle.b.a(voteHistoryFragment), null, null, new VoteHistoryFragment$initView$1$1(voteHistoryFragment, null), 3);
                ((q24) voteHistoryFragment.k()).r.scrollToPosition(0);
                p57.p("return_top_click", "main_scene", lt8.a.a, null, null, 0, 0, 0, 0, 0, 0, null, null, null, 0, 32760);
                break;
        }
        return Unit.a;
    }
}
