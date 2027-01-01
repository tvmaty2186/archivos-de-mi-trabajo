package defpackage;

import android.os.Build;
import android.os.SystemClock;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.MediaInfo;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.util.g;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class li implements IPlayer.OnPreparedListener, IPlayer.OnRenderingStartListener, IPlayer.OnInfoListener, IPlayer.OnErrorListener, IPlayer.OnCompletionListener, IPlayer.OnStateChangedListener, IPlayer.OnSeekCompleteListener, IPlayer.OnVideoSizeChangedListener, IPlayer.OnTrackReadyListener {
    public final /* synthetic */ wi a;

    public /* synthetic */ li(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.player.IPlayer.OnCompletionListener
    public void onCompletion() {
        wi wiVar = this.a;
        dv9.v("onCompletion=success,u=", wiVar.e, "PlayerCore");
        cq4 cq4Var = wiVar.q;
        if (cq4Var != null) {
            cq4Var.u(wiVar.d);
        }
    }

    @Override // com.aliyun.player.IPlayer.OnErrorListener
    public void onError(ErrorInfo errorInfo) {
        int i2;
        wi wiVar = this.a;
        wiVar.n();
        ErrorCode code = errorInfo.getCode();
        int i3 = code == null ? -1 : ni.$EnumSwitchMapping$0[code.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            rea.g(R.string.network_exception_des);
        }
        rv.C("PlayerCore", "AliListPlayer video error code = " + errorInfo.getCode() + ",msg=" + errorInfo.getMsg() + ",u=" + wiVar.e);
        cq4 cq4Var = wiVar.q;
        if (cq4Var != null) {
            int value = errorInfo.getCode().getValue();
            String msg = errorInfo.getMsg();
            msg.getClass();
            cq4Var.H(value, msg, wiVar.d, wiVar.m);
        }
        if ((errorInfo.getCode().getValue() == 805306367 && Intrinsics.b(errorInfo.getMsg(), "Out of memory")) || errorInfo.getCode().getValue() == 537067522) {
            Object obj = ox7.a;
            String strD = ox7.d(Build.MODEL);
            if (strD.length() == 0) {
                return;
            }
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            int iIntValue = g58Var.b(0, "player_oom_count_").intValue() + 1;
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.h(iIntValue, "player_oom_count_");
            Object obj2 = ox7.a;
            synchronized (obj2) {
                i2 = ox7.b + 1;
                ox7.b = i2;
            }
            if (ox7.f) {
                StringBuilder sbL = v10.l(iIntValue, "recordPlayerOOMAndMaybeBlacklist model=", strD, ", localOOMCount=", ", processCount=");
                sbL.append(i2);
                sbL.append(", static BlackDevice");
                rv.C("PlayerDeviceBlacklist", sbL.toString());
                return;
            }
            synchronized (obj2) {
                try {
                    if (i2 > 1) {
                        long jCurrentTimeMillis = System.currentTimeMillis() + (r32.z().booleanValue() ? 259200000L : 172800000L);
                        if (ox7.g) {
                            g58 g58Var3 = g.b;
                            if (g58Var3 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var3.g("player_dynamic_oom_degrade", true);
                            g58 g58Var4 = g.b;
                            if (g58Var4 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var4.i(jCurrentTimeMillis, "player_dynamic_oom_degrade_expire_at");
                            rv.C("PlayerDeviceBlacklist", "recordPlayerOOMAndMaybeBlacklist model=" + strD + ", localOOMCount=" + iIntValue + ", processCount=" + i2 + ", alreadyDynamicOOMDegrade, renewExpireAt=" + jCurrentTimeMillis);
                        } else {
                            g58 g58Var5 = g.b;
                            if (g58Var5 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var5.g("player_dynamic_oom_degrade", true);
                            g58 g58Var6 = g.b;
                            if (g58Var6 == null) {
                                Intrinsics.h("preferences");
                                throw null;
                            }
                            g58Var6.i(jCurrentTimeMillis, "player_dynamic_oom_degrade_expire_at");
                            ox7.g = true;
                            ox7.c = true;
                            rv.C("PlayerDeviceBlacklist", "recordPlayerOOMAndMaybeBlacklist model=" + strD + ", localOOMCount=" + iIntValue + ", processCount=" + i2 + ", enableDynamicOOMDegrade, expireAt=" + jCurrentTimeMillis);
                        }
                    } else {
                        rv.C("PlayerDeviceBlacklist", "recordPlayerOOMAndMaybeBlacklist model=" + strD + ", localOOMCount=" + iIntValue + ", processCount=" + i2);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.aliyun.player.IPlayer.OnInfoListener
    public void onInfo(InfoBean infoBean) {
        wi wiVar = this.a;
        cq4 cq4Var = wiVar.q;
        oq8 oq8Var = wiVar.m;
        if (cq4Var != null) {
            infoBean.getClass();
            cq4Var.N(infoBean, wiVar.d);
        }
        if (infoBean.getCode() == InfoCode.CurrentPosition) {
            long extraValue = infoBean.getExtraValue();
            wiVar.j = extraValue;
            int i2 = wiVar.k + 1;
            wiVar.k = i2;
            if (i2 == 16) {
                wiVar.k = 0;
                long j = wiVar.l - extraValue;
                String str = wiVar.e;
                StringBuilder sbR = ij6.r(extraValue, "p=", " b=");
                sbR.append(j);
                sbR.append(" u=");
                sbR.append(str);
                rv.S("PlayerCore", sbR.toString());
                wiVar.N.clear();
                return;
            }
            return;
        }
        if (infoBean.getCode() == InfoCode.SwitchToSoftwareVideoDecoder) {
            rv.C("PlayerCore", "switchToSoftware");
            oq8Var.n = false;
            return;
        }
        if (infoBean.getCode() == InfoCode.NetworkRetry) {
            jl5.t("networkRetry begin,u=", wiVar.e, "PlayerCore");
            return;
        }
        if (infoBean.getCode() == InfoCode.LocalCacheLoaded) {
            rv.S("PlayerCore", "LocalCacheLoaded,u=" + infoBean.getExtraValue() + " u=" + wiVar.e);
            oq8Var.o = infoBean.getExtraValue();
            return;
        }
        if (infoBean.getCode() != InfoCode.LowMemory) {
            if (infoBean.getCode() == InfoCode.BufferedPosition) {
                wiVar.l = infoBean.getExtraValue();
                return;
            }
            return;
        }
        rv.C("PlayerCore", "LowMemory,u=" + infoBean.getExtraValue() + ",u=" + wiVar.e);
        js5.f = true;
    }

    @Override // com.aliyun.player.IPlayer.OnPreparedListener
    public void onPrepared() {
        wi wiVar = this.a;
        rv.S("PlayerCore", "Prepared u=" + wiVar.e);
        wiVar.j();
    }

    @Override // com.aliyun.player.IPlayer.OnRenderingStartListener
    public void onRenderingStart() {
        wi wiVar = this.a;
        dv9.v("OnRenderingStart=success,u=", wiVar.e, "PlayerCore");
        zp4 zp4Var = wiVar.r;
        if (zp4Var != null) {
            zp4Var.onRenderingStart();
        }
        cq4 cq4Var = wiVar.q;
        if (cq4Var != null) {
            cq4Var.L(wiVar.d);
        }
        wiVar.y = true;
        wiVar.n();
        wiVar.i();
    }

    @Override // com.aliyun.player.IPlayer.OnSeekCompleteListener
    public void onSeekComplete() {
        this.a.w = false;
        rv.S("PlayerCore", "onSeekTo=end");
    }

    @Override // com.aliyun.player.IPlayer.OnStateChangedListener
    public void onStateChanged(int i2) {
        wi wiVar = this.a;
        switch (i2) {
            case 1:
                wiVar.p = 2;
                cq4 cq4Var = wiVar.q;
                if (cq4Var != null) {
                    cq4Var.s(2, wiVar.d);
                }
                rv.S("PlayerCore", "mPlayState=initialized,u=" + wiVar.e + "," + wiVar.hashCode());
                SystemClock.elapsedRealtime();
                break;
            case 2:
                wiVar.j();
                wiVar.p = 3;
                rv.S("PlayerCore", "mPlayState=prepared,u=" + wiVar.e + "," + wiVar.hashCode());
                cq4 cq4Var2 = wiVar.q;
                if (cq4Var2 != null) {
                    cq4Var2.s(3, wiVar.d);
                }
                break;
            case 3:
                wiVar.x = true;
                wiVar.i();
                wiVar.p = 5;
                cq4 cq4Var3 = wiVar.q;
                if (cq4Var3 != null) {
                    cq4Var3.s(5, wiVar.d);
                }
                dv9.v("mPlayState=started,u=", wiVar.e, "PlayerCore");
                break;
            case 4:
                wiVar.p = 7;
                cq4 cq4Var4 = wiVar.q;
                if (cq4Var4 != null) {
                    cq4Var4.s(7, wiVar.d);
                }
                dv9.v("mPlayState=paused,u=", wiVar.e, "PlayerCore");
                break;
            case 5:
                wiVar.p = 10;
                dv9.v("mPlayState=stopped,u=", wiVar.e, "PlayerCore");
                cq4 cq4Var5 = wiVar.q;
                if (cq4Var5 != null) {
                    cq4Var5.s(10, wiVar.d);
                }
                break;
            case 6:
                wiVar.p = 8;
                dv9.v("mPlayState=completion,u=", wiVar.e, "PlayerCore");
                cq4 cq4Var6 = wiVar.q;
                if (cq4Var6 != null) {
                    cq4Var6.s(8, wiVar.d);
                }
                break;
            case 7:
                wiVar.p = 11;
                cq4 cq4Var7 = wiVar.q;
                if (cq4Var7 != null) {
                    cq4Var7.s(11, wiVar.d);
                }
                dv9.v("mPlayState=error,u=", wiVar.e, "PlayerCore");
                break;
        }
    }

    @Override // com.aliyun.player.IPlayer.OnTrackReadyListener
    public void onTrackReady(MediaInfo mediaInfo) {
        dv9.v("onTrackReady ", this.a.e, "PlayerCore");
    }

    @Override // com.aliyun.player.IPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(int i2, int i3) {
        wi wiVar = this.a;
        oq8 oq8Var = wiVar.m;
        oq8Var.c = i2;
        oq8Var.d = i3;
        bq4 bq4Var = wiVar.t;
        if (bq4Var != null) {
            bq4Var.onVideoSizeChanged(i2, i3);
        }
    }
}
