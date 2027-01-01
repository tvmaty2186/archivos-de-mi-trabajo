package io.bidmachine.analytics;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJKeyValueStorageKt;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.abc;
import defpackage.ae3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.oz;
import defpackage.px8;
import defpackage.rv;
import defpackage.ws1;
import defpackage.y02;
import io.bidmachine.analytics.internal.p009h.e;
import java.util.Map;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\r\u0010\u0013J\u0017\u0010\r\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0013J-\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u001a0\u001a2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 R!\u0010&\u001a\u00020!8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b\r\u0010\"\u0012\u0004\b%\u0010\u0003\u001a\u0004\b#\u0010$R$\u0010+\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*R$\u00102\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lio/bidmachine/analytics/BidMachineAnalytics;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "initialize", "(Landroid/content/Context;)V", "b", "", "outPublicKey", "Lio/bidmachine/analytics/internal/b/a;", "a", "([B)Lio/bidmachine/analytics/internal/b/a;", "Lio/bidmachine/analytics/AnalyticsConfig;", "analyticsConfig", "Lio/bidmachine/analytics/ConfigureListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Landroid/content/Context;Lio/bidmachine/analytics/AnalyticsConfig;Lio/bidmachine/analytics/ConfigureListener;)V", "Lio/bidmachine/analytics/internal/a/a;", "(Landroid/content/Context;)Lio/bidmachine/analytics/internal/a/a;", "configure", "(Landroid/content/Context;Lio/bidmachine/analytics/AnalyticsConfig;)V", "", "typeId", "", "", "getImpData", "(I)Ljava/util/Map;", TJKeyValueStorageKt.KEY, "getProperty", "(Ljava/lang/String;)Ljava/lang/Object;", "Lws1;", "Lkotlin/Lazy;", "getScope$bidmachine_android_sdk_j_3_8_0", "()Lws1;", "getScope$bidmachine_android_sdk_j_3_8_0$annotations", Keys.WebAuth.QUERY_SCOPE, "<set-?>", "Ljava/lang/String;", "getSessionId$bidmachine_android_sdk_j_3_8_0", "()Ljava/lang/String;", "sessionId", "c", "Lio/bidmachine/analytics/internal/b/a;", "getEncryptionManager$bidmachine_android_sdk_j_3_8_0", "()Lio/bidmachine/analytics/internal/b/a;", "setEncryptionManager$bidmachine_android_sdk_j_3_8_0", "(Lio/bidmachine/analytics/internal/b/a;)V", "encryptionManager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lio/bidmachine/analytics/internal/a/a;", "analyticsContext", "bidmachine-android-sdk_j_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BidMachineAnalytics {
    public static final BidMachineAnalytics INSTANCE = new BidMachineAnalytics();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private static final Lazy scope = kotlin.a.b(b.a);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static String sessionId = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static io.bidmachine.analytics.internal.p003b.a encryptionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static io.bidmachine.analytics.internal.p002a.a analyticsContext;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ AnalyticsConfig c;
        final /* synthetic */ String d;
        final /* synthetic */ Context e;
        final /* synthetic */ ConfigureListener f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AnalyticsConfig analyticsConfig, String str, Context context, ConfigureListener configureListener, Continuation continuation) {
            super(2, continuation);
            this.c = analyticsConfig;
            this.d = str;
            this.e = context;
            this.f = configureListener;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.c, this.d, this.e, this.f, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objH;
            Object objH2;
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            AnalyticsConfig analyticsConfig = this.c;
            try {
                px8 px8Var = Result.Companion;
                BidMachineAnalytics bidMachineAnalytics = BidMachineAnalytics.INSTANCE;
                bidMachineAnalytics.setEncryptionManager$bidmachine_android_sdk_j_3_8_0(bidMachineAnalytics.a(Base64.decode(analyticsConfig.getBpk(), 2)));
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m813isSuccessimpl(objH)) {
            }
            Result.m809exceptionOrNullimpl(objH);
            try {
                BidMachineAnalytics.INSTANCE.a(this.e, this.c, this.f);
                objH2 = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                objH2 = y02.h(th2);
            }
            if (Result.m813isSuccessimpl(objH2)) {
            }
            Result.m809exceptionOrNullimpl(objH2);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ws1 invoke() {
            return abc.b(f.plus(rv.b(), new ae3(Executors.newSingleThreadExecutor())));
        }
    }

    private BidMachineAnalytics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final io.bidmachine.analytics.internal.p003b.a a(byte[] outPublicKey) {
        io.bidmachine.analytics.internal.p004c.a aVar = new io.bidmachine.analytics.internal.p004c.a();
        return new io.bidmachine.analytics.internal.p003b.a(aVar, new io.bidmachine.analytics.internal.p005d.a(outPublicKey, aVar.getName(), null, false, 12, null));
    }

    private final void b(Context context) {
        e.a.d(a(context));
    }

    public static final void initialize(Context context) {
        e.a.c(INSTANCE.a(context));
    }

    public final void configure(Context context, AnalyticsConfig analyticsConfig, ConfigureListener listener) {
        String sessionId2 = analyticsConfig.getSessionId();
        sessionId = sessionId2;
        initialize(context);
        b(context);
        ki1.C(getScope$bidmachine_android_sdk_j_3_8_0(), null, null, new a(analyticsConfig, sessionId2, context.getApplicationContext(), listener, null), 3);
    }

    public final io.bidmachine.analytics.internal.p003b.a getEncryptionManager$bidmachine_android_sdk_j_3_8_0() {
        return encryptionManager;
    }

    public final Map<String, Map<String, Object>> getImpData(int typeId) {
        io.bidmachine.analytics.internal.p008g.a aVar = (io.bidmachine.analytics.internal.p008g.a) oz.B(typeId, io.bidmachine.analytics.internal.p008g.a.values());
        return aVar == null ? kotlin.collections.b.d() : e.a.a(aVar);
    }

    public final Object getProperty(String key) {
        return e.a.a(key);
    }

    public final ws1 getScope$bidmachine_android_sdk_j_3_8_0() {
        return (ws1) scope.getValue();
    }

    public final String getSessionId$bidmachine_android_sdk_j_3_8_0() {
        return sessionId;
    }

    public final void setEncryptionManager$bidmachine_android_sdk_j_3_8_0(io.bidmachine.analytics.internal.p003b.a aVar) {
        encryptionManager = aVar;
    }

    public static /* synthetic */ void getScope$bidmachine_android_sdk_j_3_8_0$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, AnalyticsConfig analyticsConfig, ConfigureListener listener) {
        io.bidmachine.analytics.internal.p002a.a aVarA = a(context);
        io.bidmachine.analytics.internal.z.a.a.a(aVarA, analyticsConfig);
        e.a.a(aVarA, analyticsConfig);
        if (listener != null) {
            listener.onConfigured();
        }
    }

    private final synchronized io.bidmachine.analytics.internal.p002a.a a(Context context) {
        io.bidmachine.analytics.internal.p002a.a aVar;
        aVar = analyticsContext;
        if (aVar == null) {
            aVar = new io.bidmachine.analytics.internal.p002a.a(context);
            analyticsContext = aVar;
        }
        return aVar;
    }

    public final void configure(Context context, AnalyticsConfig analyticsConfig) {
        configure(context, analyticsConfig, null);
    }
}
