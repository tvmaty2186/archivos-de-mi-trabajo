package com.crazymaple.common.base;

import android.app.Application;
import android.app.KeyguardManager;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Log;
import com.crazymaple.im.config.CmImConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.R;
import defpackage.abc;
import defpackage.cx8;
import defpackage.j2b;
import defpackage.ks1;
import defpackage.l8c;
import defpackage.lj1;
import defpackage.m55;
import defpackage.my5;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pq1;
import defpackage.px8;
import defpackage.py9;
import defpackage.qr;
import defpackage.u82;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.y02;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0013\u0010!\u001a\u00020\u0014*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0011\"\u0004\b6\u00107R\"\u00108\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00104\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u00107R\u0014\u0010:\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010$R\u0014\u0010;\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010$R\u0014\u0010<\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010$R\u0014\u0010=\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010$R\"\u0010>\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010$\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010AR\u001b\u0010E\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\u000eR\u001a\u0010F\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bG\u0010\u001aR\u001a\u0010H\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\bH\u0010$\u001a\u0004\bI\u0010\u001aR\u001a\u0010J\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\bJ\u0010$\u001a\u0004\bK\u0010\u001aR\"\u0010L\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010$\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u0010AR\"\u0010O\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010$\u001a\u0004\bP\u0010\u001a\"\u0004\bQ\u0010AR\"\u0010R\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010$\u001a\u0004\bS\u0010\u001a\"\u0004\bT\u0010AR\"\u0010U\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010.\u001a\u0004\bV\u00100\"\u0004\bW\u00102R\"\u0010X\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u00104\u001a\u0004\bY\u0010\u0011\"\u0004\bZ\u00107R\"\u0010[\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010$\u001a\u0004\b\\\u0010\u001a\"\u0004\b]\u0010AR\"\u0010^\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010$\u001a\u0004\b_\u0010\u001a\"\u0004\b`\u0010AR\"\u0010a\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010$\u001a\u0004\bb\u0010\u001a\"\u0004\bc\u0010AR\"\u0010d\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010$\u001a\u0004\be\u0010\u001a\"\u0004\bf\u0010AR\"\u0010g\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u00104\u001a\u0004\bg\u0010\u0011\"\u0004\bh\u00107R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\bp\u0010$R\u0014\u0010q\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\bq\u0010$R\"\u0010r\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u00104\u001a\u0004\br\u0010\u0011\"\u0004\bs\u00107R(\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00140t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u001d\u0010\u007f\u001a\u0004\u0018\u00010{8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b|\u0010C\u001a\u0004\b}\u0010~R \u0010\u0082\u0001\u001a\u0004\u0018\u00010{8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010C\u001a\u0005\b\u0081\u0001\u0010~R \u0010\u0085\u0001\u001a\u0004\u0018\u00010{8FX\u0086\u0084\u0002¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010C\u001a\u0005\b\u0084\u0001\u0010~¨\u0006\u0086\u0001"}, d2 = {"Lcom/crazymaple/common/base/AppConfig;", "", "<init>", "()V", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "", "init", "(Landroid/app/Application;)V", "getApplication", "()Landroid/app/Application;", "openDebug", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "", "isKeyguardLocked", "()Z", "isScreenOn", "Ljava/util/concurrent/CompletableFuture;", "", "getChannelFuture", "()Ljava/util/concurrent/CompletableFuture;", "getThirdPartChannel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getThirdPartChannelNoncoroutine", "()Ljava/lang/String;", "getOppoChannelAsync", "getTclChannelAsync", "getHonorChannelAsync", "getTclChannel", "getOppoChannel", "Lkotlin/String$Companion;", "getHonorChannel", "(Lpy9;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "", "density", "F", "getDensity", "()F", "setDensity", "(F)V", "", "densityDpi", "I", "getDensityDpi", "()I", "setDensityDpi", "(I)V", CmImConfig.ENV_DEBUG, "Z", "getDebug", "setDebug", "(Z)V", "isInitApp", "setInitApp", "TAG_BACK_TO_PUSH_WORKER", "TAG_BACK_TO_REPORT_WORKER", "SP_KEY_APP_BACKGROUND_ENTER_TIME", "TAG_HONOR_CHANNEL_KEY", "launchPath", "getLaunchPath", "setLaunchPath", "(Ljava/lang/String;)V", "instanceHandler$delegate", "Lkotlin/Lazy;", "getInstanceHandler", "instanceHandler", "CMS_SDK", "getCMS_SDK", "ALIBABA_SDK", "getALIBABA_SDK", "ALIBABA_SDK_MULTI", "getALIBABA_SDK_MULTI", "playerSdk", "getPlayerSdk", "setPlayerSdk", "cacheDir", "getCacheDir", "setCacheDir", "lastProductId", "getLastProductId", "setLastProductId", "initAliPlayerSDK", "getInitAliPlayerSDK", "setInitAliPlayerSDK", "initTTVPlayerSDK", "getInitTTVPlayerSDK", "setInitTTVPlayerSDK", "playerEngine", "getPlayerEngine", "setPlayerEngine", "aliPlayerEngineVersion", "getAliPlayerEngineVersion", "setAliPlayerEngineVersion", "volcanoPlayerEngineVersion", "getVolcanoPlayerEngineVersion", "setVolcanoPlayerEngineVersion", "playerEngineVersion", "getPlayerEngineVersion", "setPlayerEngineVersion", "isKeyguardLockedOrScreenOffToBackstage", "setKeyguardLockedOrScreenOffToBackstage", "Landroid/app/Application;", "Landroid/app/KeyguardManager;", "keyguardManager", "Landroid/app/KeyguardManager;", "Landroid/os/PowerManager;", "powerManager", "Landroid/os/PowerManager;", "OPTIONS_PANEL_TAG", "ACTION_SPLASH", "isShowVipFreeToast", "setShowVipFreeToast", "", "hasShowedVipToastBookList", "Ljava/util/List;", "getHasShowedVipToastBookList", "()Ljava/util/List;", "setHasShowedVipToastBookList", "(Ljava/util/List;)V", "Landroid/graphics/Typeface;", "mBoldTypeface$delegate", "getMBoldTypeface", "()Landroid/graphics/Typeface;", "mBoldTypeface", "mRegularTypeface$delegate", "getMRegularTypeface", "mRegularTypeface", "mMediumTypeface$delegate", "getMMediumTypeface", "mMediumTypeface", "common_base"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppConfig {

    @NotNull
    public static final String ACTION_SPLASH = "com.newleaf.app.android.victor.action.SPLASH";

    @NotNull
    public static final String OPTIONS_PANEL_TAG = "optionsPanel";

    @NotNull
    public static final String SP_KEY_APP_BACKGROUND_ENTER_TIME = "sp_key_app_background_enter_time";

    @NotNull
    public static final String TAG = "Kiss";

    @NotNull
    public static final String TAG_BACK_TO_PUSH_WORKER = "tag_back_to_push_worker";

    @NotNull
    public static final String TAG_BACK_TO_REPORT_WORKER = "tag_back_to_report_worker";

    @NotNull
    public static final String TAG_HONOR_CHANNEL_KEY = "ro.channel.com.newleaf.app";

    @Nullable
    private static Application application;
    private static boolean debug;
    private static float density;
    private static int densityDpi;
    private static volatile int initAliPlayerSDK;
    private static boolean initTTVPlayerSDK;
    private static boolean isInitApp;
    private static boolean isKeyguardLockedOrScreenOffToBackstage;
    private static boolean isShowVipFreeToast;

    @Nullable
    private static KeyguardManager keyguardManager;

    @Nullable
    private static PowerManager powerManager;

    @NotNull
    public static final AppConfig INSTANCE = new AppConfig();

    @NotNull
    private static String launchPath = "";

    /* JADX INFO: renamed from: instanceHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy instanceHandler = a.b(new qr(5));

    @NotNull
    private static final String CMS_SDK = "Local";

    @NotNull
    private static final String ALIBABA_SDK = "Ali";

    @NotNull
    private static final String ALIBABA_SDK_MULTI = "Ali_multi";

    @NotNull
    private static String playerSdk = "Ali";

    @NotNull
    private static String cacheDir = "";

    @NotNull
    private static String lastProductId = "";

    @NotNull
    private static String playerEngine = "Ali";

    @NotNull
    private static String aliPlayerEngineVersion = "6.15.0";

    @NotNull
    private static String volcanoPlayerEngineVersion = "1.39.300.3";

    @NotNull
    private static String playerEngineVersion = "6.15.0";

    @NotNull
    private static List<String> hasShowedVipToastBookList = new ArrayList();

    /* JADX INFO: renamed from: mBoldTypeface$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy mBoldTypeface = a.b(new qr(6));

    /* JADX INFO: renamed from: mRegularTypeface$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy mRegularTypeface = a.b(new qr(7));

    /* JADX INFO: renamed from: mMediumTypeface$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy mMediumTypeface = a.b(new qr(8));

    /* JADX INFO: renamed from: com.crazymaple.common.base.AppConfig$getChannelFuture$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.crazymaple.common.base.AppConfig$getChannelFuture$1", f = "AppConfig.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AppConfig appConfig = AppConfig.INSTANCE;
            this.label = 1;
            Object thirdPartChannel = appConfig.getThirdPartChannel(this);
            return thirdPartChannel == coroutine_suspended ? coroutine_suspended : thirdPartChannel;
        }
    }

    /* JADX INFO: renamed from: com.crazymaple.common.base.AppConfig$getThirdPartChannel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.crazymaple.common.base.AppConfig", f = "AppConfig.kt", i = {1, 2, 3, 4, 5, 6}, l = {146, 157, 157, 158, 158, 159, 159}, m = "getThirdPartChannel", n = {"deferred", "deferred", "deferred", "deferred", "deferred", "deferred"}, nl = {156, 157, 158, 158, 159, 159, 160}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0"}, v = 2)
    public static final class C06091 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06091(Continuation<? super C06091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppConfig.this.getThirdPartChannel(this);
        }
    }

    private AppConfig() {
    }

    private final String getHonorChannel(py9 py9Var) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object objInvoke = cls.getDeclaredMethod("get", String.class).invoke(cls, TAG_HONOR_CHANNEL_KEY);
            objInvoke.getClass();
            objH = Result.m806constructorimpl((String) objInvoke);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            Log.e(TAG, "read honor channel error " + thM809exceptionOrNullimpl);
            objH = "";
        }
        return (String) objH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getHonorChannelAsync() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(getHonorChannel(py9.a));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "";
        }
        return (String) objH;
    }

    private final String getOppoChannel() {
        try {
            File file = new File("/data/etc/appchannel/cms.txt");
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[8];
                    fileInputStream.read(bArr);
                    String str = new String(bArr, Charsets.UTF_8);
                    fileInputStream.close();
                    return str;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e("oppo campaign", message);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getOppoChannelAsync() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(getOppoChannel());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "";
        }
        return (String) objH;
    }

    private final String getTclChannel() {
        try {
            File file = new File("/system/etc/ReelShort.prop");
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[8];
                    fileInputStream.read(bArr);
                    String str = new String(bArr, Charsets.UTF_8);
                    fileInputStream.close();
                    return str;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            Log.e("tcl campaign", message);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTclChannelAsync() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(getTclChannel());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "";
        }
        return (String) objH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler instanceHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface mBoldTypeface_delegate$lambda$0() {
        return cx8.b(R.font.noto_sans_0, INSTANCE.getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface mMediumTypeface_delegate$lambda$0() {
        return cx8.b(R.font.noto_sans_1, INSTANCE.getApplication());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface mRegularTypeface_delegate$lambda$0() {
        return cx8.b(R.font.noto_sans_2, INSTANCE.getApplication());
    }

    @NotNull
    public final String getALIBABA_SDK() {
        return ALIBABA_SDK;
    }

    @NotNull
    public final String getALIBABA_SDK_MULTI() {
        return ALIBABA_SDK_MULTI;
    }

    @NotNull
    public final String getAliPlayerEngineVersion() {
        return aliPlayerEngineVersion;
    }

    @NotNull
    public final Application getApplication() {
        Application application2 = application;
        if (application2 != null) {
            application2.getClass();
            return application2;
        }
        my5.h("Please init in Application#onCreate first.");
        return null;
    }

    @NotNull
    public final String getCMS_SDK() {
        return CMS_SDK;
    }

    @NotNull
    public final String getCacheDir() {
        return cacheDir;
    }

    @NotNull
    public final CompletableFuture<String> getChannelFuture() {
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(u82.b);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        if (coroutineStart.isLazy()) {
            throw new IllegalArgumentException((coroutineStart + " start is not supported").toString());
        }
        CoroutineContext coroutineContextB = ks1.b(uq1VarB, emptyCoroutineContext);
        CompletableFuture<String> completableFuture = new CompletableFuture<>();
        lj1 lj1Var = new lj1(coroutineContextB, completableFuture);
        completableFuture.handle((BiFunction<? super String, Throwable, ? extends U>) lj1Var);
        coroutineStart.invoke(anonymousClass1, lj1Var, lj1Var);
        return completableFuture;
    }

    public final boolean getDebug() {
        return debug;
    }

    public final float getDensity() {
        return density;
    }

    public final int getDensityDpi() {
        return densityDpi;
    }

    @NotNull
    public final List<String> getHasShowedVipToastBookList() {
        return hasShowedVipToastBookList;
    }

    public final int getInitAliPlayerSDK() {
        return initAliPlayerSDK;
    }

    public final boolean getInitTTVPlayerSDK() {
        return initTTVPlayerSDK;
    }

    @NotNull
    public final Handler getInstanceHandler() {
        return (Handler) instanceHandler.getValue();
    }

    @NotNull
    public final String getLastProductId() {
        return lastProductId;
    }

    @NotNull
    public final String getLaunchPath() {
        return launchPath;
    }

    @Nullable
    public final Typeface getMBoldTypeface() {
        return (Typeface) mBoldTypeface.getValue();
    }

    @Nullable
    public final Typeface getMMediumTypeface() {
        return (Typeface) mMediumTypeface.getValue();
    }

    @Nullable
    public final Typeface getMRegularTypeface() {
        return (Typeface) mRegularTypeface.getValue();
    }

    @Nullable
    public final Handler getMainHandler() {
        return getInstanceHandler();
    }

    @NotNull
    public final String getPlayerEngine() {
        return playerEngine;
    }

    @NotNull
    public final String getPlayerEngineVersion() {
        return playerEngineVersion;
    }

    @NotNull
    public final String getPlayerSdk() {
        return playerSdk;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008e A[PHI: r1 r7
      0x008e: PHI (r1v3 java.util.List) = (r1v2 java.util.List), (r1v7 java.util.List) binds: [B:23:0x008a, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r7v8 java.lang.Object) = (r7v7 java.lang.Object), (r7v1 java.lang.Object) binds: [B:23:0x008a, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8 A[PHI: r1 r7
      0x00c8: PHI (r1v8 java.util.List) = (r1v3 java.util.List), (r1v12 java.util.List) binds: [B:38:0x00c5, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r7v19 java.lang.Object) = (r7v12 java.lang.Object), (r7v1 java.lang.Object) binds: [B:38:0x00c5, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x0101 A[PHI: r1 r7
      0x0101: PHI (r1v13 java.util.List) = (r1v8 java.util.List), (r1v17 java.util.List) binds: [B:53:0x00fe, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0101: PHI (r7v30 java.lang.Object) = (r7v23 java.lang.Object), (r7v1 java.lang.Object) binds: [B:53:0x00fe, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        if (r7 == r8) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e6, code lost:
    
        if (r7 == r8) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011f, code lost:
    
        if (r7 == r8) goto L62;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getThirdPartChannel(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.common.base.AppConfig.getThirdPartChannel(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final String getThirdPartChannelNoncoroutine() {
        try {
            String oppoChannelAsync = getOppoChannelAsync();
            String tclChannelAsync = getTclChannelAsync();
            String honorChannelAsync = getHonorChannelAsync();
            if (oppoChannelAsync != null && oppoChannelAsync.length() != 0) {
                return oppoChannelAsync;
            }
            if (tclChannelAsync != null && tclChannelAsync.length() != 0) {
                return tclChannelAsync;
            }
            return (honorChannelAsync == null || honorChannelAsync.length() == 0) ? "" : honorChannelAsync;
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final String getVolcanoPlayerEngineVersion() {
        return volcanoPlayerEngineVersion;
    }

    public final void init(@NotNull Application application2) {
        application2.getClass();
        application = application2;
    }

    public final boolean isInitApp() {
        return isInitApp;
    }

    public final boolean isKeyguardLocked() {
        if (keyguardManager == null) {
            Application application2 = application;
            application2.getClass();
            keyguardManager = (KeyguardManager) pq1.getSystemService(application2, KeyguardManager.class);
        }
        KeyguardManager keyguardManager2 = keyguardManager;
        if (keyguardManager2 != null) {
            return keyguardManager2.isKeyguardLocked();
        }
        return false;
    }

    public final boolean isKeyguardLockedOrScreenOffToBackstage() {
        return isKeyguardLockedOrScreenOffToBackstage;
    }

    public final boolean isScreenOn() {
        if (powerManager == null) {
            Application application2 = application;
            application2.getClass();
            powerManager = (PowerManager) pq1.getSystemService(application2, PowerManager.class);
        }
        PowerManager powerManager2 = powerManager;
        if (powerManager2 != null) {
            return powerManager2.isInteractive();
        }
        return false;
    }

    public final boolean isShowVipFreeToast() {
        return isShowVipFreeToast;
    }

    public final void openDebug() {
        debug = true;
    }

    public final void setAliPlayerEngineVersion(@NotNull String str) {
        str.getClass();
        aliPlayerEngineVersion = str;
    }

    public final void setCacheDir(@NotNull String str) {
        str.getClass();
        cacheDir = str;
    }

    public final void setDebug(boolean z) {
        debug = z;
    }

    public final void setDensity(float f) {
        density = f;
    }

    public final void setDensityDpi(int i2) {
        densityDpi = i2;
    }

    public final void setHasShowedVipToastBookList(@NotNull List<String> list) {
        list.getClass();
        hasShowedVipToastBookList = list;
    }

    public final void setInitAliPlayerSDK(int i2) {
        initAliPlayerSDK = i2;
    }

    public final void setInitApp(boolean z) {
        isInitApp = z;
    }

    public final void setInitTTVPlayerSDK(boolean z) {
        initTTVPlayerSDK = z;
    }

    public final void setKeyguardLockedOrScreenOffToBackstage(boolean z) {
        isKeyguardLockedOrScreenOffToBackstage = z;
    }

    public final void setLastProductId(@NotNull String str) {
        str.getClass();
        lastProductId = str;
    }

    public final void setLaunchPath(@NotNull String str) {
        str.getClass();
        launchPath = str;
    }

    public final void setPlayerEngine(@NotNull String str) {
        str.getClass();
        playerEngine = str;
    }

    public final void setPlayerEngineVersion(@NotNull String str) {
        str.getClass();
        playerEngineVersion = str;
    }

    public final void setPlayerSdk(@NotNull String str) {
        str.getClass();
        playerSdk = str;
    }

    public final void setShowVipFreeToast(boolean z) {
        isShowVipFreeToast = z;
    }

    public final void setVolcanoPlayerEngineVersion(@NotNull String str) {
        str.getClass();
        volcanoPlayerEngineVersion = str;
    }
}
