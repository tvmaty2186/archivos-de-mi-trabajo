package com.fingerprintjs.android.fingerprint.signal_providers;

import defpackage.l2c;
import defpackage.pt9;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;", "", "(Ljava/lang/String;I)V", "atLeastAsStableAs", "", "other", "atLeastAsStableAs$fingerprint_release", "STABLE", "OPTIMAL", "UNIQUE", "fingerprint_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum StabilityLevel {
    STABLE,
    OPTIMAL,
    UNIQUE;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final boolean atLeastAsStableAs$fingerprint_release(@NotNull StabilityLevel other) {
        other.getClass();
        int[] iArr = pt9.$EnumSwitchMapping$0;
        int i2 = iArr[ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 == 2) {
            int i3 = iArr[other.ordinal()];
            if (i3 == 1) {
                return false;
            }
            if (i3 == 2 || i3 == 3) {
                return true;
            }
            l2c.g();
            return false;
        }
        if (i2 == 3) {
            int i4 = iArr[other.ordinal()];
            if (i4 == 1 || i4 == 2) {
                return false;
            }
            if (i4 == 3) {
                return true;
            }
        }
        l2c.g();
        return false;
    }
}
