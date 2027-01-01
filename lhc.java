package defpackage;

import android.text.SpannableStringBuilder;
import android.text.style.UnderlineSpan;
import com.google.android.gms.internal.consent_sdk.zzpv;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class lhc {
    public static int a(int i2, int i3, int i4) {
        return zzpv.zzC(i2) + i3 + i4;
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, i4);
    }
}
