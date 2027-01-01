package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.SupperMultiViewBinder;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.player.bean.Cast;
import defpackage.ki1;
import defpackage.o95;
import defpackage.p08;
import defpackage.rea;
import defpackage.u08;
import defpackage.uc5;
import defpackage.w65;
import defpackage.wc5;
import defpackage.wz7;
import defpackage.yu2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SupperMultiViewBinder b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(SupperMultiViewBinder supperMultiViewBinder, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = supperMultiViewBinder;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = R.string.actor_action_unfollow_toast_success;
        Object obj = this.d;
        Object obj2 = this.c;
        SupperMultiViewBinder supperMultiViewBinder = this.b;
        switch (i2) {
            case 0:
                ki1.C(androidx.lifecycle.b.a(((yu2) supperMultiViewBinder).a), null, null, new DiscoverViewHolder$initTrailerLayout$1$adapter$1$1$onBindViewHolder$1$1$1(new com.newleaf.app.android.victor.notice.c(4), (HallBookBean) obj2, (o95) obj, null), 3);
                break;
            case 1:
                wz7 wz7Var = (wz7) supperMultiViewBinder;
                w65 w65Var = (w65) obj2;
                Cast cast = (Cast) obj;
                if (cast.is_follow() == 0) {
                    cast.set_follow(1);
                } else {
                    cast.set_follow(0);
                }
                wz7.a(w65Var, cast.is_follow() == 1);
                if (cast.is_follow() == 1) {
                    i3 = R.string.actor_action_follow_toast_success;
                }
                rea.g(i3);
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "/api/ms/hall/actor/follow", new PlayingDetailDesViewHolder$clickFollow$1(cast, wz7Var, w65Var, null), new PlayingDetailDesViewHolder$clickFollow$2(cast, wz7Var, null));
                break;
            case 2:
                p08 p08Var = (p08) supperMultiViewBinder;
                wc5 wc5Var = (wc5) obj2;
                Cast cast2 = (Cast) obj;
                cast2.set_follow(cast2.is_follow() == 0 ? 1 : 0);
                p08.d(wc5Var, cast2.is_follow() == 1);
                if (cast2.is_follow() == 1) {
                    i3 = R.string.actor_action_follow_toast_success;
                }
                rea.g(i3);
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "/api/ms/hall/actor/follow", new PlayingDetailSameCastV2ViewHolder$clickFollow$1(cast2, p08Var, wc5Var, null), new PlayingDetailSameCastV2ViewHolder$clickFollow$2(cast2, p08Var, null));
                break;
            default:
                u08 u08Var = (u08) supperMultiViewBinder;
                uc5 uc5Var = (uc5) obj2;
                Cast cast3 = (Cast) obj;
                if (cast3.is_follow() == 0) {
                    cast3.set_follow(1);
                } else {
                    cast3.set_follow(0);
                }
                u08.a(uc5Var, cast3.is_follow() == 1);
                if (cast3.is_follow() == 1) {
                    i3 = R.string.actor_action_follow_toast_success;
                }
                rea.g(i3);
                Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "/api/ms/hall/actor/follow", new PlayingDetailSameCastViewHolder$clickFollow$1(cast3, u08Var, uc5Var, null), new PlayingDetailSameCastViewHolder$clickFollow$2(cast3, u08Var, null));
                break;
        }
        return Unit.a;
    }
}
