package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.reelshort.common.base.a;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rp0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ BookRechargeDialog b;

    public /* synthetic */ rp0(BookRechargeDialog bookRechargeDialog, int i2) {
        this.a = i2;
        this.b = bookRechargeDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String unlock_yen_price;
        int i2 = this.a;
        String str = "";
        boolean z = false;
        BookRechargeDialog bookRechargeDialog = this.b;
        switch (i2) {
            case 0:
                BookChapterEntity bookChapterEntityA = bookRechargeDialog.A();
                if (bookChapterEntityA != null) {
                    a.y(bookRechargeDialog.C(), bookChapterEntityA.getBook_id(), false, null, null, 28);
                }
                return Unit.a;
            case 1:
                BookChapterEntity bookChapterEntityA2 = bookRechargeDialog.A();
                if (bookChapterEntityA2 != null) {
                    bookRechargeDialog.K("iap_icon_click");
                    int i3 = StoreActivity.E;
                    Context context = bookRechargeDialog.getContext();
                    context.getClass();
                    AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                    String strD = bookRechargeDialog.D();
                    String book_id = bookChapterEntityA2.getBook_id();
                    String t_book_id = bookChapterEntityA2.getT_book_id();
                    ql4.G(appCompatActivity, 102, strD, "store_from_fast_pay", new EnterStoreBookData(book_id, t_book_id != null ? t_book_id : "", bookChapterEntityA2.getChapter_id(), bookChapterEntityA2.getSequence()), bookRechargeDialog.C().D.getUnlock_flow(), bookRechargeDialog.C().l, (768 & 128) != 0 ? "" : bookRechargeDialog.I() ? "novel" : "comic", "", "", bookRechargeDialog.C().k, bookRechargeDialog.C().D.getPay_mode(), "player");
                }
                return Unit.a;
            case 2:
                bookRechargeDialog.K("vip_icon_click");
                BookChapterEntity bookChapterEntityA3 = bookRechargeDialog.A();
                if (bookChapterEntityA3 != null) {
                    Context context2 = bookRechargeDialog.getContext();
                    context2.getClass();
                    ql4.E((AppCompatActivity) context2, bookRechargeDialog.D(), bookChapterEntityA3.getT_book_id(), bookChapterEntityA3.getBook_id(), bookChapterEntityA3.getChapter_id(), Integer.valueOf(bookChapterEntityA3.getSequence()), 111, bookRechargeDialog.C().l, bookRechargeDialog.C().k, bookRechargeDialog.C().D.getPay_mode(), bookRechargeDialog.I() ? "novel" : "comic", VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                }
                return Unit.a;
            case 3:
                bookRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 4:
                bookRechargeDialog.dismissAllowingStateLoss();
                return Unit.a;
            case 5:
                BookChapterEntity bookChapterEntityA4 = bookRechargeDialog.A();
                if (bookChapterEntityA4 != null) {
                    a.y(bookRechargeDialog.C(), bookChapterEntityA4.getBook_id(), false, new pp0(bookRechargeDialog, 3), null, 18);
                }
                return Unit.a;
            case 6:
                try {
                    Context contextRequireContext = bookRechargeDialog.requireContext();
                    contextRequireContext.getClass();
                    return new xw5(contextRequireContext);
                } catch (Exception unused) {
                    return null;
                }
            case 7:
                Bundle arguments = bookRechargeDialog.getArguments();
                if (arguments != null && arguments.getInt("entry_type") == 4) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                return new up0(bookRechargeDialog);
            case 9:
                String fastPayPriceTitle = bookRechargeDialog.C().D.getFastPayPriceTitle();
                if (fastPayPriceTitle == null || fastPayPriceTitle.length() == 0) {
                    return null;
                }
                if (!StringsKt.M(fastPayPriceTitle, "-F_P-", false)) {
                    return fastPayPriceTitle;
                }
                BookChapterEntity bookChapterEntityA5 = bookRechargeDialog.A();
                if (bookChapterEntityA5 != null && (unlock_yen_price = bookChapterEntityA5.getUnlock_yen_price()) != null) {
                    str = unlock_yen_price;
                }
                return d.u(fastPayPriceTitle, "-F_P-", str, false);
            case 10:
                bookRechargeDialog.M();
                return Unit.a;
            default:
                xw5 xw5VarB = bookRechargeDialog.B();
                if (xw5VarB != null) {
                    xw5VarB.dismiss();
                }
                return Unit.a;
        }
    }
}
