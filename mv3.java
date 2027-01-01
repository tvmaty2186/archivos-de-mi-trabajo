package defpackage;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mv3 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof mv3) {
            return this.a == ((mv3) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i2 = this.a;
        if (i2 == 0) {
            return ReactProgressBarViewManager.DEFAULT_STYLE;
        }
        return i2 == 1 ? "Italic" : "Invalid";
    }
}
