package com.aliyun.private_service;

import android.content.Context;
import com.aliyun.utils.DeviceInfoUtils;
import com.aliyun.utils.f;
import com.cicada.player.utils.NativeUsed;
import com.cicada.player.utils.network.NICStatusManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class PrivateService {
    private static OnPremiumLicenseVerifyCallback sOnPremiumLicenseVerifyCallback;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public interface OnPremiumLicenseVerifyCallback {
        void onPremiumLicenseVerifyCallback(PremiumBizType premiumBizType, boolean z, String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public enum PremiumBizType {
        BizType_UNKNOW(0),
        MediaLoader(101),
        PreRenderOption(102),
        PremiumAbrStrategy(103),
        H265Adaptive(104),
        DashSupport(105),
        EXTSubtitle(108),
        H266Support(109);

        private int mCode;

        PremiumBizType(int i2) {
            this.mCode = i2;
        }

        public int getValue() {
            return this.mCode;
        }
    }

    static {
        f.f();
        sOnPremiumLicenseVerifyCallback = null;
    }

    @Deprecated
    public static void initService(Context context, String str) {
        if (f.b() && context != null) {
            nInitService(context.getApplicationContext(), str);
        }
    }

    private static native void nInitService(Object obj, String str);

    private static native void nInitService(Object obj, byte[] bArr);

    @NativeUsed
    private static synchronized void nOnPremiumLicenseVerifyCallback(int i2, boolean z, String str) {
        try {
            if (sOnPremiumLicenseVerifyCallback != null) {
                PremiumBizType premiumBizType = PremiumBizType.BizType_UNKNOW;
                for (PremiumBizType premiumBizType2 : PremiumBizType.values()) {
                    if (premiumBizType2.getValue() == i2) {
                        premiumBizType = premiumBizType2;
                        break;
                    }
                }
                sOnPremiumLicenseVerifyCallback.onPremiumLicenseVerifyCallback(premiumBizType, z, str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static native void nPreInitService(Object obj);

    private static native void nSetOnPremiumLicenseVerifyCallback(boolean z);

    public static void preInitService(Context context) {
        if (f.b() && context != null) {
            DeviceInfoUtils.setSDKContext(context);
            NICStatusManager.registerNICListener(context.getApplicationContext());
            nPreInitService(context.getApplicationContext());
        }
    }

    public static synchronized void setOnPremiumLicenseVerifyCallback(OnPremiumLicenseVerifyCallback onPremiumLicenseVerifyCallback) {
        if (f.b()) {
            sOnPremiumLicenseVerifyCallback = onPremiumLicenseVerifyCallback;
            nSetOnPremiumLicenseVerifyCallback(onPremiumLicenseVerifyCallback != null);
        }
    }

    public static void initService(Context context, byte[] bArr) {
        if (f.b() && context != null) {
            nInitService(context.getApplicationContext(), bArr);
        }
    }

    public static void loadClass() {
    }
}
