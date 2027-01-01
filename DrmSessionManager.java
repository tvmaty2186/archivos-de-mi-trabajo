package com.cicada.player.utils.media;

import android.annotation.SuppressLint;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Base64;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import defpackage.jl5;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@NativeUsed
public class DrmSessionManager {
    private static final String TAG = "DrmSessionManager";
    private static final String WIDEVINE_FORMAT = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
    private DrmSession drmSession = null;
    private long mObjectId;
    public static final UUID WIDEVINE_UUID = new UUID(-1301668207276963122L, -6645017420763422227L);
    public static int SESSION_STATE_ERROR = -1;
    public static int SESSION_STATE_IDLE = -2;
    public static int SESSION_STATE_OPENED = 0;
    public static int ERROR_CODE_NONE = 0;
    public static int ERROR_CODE_UNSUPPORTED_SCHEME = 1;
    public static int ERROR_CODE_RESOURCE_BUSY = 2;
    public static int ERROR_CODE_KEY_RESPONSE_NULL = 3;
    public static int ERROR_CODE_PROVISION_RESPONSE_NULL = 4;
    public static int ERROR_CODE_KEY_RESPONSE_INVALID = 5;
    public static int ERROR_CODE_RELEASED = 6;
    public static int ERROR_CODE_PROVISION_FAIL = 7;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public static class DrmInfo {
        public String keyFormat;
        public String keyUrl;
        public String mime;

        private DrmInfo() {
            this.keyUrl = null;
            this.keyFormat = null;
            this.mime = null;
        }

        private static boolean areEqual(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        public boolean isSame(DrmInfo drmInfo) {
            return drmInfo != null && areEqual(this.keyUrl, drmInfo.keyUrl) && areEqual(this.keyFormat, drmInfo.keyFormat);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public class DrmSession {
        public DrmInfo drmInfo;
        public Handler requestHandler;
        private HandlerThread requestHandlerThread;
        public MediaDrm mediaDrm = null;
        public byte[] sessionId = null;
        public int state = DrmSessionManager.SESSION_STATE_IDLE;
        private boolean hasProvideProvision = false;

        public DrmSession(DrmInfo drmInfo) {
            this.drmInfo = null;
            this.requestHandlerThread = null;
            this.requestHandler = null;
            this.drmInfo = drmInfo;
            HandlerThread handlerThread = new HandlerThread("DrmRequestHandlerThread");
            this.requestHandlerThread = handlerThread;
            handlerThread.start();
            this.requestHandler = new Handler(this.requestHandlerThread.getLooper()) { // from class: com.cicada.player.utils.media.DrmSessionManager.DrmSession.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    int i2 = message.what;
                    if (i2 == 1) {
                        DrmSession.this.requestProvision();
                    } else if (i2 == 2 || i2 == 3) {
                        try {
                            DrmSession.this.requestKey();
                        } catch (NotProvisionedException unused) {
                            DrmSession.this.requestProvision();
                        }
                    }
                    super.handleMessage(message);
                }
            };
        }

        private void changeState(int i2, int i3) {
            this.state = i2;
            Logger.d(DrmSessionManager.TAG, "changeState " + i2 + " code " + i3);
            DrmSessionManager drmSessionManager = DrmSessionManager.this;
            drmSessionManager.native_changeState(drmSessionManager.mObjectId, i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void requestKey() throws NotProvisionedException {
            int i2;
            int i3;
            Logger.i(DrmSessionManager.TAG, "requestKey state = " + this.state);
            if (this.state == DrmSessionManager.SESSION_STATE_ERROR) {
                return;
            }
            try {
                MediaDrm.KeyRequest keyRequest = this.mediaDrm.getKeyRequest(this.sessionId, Base64.decode(this.drmInfo.keyUrl, 0), this.drmInfo.mime, 1, null);
                DrmSessionManager drmSessionManager = DrmSessionManager.this;
                byte[] bArrNative_requestKey = drmSessionManager.native_requestKey(drmSessionManager.mObjectId, keyRequest.getDefaultUrl(), keyRequest.getData());
                if (bArrNative_requestKey == null) {
                    Logger.e(DrmSessionManager.TAG, "requestKey failed: data = null , url : " + keyRequest.getDefaultUrl());
                    i2 = DrmSessionManager.SESSION_STATE_ERROR;
                    i3 = DrmSessionManager.ERROR_CODE_KEY_RESPONSE_NULL;
                } else {
                    Logger.v(DrmSessionManager.TAG, "requestKey success, len is " + bArrNative_requestKey.length);
                    this.mediaDrm.provideKeyResponse(this.sessionId, bArrNative_requestKey);
                    i2 = DrmSessionManager.SESSION_STATE_OPENED;
                    i3 = DrmSessionManager.ERROR_CODE_NONE;
                }
                changeState(i2, i3);
            } catch (Exception e) {
                Logger.e(DrmSessionManager.TAG, "requestKey fail: " + e.getMessage());
                changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_KEY_RESPONSE_INVALID);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void requestProvision() {
            int i2;
            int i3;
            Logger.i(DrmSessionManager.TAG, "requestProvision state = " + this.state);
            if (this.hasProvideProvision) {
                return;
            }
            MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
            DrmSessionManager drmSessionManager = DrmSessionManager.this;
            byte[] bArrNative_requestProvision = drmSessionManager.native_requestProvision(drmSessionManager.mObjectId, provisionRequest.getDefaultUrl(), provisionRequest.getData());
            if (bArrNative_requestProvision == null) {
                Logger.e(DrmSessionManager.TAG, "requestProvision failed: data = null , url : " + provisionRequest.getDefaultUrl());
                i2 = DrmSessionManager.SESSION_STATE_ERROR;
                i3 = DrmSessionManager.ERROR_CODE_PROVISION_RESPONSE_NULL;
            } else {
                Logger.v(DrmSessionManager.TAG, "requestProvision success, data len is" + bArrNative_requestProvision.length);
                try {
                    this.mediaDrm.provideProvisionResponse(bArrNative_requestProvision);
                    this.hasProvideProvision = true;
                    if (this.state == DrmSessionManager.SESSION_STATE_IDLE) {
                        prepare(false);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    Logger.e(DrmSessionManager.TAG, "requestProvision fail: " + e.getMessage());
                    i2 = DrmSessionManager.SESSION_STATE_ERROR;
                    i3 = DrmSessionManager.ERROR_CODE_PROVISION_FAIL;
                }
            }
            changeState(i2, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendRequest(int i2, byte[] bArr) {
            this.requestHandler.sendMessage(this.requestHandler.obtainMessage(i2, bArr));
        }

        @SuppressLint({"WrongConstant"})
        public boolean isForceInsecureDecoder() {
            return false;
        }

        public boolean prepare(boolean z) {
            int i2;
            int i3;
            if (this.mediaDrm != null) {
                this.sessionId = this.mediaDrm.openSession();
                DrmSessionManager drmSessionManager = DrmSessionManager.this;
                drmSessionManager.native_updateSessionId(drmSessionManager.mObjectId, this.sessionId);
                changeState(DrmSessionManager.SESSION_STATE_IDLE, DrmSessionManager.ERROR_CODE_NONE);
                sendRequest(2, this.sessionId);
                return true;
            }
            try {
                if (!DrmSessionManager.WIDEVINE_FORMAT.equals(this.drmInfo.keyFormat)) {
                    Logger.e(DrmSessionManager.TAG, " prepare fail : not support format :" + this.drmInfo.keyFormat);
                    changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_UNSUPPORTED_SCHEME);
                    return false;
                }
                MediaDrm mediaDrm = new MediaDrm(DrmSessionManager.WIDEVINE_UUID);
                this.mediaDrm = mediaDrm;
                String propertyString = mediaDrm.getPropertyString("securityLevel");
                Logger.w(DrmSessionManager.TAG, "device support's securityLevel is :" + propertyString);
                this.mediaDrm.setOnEventListener(new MediaDrm.OnEventListener() { // from class: com.cicada.player.utils.media.DrmSessionManager.DrmSession.2
                    @Override // android.media.MediaDrm.OnEventListener
                    public void onEvent(MediaDrm mediaDrm2, byte[] bArr, int i4, int i5, byte[] bArr2) {
                        String str = DrmSessionManager.TAG;
                        StringBuilder sbM = jl5.m(i4, i5, " drm Event = ", " , extra = ", " , sessionId =  ");
                        sbM.append(bArr);
                        Logger.d(str, sbM.toString());
                        DrmSession.this.sendRequest(i4, bArr);
                    }
                });
                try {
                    this.sessionId = this.mediaDrm.openSession();
                    DrmSessionManager drmSessionManager2 = DrmSessionManager.this;
                    drmSessionManager2.native_updateSessionId(drmSessionManager2.mObjectId, this.sessionId);
                    changeState(DrmSessionManager.SESSION_STATE_IDLE, DrmSessionManager.ERROR_CODE_NONE);
                    sendRequest(2, this.sessionId);
                    return true;
                } catch (NotProvisionedException e) {
                    Logger.e(DrmSessionManager.TAG, " prepare NotProvisionedException : " + e.getMessage());
                    if (z) {
                        sendRequest(1, null);
                    } else {
                        changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_PROVISION_FAIL);
                    }
                    return false;
                } catch (Exception e2) {
                    Logger.e(DrmSessionManager.TAG, " prepare fail : " + e2.getMessage());
                    i2 = DrmSessionManager.SESSION_STATE_ERROR;
                    i3 = DrmSessionManager.ERROR_CODE_RESOURCE_BUSY;
                }
            } catch (UnsupportedSchemeException e3) {
                Logger.e(DrmSessionManager.TAG, " prepare fail : " + e3.getMessage());
                i2 = DrmSessionManager.SESSION_STATE_ERROR;
                i3 = DrmSessionManager.ERROR_CODE_UNSUPPORTED_SCHEME;
            }
            changeState(i2, i3);
            return false;
        }

        public boolean release() {
            changeState(DrmSessionManager.SESSION_STATE_ERROR, DrmSessionManager.ERROR_CODE_RELEASED);
            this.requestHandlerThread.quit();
            MediaDrm mediaDrm = this.mediaDrm;
            if (mediaDrm == null) {
                return true;
            }
            try {
                byte[] bArr = this.sessionId;
                if (bArr != null) {
                    mediaDrm.closeSession(bArr);
                }
            } catch (Exception e) {
                Logger.e(DrmSessionManager.TAG, " closeSession fail : " + e.getMessage());
            }
            try {
                this.mediaDrm.release();
            } catch (Exception e2) {
                Logger.e(DrmSessionManager.TAG, " release fail : " + e2.getMessage());
            }
            this.mediaDrm = null;
            return true;
        }
    }

    public DrmSessionManager(long j) {
        this.mObjectId = j;
    }

    private void requireSessionInner(DrmInfo drmInfo) {
        if (this.drmSession == null) {
            DrmSession drmSession = new DrmSession(drmInfo);
            this.drmSession = drmSession;
            drmSession.prepare(true);
        }
    }

    @NativeUsed
    @SuppressLint({"ObsoleteSdkInt"})
    public static boolean supportDrm(String str) {
        return !WIDEVINE_FORMAT.equals(str) || MediaDrm.isCryptoSchemeSupported(WIDEVINE_UUID);
    }

    @NativeUsed
    public boolean isForceInsecureDecoder() {
        DrmSession drmSession = this.drmSession;
        if (drmSession != null) {
            return drmSession.isForceInsecureDecoder();
        }
        return false;
    }

    public native void native_changeState(long j, int i2, int i3);

    public native byte[] native_requestKey(long j, String str, byte[] bArr);

    public native byte[] native_requestProvision(long j, String str, byte[] bArr);

    public native void native_updateSessionId(long j, byte[] bArr);

    @NativeUsed
    public synchronized void releaseSession() {
        Logger.i(TAG, "releaseSession");
        DrmSession drmSession = this.drmSession;
        if (drmSession != null) {
            drmSession.release();
            this.drmSession = null;
        }
    }

    @NativeUsed
    public synchronized void requireSession(String str, String str2, String str3, String str4) {
        try {
            Logger.i(TAG, "requireSessionInner keyUrl=" + str + ",keyFormat=" + str2 + ",mime=" + str3);
            DrmInfo drmInfo = new DrmInfo();
            drmInfo.keyFormat = str2;
            if (str.contains("data:text/plain;base64,")) {
                str = str.substring(str.indexOf(44));
            }
            drmInfo.keyUrl = str;
            drmInfo.mime = str3;
            requireSessionInner(drmInfo);
        } catch (Throwable th) {
            throw th;
        }
    }
}
