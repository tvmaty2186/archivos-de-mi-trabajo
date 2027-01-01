package defpackage;

import io.opencensus.trace.Status$CanonicalCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class hw9 {
    public static final List b;
    public static final hw9 c;
    public static final hw9 d;
    public static final hw9 e;
    public static final hw9 f;
    public static final hw9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final hw9 f2965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final hw9 f2966i;
    public static final hw9 j;
    public final Status$CanonicalCode a;

    static {
        TreeMap treeMap = new TreeMap();
        for (Status$CanonicalCode status$CanonicalCode : Status$CanonicalCode.values()) {
            hw9 hw9Var = (hw9) treeMap.put(Integer.valueOf(status$CanonicalCode.value()), new hw9(status$CanonicalCode));
            if (hw9Var != null) {
                l2c.k("Code value duplication between ", hw9Var.a.name(), " & ", status$CanonicalCode.name());
                return;
            }
        }
        b = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        c = Status$CanonicalCode.OK.toStatus();
        Status$CanonicalCode.CANCELLED.toStatus();
        d = Status$CanonicalCode.UNKNOWN.toStatus();
        e = Status$CanonicalCode.INVALID_ARGUMENT.toStatus();
        Status$CanonicalCode.DEADLINE_EXCEEDED.toStatus();
        f = Status$CanonicalCode.NOT_FOUND.toStatus();
        Status$CanonicalCode.ALREADY_EXISTS.toStatus();
        g = Status$CanonicalCode.PERMISSION_DENIED.toStatus();
        f2965h = Status$CanonicalCode.UNAUTHENTICATED.toStatus();
        Status$CanonicalCode.RESOURCE_EXHAUSTED.toStatus();
        f2966i = Status$CanonicalCode.FAILED_PRECONDITION.toStatus();
        Status$CanonicalCode.ABORTED.toStatus();
        Status$CanonicalCode.OUT_OF_RANGE.toStatus();
        Status$CanonicalCode.UNIMPLEMENTED.toStatus();
        Status$CanonicalCode.INTERNAL.toStatus();
        j = Status$CanonicalCode.UNAVAILABLE.toStatus();
        Status$CanonicalCode.DATA_LOSS.toStatus();
    }

    public hw9(Status$CanonicalCode status$CanonicalCode) {
        this.a = status$CanonicalCode;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof hw9) && this.a == ((hw9) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null});
    }

    public final String toString() {
        return "Status{canonicalCode=" + this.a + ", description=null}";
    }
}
