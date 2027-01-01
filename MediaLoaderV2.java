package com.aliyun.loader;

import android.os.Handler;
import android.os.Looper;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.source.SourceBase;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidSts;
import com.aliyun.utils.f;
import com.cicada.player.utils.NativeUsed;
import defpackage.zg0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class MediaLoaderV2 {
    private static final String TAG;
    static Handler mMainHandler;
    private static MediaLoaderV2 sInstance;
    private final Map<String, OnPreloadListener> listenerMap = new ConcurrentHashMap();

    static {
        f.f();
        TAG = "MediaLoaderV2";
        sInstance = null;
        mMainHandler = new Handler(Looper.getMainLooper());
    }

    private MediaLoaderV2() {
    }

    public static MediaLoaderV2 getInstance() {
        if (sInstance == null) {
            synchronized (MediaLoaderV2.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new MediaLoaderV2();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    private static native String nAddTask(Object obj);

    private static native void nCancelTask(String str);

    private static native void nPauseTask(String str);

    private static native void nResumeTask(String str);

    @NativeUsed
    private static void onCanceled(final String str, final String str2) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoaderV2.3
            @Override // java.lang.Runnable
            public void run() {
                MediaLoaderV2 mediaLoaderV2 = MediaLoaderV2.getInstance();
                OnPreloadListener onPreloadListener = (OnPreloadListener) mediaLoaderV2.listenerMap.get(str);
                if (onPreloadListener != null) {
                    onPreloadListener.onCanceled(str, str2);
                }
                mediaLoaderV2.listenerMap.remove(str);
            }
        });
    }

    @NativeUsed
    private static void onCompleted(final String str, final String str2) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoaderV2.2
            @Override // java.lang.Runnable
            public void run() {
                MediaLoaderV2 mediaLoaderV2 = MediaLoaderV2.getInstance();
                OnPreloadListener onPreloadListener = (OnPreloadListener) mediaLoaderV2.listenerMap.get(str);
                if (onPreloadListener != null) {
                    onPreloadListener.onCompleted(str, str2);
                }
                mediaLoaderV2.listenerMap.remove(str);
                MediaLoaderV2.getInstance().cancelTask(str);
            }
        });
    }

    @NativeUsed
    private static void onError(final String str, final String str2, final int i2, final String str3) {
        final ErrorCode errorCode;
        ErrorCode errorCode2 = ErrorCode.ERROR_UNKNOWN;
        for (ErrorCode errorCode3 : ErrorCode.values()) {
            if (errorCode3.getValue() == i2) {
                errorCode = errorCode3;
                mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoaderV2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        OnPreloadListener onPreloadListener = (OnPreloadListener) MediaLoaderV2.getInstance().listenerMap.get(str);
                        if (onPreloadListener != null) {
                            ErrorInfo errorInfo = new ErrorInfo();
                            errorInfo.setCode(errorCode);
                            errorInfo.setMsg(str3);
                            onPreloadListener.onError(str, str2, errorInfo);
                        }
                        if (i2 != ErrorCode.MEDIALOADER_ERROR_ADDED.getValue()) {
                            MediaLoaderV2.getInstance().cancelTask(str);
                        }
                    }
                });
            }
        }
        errorCode = errorCode2;
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoaderV2.1
            @Override // java.lang.Runnable
            public void run() {
                OnPreloadListener onPreloadListener = (OnPreloadListener) MediaLoaderV2.getInstance().listenerMap.get(str);
                if (onPreloadListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(str3);
                    onPreloadListener.onError(str, str2, errorInfo);
                }
                if (i2 != ErrorCode.MEDIALOADER_ERROR_ADDED.getValue()) {
                    MediaLoaderV2.getInstance().cancelTask(str);
                }
            }
        });
    }

    @NativeUsed
    private static void onInfo(final int i2, final String str) {
        mMainHandler.post(new Runnable() { // from class: com.aliyun.loader.MediaLoaderV2.4
            @Override // java.lang.Runnable
            public void run() {
                InfoBean infoBean = new InfoBean();
                InfoCode infoCode = InfoCode.Unknown;
                for (InfoCode infoCode2 : InfoCode.values()) {
                    if (infoCode2.getValue() == i2) {
                        infoCode = infoCode2;
                        break;
                    }
                }
                infoBean.setCode(infoCode);
                try {
                    infoBean.setExtraValue(Long.parseLong(str));
                } catch (NumberFormatException unused) {
                    infoBean.setExtraMsg(str);
                }
                for (OnPreloadListener onPreloadListener : MediaLoaderV2.getInstance().listenerMap.values()) {
                    if (onPreloadListener != null) {
                        onPreloadListener.onInfo(infoBean);
                    }
                }
            }
        });
    }

    public String addTask(PreloadTask preloadTask, OnPreloadListener onPreloadListener) {
        if (!f.b()) {
            return null;
        }
        if (preloadTask != null) {
            SourceBase source = preloadTask.getSource();
            if ((source instanceof VidAuth) || (source instanceof VidSts)) {
                zg0.v("vid source is disabled in this build (ENABLE_VID_SOURCE=OFF)");
                return null;
            }
        }
        String strNAddTask = nAddTask(preloadTask);
        this.listenerMap.put(strNAddTask, onPreloadListener);
        return strNAddTask;
    }

    public void cancelTask(String str) {
        if (f.b()) {
            nCancelTask(str);
        }
    }

    public void pauseTask(String str) {
        if (f.b()) {
            nPauseTask(str);
        }
    }

    public void resumeTask(String str) {
        if (f.b()) {
            nResumeTask(str);
        }
    }

    public static void loadClass() {
    }
}
