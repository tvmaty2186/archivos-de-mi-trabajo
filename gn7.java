package defpackage;

import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$PromotionKind;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$Variant;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gn7 {
    public final PayRetentionPopupHelper$Variant a;
    public final PayRetentionPopupHelper$PromotionKind b;
    public final List c;
    public final ArrayList d;

    public gn7(PayRetentionPopupHelper$Variant payRetentionPopupHelper$Variant, PayRetentionPopupHelper$PromotionKind payRetentionPopupHelper$PromotionKind, List list, ArrayList arrayList) {
        payRetentionPopupHelper$PromotionKind.getClass();
        list.getClass();
        this.a = payRetentionPopupHelper$Variant;
        this.b = payRetentionPopupHelper$PromotionKind;
        this.c = list;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn7)) {
            return false;
        }
        gn7 gn7Var = (gn7) obj;
        return this.a == gn7Var.a && this.b == gn7Var.b && Intrinsics.b(this.c, gn7Var.c) && this.d.equals(gn7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + dv9.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "PopupUiInfo(variant=" + this.a + ", channelPromotionKind=" + this.b + ", offers=" + this.c + ", fallbackComments=" + this.d + ")";
    }
}
