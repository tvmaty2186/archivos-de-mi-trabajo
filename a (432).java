package com.newleaf.app.android.victor.manager;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import com.newleaf.app.android.victor.player.bean.IAPGiftInfo;
import com.newleaf.app.android.victor.player.bean.UnlockModelBean;
import defpackage.gn4;
import defpackage.h63;
import defpackage.ia7;
import defpackage.nr;
import defpackage.p57;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.y02;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static void a(AppCompatActivity appCompatActivity, xw5 xw5Var, gn4 gn4Var, boolean z, Function1 function1, Function1 function2, Function0 function0, ia7 ia7Var) {
        UnlockModelBean unlockModelBean;
        com.newleaf.app.android.victor.player.view.h hVar = gn4Var.a;
        if (hVar != null) {
            unlockModelBean = hVar.l1;
        } else {
            com.crazymaple.reelshort.novel.read.activity.c cVar = gn4Var.b;
            unlockModelBean = cVar != null ? cVar.D : null;
        }
        IAPGiftInfo iapGiftInfo = unlockModelBean != null ? unlockModelBean.getIapGiftInfo() : null;
        if (iapGiftInfo == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        int giftPopPosition = iapGiftInfo.getGiftPopPosition();
        if (giftPopPosition == 0 || giftPopPosition == 1) {
            if (!z) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            if (e() < iapGiftInfo.getPopWhenClosePanelNum()) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            int gid = iapGiftInfo.getGid();
            boolean z2 = iapGiftInfo.getGiftPopPosition() == 1;
            if (xw5Var != null) {
                xw5Var.show();
            }
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, new IAPGiftManager$activeGiftBag$2(xw5Var, function1, null), new IAPGiftManager$activeGiftBag$3(gid, appCompatActivity, z2, xw5Var, function2, gn4Var, function1, function0, ia7Var, null));
            return;
        }
        if (giftPopPosition != 2) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (z) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (c() < iapGiftInfo.getPopWhenClosePanelNum()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        int gid2 = iapGiftInfo.getGid();
        if (xw5Var != null) {
            xw5Var.show();
        }
        Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new IAPGiftManager$activeGiftBag$2(xw5Var, function1, null), new IAPGiftManager$activeGiftBag$3(gid2, appCompatActivity, true, xw5Var, function2, gn4Var, function1, function0, ia7Var, null));
    }

    public static void b(UnlockModelBean unlockModelBean) {
        if (unlockModelBean == null || unlockModelBean.getIapGiftInfo() == null) {
            return;
        }
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        com.newleaf.app.android.victor.util.g.X(Integer.valueOf(c() + 1), y02.i(xxa.a.z(), "key_close_panel_count_"));
    }

    public static int c() {
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        return ((Number) com.newleaf.app.android.victor.util.g.E(0, y02.i(xxa.a.z(), "key_close_panel_count_"))).intValue();
    }

    public static void d(UnlockModelBean unlockModelBean) {
        if (unlockModelBean == null || unlockModelBean.getIapGiftInfo() == null) {
            return;
        }
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        com.newleaf.app.android.victor.util.g.X(Integer.valueOf(e() + 1), y02.i(xxa.a.z(), "key_open_panel_count_"));
    }

    public static int e() {
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        return ((Number) com.newleaf.app.android.victor.util.g.E(1, y02.i(xxa.a.z(), "key_open_panel_count_"))).intValue();
    }

    public static void f() {
        String strA = xxa.a.A();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/lottery-incentive/duration-card/pause", new LotteryDurationCardManager$pauseAfterSubscriptionSuccess$2(strA, null), new LotteryDurationCardManager$pauseAfterSubscriptionSuccess$3(strA, null));
    }

    public static void g(AppCompatActivity appCompatActivity, xw5 xw5Var, gn4 gn4Var, int i2, Function1 function1) {
        if (xw5Var != null) {
            xw5Var.show();
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new IAPGiftManager$queryIAPGiftSign$1(xw5Var, function1, null), new IAPGiftManager$queryIAPGiftSign$2(i2, appCompatActivity, gn4Var, function1, xw5Var, null));
    }

    public static void h(Context context) {
        context.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new CalendarInfoReportManager$reportCalendarInfo$1(context, null));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static void i(AppCompatActivity appCompatActivity, IAPGiftActiveInfo iAPGiftActiveInfo, gn4 gn4Var, Function1 function1, Function0 function0, Function0 function2) {
        BookChapterEntity bookChapterEntityK;
        String book_id;
        String str;
        BookChapterEntity bookChapterEntityK2;
        String t_book_id;
        String str2;
        BookChapterEntity bookChapterEntityK3;
        String chapter_id;
        String str3;
        BookChapterEntity bookChapterEntityK4;
        Integer numValueOf;
        Integer num;
        String str4;
        String str5;
        appCompatActivity.getClass();
        iAPGiftActiveInfo.getClass();
        gn4Var.getClass();
        function1.getClass();
        com.newleaf.app.android.victor.player.view.h hVar = gn4Var.a;
        com.crazymaple.reelshort.novel.read.activity.c cVar = gn4Var.b;
        String str6 = null;
        if (hVar != null) {
            EpisodeEntity episodeEntity = hVar.F;
            if (episodeEntity != null) {
                book_id = episodeEntity.getBook_id();
                str = book_id;
            } else {
                str = null;
            }
        } else if (cVar == null || (bookChapterEntityK = cVar.k()) == null) {
            str = null;
        } else {
            book_id = bookChapterEntityK.getBook_id();
            str = book_id;
        }
        if (hVar != null) {
            EpisodeEntity episodeEntity2 = hVar.F;
            if (episodeEntity2 != null) {
                t_book_id = episodeEntity2.getT_book_id();
                str2 = t_book_id;
            } else {
                str2 = null;
            }
        } else if (cVar == null || (bookChapterEntityK2 = cVar.k()) == null) {
            str2 = null;
        } else {
            t_book_id = bookChapterEntityK2.getT_book_id();
            str2 = t_book_id;
        }
        if (hVar != null) {
            EpisodeEntity episodeEntity3 = hVar.F;
            if (episodeEntity3 != null) {
                chapter_id = episodeEntity3.getChapter_id();
                str3 = chapter_id;
            } else {
                str3 = null;
            }
        } else if (cVar == null || (bookChapterEntityK3 = cVar.k()) == null) {
            str3 = null;
        } else {
            chapter_id = bookChapterEntityK3.getChapter_id();
            str3 = chapter_id;
        }
        if (hVar != null) {
            EpisodeEntity episodeEntity4 = hVar.F;
            if (episodeEntity4 != null) {
                numValueOf = Integer.valueOf(episodeEntity4.getSerial_number());
                num = numValueOf;
            } else {
                num = null;
            }
        } else if (cVar == null || (bookChapterEntityK4 = cVar.k()) == null) {
            num = null;
        } else {
            numValueOf = Integer.valueOf(bookChapterEntityK4.getSequence());
            num = numValueOf;
        }
        if (hVar == null) {
            if (cVar != null) {
                str5 = cVar.l;
            } else {
                str4 = null;
            }
            if (hVar != null) {
                str6 = hVar.x1;
            } else if (cVar != null) {
                str6 = cVar.k;
            }
            IAPGiftWebDialog iAPGiftWebDialogH = p57.h("player", "chap_play_scene", iAPGiftActiveInfo, str, str2, str3, num, str4, str6);
            iAPGiftWebDialogH.m = new nr(2, function2);
            iAPGiftWebDialogH.l = new h63(11, function0, function1);
            w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            iAPGiftWebDialogH.D(supportFragmentManager);
        }
        str5 = hVar.R0;
        str4 = str5;
        if (hVar != null) {
            str6 = hVar.x1;
        } else if (cVar != null) {
            str6 = cVar.k;
        }
        IAPGiftWebDialog iAPGiftWebDialogH2 = p57.h("player", "chap_play_scene", iAPGiftActiveInfo, str, str2, str3, num, str4, str6);
        iAPGiftWebDialogH2.m = new nr(2, function2);
        iAPGiftWebDialogH2.l = new h63(11, function0, function1);
        w supportFragmentManager2 = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager2.getClass();
        iAPGiftWebDialogH2.D(supportFragmentManager2);
    }
}
