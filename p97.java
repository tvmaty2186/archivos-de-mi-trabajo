package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.read.activity.c;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$observe$lambda$0$$inlined$withOnResumedTryCatch$1;
import com.crazymaple.reelshort.novel.read.fragment.NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.ad.mapleAd.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p97 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelControlPanelFragment b;

    public /* synthetic */ p97(NovelControlPanelFragment novelControlPanelFragment, int i2) {
        this.a = i2;
        this.b = novelControlPanelFragment;
    }

    /* JADX WARN: Code duplicated, block: B:216:0x0552  */
    /* JADX WARN: Code duplicated, block: B:230:0x0610  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        BookChapterEntity bookChapterEntityK;
        int i3;
        BookChapterEntity bookChapterEntityK2;
        String book_share_url;
        Window window;
        Window window2;
        Window window3;
        String str;
        List<String> grade_tag;
        View viewInflate;
        int i4 = this.a;
        String str2 = "";
        NovelControlPanelFragment novelControlPanelFragment = this.b;
        switch (i4) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    ki1.C(b.a(novelControlPanelFragment), null, null, new NovelControlPanelFragment$observe$lambda$0$$inlined$withOnResumedTryCatch$1(novelControlPanelFragment, null, novelControlPanelFragment), 3);
                }
                return Unit.a;
            case 1:
                ((Integer) obj).getClass();
                e14 e14Var = (e14) novelControlPanelFragment.k();
                AppCompatTextView appCompatTextView = e14Var.I;
                AppCompatTextView appCompatTextView2 = e14Var.H;
                AppCompatTextView appCompatTextView3 = e14Var.L;
                AppCompatTextView appCompatTextView4 = e14Var.K;
                AppCompatTextView appCompatTextView5 = e14Var.J;
                ImageView imageView = e14Var.D;
                ImageView imageView2 = e14Var.E;
                ImageView imageView3 = e14Var.z;
                ImageView imageView4 = e14Var.y;
                ImageView imageView5 = e14Var.C;
                ImageView imageView6 = e14Var.A;
                FrameLayout frameLayout = e14Var.v;
                LinearLayout linearLayout = e14Var.w;
                LinearLayout linearLayout2 = e14Var.u;
                LinearLayout linearLayout3 = e14Var.t;
                ImageView imageView7 = e14Var.B;
                FrameLayout frameLayout2 = e14Var.s;
                sw4 sw4Var = e14Var.F;
                int board_bg_type = nba.d().getBoard_bg_type();
                ConstraintLayout constraintLayout = e14Var.r;
                if (board_bg_type == 0) {
                    constraintLayout.setBackgroundResource(R.color.backgrounds_background_2);
                    sw4Var.s.setBackgroundResource(R.color.backgrounds_background_2);
                    frameLayout2.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
                    linearLayout3.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
                    linearLayout2.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
                    linearLayout.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
                    frameLayout.setBackgroundResource(R.drawable.bg_button_secondary_normal_r4);
                    imageView6.setColorFilter(0);
                    imageView5.setColorFilter(0);
                    imageView4.setColorFilter(0);
                    BookChapterEntity bookChapterEntityK3 = novelControlPanelFragment.A().k();
                    if (bookChapterEntityK3 != null) {
                        i3 = 1;
                        if (bookChapterEntityK3.is_collect() != 1) {
                        }
                        bookChapterEntityK2 = novelControlPanelFragment.A().k();
                        if (bookChapterEntityK2 != null || bookChapterEntityK2.is_like() != i3) {
                            imageView7.setImageResource(R.drawable.read_icon_like_none);
                        }
                        imageView7.setColorFilter(0);
                        imageView2.setColorFilter(0);
                        imageView.setColorFilter(0);
                        appCompatTextView5.setTextColor(ji1.g(R.color.texticon_primary));
                        appCompatTextView4.setTextColor(ji1.g(R.color.texticon_primary));
                        appCompatTextView3.setTextColor(ji1.g(R.color.texticon_primary));
                        sw4Var.r.setColorFilter(0);
                        sw4Var.u.setTextColor(ji1.g(R.color.texticon_primary));
                        appCompatTextView2.setTextColor(ji1.g(R.color.texticon_secondary));
                        appCompatTextView.setTextColor(ji1.g(R.color.texticon_tertiary));
                    } else {
                        i3 = 1;
                    }
                    imageView3.setImageResource(R.drawable.read_icon_collection_none);
                    bookChapterEntityK2 = novelControlPanelFragment.A().k();
                    if (bookChapterEntityK2 != null) {
                        imageView7.setImageResource(R.drawable.read_icon_like_none);
                    } else {
                        imageView7.setImageResource(R.drawable.read_icon_like_none);
                    }
                    imageView7.setColorFilter(0);
                    imageView2.setColorFilter(0);
                    imageView.setColorFilter(0);
                    appCompatTextView5.setTextColor(ji1.g(R.color.texticon_primary));
                    appCompatTextView4.setTextColor(ji1.g(R.color.texticon_primary));
                    appCompatTextView3.setTextColor(ji1.g(R.color.texticon_primary));
                    sw4Var.r.setColorFilter(0);
                    sw4Var.u.setTextColor(ji1.g(R.color.texticon_primary));
                    appCompatTextView2.setTextColor(ji1.g(R.color.texticon_secondary));
                    appCompatTextView.setTextColor(ji1.g(R.color.texticon_tertiary));
                } else {
                    constraintLayout.setBackgroundResource(R.color.novel_backgrounds_background_2);
                    sw4Var.s.setBackgroundResource(R.color.novel_backgrounds_background_2);
                    frameLayout2.setBackgroundResource(R.drawable.bg_background_background_1_r4);
                    linearLayout3.setBackgroundResource(R.drawable.bg_background_background_1_r4);
                    linearLayout2.setBackgroundResource(R.drawable.bg_background_background_1_r4);
                    linearLayout.setBackgroundResource(R.drawable.bg_background_background_1_r4);
                    frameLayout.setBackgroundResource(R.drawable.bg_background_background_1_r4);
                    imageView6.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                    imageView5.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                    frameLayout2.setBackgroundResource(R.drawable.bg_background_background_1_r4);
                    imageView4.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                    BookChapterEntity bookChapterEntityK4 = novelControlPanelFragment.A().k();
                    if (bookChapterEntityK4 != null) {
                        i2 = 1;
                        if (bookChapterEntityK4.is_collect() != 1) {
                        }
                        bookChapterEntityK = novelControlPanelFragment.A().k();
                        if (bookChapterEntityK != null || bookChapterEntityK.is_like() != i2) {
                            imageView7.setImageResource(R.drawable.read_icon_like_none_black);
                        }
                        imageView2.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                        imageView.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                        appCompatTextView5.setTextColor(ji1.g(R.color.novel_texticon_primary));
                        appCompatTextView4.setTextColor(ji1.g(R.color.novel_texticon_primary));
                        appCompatTextView3.setTextColor(ji1.g(R.color.novel_texticon_primary));
                        sw4Var.r.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                        sw4Var.u.setTextColor(ji1.g(R.color.novel_texticon_primary));
                        appCompatTextView2.setTextColor(ji1.g(R.color.novel_texticon_secondary));
                        appCompatTextView.setTextColor(ji1.g(R.color.novel_texticon_tertiary));
                    } else {
                        i2 = 1;
                    }
                    imageView3.setImageResource(R.drawable.read_icon_collection_none_black);
                    bookChapterEntityK = novelControlPanelFragment.A().k();
                    if (bookChapterEntityK != null) {
                        imageView7.setImageResource(R.drawable.read_icon_like_none_black);
                    } else {
                        imageView7.setImageResource(R.drawable.read_icon_like_none_black);
                    }
                    imageView2.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                    imageView.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                    appCompatTextView5.setTextColor(ji1.g(R.color.novel_texticon_primary));
                    appCompatTextView4.setTextColor(ji1.g(R.color.novel_texticon_primary));
                    appCompatTextView3.setTextColor(ji1.g(R.color.novel_texticon_primary));
                    sw4Var.r.setColorFilter(ji1.g(R.color.novel_texticon_primary));
                    sw4Var.u.setTextColor(ji1.g(R.color.novel_texticon_primary));
                    appCompatTextView2.setTextColor(ji1.g(R.color.novel_texticon_secondary));
                    appCompatTextView.setTextColor(ji1.g(R.color.novel_texticon_tertiary));
                }
                return Unit.a;
            case 2:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                if (bookChapterEntity == null) {
                    return Unit.a;
                }
                if (!novelControlPanelFragment.A().A) {
                    novelControlPanelFragment.A().A = true;
                    FragmentActivity fragmentActivityRequireActivity = novelControlPanelFragment.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    xw3 xw3Var = new xw3(fragmentActivityRequireActivity, bookChapterEntity.getAdult_content_remind_text(), bookChapterEntity.getBook_id(), bookChapterEntity.tBookId(), 0, bookChapterEntity.getAdult_content_remind(), new r55(23, bookChapterEntity, novelControlPanelFragment), new q97(novelControlPanelFragment, 13));
                    xw3Var.o = "novel_reader";
                    xw3Var.show();
                }
                return Unit.a;
            case 3:
                BookChapterEntity bookChapterEntity2 = (BookChapterEntity) obj;
                if (bookChapterEntity2 != null) {
                    Context context = novelControlPanelFragment.getContext();
                    AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                    if (appCompatActivity != null) {
                        sg sgVar = new sg(novelControlPanelFragment, 1);
                        Lazy lazy = g.u;
                        n39.o().o(sgVar);
                        a aVar = a.a;
                        a.o(sgVar);
                        AdvUnlockEntity advUnlock = bookChapterEntity2.getAdvUnlock();
                        List<Integer> adPriority = advUnlock != null ? advUnlock.getAdPriority() : null;
                        String str3 = novelControlPanelFragment.A().l;
                        if (str3 == null) {
                            str3 = "";
                        }
                        xc xcVar = (xc) novelControlPanelFragment.f823i.getValue();
                        AdReportInfo adReportInfoConvertToAdReportInfo = bookChapterEntity2.convertToAdReportInfo();
                        adReportInfoConvertToAdReportInfo.setBookType(4);
                        adReportInfoConvertToAdReportInfo.setLocation(20002);
                        adReportInfoConvertToAdReportInfo.setPlayTraceId(novelControlPanelFragment.A().l);
                        Unit unit = Unit.a;
                        gc1.l(appCompatActivity, adPriority, bookChapterEntity2, str3, xcVar, sgVar, adReportInfoConvertToAdReportInfo, null);
                    }
                }
                return Unit.a;
            case 4:
                ((Integer) obj).getClass();
                novelControlPanelFragment.q = false;
                return Unit.a;
            case 5:
                bw4 bw4Var = novelControlPanelFragment.k;
                if (bw4Var != null) {
                    novelControlPanelFragment.f822h.removeCallbacks(bw4Var);
                    bw4Var.run();
                }
                return Unit.a;
            case 6:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ki1.C(b.a(novelControlPanelFragment), null, null, new NovelControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1(novelControlPanelFragment, null, bool.booleanValue(), novelControlPanelFragment), 3);
                return Unit.a;
            case 7:
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                shareReportParams.getClass();
                shareReportParams.setSceneName("chap_play_scene");
                shareReportParams.setPageName("novel_reader");
                shareReportParams.setBookId(novelControlPanelFragment.A().S());
                shareReportParams.setChapterId(novelControlPanelFragment.A().T());
                shareReportParams.setChapOrder(novelControlPanelFragment.A().V());
                shareReportParams.setTBookId(novelControlPanelFragment.A().W());
                String str4 = novelControlPanelFragment.A().l;
                if (str4 == null) {
                    str4 = "";
                }
                shareReportParams.setTraceId(str4);
                shareReportParams.setUserScene("");
                String str5 = novelControlPanelFragment.A().k;
                if (str5 == null) {
                    str5 = "";
                }
                shareReportParams.setReportInfo(str5);
                BookChapterEntity bookChapterEntityK5 = novelControlPanelFragment.A().k();
                if (bookChapterEntityK5 != null && (book_share_url = bookChapterEntityK5.getBook_share_url()) != null) {
                    str2 = book_share_url;
                }
                shareReportParams.setShareUrl(str2);
                return Unit.a;
            case 8:
                novelControlPanelFragment.A().t().setValue(Boolean.FALSE);
                novelControlPanelFragment.z();
                return Unit.a;
            case 9:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null) {
                    return Unit.a;
                }
                if (Intrinsics.b(novelControlPanelFragment.A().R, bool2)) {
                    return Unit.a;
                }
                novelControlPanelFragment.A().R = bool2;
                try {
                    if (novelControlPanelFragment.getContext() != null) {
                        if (bool2.booleanValue()) {
                            Context context2 = novelControlPanelFragment.getContext();
                            AppCompatActivity appCompatActivity2 = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                            if (appCompatActivity2 != null && (window2 = appCompatActivity2.getWindow()) != null) {
                                u8b.x(window2);
                            }
                            novelControlPanelFragment.D();
                        } else {
                            Context context3 = novelControlPanelFragment.getContext();
                            AppCompatActivity appCompatActivity3 = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
                            if (appCompatActivity3 != null && (window = appCompatActivity3.getWindow()) != null) {
                                u8b.j(window, true);
                            }
                            novelControlPanelFragment.B();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 10:
                Boolean bool3 = (Boolean) obj;
                ((e14) novelControlPanelFragment.k()).F.d.setVisibility(bool3.booleanValue() ? 0 : 8);
                Context context4 = novelControlPanelFragment.getContext();
                AppCompatActivity appCompatActivity4 = context4 instanceof AppCompatActivity ? (AppCompatActivity) context4 : null;
                if (appCompatActivity4 != null && (window3 = appCompatActivity4.getWindow()) != null) {
                    u8b.k(window3, true);
                }
                novelControlPanelFragment.A().R = bool3;
                return Unit.a;
            case 11:
                BookChapterEntity bookChapterEntity3 = (BookChapterEntity) obj;
                if (bookChapterEntity3 == null) {
                    return Unit.a;
                }
                Handler handler = novelControlPanelFragment.f822h;
                ((e14) novelControlPanelFragment.k()).F.u.setText(bookChapterEntity3.getBook_title());
                novelControlPanelFragment.v(bookChapterEntity3);
                novelControlPanelFragment.x(bookChapterEntity3);
                AppCompatTextView appCompatTextView6 = ((e14) novelControlPanelFragment.k()).H;
                appCompatTextView6.getClass();
                String chapter_name = bookChapterEntity3.getChapter_name();
                appCompatTextView6.setVisibility((chapter_name == null || chapter_name.length() == 0) ? 8 : 0);
                AppCompatTextView appCompatTextView7 = ((e14) novelControlPanelFragment.k()).H;
                String chapter_name2 = bookChapterEntity3.getChapter_name();
                appCompatTextView7.setText(chapter_name2 != null ? chapter_name2 : "");
                AppCompatTextView appCompatTextView8 = ((e14) novelControlPanelFragment.k()).I;
                String strO = ji1.o(R.string.content_chapter_order);
                appCompatTextView8.setText(strO != null ? d.u(d.u(strO, "-curIndex-", String.valueOf(bookChapterEntity3.getSequence()), false), "-total-", String.valueOf(bookChapterEntity3.getChapter_count()), false) : null);
                if (bookChapterEntity3.isAdultLeveAgree()) {
                    try {
                        if (!novelControlPanelFragment.A().u && k.k.r().getPlayer_grade_switch()) {
                            BookChapterEntity bookChapterEntityK6 = novelControlPanelFragment.A().k();
                            if (!ji1.s(bookChapterEntityK6 != null ? bookChapterEntityK6.getGrade_tag() : null)) {
                                ((e14) novelControlPanelFragment.k()).x.q.setVisibility(0);
                                AppCompatTextView appCompatTextView9 = ((e14) novelControlPanelFragment.k()).x.r;
                                Locale locale = Locale.ENGLISH;
                                String strO2 = ji1.o(R.string.rated);
                                strO2.getClass();
                                BookChapterEntity bookChapterEntityK7 = novelControlPanelFragment.A().k();
                                if (bookChapterEntityK7 == null || (grade_tag = bookChapterEntityK7.getGrade_tag()) == null || (str = grade_tag.get(0)) == null) {
                                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                }
                                appCompatTextView9.setText(String.format(locale, strO2, Arrays.copyOf(new Object[]{str}, 1)));
                                BookChapterEntity bookChapterEntityK8 = novelControlPanelFragment.A().k();
                                if (TextUtils.isEmpty(bookChapterEntityK8 != null ? bookChapterEntityK8.getGrade_content() : null)) {
                                    ((e14) novelControlPanelFragment.k()).x.s.setVisibility(8);
                                } else {
                                    ((e14) novelControlPanelFragment.k()).x.s.setVisibility(0);
                                    AppCompatTextView appCompatTextView10 = ((e14) novelControlPanelFragment.k()).x.s;
                                    BookChapterEntity bookChapterEntityK9 = novelControlPanelFragment.A().k();
                                    appCompatTextView10.setText(bookChapterEntityK9 != null ? bookChapterEntityK9.getGrade_content() : null);
                                }
                                handler.postDelayed(new zo6(novelControlPanelFragment, 17), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                            }
                        }
                        novelControlPanelFragment.A().u = true;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    break;
                }
                if (!novelControlPanelFragment.j && bookChapterEntity3.isAdultLeveAgree()) {
                    novelControlPanelFragment.j = true;
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    if (!g58Var.a("novel_read_guide_showed", false).booleanValue()) {
                        ViewStub viewStub = (ViewStub) ((e14) novelControlPanelFragment.k()).M.a;
                        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                            bw4 bw4Var2 = new bw4((f6b) z02.a(viewInflate), 14, viewInflate, novelControlPanelFragment);
                            novelControlPanelFragment.k = bw4Var2;
                            handler.postDelayed(bw4Var2, 4000L);
                        }
                        g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var2.g("novel_read_guide_showed", true);
                    }
                }
                novelControlPanelFragment.y(bookChapterEntity3);
                if (novelControlPanelFragment.A().W.getValue() == null) {
                    if (bookChapterEntity3.isReadEnable()) {
                        novelControlPanelFragment.A().W.setValue(Boolean.TRUE);
                    } else {
                        novelControlPanelFragment.A().X.setValue(Boolean.TRUE);
                    }
                }
                if (!Intrinsics.b(novelControlPanelFragment.A().d0, bookChapterEntity3.getChapter_id())) {
                    c cVarA = novelControlPanelFragment.A();
                    String str6 = novelControlPanelFragment.A().g;
                    str6.getClass();
                    String next_chapter_id = bookChapterEntity3.getNext_chapter_id();
                    if (next_chapter_id != null) {
                        c.R(cVarA, str6, next_chapter_id, true, false, false, null, null, null, new t97(2, cVarA, next_chapter_id), null, 1776);
                    }
                }
                novelControlPanelFragment.A().n().postValue(bookChapterEntity3.getPrev_chapter_id());
                novelControlPanelFragment.A().m().postValue(bookChapterEntity3.getNext_chapter_id());
                c cVarA2 = novelControlPanelFragment.A();
                String chapter_id = bookChapterEntity3.getChapter_id();
                chapter_id.getClass();
                cVarA2.d0 = chapter_id;
                return Unit.a;
            default:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 2) {
                    rea.l(R.string.content_remove_toast);
                    Observable<Object> observable = LiveEventBus.get("book_offline");
                    String strS = novelControlPanelFragment.A().S();
                    if (strS.length() == 0) {
                        strS = novelControlPanelFragment.A().g;
                    }
                    observable.post(strS);
                    FragmentActivity activity = novelControlPanelFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                return Unit.a;
        }
    }
}
