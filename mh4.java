package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.bean.NovelBenefitJumpParam;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteActivity;
import com.newleaf.app.android.victor.profile.rewards.EarnRewardsActivity;
import com.newleaf.app.android.victor.vip.v2.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class mh4 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ InterestDetail b;
    public final /* synthetic */ ph4 c;
    public final /* synthetic */ QuickMultiTypeViewHolder2.Holder d;

    public /* synthetic */ mh4(ph4 ph4Var, QuickMultiTypeViewHolder2.Holder holder, InterestDetail interestDetail) {
        this.c = ph4Var;
        this.d = holder;
        this.b = interestDetail;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        QuickMultiTypeViewHolder2.Holder holder = this.d;
        ph4 ph4Var = this.c;
        InterestDetail interestDetail = this.b;
        switch (i2) {
            case 0:
                a aVar = ph4Var.a;
                if (aVar != null) {
                    a.l(aVar, "unlimited_reading_click", null, null, null, null, null, 62);
                }
                Context context = ((r95) holder.getDataBinding()).t.getContext();
                context.getClass();
                NovelBenefitJumpParam novelJumpParam = interestDetail.getNovelJumpParam();
                LiveEventBus.get("vip_novel_benefit_channel").post(new xk5(novelJumpParam != null ? novelJumpParam.getFirstChannelId() : 0, novelJumpParam != null ? novelJumpParam.getSecondChannelId() : 0));
                boolean z = MainActivity.P;
                Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                Bundle bundle = new Bundle();
                Unit unit = Unit.a;
                intent.putExtras(bundle);
                intent.addFlags(67108864);
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
                break;
            default:
                a aVar2 = ph4Var.a;
                String type = interestDetail.getType();
                if (Intrinsics.b(type, "1")) {
                    if (aVar2 != null) {
                        a.l(aVar2, "earn_click", null, null, null, null, null, 62);
                    }
                    int i3 = EarnRewardsActivity.H;
                    Context context2 = ((r95) holder.getDataBinding()).t.getContext();
                    context2.getClass();
                    mf9.m(context2, "my_vip", new b73(19), 4);
                } else if (Intrinsics.b(type, "2")) {
                    if (aVar2 != null) {
                        a.l(aVar2, "voting", null, null, null, null, null, 62);
                    }
                    int i4 = EpisodeVoteActivity.E;
                    Context context3 = ((r95) holder.getDataBinding()).t.getContext();
                    context3.getClass();
                    sa2.G(context3, new nh4(interestDetail, 0));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ mh4(InterestDetail interestDetail, ph4 ph4Var, QuickMultiTypeViewHolder2.Holder holder) {
        this.b = interestDetail;
        this.c = ph4Var;
        this.d = holder;
    }
}
