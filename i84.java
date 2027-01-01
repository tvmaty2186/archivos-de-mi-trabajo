package defpackage;

import android.os.Bundle;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i84 extends a84 {
    public final String f;

    /* JADX WARN: Illegal instructions before constructor call */
    public i84(String str) {
        Bundle bundleW = bh7.W(str);
        Bundle bundleW2 = bh7.W(str);
        EmptySet emptySet = EmptySet.INSTANCE;
        emptySet.getClass();
        super("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundleW, bundleW2, true, emptySet, 2000);
        this.f = str;
        if (str.length() > 0) {
            return;
        }
        zg0.p("serverClientId should not be empty");
        throw null;
    }
}
