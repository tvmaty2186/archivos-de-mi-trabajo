package com.aliyun.thumbnail;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.aliyun.utils.a;
import com.aliyun.utils.f;
import com.aliyun.utils.g;
import com.cicada.player.utils.Logger;
import com.tiktok.util.UrlConst;
import defpackage.y02;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class ThumbnailHelper {
    private static final int CONNECTION_TIMEOUT = 5000;
    private static final int MSG_KEY_BITMAP_FAIL = 2;
    private static final int MSG_KEY_BITMAP_SUCCESS = 3;
    private static final int MSG_KEY_PREPARE_FAIL = 0;
    private static final int MSG_KEY_PREPARE_SUCCESS = 1;
    private static final String TAG = "ThumbnailHelper";
    private BitmapFactory.Options mBitmapOptions;
    private BitmapRegionDecoder mBitmapRegionDecoder;
    private Rect mRect;
    private ThumbnailInfo[] mThumbnailInfoArray;
    private String mUrl;
    private final Object lock = new Object();
    private String mLastPath = "";
    private Map<String, byte[]> mUrlDataMap = new HashMap();
    private Map<String, Boolean> mUrlisRequestingMap = new HashMap();
    private Map<String, ArrayList<OnImgDataResultListener>> mPendingRequestMap = new HashMap();
    private volatile boolean hasPrepared = false;
    private OnPrepareListener mOnPrepareListener = null;
    private OnThumbnailGetListener mOnThumbnailGetListener = null;
    private ResultHandler mResultHandler = new ResultHandler(this);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public interface OnImgDataResultListener {
        void onFail(String str);

        void onSuccess(byte[] bArr);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    public interface OnPrepareListener {
        void onPrepareFail();

        void onPrepareSuccess();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    public interface OnThumbnailGetListener {
        void onThumbnailGetFail(long j, String str);

        void onThumbnailGetSuccess(long j, ThumbnailBitmapInfo thumbnailBitmapInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static class ResultHandler extends Handler {
        private WeakReference<ThumbnailHelper> thumbnailHelperWeakReference;

        public ResultHandler(ThumbnailHelper thumbnailHelper) {
            super(Looper.getMainLooper());
            this.thumbnailHelperWeakReference = new WeakReference<>(thumbnailHelper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ThumbnailHelper thumbnailHelper = this.thumbnailHelperWeakReference.get();
            if (thumbnailHelper != null) {
                thumbnailHelper.handleMessage(message);
            }
            super.handleMessage(message);
        }
    }

    static {
        f.f();
    }

    public ThumbnailHelper(String str) {
        this.mUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getBitmap(ThumbnailInfo thumbnailInfo, byte[] bArr) {
        try {
            if (thumbnailInfo.mWidth != 0 && thumbnailInfo.mHeight != 0) {
                if (this.mBitmapRegionDecoder == null || !this.mLastPath.equals(thumbnailInfo.mPath)) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    this.mLastPath = thumbnailInfo.mPath;
                    this.mBitmapRegionDecoder = BitmapRegionDecoder.newInstance((InputStream) byteArrayInputStream, true);
                }
                if (this.mBitmapOptions == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    this.mBitmapOptions = options;
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                }
                if (this.mRect == null) {
                    this.mRect = new Rect();
                }
                Rect rect = this.mRect;
                int i2 = thumbnailInfo.mLeft;
                rect.left = i2;
                int i3 = thumbnailInfo.mTop;
                rect.top = i3;
                rect.right = i2 + thumbnailInfo.mWidth;
                rect.bottom = i3 + thumbnailInfo.mHeight;
                return this.mBitmapRegionDecoder.decodeRegion(rect, this.mBitmapOptions);
            }
            if (this.mBitmapOptions == null) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                this.mBitmapOptions = options2;
                options2.inPreferredConfig = Bitmap.Config.RGB_565;
            }
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, this.mBitmapOptions);
        } catch (IOException e) {
            e.printStackTrace();
            Logger.d(TAG, "获取缩略图异常。。" + e.getMessage());
            return null;
        }
    }

    private URLConnection getHttpUrlConnection(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            try {
                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                    return null;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                return uRLConnectionOpenConnection;
            } catch (Exception unused) {
                return uRLConnectionOpenConnection;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    private URLConnection getHttpsUrlConnection(String str) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            try {
                if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
                    return null;
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setConnectTimeout(5000);
                httpsURLConnection.setReadTimeout(5000);
                return uRLConnectionOpenConnection;
            } catch (Exception unused) {
                return uRLConnectionOpenConnection;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    private ThumbnailInfo getInfoByPosition(long j) {
        String str = TAG;
        Logger.d(str, "getInfoByPosition position = " + j);
        ThumbnailInfo[] thumbnailInfoArr = this.mThumbnailInfoArray;
        ThumbnailInfo thumbnailInfo = null;
        if (thumbnailInfoArr == null) {
            Logger.e(str, "mThumbnailInfoArray == null");
            return null;
        }
        int length = thumbnailInfoArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            ThumbnailInfo thumbnailInfo2 = this.mThumbnailInfoArray[i2];
            if (thumbnailInfo2.mStart <= j && thumbnailInfo2.mUntil >= j) {
                thumbnailInfo = thumbnailInfo2;
                break;
            }
        }
        Logger.d(TAG, "mThumbnailInfoArray targetInfo = " + thumbnailInfo);
        return thumbnailInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getResponseCode(URLConnection uRLConnection) throws IOException {
        HttpURLConnection httpURLConnection;
        if (uRLConnection instanceof HttpsURLConnection) {
            httpURLConnection = (HttpsURLConnection) uRLConnection;
        } else {
            if (!(uRLConnection instanceof HttpURLConnection)) {
                return 0;
            }
            httpURLConnection = (HttpURLConnection) uRLConnection;
        }
        return httpURLConnection.getResponseCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native Object[] getThumbnailInfos(String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public URLConnection getUrlConnection(String str) {
        if (str.startsWith(UrlConst.HTTPS)) {
            return getHttpsUrlConnection(str);
        }
        if (str.startsWith("http://")) {
            return getHttpUrlConnection(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            OnPrepareListener onPrepareListener = this.mOnPrepareListener;
            if (onPrepareListener != null) {
                onPrepareListener.onPrepareSuccess();
                return;
            }
            return;
        }
        if (i2 == 0) {
            OnPrepareListener onPrepareListener2 = this.mOnPrepareListener;
            if (onPrepareListener2 != null) {
                onPrepareListener2.onPrepareFail();
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (this.mOnThumbnailGetListener != null) {
                this.mOnThumbnailGetListener.onThumbnailGetFail(message.getData().getLong("pos"), (String) message.obj);
            }
        } else {
            if (i2 != 3 || this.mOnThumbnailGetListener == null) {
                return;
            }
            long j = message.getData().getLong("pos");
            long j2 = message.getData().getLong("start");
            long j3 = message.getData().getLong("until");
            Bitmap bitmap = (Bitmap) message.obj;
            ThumbnailBitmapInfo thumbnailBitmapInfo = new ThumbnailBitmapInfo(this.mUrl);
            thumbnailBitmapInfo.setPositionRange(new long[]{j2, j3});
            thumbnailBitmapInfo.setThumbnailBitmap(bitmap);
            this.mOnThumbnailGetListener.onThumbnailGetSuccess(j, thumbnailBitmapInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAllFailRequests(String str, String str2) {
        synchronized (this.lock) {
            try {
                if (this.mPendingRequestMap.containsKey(str)) {
                    ArrayList<OnImgDataResultListener> arrayList = this.mPendingRequestMap.get(str);
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        OnImgDataResultListener onImgDataResultListener = arrayList.get(i2);
                        i2++;
                        OnImgDataResultListener onImgDataResultListener2 = onImgDataResultListener;
                        if (onImgDataResultListener2 != null) {
                            onImgDataResultListener2.onFail(str2);
                        }
                    }
                    this.mPendingRequestMap.remove(str);
                }
                this.mUrlisRequestingMap.put(str, Boolean.FALSE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAllSuccessRequests(String str, byte[] bArr) {
        synchronized (this.lock) {
            try {
                if (this.mPendingRequestMap.containsKey(str)) {
                    ArrayList<OnImgDataResultListener> arrayList = this.mPendingRequestMap.get(str);
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        OnImgDataResultListener onImgDataResultListener = arrayList.get(i2);
                        i2++;
                        OnImgDataResultListener onImgDataResultListener2 = onImgDataResultListener;
                        if (onImgDataResultListener2 != null) {
                            onImgDataResultListener2.onSuccess(bArr);
                        }
                    }
                    this.mPendingRequestMap.remove(str);
                }
                this.mUrlisRequestingMap.put(str, Boolean.FALSE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] readStream(InputStream inputStream, AtomicBoolean atomicBoolean) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                } catch (IOException e) {
                    atomicBoolean.set(true);
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void requestImgData(final String str, final OnImgDataResultListener onImgDataResultListener) {
        g.a.submit(new Runnable() { // from class: com.aliyun.thumbnail.ThumbnailHelper.3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r5v10 */
            /* JADX WARN: Type inference failed for: r5v11 */
            /* JADX WARN: Type inference failed for: r5v12 */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Boolean, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v6 */
            /* JADX WARN: Type inference failed for: r5v9 */
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                byte[] stream;
                StringBuilder sb;
                Boolean bool;
                Boolean bool2;
                String str2 = "open url exception = ";
                synchronized (ThumbnailHelper.this.lock) {
                    try {
                        boolean zContainsKey = ThumbnailHelper.this.mUrlDataMap.containsKey(str);
                        ThumbnailHelper thumbnailHelper = ThumbnailHelper.this;
                        ?? r5 = 0;
                        r5 = 0;
                        r5 = 0;
                        if (zContainsKey) {
                            stream = (byte[]) thumbnailHelper.mUrlDataMap.get(str);
                            z = false;
                        } else if (thumbnailHelper.mUrlisRequestingMap.containsKey(str) && ((Boolean) ThumbnailHelper.this.mUrlisRequestingMap.get(str)).booleanValue()) {
                            if (!ThumbnailHelper.this.mPendingRequestMap.containsKey(str)) {
                                ThumbnailHelper.this.mPendingRequestMap.put(str, new ArrayList());
                            }
                            ((ArrayList) ThumbnailHelper.this.mPendingRequestMap.get(str)).add(onImgDataResultListener);
                            return;
                        } else {
                            ThumbnailHelper.this.mUrlisRequestingMap.put(str, Boolean.TRUE);
                            z = true;
                            stream = null;
                        }
                        if (stream != null) {
                            onImgDataResultListener.onSuccess(stream);
                            return;
                        }
                        if (!z) {
                            Logger.w(ThumbnailHelper.TAG, "not the newRequest, request pending, imgUrl is requesting: " + str);
                            return;
                        }
                        Logger.d(ThumbnailHelper.TAG, "requestImgData with uri: " + str);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        URLConnection urlConnection = ThumbnailHelper.this.getUrlConnection(str);
                        try {
                            if (urlConnection == null) {
                                Logger.e(ThumbnailHelper.TAG, "can not open url" + str);
                            } else {
                                try {
                                    int responseCode = ThumbnailHelper.this.getResponseCode(urlConnection);
                                    if (responseCode == 200) {
                                        InputStream inputStream = urlConnection.getInputStream();
                                        stream = ThumbnailHelper.readStream(inputStream, atomicBoolean);
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e) {
                                                e.printStackTrace();
                                            }
                                        }
                                        synchronized (ThumbnailHelper.this.lock) {
                                            Map map = ThumbnailHelper.this.mUrlisRequestingMap;
                                            String str3 = str;
                                            bool2 = Boolean.FALSE;
                                            map.put(str3, bool2);
                                        }
                                        str2 = ThumbnailHelper.TAG;
                                        sb = new StringBuilder("requestImg return, imgUrl: ");
                                        r5 = bool2;
                                    } else {
                                        Logger.e(ThumbnailHelper.TAG, "open url responseCode = " + responseCode);
                                        synchronized (ThumbnailHelper.this.lock) {
                                            Map map2 = ThumbnailHelper.this.mUrlisRequestingMap;
                                            String str4 = str;
                                            bool = Boolean.FALSE;
                                            map2.put(str4, bool);
                                        }
                                        str2 = ThumbnailHelper.TAG;
                                        sb = new StringBuilder("requestImg return, imgUrl: ");
                                        r5 = bool;
                                    }
                                } catch (IOException e2) {
                                    Logger.e(ThumbnailHelper.TAG, str2 + e2.getMessage());
                                    if (r5 != 0) {
                                        try {
                                            r5.close();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                    synchronized (ThumbnailHelper.this.lock) {
                                        Map map3 = ThumbnailHelper.this.mUrlisRequestingMap;
                                        String str5 = str;
                                        r5 = Boolean.FALSE;
                                        map3.put(str5, r5);
                                        str2 = ThumbnailHelper.TAG;
                                        sb = new StringBuilder("requestImg return, imgUrl: ");
                                    }
                                }
                                sb.append(str);
                                Logger.d(str2, sb.toString());
                            }
                            if (stream != null && !atomicBoolean.get()) {
                                synchronized (ThumbnailHelper.this.lock) {
                                    ThumbnailHelper.this.mUrlDataMap.put(str, stream);
                                    ThumbnailHelper.this.notifyAllSuccessRequests(str, stream);
                                }
                                Logger.d(ThumbnailHelper.TAG, "requestImgData success on imgUrl: " + str);
                                onImgDataResultListener.onSuccess(stream);
                                return;
                            }
                            Logger.d(ThumbnailHelper.TAG, "requestImgData fail on imgUrl: " + str);
                            ThumbnailHelper.this.notifyAllFailRequests(str, "requestImgData fail on imgUrl: " + str);
                            onImgDataResultListener.onFail("request img failed");
                        } catch (Throwable th) {
                            if (r5 != 0) {
                                try {
                                    r5.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            synchronized (ThumbnailHelper.this.lock) {
                                ThumbnailHelper.this.mUrlisRequestingMap.put(str, Boolean.FALSE);
                                Logger.d(ThumbnailHelper.TAG, "requestImg return, imgUrl: " + str);
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPrepareFailMsg() {
        Message messageObtainMessage = this.mResultHandler.obtainMessage();
        messageObtainMessage.what = 0;
        this.mResultHandler.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPrepareSuccessMsg() {
        Message messageObtainMessage = this.mResultHandler.obtainMessage();
        messageObtainMessage.what = 1;
        this.mResultHandler.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequestBitmapFailMsg(String str, long j) {
        Message messageObtainMessage = this.mResultHandler.obtainMessage();
        messageObtainMessage.what = 2;
        messageObtainMessage.obj = str;
        Bundle bundle = new Bundle();
        bundle.putLong("pos", j);
        messageObtainMessage.setData(bundle);
        this.mResultHandler.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequestBitmapSuccMsg(ThumbnailInfo thumbnailInfo, long j, Bitmap bitmap) {
        Message messageObtainMessage = this.mResultHandler.obtainMessage();
        messageObtainMessage.what = 3;
        messageObtainMessage.obj = bitmap;
        Bundle bundle = new Bundle();
        bundle.putLong("pos", j);
        bundle.putLong("start", thumbnailInfo.mStart);
        bundle.putLong("until", thumbnailInfo.mUntil);
        messageObtainMessage.setData(bundle);
        this.mResultHandler.sendMessage(messageObtainMessage);
    }

    public void prepare() {
        synchronized (this.lock) {
            try {
                if (this.hasPrepared) {
                    Logger.e(TAG, "prepare again?");
                } else {
                    this.hasPrepared = true;
                    g.a.submit(new Runnable() { // from class: com.aliyun.thumbnail.ThumbnailHelper.1
                        @Override // java.lang.Runnable
                        public void run() throws Throwable {
                            ByteHttp byteHttp = new ByteHttp();
                            byteHttp.doGet(ThumbnailHelper.this.mUrl);
                            Matcher matcher = Pattern.compile("([a-zA-Z]+://[^/]+).*[/]").matcher(ThumbnailHelper.this.mUrl);
                            if (matcher.find() && byteHttp.bytes != null) {
                                Object[] thumbnailInfos = ThumbnailHelper.this.getThumbnailInfos(matcher.group(0), new String(byteHttp.bytes));
                                ThumbnailHelper thumbnailHelper = ThumbnailHelper.this;
                                if (thumbnailInfos == null) {
                                    thumbnailHelper.mThumbnailInfoArray = null;
                                } else {
                                    thumbnailHelper.mThumbnailInfoArray = (ThumbnailInfo[]) thumbnailInfos;
                                }
                            }
                            ThumbnailInfo[] thumbnailInfoArr = ThumbnailHelper.this.mThumbnailInfoArray;
                            ThumbnailHelper thumbnailHelper2 = ThumbnailHelper.this;
                            if (thumbnailInfoArr != null) {
                                thumbnailHelper2.sendPrepareSuccessMsg();
                            } else {
                                thumbnailHelper2.sendPrepareFailMsg();
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestBitmapAtPosition(final long j) {
        final ThumbnailInfo infoByPosition = getInfoByPosition(j);
        if (infoByPosition == null) {
            sendRequestBitmapFailMsg(y02.i(j, "no match thumbnail at position:"), j);
        } else {
            requestImgData(infoByPosition.mPath, new OnImgDataResultListener() { // from class: com.aliyun.thumbnail.ThumbnailHelper.2
                @Override // com.aliyun.thumbnail.ThumbnailHelper.OnImgDataResultListener
                public void onFail(String str) {
                    Logger.e(ThumbnailHelper.TAG, "request img fail, can not get thumbnail at position:" + j);
                    ThumbnailHelper.this.sendRequestBitmapFailMsg("can not get thumbnail at position:" + j + " failMsg: " + str, j);
                }

                @Override // com.aliyun.thumbnail.ThumbnailHelper.OnImgDataResultListener
                public void onSuccess(byte[] bArr) {
                    Bitmap bitmap = ThumbnailHelper.this.getBitmap(infoByPosition, bArr);
                    if (bitmap != null) {
                        ThumbnailHelper.this.sendRequestBitmapSuccMsg(infoByPosition, j, bitmap);
                        return;
                    }
                    Logger.e(ThumbnailHelper.TAG, "request img success, but can not get thumbnail at position:" + j);
                    ThumbnailHelper.this.sendRequestBitmapFailMsg("can not get thumbnail at position:" + j, j);
                }
            });
        }
    }

    public void setOnPrepareListener(OnPrepareListener onPrepareListener) {
        this.mOnPrepareListener = onPrepareListener;
    }

    public void setOnThumbnailGetListener(OnThumbnailGetListener onThumbnailGetListener) {
        this.mOnThumbnailGetListener = onThumbnailGetListener;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public class ByteHttp extends a {
        byte[] bytes;
        int len;

        private ByteHttp() {
            this.bytes = null;
            this.len = 0;
        }

        @Override // com.aliyun.utils.a
        public void handleOKInputStream(InputStream inputStream) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            byte[] stream = ThumbnailHelper.readStream(inputStream, atomicBoolean);
            this.bytes = stream;
            if (stream == null && atomicBoolean.get()) {
                return;
            }
            this.len = this.bytes.length;
        }

        @Override // com.aliyun.utils.a
        public void handleErrorInputStream(InputStream inputStream) {
        }
    }

    public static void loadClass() {
    }
}
