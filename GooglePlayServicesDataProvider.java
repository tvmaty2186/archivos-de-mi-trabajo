package io.adjoe.utils;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.fq;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.JoeLoggerExtKt;
import io.adjoe.logger.LogConfig;
import io.adjoe.logger.LogConfigKt;
import io.adjoe.logger.LogTag;
import io.adjoe.storage.Storage;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u001a"}, d2 = {"Lio/adjoe/utils/GooglePlayServicesDataProvider;", "", "Landroid/content/Context;", "context", "Lio/adjoe/storage/Storage;", "storage", "Lio/adjoe/executor/JoExecutorScope;", "exec", "Lio/adjoe/logger/LogConfig;", "logConfig", "<init>", "(Landroid/content/Context;Lio/adjoe/storage/Storage;Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/logger/LogConfig;)V", "", "forced", "Lio/adjoe/utils/Time;", "timeout", "", "refreshAdvertisingId", "(ZLio/adjoe/utils/Time;)V", "", "getCachedAdvertisingId", "()Ljava/lang/String;", "getAdvertisingId", "(Lio/adjoe/utils/Time;)Ljava/lang/String;", "fetchAdvertisingId", "Companion", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GooglePlayServicesDataProvider {
    public static final Time g = TimeKt.seconds(3);
    public final Context a;
    public final Storage b;
    public final JoExecutorScope c;
    public final LogConfig d;
    public volatile String e;
    public boolean f;

    public GooglePlayServicesDataProvider(@NotNull Context context, @NotNull Storage storage, @NotNull JoExecutorScope joExecutorScope, @Nullable LogConfig logConfig) {
        context.getClass();
        storage.getClass();
        joExecutorScope.getClass();
        this.a = context;
        this.b = storage;
        this.c = joExecutorScope;
        this.d = logConfig;
        this.e = storage.get("io.adjoe.GOOGLE_ADVERTISER_ID");
    }

    public static final String access$retrieveAdvertisingId(final GooglePlayServicesDataProvider googlePlayServicesDataProvider) {
        final String id;
        JoeLogger logger;
        LogConfig logConfig = googlePlayServicesDataProvider.d;
        LogTag[] logTagArr = new LogTag[0];
        EmptyList emptyList = EmptyList.INSTANCE;
        try {
            JoeLogger.Log logTrace = LogConfigKt.trace(logConfig, "Requesting GPS ad id");
            if (logTrace != null) {
                logTrace.log();
            }
            id = AdvertisingIdClient.getAdvertisingIdInfo(googlePlayServicesDataProvider.a).getId();
        } catch (Exception e) {
            if (logConfig != null && (logger = logConfig.getLogger()) != null) {
                fq fqVar = new fq();
                fqVar.c(logTagArr);
                LogTag logTag = logConfig.getLogTag();
                ArrayList arrayList = fqVar.a;
                arrayList.add(logTag);
                JoeLoggerExtKt.logErrorIfNotIgnored(logger, e, emptyList, (LogTag[]) arrayList.toArray(new LogTag[arrayList.size()]));
            }
            id = null;
        }
        if (id == null) {
            return null;
        }
        JoeLogger.Log logTrace2 = LogConfigKt.trace(googlePlayServicesDataProvider.d, "Received GPS ad id");
        if (logTrace2 != null) {
            logTrace2.withData(new Pair("NewValue", id));
            logTrace2.log();
        }
        googlePlayServicesDataProvider.c.cpu(new Function0<Unit>() { // from class: io.adjoe.utils.GooglePlayServicesDataProvider$retrieveAdvertisingId$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m682invoke() {
                GooglePlayServicesDataProvider.access$setAdvertisingId(this.a, id);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m682invoke();
                return Unit.a;
            }
        });
        return id;
    }

    public static final void access$setAdvertisingId(GooglePlayServicesDataProvider googlePlayServicesDataProvider, String str) {
        if (str == null) {
            googlePlayServicesDataProvider.getClass();
        } else {
            googlePlayServicesDataProvider.b.set("io.adjoe.GOOGLE_ADVERTISER_ID", str);
            googlePlayServicesDataProvider.e = str;
        }
    }

    public static /* synthetic */ String fetchAdvertisingId$default(GooglePlayServicesDataProvider googlePlayServicesDataProvider, Time time, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            time = g;
        }
        return googlePlayServicesDataProvider.fetchAdvertisingId(time);
    }

    public static /* synthetic */ String getAdvertisingId$default(GooglePlayServicesDataProvider googlePlayServicesDataProvider, Time time, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            time = g;
        }
        return googlePlayServicesDataProvider.getAdvertisingId(time);
    }

    public static /* synthetic */ void refreshAdvertisingId$default(GooglePlayServicesDataProvider googlePlayServicesDataProvider, boolean z, Time time, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            time = g;
        }
        googlePlayServicesDataProvider.refreshAdvertisingId(z, time);
    }

    @Nullable
    public final String fetchAdvertisingId(@NotNull Time timeout) {
        timeout.getClass();
        Object objM663ioWithTimeoutBlocking0E7RQCE$default = JoExecutorScope.m663ioWithTimeoutBlocking0E7RQCE$default(this.c, timeout, false, new Function0<String>() { // from class: io.adjoe.utils.GooglePlayServicesDataProvider.fetchAdvertisingId.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                return GooglePlayServicesDataProvider.access$retrieveAdvertisingId(GooglePlayServicesDataProvider.this);
            }
        }, 2, null);
        if (Result.m812isFailureimpl(objM663ioWithTimeoutBlocking0E7RQCE$default)) {
            objM663ioWithTimeoutBlocking0E7RQCE$default = null;
        }
        return (String) objM663ioWithTimeoutBlocking0E7RQCE$default;
    }

    @Nullable
    public final String getAdvertisingId(@NotNull Time timeout) {
        timeout.getClass();
        String str = this.e;
        return str == null ? fetchAdvertisingId(timeout) : str;
    }

    @Nullable
    /* JADX INFO: renamed from: getCachedAdvertisingId, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void refreshAdvertisingId(boolean forced, @NotNull Time timeout) {
        timeout.getClass();
        if (!this.f || forced) {
            this.f = true;
            JoeLogger.Log logTrace = LogConfigKt.trace(this.d, "Refreshing advertising id");
            if (logTrace != null) {
                logTrace.log();
            }
            JoExecutorScope.ioWithTimeout$default(this.c, timeout, false, null, new Function0<Unit>() { // from class: io.adjoe.utils.GooglePlayServicesDataProvider.refreshAdvertisingId.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m681invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m681invoke() {
                    GooglePlayServicesDataProvider.access$retrieveAdvertisingId(GooglePlayServicesDataProvider.this);
                }
            }, 6, null);
        }
    }

    public /* synthetic */ GooglePlayServicesDataProvider(Context context, Storage storage, JoExecutorScope joExecutorScope, LogConfig logConfig, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, storage, joExecutorScope, (i2 & 8) != 0 ? null : logConfig);
    }
}
