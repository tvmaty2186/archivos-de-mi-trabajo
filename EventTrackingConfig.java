package com.crazymaple.eventtracking;

import androidx.room.RoomDatabase;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.crazymaple.eventtracking.internal.UploadRetryPolicy;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.ff2;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.sx;
import defpackage.zg0;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b.\u0018\u00002\u00020\u0001:\u0002\u0082\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010$\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b#\u0010\fR\u0019\u0010'\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b&\u0010\fR\u0019\u0010*\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010\n\u001a\u0004\b)\u0010\fR\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00103\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010/R\u0017\u00106\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R\u0017\u0010<\u001a\u0002078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010?\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b=\u0010\u0019\u001a\u0004\b>\u0010\u001bR\u0017\u0010E\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010H\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bF\u0010\u0019\u001a\u0004\bG\u0010\u001bR\u0017\u0010N\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010Q\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bO\u0010K\u001a\u0004\bP\u0010MR\u0017\u0010T\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bR\u0010K\u001a\u0004\bS\u0010MR\u0017\u0010Z\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010]\u001a\u00020I8\u0006¢\u0006\f\n\u0004\b[\u0010K\u001a\u0004\b\\\u0010MR\u0017\u0010`\u001a\u00020U8\u0006¢\u0006\f\n\u0004\b^\u0010W\u001a\u0004\b_\u0010YR\u0017\u0010c\u001a\u00020U8\u0006¢\u0006\f\n\u0004\ba\u0010W\u001a\u0004\bb\u0010YR\u0019\u0010f\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bd\u0010\u0013\u001a\u0004\be\u0010\u0015R\u0017\u0010i\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bg\u0010K\u001a\u0004\bh\u0010MR\u0017\u0010l\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bj\u0010K\u001a\u0004\bk\u0010MR\u0017\u0010o\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bm\u0010K\u001a\u0004\bn\u0010MR\u0017\u0010r\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bp\u0010W\u001a\u0004\bq\u0010YR\u0017\u0010u\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bs\u0010K\u001a\u0004\bt\u0010MR\u0017\u0010x\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bv\u0010W\u001a\u0004\bw\u0010YR\u0017\u0010{\u001a\u00020U8\u0006¢\u0006\f\n\u0004\by\u0010W\u001a\u0004\bz\u0010YR\u001c\u0010\u007f\u001a\u0004\u0018\u00010\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b}\u0010~\u001a\u0004\b|\u0010\fR\u0013\u0010\u0081\u0001\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u001b¨\u0006\u0083\u0001"}, d2 = {"Lcom/crazymaple/eventtracking/EventTrackingConfig;", "", "Landroidx/room/RoomDatabase;", "a", "Landroidx/room/RoomDatabase;", "getRoomDatabase", "()Landroidx/room/RoomDatabase;", "roomDatabase", "", "b", "Ljava/lang/String;", "getNormalTableName", "()Ljava/lang/String;", "normalTableName", "c", "getPerformanceTableName", "performanceTableName", "Lcom/crazymaple/eventtracking/EventUploader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/crazymaple/eventtracking/EventUploader;", "getUploader", "()Lcom/crazymaple/eventtracking/EventUploader;", "uploader", "", "e", "Z", "isAPMStyle", "()Z", "Lcom/crazymaple/eventtracking/ApmUploadFormat;", "f", "Lcom/crazymaple/eventtracking/ApmUploadFormat;", "getApmUploadFormat", "()Lcom/crazymaple/eventtracking/ApmUploadFormat;", "apmUploadFormat", "g", "getAppId", "appId", "h", "getApmKeyId", "apmKeyId", "i", "getApmSecret", "apmSecret", "Lcom/crazymaple/eventtracking/CommonPropertiesProvider;", "j", "Lcom/crazymaple/eventtracking/CommonPropertiesProvider;", "getCommonPropertiesProvider", "()Lcom/crazymaple/eventtracking/CommonPropertiesProvider;", "commonPropertiesProvider", CampaignEx.JSON_KEY_AD_K, "getNormalCommonPropertiesProvider", "normalCommonPropertiesProvider", "l", "getPerformanceCommonPropertiesProvider", "performanceCommonPropertiesProvider", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "m", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "getLogger", "()Lcom/crazymaple/eventtracking/EventTrackingLogger;", "logger", "n", "getLoggingEnabled", "loggingEnabled", "Ljava/util/concurrent/Executor;", "o", "Ljava/util/concurrent/Executor;", "getCallbackExecutor", "()Ljava/util/concurrent/Executor;", "callbackExecutor", "p", "getAutoFlushInitiallyEnabled", "autoFlushInitiallyEnabled", "", CampaignEx.JSON_KEY_AD_Q, "I", "getBatchSize", "()I", "batchSize", "r", "getMaxBatchRounds", "maxBatchRounds", "s", "getMaxImmediateConcurrency", "maxImmediateConcurrency", "", "t", "J", "getFlushIntervalMillis", "()J", "flushIntervalMillis", "u", "getRetryCount", "retryCount", "v", "getRetryIntervalMillis", "retryIntervalMillis", "w", "getCallTimeoutMillis", "callTimeoutMillis", "x", "getPerformanceUploader", "performanceUploader", "y", "getPerformanceBatchSize", "performanceBatchSize", "z", "getPerformanceMaxBatchRounds", "performanceMaxBatchRounds", INetworkDiagnosis.DNS_TYPE_IPv4, "getPerformanceMaxImmediateConcurrency", "performanceMaxImmediateConcurrency", "B", "getPerformanceFlushIntervalMillis", "performanceFlushIntervalMillis", "C", "getPerformanceRetryCount", "performanceRetryCount", "D", "getPerformanceRetryIntervalMillis", "performanceRetryIntervalMillis", "E", "getPerformanceCallTimeoutMillis", "performanceCallTimeoutMillis", "getApmAppId", "getApmAppId$annotations", "()V", "apmAppId", "getPerformanceEnabled", "performanceEnabled", "Builder", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EventTrackingConfig {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final int performanceMaxImmediateConcurrency;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final long performanceFlushIntervalMillis;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final int performanceRetryCount;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final long performanceRetryIntervalMillis;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long performanceCallTimeoutMillis;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RoomDatabase roomDatabase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String normalTableName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String performanceTableName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final EventUploader uploader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isAPMStyle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ApmUploadFormat apmUploadFormat;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String appId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final String apmKeyId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final String apmSecret;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final CommonPropertiesProvider commonPropertiesProvider;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final CommonPropertiesProvider normalCommonPropertiesProvider;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final CommonPropertiesProvider performanceCommonPropertiesProvider;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final EventTrackingLogger logger;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean loggingEnabled;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Executor callbackExecutor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final boolean autoFlushInitiallyEnabled;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final int batchSize;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int maxBatchRounds;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final int maxImmediateConcurrency;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final long flushIntervalMillis;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final int retryCount;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final long retryIntervalMillis;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final long callTimeoutMillis;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final EventUploader performanceUploader;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final int performanceBatchSize;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final int performanceMaxBatchRounds;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nJ\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001d¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\u001fJ\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u0013J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b)\u0010\u0013J\u0015\u0010+\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b-\u0010,J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b.\u0010,J\u0015\u00100\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b2\u0010,J\u0015\u00103\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020/¢\u0006\u0004\b3\u00101J\u0015\u00104\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020/¢\u0006\u0004\b4\u00101J\u0015\u00105\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eJ\u0015\u00106\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b6\u0010\nJ\u0015\u00107\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b7\u0010\nJ\u0015\u00108\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b8\u0010,J\u0015\u00109\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b9\u0010,J\u0015\u0010:\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b:\u0010,J\u0015\u0010;\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020/¢\u0006\u0004\b;\u00101J\u0015\u0010<\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020*¢\u0006\u0004\b<\u0010,J\u0015\u0010=\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020/¢\u0006\u0004\b=\u00101J\u0015\u0010>\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020/¢\u0006\u0004\b>\u00101J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "", "<init>", "()V", "Landroidx/room/RoomDatabase;", "value", "setRoomDatabase", "(Landroidx/room/RoomDatabase;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "", "setNormalTableName", "(Ljava/lang/String;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setPerformanceTableName", "Lcom/crazymaple/eventtracking/EventUploader;", "setUploader", "(Lcom/crazymaple/eventtracking/EventUploader;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setEndpoint", "setV2ApiKey", "", "setIsAPMStyle", "(Z)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "Lcom/crazymaple/eventtracking/ApmUploadFormat;", "setApmUploadFormat", "(Lcom/crazymaple/eventtracking/ApmUploadFormat;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setAppId", "setApmKeyId", "setApmSecret", "Lcom/crazymaple/eventtracking/HeadersProvider;", "setHeadersProvider", "(Lcom/crazymaple/eventtracking/HeadersProvider;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "Lcom/crazymaple/eventtracking/CommonPropertiesProvider;", "setCommonPropertiesProvider", "(Lcom/crazymaple/eventtracking/CommonPropertiesProvider;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setNormalCommonPropertiesProvider", "setPerformanceCommonPropertiesProvider", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "setLogger", "(Lcom/crazymaple/eventtracking/EventTrackingLogger;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setLoggingEnabled", "Ljava/util/concurrent/Executor;", "setCallbackExecutor", "(Ljava/util/concurrent/Executor;)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setAutoFlushInitiallyEnabled", "", "setBatchSize", "(I)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setMaxBatchRounds", "setMaxImmediateConcurrency", "", "setFlushIntervalMillis", "(J)Lcom/crazymaple/eventtracking/EventTrackingConfig$Builder;", "setRetryCount", "setRetryIntervalMillis", "setCallTimeoutMillis", "setPerformanceUploader", "setPerformanceEndpoint", "setPerformanceV2ApiKey", "setPerformanceBatchSize", "setPerformanceMaxBatchRounds", "setPerformanceMaxImmediateConcurrency", "setPerformanceFlushIntervalMillis", "setPerformanceRetryCount", "setPerformanceRetryIntervalMillis", "setPerformanceCallTimeoutMillis", "Lcom/crazymaple/eventtracking/EventTrackingConfig;", "build", "()Lcom/crazymaple/eventtracking/EventTrackingConfig;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public static final Regex K = new Regex("[A-Za-z_][A-Za-z0-9_]*");
        public EventUploader A;
        public String B;
        public String C;
        public int D;
        public int E;
        public int F;
        public long G;
        public int H;
        public long I;
        public long J;
        public RoomDatabase a;
        public EventUploader d;
        public String e;
        public String f;
        public boolean g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f757i;
        public String j;
        public String k;
        public CommonPropertiesProvider m;
        public CommonPropertiesProvider n;
        public CommonPropertiesProvider o;
        public EventTrackingLogger p;
        public boolean q;
        public Executor r;
        public boolean s;
        public int t;
        public int u;
        public int v;
        public long w;
        public int x;
        public long y;
        public long z;
        public String b = DynamicRoomEventStore.PAYLOAD_COLUMN;
        public String c = "PERFORMANCE_PARAMS";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ApmUploadFormat f756h = ApmUploadFormat.JSON;
        public HeadersProvider l = HeadersProvider.EMPTY;

        public Builder() {
            CommonPropertiesProvider commonPropertiesProvider = CommonPropertiesProvider.EMPTY;
            this.m = commonPropertiesProvider;
            this.n = commonPropertiesProvider;
            this.o = commonPropertiesProvider;
            this.p = EventTrackingLogger.NONE;
            this.r = new sx(3);
            this.s = true;
            this.t = 30;
            this.u = 4;
            this.v = 2;
            this.w = 15000L;
            this.x = 1;
            this.y = 1000L;
            this.z = 15000L;
            this.D = 20;
            this.E = 4;
            this.F = 2;
            this.G = 58000L;
            this.H = 1;
            this.I = 1500L;
            this.J = 15000L;
        }

        public static String a(String str, String str2) {
            String string = StringsKt.x0(str).toString();
            Regex regex = K;
            if (regex.matches(string)) {
                return string;
            }
            StringBuilder sbS = ij6.s(str2, " must match ");
            sbS.append(regex.getPattern());
            throw new IllegalArgumentException(sbS.toString().toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v0, types: [com.crazymaple.eventtracking.EventUploader] */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v3 */
        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v6 */
        @NotNull
        public final EventTrackingConfig build() {
            EventTrackingConfig eventTrackingConfig;
            String string;
            String string2;
            String string3;
            EventUploader eventUploaderCreateNormal$module_event_tracking_release$default;
            RoomDatabase roomDatabase = this.a;
            if (roomDatabase == null) {
                j2b.h("roomDatabase is required");
                return null;
            }
            String strA = a(this.b, "normalTableName");
            String strA2 = a(this.c, "performanceTableName");
            if (kotlin.text.d.q(strA, strA2, true)) {
                zg0.p("normalTableName and performanceTableName must be different");
                return null;
            }
            if (this.t <= 0) {
                zg0.p("batchSize must be positive");
                return null;
            }
            if (this.u <= 0) {
                zg0.p("maxBatchRounds must be positive");
                return null;
            }
            if (this.v <= 0) {
                zg0.p("maxImmediateConcurrency must be positive");
                return null;
            }
            if (this.w < 0) {
                zg0.p("flushIntervalMillis must be non-negative");
                return null;
            }
            if (this.x < 0) {
                zg0.p("retryCount must be non-negative");
                return null;
            }
            if (this.y < 0) {
                zg0.p("retryIntervalMillis must be non-negative");
                return null;
            }
            if (this.z <= 0) {
                zg0.p("callTimeoutMillis must be positive");
                return null;
            }
            if (this.D <= 0) {
                zg0.p("performanceBatchSize must be positive");
                return null;
            }
            if (this.E <= 0) {
                zg0.p("performanceMaxBatchRounds must be positive");
                return null;
            }
            if (this.F <= 0) {
                zg0.p("performanceMaxImmediateConcurrency must be positive");
                return null;
            }
            if (this.G < 0) {
                zg0.p("performanceFlushIntervalMillis must be non-negative");
                return null;
            }
            if (this.H < 0) {
                zg0.p("performanceRetryCount must be non-negative");
                return null;
            }
            if (this.I < 0) {
                zg0.p("performanceRetryIntervalMillis must be non-negative");
                return null;
            }
            if (this.J <= 0) {
                zg0.p("performanceCallTimeoutMillis must be positive");
                return null;
            }
            EventUploader eventUploader = this.d;
            if (eventUploader == null) {
                String str = this.e;
                if (str != null) {
                    if (this.g) {
                        String str2 = this.f757i;
                        String string4 = str2 != null ? StringsKt.x0(str2).toString() : null;
                        String str3 = string4 == null ? "" : string4;
                        String str4 = this.j;
                        String string5 = str4 != null ? StringsKt.x0(str4).toString() : null;
                        String str5 = string5 == null ? "" : string5;
                        String str6 = this.k;
                        String string6 = str6 != null ? StringsKt.x0(str6).toString() : null;
                        String str7 = string6 == null ? "" : string6;
                        if (str3.length() <= 0) {
                            j2b.h("appId is required when using the default APM uploader");
                            return null;
                        }
                        if (str5.length() <= 0) {
                            j2b.h("apmKeyId is required when using the default APM uploader");
                            return null;
                        }
                        if (str7.length() <= 0) {
                            j2b.h("apmSecret is required when using the default APM uploader");
                            return null;
                        }
                        HeadersProvider headersProvider = this.l;
                        if (headersProvider == HeadersProvider.EMPTY) {
                            j2b.h("headersProvider is required when using the default APM uploader");
                            return null;
                        }
                        eventTrackingConfig = null;
                        eventUploaderCreateNormal$module_event_tracking_release$default = ApmOkHttpEventUploader.Companion.createNormal$module_event_tracking_release$default(ApmOkHttpEventUploader.INSTANCE, str, str3, str5, str7, this.f756h, headersProvider, this.p, this.q, new UploadRetryPolicy(this.x, this.y, this.z, null, null, 24, null), null, 512, null);
                    } else {
                        eventTrackingConfig = null;
                        String str8 = this.f;
                        String string7 = str8 != null ? StringsKt.x0(str8).toString() : null;
                        String str9 = string7 == null ? "" : string7;
                        if (str9.length() <= 0) {
                            j2b.h("v2ApiKey is required when using the default v2 uploader");
                            return null;
                        }
                        eventUploaderCreateNormal$module_event_tracking_release$default = OkHttpEventUploader.Companion.createNormal$module_event_tracking_release$default(OkHttpEventUploader.INSTANCE, str, str9, this.l, this.p, this.q, new UploadRetryPolicy(this.x, this.y, this.z, null, null, 24, null), null, 64, null);
                    }
                    eventUploader = eventUploaderCreateNormal$module_event_tracking_release$default;
                } else {
                    roomDatabase = roomDatabase;
                    strA = strA;
                    eventTrackingConfig = null;
                    eventUploader = null;
                }
                if (eventUploader == null) {
                    j2b.h("An uploader or endpoint is required");
                    return eventTrackingConfig;
                }
            } else {
                roomDatabase = roomDatabase;
                strA = strA;
                eventTrackingConfig = null;
            }
            Object objCreatePerformance$module_event_tracking_release$default = this.A;
            if (objCreatePerformance$module_event_tracking_release$default == null) {
                String str10 = this.B;
                if (str10 != null) {
                    String str11 = this.C;
                    Object string8 = str11 != null ? StringsKt.x0(str11).toString() : eventTrackingConfig;
                    ?? r9 = string8 == null ? "" : string8;
                    if (r9.length() <= 0) {
                        j2b.h("performanceV2ApiKey is required when using the default performance uploader");
                        return eventTrackingConfig;
                    }
                    objCreatePerformance$module_event_tracking_release$default = OkHttpEventUploader.Companion.createPerformance$module_event_tracking_release$default(OkHttpEventUploader.INSTANCE, str10, r9, this.l, this.p, this.q, new UploadRetryPolicy(this.H, this.I, this.J, null, null, 24, null), null, 64, null);
                } else {
                    objCreatePerformance$module_event_tracking_release$default = eventTrackingConfig;
                }
            }
            EventUploader eventUploader2 = eventUploader;
            boolean z = this.g;
            ApmUploadFormat apmUploadFormat = this.f756h;
            String str12 = this.f757i;
            ?? r7 = (str12 == null || (string3 = StringsKt.x0(str12).toString()) == null || string3.length() <= 0) ? eventTrackingConfig : string3;
            String str13 = this.j;
            ?? r8 = (str13 == null || (string2 = StringsKt.x0(str13).toString()) == null || string2.length() <= 0) ? eventTrackingConfig : string2;
            String str14 = this.k;
            return new EventTrackingConfig(roomDatabase, strA, strA2, eventUploader2, z, apmUploadFormat, r7, r8, (str14 == null || (string = StringsKt.x0(str14).toString()) == null || string.length() <= 0) ? eventTrackingConfig : string, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, objCreatePerformance$module_event_tracking_release$default, this.D, this.E, this.F, this.G, this.H, this.I, this.J, null);
        }

        @NotNull
        public final Builder setApmKeyId(@NotNull String value) {
            value.getClass();
            this.j = value;
            return this;
        }

        @NotNull
        public final Builder setApmSecret(@NotNull String value) {
            value.getClass();
            this.k = value;
            return this;
        }

        @NotNull
        public final Builder setApmUploadFormat(@NotNull ApmUploadFormat value) {
            value.getClass();
            this.f756h = value;
            return this;
        }

        @NotNull
        public final Builder setAppId(@NotNull String value) {
            value.getClass();
            this.f757i = value;
            return this;
        }

        @NotNull
        public final Builder setAutoFlushInitiallyEnabled(boolean value) {
            this.s = value;
            return this;
        }

        @NotNull
        public final Builder setBatchSize(int value) {
            this.t = value;
            return this;
        }

        @NotNull
        public final Builder setCallTimeoutMillis(long value) {
            this.z = value;
            return this;
        }

        @NotNull
        public final Builder setCallbackExecutor(@NotNull Executor value) {
            value.getClass();
            this.r = value;
            return this;
        }

        @NotNull
        public final Builder setCommonPropertiesProvider(@NotNull CommonPropertiesProvider value) {
            value.getClass();
            this.m = value;
            return this;
        }

        @NotNull
        public final Builder setEndpoint(@NotNull String value) {
            value.getClass();
            this.e = value;
            return this;
        }

        @NotNull
        public final Builder setFlushIntervalMillis(long value) {
            this.w = value;
            return this;
        }

        @NotNull
        public final Builder setHeadersProvider(@NotNull HeadersProvider value) {
            value.getClass();
            this.l = value;
            return this;
        }

        @NotNull
        public final Builder setIsAPMStyle(boolean value) {
            this.g = value;
            return this;
        }

        @NotNull
        public final Builder setLogger(@NotNull EventTrackingLogger value) {
            value.getClass();
            this.p = value;
            return this;
        }

        @NotNull
        public final Builder setLoggingEnabled(boolean value) {
            this.q = value;
            return this;
        }

        @NotNull
        public final Builder setMaxBatchRounds(int value) {
            this.u = value;
            return this;
        }

        @NotNull
        public final Builder setMaxImmediateConcurrency(int value) {
            this.v = value;
            return this;
        }

        @NotNull
        public final Builder setNormalCommonPropertiesProvider(@NotNull CommonPropertiesProvider value) {
            value.getClass();
            this.n = value;
            return this;
        }

        @NotNull
        public final Builder setNormalTableName(@NotNull String value) {
            value.getClass();
            this.b = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceBatchSize(int value) {
            this.D = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceCallTimeoutMillis(long value) {
            this.J = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceCommonPropertiesProvider(@NotNull CommonPropertiesProvider value) {
            value.getClass();
            this.o = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceEndpoint(@NotNull String value) {
            value.getClass();
            this.B = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceFlushIntervalMillis(long value) {
            this.G = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceMaxBatchRounds(int value) {
            this.E = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceMaxImmediateConcurrency(int value) {
            this.F = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceRetryCount(int value) {
            this.H = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceRetryIntervalMillis(long value) {
            this.I = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceTableName(@NotNull String value) {
            value.getClass();
            this.c = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceUploader(@NotNull EventUploader value) {
            value.getClass();
            this.A = value;
            return this;
        }

        @NotNull
        public final Builder setPerformanceV2ApiKey(@NotNull String value) {
            value.getClass();
            this.C = value;
            return this;
        }

        @NotNull
        public final Builder setRetryCount(int value) {
            this.x = value;
            return this;
        }

        @NotNull
        public final Builder setRetryIntervalMillis(long value) {
            this.y = value;
            return this;
        }

        @NotNull
        public final Builder setRoomDatabase(@NotNull RoomDatabase value) {
            value.getClass();
            this.a = value;
            return this;
        }

        @NotNull
        public final Builder setUploader(@NotNull EventUploader value) {
            value.getClass();
            this.d = value;
            return this;
        }

        @NotNull
        public final Builder setV2ApiKey(@NotNull String value) {
            value.getClass();
            this.f = value;
            return this;
        }
    }

    public EventTrackingConfig(RoomDatabase roomDatabase, String str, String str2, EventUploader eventUploader, boolean z, ApmUploadFormat apmUploadFormat, String str3, String str4, String str5, CommonPropertiesProvider commonPropertiesProvider, CommonPropertiesProvider commonPropertiesProvider2, CommonPropertiesProvider commonPropertiesProvider3, EventTrackingLogger eventTrackingLogger, boolean z2, Executor executor, boolean z3, int i2, int i3, int i4, long j, int i5, long j2, long j3, EventUploader eventUploader2, int i6, int i7, int i8, long j4, int i9, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this.roomDatabase = roomDatabase;
        this.normalTableName = str;
        this.performanceTableName = str2;
        this.uploader = eventUploader;
        this.isAPMStyle = z;
        this.apmUploadFormat = apmUploadFormat;
        this.appId = str3;
        this.apmKeyId = str4;
        this.apmSecret = str5;
        this.commonPropertiesProvider = commonPropertiesProvider;
        this.normalCommonPropertiesProvider = commonPropertiesProvider2;
        this.performanceCommonPropertiesProvider = commonPropertiesProvider3;
        this.logger = eventTrackingLogger;
        this.loggingEnabled = z2;
        this.callbackExecutor = executor;
        this.autoFlushInitiallyEnabled = z3;
        this.batchSize = i2;
        this.maxBatchRounds = i3;
        this.maxImmediateConcurrency = i4;
        this.flushIntervalMillis = j;
        this.retryCount = i5;
        this.retryIntervalMillis = j2;
        this.callTimeoutMillis = j3;
        this.performanceUploader = eventUploader2;
        this.performanceBatchSize = i6;
        this.performanceMaxBatchRounds = i7;
        this.performanceMaxImmediateConcurrency = i8;
        this.performanceFlushIntervalMillis = j4;
        this.performanceRetryCount = i9;
        this.performanceRetryIntervalMillis = j5;
        this.performanceCallTimeoutMillis = j6;
    }

    @Nullable
    /* JADX INFO: renamed from: getApmAppId, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final String getApmKeyId() {
        return this.apmKeyId;
    }

    @Nullable
    public final String getApmSecret() {
        return this.apmSecret;
    }

    @NotNull
    public final ApmUploadFormat getApmUploadFormat() {
        return this.apmUploadFormat;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    public final boolean getAutoFlushInitiallyEnabled() {
        return this.autoFlushInitiallyEnabled;
    }

    public final int getBatchSize() {
        return this.batchSize;
    }

    public final long getCallTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    @NotNull
    public final Executor getCallbackExecutor() {
        return this.callbackExecutor;
    }

    @NotNull
    public final CommonPropertiesProvider getCommonPropertiesProvider() {
        return this.commonPropertiesProvider;
    }

    public final long getFlushIntervalMillis() {
        return this.flushIntervalMillis;
    }

    @NotNull
    public final EventTrackingLogger getLogger() {
        return this.logger;
    }

    public final boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    public final int getMaxBatchRounds() {
        return this.maxBatchRounds;
    }

    public final int getMaxImmediateConcurrency() {
        return this.maxImmediateConcurrency;
    }

    @NotNull
    public final CommonPropertiesProvider getNormalCommonPropertiesProvider() {
        return this.normalCommonPropertiesProvider;
    }

    @NotNull
    public final String getNormalTableName() {
        return this.normalTableName;
    }

    public final int getPerformanceBatchSize() {
        return this.performanceBatchSize;
    }

    public final long getPerformanceCallTimeoutMillis() {
        return this.performanceCallTimeoutMillis;
    }

    @NotNull
    public final CommonPropertiesProvider getPerformanceCommonPropertiesProvider() {
        return this.performanceCommonPropertiesProvider;
    }

    public final boolean getPerformanceEnabled() {
        return this.performanceUploader != null;
    }

    public final long getPerformanceFlushIntervalMillis() {
        return this.performanceFlushIntervalMillis;
    }

    public final int getPerformanceMaxBatchRounds() {
        return this.performanceMaxBatchRounds;
    }

    public final int getPerformanceMaxImmediateConcurrency() {
        return this.performanceMaxImmediateConcurrency;
    }

    public final int getPerformanceRetryCount() {
        return this.performanceRetryCount;
    }

    public final long getPerformanceRetryIntervalMillis() {
        return this.performanceRetryIntervalMillis;
    }

    @NotNull
    public final String getPerformanceTableName() {
        return this.performanceTableName;
    }

    @Nullable
    public final EventUploader getPerformanceUploader() {
        return this.performanceUploader;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public final long getRetryIntervalMillis() {
        return this.retryIntervalMillis;
    }

    @NotNull
    public final RoomDatabase getRoomDatabase() {
        return this.roomDatabase;
    }

    @NotNull
    public final EventUploader getUploader() {
        return this.uploader;
    }

    /* JADX INFO: renamed from: isAPMStyle, reason: from getter */
    public final boolean getIsAPMStyle() {
        return this.isAPMStyle;
    }

    @ff2
    public static /* synthetic */ void getApmAppId$annotations() {
    }
}
