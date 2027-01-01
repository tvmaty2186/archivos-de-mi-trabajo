package defpackage;

import com.newleaf.app.android.victor.hall.discover.floating.ComebackFloatingView;
import com.newleaf.app.android.victor.hall.discover.floating.RewardFloatingView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.FloatingBoxActionParams;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class je1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EarnRewardWebView b;

    public /* synthetic */ je1(EarnRewardWebView earnRewardWebView, int i2) {
        this.a = i2;
        this.b = earnRewardWebView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        EarnRewardWebView earnRewardWebView = this.b;
        switch (i2) {
            case 0:
                int i3 = ComebackFloatingView.E;
                String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "floatingBoxAction", new FloatingBoxActionParams("close", null, null, 6, null), 7, null));
                json.getClass();
                earnRewardWebView.a(json);
                Lazy lazy = s2b.a;
                try {
                    s2b.k().h(s2b.d() + 1, "comeback_checkpop_close_time_" + xxa.a.A());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                int i4 = RewardFloatingView.F;
                String json2 = qc4.a.toJson(new NativeProtocol(null, 0, null, "floatingBoxAction", new FloatingBoxActionParams("close", null, null, 6, null), 7, null));
                json2.getClass();
                earnRewardWebView.a(json2);
                break;
        }
        return Unit.a;
    }
}
