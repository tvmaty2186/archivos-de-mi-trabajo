package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.same.d;
import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import com.mbridge.msdk.thrid.okhttp.c;
import com.mbridge.msdk.thrid.okhttp.v;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.tracker.network.p;
import com.mbridge.msdk.tracker.network.toolbox.OKHTTPEventListener;
import defpackage.ij6;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class OkHTTPFileDownloadTask implements IDownloadTask {
    private static final String CLOSE = "close";
    private static final String CONNECTION = "Connection";
    private static final String FORMAT_RANGE = "bytes=%d-";
    private static final String RESPONSE_BODY_IS_NULL = "response body is null";
    private static final String RESPONSE_CODE = "responseCode ";
    private static final String RESPONSE_CONTENT_LENGTH_IS_NULL = "response content length is null";
    private static final String RESPONSE_INPUTSTREAM_IS_NULL = "response inputStream is null";
    private static final String RESPONSE_IS_NULL = "response is null";
    private final IDatabaseHelper _databaseHelper;
    private volatile DownloadMessage _downloadMessage;
    private DownloadModel _downloadModel;
    private final DownloadRequest _downloadRequest;
    private DownloadResponse _downloadResponse;
    private DownloaderReporter.Builder _downloaderReporter;
    private String _etag = "";
    private InputStream _inputStream;
    private DownloadFileOutputStream _outputStream;
    private b0 _responseBody;
    private p monitor;

    private OkHTTPFileDownloadTask(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        this._downloadRequest = downloadRequest;
        this._downloadModel = downloadModel;
        this._databaseHelper = iDatabaseHelper;
        this._downloadMessage = downloadMessage;
        this._downloaderReporter = builder;
    }

    public static IDownloadTask create(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        if (Objects.isNull(builder)) {
            builder = new DownloaderReporter.Builder(DownloadCommon.DOWNLOAD_REPORT_KEY);
        }
        return new OkHTTPFileDownloadTask(downloadRequest, downloadModel, iDatabaseHelper, downloadMessage, builder);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x02ba  */
    private DownloadResponse handleInputStream(String str, String str2, String str3, String str4) throws IllegalAccessException, IOException {
        String str5;
        String md5;
        MessageDigest messageDigest;
        String str6;
        boolean z;
        byte[] bArr;
        DownloadResponse downloadResponse;
        String str7;
        DownloadResponse downloadResponse2;
        DownloadResponse downloadResponse3 = new DownloadResponse();
        boolean z2 = true;
        if (Objects.isNull(this._downloadModel)) {
            DownloadModel downloadModelCreate = DownloadModel.create(this._downloadRequest.getDownloadId(), this._downloadMessage.getDownloadUrl(), this._downloadMessage.getResourceUrl(), str4, str2, this._downloadMessage.getSaveFileName(), this._downloadRequest.getTotalBytes(), 0L, this._downloadMessage.getDownloadRate(), 1, this._downloadMessage.getDownloadResourceType());
            str5 = str2;
            this._downloadModel = downloadModelCreate;
            this._databaseHelper.insert(downloadModelCreate);
        } else {
            str5 = str2;
            DownloadModel downloadModelCreate2 = DownloadModel.create(this._downloadModel.getDownloadId(), this._downloadModel.getDownloadUrl(), this._downloadMessage.getResourceUrl(), this._downloadModel.getEtag(), this._downloadModel.getSaveDirectorPath(), this._downloadModel.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadModel.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter() + 1, this._downloadMessage.getDownloadResourceType());
            this._downloadModel = downloadModelCreate2;
            this._databaseHelper.update(downloadModelCreate2, str5);
        }
        DownloadFileOutputStream downloadFileOutputStream = MBResourceManager.getInstance().getDownloadFileOutputStream(new File(str5, str));
        this._outputStream = downloadFileOutputStream;
        downloadFileOutputStream.seek(this._downloadRequest.getDownloadedBytes());
        MessageDigest messageDigest2 = null;
        try {
            if (this._downloadMessage == null || !this._downloadMessage.isCheckMD5() || TextUtils.isEmpty(this._downloadMessage.getMd5())) {
                messageDigest = null;
                z = false;
                str6 = "";
            } else {
                md5 = this._downloadMessage.getMd5();
                try {
                    messageDigest2 = MessageDigest.getInstance(SameMD5.TAG);
                    if (this._downloadMessage.getDownloadRate() != 100 || TextUtils.isEmpty(md5)) {
                        messageDigest = messageDigest2;
                        str6 = md5;
                        z = false;
                    } else {
                        messageDigest = messageDigest2;
                        str6 = md5;
                        z = true;
                    }
                } catch (Throwable th) {
                    th = th;
                    GlobalComponent.getInstance().getLogger().log(IDownloadTask.TAG, th.getMessage());
                }
            }
            while (true) {
                int i2 = this._inputStream.read(bArr);
                if (i2 != -1) {
                    this._outputStream.write(bArr, 0, i2);
                    DownloadRequest downloadRequest = this._downloadRequest;
                    downloadRequest.setDownloadedBytes(downloadRequest.getDownloadedBytes() + ((long) i2));
                    if (z && messageDigest != null) {
                        try {
                            messageDigest.update(bArr, 0, i2);
                        } catch (Exception unused) {
                        }
                    }
                    this._outputStream.flushAndSync();
                    int downloadRate = Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes());
                    sendProgress(this._downloadRequest, this._downloadMessage, this._downloadRequest.getDownloadedBytes(), this._downloadRequest.getTotalBytes(), downloadRate);
                    p pVar = this.monitor;
                    if (pVar != null) {
                        pVar.c(this._downloadRequest.getDownloadedBytes());
                    }
                    if (this._downloadMessage.getDownloadRate() == 100 || downloadRate < this._downloadMessage.getDownloadRate()) {
                        if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
                            downloadResponse = downloadResponse3;
                            downloadResponse.setCancelled(z2);
                            break;
                        }
                        z2 = true;
                    }
                }
                downloadResponse = downloadResponse3;
                break;
            }
        } catch (Throwable th2) {
            th = th2;
            md5 = "";
        }
        p pVar2 = this.monitor;
        if (pVar2 != null) {
            pVar2.d("process_data_start");
        }
        bArr = new byte[GlobalComponent.getInstance().getByteBufferSize()];
        p pVar3 = this.monitor;
        if (pVar3 != null) {
            pVar3.d("process_data_end");
        }
        MessageDigest messageDigest3 = messageDigest;
        String str8 = str5;
        DownloadResponse downloadResponse4 = downloadResponse;
        GlobalComponent.getInstance().getDatabaseHelper().updateProgress(str3, str8, DownloadModel.create(str3, this._downloadMessage.getDownloadUrl(), this._downloadMessage.getResourceUrl(), str4, str8, this._downloadMessage.getSaveFileName(), this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes(), this._downloadMessage.getDownloadRate(), this._downloadModel.getUsageCounter(), this._downloadMessage.getDownloadResourceType()));
        if (z) {
            try {
                if (this._downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
                    p pVar4 = this.monitor;
                    if (pVar4 != null) {
                        pVar4.d("validate_data_start");
                    }
                    String strHexEncode = SameMD5.hexEncode(messageDigest3.digest());
                    String lowerCase = TextUtils.isEmpty(str6) ? "" : str6.toLowerCase(Locale.US);
                    ILogger logger = GlobalComponent.getInstance().getLogger();
                    String str9 = strHexEncode + " " + lowerCase;
                    str7 = IDownloadTask.TAG;
                    try {
                        logger.log(str7, str9);
                        p pVar5 = this.monitor;
                        if (pVar5 != null) {
                            pVar5.d("validate_data_end");
                        }
                        if (!TextUtils.isEmpty(strHexEncode) && !strHexEncode.equals(lowerCase)) {
                            this._downloadMessage.setMd5VerifyResult(1);
                            downloadResponse2 = downloadResponse4;
                            try {
                                downloadResponse2.setFailed(true);
                                downloadResponse2.setError(new DownloadError(new Exception("File MD5 check fail.")));
                            } catch (Throwable th3) {
                                th = th3;
                                GlobalComponent.getInstance().getLogger().log(str7, th.getMessage());
                                if (!downloadResponse2.isCancelled()) {
                                    downloadResponse2.setSuccessful(true);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        downloadResponse2 = downloadResponse4;
                        GlobalComponent.getInstance().getLogger().log(str7, th.getMessage());
                        if (!downloadResponse2.isCancelled()) {
                            downloadResponse2.setSuccessful(true);
                        }
                        return downloadResponse2;
                    }
                }
                downloadResponse2 = downloadResponse4;
            } catch (Throwable th5) {
                th = th5;
                str7 = IDownloadTask.TAG;
            }
            if (!downloadResponse2.isCancelled()) {
                downloadResponse2.setSuccessful(true);
            }
        } else {
            downloadResponse2 = downloadResponse4;
            if (!downloadResponse2.isCancelled()) {
                downloadResponse2.setSuccessful(true);
            }
        }
        return downloadResponse2;
    }

    private void handlerException(String str, String str2, String str3, Exception exc) {
        try {
            if (Objects.isNotNull(this._databaseHelper) && Objects.isNotNull(this._downloadRequest)) {
                if (!s0.a().a("r_f_s_d_e", true)) {
                    this._databaseHelper.remove(str3, str2);
                    MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
                }
                this._downloadRequest.setDownloadedBytes(0L);
                this._downloadRequest.setTotalBytes(0L);
            }
        } catch (Exception e) {
            GlobalComponent.getInstance().getLogger().log(IDownloadTask.TAG, e.getMessage());
        }
        this._downloadResponse.setError(exc);
    }

    private DownloadResponse handlerRequestSuccessful(String str, String str2, String str3, a0 a0Var, int i2) throws IllegalAccessException, IOException {
        DownloadResponse downloadResponse = new DownloadResponse();
        boolean zIsSupportResume = isSupportResume(i2, this._downloadModel);
        boolean z = (a0Var == null || this._downloadRequest == null || i2 != 206 || a0Var.d() == null || this._downloadRequest.getTotalBytes() <= 0 || a0Var.d().k() == this._downloadRequest.getTotalBytes() - this._downloadRequest.getDownloadedBytes()) ? false : true;
        if (!zIsSupportResume && z) {
            this._downloadRequest.setDownloadedBytes(0L);
            this._downloadRequest.setTotalBytes(0L);
            if (Objects.isNotNull(this._databaseHelper)) {
                this._databaseHelper.remove(str3, str2);
            }
            this._downloadModel = null;
            MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
        }
        b0 b0VarD = a0Var.d();
        this._responseBody = b0VarD;
        if (Objects.isNull(b0VarD)) {
            downloadResponse.setError(new IOException(RESPONSE_BODY_IS_NULL));
            this._downloadRequest.setTotalBytes(0L);
            this._downloadRequest.setDownloadedBytes(0L);
            return downloadResponse;
        }
        long jK = this._responseBody.k();
        if (jK <= 0) {
            downloadResponse.setError(new IOException(RESPONSE_CONTENT_LENGTH_IS_NULL));
            return downloadResponse;
        }
        if (this._downloadRequest.getTotalBytes() == 0) {
            this._downloadRequest.setTotalBytes(jK);
        }
        InputStream inputStreamD = this._responseBody.d();
        this._inputStream = inputStreamD;
        if (Objects.isNull(inputStreamD)) {
            downloadResponse.setError(new IOException(RESPONSE_INPUTSTREAM_IS_NULL));
            return downloadResponse;
        }
        this._downloadMessage.setContentLength(this._downloadRequest.getTotalBytes());
        this._downloadRequest.handlerResponseStartEvent(this._downloadMessage);
        return handleInputStream(str, str2, str3, this._etag);
    }

    private boolean isSupportResume(int i2, DownloadModel downloadModel) {
        if (i2 != 206 || TextUtils.isEmpty(this._etag)) {
            return false;
        }
        return downloadModel == null || TextUtils.equals(this._etag, downloadModel.getEtag());
    }

    private void reportDownloadMessage() {
        boolean zIsSuccessful = this._downloadResponse.isSuccessful();
        this._downloaderReporter.add("su", Boolean.toString(zIsSuccessful));
        boolean zIsCancelled = this._downloadResponse.isCancelled();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_CANCEL, Boolean.toString(zIsCancelled));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE, String.valueOf(Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes())));
        if (!zIsSuccessful && !zIsCancelled) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_REASON, this._downloadResponse.getErrorMessage());
        }
        p pVar = this.monitor;
        if (pVar != null) {
            if (zIsSuccessful) {
                pVar.a(1);
            } else {
                String errorMessage = this._downloadResponse.getErrorMessage();
                DownloadError error = this._downloadResponse.getError();
                Exception exception = error == null ? null : error.getException();
                p pVar2 = this.monitor;
                if (zIsCancelled) {
                    exception = new IOException("download request canceled");
                }
                pVar2.a(exception);
                boolean zEquals = TextUtils.equals(errorMessage, "timeout");
                p pVar3 = this.monitor;
                if (zEquals) {
                    pVar3.a(3);
                } else {
                    pVar3.a(2);
                }
            }
        }
        this._downloaderReporter.build().report();
    }

    private void sendProgress(DownloadRequest downloadRequest, DownloadMessage downloadMessage, long j, long j2, int i2) {
        if (downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
            if (downloadMessage != null) {
                downloadMessage.setCurrentDownloadRate(i2);
                downloadMessage.setContentLength(j2);
            }
            downloadRequest.handlerProcessEvent(downloadMessage, new DownloadProgress(j, j2, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x01f4 A[Catch: all -> 0x01d5, Exception -> 0x01d9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01d5, blocks: (B:29:0x01b1, B:31:0x01b7, B:34:0x01c9, B:36:0x01d1, B:43:0x01e3, B:45:0x01f4, B:51:0x022d, B:53:0x023d, B:55:0x0244, B:65:0x026f), top: B:92:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0226  */
    /* JADX WARN: Code duplicated, block: B:51:0x022d A[Catch: all -> 0x01d5, Exception -> 0x0267, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01d5, blocks: (B:29:0x01b1, B:31:0x01b7, B:34:0x01c9, B:36:0x01d1, B:43:0x01e3, B:45:0x01f4, B:51:0x022d, B:53:0x023d, B:55:0x0244, B:65:0x026f), top: B:92:0x01b1 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x02bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x01f4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    @Override // com.mbridge.msdk.foundation.download.core.IDownloadTask
    public DownloadResponse run() throws Throwable {
        String str;
        this._downloadResponse = new DownloadResponse();
        if (this._downloadRequest.getStatus() == DownloadStatus.CANCELLED) {
            this._downloadResponse.setCancelled(true);
            return this._downloadResponse;
        }
        long totalBytes = this._downloadRequest.getTotalBytes();
        long downloadedBytes = this._downloadRequest.getDownloadedBytes();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_CURRENT_RATE, String.valueOf(Utils.getDownloadRate(totalBytes, downloadedBytes)));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_DOWNLOAD_BYTES, String.valueOf(downloadedBytes));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_TOTAL_BYTES, String.valueOf(totalBytes));
        if (totalBytes != 0 && downloadedBytes != 0 && totalBytes == downloadedBytes) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR_VALUE);
            this._downloaderReporter.build().report();
            this._downloadResponse.setSuccessful(true);
            return this._downloadResponse;
        }
        String saveFileName = this._downloadMessage.getSaveFileName();
        String cacheDirectoryPath = this._downloadRequest.getCacheDirectoryPath();
        String downloadId = this._downloadRequest.getDownloadId();
        String downloadUrl = this._downloadMessage.getDownloadUrl();
        p monitor = this._downloadRequest.getMonitor();
        this.monitor = monitor;
        if (monitor == null && this._downloadRequest.canTrack() && !TextUtils.isEmpty(downloadUrl)) {
            p pVar = new p(d.a((DownloadRequest<?>) this._downloadRequest), "GET");
            this.monitor = pVar;
            pVar.f(downloadUrl);
            this._downloadRequest.setMonitor(this.monitor);
        }
        long timeout = this._downloadRequest.getTimeout();
        long connectTimeout = this._downloadRequest.getConnectTimeout();
        long readTimeout = this._downloadRequest.getReadTimeout();
        long writeTimeout = this._downloadRequest.getWriteTimeout();
        long requestQueueTime = this._downloadRequest.getRequestQueueTime();
        p pVar2 = this.monitor;
        if (pVar2 != null) {
            pVar2.i(timeout);
            this.monitor.e(connectTimeout);
            this.monitor.f(readTimeout);
            this.monitor.j(writeTimeout);
            this.monitor.d("queue");
            this.monitor.a(requestQueueTime);
        }
        Locale locale = Locale.ENGLISH;
        String strL = ij6.l(downloadedBytes, "bytes=", "-");
        try {
            v.b bVarS = GlobalComponent.getInstance().getOkHttpClient().s();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            v vVarA = bVarS.b(connectTimeout, timeUnit).a(new MBridgeHostnameVerifier(downloadUrl)).d(readTimeout, timeUnit).e(writeTimeout, timeUnit).a(Math.max(0L, timeout), timeUnit).a(new OKHTTPEventListener(this.monitor)).b(true).a();
            String str2 = "close";
            y yVarA = new y.a().b(downloadUrl).a(new c.a().b().a()).a(CONNECTION, "close").a("Range", strL).a("User-Agent").a("User-Agent", Command.DEFAULT_USER_AGENT).a();
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_HOST, yVarA.g().g());
            String str3 = "url";
            this._downloaderReporter.add("url", downloadUrl);
            com.mbridge.msdk.thrid.okhttp.d dVarA = vVarA.a(yVarA);
            a0 a0Var = null;
            try {
                try {
                    a0 a0VarD = dVarA.d();
                    try {
                        try {
                            try {
                                if (Objects.isNull(a0VarD) || Objects.isNull(a0VarD.d())) {
                                    this._downloadResponse.setError(new IOException(RESPONSE_IS_NULL));
                                    DownloadResponse downloadResponse = this._downloadResponse;
                                    Objects.closeInputStream(this._inputStream);
                                    Objects.closeOutputStream(this._outputStream);
                                    Objects.closeResponse(a0VarD);
                                    Objects.closeResponseBody(this._responseBody);
                                    if (!dVarA.h()) {
                                        dVarA.cancel();
                                    }
                                    reportDownloadMessage();
                                    return downloadResponse;
                                }
                                int iK = a0VarD.k();
                                p pVar3 = this.monitor;
                                if (pVar3 != null) {
                                    try {
                                        pVar3.b(iK);
                                        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RESPONSE_CODE, String.valueOf(iK));
                                        if (!a0VarD.n()) {
                                            this._downloadResponse.setError(new IOException(RESPONSE_CODE + iK));
                                            DownloadResponse downloadResponse2 = this._downloadResponse;
                                            Objects.closeInputStream(this._inputStream);
                                            Objects.closeOutputStream(this._outputStream);
                                            Objects.closeResponse(a0VarD);
                                            Objects.closeResponseBody(this._responseBody);
                                            if (!dVarA.h()) {
                                                dVarA.cancel();
                                            }
                                            reportDownloadMessage();
                                            return downloadResponse2;
                                        }
                                        this._etag = a0VarD.a("ETag", "");
                                        try {
                                            this._downloadResponse = handlerRequestSuccessful(saveFileName, cacheDirectoryPath, downloadId, a0VarD, iK);
                                            Objects.closeInputStream(this._inputStream);
                                            Objects.closeOutputStream(this._outputStream);
                                            Objects.closeResponse(a0VarD);
                                            Objects.closeResponseBody(this._responseBody);
                                            if (!dVarA.h()) {
                                                dVarA.cancel();
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            str2 = downloadId;
                                            str3 = cacheDirectoryPath;
                                            vVarA = saveFileName;
                                            a0Var = a0VarD;
                                            str = vVarA;
                                            handlerException(str, str3, str2, e);
                                            Objects.closeInputStream(this._inputStream);
                                            Objects.closeOutputStream(this._outputStream);
                                            Objects.closeResponse(a0Var);
                                            Objects.closeResponseBody(this._responseBody);
                                            if (!dVarA.h()) {
                                            }
                                            reportDownloadMessage();
                                            return this._downloadResponse;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        a0Var = a0VarD;
                                        str = saveFileName;
                                        str3 = cacheDirectoryPath;
                                        str2 = downloadId;
                                        handlerException(str, str3, str2, e);
                                        Objects.closeInputStream(this._inputStream);
                                        Objects.closeOutputStream(this._outputStream);
                                        Objects.closeResponse(a0Var);
                                        Objects.closeResponseBody(this._responseBody);
                                        if (!dVarA.h()) {
                                        }
                                        reportDownloadMessage();
                                        return this._downloadResponse;
                                    }
                                } else {
                                    this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RESPONSE_CODE, String.valueOf(iK));
                                    if (!a0VarD.n()) {
                                        this._downloadResponse.setError(new IOException(RESPONSE_CODE + iK));
                                        DownloadResponse downloadResponse3 = this._downloadResponse;
                                        Objects.closeInputStream(this._inputStream);
                                        Objects.closeOutputStream(this._outputStream);
                                        Objects.closeResponse(a0VarD);
                                        Objects.closeResponseBody(this._responseBody);
                                        if (!dVarA.h()) {
                                            dVarA.cancel();
                                        }
                                        reportDownloadMessage();
                                        return downloadResponse3;
                                    }
                                    this._etag = a0VarD.a("ETag", "");
                                    this._downloadResponse = handlerRequestSuccessful(saveFileName, cacheDirectoryPath, downloadId, a0VarD, iK);
                                    Objects.closeInputStream(this._inputStream);
                                    Objects.closeOutputStream(this._outputStream);
                                    Objects.closeResponse(a0VarD);
                                    Objects.closeResponseBody(this._responseBody);
                                    if (!dVarA.h()) {
                                        dVarA.cancel();
                                    }
                                }
                                reportDownloadMessage();
                                return this._downloadResponse;
                            } catch (Exception e3) {
                                e = e3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            a0Var = a0VarD;
                            Objects.closeInputStream(this._inputStream);
                            Objects.closeOutputStream(this._outputStream);
                            Objects.closeResponse(a0Var);
                            Objects.closeResponseBody(this._responseBody);
                            if (!dVarA.h()) {
                                dVarA.cancel();
                            }
                            reportDownloadMessage();
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        vVarA = saveFileName;
                        str3 = cacheDirectoryPath;
                        str2 = downloadId;
                    }
                    a0Var = a0VarD;
                    str = vVarA;
                } catch (Exception e5) {
                    e = e5;
                }
                if (!dVarA.h()) {
                    dVarA.cancel();
                }
                reportDownloadMessage();
                return this._downloadResponse;
            } catch (Throwable th2) {
                th = th2;
            }
            handlerException(str, str3, str2, e);
            Objects.closeInputStream(this._inputStream);
            Objects.closeOutputStream(this._outputStream);
            Objects.closeResponse(a0Var);
            Objects.closeResponseBody(this._responseBody);
        } catch (Exception e6) {
            handlerException(saveFileName, cacheDirectoryPath, downloadId, e6);
            this._downloadResponse.setSuccessful(false);
            return this._downloadResponse;
        }
    }
}
