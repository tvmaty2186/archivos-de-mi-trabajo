package defpackage;

import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qi implements IPlayer.OnLoadingStatusListener {
    public final /* synthetic */ wi a;

    public qi(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingBegin() {
        AliPlayer aliPlayer;
        wi wiVar = this.a;
        oq8 oq8Var = wiVar.m;
        int i2 = wiVar.w ? 1 : 2;
        oq8Var.p = i2;
        js1.q(i2, "onLoadingBegin=begin,reason=", "PlayerCore");
        cq4 cq4Var = wiVar.q;
        if (cq4Var != null) {
            String str = wiVar.d;
            int i3 = oq8Var.p;
            long playedDuration = 0;
            if (wiVar.D && (aliPlayer = wiVar.G) != null) {
                playedDuration = aliPlayer.getPlayedDuration();
            }
            cq4Var.F(i3, playedDuration, str);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingEnd() {
        wi wiVar = this.a;
        oq8 oq8Var = wiVar.m;
        js1.q(oq8Var.p, "onLoadingEnd=end,reason=", "PlayerCore");
        cq4 cq4Var = wiVar.q;
        if (cq4Var != null) {
            cq4Var.C(oq8Var.p, wiVar.d);
        }
        oq8Var.p = Integer.MIN_VALUE;
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingProgress(int i2, float f) {
    }
}
