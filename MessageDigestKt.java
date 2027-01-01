package io.adjoe.utils;

import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.math.BigInteger;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "toMd5", "(Ljava/lang/String;)Ljava/lang/String;", "toSha1", "toSha256", "algo", "digest", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "foundation_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MessageDigestKt {
    @NotNull
    public static final String digest(@NotNull String str, @NotNull String str2) {
        String string;
        str.getClass();
        str2.getClass();
        if (str.length() == 0) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            messageDigest.update(bytes);
            string = new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception unused) {
            string = null;
        }
        return string == null ? "" : string;
    }

    @NotNull
    public static final String toMd5(@NotNull String str) {
        str.getClass();
        return digest(str, SameMD5.TAG);
    }

    @NotNull
    public static final String toSha1(@NotNull String str) {
        str.getClass();
        return digest(str, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    @NotNull
    public static final String toSha256(@NotNull String str) {
        str.getClass();
        return digest(str, "SHA-256");
    }
}
