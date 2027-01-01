package com.alibaba.sdk.android.oss.network;

import android.os.ParcelFileDescriptor;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.internal.OSSRetryHandler;
import com.alibaba.sdk.android.oss.internal.OSSRetryType;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.internal.ResponseMessage;
import com.alibaba.sdk.android.oss.internal.ResponseParser;
import com.alibaba.sdk.android.oss.internal.ResponseParsers;
import com.alibaba.sdk.android.oss.model.GetObjectRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.cg6;
import defpackage.fx8;
import defpackage.jd7;
import defpackage.kx8;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.tu8;
import defpackage.xz8;
import defpackage.zh4;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import java.util.zip.CheckedInputStream;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class OSSRequestTask<T extends OSSResult> implements Callable<T> {
    private jd7 client;
    private ExecutionContext context;
    private int currentRetryCount = 0;
    private RequestMessage message;
    private ResponseParser<T> responseParser;
    private OSSRetryHandler retryHandler;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.oss.network.OSSRequestTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod = iArr;
            try {
                iArr[HttpMethod.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.PUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.GET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.HEAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[HttpMethod.DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public OSSRequestTask(RequestMessage requestMessage, ResponseParser responseParser, ExecutionContext executionContext, int i2) {
        this.responseParser = responseParser;
        this.message = requestMessage;
        this.context = executionContext;
        this.client = executionContext.getClient();
        this.retryHandler = new OSSRetryHandler(i2);
    }

    private ResponseMessage buildResponseMessage(RequestMessage requestMessage, fx8 fx8Var) {
        ResponseMessage responseMessage = new ResponseMessage();
        responseMessage.setRequest(requestMessage);
        responseMessage.setResponse(fx8Var);
        HashMap map = new HashMap();
        zh4 zh4Var = fx8Var.f;
        kx8 kx8Var = fx8Var.g;
        for (int i2 = 0; i2 < zh4Var.size(); i2++) {
            map.put(zh4Var.e(i2), zh4Var.l(i2));
        }
        responseMessage.setHeaders(map);
        responseMessage.setStatusCode(fx8Var.d);
        responseMessage.setContentLength(kx8Var.getContentLength());
        responseMessage.setContent(kx8Var.byteStream());
        return responseMessage;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0199 A[Catch: Exception -> 0x001c, TRY_ENTER, TryCatch #2 {Exception -> 0x001c, blocks: (B:3:0x0006, B:5:0x000e, B:8:0x0021, B:10:0x0042, B:13:0x004d, B:15:0x0056, B:16:0x0067, B:18:0x006d, B:19:0x0083, B:76:0x01f7, B:30:0x00ca, B:31:0x00d3, B:32:0x00d8, B:36:0x00e2, B:38:0x00ef, B:69:0x0199, B:71:0x019f, B:72:0x01aa, B:74:0x01ca, B:75:0x01e6, B:41:0x0106, B:43:0x0110, B:46:0x012c, B:47:0x0133, B:48:0x0134, B:50:0x013c, B:53:0x016a, B:59:0x0174, B:60:0x0177, B:61:0x0178, B:64:0x0182, B:65:0x018e, B:14:0x0052, B:94:0x02c2, B:95:0x02c9), top: B:157:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x019f A[Catch: Exception -> 0x001c, TryCatch #2 {Exception -> 0x001c, blocks: (B:3:0x0006, B:5:0x000e, B:8:0x0021, B:10:0x0042, B:13:0x004d, B:15:0x0056, B:16:0x0067, B:18:0x006d, B:19:0x0083, B:76:0x01f7, B:30:0x00ca, B:31:0x00d3, B:32:0x00d8, B:36:0x00e2, B:38:0x00ef, B:69:0x0199, B:71:0x019f, B:72:0x01aa, B:74:0x01ca, B:75:0x01e6, B:41:0x0106, B:43:0x0110, B:46:0x012c, B:47:0x0133, B:48:0x0134, B:50:0x013c, B:53:0x016a, B:59:0x0174, B:60:0x0177, B:61:0x0178, B:64:0x0182, B:65:0x018e, B:14:0x0052, B:94:0x02c2, B:95:0x02c9), top: B:157:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ca A[Catch: Exception -> 0x001c, TryCatch #2 {Exception -> 0x001c, blocks: (B:3:0x0006, B:5:0x000e, B:8:0x0021, B:10:0x0042, B:13:0x004d, B:15:0x0056, B:16:0x0067, B:18:0x006d, B:19:0x0083, B:76:0x01f7, B:30:0x00ca, B:31:0x00d3, B:32:0x00d8, B:36:0x00e2, B:38:0x00ef, B:69:0x0199, B:71:0x019f, B:72:0x01aa, B:74:0x01ca, B:75:0x01e6, B:41:0x0106, B:43:0x0110, B:46:0x012c, B:47:0x0133, B:48:0x0134, B:50:0x013c, B:53:0x016a, B:59:0x0174, B:60:0x0177, B:61:0x0178, B:64:0x0182, B:65:0x018e, B:14:0x0052, B:94:0x02c2, B:95:0x02c9), top: B:157:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01e6 A[Catch: Exception -> 0x001c, TryCatch #2 {Exception -> 0x001c, blocks: (B:3:0x0006, B:5:0x000e, B:8:0x0021, B:10:0x0042, B:13:0x004d, B:15:0x0056, B:16:0x0067, B:18:0x006d, B:19:0x0083, B:76:0x01f7, B:30:0x00ca, B:31:0x00d3, B:32:0x00d8, B:36:0x00e2, B:38:0x00ef, B:69:0x0199, B:71:0x019f, B:72:0x01aa, B:74:0x01ca, B:75:0x01e6, B:41:0x0106, B:43:0x0110, B:46:0x012c, B:47:0x0133, B:48:0x0134, B:50:0x013c, B:53:0x016a, B:59:0x0174, B:60:0x0177, B:61:0x0178, B:64:0x0182, B:65:0x018e, B:14:0x0052, B:94:0x02c2, B:95:0x02c9), top: B:157:0x0006 }] */
    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        ou8 ou8VarB;
        RealCall realCall;
        Exception clientException;
        ResponseMessage responseMessageBuildResponseMessage;
        long statSize;
        String stringBody;
        InputStream content;
        long contentLength;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        RequestMessage requestMessage;
        try {
            if (this.context.getApplicationContext() != null) {
                OSSLog.logInfo(OSSUtils.buildBaseLogInfo(this.context.getApplicationContext()));
            }
            OSSLog.logDebug("[call] - ");
            OSSRequest request = this.context.getRequest();
            OSSUtils.ensureRequestValid(request, this.message);
            OSSUtils.signRequest(this.message);
            if (this.context.getCancellationHandler().isCancelled()) {
                throw new InterruptedIOException("This task is cancelled!");
            }
            mu8 mu8Var = new mu8();
            boolean z = request instanceof ListBucketsRequest;
            RequestMessage requestMessage2 = this.message;
            mu8Var.h(z ? requestMessage2.buildOSSServiceURL() : requestMessage2.buildCanonicalURL());
            for (String str : this.message.getHeaders().keySet()) {
                mu8Var.a(str, (String) this.message.getHeaders().get(str));
            }
            String str2 = (String) this.message.getHeaders().get("Content-Type");
            OSSLog.logDebug("request method = " + this.message.getMethod());
            int i2 = AnonymousClass1.$SwitchMap$com$alibaba$sdk$android$oss$common$HttpMethod[this.message.getMethod().ordinal()];
            if (i2 == 1 || i2 == 2) {
                OSSUtils.assertTrue(str2 != null, "Content type can't be null when upload!");
                if (this.message.getUploadData() != null) {
                    content = new ByteArrayInputStream(this.message.getUploadData());
                    contentLength = this.message.getUploadData().length;
                } else {
                    if (this.message.getUploadFilePath() != null) {
                        File file = new File(this.message.getUploadFilePath());
                        FileInputStream fileInputStream = new FileInputStream(file);
                        long length = file.length();
                        if (length <= 0) {
                            throw new ClientException("the length of file is 0!");
                        }
                        stringBody = null;
                        content = fileInputStream;
                        statSize = length;
                    } else if (this.message.getUploadUri() != null) {
                        content = this.context.getApplicationContext().getContentResolver().openInputStream(this.message.getUploadUri());
                        try {
                            parcelFileDescriptorOpenFileDescriptor = this.context.getApplicationContext().getContentResolver().openFileDescriptor(this.message.getUploadUri(), "r");
                            try {
                                statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
                                parcelFileDescriptorOpenFileDescriptor.close();
                                stringBody = null;
                            } catch (Throwable th) {
                                th = th;
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            parcelFileDescriptorOpenFileDescriptor = null;
                        }
                    } else {
                        InputStream content2 = this.message.getContent();
                        RequestMessage requestMessage3 = this.message;
                        if (content2 != null) {
                            content = requestMessage3.getContent();
                            contentLength = this.message.getContentLength();
                        } else {
                            statSize = 0;
                            stringBody = requestMessage3.getStringBody();
                            content = null;
                        }
                    }
                    requestMessage = this.message;
                    if (content != null) {
                        if (requestMessage.isCheckCRC64()) {
                            content = new CheckedInputStream(content, new CRC64());
                        }
                        this.message.setContent(content);
                        this.message.setContentLength(statSize);
                        mu8Var.f(NetworkProgressHelper.addProgressRequestBody(content, statSize, str2, this.context), this.message.getMethod().toString());
                    } else if (stringBody != null) {
                        String string = requestMessage.getMethod().toString();
                        Pattern pattern = cg6.e;
                        mu8Var.f(tu8.create(xz8.I(str2), stringBody.getBytes(C.UTF8_NAME)), string);
                    } else {
                        mu8Var.f(tu8.create((cg6) null, new byte[0]), requestMessage.getMethod().toString());
                    }
                }
                statSize = contentLength;
                stringBody = null;
                requestMessage = this.message;
                if (content != null) {
                    if (requestMessage.isCheckCRC64()) {
                        content = new CheckedInputStream(content, new CRC64());
                    }
                    this.message.setContent(content);
                    this.message.setContentLength(statSize);
                    mu8Var.f(NetworkProgressHelper.addProgressRequestBody(content, statSize, str2, this.context), this.message.getMethod().toString());
                } else if (stringBody != null) {
                    String string2 = requestMessage.getMethod().toString();
                    Pattern pattern2 = cg6.e;
                    mu8Var.f(tu8.create(xz8.I(str2), stringBody.getBytes(C.UTF8_NAME)), string2);
                } else {
                    mu8Var.f(tu8.create((cg6) null, new byte[0]), requestMessage.getMethod().toString());
                }
            } else if (i2 == 3) {
                mu8Var.d();
            } else if (i2 == 4) {
                mu8Var.f(null, "HEAD");
            } else if (i2 == 5) {
                mu8Var.f(Util.EMPTY_REQUEST, "DELETE");
            }
            ou8VarB = mu8Var.b();
            try {
                if (request instanceof GetObjectRequest) {
                    this.client = NetworkProgressHelper.addProgressResponseListener(this.client, this.context);
                    OSSLog.logDebug("getObject");
                }
                jd7 jd7Var = this.client;
                jd7Var.getClass();
                realCall = new RealCall(jd7Var, ou8VarB, false);
                try {
                    this.context.getCancellationHandler().setCall(realCall);
                    fx8 fx8VarExecute = realCall.execute();
                    if (OSSLog.isEnableLog()) {
                        Map mapJ = fx8VarExecute.f.j();
                        StringBuilder sb = new StringBuilder();
                        sb.append("response:---------------------\n");
                        sb.append("response code: " + fx8VarExecute.d + " for url: " + ou8VarB.a + "\n");
                        TreeMap treeMap = (TreeMap) mapJ;
                        for (String str3 : treeMap.keySet()) {
                            sb.append("responseHeader [" + str3 + "]: ");
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((String) ((List) treeMap.get(str3)).get(0));
                            sb2.append("\n");
                            sb.append(sb2.toString());
                        }
                        OSSLog.logDebug(sb.toString());
                    }
                    responseMessageBuildResponseMessage = buildResponseMessage(this.message, fx8VarExecute);
                    clientException = null;
                } catch (Exception e) {
                    e = e;
                    OSSLog.logError("Encounter local execpiton: " + e.toString());
                    if (OSSLog.isEnableLog()) {
                        e.printStackTrace();
                    }
                    clientException = new ClientException(e.getMessage(), e);
                    responseMessageBuildResponseMessage = null;
                }
            } catch (Exception e2) {
                e = e2;
                realCall = null;
            }
            if (clientException == null && (responseMessageBuildResponseMessage.getStatusCode() == 203 || responseMessageBuildResponseMessage.getStatusCode() >= 300)) {
                clientException = ResponseParsers.parseResponseErrorXML(responseMessageBuildResponseMessage, ou8VarB.b.equals("HEAD"));
            } else if (clientException == null) {
                try {
                    T t = (T) this.responseParser.parse(responseMessageBuildResponseMessage);
                    if (this.context.getCompletedCallback() != null) {
                        this.context.getCompletedCallback().onSuccess(this.context.getRequest(), t);
                    }
                    return t;
                } catch (IOException e3) {
                    clientException = new ClientException(e3.getMessage(), e3);
                }
            }
            if ((realCall != null && realCall.getCanceled()) || this.context.getCancellationHandler().isCancelled()) {
                clientException = new ClientException("Task is cancelled!", clientException.getCause(), Boolean.TRUE);
            }
            OSSRetryType oSSRetryTypeShouldRetry = this.retryHandler.shouldRetry(clientException, this.currentRetryCount);
            OSSLog.logError("[run] - retry, retry type: " + oSSRetryTypeShouldRetry);
            if (oSSRetryTypeShouldRetry == OSSRetryType.OSSRetryTypeShouldRetry) {
                this.currentRetryCount++;
                if (this.context.getRetryCallback() != null) {
                    this.context.getRetryCallback().onRetryCallback();
                }
                try {
                    Thread.sleep(this.retryHandler.timeInterval(this.currentRetryCount, oSSRetryTypeShouldRetry));
                } catch (InterruptedException e4) {
                    Thread.currentThread().interrupt();
                    e4.printStackTrace();
                }
                return (T) call();
            }
            if (oSSRetryTypeShouldRetry == OSSRetryType.OSSRetryTypeShouldFixedTimeSkewedAndRetry) {
                if (responseMessageBuildResponseMessage != null) {
                    String str4 = (String) responseMessageBuildResponseMessage.getHeaders().get(HttpHeaders.DATE);
                    try {
                        DateUtil.setCurrentServerTime(DateUtil.parseRfc822Date(str4).getTime());
                        this.message.getHeaders().put(HttpHeaders.DATE, str4);
                    } catch (Exception unused) {
                        OSSLog.logError("[error] - synchronize time, reponseDate:" + str4);
                    }
                }
                this.currentRetryCount++;
                if (this.context.getRetryCallback() != null) {
                    this.context.getRetryCallback().onRetryCallback();
                }
                return (T) call();
            }
            boolean z2 = clientException instanceof ClientException;
            ExecutionContext executionContext = this.context;
            if (z2) {
                if (executionContext.getCompletedCallback() == null) {
                    throw clientException;
                }
                this.context.getCompletedCallback().onFailure(this.context.getRequest(), (ClientException) clientException, null);
                throw clientException;
            }
            if (executionContext.getCompletedCallback() == null) {
                throw clientException;
            }
            this.context.getCompletedCallback().onFailure(this.context.getRequest(), null, (ServiceException) clientException);
            throw clientException;
        } catch (Exception e5) {
            e = e5;
            ou8VarB = null;
            realCall = null;
        }
    }
}
