package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.bean.NoticeDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vi1 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yi1 b;

    public /* synthetic */ vi1(yi1 yi1Var, int i2) {
        this.a = i2;
        this.b = yi1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        yi1 yi1Var = this.b;
        switch (i2) {
            case 0:
                Context context = yi1Var.d;
                context.getClass();
                return new xw5(context);
            case 1:
                if (yi1Var.isShowing()) {
                    yi1Var.dismiss();
                }
                return Unit.a;
            default:
                NoticeDetail noticeDetail = yi1Var.l;
                yi1.r(c94.H(noticeDetail), "close");
                if (noticeDetail.getBonus() <= 0 && noticeDetail.getWatch_coupon_num() > 0) {
                    lt8.a.r0("close", noticeDetail.getWatch_coupon_book_id(), noticeDetail.getWatchCouponRange() == 3 ? "universal_movie_ticket" : "movie_ticket", noticeDetail.getWatchCouponExpireDay(), noticeDetail.getWatch_coupon_num(), "discover", "discover", "compensate_popup", "1");
                }
                yi1Var.dismiss();
                return Unit.a;
        }
    }
}
