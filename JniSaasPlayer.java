package com.aliyun.player.nativeclass;

import android.content.Context;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.source.LiveSts;
import com.aliyun.player.source.StsInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidMps;
import com.aliyun.player.source.VidSts;
import com.aliyun.player.source.VodAsset;
import com.aliyun.utils.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class JniSaasPlayer extends JniUrlPlayer {
    private static final String TAG = "JniSaasPlayer";
    private NativePlayerBase.HasListenerCallback mHasListenerCallbackSaas;
    private AliPlayer.OnVerifyTimeExpireCallback mOnVerifyTimeExpireCallback;
    private AliPlayer.OnVidAuthExpiredListener mOnVidAuthExpiredListener;

    static {
        f.f();
    }

    public JniSaasPlayer(Context context) {
        super(context);
        this.mOnVerifyTimeExpireCallback = null;
        this.mOnVidAuthExpiredListener = null;
        this.mHasListenerCallbackSaas = null;
    }

    private static void checkVidSourceEnabled() {
        throw new UnsupportedOperationException("vid source is disabled in this build (ENABLE_VID_SOURCE=OFF)");
    }

    private native void nSetDataSource(LiveSts liveSts);

    private native void nSetDataSource(VidAuth vidAuth);

    private native void nSetDataSource(VidMps vidMps);

    private native void nSetDataSource(VidSts vidSts);

    private native void nSetDataSource(VodAsset vodAsset);

    private native void nUpdateStsInfo(StsInfo stsInfo);

    private native void nUpdateVidAuth(VidAuth vidAuth);

    public boolean hasListenerSaas(int i2) {
        NativePlayerBase.HasListenerCallback hasListenerCallback = this.mHasListenerCallbackSaas;
        if (hasListenerCallback != null) {
            return hasListenerCallback.hasListener(i2);
        }
        return false;
    }

    public native void nRefreshVidAuth(VidAuth vidAuth);

    public native void nRefreshVidAuthWithError(String str);

    public int onVerifyAuthCallback(Object obj) {
        VidAuth vidAuth = (VidAuth) obj;
        AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback = this.mOnVerifyTimeExpireCallback;
        return (onVerifyTimeExpireCallback != null ? onVerifyTimeExpireCallback.onVerifyAuth(vidAuth) : AliPlayer.Status.Invalid).ordinal();
    }

    public int onVerifyStsCallback(Object obj) {
        StsInfo stsInfo = (StsInfo) obj;
        AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback = this.mOnVerifyTimeExpireCallback;
        return (onVerifyTimeExpireCallback != null ? onVerifyTimeExpireCallback.onVerifySts(stsInfo) : AliPlayer.Status.Invalid).ordinal();
    }

    public void onVidAuthExpired(final VidAuth vidAuth) {
        NativePlayerBase.MainHandler mainHandler = this.mCurrentThreadHandler;
        if (mainHandler != null) {
            mainHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.JniSaasPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    if (JniSaasPlayer.this.mOnVidAuthExpiredListener != null) {
                        JniSaasPlayer.this.mOnVidAuthExpiredListener.onVidAuthExpired(vidAuth, null);
                    }
                }
            });
        }
    }

    public void refreshVidAuth(final VidAuth vidAuth) {
        checkVidSourceEnabled();
        if (vidAuth != null) {
            this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.JniSaasPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    JniSaasPlayer.this.nRefreshVidAuth(vidAuth);
                }
            });
        }
    }

    public void refreshVidAuthWithError(final String str) {
        checkVidSourceEnabled();
        if (str != null) {
            this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.JniSaasPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    JniSaasPlayer.this.nRefreshVidAuthWithError(str);
                }
            });
        }
    }

    public void setDataSource(LiveSts liveSts) {
        checkVidSourceEnabled();
        if (f.b()) {
            nSetDataSource(liveSts);
        }
    }

    public void setHasListenerCallbackSaas(NativePlayerBase.HasListenerCallback hasListenerCallback) {
        this.mHasListenerCallbackSaas = hasListenerCallback;
    }

    public void setOnSourceExpiredListener(AliPlayer.OnVidAuthExpiredListener onVidAuthExpiredListener) {
        this.mOnVidAuthExpiredListener = onVidAuthExpiredListener;
    }

    public void setOnVerifyTimeExpireCallback(AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback) {
        this.mOnVerifyTimeExpireCallback = onVerifyTimeExpireCallback;
    }

    public void updateStsInfo(StsInfo stsInfo) {
        checkVidSourceEnabled();
        if (f.b()) {
            nUpdateStsInfo(stsInfo);
        }
    }

    public void updateVidAuth(VidAuth vidAuth) {
        checkVidSourceEnabled();
        if (f.b()) {
            nUpdateVidAuth(vidAuth);
        }
    }

    public void setDataSource(VidAuth vidAuth) {
        checkVidSourceEnabled();
        if (f.b()) {
            nSetDataSource(vidAuth);
        }
    }

    public void setDataSource(VidMps vidMps) {
        checkVidSourceEnabled();
        if (f.b()) {
            nSetDataSource(vidMps);
        }
    }

    public void setDataSource(VidSts vidSts) {
        checkVidSourceEnabled();
        if (f.b()) {
            nSetDataSource(vidSts);
        }
    }

    public void setDataSource(VodAsset vodAsset) {
        checkVidSourceEnabled();
        if (f.b()) {
            nSetDataSource(vodAsset);
        }
    }

    public static void loadClass() {
    }
}
