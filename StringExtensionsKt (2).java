package com.unity3d.ads.core.extensions;

import java.net.URLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"getSHA256Hash", "", "guessMimeType", "VERSION_REGEX", "Lkotlin/text/Regex;", "compareVersion", "", "other", "unity-ads_defaultRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringExtensionsKt {

    @NotNull
    private static final Regex VERSION_REGEX = new Regex("[0-9.]+");

    public static final int compareVersion(@NotNull String str, @NotNull String str2) {
        Integer intOrNull;
        Integer intOrNull2;
        str.getClass();
        str2.getClass();
        if (str.length() == 0 || str2.length() == 0) {
            return -1;
        }
        String strA0 = StringsKt.a0(StringsKt.a0(str, "v"), "V");
        String strA1 = StringsKt.a0(StringsKt.a0(str2, "v"), "V");
        Regex regex = VERSION_REGEX;
        if (!regex.matches(strA0) || !regex.matches(strA1) || StringsKt.M(strA0, "..", false) || StringsKt.M(strA1, "..", false)) {
            return -1;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(strA0, new String[]{"."}, false, 0, 6, null);
        List listSplit$default2 = StringsKt__StringsKt.split$default(strA1, new String[]{"."}, false, 0, 6, null);
        int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
        for (int i2 = 0; i2 < iMax; i2++) {
            String str3 = (String) CollectionsKt.R(i2, listSplit$default);
            int iIntValue = (str3 == null || (intOrNull2 = StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull2.intValue();
            String str4 = (String) CollectionsKt.R(i2, listSplit$default2);
            int iIntValue2 = (str4 == null || (intOrNull = StringsKt.toIntOrNull(str4)) == null) ? 0 : intOrNull.intValue();
            if (iIntValue != iIntValue2) {
                return Intrinsics.c(iIntValue, iIntValue2);
            }
        }
        return 0;
    }

    @NotNull
    public static final String getSHA256Hash(@NotNull String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        String strHex = ByteString.of(Arrays.copyOf(bytes, bytes.length)).sha256().hex();
        strHex.getClass();
        return strHex;
    }

    @Nullable
    public static final String guessMimeType(@NotNull String str) {
        str.getClass();
        return URLConnection.guessContentTypeFromName(str);
    }
}
