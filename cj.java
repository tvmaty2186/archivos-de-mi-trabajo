package defpackage;

import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.TrackInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cj implements IPlayer.OnTrackChangedListener {
    @Override // com.aliyun.player.IPlayer.OnTrackChangedListener
    public final void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo) {
        rv.C("PlayerCore", (errorInfo != null ? errorInfo.getMsg() : null) + "  ");
    }

    @Override // com.aliyun.player.IPlayer.OnTrackChangedListener
    public final void onChangedSuccess(TrackInfo trackInfo) {
    }
}
