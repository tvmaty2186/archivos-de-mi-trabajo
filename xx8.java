package defpackage;

import com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentDialog$State;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class xx8 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[ResumeSubscriptionPaymentDialog$State.values().length];
        try {
            iArr[ResumeSubscriptionPaymentDialog$State.REQUEST_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ResumeSubscriptionPaymentDialog$State.RETRY_PAYMENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ResumeSubscriptionPaymentDialog$State.CONFIRM_PAYMENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ResumeSubscriptionPaymentDialog$State.PAYMENT_FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
}
