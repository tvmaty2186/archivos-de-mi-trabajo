package com.aliyun.sls.android.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.aliyun.sls.android.core.configuration.Configuration;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.core.configuration.UserInfo;
import com.aliyun.sls.android.core.feature.Feature;
import com.aliyun.sls.android.core.sender.SdkSender;
import com.aliyun.sls.android.core.sender.Sender;
import com.aliyun.sls.android.core.utdid.Utdid;
import com.aliyun.sls.android.core.utils.AppUtils;
import com.aliyun.sls.android.core.utils.DeviceUtils;
import com.aliyun.sls.android.core.utils.JsonUtil;
import com.aliyun.sls.android.core.utils.PrivacyUtils;
import com.aliyun.sls.android.ot.Attribute;
import com.aliyun.sls.android.ot.ISpanProcessor;
import com.aliyun.sls.android.ot.ISpanProvider;
import com.aliyun.sls.android.ot.Resource;
import com.aliyun.sls.android.producer.LogProducerConfig;
import com.aliyun.sls.android.producer.internal.HttpHeader;
import defpackage.i98;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class SLSAndroid {
    private static final String TAG = "SLSAndroid";
    private static Configuration configuration;
    private static Credentials credentials;
    private static final List<Feature> features = new ArrayList();
    private static final ExtraProvider extraProvider = new ExtraProvider(null);
    private static final AtomicBoolean hasPreInit = new AtomicBoolean(false);
    private static final AtomicBoolean hasInitialized = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.aliyun.sls.android.core.SLSAndroid$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class AnonymousClass1 extends SdkSender {
        public AnonymousClass1(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String[] lambda$provideLogProducerConfig$0(String[] strArr, int i2) {
            return HttpHeader.getHeadersWithUA(strArr, "apm/1.0.10");
        }

        @Override // com.aliyun.sls.android.core.sender.SdkSender
        public void provideLogProducerConfig(LogProducerConfig logProducerConfig) {
            super.provideLogProducerConfig(logProducerConfig);
            logProducerConfig.setHttpHeaderInjector(new a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OptionConfiguration {
        void onConfiguration(Configuration configuration);
    }

    public static void clearExtra() {
        extraProvider.clearExtra();
    }

    private static void initFeatures(Context context, Credentials credentials2, Configuration configuration2) {
        SLSLog.i(TAG, "start init features");
        for (Feature feature : features) {
            if (feature == null) {
                SLSLog.e(TAG, "init feature fail. feature is null.");
            } else {
                feature.initialize(context, credentials2, configuration2);
                SLSLog.i(TAG, "init feature success, feature: " + feature.name());
            }
        }
    }

    public static boolean initialize(Context context, Credentials credentials2, OptionConfiguration optionConfiguration) {
        return internalInitialize(context, credentials2, optionConfiguration);
    }

    private static void initializeDefaultSpanProvider(final Context context) {
        Configuration configuration2 = configuration;
        final ISpanProvider iSpanProvider = configuration2.spanProvider;
        configuration2.spanProvider = new ISpanProvider() { // from class: com.aliyun.sls.android.core.SLSAndroid.2
            private void provideExtras(List<Attribute> list) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(SLSAndroid.extraProvider.extras);
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() instanceof Map) {
                        list.add(Attribute.of("extras." + ((String) entry.getKey()), JsonUtil.fromMap((Map) entry.getValue())));
                    } else {
                        list.add(Attribute.of("extras." + ((String) entry.getKey()), entry.getValue().toString()));
                    }
                }
            }

            private void provideUserInfo(List<Attribute> list, UserInfo userInfo) {
                if (!TextUtils.isEmpty(userInfo.uid)) {
                    list.add(Attribute.of("user.uid", userInfo.uid));
                }
                if (!TextUtils.isEmpty(userInfo.channel)) {
                    list.add(Attribute.of("user.channel", userInfo.channel));
                }
                if (userInfo.ext.size() != 0) {
                    for (Map.Entry<String, String> entry : userInfo.ext.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key)) {
                            list.add(Attribute.of("user." + key, value));
                        }
                    }
                }
            }

            @Override // com.aliyun.sls.android.ot.ISpanProvider
            public List<Attribute> provideAttribute() {
                List<Attribute> listProvideAttribute;
                List<Attribute> listOf = Attribute.of(Pair.create("page.name", AppUtils.getTopActivity()), Pair.create("foreground", Boolean.valueOf(AppUtils.isForeground())), Pair.create("instance", SLSAndroid.credentials.instanceId), Pair.create("env", TextUtils.isEmpty(SLSAndroid.configuration.env) ? com.unity3d.ads.BuildConfig.FLAVOR : SLSAndroid.configuration.env));
                if (SLSAndroid.configuration.userInfo != null) {
                    provideUserInfo(listOf, SLSAndroid.configuration.userInfo);
                }
                provideExtras(listOf);
                ISpanProvider iSpanProvider2 = iSpanProvider;
                if (iSpanProvider2 != null && (listProvideAttribute = iSpanProvider2.provideAttribute()) != null) {
                    listOf.addAll(listProvideAttribute);
                }
                return listOf;
            }

            @Override // com.aliyun.sls.android.ot.ISpanProvider
            public Resource provideResource() {
                Resource resourceProvideResource;
                boolean zIsEnablePrivacy = PrivacyUtils.isEnablePrivacy();
                Resource resourceOf = Resource.of((Pair<String, Object>[]) new Pair[]{Pair.create("device.id", Utdid.getInstance().getUtdid(context)), Pair.create("app.version", AppUtils.getAppVersion(context)), Pair.create("app.versionCode", Integer.valueOf(AppUtils.getAppVersionCode(context))), Pair.create("app.name", AppUtils.getAppName(context)), Pair.create("device.resolution", zIsEnablePrivacy ? DeviceUtils.getResolution(context) : ""), Pair.create("net.access", zIsEnablePrivacy ? DeviceUtils.getAccessName(context) : ""), Pair.create("net.access_subtype", zIsEnablePrivacy ? DeviceUtils.getAccessSubTypeName(context) : ""), Pair.create("carrier", zIsEnablePrivacy ? DeviceUtils.getCarrier(context) : ""), Pair.create("os.root", zIsEnablePrivacy ? Boolean.valueOf(DeviceUtils.isRoot()) : "")});
                ISpanProvider iSpanProvider2 = iSpanProvider;
                if (iSpanProvider2 != null && (resourceProvideResource = iSpanProvider2.provideResource()) != null) {
                    resourceOf.merge(resourceProvideResource);
                }
                return resourceOf;
            }
        };
    }

    private static void initializeSdkSender(Context context) {
        ((SdkSender) configuration.spanProcessor).initialize(credentials);
    }

    private static boolean internalInitialize(Context context, Credentials credentials2, OptionConfiguration optionConfiguration) {
        internalPreInit(context, credentials2, optionConfiguration);
        SLSLog.i(TAG, "start init SLS Android SDK.");
        if (optionConfiguration == null) {
            SLSLog.w(TAG, "OptionConfiguration must not be null.");
            return false;
        }
        PrivacyUtils.setEnablePrivacy(true);
        AtomicBoolean atomicBoolean = hasInitialized;
        if (atomicBoolean.get()) {
            SLSLog.w(TAG, "SLSAndroid has been initialized.");
            return false;
        }
        initFeatures(context.getApplicationContext(), credentials2, configuration);
        atomicBoolean.set(true);
        SLSLog.i(TAG, "SLS Android initialize success.");
        return true;
    }

    private static boolean internalPreInit(Context context, Credentials credentials2, OptionConfiguration optionConfiguration) {
        PrivacyUtils.setEnablePrivacy(false);
        SLSLog.i(TAG, "start pre init SLS Android SDK.");
        if (optionConfiguration == null) {
            SLSLog.w(TAG, "OptionConfiguration must not be null.");
            return false;
        }
        AtomicBoolean atomicBoolean = hasPreInit;
        if (atomicBoolean.get()) {
            SLSLog.w(TAG, "SLSAndroid has been pre initialized.");
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        credentials = credentials2;
        Configuration configuration2 = new Configuration(new AnonymousClass1(applicationContext));
        configuration = configuration2;
        optionConfiguration.onConfiguration(configuration2);
        initializeDefaultSpanProvider(applicationContext);
        if (configuration.enableCrashReporter.booleanValue() || configuration.enableBlockDetection.booleanValue()) {
            initializeSdkSender(applicationContext);
        }
        if (configuration.enableCrashReporter.booleanValue()) {
            preInitFeature(applicationContext, credentials2, configuration, "com.aliyun.sls.android.crashreporter.CrashReporterFeature");
        }
        if (configuration.enableBlockDetection.booleanValue()) {
            preInitFeature(applicationContext, credentials2, configuration, "com.aliyun.sls.android.blockdetection.BlockDetectionFeature");
        }
        if (configuration.enableNetworkDiagnosis.booleanValue()) {
            preInitFeature(applicationContext, credentials2, configuration, "com.aliyun.sls.android.network_diagnosis.NetworkDiagnosisFeature");
        }
        if (configuration.enableTracer.booleanValue()) {
            preInitFeature(applicationContext, credentials2, configuration, "com.aliyun.sls.android.trace.TraceFeature");
        }
        atomicBoolean.set(true);
        Runtime.getRuntime().addShutdownHook(new Thread(new i98(2), "SLS_ANDROID_SHUTDOWN"));
        SLSLog.i(TAG, "SLS Android pre initialize success.");
        return true;
    }

    public static boolean preInit(Context context, Credentials credentials2, OptionConfiguration optionConfiguration) {
        return internalPreInit(context, credentials2, optionConfiguration);
    }

    private static void preInitFeature(Context context, Credentials credentials2, Configuration configuration2, String str) {
        SLSLog.i(TAG, "start pre init feature: " + str);
        try {
            Feature feature = (Feature) Class.forName(str).newInstance();
            if (feature == null) {
                SLSLog.e(TAG, "pre init feature fail. feature is null.");
                return;
            }
            feature.preInit(context, credentials2, configuration2);
            features.add(feature);
            SLSLog.i(TAG, "pre init feature success, feature: " + str);
        } catch (Throwable th) {
            th.printStackTrace();
            SLSLog.w(TAG, "pre init feature error. feature: " + str + ", error: " + th.getMessage());
        }
    }

    public static void registerCredentialsCallback(Sender.Callback callback) {
        if (callback == null) {
            return;
        }
        ISpanProcessor iSpanProcessor = configuration.spanProcessor;
        if (iSpanProcessor instanceof Sender) {
            ((Sender) iSpanProcessor).setCallback(callback);
        }
        for (Feature feature : features) {
            if (feature == null) {
                SLSLog.e(TAG, "register feature credentials callback fail. feature is null.");
            } else {
                feature.setCallback(callback);
            }
        }
    }

    public static void removeExtra(String str) {
        extraProvider.removeExtra(str);
    }

    public static void setCredentials(Credentials credentials2) {
        if (credentials2 == null) {
            return;
        }
        if (!TextUtils.isEmpty(credentials2.instanceId)) {
            credentials.instanceId = credentials2.instanceId;
        }
        String str = credentials2.endpoint;
        if (str != null) {
            credentials.endpoint = str;
        }
        if (!TextUtils.isEmpty(credentials2.project)) {
            credentials.project = credentials2.project;
        }
        if (!TextUtils.isEmpty(credentials2.accessKeyId) || !TextUtils.isEmpty(credentials2.accessKeySecret) || !TextUtils.isEmpty(credentials2.securityToken)) {
            Credentials credentials3 = credentials;
            credentials3.accessKeyId = credentials2.accessKeyId;
            credentials3.accessKeySecret = credentials2.accessKeySecret;
            credentials3.securityToken = credentials2.securityToken;
        }
        ISpanProcessor iSpanProcessor = configuration.spanProcessor;
        if (iSpanProcessor instanceof Sender) {
            ((Sender) iSpanProcessor).setCredentials(credentials2);
        }
        for (Feature feature : features) {
            if (feature == null) {
                SLSLog.e(TAG, "set feature credentials fail. feature is null.");
            } else {
                feature.setCredentials(credentials2);
            }
        }
    }

    public static void setExtra(String str, Map<String, String> map) {
        extraProvider.setExtra(str, map);
    }

    public static void setLogLevel(int i2) {
        SLSLog.setLevel(i2);
    }

    public static void setUserInfo(UserInfo userInfo) {
        Configuration configuration2 = configuration;
        if (configuration2 == null) {
            return;
        }
        configuration2.userInfo = userInfo;
    }

    public static void setUtdid(Context context, String str) {
        Utdid.getInstance().setUtdid(context, str);
    }

    public static void setExtra(String str, String str2) {
        extraProvider.setExtra(str, str2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ExtraProvider {
        private final Map<String, Object> extras;

        private ExtraProvider() {
            this.extras = new LinkedHashMap();
        }

        public void clearExtra() {
            this.extras.clear();
        }

        public void removeExtra(String str) {
            if (this.extras.containsKey(str)) {
                this.extras.remove(str);
            }
        }

        public void setExtra(String str, Map<String, String> map) {
            if (TextUtils.isEmpty(str) || map == null) {
                return;
            }
            this.extras.put(str, new LinkedHashMap(map));
        }

        public /* synthetic */ ExtraProvider(AnonymousClass1 anonymousClass1) {
            this();
        }

        public void setExtra(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str2 == null) {
                str2 = "null";
            }
            this.extras.put(str, str2);
        }
    }

    public static void stop() {
    }
}
