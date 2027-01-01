package defpackage;

import com.aliyun.player.IPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ri implements IPlayer.OnAVNotSyncStatusListener {
    public final /* synthetic */ wi a;

    public ri(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.player.IPlayer.OnAVNotSyncStatusListener
    public final void onAVNotSyncEnd() {
        wi wiVar = this.a;
        oq8 oq8Var = wiVar.m;
        rv.C("PlayerCore", "onAVNotSyncLoadingEnd,loadReason=" + oq8Var + ".mLoadReason,speed=" + oq8Var.b);
        cq4 cq4Var = wiVar.q;
        if (cq4Var != null) {
            cq4Var.y(wiVar.d);
        }
        oq8Var.p = Integer.MIN_VALUE;
    }

    @Override // com.aliyun.player.IPlayer.OnAVNotSyncStatusListener
    public final void onAVNotSyncStart(int i2) {
        if (i2 == 0) {
            wi wiVar = this.a;
            oq8 oq8Var = wiVar.m;
            float f = oq8Var.b;
            oq8Var.p = f > 1.0f ? 3 : 4;
            rv.C("PlayerCore", "onAVNotSyncLoadingBegin,loadReason=" + oq8Var + ".mLoadReason,speed=" + f);
            cq4 cq4Var = wiVar.q;
            if (cq4Var != null) {
                cq4Var.t(wiVar.d);
            }
        }
    }
}
