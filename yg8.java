package defpackage;

import com.facebook.react.uimanager.ReactAccessibilityDelegate$Role;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class yg8 {
    public static ReactAccessibilityDelegate$Role a(String str) {
        for (ReactAccessibilityDelegate$Role reactAccessibilityDelegate$Role : ReactAccessibilityDelegate$Role.getEntries()) {
            if (d.q(reactAccessibilityDelegate$Role.name(), str, true)) {
                return reactAccessibilityDelegate$Role;
            }
        }
        return null;
    }
}
