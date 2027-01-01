package defpackage;

import com.aliyun.player.IPlayer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bj implements IPlayer.OnAVNotSyncStatusListener {
    public final /* synthetic */ ej a;

    public bj(ej ejVar) {
        this.a = ejVar;
    }

    @Override // com.aliyun.player.IPlayer.OnAVNotSyncStatusListener
    public final void onAVNotSyncEnd() {
        ej ejVar = this.a;
        rv.C("PlayerCore", "onAVNotSyncLoadingEnd,loadReason=" + ejVar.r + ",speed=" + ejVar.e);
        ejVar.r = 2;
    }

    @Override // com.aliyun.player.IPlayer.OnAVNotSyncStatusListener
    public final void onAVNotSyncStart(int i2) {
        if (i2 == 0) {
            ej ejVar = this.a;
            float f = ejVar.e;
            int i3 = f > 1.0f ? 3 : 4;
            ejVar.r = i3;
            rv.C("PlayerCore", "onAVNotSyncLoadingBegin,loadReason=" + i3 + ",speed=" + f);
        }
    }
}
