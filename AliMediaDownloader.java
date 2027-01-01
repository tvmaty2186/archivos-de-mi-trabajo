package com.aliyun.downloader;

import com.aliyun.downloader.nativeclass.JniDownloader;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AliMediaDownloader {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ConvertURLCallback {
        String convertURL(String str, String str2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OnCompletionListener {
        void onCompletion();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OnErrorListener {
        void onError(ErrorInfo errorInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OnPreparedListener {
        void onPrepared(MediaInfo mediaInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OnProgressListener {
        void onDownloadingProgress(int i2);

        void onProcessingProgress(int i2);
    }

    public static int deleteFile(String str, String str2, String str3, int i2) {
        return JniDownloader.deleteFile(str, str2, str3, i2);
    }

    public static void setConvertURLCallback(ConvertURLCallback convertURLCallback) {
        JniDownloader.setConvertURLCallback(convertURLCallback);
    }

    public abstract void deleteFile();

    public abstract String getFilePath();

    public abstract void prepare(VidAuth vidAuth);

    public abstract void prepare(VidSts vidSts);

    public abstract void release();

    public abstract void selectItem(int i2);

    public abstract void setDownloaderConfig(DownloaderConfig downloaderConfig);

    public abstract void setOnCompletionListener(OnCompletionListener onCompletionListener);

    public abstract void setOnErrorListener(OnErrorListener onErrorListener);

    public abstract void setOnPreparedListener(OnPreparedListener onPreparedListener);

    public abstract void setOnProgressListener(OnProgressListener onProgressListener);

    public abstract void setSaveDir(String str);

    public abstract void start();

    public abstract void stop();

    public abstract void updateSource(VidAuth vidAuth);

    public abstract void updateSource(VidSts vidSts);
}
