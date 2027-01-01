package com.facebook.yoga;

import defpackage.dv9;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/facebook/yoga/YogaLayoutType;", "", "", "intValue", "<init>", "(Ljava/lang/String;II)V", "I", "getIntValue", "()I", "Companion", "com/facebook/yoga/b", "LAYOUT", "MEASURE", "CACHED_LAYOUT", "CACHED_MEASURE", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum YogaLayoutType {
    LAYOUT(0),
    MEASURE(1),
    CACHED_LAYOUT(2),
    CACHED_MEASURE(3);

    private final int intValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    public static final b Companion = new b();

    YogaLayoutType(int i2) {
        this.intValue = i2;
    }

    @NotNull
    public static final YogaLayoutType fromInt(int i2) {
        Companion.getClass();
        if (i2 == 0) {
            return LAYOUT;
        }
        if (i2 == 1) {
            return MEASURE;
        }
        if (i2 == 2) {
            return CACHED_LAYOUT;
        }
        if (i2 == 3) {
            return CACHED_MEASURE;
        }
        zg0.p(dv9.h("Unknown enum value: ", i2));
        return null;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getIntValue() {
        return this.intValue;
    }
}
