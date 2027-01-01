package com.aliyun.player;

import android.content.Context;
import com.aliyun.player.nativeclass.JniSaasPlayer;
import com.aliyun.player.nativeclass.JniUrlPlayer;
import com.aliyun.player.nativeclass.NativePlayerBase;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.source.BitStreamSource;
import com.aliyun.player.source.UrlSource;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class UrlVideoPlayer extends AVPBase implements UrlPlayer {
    protected UrlPlayer.OnURLSourceExpiredListener mInnerOnURLSourceExpiredListener;
    protected UrlPlayer.OnURLSourceExpiredListener mOutOnURLSourceExpiredListener;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class InnerOnURLSourceExpiredListener implements UrlPlayer.OnURLSourceExpiredListener {
        private WeakReference<UrlVideoPlayer> urlPlayerWR;

        public InnerOnURLSourceExpiredListener(UrlVideoPlayer urlVideoPlayer) {
            this.urlPlayerWR = new WeakReference<>(urlVideoPlayer);
        }

        @Override // com.aliyun.player.UrlPlayer.OnURLSourceExpiredListener
        public void onUrlSourceExpired(UrlSource urlSource, UrlPlayer.SourceRefreshCallback<UrlSource> sourceRefreshCallback) {
            UrlVideoPlayer urlVideoPlayer = this.urlPlayerWR.get();
            if (urlVideoPlayer != null) {
                urlVideoPlayer.onUrlSourceExpired(urlSource, sourceRefreshCallback);
            }
        }
    }

    public UrlVideoPlayer(Context context, String str) {
        super(context, str);
        this.mOutOnURLSourceExpiredListener = null;
        this.mInnerOnURLSourceExpiredListener = new InnerOnURLSourceExpiredListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUrlSourceExpired(UrlSource urlSource, UrlPlayer.SourceRefreshCallback<UrlSource> sourceRefreshCallback) {
        UrlPlayer.OnURLSourceExpiredListener onURLSourceExpiredListener = this.mOutOnURLSourceExpiredListener;
        if (onURLSourceExpiredListener != null) {
            onURLSourceExpiredListener.onUrlSourceExpired(urlSource, new UrlPlayer.SourceRefreshCallback<UrlSource>() { // from class: com.aliyun.player.UrlVideoPlayer.1
                @Override // com.aliyun.player.UrlPlayer.SourceRefreshCallback
                public void onError(String str) {
                    UrlVideoPlayer.this.refreshUrlSourceWithError(str);
                }

                @Override // com.aliyun.player.UrlPlayer.SourceRefreshCallback
                public void onSuccess(UrlSource urlSource2) {
                    UrlVideoPlayer.this.refreshUrlSource(urlSource2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshUrlSource(UrlSource urlSource) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniUrlPlayer) {
            ((JniUrlPlayer) corePlayer).refreshUrlSource(urlSource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshUrlSourceWithError(String str) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniUrlPlayer) {
            ((JniUrlPlayer) corePlayer).refreshUrlSourceWithError(str);
        }
    }

    @Override // com.aliyun.player.AVPBase
    public NativePlayerBase createAlivcMediaPlayer(Context context) {
        JniUrlPlayer jniUrlPlayer = new JniUrlPlayer(context);
        if (this.mInnerOnURLSourceExpiredListener == null) {
            this.mInnerOnURLSourceExpiredListener = new InnerOnURLSourceExpiredListener(this);
        }
        jniUrlPlayer.setOnURLSourceExpiredListener(this.mInnerOnURLSourceExpiredListener);
        return jniUrlPlayer;
    }

    @Override // com.aliyun.player.UrlPlayer
    public void enableDowngrade(UrlSource urlSource, PlayerConfig playerConfig) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniUrlPlayer) {
            ((JniUrlPlayer) corePlayer).enableDowngrade(urlSource, playerConfig);
        }
    }

    @Override // com.aliyun.player.UrlPlayer
    public void setDataSource(BitStreamSource bitStreamSource) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(bitStreamSource);
        }
    }

    @Override // com.aliyun.player.UrlPlayer
    public void setOnURLSourceExpiredListener(UrlPlayer.OnURLSourceExpiredListener onURLSourceExpiredListener) {
        this.mOutOnURLSourceExpiredListener = onURLSourceExpiredListener;
    }

    @Override // com.aliyun.player.UrlPlayer
    public void setDataSource(UrlSource urlSource) {
        NativePlayerBase corePlayer = getCorePlayer();
        if (corePlayer instanceof JniSaasPlayer) {
            ((JniSaasPlayer) corePlayer).setDataSource(urlSource);
        }
    }
}
