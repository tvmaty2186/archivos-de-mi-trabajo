package com.facebook.react.views.text;

import defpackage.aba;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/react/views/text/TextTransform;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "aba", "NONE", "UPPERCASE", "LOWERCASE", "CAPITALIZE", "UNSET", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TextTransform {
    NONE,
    UPPERCASE,
    LOWERCASE,
    CAPITALIZE,
    UNSET;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static final aba Companion = new aba();

    @NotNull
    public static final String apply(@NotNull String str, @Nullable TextTransform textTransform) {
        Companion.getClass();
        return aba.a(str, textTransform);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
