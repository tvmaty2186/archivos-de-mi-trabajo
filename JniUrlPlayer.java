package com.aliyun.player.nativeclass;

import android.content.Context;
import com.aliyun.player.UrlPlayer;
import com.aliyun.player.source.BitStreamSource;
import com.aliyun.player.source.UrlSource;
import com.aliyun.utils.f;
import com.cicada.player.utils.NativeUsed;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class JniUrlPlayer extends NativePlayerBase {
    private static final String TAG = "JniUrlPlayer";
    private UrlPlayer.OnURLSourceExpiredListener mOnURLSourceExpiredListener;
    private BitStreamSource.ReadCallback mReadCallback;
    private BitStreamSource.SeekCallback mSeekCallback;

    static {
        f.f();
    }

    public JniUrlPlayer(Context context) {
        super(context);
        this.mReadCallback = null;
        this.mSeekCallback = null;
        this.mOnURLSourceExpiredListener = null;
    }

    @NativeUsed
    private int nRead(byte[] bArr) {
        BitStreamSource.ReadCallback readCallback = this.mReadCallback;
        if (readCallback != null) {
            return readCallback.read(bArr);
        }
        return -22;
    }

    @NativeUsed
    private long nSeek(long j, int i2) {
        BitStreamSource.SeekCallback seekCallback = this.mSeekCallback;
        if (seekCallback != null) {
            return seekCallback.seek(j, i2);
        }
        return -22L;
    }

    public void enableDowngrade(UrlSource urlSource, PlayerConfig playerConfig) {
        if (f.b()) {
            nEnableDowngrade(urlSource, playerConfig);
        }
    }

    public native void nEnableDowngrade(UrlSource urlSource, PlayerConfig playerConfig);

    public native void nRefreshUrlSource(UrlSource urlSource);

    public native void nRefreshUrlSourceWithError(String str);

    public native void nSetDataSource(BitStreamSource bitStreamSource);

    public native void nSetDataSource(UrlSource urlSource);

    public void onUrlSourceExpired(final UrlSource urlSource) {
        NativePlayerBase.MainHandler mainHandler = this.mCurrentThreadHandler;
        if (mainHandler != null) {
            mainHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.JniUrlPlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    if (JniUrlPlayer.this.mOnURLSourceExpiredListener != null) {
                        JniUrlPlayer.this.mOnURLSourceExpiredListener.onUrlSourceExpired(urlSource, null);
                    }
                }
            });
        }
    }

    public void refreshUrlSource(final UrlSource urlSource) {
        if (urlSource != null) {
            this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.JniUrlPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    JniUrlPlayer.this.nRefreshUrlSource(urlSource);
                }
            });
        }
    }

    public void refreshUrlSourceWithError(final String str) {
        if (str != null) {
            this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.JniUrlPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    JniUrlPlayer.this.nRefreshUrlSourceWithError(str);
                }
            });
        }
    }

    public void setDataSource(BitStreamSource bitStreamSource) {
        if (f.b()) {
            this.mReadCallback = bitStreamSource.getReadCallback();
            this.mSeekCallback = bitStreamSource.getSeekCallback();
            nSetDataSource(bitStreamSource);
        }
    }

    public void setOnURLSourceExpiredListener(UrlPlayer.OnURLSourceExpiredListener onURLSourceExpiredListener) {
        this.mOnURLSourceExpiredListener = onURLSourceExpiredListener;
    }

    public void setDataSource(UrlSource urlSource) {
        if (f.b()) {
            nSetDataSource(urlSource);
        }
    }

    public static void loadClass() {
    }
}
