package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import com.facebook.react.modules.appstate.AppStateModule;
import defpackage.gf8;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public final DevicePolicyManager a;
    public final KeyguardManager b;

    public f(DevicePolicyManager devicePolicyManager, KeyguardManager keyguardManager) {
        this.a = devicePolicyManager;
        this.b = keyguardManager;
    }

    public final String a() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$encryptionStatus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                DevicePolicyManager devicePolicyManager = this.this$0.a;
                devicePolicyManager.getClass();
                int storageEncryptionStatus = devicePolicyManager.getStorageEncryptionStatus();
                if (storageEncryptionStatus == 0) {
                    return "unsupported";
                }
                if (storageEncryptionStatus == 1) {
                    return "inactive";
                }
                if (storageEncryptionStatus == 2) {
                    return "activating";
                }
                if (storageEncryptionStatus != 3) {
                    return storageEncryptionStatus != 5 ? "" : "active_per_user";
                }
                return AppStateModule.APP_STATE_ACTIVE;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final boolean b() {
        Object objR = gf8.R(1000L, new Function0<Boolean>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$isPinSecurityEnabled$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                KeyguardManager keyguardManager = this.this$0.b;
                keyguardManager.getClass();
                return Boolean.valueOf(keyguardManager.isKeyguardSecure());
            }
        });
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objR)) {
            objR = bool;
        }
        return ((Boolean) objR).booleanValue();
    }

    public final List c() {
        Object objR = gf8.R(1000L, new Function0<List<? extends Pair<? extends String, ? extends String>>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$securityProvidersData$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<Pair<String, String>> invoke() {
                Provider[] providers = Security.getProviders();
                providers.getClass();
                ArrayList arrayList = new ArrayList(providers.length);
                for (Provider provider : providers) {
                    provider.getClass();
                    String name = provider.getName();
                    name.getClass();
                    String info = provider.getInfo();
                    if (info == null) {
                        info = "";
                    }
                    arrayList.add(new Pair(name, info));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.INSTANCE;
        if (Result.m812isFailureimpl(objR)) {
            objR = emptyList;
        }
        return (List) objR;
    }
}
