package com.crazymaple.eventtracking;

import com.crazymaple.eventtracking.internal.EventTrackingLog;
import com.crazymaple.eventtracking.internal.UploadRetryPolicy;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.aw0;
import defpackage.cg6;
import defpackage.dv9;
import defpackage.fx8;
import defpackage.id7;
import defpackage.ij6;
import defpackage.jd7;
import defpackage.kx8;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.su8;
import defpackage.tu8;
import defpackage.um4;
import defpackage.vm4;
import defpackage.xz8;
import defpackage.zg0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealCall;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB_\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B7\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/crazymaple/eventtracking/OkHttpEventUploader;", "Lcom/crazymaple/eventtracking/EventUploader;", "", "endpoint", "apiKey", "Lcom/crazymaple/eventtracking/HeadersProvider;", "headersProvider", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "logger", "", "loggingEnabled", "Lkotlin/Function1;", "signer", "eventPath", "Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "retryPolicy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/HeadersProvider;Lcom/crazymaple/eventtracking/EventTrackingLogger;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/HeadersProvider;Lcom/crazymaple/eventtracking/EventTrackingLogger;Z)V", "", "Lcom/crazymaple/eventtracking/UploadEvent;", "events", "Lcom/crazymaple/eventtracking/UploadResult;", "upload", "(Ljava/util/List;)Lcom/crazymaple/eventtracking/UploadResult;", "g", "Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "getRetryPolicy$module_event_tracking_release", "()Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "Companion", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OkHttpEventUploader implements EventUploader {
    public static final int COMPRESSION_BUFFER_SIZE = 1024;

    @NotNull
    public static final String EVENT_LOG_PATH = "v2/dt/api/event/log";

    @NotNull
    public static final String NONCE_CHARACTERS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final int NONCE_LENGTH = 16;

    @NotNull
    public static final String PERFORMANCE_EVENT_LOG_PATH = "v2/dt/api/event/perfLog";

    @NotNull
    public static final String PLATFORM_ANDROID = "Android";
    public static final int SUCCESS_BUSINESS_CODE = 10000;
    public final String a;
    public final HeadersProvider b;
    public final EventTrackingLogger c;
    public final boolean d;
    public final Function1 e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final UploadRetryPolicy retryPolicy;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vm4 f758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jd7 f759i;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final SecureRandom j = new SecureRandom();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001J]\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J]\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001c¨\u0006$"}, d2 = {"Lcom/crazymaple/eventtracking/OkHttpEventUploader$Companion;", "", "", "endpoint", "apiKey", "Lcom/crazymaple/eventtracking/HeadersProvider;", "headersProvider", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "logger", "", "loggingEnabled", "Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "retryPolicy", "Lkotlin/Function1;", "signer", "Lcom/crazymaple/eventtracking/OkHttpEventUploader;", "createPerformance$module_event_tracking_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/HeadersProvider;Lcom/crazymaple/eventtracking/EventTrackingLogger;ZLcom/crazymaple/eventtracking/internal/UploadRetryPolicy;Lkotlin/jvm/functions/Function1;)Lcom/crazymaple/eventtracking/OkHttpEventUploader;", "createPerformance", "createNormal$module_event_tracking_release", "createNormal", "Ljava/security/SecureRandom;", "secureRandom", "Ljava/security/SecureRandom;", "getSecureRandom", "()Ljava/security/SecureRandom;", "", "COMPRESSION_BUFFER_SIZE", "I", "EVENT_LOG_PATH", "Ljava/lang/String;", "NONCE_CHARACTERS", "NONCE_LENGTH", "PERFORMANCE_EVENT_LOG_PATH", "PLATFORM_ANDROID", "SUCCESS_BUSINESS_CODE", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OkHttpEventUploader createNormal$module_event_tracking_release$default(Companion companion, String str, String str2, HeadersProvider headersProvider, EventTrackingLogger eventTrackingLogger, boolean z, UploadRetryPolicy uploadRetryPolicy, Function1 function1, int i2, Object obj) {
            UploadRetryPolicy uploadRetryPolicy2;
            HeadersProvider headersProvider2 = (i2 & 4) != 0 ? HeadersProvider.EMPTY : headersProvider;
            EventTrackingLogger eventTrackingLogger2 = (i2 & 8) != 0 ? EventTrackingLogger.NONE : eventTrackingLogger;
            boolean z2 = (i2 & 16) != 0 ? false : z;
            if ((i2 & 32) != 0) {
                uploadRetryPolicy2 = new UploadRetryPolicy(0, 0L, 0L, null, null, 31, null);
            } else {
                uploadRetryPolicy2 = uploadRetryPolicy;
            }
            return companion.createNormal$module_event_tracking_release(str, str2, headersProvider2, eventTrackingLogger2, z2, uploadRetryPolicy2, (i2 & 64) != 0 ? new Function1<String, String>() { // from class: com.crazymaple.eventtracking.OkHttpEventUploader$Companion$createNormal$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(@NotNull String str3) {
                    str3.getClass();
                    String strSha256Encrypt = SBUtil.sha256Encrypt(str3, SBUtil.reportSignKey);
                    strSha256Encrypt.getClass();
                    return strSha256Encrypt;
                }
            } : function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OkHttpEventUploader createPerformance$module_event_tracking_release$default(Companion companion, String str, String str2, HeadersProvider headersProvider, EventTrackingLogger eventTrackingLogger, boolean z, UploadRetryPolicy uploadRetryPolicy, Function1 function1, int i2, Object obj) {
            UploadRetryPolicy uploadRetryPolicy2;
            HeadersProvider headersProvider2 = (i2 & 4) != 0 ? HeadersProvider.EMPTY : headersProvider;
            EventTrackingLogger eventTrackingLogger2 = (i2 & 8) != 0 ? EventTrackingLogger.NONE : eventTrackingLogger;
            boolean z2 = (i2 & 16) != 0 ? false : z;
            if ((i2 & 32) != 0) {
                uploadRetryPolicy2 = new UploadRetryPolicy(0, 0L, 0L, null, null, 31, null);
            } else {
                uploadRetryPolicy2 = uploadRetryPolicy;
            }
            return companion.createPerformance$module_event_tracking_release(str, str2, headersProvider2, eventTrackingLogger2, z2, uploadRetryPolicy2, (i2 & 64) != 0 ? new Function1<String, String>() { // from class: com.crazymaple.eventtracking.OkHttpEventUploader$Companion$createPerformance$1
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(@NotNull String str3) {
                    str3.getClass();
                    String strSha256Encrypt = SBUtil.sha256Encrypt(str3, SBUtil.reportSignKey);
                    strSha256Encrypt.getClass();
                    return strSha256Encrypt;
                }
            } : function1);
        }

        @NotNull
        public final OkHttpEventUploader createNormal$module_event_tracking_release(@NotNull String endpoint, @NotNull String apiKey, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger logger, boolean loggingEnabled, @NotNull UploadRetryPolicy retryPolicy, @NotNull Function1<? super String, String> signer) {
            endpoint.getClass();
            apiKey.getClass();
            headersProvider.getClass();
            logger.getClass();
            retryPolicy.getClass();
            signer.getClass();
            return new OkHttpEventUploader(endpoint, apiKey, headersProvider, logger, loggingEnabled, signer, OkHttpEventUploader.EVENT_LOG_PATH, retryPolicy);
        }

        @NotNull
        public final OkHttpEventUploader createPerformance$module_event_tracking_release(@NotNull String endpoint, @NotNull String apiKey, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger logger, boolean loggingEnabled, @NotNull UploadRetryPolicy retryPolicy, @NotNull Function1<? super String, String> signer) {
            endpoint.getClass();
            apiKey.getClass();
            headersProvider.getClass();
            logger.getClass();
            retryPolicy.getClass();
            signer.getClass();
            return new OkHttpEventUploader(endpoint, apiKey, headersProvider, logger, loggingEnabled, signer, OkHttpEventUploader.PERFORMANCE_EVENT_LOG_PATH, retryPolicy);
        }

        @NotNull
        public final SecureRandom getSecureRandom() {
            return OkHttpEventUploader.j;
        }
    }

    public OkHttpEventUploader(@NotNull String str, @NotNull String str2, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger eventTrackingLogger, boolean z, @NotNull Function1<? super String, String> function1, @NotNull String str3, @NotNull UploadRetryPolicy uploadRetryPolicy) {
        str.getClass();
        str2.getClass();
        headersProvider.getClass();
        eventTrackingLogger.getClass();
        function1.getClass();
        str3.getClass();
        uploadRetryPolicy.getClass();
        this.a = str2;
        this.b = headersProvider;
        this.c = eventTrackingLogger;
        this.d = z;
        this.e = function1;
        this.f = str3;
        this.retryPolicy = uploadRetryPolicy;
        um4 um4Var = new um4();
        um4Var.e(null, str);
        um4 um4VarF = um4Var.b().f();
        um4VarF.a(str3);
        this.f758h = um4VarF.b();
        id7 id7Var = new id7();
        id7Var.f = false;
        this.f759i = new jd7(id7Var);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    public static UploadResult a(String str) {
        String asString;
        if (StringsKt.V(str)) {
            return UploadResult.Companion.failure$default(UploadResult.INSTANCE, "Empty server response", null, 2, null);
        }
        try {
            JsonElement string = JsonParser.parseString(str);
            if (string.isJsonObject() && string.getAsJsonObject().has("code")) {
                JsonObject asJsonObject = string.getAsJsonObject();
                int asInt = asJsonObject.get("code").getAsInt();
                JsonElement jsonElement = asJsonObject.get("message");
                if (jsonElement == null) {
                    asString = null;
                } else {
                    if (jsonElement.isJsonNull()) {
                        jsonElement = null;
                    }
                    if (jsonElement != null) {
                        asString = jsonElement.getAsString();
                    } else {
                        asString = null;
                    }
                }
                if (asString == null) {
                    asString = "";
                }
                if (asInt == 10000) {
                    return UploadResult.INSTANCE.success();
                }
                return UploadResult.Companion.failure$default(UploadResult.INSTANCE, "Server response code=" + asInt + ", message=" + asString, null, 2, null);
            }
            return UploadResult.Companion.failure$default(UploadResult.INSTANCE, "Invalid server response: missing business code", null, 2, null);
        } catch (Exception e) {
            return UploadResult.INSTANCE.failure("Unable to parse server response", e);
        }
    }

    public static final UploadResult access$executeAttempt(OkHttpEventUploader okHttpEventUploader, String str, Function0 function0) {
        vm4 vm4Var = okHttpEventUploader.f758h;
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            StringBuilder sb = new StringBuilder(16);
            for (int i2 = 0; i2 < 16; i2++) {
                sb.append(NONCE_CHARACTERS.charAt(j.nextInt(62)));
            }
            String string = sb.toString();
            Function1 function1 = okHttpEventUploader.e;
            StringBuilder sb2 = new StringBuilder("api_key=");
            dv9.x(sb2, okHttpEventUploader.a, "&timestamp=", strValueOf, "&nonce=");
            sb2.append(string);
            sb2.append("&path=/");
            String str2 = (String) function1.invoke(ij6.q(sb2, okHttpEventUploader.f, "&body=", str));
            mu8 mu8Var = new mu8();
            vm4Var.getClass();
            mu8Var.a = vm4Var;
            su8 su8Var = tu8.Companion;
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            Pattern pattern = cg6.e;
            mu8Var.f(su8.d(su8Var, bytes, xz8.E("application/gzip"), 0, 6), "POST");
            for (Map.Entry<String, String> entry : okHttpEventUploader.b.getHeaders().entrySet()) {
                mu8Var.e(entry.getKey(), entry.getValue());
            }
            mu8Var.e("X-API-Key", okHttpEventUploader.a);
            mu8Var.e("X-Timestamp", strValueOf);
            mu8Var.e("X-Nonce", string);
            mu8Var.e("Platform", "Android");
            mu8Var.e("X-Signature", str2);
            jd7 jd7Var = okHttpEventUploader.f759i;
            ou8 ou8VarB = mu8Var.b();
            jd7Var.getClass();
            RealCall realCall = new RealCall(jd7Var, ou8VarB, false);
            realCall.timeout().timeout(((Number) function0.invoke()).longValue(), TimeUnit.NANOSECONDS);
            fx8 fx8VarExecute = realCall.execute();
            try {
                kx8 kx8Var = fx8VarExecute.g;
                String str3 = fx8VarExecute.c;
                int i3 = fx8VarExecute.d;
                String strString = kx8Var != null ? kx8Var.string() : null;
                if (strString == null) {
                    strString = "";
                }
                EventTrackingLog.INSTANCE.write(okHttpEventUploader.d, okHttpEventUploader.c, "HTTP 响应：地址=" + vm4Var + "，HTTP " + i3 + ' ' + str3 + "，响应体=" + strString, null);
                UploadResult uploadResultA = fx8VarExecute.s() ? a(strString) : UploadResult.Companion.failure$default(UploadResult.INSTANCE, "HTTP " + i3 + ": " + str3, null, 2, null);
                fx8VarExecute.close();
                return uploadResultA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(fx8VarExecute, th);
                    throw th2;
                }
            }
        } catch (IOException e) {
            l2c.q("Unable to build signed upload request", e);
            return null;
        }
    }

    public static final String access$prepareBody(OkHttpEventUploader okHttpEventUploader, List list) throws IOException {
        okHttpEventUploader.getClass();
        JsonArray jsonArray = new JsonArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            JsonElement string = JsonParser.parseString(((UploadEvent) it.next()).getPayloadJson());
            if (!string.isJsonObject()) {
                zg0.p("Stored event JSON must be an object");
                return null;
            }
            jsonArray.add(string);
        }
        String string2 = jsonArray.toString();
        string2.getClass();
        EventTrackingLog.INSTANCE.write(okHttpEventUploader.d, okHttpEventUploader.c, "HTTP 请求：地址=" + okHttpEventUploader.f758h + "，事件数量=" + list.size() + "，请求体=" + string2, null);
        byte[] bytes = string2.getBytes(Charsets.UTF_8);
        bytes.getClass();
        Deflater deflater = new Deflater();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        try {
            deflater.setInput(bytes);
            deflater.finish();
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr, 0, deflater.deflate(bArr));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            deflater.end();
            byteArrayOutputStream.close();
            ByteString.Companion.getClass();
            return aw0.d(byteArray, 0, -1234567890).base64();
        } catch (Throwable th) {
            deflater.end();
            byteArrayOutputStream.close();
            throw th;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getRetryPolicy$module_event_tracking_release, reason: from getter */
    public final UploadRetryPolicy getRetryPolicy() {
        return this.retryPolicy;
    }

    @Override // com.crazymaple.eventtracking.EventUploader
    @NotNull
    public UploadResult upload(@NotNull final List<UploadEvent> events) {
        events.getClass();
        if (events.isEmpty()) {
            return UploadResult.INSTANCE.success();
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            return (UploadResult) this.retryPolicy.execute(new Function1<Function0<? extends Long>, UploadResult>() { // from class: com.crazymaple.eventtracking.OkHttpEventUploader.upload.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final UploadResult invoke(@NotNull Function0<Long> function0) throws IOException {
                    function0.getClass();
                    String str = ref$ObjectRef.element;
                    String str2 = str;
                    if (str == null) {
                        ?? Access$prepareBody = OkHttpEventUploader.access$prepareBody(this, events);
                        ref$ObjectRef.element = Access$prepareBody;
                        str2 = Access$prepareBody;
                    }
                    function0.invoke();
                    return OkHttpEventUploader.access$executeAttempt(this, str2, function0);
                }
            });
        } catch (Exception e) {
            EventTrackingLog.INSTANCE.write(this.d, this.c, "HTTP 请求失败：地址=" + this.f758h, e);
            return UploadResult.INSTANCE.failure("Unable to build event JSON or upload request", e);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpEventUploader(@NotNull String str, @NotNull String str2, @NotNull HeadersProvider headersProvider) {
        this(str, str2, headersProvider, null, false, 24, null);
        str.getClass();
        str2.getClass();
        headersProvider.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpEventUploader(@NotNull String str, @NotNull String str2, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger eventTrackingLogger) {
        this(str, str2, headersProvider, eventTrackingLogger, false, 16, null);
        str.getClass();
        str2.getClass();
        headersProvider.getClass();
        eventTrackingLogger.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpEventUploader(@NotNull String str, @NotNull String str2) {
        this(str, str2, null, null, false, 28, null);
        str.getClass();
        str2.getClass();
    }

    public /* synthetic */ OkHttpEventUploader(String str, String str2, HeadersProvider headersProvider, EventTrackingLogger eventTrackingLogger, boolean z, Function1 function1, String str3, UploadRetryPolicy uploadRetryPolicy, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? HeadersProvider.EMPTY : headersProvider, (i2 & 8) != 0 ? EventTrackingLogger.NONE : eventTrackingLogger, (i2 & 16) != 0 ? false : z, function1, (i2 & 64) != 0 ? EVENT_LOG_PATH : str3, (i2 & 128) != 0 ? new UploadRetryPolicy(0, 0L, 0L, null, null, 31, null) : uploadRetryPolicy);
    }

    public /* synthetic */ OkHttpEventUploader(String str, String str2, HeadersProvider headersProvider, EventTrackingLogger eventTrackingLogger, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? HeadersProvider.EMPTY : headersProvider, (i2 & 8) != 0 ? EventTrackingLogger.NONE : eventTrackingLogger, (i2 & 16) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpEventUploader(@NotNull String str, @NotNull String str2, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger eventTrackingLogger, boolean z) {
        this(str, str2, headersProvider, eventTrackingLogger, z, new Function1<String, String>() { // from class: com.crazymaple.eventtracking.OkHttpEventUploader.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final String invoke(@NotNull String str3) {
                str3.getClass();
                String strSha256Encrypt = SBUtil.sha256Encrypt(str3, SBUtil.reportSignKey);
                strSha256Encrypt.getClass();
                return strSha256Encrypt;
            }
        }, EVENT_LOG_PATH, null, 128, null);
        str.getClass();
        str2.getClass();
        headersProvider.getClass();
        eventTrackingLogger.getClass();
    }
}
