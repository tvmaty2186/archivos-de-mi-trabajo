package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.PurchaseFailReportInfo;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.bean.SubScribeSuccessPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.dialog.control.a;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.player.report.PopPosition;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class up0 implements nc8 {
    public final /* synthetic */ BookRechargeDialog a;

    public up0(BookRechargeDialog bookRechargeDialog) {
        this.a = bookRechargeDialog;
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
        BookRechargeDialog bookRechargeDialog = this.a;
        if (bookRechargeDialog.getContext() != null) {
            switch (i2) {
                case 102:
                    xw5 xw5VarB = bookRechargeDialog.B();
                    if (xw5VarB != null) {
                        xw5VarB.dismiss();
                    }
                    FragmentActivity activity = bookRechargeDialog.getActivity();
                    if (activity != null) {
                        rea.h(activity, R.string.pay_cancel);
                    }
                    break;
                case 103:
                    xw5 xw5VarB2 = bookRechargeDialog.B();
                    if (xw5VarB2 != null) {
                        xw5VarB2.dismiss();
                    }
                    na4.a.c = null;
                    rea.g(R.string.google_pay_not_available);
                    break;
                case 104:
                case 107:
                default:
                    xw5 xw5VarB3 = bookRechargeDialog.B();
                    if (xw5VarB3 != null) {
                        xw5VarB3.dismiss();
                    }
                    PurchaseFailReportInfo purchaseFailReportInfo = new PurchaseFailReportInfo();
                    purchaseFailReportInfo.setSceneName("chap_play_scene");
                    purchaseFailReportInfo.setPageName(bookRechargeDialog.D());
                    BookChapterEntity bookChapterEntityA = bookRechargeDialog.A();
                    purchaseFailReportInfo.setBookId(bookChapterEntityA != null ? bookChapterEntityA.getBook_id() : null);
                    BookChapterEntity bookChapterEntityA2 = bookRechargeDialog.A();
                    purchaseFailReportInfo.setChapterId(bookChapterEntityA2 != null ? bookChapterEntityA2.getChapter_id() : null);
                    BookChapterEntity bookChapterEntityA3 = bookRechargeDialog.A();
                    purchaseFailReportInfo.setChapterOrderId(bookChapterEntityA3 != null ? Integer.valueOf(bookChapterEntityA3.getSequence()) : null);
                    purchaseFailReportInfo.setSkuPayType(bookRechargeDialog.n);
                    FragmentActivity fragmentActivityRequireActivity = bookRechargeDialog.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    new oc2(fragmentActivityRequireActivity, purchaseFailReportInfo, webPayConfig, num, (up0) bookRechargeDialog.w.getValue()).s();
                    break;
                case 105:
                    xw5 xw5VarB4 = bookRechargeDialog.B();
                    if (xw5VarB4 != null) {
                        xw5VarB4.dismiss();
                    }
                    Context contextRequireContext = bookRechargeDialog.requireContext();
                    contextRequireContext.getClass();
                    String strD = bookRechargeDialog.D();
                    BookChapterEntity bookChapterEntityA4 = bookRechargeDialog.A();
                    String book_id = bookChapterEntityA4 != null ? bookChapterEntityA4.getBook_id() : null;
                    BookChapterEntity bookChapterEntityA5 = bookRechargeDialog.A();
                    String chapter_id = bookChapterEntityA5 != null ? bookChapterEntityA5.getChapter_id() : null;
                    BookChapterEntity bookChapterEntityA6 = bookRechargeDialog.A();
                    new sc8(contextRequireContext, "chap_play_scene", strD, book_id, chapter_id, bookChapterEntityA6 != null ? Integer.valueOf(bookChapterEntityA6.getSequence()) : null, (Function0) null, 192).show();
                    break;
                case 106:
                    xw5 xw5VarB5 = bookRechargeDialog.B();
                    if (xw5VarB5 != null) {
                        xw5VarB5.dismiss();
                    }
                    break;
                case 108:
                    FragmentActivity fragmentActivityRequireActivity2 = bookRechargeDialog.requireActivity();
                    fragmentActivityRequireActivity2.getClass();
                    String strD2 = bookRechargeDialog.D();
                    BookChapterEntity bookChapterEntityA7 = bookRechargeDialog.A();
                    String book_id2 = bookChapterEntityA7 != null ? bookChapterEntityA7.getBook_id() : null;
                    BookChapterEntity bookChapterEntityA8 = bookRechargeDialog.A();
                    String chapter_id2 = bookChapterEntityA8 != null ? bookChapterEntityA8.getChapter_id() : null;
                    BookChapterEntity bookChapterEntityA9 = bookRechargeDialog.A();
                    a.a(fragmentActivityRequireActivity2, "chap_play_scene", strD2, book_id2, chapter_id2, bookChapterEntityA9 != null ? Integer.valueOf(bookChapterEntityA9.getSequence()) : null, str, new rp0(bookRechargeDialog, 10), null, new rp0(bookRechargeDialog, 11), 256);
                    break;
            }
        }
        bookRechargeDialog.q = null;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        String chapter_id;
        String book_id;
        List<SkuDetail> ads_free_list;
        UserInfoDetail user_info;
        BookRechargeDialog bookRechargeDialog = this.a;
        BookChapterEntity bookChapterEntityA = bookRechargeDialog.A();
        if (bookChapterEntityA != null) {
            if (bookRechargeDialog.I()) {
                if (bookChapterEntityA.getUnlock_coins() <= xxa.a.y()) {
                    bookRechargeDialog.o = true;
                }
            } else if (bookChapterEntityA.getUnlock_coins() <= xxa.a.j()) {
                bookRechargeDialog.o = true;
            }
        }
        UserInfo userInfoB = xxa.a.B();
        if (userInfoB != null && (user_info = userInfoB.getUser_info()) != null) {
            user_info.set_pay(1);
        }
        StoreSkuInfo storeSkuInfo = gf8.f2860i.a;
        if (storeSkuInfo != null && (ads_free_list = storeSkuInfo.getAds_free_list()) != null) {
            ads_free_list.clear();
        }
        xw5 xw5VarB = bookRechargeDialog.B();
        if (xw5VarB != null) {
            xw5VarB.dismiss();
        }
        int i6 = bookRechargeDialog.n;
        SkuDetail skuDetail = bookRechargeDialog.q;
        if (i6 == 13) {
            VipSkuDetail vipSkuDetail = skuDetail instanceof VipSkuDetail ? (VipSkuDetail) skuDetail : null;
            SubScribeSuccessPopupInfo subSuccessPopup = vipSkuDetail != null ? vipSkuDetail.getSubSuccessPopup() : null;
            Context context = bookRechargeDialog.getContext();
            if (context != null) {
                String strD = bookRechargeDialog.D();
                BookChapterEntity bookChapterEntityA2 = bookRechargeDialog.A();
                String str = (bookChapterEntityA2 == null || (book_id = bookChapterEntityA2.getBook_id()) == null) ? "" : book_id;
                BookChapterEntity bookChapterEntityA3 = bookRechargeDialog.A();
                String str2 = (bookChapterEntityA3 == null || (chapter_id = bookChapterEntityA3.getChapter_id()) == null) ? "" : chapter_id;
                BookChapterEntity bookChapterEntityA4 = bookRechargeDialog.A();
                t57.l(context, "chap_play_scene", strD, str, str2, Integer.valueOf(bookChapterEntityA4 != null ? bookChapterEntityA4.getSequence() : 0), PopPosition.FAST_PAY.getValue(), bookRechargeDialog.f813i, subSuccessPopup, bookRechargeDialog.getChildFragmentManager(), new y4(bookRechargeDialog, 4));
            }
        } else if (skuDetail != null && skuDetail.getType() == 19 && bookRechargeDialog.I()) {
            FragmentActivity activity = bookRechargeDialog.getActivity();
            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            xw5 xw5VarB2 = bookRechargeDialog.B();
            gn4 gn4Var = new gn4(null, (c) bookRechargeDialog.l.getValue(), 1);
            SkuDetail skuDetail2 = bookRechargeDialog.q;
            skuDetail2.getClass();
            com.newleaf.app.android.victor.manager.a.g(appCompatActivity, xw5VarB2, gn4Var, skuDetail2.getGid(), new pp0(bookRechargeDialog, 6));
        } else {
            BookRechargeDialog.y(bookRechargeDialog);
        }
        bookRechargeDialog.q = null;
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }
}
