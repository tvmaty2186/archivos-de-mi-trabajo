package com.fingerprintjs.android.fingerprint;

import android.app.ActivityManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.os.Environment;
import android.os.StatFs;
import com.fingerprintjs.android.fingerprint.info_providers.d;
import com.fingerprintjs.android.fingerprint.info_providers.e;
import com.fingerprintjs.android.fingerprint.info_providers.f;
import com.fingerprintjs.android.fingerprint.info_providers.g;
import com.fingerprintjs.android.fingerprint.info_providers.h;
import com.fingerprintjs.android.fingerprint.info_providers.i;
import com.fingerprintjs.android.fingerprint.info_providers.j;
import com.fingerprintjs.android.fingerprint.info_providers.k;
import com.fingerprintjs.android.fingerprint.info_providers.l;
import com.fingerprintjs.android.fingerprint.info_providers.m;
import com.fingerprintjs.android.fingerprint.info_providers.n;
import defpackage.gf8;
import defpackage.un3;
import java.io.File;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final /* synthetic */ int a = 0;

    static {
        Fingerprinter$Version.Companion.getClass();
        Fingerprinter$Version.V_4.getIntValue();
    }

    public static final a a(final Application application) {
        application.getClass();
        return new a(new Function0<c>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createFingerprinter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final c invoke() {
                int i2 = b.a;
                final Context context = application;
                d dVar = new d();
                Object objR = gf8.R(1000L, new Function0<ActivityManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createMemoryInfoProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ActivityManager invoke() {
                        Object systemService = context.getSystemService("activity");
                        systemService.getClass();
                        return (ActivityManager) systemService;
                    }
                });
                if (Result.m812isFailureimpl(objR)) {
                    objR = null;
                }
                ActivityManager activityManager = (ActivityManager) objR;
                Object objR2 = gf8.R(1000L, new Function0<StatFs>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createMemoryInfoProvider$2
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final StatFs invoke() {
                        File rootDirectory = Environment.getRootDirectory();
                        rootDirectory.getClass();
                        String absolutePath = rootDirectory.getAbsolutePath();
                        absolutePath.getClass();
                        return new StatFs(absolutePath);
                    }
                });
                if (Result.m812isFailureimpl(objR2)) {
                    objR2 = null;
                }
                StatFs statFs = (StatFs) objR2;
                Object objR3 = gf8.R(1000L, new Function0<StatFs>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createMemoryInfoProvider$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final StatFs invoke() {
                        StatFs statFs2 = null;
                        File externalFilesDir = context.getExternalFilesDir(null);
                        if (externalFilesDir != null) {
                            if (!externalFilesDir.canRead()) {
                                externalFilesDir = null;
                            }
                            if (externalFilesDir != null) {
                                String absolutePath = externalFilesDir.getAbsolutePath();
                                absolutePath.getClass();
                                statFs2 = new StatFs(absolutePath);
                            }
                        }
                        statFs2.getClass();
                        return statFs2;
                    }
                });
                if (Result.m812isFailureimpl(objR3)) {
                    objR3 = null;
                }
                j jVar = new j(activityManager, statFs);
                Object objR4 = gf8.R(1000L, new Function0<SensorManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createSensorDataSource$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final SensorManager invoke() {
                        Object systemService = context.getSystemService("sensor");
                        systemService.getClass();
                        return (SensorManager) systemService;
                    }
                });
                if (Result.m812isFailureimpl(objR4)) {
                    objR4 = null;
                }
                m mVar = new m((SensorManager) objR4);
                Object objR5 = gf8.R(1000L, new Function0<InputManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createInputDevicesDataSource$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final InputManager invoke() {
                        Object systemService = context.getSystemService("input");
                        systemService.getClass();
                        return (InputManager) systemService;
                    }
                });
                if (Result.m812isFailureimpl(objR5)) {
                    objR5 = null;
                }
                i iVar = new i((InputManager) objR5);
                com.fingerprintjs.android.fingerprint.info_providers.a aVar = new com.fingerprintjs.android.fingerprint.info_providers.a(context);
                com.fingerprintjs.android.fingerprint.info_providers.b bVar = new com.fingerprintjs.android.fingerprint.info_providers.b();
                Object objR6 = gf8.R(1000L, new Function0<ActivityManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createGpuInfoProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ActivityManager invoke() {
                        Object systemService = context.getSystemService("activity");
                        systemService.getClass();
                        return (ActivityManager) systemService;
                    }
                });
                if (Result.m812isFailureimpl(objR6)) {
                    objR6 = null;
                }
                h hVar = new h((ActivityManager) objR6);
                k kVar = new k();
                Object objR7 = gf8.R(1000L, new Function0<MediaCodecList>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createCodecInfoProvider$1
                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final MediaCodecList invoke() {
                        return new MediaCodecList(1);
                    }
                });
                if (Result.m812isFailureimpl(objR7)) {
                    objR7 = null;
                }
                com.fingerprintjs.android.fingerprint.info_providers.c cVar = new com.fingerprintjs.android.fingerprint.info_providers.c((MediaCodecList) objR7);
                Object objR8 = gf8.R(1000L, new Function0<DevicePolicyManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDeviceSecurityProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final DevicePolicyManager invoke() {
                        Object systemService = context.getSystemService("device_policy");
                        systemService.getClass();
                        return (DevicePolicyManager) systemService;
                    }
                });
                if (Result.m812isFailureimpl(objR8)) {
                    objR8 = null;
                }
                DevicePolicyManager devicePolicyManager = (DevicePolicyManager) objR8;
                Object objR9 = gf8.R(1000L, new Function0<KeyguardManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDeviceSecurityProvider$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final KeyguardManager invoke() {
                        Object systemService = context.getSystemService("keyguard");
                        systemService.getClass();
                        return (KeyguardManager) systemService;
                    }
                });
                if (Result.m812isFailureimpl(objR9)) {
                    objR9 = null;
                }
                f fVar = new f(devicePolicyManager, (KeyguardManager) objR9);
                Object objR10 = gf8.R(1000L, new Function0<PackageManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createPackageManagerDataSource$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final PackageManager invoke() {
                        PackageManager packageManager = context.getPackageManager();
                        packageManager.getClass();
                        return packageManager;
                    }
                });
                if (Result.m812isFailureimpl(objR10)) {
                    objR10 = null;
                }
                l lVar = new l((PackageManager) objR10);
                Object objR11 = gf8.R(1000L, new Function0<ContentResolver>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createSettingsDataSource$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ContentResolver invoke() {
                        ContentResolver contentResolver = context.getContentResolver();
                        contentResolver.getClass();
                        return contentResolver;
                    }
                });
                if (Result.m812isFailureimpl(objR11)) {
                    objR11 = null;
                }
                n nVar = new n((ContentResolver) objR11);
                Object objR12 = gf8.R(1000L, new Function0<RingtoneManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDevicePersonalizationDataSource$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final RingtoneManager invoke() {
                        return new RingtoneManager(context);
                    }
                });
                if (Result.m812isFailureimpl(objR12)) {
                    objR12 = null;
                }
                RingtoneManager ringtoneManager = (RingtoneManager) objR12;
                Object objR13 = gf8.R(1000L, new Function0<AssetManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDevicePersonalizationDataSource$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final AssetManager invoke() {
                        AssetManager assets = context.getAssets();
                        assets.getClass();
                        return assets;
                    }
                });
                if (Result.m812isFailureimpl(objR13)) {
                    objR13 = null;
                }
                AssetManager assetManager = (AssetManager) objR13;
                Object objR14 = gf8.R(1000L, new Function0<Configuration>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDevicePersonalizationDataSource$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Configuration invoke() {
                        Resources resources = context.getResources();
                        resources.getClass();
                        Configuration configuration = resources.getConfiguration();
                        configuration.getClass();
                        return configuration;
                    }
                });
                if (Result.m812isFailureimpl(objR14)) {
                    objR14 = null;
                }
                e eVar = new e(ringtoneManager, assetManager, (Configuration) objR14);
                Object objR15 = gf8.R(1000L, new Function0<un3>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createFingerprintSensorStatusProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final un3 invoke() {
                        return new un3(context);
                    }
                });
                if (Result.m812isFailureimpl(objR15)) {
                    objR15 = null;
                }
                com.fingerprintjs.android.fingerprint.fingerprinting_signals.a aVar2 = new com.fingerprintjs.android.fingerprint.fingerprinting_signals.a(dVar, jVar, mVar, iVar, aVar, bVar, hVar, kVar, cVar, fVar, lVar, nVar, eVar, new g((un3) objR15));
                final Context context2 = application;
                Object objR16 = gf8.R(1000L, new Function0<ContentResolver>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createGsfIdProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ContentResolver invoke() {
                        ContentResolver contentResolver = context2.getContentResolver();
                        contentResolver.getClass();
                        return contentResolver;
                    }
                });
                if (Result.m812isFailureimpl(objR16)) {
                    objR16 = null;
                }
                com.fingerprintjs.android.fingerprint.device_id_providers.b bVar2 = new com.fingerprintjs.android.fingerprint.device_id_providers.b((ContentResolver) objR16);
                Object objR17 = gf8.R(1000L, new Function0<ContentResolver>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createAndroidIdProvider$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final ContentResolver invoke() {
                        ContentResolver contentResolver = context2.getContentResolver();
                        contentResolver.getClass();
                        return contentResolver;
                    }
                });
                return new c(aVar2, new com.fingerprintjs.android.fingerprint.device_id_signals.a(bVar2, new com.fingerprintjs.android.fingerprint.device_id_providers.a((ContentResolver) (Result.m812isFailureimpl(objR17) ? null : objR17)), new com.fingerprintjs.android.fingerprint.device_id_providers.c()));
            }
        });
    }
}
