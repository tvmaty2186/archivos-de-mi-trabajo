package com.aliyun.player;

import android.content.Context;
import com.aliyun.player.nativeclass.JniSaasPlayer;
import com.aliyun.player.nativeclass.NativePlayerBase;
import com.aliyun.player.source.LiveSts;
import com.aliyun.player.source.StsInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidMps;
import com.aliyun.player.source.VidSts;
import com.aliyun.player.source.VodAsset;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
class ApsaraVideoPlayer extends UrlVideoPlayer implements AliPlayer {
    private NativePlayerBase.HasListenerCallback mInnerHasListenerCallbackSaas;
    private AliPlayer.OnVerifyTimeExpireCallback mInnerOnVerifyTimeExpireCallback;
    private AliPlayer.OnVidAuthExpiredListener mInnerOnVidAuthExpiredListener;
    private AliPlayer.OnVerifyTimeExpireCallback mOutOnVerifyCallback;
    private AliPlayer.OnVidAuthExpiredListener mOutOnVidAuthExpiredListener;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class InnerHasListenerCallbackSaas implements NativePlayerBase.HasListenerCallback {
        private final WeakReference<ApsaraVideoPlayer> avpBaseWR;

        public InnerHasListenerCallbackSaas(ApsaraVideoPlayer apsaraVideoPlayer) {
            this.avpBaseWR = new WeakReference<>(apsaraVideoPlayer);
        }

        @Override // com.aliyun.player.nativeclass.NativePlayerBase.HasListenerCallback
        public boolean hasListener(int i2) {
            ApsaraVideoPlayer apsaraVideoPlayer = this.avpBaseWR.get();
            if (apsaraVideoPlayer == null) {
                return false;
            }
            if (i2 != 0) {
                return i2 == 1 && apsaraVideoPlayer.mOutOnVidAuthExpiredListener != null;
            }
            return apsaraVideoPlayer.mOutOnURLSourceExpiredListener != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class InnerOnVerifyTimeExpireCallback implements AliPlayer.OnVerifyTimeExpireCallback {
        private WeakReference<ApsaraVideoPlayer> avpBaseWR;

        public InnerOnVerifyTimeExpireCallback(ApsaraVideoPlayer apsaraVideoPlayer) {
            this.avpBaseWR = new WeakReference<>(apsaraVideoPlayer);
        }

        @Override // com.aliyun.player.AliPlayer.OnVerifyTimeExpireCallback
        public AliPlayer.Status onVerifyAuth(VidAuth vidAuth) {
            ApsaraVideoPlayer apsaraVideoPlayer = this.avpBaseWR.get();
            return apsaraVideoPlayer != null ? apsaraVideoPlayer.onVerifyAuth(vidAuth) : AliPlayer.Status.Invalid;
        }

        @Override // com.aliyun.player.AliPlayer.OnVerifyTimeExpireCallback
        public AliPlayer.Status onVerifySts(StsInfo stsInfo) {
            ApsaraVideoPlayer apsaraVideoPlayer = this.avpBaseWR.get();
            return apsaraVideoPlayer != null ? apsaraVideoPlayer.onVerifySts(stsInfo) : AliPlayer.Status.Invalid;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class InnerOnVidAuthExpiredListener implements AliPlayer.OnVidAuthExpiredListener {
        private WeakReference<ApsaraVideoPlayer> avpBaseWR;

        public InnerOnVidAuthExpiredListener(ApsaraVideoPlayer apsaraVideoPlayer) {
            this.avpBaseWR = new WeakReference<>(apsaraVideoPlayer);
        }

        @Override // com.aliyun.player.AliPlayer.OnVidAuthExpiredListener
        public void onVidAuthExpired(VidAuth vidAuth, UrlPlayer.SourceRefreshCallback<VidAuth> sourceRefreshCallback) {
            ApsaraVideoPlayer apsaraVideoPlayer = this.avpBaseWR.get();
            if (apsaraVideoPlayer != null) {
                apsaraVideoPlayer.onVidAuthExpired(vidAuth, sourceRefreshCallback);
            }
        }
    }

    public ApsaraVideoPlayer(Context context, String str) {
        super(context, str);
        this.mOutOnVidAuthExpiredListener = null;
        this.mInnerOnVidAuthExpiredListener = new InnerOnVidAuthExpiredListener(this);
        this.mInnerHasListenerCallbackSaas = new InnerHasListenerCallbackSaas(this);
        this.mOutOnVerifyCallback = null;
        this.mInnerOnVerifyTimeExpireCallback = new InnerOnVerifyTimeExpireCallback(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AliPlayer.Status onVerifyAuth(VidAuth vidAuth) {
        AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback = this.mOutOnVerifyCallback;
        return onVerifyTimeExpireCallback != null ? onVerifyTimeExpireCallback.onVerifyAuth(vidAuth) : AliPlayer.Status.Invalid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AliPlayer.Status onVerifySts(StsInfo stsInfo) {
        AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback = this.mOutOnVerifyCallback;
        return onVerifyTimeExpireCallback != null ? onVerifyTimeExpireCallback.onVerifySts(stsInfo) : AliPlayer.Status.Invalid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVidAuthExpired(VidAuth vidAuth, UrlPlayer.SourceRefreshCallback<VidAuth> sourceRefreshCallback) {
        AliPlayer.OnVidAuthExpiredListener onVidAuthExpiredListener = this.mOutOnVidAuthExpiredListener;
        if (onVidAuthExpiredListener != null) {
            onVidAuthExpiredListener.onVidAuthExpired(vidAuth, new UrlPlayer.SourceRefreshCallback<VidAuth>() { // from class: com.aliyun.player.ApsaraVideoPlayer.1
                @Override // com.aliyun.player.UrlPlayer.SourceRefreshCallback
                public void onError(String str) {
                    ApsaraVideoPlayer.this.refreshVidAuthWithError(str);
                }

                @Override // com.aliyun.player.UrlPlayer.SourceRefreshCallback
                public void onSuccess(VidAuth vidAuth2) {
                    ApsaraVideoPlayer.this.refreshVidAuth(vidAuth2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVidAuth(VidAuth vidAuth) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).refreshVidAuth(vidAuth);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshVidAuthWithError(String str) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).refreshVidAuthWithError(str);
        }
    }

    @Override // com.aliyun.player.UrlVideoPlayer, com.aliyun.player.AVPBase
    public NativePlayerBase createAlivcMediaPlayer(Context context) {
        JniSaasPlayer jniSaasPlayer = new JniSaasPlayer(context);
        if (this.mInnerOnVerifyTimeExpireCallback == null) {
            this.mInnerOnVerifyTimeExpireCallback = new InnerOnVerifyTimeExpireCallback(this);
        }
        if (this.mInnerOnVidAuthExpiredListener == null) {
            this.mInnerOnVidAuthExpiredListener = new InnerOnVidAuthExpiredListener(this);
        }
        if (this.mInnerOnURLSourceExpiredListener == null) {
            this.mInnerOnURLSourceExpiredListener = new UrlVideoPlayer.InnerOnURLSourceExpiredListener(this);
        }
        if (this.mInnerHasListenerCallbackSaas == null) {
            this.mInnerHasListenerCallbackSaas = new InnerHasListenerCallbackSaas(this);
        }
        jniSaasPlayer.setOnURLSourceExpiredListener(this.mInnerOnURLSourceExpiredListener);
        jniSaasPlayer.setOnSourceExpiredListener(this.mInnerOnVidAuthExpiredListener);
        jniSaasPlayer.setOnVerifyTimeExpireCallback(this.mInnerOnVerifyTimeExpireCallback);
        jniSaasPlayer.setHasListenerCallbackSaas(this.mInnerHasListenerCallbackSaas);
        return jniSaasPlayer;
    }

    @Override // com.aliyun.player.AliPlayer
    public void invokeComponent(String str) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).invokeComponent(str);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void setDataSource(LiveSts liveSts) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(liveSts);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void setOnVerifyTimeExpireCallback(AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback) {
        this.mOutOnVerifyCallback = onVerifyTimeExpireCallback;
    }

    @Override // com.aliyun.player.AliPlayer
    public void setOnVidAuthExpiredListener(AliPlayer.OnVidAuthExpiredListener onVidAuthExpiredListener) {
        this.mOutOnVidAuthExpiredListener = onVidAuthExpiredListener;
    }

    @Override // com.aliyun.player.AliPlayer
    public void updateStsInfo(StsInfo stsInfo) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).updateStsInfo(stsInfo);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void updateVidAuth(VidAuth vidAuth) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).updateVidAuth(vidAuth);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void setDataSource(VidAuth vidAuth) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(vidAuth);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void setDataSource(VidMps vidMps) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(vidMps);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void setDataSource(VidSts vidSts) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(vidSts);
        }
    }

    @Override // com.aliyun.player.AliPlayer
    public void setDataSource(VodAsset vodAsset) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(vodAsset);
        }
    }
}
