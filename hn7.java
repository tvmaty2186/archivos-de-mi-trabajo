package defpackage;

import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$PromotionKind;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$Variant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class hn7 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[PayRetentionPopupHelper$Variant.values().length];
        try {
            iArr[PayRetentionPopupHelper$Variant.BONUS_DISCOUNT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PayRetentionPopupHelper$Variant.BONUS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PayRetentionPopupHelper$Variant.DISCOUNT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PayRetentionPopupHelper$Variant.DIAMOND.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PayRetentionPopupHelper$Variant.FALLBACK.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[PayRetentionPopupHelper$PromotionKind.values().length];
        try {
            iArr2[PayRetentionPopupHelper$PromotionKind.BONUS.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[PayRetentionPopupHelper$PromotionKind.DIAMOND.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[PayRetentionPopupHelper$PromotionKind.DISCOUNT.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[PayRetentionPopupHelper$PromotionKind.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
}
