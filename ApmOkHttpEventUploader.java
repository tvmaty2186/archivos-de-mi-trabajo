package com.crazymaple.eventtracking;

import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.apm.BatchReportResponse;
import com.crazymaple.eventtracking.apm.BatchUploadResponse;
import com.crazymaple.eventtracking.apm.EventReportResponse;
import com.crazymaple.eventtracking.apm.EventResult;
import com.crazymaple.eventtracking.internal.ApmAuthorization;
import com.crazymaple.eventtracking.internal.ApmJsonCodec;
import com.crazymaple.eventtracking.internal.ApmRequestSigner;
import com.crazymaple.eventtracking.internal.EventTrackingLog;
import com.crazymaple.eventtracking.internal.UploadRetryPolicy;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import defpackage.cg6;
import defpackage.dd1;
import defpackage.do3;
import defpackage.fx8;
import defpackage.gha;
import defpackage.id7;
import defpackage.jd7;
import defpackage.jl5;
import defpackage.js1;
import defpackage.kx8;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.mu8;
import defpackage.ou8;
import defpackage.oz;
import defpackage.su8;
import defpackage.tu8;
import defpackage.um4;
import defpackage.vm4;
import defpackage.xr;
import defpackage.xz8;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.internal.connection.RealCall;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 #2\u00020\u0001:\u0002#$B[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001e\u001a\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/crazymaple/eventtracking/ApmOkHttpEventUploader;", "Lcom/crazymaple/eventtracking/EventUploader;", "", "endpoint", "appId", "Lcom/crazymaple/eventtracking/ApmUploadFormat;", "uploadFormat", "Lcom/crazymaple/eventtracking/HeadersProvider;", "headersProvider", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "logger", "", "loggingEnabled", "Lcom/crazymaple/eventtracking/internal/ApmRequestSigner;", "signer", "Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "retryPolicy", "Lcom/crazymaple/eventtracking/internal/ApmJsonCodec;", "jsonCodec", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/ApmUploadFormat;Lcom/crazymaple/eventtracking/HeadersProvider;Lcom/crazymaple/eventtracking/EventTrackingLogger;ZLcom/crazymaple/eventtracking/internal/ApmRequestSigner;Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;Lcom/crazymaple/eventtracking/internal/ApmJsonCodec;)V", "", "Lcom/crazymaple/eventtracking/UploadEvent;", "events", "Lcom/crazymaple/eventtracking/UploadResult;", "upload", "(Ljava/util/List;)Lcom/crazymaple/eventtracking/UploadResult;", "Lcom/crazymaple/eventtracking/ApmUploadResponse;", "uploadForResponse$module_event_tracking_release", "(Ljava/util/List;)Lcom/crazymaple/eventtracking/ApmUploadResponse;", "uploadForResponse", "g", "Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "getRetryPolicy$module_event_tracking_release", "()Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "Companion", "xr", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApmOkHttpEventUploader implements EventUploader {

    @NotNull
    public static final String BATCH_EVENT_PATH = "v1/events/report/batch";

    @NotNull
    public static final String CONTENT_TYPE_JSON = "application/json";

    @NotNull
    public static final String CONTENT_TYPE_PROTOBUF = "application/protobuf";

    @NotNull
    public static final String HEADER_ACCEPT = "Accept";

    @NotNull
    public static final String HEADER_APP_ID = "X-APM-App-ID";

    @NotNull
    public static final String HEADER_AUTHORIZATION = "Authorization";

    @NotNull
    public static final String HEADER_CONTENT_TYPE = "Content-Type";

    @NotNull
    public static final String HEADER_NONCE = "X-APM-Nonce";

    @NotNull
    public static final String HEADER_TIMESTAMP = "X-APM-Timestamp";

    @NotNull
    public static final String SINGLE_EVENT_PATH = "v1/events/report";
    public static final int SUCCESS_CODE = 0;
    public final String a;
    public final ApmUploadFormat b;
    public final HeadersProvider c;
    public final EventTrackingLogger d;
    public final boolean e;
    public final ApmRequestSigner f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final UploadRetryPolicy retryPolicy;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ApmJsonCodec f746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final vm4 f747i;
    public final jd7 j;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final Set k = oz.Q(new String[]{"channelId", "clientVer", "sdkVersion", "osType"});

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001Ji\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0014\u0010#\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0014\u0010$\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010%\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u001dR\u0014\u0010&\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0014\u0010(\u001a\u00020'8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/crazymaple/eventtracking/ApmOkHttpEventUploader$Companion;", "", "", "endpoint", "appId", "keyId", "secret", "Lcom/crazymaple/eventtracking/ApmUploadFormat;", "uploadFormat", "Lcom/crazymaple/eventtracking/HeadersProvider;", "headersProvider", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "logger", "", "loggingEnabled", "Lcom/crazymaple/eventtracking/internal/UploadRetryPolicy;", "retryPolicy", "Lcom/crazymaple/eventtracking/internal/ApmRequestSigner;", "signer", "Lcom/crazymaple/eventtracking/ApmOkHttpEventUploader;", "createNormal$module_event_tracking_release", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/eventtracking/ApmUploadFormat;Lcom/crazymaple/eventtracking/HeadersProvider;Lcom/crazymaple/eventtracking/EventTrackingLogger;ZLcom/crazymaple/eventtracking/internal/UploadRetryPolicy;Lcom/crazymaple/eventtracking/internal/ApmRequestSigner;)Lcom/crazymaple/eventtracking/ApmOkHttpEventUploader;", "createNormal", "", "REQUIRED_CLIENT_HEADERS", "Ljava/util/Set;", "getREQUIRED_CLIENT_HEADERS", "()Ljava/util/Set;", "BATCH_EVENT_PATH", "Ljava/lang/String;", "CONTENT_TYPE_JSON", "CONTENT_TYPE_PROTOBUF", "HEADER_ACCEPT", "HEADER_APP_ID", "HEADER_AUTHORIZATION", "HEADER_CONTENT_TYPE", "HEADER_NONCE", "HEADER_TIMESTAMP", "SINGLE_EVENT_PATH", "", "SUCCESS_CODE", "I", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final ApmUploadResponseType access$typeOf(Companion companion, int i2) {
            companion.getClass();
            return i2 == 1 ? ApmUploadResponseType.SINGLE : ApmUploadResponseType.BATCH;
        }

        public static /* synthetic */ ApmOkHttpEventUploader createNormal$module_event_tracking_release$default(Companion companion, String str, String str2, String str3, String str4, ApmUploadFormat apmUploadFormat, HeadersProvider headersProvider, EventTrackingLogger eventTrackingLogger, boolean z, UploadRetryPolicy uploadRetryPolicy, ApmRequestSigner apmRequestSigner, int i2, Object obj) {
            UploadRetryPolicy uploadRetryPolicy2;
            ApmRequestSigner apmRequestSigner2;
            HeadersProvider headersProvider2 = (i2 & 32) != 0 ? HeadersProvider.EMPTY : headersProvider;
            EventTrackingLogger eventTrackingLogger2 = (i2 & 64) != 0 ? EventTrackingLogger.NONE : eventTrackingLogger;
            boolean z2 = (i2 & 128) != 0 ? false : z;
            if ((i2 & 256) != 0) {
                uploadRetryPolicy2 = new UploadRetryPolicy(0, 0L, 0L, null, null, 31, null);
            } else {
                uploadRetryPolicy2 = uploadRetryPolicy;
            }
            if ((i2 & 512) != 0) {
                apmRequestSigner2 = new ApmRequestSigner(str3, str4, null, null, 12, null);
            } else {
                apmRequestSigner2 = apmRequestSigner;
            }
            return companion.createNormal$module_event_tracking_release(str, str2, str3, str4, apmUploadFormat, headersProvider2, eventTrackingLogger2, z2, uploadRetryPolicy2, apmRequestSigner2);
        }

        @NotNull
        public final ApmOkHttpEventUploader createNormal$module_event_tracking_release(@NotNull String endpoint, @NotNull String appId, @NotNull String keyId, @NotNull String secret, @NotNull ApmUploadFormat uploadFormat, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger logger, boolean loggingEnabled, @NotNull UploadRetryPolicy retryPolicy, @NotNull ApmRequestSigner signer) {
            endpoint.getClass();
            appId.getClass();
            keyId.getClass();
            secret.getClass();
            uploadFormat.getClass();
            headersProvider.getClass();
            logger.getClass();
            retryPolicy.getClass();
            signer.getClass();
            return new ApmOkHttpEventUploader(endpoint, appId, uploadFormat, headersProvider, logger, loggingEnabled, signer, retryPolicy, null, 256, null);
        }

        @NotNull
        public final Set<String> getREQUIRED_CLIENT_HEADERS() {
            return ApmOkHttpEventUploader.k;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApmUploadFormat.values().length];
            try {
                iArr[ApmUploadFormat.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApmUploadFormat.PB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ApmOkHttpEventUploader(String str, String str2, ApmUploadFormat apmUploadFormat, HeadersProvider headersProvider, EventTrackingLogger eventTrackingLogger, boolean z, ApmRequestSigner apmRequestSigner, UploadRetryPolicy uploadRetryPolicy, ApmJsonCodec apmJsonCodec, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, apmUploadFormat, (i2 & 8) != 0 ? HeadersProvider.EMPTY : headersProvider, (i2 & 16) != 0 ? EventTrackingLogger.NONE : eventTrackingLogger, (i2 & 32) != 0 ? false : z, apmRequestSigner, (i2 & 128) != 0 ? new UploadRetryPolicy(0, 0L, 0L, null, null, 31, null) : uploadRetryPolicy, (i2 & 256) != 0 ? new ApmJsonCodec(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : apmJsonCodec);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    public static ApmUploadResponse a(ApmUploadResponseType apmUploadResponseType, int i2, String str, String str2, boolean z) {
        String asString;
        JsonObject asJsonObject;
        if (StringsKt.V(str2)) {
            return new ApmUploadResponse(apmUploadResponseType, false, Integer.valueOf(i2), str, null, z ? "Empty server response" : jl5.f(i2, "HTTP ", ": ", str), str2, null, null, null, 896, null);
        }
        try {
            JsonElement string = JsonParser.parseString(str2);
            if (string.isJsonObject() && string.getAsJsonObject().has("code")) {
                JsonObject asJsonObject2 = string.getAsJsonObject();
                int asInt = asJsonObject2.get("code").getAsInt();
                JsonElement jsonElement = asJsonObject2.get(NotificationCompat.CATEGORY_MESSAGE);
                ApmBatchReportData apmBatchReportDataD = null;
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
                    JsonElement jsonElement2 = asJsonObject2.get("message");
                    if (jsonElement2 == null) {
                        asString = null;
                    } else {
                        if (jsonElement2.isJsonNull()) {
                            jsonElement2 = null;
                        }
                        if (jsonElement2 != null) {
                            asString = jsonElement2.getAsString();
                        } else {
                            asString = null;
                        }
                    }
                    if (asString == null) {
                        asString = "";
                    }
                }
                JsonElement jsonElement3 = asJsonObject2.get("data");
                if (jsonElement3 == null) {
                    asJsonObject = null;
                } else {
                    if (jsonElement3.isJsonNull()) {
                        jsonElement3 = null;
                    }
                    if (jsonElement3 == null) {
                        asJsonObject = null;
                    } else {
                        if (!jsonElement3.isJsonObject()) {
                            jsonElement3 = null;
                        }
                        if (jsonElement3 != null) {
                            asJsonObject = jsonElement3.getAsJsonObject();
                        } else {
                            asJsonObject = null;
                        }
                    }
                }
                ApmSingleReportData apmSingleReportDataE = (apmUploadResponseType != ApmUploadResponseType.SINGLE || asJsonObject == null) ? null : e(asJsonObject);
                if (apmUploadResponseType == ApmUploadResponseType.BATCH && asJsonObject != null) {
                    apmBatchReportDataD = d(asJsonObject);
                }
                boolean z2 = z && asInt == 0;
                Integer numValueOf = Integer.valueOf(i2);
                Integer numValueOf2 = Integer.valueOf(asInt);
                if (!z2) {
                    if (z) {
                        asString = "Server response code=" + asInt + ", message=" + asString;
                    } else {
                        asString = "HTTP " + i2 + ": " + str;
                    }
                }
                return new ApmUploadResponse(apmUploadResponseType, z2, numValueOf, str, numValueOf2, asString, str2, apmSingleReportDataE, apmBatchReportDataD, null, 512, null);
            }
            return new ApmUploadResponse(apmUploadResponseType, false, Integer.valueOf(i2), str, null, "Invalid server response: missing business code", str2, null, null, null, 896, null);
        } catch (Exception e) {
            return new ApmUploadResponse(apmUploadResponseType, false, Integer.valueOf(i2), str, null, "Unable to parse server response", str2, null, null, e, 384, null);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final ApmUploadResponse access$executeAttemptForResponse(ApmOkHttpEventUploader apmOkHttpEventUploader, xr xrVar, Function0 function0) {
        byte[] bArrBytes;
        ApmUploadFormat apmUploadFormat = apmOkHttpEventUploader.b;
        String str = xrVar.b;
        vm4 vm4Var = xrVar.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Content-Type", str);
        linkedHashMap.put(HEADER_ACCEPT, str);
        linkedHashMap.put(HEADER_APP_ID, apmOkHttpEventUploader.a);
        for (Map.Entry<String, String> entry : apmOkHttpEventUploader.c.getHeaders().entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        for (String str2 : k) {
            CharSequence charSequence = (CharSequence) linkedHashMap.get(str2);
            if (charSequence == null || StringsKt.V(charSequence)) {
                zg0.u(jl5.h("Missing required APM header: ", str2));
                return null;
            }
        }
        ApmAuthorization apmAuthorizationSign = apmOkHttpEventUploader.f.sign("POST", vm4Var, linkedHashMap);
        mu8 mu8Var = new mu8();
        mu8Var.a = vm4Var;
        su8 su8Var = tu8.Companion;
        byte[] bArr = xrVar.c;
        Pattern pattern = cg6.e;
        mu8Var.f(su8.d(su8Var, bArr, xz8.E(xrVar.b), 0, 6), "POST");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("X-APM-Timestamp", apmAuthorizationSign.getTimestamp());
        linkedHashMap2.put("X-APM-Nonce", apmAuthorizationSign.getNonce());
        linkedHashMap2.put("Authorization", apmAuthorizationSign.getAuthorization());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            mu8Var.e((String) entry2.getKey(), (String) entry2.getValue());
        }
        ou8 ou8VarB = mu8Var.b();
        jd7 jd7Var = apmOkHttpEventUploader.j;
        jd7Var.getClass();
        RealCall realCall = new RealCall(jd7Var, ou8VarB, false);
        realCall.timeout().timeout(((Number) function0.invoke()).longValue(), TimeUnit.NANOSECONDS);
        fx8 fx8VarExecute = realCall.execute();
        try {
            kx8 kx8VarD = fx8VarExecute.d();
            if (kx8VarD == null || (bArrBytes = kx8VarD.bytes()) == null) {
                bArrBytes = new byte[0];
            }
            String str3 = apmUploadFormat == ApmUploadFormat.JSON ? new String(bArrBytes, Charsets.UTF_8) : "pb_bytes=" + bArrBytes.length;
            EventTrackingLog.INSTANCE.write(apmOkHttpEventUploader.e, apmOkHttpEventUploader.d, "APM HTTP 响应：地址=" + vm4Var + "，HTTP " + fx8VarExecute.m() + ' ' + fx8VarExecute.U() + "，响应体=" + str3, null);
            ApmUploadFormat apmUploadFormat2 = ApmUploadFormat.PB;
            ApmUploadResponseType apmUploadResponseType = xrVar.d;
            ApmUploadResponse apmUploadResponseB = apmUploadFormat == apmUploadFormat2 ? b(apmUploadResponseType, fx8VarExecute.m(), fx8VarExecute.U(), bArrBytes, fx8VarExecute.s()) : a(apmUploadResponseType, fx8VarExecute.m(), fx8VarExecute.U(), str3, fx8VarExecute.s());
            fx8VarExecute.close();
            return apmUploadResponseB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(fx8VarExecute, th);
                throw th2;
            }
        }
    }

    public static final xr access$prepareRequest(ApmOkHttpEventUploader apmOkHttpEventUploader, List list) {
        String str;
        byte[] bArrBuildRequestBody;
        String str2;
        ApmUploadFormat apmUploadFormat = apmOkHttpEventUploader.b;
        ApmJsonCodec apmJsonCodec = apmOkHttpEventUploader.f746h;
        List list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(apmJsonCodec.parsePayload(((UploadEvent) it.next()).getPayloadJson()));
        }
        String str3 = apmOkHttpEventUploader.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String strAppIdOf = apmJsonCodec.appIdOf((JsonObject) obj);
            if (!Intrinsics.b(strAppIdOf, str3)) {
                zg0.u(do3.j("APM payload _app_id must equal configured appId: payload=", strAppIdOf, ", appId=", str3));
                return null;
            }
        }
        boolean z = arrayList.size() == 1;
        String str4 = z ? SINGLE_EVENT_PATH : BATCH_EVENT_PATH;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i3 = iArr[apmUploadFormat.ordinal()];
        if (i3 == 1) {
            str = CONTENT_TYPE_JSON;
        } else {
            if (i3 != 2) {
                l2c.g();
                return null;
            }
            str = CONTENT_TYPE_PROTOBUF;
        }
        int i4 = iArr[apmUploadFormat.ordinal()];
        if (i4 == 1) {
            bArrBuildRequestBody = apmJsonCodec.buildRequestBody(arrayList);
        } else {
            if (i4 != 2) {
                l2c.g();
                return null;
            }
            bArrBuildRequestBody = apmJsonCodec.buildProtoRequestBody(arrayList);
        }
        if (apmUploadFormat == ApmUploadFormat.JSON) {
            str2 = new String(bArrBuildRequestBody, Charsets.UTF_8);
        } else {
            str2 = "pb_bytes=" + bArrBuildRequestBody.length;
        }
        StringBuilder sbO = js1.o("APM HTTP 请求：路径=/", str4, "，事件数量=");
        sbO.append(list.size());
        sbO.append("，格式=");
        sbO.append(apmUploadFormat);
        sbO.append("，请求体=");
        sbO.append(str2);
        EventTrackingLog.INSTANCE.write(apmOkHttpEventUploader.e, apmOkHttpEventUploader.d, sbO.toString(), null);
        um4 um4VarF = apmOkHttpEventUploader.f747i.f();
        um4VarF.a(str4);
        return new xr(um4VarF.b(), str, bArrBuildRequestBody, z ? ApmUploadResponseType.SINGLE : ApmUploadResponseType.BATCH);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    public static ApmUploadResponse b(ApmUploadResponseType apmUploadResponseType, int i2, String str, byte[] bArr, boolean z) {
        int code;
        String msg;
        ApmSingleReportData apmSingleReportData;
        ApmBatchReportData apmBatchReportData;
        BatchUploadResponse data;
        EventResult data2;
        try {
            if (bArr.length == 0) {
                throw new IllegalArgumentException("Empty server response");
            }
            EventReportResponse from = apmUploadResponseType == ApmUploadResponseType.SINGLE ? EventReportResponse.parseFrom(bArr) : null;
            BatchReportResponse from2 = apmUploadResponseType == ApmUploadResponseType.BATCH ? BatchReportResponse.parseFrom(bArr) : null;
            if (from != null) {
                code = from.getCode();
            } else {
                if (from2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                code = from2.getCode();
            }
            if (from == null || (msg = from.getMsg()) == null) {
                if (from2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                msg = from2.getMsg();
            }
            boolean z2 = z && code == 0;
            Integer numValueOf = Integer.valueOf(i2);
            Integer numValueOf2 = Integer.valueOf(code);
            if (from == null) {
                apmSingleReportData = null;
            } else {
                if (!from.hasData()) {
                    from = null;
                }
                if (from == null || (data2 = from.getData()) == null) {
                    apmSingleReportData = null;
                } else {
                    apmSingleReportData = new ApmSingleReportData(data2.getEventId(), Boolean.valueOf(data2.getAccepted()), data2.getErrorCode(), String.valueOf(data2.getStatusValue()), data2.getErrorMessage());
                }
            }
            if (from2 == null) {
                apmBatchReportData = null;
            } else {
                if (!from2.hasData()) {
                    from2 = null;
                }
                if (from2 == null || (data = from2.getData()) == null) {
                    apmBatchReportData = null;
                } else {
                    int acceptedCount = data.getAcceptedCount();
                    int rejectedCount = data.getRejectedCount();
                    int validatedCount = data.getValidatedCount();
                    List<EventResult> resultsList = data.getResultsList();
                    resultsList.getClass();
                    List<EventResult> list = resultsList;
                    ArrayList arrayList = new ArrayList(dd1.o(list, 10));
                    for (EventResult eventResult : list) {
                        eventResult.getClass();
                        arrayList.add(new ApmSingleReportData(eventResult.getEventId(), Boolean.valueOf(eventResult.getAccepted()), eventResult.getErrorCode(), String.valueOf(eventResult.getStatusValue()), eventResult.getErrorMessage()));
                    }
                    apmBatchReportData = new ApmBatchReportData(acceptedCount, rejectedCount, validatedCount, arrayList);
                }
            }
            return new ApmUploadResponse(apmUploadResponseType, z2, numValueOf, str, numValueOf2, msg, null, apmSingleReportData, apmBatchReportData, null, 512, null);
        } catch (Exception e) {
            return new ApmUploadResponse(apmUploadResponseType, false, Integer.valueOf(i2), str, null, "Unable to parse protobuf response", null, null, null, e, 384, null);
        }
    }

    public static JsonElement c(String str, String str2, JsonObject jsonObject) {
        if (jsonObject.has(str) && jsonObject.has(str2)) {
            gha.i("Duplicate protocol field: ".concat(str2));
            return null;
        }
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            jsonElement = jsonObject.get(str2);
        }
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return null;
        }
        return jsonElement;
    }

    public static ApmBatchReportData d(JsonObject jsonObject) {
        JsonArray asJsonArray;
        JsonObject asJsonObject;
        JsonElement jsonElementC = c("acceptedCount", "accepted_count", jsonObject);
        int asInt = jsonElementC != null ? jsonElementC.getAsInt() : 0;
        JsonElement jsonElementC2 = c("rejectedCount", "rejected_count", jsonObject);
        int asInt2 = jsonElementC2 != null ? jsonElementC2.getAsInt() : 0;
        JsonElement jsonElementC3 = c("validatedCount", "validated_count", jsonObject);
        int asInt3 = jsonElementC3 != null ? jsonElementC3.getAsInt() : 0;
        JsonElement jsonElement = jsonObject.get("results");
        List list = null;
        if (jsonElement != null) {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                if (!jsonElement.isJsonArray()) {
                    jsonElement = null;
                }
                if (jsonElement != null && (asJsonArray = jsonElement.getAsJsonArray()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (JsonElement jsonElement2 : asJsonArray) {
                        if (!jsonElement2.isJsonObject()) {
                            jsonElement2 = null;
                        }
                        ApmSingleReportData apmSingleReportDataE = (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null) ? null : e(asJsonObject);
                        if (apmSingleReportDataE != null) {
                            arrayList.add(apmSingleReportDataE);
                        }
                    }
                    list = arrayList;
                }
            }
        }
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        return new ApmBatchReportData(asInt, asInt2, asInt3, list);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    public static ApmSingleReportData e(JsonObject jsonObject) {
        Boolean boolValueOf;
        String asString;
        JsonElement jsonElementC = c("eventId", "event_id", jsonObject);
        String asString2 = jsonElementC != null ? jsonElementC.getAsString() : null;
        JsonElement jsonElement = jsonObject.get("accepted");
        if (jsonElement == null) {
            boolValueOf = null;
        } else {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                boolValueOf = Boolean.valueOf(jsonElement.getAsBoolean());
            } else {
                boolValueOf = null;
            }
        }
        JsonElement jsonElementC2 = c(ErrorResponseData.JSON_ERROR_CODE, "error_code", jsonObject);
        String asString3 = jsonElementC2 != null ? jsonElementC2.getAsString() : null;
        JsonElement jsonElement2 = jsonObject.get(NotificationCompat.CATEGORY_STATUS);
        if (jsonElement2 == null) {
            asString = null;
        } else {
            if (jsonElement2.isJsonNull()) {
                jsonElement2 = null;
            }
            if (jsonElement2 != null) {
                asString = jsonElement2.getAsString();
            } else {
                asString = null;
            }
        }
        JsonElement jsonElementC3 = c(ErrorResponseData.JSON_ERROR_MESSAGE, "error_message", jsonObject);
        return new ApmSingleReportData(asString2, boolValueOf, asString3, asString, jsonElementC3 != null ? jsonElementC3.getAsString() : null);
    }

    @NotNull
    /* JADX INFO: renamed from: getRetryPolicy$module_event_tracking_release, reason: from getter */
    public final UploadRetryPolicy getRetryPolicy() {
        return this.retryPolicy;
    }

    @Override // com.crazymaple.eventtracking.EventUploader
    @NotNull
    public UploadResult upload(@NotNull List<UploadEvent> events) {
        events.getClass();
        ApmUploadResponse apmUploadResponseUploadForResponse$module_event_tracking_release = uploadForResponse$module_event_tracking_release(events);
        if (apmUploadResponseUploadForResponse$module_event_tracking_release.isSuccessful()) {
            return UploadResult.INSTANCE.success();
        }
        UploadResult.Companion companion = UploadResult.INSTANCE;
        String message = apmUploadResponseUploadForResponse$module_event_tracking_release.getMessage();
        if (message == null) {
            message = "APM upload failed";
        }
        return companion.failure(message, apmUploadResponseUploadForResponse$module_event_tracking_release.getCause());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ApmUploadResponse uploadForResponse$module_event_tracking_release(@NotNull List<UploadEvent> events) {
        final List<UploadEvent> list;
        ApmUploadResponseType apmUploadResponseTypeAccess$typeOf;
        events.getClass();
        if (events.isEmpty()) {
            return new ApmUploadResponse(ApmUploadResponseType.BATCH, true, null, null, 0, "success", null, null, new ApmBatchReportData(0, 0, 0, EmptyList.INSTANCE), null, 640, null);
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        try {
            list = events;
            try {
                return (ApmUploadResponse) this.retryPolicy.execute(new Function1<Function0<? extends Long>, ApmUploadResponse>() { // from class: com.crazymaple.eventtracking.ApmOkHttpEventUploader$uploadForResponse$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v5, types: [T, xr] */
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final ApmUploadResponse invoke(@NotNull Function0<Long> function0) {
                        function0.getClass();
                        xr xrVar = ref$ObjectRef.element;
                        xr xrVar2 = xrVar;
                        if (xrVar == null) {
                            ?? Access$prepareRequest = ApmOkHttpEventUploader.access$prepareRequest(this, list);
                            ref$ObjectRef.element = Access$prepareRequest;
                            xrVar2 = Access$prepareRequest;
                        }
                        function0.invoke();
                        return ApmOkHttpEventUploader.access$executeAttemptForResponse(this, xrVar2, function0);
                    }
                });
            } catch (Exception e) {
                e = e;
                Exception exc = e;
                EventTrackingLog.INSTANCE.write(this.e, this.d, "APM HTTP 请求失败：地址=" + this.f747i, exc);
                xr xrVar = (xr) ref$ObjectRef.element;
                if (xrVar == null || (apmUploadResponseTypeAccess$typeOf = xrVar.d) == null) {
                    apmUploadResponseTypeAccess$typeOf = Companion.access$typeOf(INSTANCE, list.size());
                }
                return new ApmUploadResponse(apmUploadResponseTypeAccess$typeOf, false, null, null, null, "Unable to build APM upload request", null, null, null, exc, 384, null);
            }
        } catch (Exception e2) {
            e = e2;
            list = events;
        }
    }

    public ApmOkHttpEventUploader(@NotNull String str, @NotNull String str2, @NotNull ApmUploadFormat apmUploadFormat, @NotNull HeadersProvider headersProvider, @NotNull EventTrackingLogger eventTrackingLogger, boolean z, @NotNull ApmRequestSigner apmRequestSigner, @NotNull UploadRetryPolicy uploadRetryPolicy, @NotNull ApmJsonCodec apmJsonCodec) {
        str.getClass();
        str2.getClass();
        apmUploadFormat.getClass();
        headersProvider.getClass();
        eventTrackingLogger.getClass();
        apmRequestSigner.getClass();
        uploadRetryPolicy.getClass();
        apmJsonCodec.getClass();
        this.a = str2;
        this.b = apmUploadFormat;
        this.c = headersProvider;
        this.d = eventTrackingLogger;
        this.e = z;
        this.f = apmRequestSigner;
        this.retryPolicy = uploadRetryPolicy;
        this.f746h = apmJsonCodec;
        um4 um4Var = new um4();
        um4Var.e(null, str);
        this.f747i = um4Var.b();
        id7 id7Var = new id7();
        id7Var.f = false;
        this.j = new jd7(id7Var);
    }
}
