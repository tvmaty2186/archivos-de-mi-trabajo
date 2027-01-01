package com.facebook.react.uimanager.style;

import defpackage.di7;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/style/OutlineStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "di7", "SOLID", "DASHED", "DOTTED", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OutlineStyle {
    SOLID,
    DASHED,
    DOTTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static final di7 Companion = new di7();

    @Nullable
    public static final OutlineStyle fromString(@NotNull String str) {
        Companion.getClass();
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == -1338941519) {
            if (lowerCase.equals("dashed")) {
                return DASHED;
            }
            return null;
        }
        if (iHashCode == -1325970902) {
            if (lowerCase.equals("dotted")) {
                return DOTTED;
            }
            return null;
        }
        if (iHashCode == 109618859 && lowerCase.equals("solid")) {
            return SOLID;
        }
        return null;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
