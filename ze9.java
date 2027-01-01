package defpackage;

import android.util.Base64;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ze9 {
    public static final String a;
    public static final String b;

    static {
        String strEncodeToString = Base64.encodeToString(d.n(ji1.m()), 10);
        a = yz0.h("firebase_session_", strEncodeToString, "_data");
        b = yz0.h("firebase_session_", strEncodeToString, "_settings");
    }
}
