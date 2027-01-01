package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$PromotionKind;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fn7 {
    public final PayRetentionPopupHelper$PromotionKind a;
    public final int b;
    public final String c;

    public fn7(PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind, int i2, String str) {
        payRetentionPopupHelper$PromotionKind.getClass();
        str.getClass();
        this.a = payRetentionPopupHelper$PromotionKind;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn7)) {
            return false;
        }
        fn7 fn7Var = (fn7) obj;
        return this.a == fn7Var.a && this.b == fn7Var.b && Intrinsics.b(this.c, fn7Var.c);
    }

    public final int hashCode() {
        return Integer.hashCode(R.string.pay_retention_exclusive_offer) + y02.d(ij6.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OfferUiInfo(kind=");
        sb.append(this.a);
        sb.append(", iconRes=");
        sb.append(this.b);
        sb.append(", valueText=");
        return qub.e(R.string.pay_retention_exclusive_offer, this.c, ", descRes=", ")", sb);
    }
}
