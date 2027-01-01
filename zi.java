package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.TrackInfo;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.report.entity.ReportCdnType;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zi implements IPlayer.OnPreparedListener, IPlayer.OnRenderingStartListener, IPlayer.OnInfoListener, IPlayer.OnErrorListener, IPlayer.OnTrackReadyListener, IPlayer.OnCompletionListener, IPlayer.OnStateChangedListener, IPlayer.OnSeekCompleteListener {
    public final /* synthetic */ ej a;

    public /* synthetic */ zi(ej ejVar) {
        this.a = ejVar;
    }

    @Override // com.aliyun.player.IPlayer.OnCompletionListener
    public void onCompletion() {
        ej ejVar = this.a;
        ij6.x("onCompletion=success,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            t4bVar.onCompletion();
        }
    }

    @Override // com.aliyun.player.IPlayer.OnErrorListener
    public void onError(ErrorInfo errorInfo) {
        ErrorCode code = errorInfo.getCode();
        int i2 = code == null ? -1 : aj.$EnumSwitchMapping$0[code.ordinal()];
        ej ejVar = this.a;
        switch (i2) {
            case 1:
            case 2:
            case 3:
                rea.g(R.string.network_exception_des);
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                fy7.f(ReportCdnType.FAIL, (String) ejVar.m.get(ejVar.k().getCurrentUid()), 0L, Integer.valueOf(errorInfo.getCode().getValue()));
                break;
        }
        ErrorCode code2 = errorInfo.getCode();
        String msg = errorInfo.getMsg();
        String str = ejVar.n;
        String str2 = ejVar.o;
        StringBuilder sb = new StringBuilder("AliListPlayer video error code = ");
        sb.append(code2);
        sb.append("   msg = ");
        sb.append(msg);
        sb.append(",u=");
        rv.C("PlayerCore", v10.j(sb, str, ",p=", str2, " *********"));
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            int value = errorInfo.getCode().getValue();
            String msg2 = errorInfo.getMsg();
            msg2.getClass();
            t4bVar.onError(value, msg2);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnInfoListener
    public void onInfo(InfoBean infoBean) {
        ej ejVar = this.a;
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            infoBean.getClass();
            t4bVar.g(infoBean);
        }
        if (infoBean.getCode() == InfoCode.CurrentPosition) {
            long extraValue = infoBean.getExtraValue();
            ejVar.f = extraValue;
            int i2 = ejVar.g;
            ejVar.g = i2 + 1;
            if ((i2 & 7) == 0) {
                rv.S("PlayerCore", "t=" + extraValue + ",u=" + ejVar.n);
                return;
            }
            return;
        }
        if (infoBean.getCode() == InfoCode.SwitchToSoftwareVideoDecoder) {
            rv.C("PlayerCore", "switchToSoftware");
            ejVar.s = false;
            return;
        }
        if (infoBean.getCode() == InfoCode.NetworkRetry) {
            yz0.q("networkRetry begin,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
            return;
        }
        if (infoBean.getCode() == InfoCode.LowMemory) {
            yz0.q("LowMemory,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
            return;
        }
        if (infoBean.getCode() == InfoCode.LocalCacheLoaded) {
            rv.S("PlayerCore", "cache start " + infoBean.getExtraValue());
            ejVar.u = infoBean.getExtraValue();
        }
    }

    @Override // com.aliyun.player.IPlayer.OnPreparedListener
    public void onPrepared() {
        rv.S("PlayerCore", "Prepared");
        ej ejVar = this.a;
        ejVar.k().currentTrack(TrackInfo.Type.TYPE_VIDEO);
        if (ejVar.v || ejVar.p) {
            ejVar.k().pause();
        } else {
            ejVar.k().start();
        }
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            t4bVar.onPrepared();
        }
    }

    @Override // com.aliyun.player.IPlayer.OnRenderingStartListener
    public void onRenderingStart() {
        ej ejVar = this.a;
        ij6.x("OnRenderingStart=success,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
        t4b t4bVar = ejVar.x;
        if (t4bVar != null) {
            t4bVar.f();
        }
        Context context = ejVar.a;
        x20.M(context, ((AppCompatActivity) context).getLifecycle());
    }

    @Override // com.aliyun.player.IPlayer.OnSeekCompleteListener
    public void onSeekComplete() {
        this.a.t = false;
        rv.S("PlayerCore", "onSeekTo=end");
    }

    @Override // com.aliyun.player.IPlayer.OnStateChangedListener
    public void onStateChanged(int i2) {
        ej ejVar = this.a;
        switch (i2) {
            case 1:
                ejVar.q = 1;
                t4b t4bVar = ejVar.x;
                if (t4bVar != null) {
                    t4bVar.j(1);
                }
                rv.S("PlayerCore", "mPlayState=initalized,u=" + ejVar.n + ",p=" + ejVar.o);
                ejVar.k = SystemClock.elapsedRealtime();
                break;
            case 2:
                ejVar.q = 2;
                ij6.x("mPlayState=prepared,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
                break;
            case 3:
                ejVar.q = 3;
                t4b t4bVar2 = ejVar.x;
                if (t4bVar2 != null) {
                    t4bVar2.j(3);
                }
                ij6.x("mPlayState=started,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
                if (ejVar.k > 0) {
                    fy7.f(ReportCdnType.FIRST_FRAME, (String) ejVar.m.get(ejVar.k().getCurrentUid()), SystemClock.elapsedRealtime() - ejVar.k, null);
                    ejVar.k = 0L;
                }
                break;
            case 4:
                ejVar.q = 4;
                t4b t4bVar3 = ejVar.x;
                if (t4bVar3 != null) {
                    t4bVar3.j(4);
                }
                ij6.x("mPlayState=paused,u=", ejVar.n, ", p=", ejVar.o, "PlayerCore");
                break;
            case 5:
                ejVar.q = 5;
                ij6.x("mPlayState=stopped,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
                break;
            case 6:
                ejVar.q = 6;
                ij6.x("mPlayState=completion,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
                break;
            case 7:
                ejVar.q = 7;
                t4b t4bVar4 = ejVar.x;
                if (t4bVar4 != null) {
                    t4bVar4.j(7);
                }
                ij6.x("mPlayState=error,u=", ejVar.n, ",p=", ejVar.o, "PlayerCore");
                break;
        }
    }

    @Override // com.aliyun.player.IPlayer.OnTrackReadyListener
    public void onTrackReady(MediaInfo mediaInfo) {
        List<TrackInfo> trackInfos;
        MediaInfo mediaInfo2 = this.a.k().getMediaInfo();
        if (mediaInfo2 == null || (trackInfos = mediaInfo2.getTrackInfos()) == null) {
            return;
        }
        for (TrackInfo trackInfo : trackInfos) {
        }
    }
}
