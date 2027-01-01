package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.b;
import com.crazymaple.reelshort.comic.read.activity.c;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment;
import com.crazymaple.reelshort.comic.read.fragment.ComicControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.util.g;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mf1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicControlPanelFragment b;

    public /* synthetic */ mf1(ComicControlPanelFragment comicControlPanelFragment, int i2) {
        this.a = i2;
        this.b = comicControlPanelFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Window window;
        Window window2;
        Window window3;
        String str;
        List<String> grade_tag;
        String strO;
        View viewInflate;
        String book_share_url;
        int i2 = this.a;
        String str2 = "";
        int i3 = 2;
        String str3 = null;
        ComicControlPanelFragment comicControlPanelFragment = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                if (Intrinsics.b(comicControlPanelFragment.y().R, Boolean.TRUE)) {
                    ((ez3) comicControlPanelFragment.k()).r.setTranslationY(0.0f);
                    ((ez3) comicControlPanelFragment.k()).C.d.setTranslationY(0.0f);
                }
                return Unit.a;
            case 1:
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    return Unit.a;
                }
                if (Intrinsics.b(comicControlPanelFragment.y().R, bool)) {
                    return Unit.a;
                }
                comicControlPanelFragment.y().R = bool;
                try {
                    if (comicControlPanelFragment.getContext() != null) {
                        if (bool.booleanValue()) {
                            Context context = comicControlPanelFragment.getContext();
                            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                            if (appCompatActivity != null && (window2 = appCompatActivity.getWindow()) != null) {
                                u8b.x(window2);
                            }
                            comicControlPanelFragment.A();
                        } else {
                            Context context2 = comicControlPanelFragment.getContext();
                            AppCompatActivity appCompatActivity2 = context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null;
                            if (appCompatActivity2 != null && (window = appCompatActivity2.getWindow()) != null) {
                                u8b.j(window, true);
                            }
                            comicControlPanelFragment.z();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 2:
                Boolean bool2 = (Boolean) obj;
                ((ez3) comicControlPanelFragment.k()).C.d.setVisibility(bool2.booleanValue() ? 0 : 8);
                Context context3 = comicControlPanelFragment.getContext();
                AppCompatActivity appCompatActivity3 = context3 instanceof AppCompatActivity ? (AppCompatActivity) context3 : null;
                if (appCompatActivity3 != null && (window3 = appCompatActivity3.getWindow()) != null) {
                    u8b.k(window3, true);
                }
                comicControlPanelFragment.y().R = bool2;
                return Unit.a;
            case 3:
                BookChapterEntity bookChapterEntity = (BookChapterEntity) obj;
                if (bookChapterEntity == null) {
                    return Unit.a;
                }
                Handler handler = comicControlPanelFragment.f798h;
                ((ez3) comicControlPanelFragment.k()).C.t.setText(bookChapterEntity.getBook_title());
                comicControlPanelFragment.v(bookChapterEntity);
                comicControlPanelFragment.x(bookChapterEntity);
                AppCompatTextView appCompatTextView = ((ez3) comicControlPanelFragment.k()).E;
                appCompatTextView.getClass();
                String chapter_name = bookChapterEntity.getChapter_name();
                appCompatTextView.setVisibility((chapter_name == null || chapter_name.length() == 0) ? 8 : 0);
                AppCompatTextView appCompatTextView2 = ((ez3) comicControlPanelFragment.k()).E;
                String chapter_name2 = bookChapterEntity.getChapter_name();
                appCompatTextView2.setText(chapter_name2 != null ? chapter_name2 : "");
                ((ez3) comicControlPanelFragment.k()).F.setText(bookChapterEntity.getSequence() + "/" + bookChapterEntity.getChapter_count());
                if (bookChapterEntity.isAdultLeveAgree()) {
                    try {
                        if (!comicControlPanelFragment.y().u && k.k.r().getPlayer_grade_switch()) {
                            BookChapterEntity bookChapterEntityK = comicControlPanelFragment.y().k();
                            if (!ji1.s(bookChapterEntityK != null ? bookChapterEntityK.getGrade_tag() : null)) {
                                ((ez3) comicControlPanelFragment.k()).w.q.setVisibility(0);
                                AppCompatTextView appCompatTextView3 = ((ez3) comicControlPanelFragment.k()).w.r;
                                Locale locale = Locale.ENGLISH;
                                String strO2 = ji1.o(R.string.rated);
                                strO2.getClass();
                                BookChapterEntity bookChapterEntityK2 = comicControlPanelFragment.y().k();
                                if (bookChapterEntityK2 == null || (grade_tag = bookChapterEntityK2.getGrade_tag()) == null || (str = grade_tag.get(0)) == null) {
                                    str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                }
                                appCompatTextView3.setText(String.format(locale, strO2, Arrays.copyOf(new Object[]{str}, 1)));
                                BookChapterEntity bookChapterEntityK3 = comicControlPanelFragment.y().k();
                                if (TextUtils.isEmpty(bookChapterEntityK3 != null ? bookChapterEntityK3.getGrade_content() : null)) {
                                    ((ez3) comicControlPanelFragment.k()).w.s.setVisibility(8);
                                } else {
                                    ((ez3) comicControlPanelFragment.k()).w.s.setVisibility(0);
                                    AppCompatTextView appCompatTextView4 = ((ez3) comicControlPanelFragment.k()).w.s;
                                    BookChapterEntity bookChapterEntityK4 = comicControlPanelFragment.y().k();
                                    appCompatTextView4.setText(bookChapterEntityK4 != null ? bookChapterEntityK4.getGrade_content() : null);
                                }
                                handler.postDelayed(new u81(comicControlPanelFragment, 3), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                            }
                        }
                        comicControlPanelFragment.y().u = true;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    break;
                }
                if (!comicControlPanelFragment.f799i && bookChapterEntity.isAdultLeveAgree()) {
                    comicControlPanelFragment.f799i = true;
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    if (!g58Var.a("comic_read_guide_showed", false).booleanValue()) {
                        ViewStub viewStub = (ViewStub) ((ez3) comicControlPanelFragment.k()).I.a;
                        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                            be beVar = new be((f6b) z02.a(viewInflate), 12, viewInflate, comicControlPanelFragment);
                            comicControlPanelFragment.j = beVar;
                            handler.postDelayed(beVar, 4000L);
                        }
                        g58 g58Var2 = g.b;
                        if (g58Var2 == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var2.g("comic_read_guide_showed", true);
                    }
                }
                if (bookChapterEntity.isAdultLeveAgree()) {
                    BookChapterEntity bookChapterEntity2 = comicControlPanelFragment.y().C;
                    if (bookChapterEntity.getLimited_status() == 1 && !bookChapterEntity.getIsDbData() && bookChapterEntity2 == null) {
                        comicControlPanelFragment.y().C = bookChapterEntity;
                        comicControlPanelFragment.y().N(bookChapterEntity);
                        if (bookChapterEntity.getLimited_end_seconds() <= 0) {
                            strO = ji1.o(R.string.novel_free_toast_no_limit_time);
                        } else {
                            long limited_end_seconds = bookChapterEntity.getLimited_end_seconds() * 1000;
                            long j = limited_end_seconds / 86400000;
                            Pair pair = new Pair(Long.valueOf(j), Long.valueOf((limited_end_seconds - (86400000 * j)) / 3600000));
                            try {
                                String strO3 = ji1.o(R.string.comic_read_free_toast);
                                strO3.getClass();
                                str3 = String.format(strO3, Arrays.copyOf(new Object[]{pair.getFirst(), pair.getSecond()}, 2));
                                break;
                            } catch (Exception unused) {
                            }
                            strO = str3;
                        }
                        if (strO != null && !comicControlPanelFragment.y().d0) {
                            comicControlPanelFragment.y().d0 = true;
                            w parentFragmentManager = comicControlPanelFragment.getParentFragmentManager();
                            parentFragmentManager.getClass();
                            mf9.t(parentFragmentManager, strO, R.drawable.icon_clock_20, 120);
                        }
                    } else if (bookChapterEntity2 != null && bookChapterEntity2.getLimited_status() == 1 && bookChapterEntity.getLimited_status() != 1) {
                        if (!comicControlPanelFragment.y().e0) {
                            comicControlPanelFragment.y().e0 = true;
                            rea.l(R.string.content_free_expires);
                        }
                        comicControlPanelFragment.y().C = null;
                        comicControlPanelFragment.y().N(bookChapterEntity);
                    }
                }
                if (comicControlPanelFragment.y().W.getValue() == null) {
                    if (bookChapterEntity.isReadEnable()) {
                        comicControlPanelFragment.y().W.setValue(Boolean.TRUE);
                    } else {
                        comicControlPanelFragment.y().X.setValue(Boolean.TRUE);
                    }
                }
                if (!Intrinsics.b(comicControlPanelFragment.y().b0, bookChapterEntity.getChapter_id())) {
                    c cVarY = comicControlPanelFragment.y();
                    String str4 = comicControlPanelFragment.y().g;
                    str4.getClass();
                    String next_chapter_id = bookChapterEntity.getNext_chapter_id();
                    if (next_chapter_id != null) {
                        c.P(cVarY, str4, next_chapter_id, true, false, false, null, null, null, new hb(21, cVarY, next_chapter_id), null, 752);
                    }
                }
                comicControlPanelFragment.y().n().postValue(bookChapterEntity.getPrev_chapter_id());
                comicControlPanelFragment.y().m().postValue(bookChapterEntity.getNext_chapter_id());
                c cVarY2 = comicControlPanelFragment.y();
                String chapter_id = bookChapterEntity.getChapter_id();
                chapter_id.getClass();
                cVarY2.b0 = chapter_id;
                return Unit.a;
            case 4:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 2) {
                    rea.l(R.string.content_remove_toast);
                    Observable<Object> observable = LiveEventBus.get("book_offline");
                    String strS = comicControlPanelFragment.y().S();
                    if (strS.length() == 0) {
                        strS = comicControlPanelFragment.y().g;
                    }
                    observable.post(strS);
                    FragmentActivity activity = comicControlPanelFragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
                return Unit.a;
            case 5:
                BookChapterEntity bookChapterEntity3 = (BookChapterEntity) obj;
                if (bookChapterEntity3 == null) {
                    return Unit.a;
                }
                if (!comicControlPanelFragment.y().A) {
                    comicControlPanelFragment.y().A = true;
                    FragmentActivity fragmentActivityRequireActivity = comicControlPanelFragment.requireActivity();
                    fragmentActivityRequireActivity.getClass();
                    xw3 xw3Var = new xw3(fragmentActivityRequireActivity, bookChapterEntity3.getAdult_content_remind_text(), bookChapterEntity3.getBook_id(), bookChapterEntity3.tBookId(), 0, bookChapterEntity3.getAdult_content_remind(), new c0(26, bookChapterEntity3, comicControlPanelFragment), new of1(comicControlPanelFragment, i3));
                    xw3Var.o = "comic_reader";
                    xw3Var.show();
                }
                return Unit.a;
            case 6:
                be beVar2 = comicControlPanelFragment.j;
                if (beVar2 != null) {
                    comicControlPanelFragment.f798h.removeCallbacks(beVar2);
                    beVar2.run();
                }
                return Unit.a;
            case 7:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                ki1.C(b.a(comicControlPanelFragment), null, null, new ComicControlPanelFragment$showLoadingDialog$$inlined$withOnResumedTryCatch$1(comicControlPanelFragment, null, bool3.booleanValue(), comicControlPanelFragment), 3);
                return Unit.a;
            case 8:
                comicControlPanelFragment.y().t().setValue(Boolean.FALSE);
                return Unit.a;
            default:
                ShareReportParams shareReportParams = (ShareReportParams) obj;
                shareReportParams.getClass();
                shareReportParams.setSceneName("chap_play_scene");
                shareReportParams.setPageName("comic_reader");
                shareReportParams.setBookId(comicControlPanelFragment.y().S());
                shareReportParams.setChapterId(comicControlPanelFragment.y().T());
                shareReportParams.setChapOrder(comicControlPanelFragment.y().V());
                shareReportParams.setTBookId(comicControlPanelFragment.y().W());
                String str5 = comicControlPanelFragment.y().l;
                if (str5 == null) {
                    str5 = "";
                }
                shareReportParams.setTraceId(str5);
                shareReportParams.setUserScene("");
                String str6 = comicControlPanelFragment.y().k;
                if (str6 == null) {
                    str6 = "";
                }
                shareReportParams.setReportInfo(str6);
                BookChapterEntity bookChapterEntityK5 = comicControlPanelFragment.y().k();
                if (bookChapterEntityK5 != null && (book_share_url = bookChapterEntityK5.getBook_share_url()) != null) {
                    str2 = book_share_url;
                }
                shareReportParams.setShareUrl(str2);
                return Unit.a;
        }
    }
}
