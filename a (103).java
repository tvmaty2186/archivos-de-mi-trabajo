package io.bidmachine.analytics.internal.J;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.gf8;
import io.bidmachine.analytics.internal.I.g;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a implements b {
    private final SharedPreferences a;

    public /* synthetic */ a(Context context, String str, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? "BidMachinePrefExt" : str, (i3 & 4) != 0 ? 0 : i2);
    }

    @Override // io.bidmachine.analytics.internal.J.b
    public void a(String str, String str2) {
        gf8.L(this.a, b(str), str2 != null ? b(str2) : null);
    }

    @Override // io.bidmachine.analytics.internal.J.b
    public String b(String str, String str2) {
        String strA;
        String strH = gf8.H(this.a, b(str));
        return (strH == null || (strA = a(strH)) == null) ? str2 : strA;
    }

    private a(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public a(Context context, String str, int i2) {
        this(context.getSharedPreferences(str, i2));
    }

    private final String a(String str) {
        try {
            return g.b(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final String b(String str) {
        return g.d(str);
    }
}
