package com.facebook.react.uimanager.style;

import defpackage.sq0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/style/BorderStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "sq0", "SOLID", "DASHED", "DOTTED", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BorderStyle {
    SOLID,
    DASHED,
    DOTTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static final sq0 Companion = new sq0();

    @Nullable
    public static final BorderStyle fromString(@NotNull String str) {
        Companion.getClass();
        return sq0.a(str);
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
