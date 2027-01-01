package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import defpackage.cd1;
import defpackage.do3;
import defpackage.l2c;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u000b\u001a\u00020\b8BX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0015\u0010\f\u001a\u00020\b8BX\u0083\u0084\u0002¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000f\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0013R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000e"}, d2 = {"Lcom/appsflyer/internal/AFe1zSDK;", "", "Lcom/appsflyer/internal/AFc1pSDK;", "p0", "Lcom/appsflyer/internal/AFc1qSDK;", "p1", "<init>", "(Lcom/appsflyer/internal/AFc1pSDK;Lcom/appsflyer/internal/AFc1qSDK;)V", "", "areAllFieldsValid", "Lkotlin/Lazy;", "getMediationNetwork", "getCurrencyIso4217Code", "getMonetizationNetwork", "()Ljava/lang/String;", "AFAdRevenueData", "Lcom/appsflyer/internal/AFc1pSDK;", "getRevenue", "", "()Z", "Lcom/appsflyer/internal/AFc1qSDK;", "component1", "AFa1ySDK"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AFe1zSDK {

    @Nullable
    private static AFe1vSDK component2;

    /* JADX INFO: renamed from: AFAdRevenueData, reason: from kotlin metadata */
    @NotNull
    private final AFc1pSDK getRevenue;

    /* JADX INFO: renamed from: areAllFieldsValid, reason: from kotlin metadata */
    @NotNull
    private final Lazy getMediationNetwork;

    @NotNull
    public final Lazy getCurrencyIso4217Code;

    /* JADX INFO: renamed from: getMediationNetwork, reason: from kotlin metadata */
    @NotNull
    private final AFc1qSDK areAllFieldsValid;

    /* JADX INFO: renamed from: AFa1ySDK, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static String getRevenue = "https://%scdn-%ssettings.%s/android/v1/%s/settings";

    @NotNull
    public static String getMonetizationNetwork = "https://%scdn-%stestsettings.%s/android/v1/%s/settings";

    @NotNull
    private static final List<String> component1 = cd1.i("googleplay", "playstore", "googleplaystore");

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class AFa1uSDK {
        public static final /* synthetic */ int[] getMonetizationNetwork;

        static {
            int[] iArr = new int[AFe1wSDK.values().length];
            try {
                iArr[AFe1wSDK.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1wSDK.API.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AFe1wSDK.RC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            getMonetizationNetwork = iArr;
        }
    }

    public AFe1zSDK(@NotNull AFc1pSDK aFc1pSDK, @NotNull AFc1qSDK aFc1qSDK) {
        aFc1pSDK.getClass();
        aFc1qSDK.getClass();
        this.getRevenue = aFc1pSDK;
        this.areAllFieldsValid = aFc1qSDK;
        this.getMediationNetwork = kotlin.a.b(new Function0<String>() { // from class: com.appsflyer.internal.AFe1zSDK.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String revenue = AFa1tSDK.getRevenue(AFe1zSDK.this.areAllFieldsValid, AFe1zSDK.this.getRevenue.component2());
                if (revenue != null && !StringsKt.V(revenue)) {
                    String string = StringsKt.x0(revenue).toString();
                    List<String> monetizationNetwork = Companion.getMonetizationNetwork();
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    String lowerCase = string.toLowerCase(locale);
                    lowerCase.getClass();
                    if (monetizationNetwork.contains(lowerCase)) {
                        AFLogger.afWarnLog(String.format("AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix.", Arrays.copyOf(new Object[]{string}, 1)));
                        revenue = "";
                    } else {
                        revenue = "-".concat(string);
                    }
                }
                return StringsKt.x0(revenue != null ? revenue : "").toString();
            }
        });
        this.getCurrencyIso4217Code = kotlin.a.b(new Function0<String>() { // from class: com.appsflyer.internal.AFe1zSDK.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String packageName = AFe1zSDK.this.getRevenue.getRevenue.getRevenue.getPackageName();
                packageName.getClass();
                return AFe1zSDK.getCurrencyIso4217Code(packageName, AFe1zSDK.getCurrencyIso4217Code(AFe1zSDK.this));
            }
        });
    }

    public static final /* synthetic */ String getCurrencyIso4217Code(String str, String str2) throws NoSuchAlgorithmException {
        String strI = do3.i(str, str2);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strI.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
        strEncodeToString.getClass();
        String lowerCase = strEncodeToString.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new Regex("[^\\w]+").replace(lowerCase, "").substring(0, 6).concat(".");
    }

    @NotNull
    public final String getMediationNetwork() {
        int i2 = AFa1uSDK.getMonetizationNetwork[(getCurrencyIso4217Code() ? AFe1wSDK.DEFAULT : AFe1wSDK.API).ordinal()];
        if (i2 == 1) {
            return (String) this.getCurrencyIso4217Code.getValue();
        }
        if (i2 == 2) {
            AFe1vSDK aFe1vSDK = component2;
            String str = aFe1vSDK != null ? aFe1vSDK.AFAdRevenueData : null;
            return str == null ? "" : str;
        }
        if (i2 == 3) {
            return "";
        }
        l2c.g();
        return null;
    }

    @NotNull
    public final String getMonetizationNetwork() {
        int i2 = AFa1uSDK.getMonetizationNetwork[(getCurrencyIso4217Code() ? AFe1wSDK.DEFAULT : AFe1wSDK.API).ordinal()];
        if (i2 == 1) {
            return "appsflyersdk.com";
        }
        if (i2 == 2) {
            AFe1vSDK aFe1vSDK = component2;
            String str = aFe1vSDK != null ? aFe1vSDK.getMonetizationNetwork : null;
            return str == null ? "" : str;
        }
        if (i2 == 3) {
            return "";
        }
        l2c.g();
        return null;
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1zSDK$AFa1ySDK, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\b\u0010\fR\u001e\u0010\b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\"\u0004\b\n\u0010\u0011"}, d2 = {"Lcom/appsflyer/internal/AFe1zSDK$AFa1ySDK;", "", "<init>", "()V", "", "", "component1", "Ljava/util/List;", "getMonetizationNetwork", "()Ljava/util/List;", "AFAdRevenueData", "getRevenue", "Ljava/lang/String;", "getCurrencyIso4217Code", "Lcom/appsflyer/internal/AFe1vSDK;", "component2", "Lcom/appsflyer/internal/AFe1vSDK;", "(Lcom/appsflyer/internal/AFe1vSDK;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static void AFAdRevenueData(@Nullable AFe1vSDK aFe1vSDK) {
            AFe1zSDK.component2 = aFe1vSDK;
        }

        @NotNull
        public static List<String> getMonetizationNetwork() {
            return AFe1zSDK.component1;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final void getMediationNetwork(@Nullable AFe1vSDK aFe1vSDK) {
        Companion.AFAdRevenueData(aFe1vSDK);
    }

    public static boolean getCurrencyIso4217Code() {
        return component2 == null;
    }

    public static final /* synthetic */ String getCurrencyIso4217Code(AFe1zSDK aFe1zSDK) {
        return (String) aFe1zSDK.getMediationNetwork.getValue();
    }
}
