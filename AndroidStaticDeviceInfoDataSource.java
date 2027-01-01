package com.unity3d.ads.core.data.datasource;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.SystemClock;
import android.os.ext.SdkExtensions;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.webkit.WebSettings;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.domain.ShouldUseLazyStaticDeviceInfo;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.core.utils.GetExternalStorageDirKt;
import com.unity3d.ads.core.utils.GetMemoryValueFromStringKt;
import com.unity3d.ads.datastore.ByteStringStoreOuterClass;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.AdvertisingId;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.OpenAdvertisingId;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.preferences.AndroidPreferences;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd1;
import defpackage.f1;
import defpackage.ff2;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.l8c;
import defpackage.m55;
import defpackage.m96;
import defpackage.mq5;
import defpackage.qh1;
import defpackage.rv;
import gatewayprotocol.v1.StaticDeviceInfoKt;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.UUID;
import javax.security.auth.x500.X500Principal;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u008b\u00012\u00020\u0001:\u0002\u008b\u0001BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010/\u001a\u00020 H\u0016J\b\u00100\u001a\u00020%H\u0016J\b\u00101\u001a\u00020%H\u0016J\b\u00102\u001a\u00020 H\u0016J\u001c\u00103\u001a\u00020\u00172\f\u00104\u001a\b\u0012\u0004\u0012\u00020 05H\u0096@¢\u0006\u0002\u00106J\b\u00107\u001a\u00020\u0017H\u0016J\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020 H\u0016J\b\u0010=\u001a\u00020 H\u0016J\b\u0010>\u001a\u00020 H\u0016J\b\u0010?\u001a\u00020;H\u0002J\u0006\u0010@\u001a\u00020 J\b\u0010A\u001a\u00020 H\u0002J\u0006\u0010B\u001a\u00020CJ\u000e\u0010D\u001a\u00020 H\u0096@¢\u0006\u0002\u0010EJ\b\u0010H\u001a\u00020%H\u0016J\u0010\u0010I\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0002\u0010EJ\u0010\u0010J\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0002\u0010EJ\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020;H\u0002J\b\u0010N\u001a\u00020;H\u0002J\b\u0010O\u001a\u00020;H\u0002J\b\u0010P\u001a\u00020CH\u0002J\u0010\u0010Q\u001a\u00020C2\u0006\u0010R\u001a\u00020 H\u0002J\b\u0010S\u001a\u00020 H\u0003J\u0006\u0010T\u001a\u00020 J\u0006\u0010U\u001a\u00020 J\u0006\u0010V\u001a\u00020 J\u0006\u0010W\u001a\u00020 J\u0006\u0010X\u001a\u00020 J\u0006\u0010Y\u001a\u00020 J\u0006\u0010Z\u001a\u00020 J\u0006\u0010[\u001a\u00020 J\b\u0010\\\u001a\u00020 H\u0002J\b\u0010]\u001a\u00020 H\u0003J\f\u0010^\u001a\b\u0012\u0004\u0012\u00020 05J\f\u0010_\u001a\b\u0012\u0004\u0012\u00020`05J\b\u0010a\u001a\u00020 H\u0002J\b\u0010b\u001a\u00020%H\u0002J\b\u0010c\u001a\u00020%H\u0002J\u0010\u0010d\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0002\u0010EJ\b\u0010e\u001a\u0004\u0018\u00010 J\b\u0010f\u001a\u0004\u0018\u00010 J\u000e\u0010g\u001a\b\u0012\u0004\u0012\u00020 05H\u0002J\u000e\u0010h\u001a\b\u0012\u0004\u0012\u00020 0iH\u0003J\b\u0010j\u001a\u00020 H\u0002J\b\u0010k\u001a\u00020;H\u0002J\u001e\u0010l\u001a\b\u0012\u0004\u0012\u00020 052\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u00020 05H\u0002J\b\u0010m\u001a\u00020%H\u0002J\b\u0010n\u001a\u00020 H\u0002J\b\u0010o\u001a\u00020CH\u0002J\b\u0010p\u001a\u00020 H\u0002J\b\u0010q\u001a\u00020 H\u0002J\u0006\u0010r\u001a\u00020%J\u0010\u0010s\u001a\u00020%2\u0006\u0010t\u001a\u00020uH\u0002J\u0010\u0010v\u001a\u00020%2\b\u0010w\u001a\u0004\u0018\u00010xJ\u0012\u0010y\u001a\u00020%2\b\u0010w\u001a\u0004\u0018\u00010xH\u0002J\u000e\u0010z\u001a\b\u0012\u0004\u0012\u00020 05H\u0002J\b\u0010{\u001a\u00020 H\u0016J\b\u0010|\u001a\u00020 H\u0002J\b\u0010}\u001a\u00020CH\u0002J\b\u0010~\u001a\u00020;H\u0002J\u0006\u0010\u007f\u001a\u00020CJ\u0007\u0010\u0080\u0001\u001a\u00020CJ\u001b\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u0001052\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010 H\u0002J\u001e\u0010\u0084\u0001\u001a\u00020C2\b\u0010\u0085\u0001\u001a\u00030\u0082\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010 H\u0002J\u0013\u0010\u0086\u0001\u001a\u00020C2\b\u0010\u0085\u0001\u001a\u00030\u0082\u0001H\u0003J\u001e\u0010\u0087\u0001\u001a\u00020C2\b\u0010\u0085\u0001\u001a\u00030\u0082\u00012\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010 H\u0002J\u0013\u0010\u0088\u0001\u001a\u00020C2\b\u0010\u0085\u0001\u001a\u00030\u0082\u0001H\u0003J\t\u0010\u0089\u0001\u001a\u00020;H\u0002J\t\u0010\u008a\u0001\u001a\u00020 H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b!\u0010\"R\u001b\u0010$\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001b\u001a\u0004\b&\u0010'R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b*\u0010'R\u001b\u0010,\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001b\u001a\u0004\b-\u0010\"R\u0016\u0010F\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\"¨\u0006\u008c\u0001"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidStaticDeviceInfoDataSource;", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "context", "Landroid/content/Context;", "glInfoStore", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "analyticsDataSource", "Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;", "storeDataSource", "Lcom/unity3d/ads/core/data/datasource/StoreDataSource;", "unityBootConfigDataSource", "Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;", "logger", "Lcom/unity3d/ads/core/log/Logger;", "shouldUseLazyStaticDeviceInfo", "Lcom/unity3d/ads/core/domain/ShouldUseLazyStaticDeviceInfo;", "<init>", "(Landroid/content/Context;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;Lcom/unity3d/ads/core/data/datasource/StoreDataSource;Lcom/unity3d/ads/core/data/datasource/UnityBootConfigDataSource;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/ShouldUseLazyStaticDeviceInfo;)V", "getContext", "()Landroid/content/Context;", "DEBUG_CERT", "Ljavax/security/auth/x500/X500Principal;", "baseStaticDeviceInfo", "Lgatewayprotocol/v1/StaticDeviceInfoOuterClass$StaticDeviceInfo;", "getBaseStaticDeviceInfo", "()Lgatewayprotocol/v1/StaticDeviceInfoOuterClass$StaticDeviceInfo;", "baseStaticDeviceInfo$delegate", "Lkotlin/Lazy;", "fetchMutex", "Lkotlinx/coroutines/sync/Mutex;", "enrichedStaticDeviceInfo", "cachedAppVersion", "", "getCachedAppVersion", "()Ljava/lang/String;", "cachedAppVersion$delegate", "cachedDiskSpace", "", "getCachedDiskSpace", "()J", "cachedDiskSpace$delegate", "cachedRamMemory", "getCachedRamMemory", "cachedRamMemory$delegate", "cachedInstaller", "getCachedInstaller", "cachedInstaller$delegate", "getBundleVersion", "getTotalDiskSpace", "getTotalRamMemory", "getInstallSource", "fetch", "additionalStores", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCached", "fetchAndroidStaticDeviceInfo", "Lgatewayprotocol/v1/StaticDeviceInfoOuterClass$StaticDeviceInfo$Android;", "getApiLevel", "", "getOsVersion", "getManufacturer", "getModel", "getScreenLayout", "getAdvertisingTrackingId", "getOpenAdvertisingTrackingId", "isLimitOpenAdTrackingEnabled", "", "getIdfi", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "analyticsUserId", "getAnalyticsUserId", "getSystemBootTime", "getAuid", "getUnityBuildGuid", "getDisplayMetricDensity", "", "getScreenDensity", "getScreenWidth", "getScreenHeight", "isRooted", "searchPathForBinary", "binary", "getCertificateFingerprint", "getBoard", "getBootloader", "getBrand", "getDisplay", "getDevice", "getHardware", "getHost", "getProduct", "getFingerprint", "getInstallerPackageName", "getSupportedAbis", "getSensorList", "Landroid/hardware/Sensor;", "getCPUModel", "getCPUCount", "getJvmMaxMemory", "getGPUModel", "getBuildId", "getBuildVersionIncremental", "getOldAbiList", "getNewAbiList", "Ljava/util/ArrayList;", "getWebViewUserAgent", "getVersionCode", "getStores", "getAppStartTime", "getVersionName", "isTestMode", "getPlatform", "getGameId", "getTotalMemory", "getMemoryInfo", "infoType", "Lcom/unity3d/services/core/device/Device$MemoryInfoType;", "getTotalSpace", "file", "Ljava/io/File;", "getTotalSpaceBytes", "getKeyboardLanguages", "getAppName", "getAppVersion", "isAppDebuggable", "getExtensionVersion", "hasX264Decoder", "hasX265Decoder", "selectAllDecodeCodecs", "Landroid/media/MediaCodecInfo;", "mimeType", "isHardwareAccelerated", "codecInfo", "isHardwareAcceleratedV29", "isSoftwareOnly", "isSoftwareOnlyV29", "getPhoneType", "getSimOperator", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidStaticDeviceInfoDataSource implements StaticDeviceInfoDataSource {

    @NotNull
    public static final String ALGORITHM_SHA1 = "SHA-1";

    @NotNull
    public static final String APP_VERSION_FAKE = "FakeVersionName";

    @NotNull
    public static final String BINARY_SU = "su";

    @NotNull
    public static final String CERTIFICATE_TYPE_X509 = "X.509";

    @NotNull
    public static final String ENVIRONMENT_VARIABLE_PATH = "PATH";

    @NotNull
    public static final String PLATFORM_ANDROID = "android";

    @NotNull
    public static final String STORE_GOOGLE = "google";

    @NotNull
    private final X500Principal DEBUG_CERT;

    @NotNull
    private final AnalyticsDataSource analyticsDataSource;

    /* JADX INFO: renamed from: baseStaticDeviceInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy baseStaticDeviceInfo;

    /* JADX INFO: renamed from: cachedAppVersion$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedAppVersion;

    /* JADX INFO: renamed from: cachedDiskSpace$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedDiskSpace;

    /* JADX INFO: renamed from: cachedInstaller$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedInstaller;

    /* JADX INFO: renamed from: cachedRamMemory$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedRamMemory;

    @NotNull
    private final Context context;

    @Nullable
    private volatile StaticDeviceInfoOuterClass.StaticDeviceInfo enrichedStaticDeviceInfo;

    @NotNull
    private final Mutex fetchMutex;

    @NotNull
    private final ByteStringDataSource glInfoStore;

    @NotNull
    private final Logger logger;

    @NotNull
    private final StoreDataSource storeDataSource;

    @NotNull
    private final UnityBootConfigDataSource unityBootConfigDataSource;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Device.MemoryInfoType.values().length];
            try {
                iArr[Device.MemoryInfoType.TOTAL_MEMORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Device.MemoryInfoType.FREE_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource", f = "AndroidStaticDeviceInfoDataSource.kt", i = {0, 0, 1, 1}, l = {914, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, m = "fetch", n = {"additionalStores", "$this$withLock_u24default$iv", "additionalStores", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStaticDeviceInfoDataSource.this.fetch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource$getGPUModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource", f = "AndroidStaticDeviceInfoDataSource.kt", i = {}, l = {536}, m = "getGPUModel", n = {}, s = {})
    public static final class C29071 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29071(Continuation<? super C29071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidStaticDeviceInfoDataSource.this.getGPUModel(this);
        }
    }

    public AndroidStaticDeviceInfoDataSource(@NotNull Context context, @NotNull ByteStringDataSource byteStringDataSource, @NotNull AnalyticsDataSource analyticsDataSource, @NotNull StoreDataSource storeDataSource, @NotNull UnityBootConfigDataSource unityBootConfigDataSource, @NotNull Logger logger, @NotNull ShouldUseLazyStaticDeviceInfo shouldUseLazyStaticDeviceInfo) {
        context.getClass();
        byteStringDataSource.getClass();
        analyticsDataSource.getClass();
        storeDataSource.getClass();
        unityBootConfigDataSource.getClass();
        logger.getClass();
        shouldUseLazyStaticDeviceInfo.getClass();
        this.context = context;
        this.glInfoStore = byteStringDataSource;
        this.analyticsDataSource = analyticsDataSource;
        this.storeDataSource = storeDataSource;
        this.unityBootConfigDataSource = unityBootConfigDataSource;
        this.logger = logger;
        this.DEBUG_CERT = new X500Principal("CN=Android Debug,O=Android,C=US");
        final int i2 = 0;
        this.baseStaticDeviceInfo = kotlin.a.b(new Function0(this) { // from class: gm
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jCachedDiskSpace_delegate$lambda$3;
                int i3 = i2;
                AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource = this.b;
                switch (i3) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(androidStaticDeviceInfoDataSource);
                    case 1:
                        return androidStaticDeviceInfoDataSource.getAppVersion();
                    case 2:
                        jCachedDiskSpace_delegate$lambda$3 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(androidStaticDeviceInfoDataSource);
                        break;
                    case 3:
                        jCachedDiskSpace_delegate$lambda$3 = androidStaticDeviceInfoDataSource.getTotalMemory();
                        break;
                    default:
                        return androidStaticDeviceInfoDataSource.getInstallerPackageName();
                }
                return Long.valueOf(jCachedDiskSpace_delegate$lambda$3);
            }
        });
        this.fetchMutex = rv.a();
        final int i3 = 1;
        this.cachedAppVersion = kotlin.a.b(new Function0(this) { // from class: gm
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jCachedDiskSpace_delegate$lambda$3;
                int i4 = i3;
                AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource = this.b;
                switch (i4) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(androidStaticDeviceInfoDataSource);
                    case 1:
                        return androidStaticDeviceInfoDataSource.getAppVersion();
                    case 2:
                        jCachedDiskSpace_delegate$lambda$3 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(androidStaticDeviceInfoDataSource);
                        break;
                    case 3:
                        jCachedDiskSpace_delegate$lambda$3 = androidStaticDeviceInfoDataSource.getTotalMemory();
                        break;
                    default:
                        return androidStaticDeviceInfoDataSource.getInstallerPackageName();
                }
                return Long.valueOf(jCachedDiskSpace_delegate$lambda$3);
            }
        });
        final int i4 = 2;
        this.cachedDiskSpace = kotlin.a.b(new Function0(this) { // from class: gm
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jCachedDiskSpace_delegate$lambda$3;
                int i5 = i4;
                AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource = this.b;
                switch (i5) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(androidStaticDeviceInfoDataSource);
                    case 1:
                        return androidStaticDeviceInfoDataSource.getAppVersion();
                    case 2:
                        jCachedDiskSpace_delegate$lambda$3 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(androidStaticDeviceInfoDataSource);
                        break;
                    case 3:
                        jCachedDiskSpace_delegate$lambda$3 = androidStaticDeviceInfoDataSource.getTotalMemory();
                        break;
                    default:
                        return androidStaticDeviceInfoDataSource.getInstallerPackageName();
                }
                return Long.valueOf(jCachedDiskSpace_delegate$lambda$3);
            }
        });
        final int i5 = 3;
        this.cachedRamMemory = kotlin.a.b(new Function0(this) { // from class: gm
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jCachedDiskSpace_delegate$lambda$3;
                int i6 = i5;
                AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource = this.b;
                switch (i6) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(androidStaticDeviceInfoDataSource);
                    case 1:
                        return androidStaticDeviceInfoDataSource.getAppVersion();
                    case 2:
                        jCachedDiskSpace_delegate$lambda$3 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(androidStaticDeviceInfoDataSource);
                        break;
                    case 3:
                        jCachedDiskSpace_delegate$lambda$3 = androidStaticDeviceInfoDataSource.getTotalMemory();
                        break;
                    default:
                        return androidStaticDeviceInfoDataSource.getInstallerPackageName();
                }
                return Long.valueOf(jCachedDiskSpace_delegate$lambda$3);
            }
        });
        final int i6 = 4;
        this.cachedInstaller = kotlin.a.b(new Function0(this) { // from class: gm
            public final /* synthetic */ AndroidStaticDeviceInfoDataSource b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                long jCachedDiskSpace_delegate$lambda$3;
                int i7 = i6;
                AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource = this.b;
                switch (i7) {
                    case 0:
                        return AndroidStaticDeviceInfoDataSource.baseStaticDeviceInfo_delegate$lambda$1(androidStaticDeviceInfoDataSource);
                    case 1:
                        return androidStaticDeviceInfoDataSource.getAppVersion();
                    case 2:
                        jCachedDiskSpace_delegate$lambda$3 = AndroidStaticDeviceInfoDataSource.cachedDiskSpace_delegate$lambda$3(androidStaticDeviceInfoDataSource);
                        break;
                    case 3:
                        jCachedDiskSpace_delegate$lambda$3 = androidStaticDeviceInfoDataSource.getTotalMemory();
                        break;
                    default:
                        return androidStaticDeviceInfoDataSource.getInstallerPackageName();
                }
                return Long.valueOf(jCachedDiskSpace_delegate$lambda$3);
            }
        });
        if (shouldUseLazyStaticDeviceInfo.invoke()) {
            return;
        }
        getBaseStaticDeviceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo_delegate$lambda$1(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        StaticDeviceInfoKt.Dsl.Companion companion = StaticDeviceInfoKt.Dsl.INSTANCE;
        StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builderNewBuilder = StaticDeviceInfoOuterClass.StaticDeviceInfo.newBuilder();
        builderNewBuilder.getClass();
        StaticDeviceInfoKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setBundleId(androidStaticDeviceInfoDataSource.getAppName());
        dsl_create.setBundleVersion(androidStaticDeviceInfoDataSource.getBundleVersion());
        dsl_create.setAppDebuggable(androidStaticDeviceInfoDataSource.isAppDebuggable());
        dsl_create.setRooted(androidStaticDeviceInfoDataSource.isRooted());
        dsl_create.setOsVersion(androidStaticDeviceInfoDataSource.getOsVersion());
        dsl_create.setDeviceMake(androidStaticDeviceInfoDataSource.getManufacturer());
        dsl_create.setDeviceModel(androidStaticDeviceInfoDataSource.getModel());
        dsl_create.setWebviewUa(androidStaticDeviceInfoDataSource.getWebViewUserAgent());
        dsl_create.setScreenDensity(androidStaticDeviceInfoDataSource.getScreenDensity());
        dsl_create.setScreenWidth(androidStaticDeviceInfoDataSource.getScreenWidth());
        dsl_create.setScreenHeight(androidStaticDeviceInfoDataSource.getScreenHeight());
        dsl_create.setScreenSize(androidStaticDeviceInfoDataSource.getScreenLayout());
        dsl_create.addAllStores(dsl_create.getStores(), getStores$default(androidStaticDeviceInfoDataSource, null, 1, null));
        dsl_create.setTotalDiskSpace(androidStaticDeviceInfoDataSource.getTotalDiskSpace());
        dsl_create.setTotalDiskSpaceBytes(androidStaticDeviceInfoDataSource.getTotalSpaceBytes(GetExternalStorageDirKt.getExternalStorageDir(androidStaticDeviceInfoDataSource.context)));
        dsl_create.addAllKeyboardLanguages(dsl_create.getKeyboardLanguages(), androidStaticDeviceInfoDataSource.getKeyboardLanguages());
        dsl_create.setTotalRamMemory(androidStaticDeviceInfoDataSource.getTotalRamMemory());
        dsl_create.setCpuModel(androidStaticDeviceInfoDataSource.getCPUModel());
        dsl_create.setCpuCount(androidStaticDeviceInfoDataSource.getCPUCount());
        dsl_create.setAndroid(androidStaticDeviceInfoDataSource.fetchAndroidStaticDeviceInfo());
        dsl_create.setMadeWithUnity(MadeWithUnityDetector.isMadeWithUnity());
        return dsl_create._build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long cachedDiskSpace_delegate$lambda$3(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource) {
        return androidStaticDeviceInfoDataSource.getTotalSpace(GetExternalStorageDirKt.getExternalStorageDir(androidStaticDeviceInfoDataSource.context));
    }

    private final StaticDeviceInfoOuterClass.StaticDeviceInfo.Android fetchAndroidStaticDeviceInfo() {
        StaticDeviceInfoKt staticDeviceInfoKt = StaticDeviceInfoKt.INSTANCE;
        StaticDeviceInfoKt.AndroidKt.Dsl.Companion companion = StaticDeviceInfoKt.AndroidKt.Dsl.INSTANCE;
        StaticDeviceInfoOuterClass.StaticDeviceInfo.Android.Builder builderNewBuilder = StaticDeviceInfoOuterClass.StaticDeviceInfo.Android.newBuilder();
        builderNewBuilder.getClass();
        StaticDeviceInfoKt.AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setApiLevel(getApiLevel());
        dsl_create.setVersionCode(getVersionCode());
        dsl_create.setAndroidFingerprint(getFingerprint());
        dsl_create.setAppInstaller(getInstallSource());
        dsl_create.setApkDeveloperSigningCertificateHash(getCertificateFingerprint());
        dsl_create.setBuildBoard(getBoard());
        dsl_create.setBuildBrand(getBrand());
        dsl_create.setBuildDevice(getDevice());
        dsl_create.setBuildDisplay(getDisplay());
        dsl_create.setBuildFingerprint(getFingerprint());
        dsl_create.setBuildHardware(getHardware());
        dsl_create.setBuildHost(getHost());
        dsl_create.setBuildBootloader(getBootloader());
        dsl_create.setBuildProduct(getProduct());
        dsl_create.setExtensionVersion(getExtensionVersion());
        String buildId = getBuildId();
        if (buildId != null) {
            dsl_create.setBuildId(buildId);
        }
        dsl_create.setPhoneType(getPhoneType());
        dsl_create.setSimOperator(getSimOperator());
        dsl_create.setJvmMaxMemory(getJvmMaxMemory());
        return dsl_create._build();
    }

    private final int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    private final long getAppStartTime() {
        return SdkProperties.getInitializationTimeEpoch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAppVersion() {
        String packageName = this.context.getPackageName();
        PackageManager packageManager = this.context.getPackageManager();
        try {
            String str = packageManager.getPackageInfo(packageName, 0).versionName == null ? APP_VERSION_FAKE : packageManager.getPackageInfo(packageName, 0).versionName;
            str.getClass();
            return str;
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.error("Error getting package info", e);
            return "";
        }
    }

    private final StaticDeviceInfoOuterClass.StaticDeviceInfo getBaseStaticDeviceInfo() {
        return (StaticDeviceInfoOuterClass.StaticDeviceInfo) this.baseStaticDeviceInfo.getValue();
    }

    private final long getCPUCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    private final String getCPUModel() throws IOException {
        if (Build.VERSION.SDK_INT >= 31) {
            String str = Build.SOC_MODEL;
            str.getClass();
            return str;
        }
        try {
            File file = new File("/proc/cpuinfo");
            Charset charset = Charsets.UTF_8;
            charset.getClass();
            ArrayList arrayList = new ArrayList();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
            try {
                for (String str2 : ki1.D(bufferedReader)) {
                    str2.getClass();
                    arrayList.add(str2);
                    Unit unit = Unit.a;
                }
                Unit unit2 = Unit.a;
                bufferedReader.close();
                return (String) CollectionsKt.V(arrayList);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException e) {
            this.logger.error("Error reading CPU model", e);
            return "";
        }
    }

    private final String getCachedAppVersion() {
        return (String) this.cachedAppVersion.getValue();
    }

    private final long getCachedDiskSpace() {
        return ((Number) this.cachedDiskSpace.getValue()).longValue();
    }

    private final String getCachedInstaller() {
        return (String) this.cachedInstaller.getValue();
    }

    private final long getCachedRamMemory() {
        return ((Number) this.cachedRamMemory.getValue()).longValue();
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    @ff2
    private final String getCertificateFingerprint() {
        try {
            Signature[] signatureArr = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 64).signatures;
            if (signatureArr == null) {
                return "";
            }
            if (signatureArr.length == 0) {
                return "";
            }
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()));
            certificateGenerateCertificate.getClass();
            String hexString = Utilities.toHexString(MessageDigest.getInstance(ALGORITHM_SHA1).digest(((X509Certificate) certificateGenerateCertificate).getEncoded()));
            hexString.getClass();
            return hexString;
        } catch (Exception e) {
            this.logger.error("Exception when signing certificate fingerprint", e);
            return "";
        }
    }

    private final float getDisplayMetricDensity() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return 0.0f;
        }
        return displayMetrics.density;
    }

    private final int getExtensionVersion() {
        if (Build.VERSION.SDK_INT >= 30) {
            return SdkExtensions.getExtensionVersion(30);
        }
        return -1;
    }

    private final String getFingerprint() {
        String str = Build.FINGERPRINT;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getGPUModel(Continuation<? super String> continuation) {
        C29071 c29071;
        if (continuation instanceof C29071) {
            c29071 = (C29071) continuation;
            int i2 = c29071.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29071.label = i2 - Integer.MIN_VALUE;
            } else {
                c29071 = new C29071(continuation);
            }
        } else {
            c29071 = new C29071(continuation);
        }
        Object obj = c29071.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29071.label;
        if (i3 == 0) {
            b.b(obj);
            ByteStringDataSource byteStringDataSource = this.glInfoStore;
            c29071.label = 1;
            obj = byteStringDataSource.get(c29071);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return ((ByteStringStoreOuterClass.ByteStringStore) obj).getData().toString(Charsets.UTF_8);
    }

    private final String getGameId() {
        String gameId = ClientProperties.getGameId();
        return gameId == null ? "" : gameId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ff2
    public final String getInstallerPackageName() {
        String installerPackageName = this.context.getPackageManager().getInstallerPackageName(this.context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    private final long getJvmMaxMemory() {
        return Runtime.getRuntime().maxMemory();
    }

    private final List<String> getKeyboardLanguages() {
        try {
            Object systemService = this.context.getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager == null) {
                return EmptyList.INSTANCE;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<InputMethodInfo> inputMethodList = inputMethodManager.getInputMethodList();
            inputMethodList.getClass();
            Iterator<T> it = inputMethodList.iterator();
            while (it.hasNext()) {
                List<InputMethodSubtype> enabledInputMethodSubtypeList = inputMethodManager.getEnabledInputMethodSubtypeList((InputMethodInfo) it.next(), true);
                enabledInputMethodSubtypeList.getClass();
                Iterator<T> it2 = enabledInputMethodSubtypeList.iterator();
                while (it2.hasNext()) {
                    String locale = ((InputMethodSubtype) it2.next()).getLocale();
                    locale.getClass();
                    if (locale.length() > 0) {
                        linkedHashSet.add(locale);
                    }
                }
            }
            return CollectionsKt.q0(linkedHashSet);
        } catch (Exception e) {
            this.logger.error("Error getting keyboard languages", e);
            return EmptyList.INSTANCE;
        }
    }

    private final long getMemoryInfo(Device.MemoryInfoType infoType) throws IOException {
        int i2 = WhenMappings.$EnumSwitchMapping$0[infoType.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2) {
                l2c.g();
                return 0L;
            }
        }
        String line = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO, "r");
            for (int i4 = 0; i4 < i3; i4++) {
                try {
                    line = randomAccessFile.readLine();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(randomAccessFile, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.a;
            randomAccessFile.close();
        } catch (FileNotFoundException e) {
            this.logger.error("Error reading memory info", e);
        }
        return GetMemoryValueFromStringKt.getMemoryValueFromString(line);
    }

    @TargetApi(21)
    private final ArrayList<String> getNewAbiList() {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArr = Build.SUPPORTED_ABIS;
        arrayList.addAll(cd1.i(Arrays.copyOf(strArr, strArr.length)));
        return arrayList;
    }

    private final List<String> getOldAbiList() {
        ArrayList arrayList = new ArrayList();
        String str = Build.CPU_ABI;
        str.getClass();
        arrayList.add(str);
        String str2 = Build.CPU_ABI2;
        str2.getClass();
        arrayList.add(str2);
        return arrayList;
    }

    private final String getOpenAdvertisingTrackingId() {
        String openAdvertisingTrackingId = OpenAdvertisingId.getOpenAdvertisingTrackingId();
        return openAdvertisingTrackingId == null ? "" : openAdvertisingTrackingId;
    }

    private final int getPhoneType() {
        Object systemService = this.context.getSystemService("phone");
        systemService.getClass();
        return ((TelephonyManager) systemService).getPhoneType();
    }

    private final String getPlatform() {
        return "android";
    }

    private final int getScreenDensity() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.densityDpi;
    }

    private final int getScreenHeight() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.heightPixels;
    }

    private final int getScreenLayout() {
        return this.context.getResources().getConfiguration().screenLayout;
    }

    private final int getScreenWidth() {
        DisplayMetrics displayMetrics;
        Resources resources = this.context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return -1;
        }
        return displayMetrics.widthPixels;
    }

    private final String getSimOperator() {
        Object systemService = this.context.getSystemService("phone");
        systemService.getClass();
        String simOperator = ((TelephonyManager) systemService).getSimOperator();
        simOperator.getClass();
        return simOperator;
    }

    private final List<String> getStores(List<String> additionalStores) {
        return this.storeDataSource.fetchStores(additionalStores);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List getStores$default(AndroidStaticDeviceInfoDataSource androidStaticDeviceInfoDataSource, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = EmptyList.INSTANCE;
        }
        return androidStaticDeviceInfoDataSource.getStores(list);
    }

    private final long getTotalSpaceBytes(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return file.getTotalSpace();
    }

    private final int getVersionCode() {
        return 42100;
    }

    private final String getVersionName() {
        return "4.21.0";
    }

    private final String getWebViewUserAgent() {
        try {
            String defaultUserAgent = WebSettings.getDefaultUserAgent(this.context);
            defaultUserAgent.getClass();
            return defaultUserAgent;
        } catch (Exception e) {
            this.logger.error("Exception getting webview user agent", e);
            return "";
        }
    }

    private final boolean isAppDebuggable() {
        PackageManager packageManager = this.context.getPackageManager();
        packageManager.getClass();
        String packageName = this.context.getPackageName();
        packageName.getClass();
        boolean z = true;
        boolean zB = false;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            applicationInfo.getClass();
            int i2 = applicationInfo.flags & 2;
            applicationInfo.flags = i2;
            if (i2 != 0) {
                zB = true;
                z = false;
            } else {
                z = false;
            }
        } catch (PackageManager.NameNotFoundException e) {
            this.logger.error("Could not find name", e);
        }
        if (z) {
            try {
                f1 f1VarM = mq5.M(packageManager.getPackageInfo(packageName, 64).signatures);
                while (f1VarM.hasNext()) {
                    Certificate certificateGenerateCertificate = CertificateFactory.getInstance(CERTIFICATE_TYPE_X509).generateCertificate(new ByteArrayInputStream(((Signature) f1VarM.next()).toByteArray()));
                    certificateGenerateCertificate.getClass();
                    zB = Intrinsics.b(((X509Certificate) certificateGenerateCertificate).getSubjectX500Principal(), this.DEBUG_CERT);
                    if (zB) {
                        break;
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                this.logger.error("Could not find name", e2);
            } catch (CertificateException e3) {
                this.logger.error("Certificate exception", e3);
            }
        }
        return zB;
    }

    private final boolean isHardwareAccelerated(MediaCodecInfo codecInfo, String mimeType) {
        if (getApiLevel() >= 29) {
            return isHardwareAcceleratedV29(codecInfo);
        }
        return !isSoftwareOnly(codecInfo, mimeType);
    }

    @TargetApi(29)
    private final boolean isHardwareAcceleratedV29(MediaCodecInfo codecInfo) {
        return codecInfo.isHardwareAccelerated();
    }

    private final boolean isRooted() {
        try {
            return searchPathForBinary("su");
        } catch (Exception e) {
            this.logger.error("Rooted check failed", e);
            return false;
        }
    }

    private final boolean isSoftwareOnly(MediaCodecInfo codecInfo, String mimeType) {
        if (getApiLevel() >= 29) {
            return isSoftwareOnlyV29(codecInfo);
        }
        String name = codecInfo.getName();
        name.getClass();
        String lowerCase = name.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!d.y(lowerCase, "arc.", false)) {
            if (d.y(lowerCase, "omx.google.", false) || d.y(lowerCase, "omx.ffmpeg.", false)) {
                return true;
            }
            if ((d.y(lowerCase, "omx.sec.", false) && StringsKt.M(lowerCase, ".sw.", false)) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || d.y(lowerCase, "c2.android.", false) || d.y(lowerCase, "c2.google.", false)) {
                return true;
            }
            if (!d.y(lowerCase, "omx.", false) && !d.y(lowerCase, "c2.", false)) {
                return true;
            }
        }
        return false;
    }

    @TargetApi(29)
    private final boolean isSoftwareOnlyV29(MediaCodecInfo codecInfo) {
        return codecInfo.isSoftwareOnly();
    }

    private final boolean isTestMode() {
        return SdkProperties.isTestMode();
    }

    private final boolean searchPathForBinary(String binary) {
        List<String> listSplit;
        Collection collectionL0;
        String[] strArr;
        File[] fileArrListFiles;
        String str = System.getenv(ENVIRONMENT_VARIABLE_PATH);
        if (str != null && (listSplit = new Regex(":").split(str, 0)) != null) {
            if (listSplit.isEmpty()) {
                collectionL0 = EmptyList.INSTANCE;
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionL0 = EmptyList.INSTANCE;
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            if (collectionL0 != null && (strArr = (String[]) collectionL0.toArray(new String[0])) != null) {
                for (String str2 : strArr) {
                    File file = new File(str2);
                    if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                        int i2 = 0;
                        while (true) {
                            if (!(i2 < fileArrListFiles.length)) {
                                break;
                            }
                            int i3 = i2 + 1;
                            try {
                                if (Intrinsics.b(fileArrListFiles[i2].getName(), binary)) {
                                    return true;
                                }
                                i2 = i3;
                            } catch (ArrayIndexOutOfBoundsException e) {
                                qh1.d(e.getMessage());
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private final List<MediaCodecInfo> selectAllDecodeCodecs(String mimeType) {
        ArrayList arrayList = new ArrayList();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i2 = 0; i2 < codecCount; i2++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
            if (!codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (d.q(str, mimeType, true) && isHardwareAccelerated(codecInfoAt, mimeType)) {
                        arrayList.add(codecInfoAt);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b6 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0031, B:33:0x0079, B:35:0x007d, B:38:0x0084, B:40:0x00b6), top: B:48:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @Nullable
    public Object fetch(@NotNull List<String> list, @NotNull Continuation<? super StaticDeviceInfoOuterClass.StaticDeviceInfo> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Mutex mutex2;
        StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo;
        List<String> list2;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                b.b(obj);
                StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.enrichedStaticDeviceInfo;
                if (staticDeviceInfo != null) {
                    return staticDeviceInfo;
                }
                mutex = this.fetchMutex;
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.label = 1;
                if (mutex.a(anonymousClass1) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) anonymousClass1.L$1;
                list2 = (List) anonymousClass1.L$0;
                try {
                    b.b(obj);
                    str = (String) obj;
                    if (str != null || str.length() == 0) {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    } else {
                        StaticDeviceInfoOuterClass.StaticDeviceInfo baseStaticDeviceInfo2 = getBaseStaticDeviceInfo();
                        StaticDeviceInfoKt.Dsl.Companion companion = StaticDeviceInfoKt.Dsl.INSTANCE;
                        StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builder = baseStaticDeviceInfo2.toBuilder();
                        builder.getClass();
                        StaticDeviceInfoKt.Dsl dsl_create = companion._create(builder);
                        dsl_create.setGpuModel(str);
                        dsl_create.clearStores(dsl_create.getStores());
                        dsl_create.addAllStores(dsl_create.getStores(), getStores(list2));
                        baseStaticDeviceInfo = dsl_create._build();
                        this.enrichedStaticDeviceInfo = baseStaticDeviceInfo;
                    }
                    mutex = mutex2;
                    mutex.b(null);
                    return baseStaticDeviceInfo;
                } catch (Throwable th) {
                    th = th;
                    mutex2.b(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) anonymousClass1.L$1;
            List<String> list3 = (List) anonymousClass1.L$0;
            b.b(obj);
            mutex = mutex3;
            list = list3;
            baseStaticDeviceInfo = this.enrichedStaticDeviceInfo;
            if (baseStaticDeviceInfo == null) {
                anonymousClass1.L$0 = list;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.label = 2;
                Object gPUModel = getGPUModel(anonymousClass1);
                if (gPUModel != coroutine_suspended) {
                    list2 = list;
                    mutex2 = mutex;
                    obj = gPUModel;
                    str = (String) obj;
                    if (str != null) {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    } else {
                        baseStaticDeviceInfo = getBaseStaticDeviceInfo();
                    }
                    mutex = mutex2;
                }
                return coroutine_suspended;
            }
            mutex.b(null);
            return baseStaticDeviceInfo;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public StaticDeviceInfoOuterClass.StaticDeviceInfo fetchCached() {
        StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.enrichedStaticDeviceInfo;
        return staticDeviceInfo == null ? getBaseStaticDeviceInfo() : staticDeviceInfo;
    }

    @NotNull
    public final String getAdvertisingTrackingId() {
        String advertisingTrackingId = AdvertisingId.getAdvertisingTrackingId();
        return advertisingTrackingId == null ? "" : advertisingTrackingId;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @Nullable
    public String getAnalyticsUserId() {
        return this.analyticsDataSource.getUserId();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public String getAppName() {
        String packageName = this.context.getPackageName();
        packageName.getClass();
        return packageName;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @Nullable
    public Object getAuid(@NotNull Continuation<? super String> continuation) {
        String string = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_AUID, UnityAdsConstants.Preferences.PREF_KEY_AUID);
        if (string == null) {
            return null;
        }
        return string;
    }

    @NotNull
    public final String getBoard() {
        String str = Build.BOARD;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getBootloader() {
        String str = Build.BOOTLOADER;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getBrand() {
        String str = Build.BRAND;
        return str == null ? "" : str;
    }

    @Nullable
    public final String getBuildId() {
        return Build.ID;
    }

    @Nullable
    public final String getBuildVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public String getBundleVersion() {
        return getCachedAppVersion();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final String getDevice() {
        String str = Build.DEVICE;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getDisplay() {
        String str = Build.DISPLAY;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getHardware() {
        String str = Build.HARDWARE;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getHost() {
        String str = Build.HOST;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @Nullable
    public Object getIdfi(@NotNull Continuation<? super String> continuation) {
        String string = AndroidPreferences.getString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI);
        if (string == null) {
            string = null;
        }
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        AndroidPreferences.setString(UnityAdsConstants.Preferences.PREF_NAME_IDFI, UnityAdsConstants.Preferences.PREF_KEY_IDFI, string2);
        return string2;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public String getInstallSource() {
        return getCachedInstaller();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public String getManufacturer() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public String getModel() {
        String str = Build.MODEL;
        return str == null ? "" : str;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @NotNull
    public String getOsVersion() {
        String str = Build.VERSION.RELEASE;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getProduct() {
        String str = Build.PRODUCT;
        return str == null ? "" : str;
    }

    @NotNull
    public final List<Sensor> getSensorList() {
        Object systemService = this.context.getSystemService("sensor");
        systemService.getClass();
        List<Sensor> sensorList = ((SensorManager) systemService).getSensorList(-1);
        sensorList.getClass();
        return sensorList;
    }

    @NotNull
    public final List<String> getSupportedAbis() {
        return getApiLevel() < 21 ? getOldAbiList() : getNewAbiList();
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getSystemBootTime() {
        return (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000;
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalDiskSpace() {
        return getCachedDiskSpace();
    }

    public final long getTotalMemory() {
        return getMemoryInfo(Device.MemoryInfoType.TOTAL_MEMORY);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    public long getTotalRamMemory() {
        return getCachedRamMemory();
    }

    public final long getTotalSpace(@Nullable File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return m96.c(file.getTotalSpace() / 1024);
    }

    @Override // com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
    @Nullable
    public Object getUnityBuildGuid(@NotNull Continuation<? super String> continuation) {
        return this.unityBootConfigDataSource.getValue("build-guid");
    }

    public final boolean hasX264Decoder() {
        return !selectAllDecodeCodecs("video/avc").isEmpty();
    }

    public final boolean hasX265Decoder() {
        return !selectAllDecodeCodecs("video/hevc").isEmpty();
    }

    public final boolean isLimitOpenAdTrackingEnabled() {
        return OpenAdvertisingId.getLimitedOpenAdTracking();
    }
}
