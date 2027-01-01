package com.cms.ad.sdk.util;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0010\t\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"DECIMAL_SCALE", "", "toPlainString", "", "", "", "cms-ad-sdk_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NumberExtensionsKt {
    private static final int DECIMAL_SCALE = 10;

    @NotNull
    public static final String toPlainString(double d) {
        BigDecimal scale = BigDecimal.valueOf(d).setScale(10, RoundingMode.HALF_UP);
        String plainString = (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
        plainString.getClass();
        return plainString;
    }

    @NotNull
    public static final String toPlainString(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).setScale(10, RoundingMode.HALF_UP);
        String plainString = (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
        plainString.getClass();
        return plainString;
    }
}
