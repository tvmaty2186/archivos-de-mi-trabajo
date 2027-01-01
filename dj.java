package defpackage;

import android.os.SystemClock;
import com.aliyun.player.IPlayer;
import com.newleaf.app.android.victor.report.entity.ReportCdnType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dj implements IPlayer.OnLoadingStatusListener {
    public final /* synthetic */ ej a;

    public dj(ej ejVar) {
        this.a = ejVar;
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingBegin() {
        ej ejVar = this.a;
        int i2 = ejVar.t ? 1 : 2;
        ejVar.r = i2;
        js1.q(i2, "onLoadingBegin=begin,mLoadReason=", "PlayerCore");
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            t4bVar.onLoadingBegin();
        }
        ejVar.l = SystemClock.elapsedRealtime();
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingEnd() {
        ej ejVar = this.a;
        rv.S("PlayerCore", "onLoadingEnd=end mIsPause=" + ejVar.v + ",mLoadReason=" + ejVar.r);
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            t4bVar.onLoadingEnd();
        }
        if (ejVar.l > 0) {
            fy7.f(ReportCdnType.CATON, (String) ejVar.m.get(ejVar.k().getCurrentUid()), SystemClock.elapsedRealtime() - ejVar.l, null);
            ejVar.l = 0L;
        }
    }

    @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
    public final void onLoadingProgress(int i2, float f) {
    }
}
