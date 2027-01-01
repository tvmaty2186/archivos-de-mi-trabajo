package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.view.KeyEvent;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.PipManager$Status;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import defpackage.ds5;
import defpackage.fo8;
import defpackage.jc7;
import defpackage.ki1;
import defpackage.la3;
import defpackage.rea;
import defpackage.rv;
import defpackage.t97;
import defpackage.u8b;
import defpackage.wu7;
import defpackage.xw3;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements jc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ f(KeyEvent.Callback callback, int i2) {
        this.a = i2;
        this.b = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        String t_book_id;
        String book_id;
        int i2 = this.a;
        int i3 = 3;
        int i4 = 0;
        int i5 = 1;
        KeyEvent.Callback callback = this.b;
        switch (i2) {
            case 0:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) callback;
                Integer num = (Integer) obj;
                int i6 = PlayerContainerView2.m0;
                Context context = playerContainerView2.getContext();
                if (context instanceof EpisodePlayerActivity) {
                    ki1.C(androidx.lifecycle.b.a((ds5) context), null, null, new PlayerContainerView2$initObserve$16$1(context, playerContainerView2, num, null), 3);
                    return;
                }
                return;
            case 1:
                PlayerContainerView2 playerContainerView3 = (PlayerContainerView2) callback;
                int i7 = PlayerContainerView2.m0;
                fo8 fo8Var = obj instanceof fo8 ? (fo8) obj : null;
                Object[] objArr = Intrinsics.b(fo8Var != null ? "subscribe" : null, "subscribe") && (fo8Var.d.equals("store_back") || fo8Var.d.equals("recharge_panel_vip_back")) && fo8Var.f.equals("normal") && fo8Var.e;
                PlayletEntity playletEntity = playerContainerView3.getMViewModel().E;
                String book_id2 = playletEntity != null ? playletEntity.getBook_id() : null;
                String str = book_id2 == null ? "" : book_id2;
                String str2 = fo8Var != null ? fo8Var.a : null;
                if (str2 != null && str2.length() != 0) {
                    if (!Intrinsics.b(fo8Var != null ? fo8Var.a : null, str)) {
                        i5 = 0;
                    }
                }
                if (objArr != false && i5 != 0) {
                    Context context2 = playerContainerView3.getContext();
                    context2.getClass();
                    AppCompatActivity appCompatActivityC = com.newleaf.app.android.victor.common.a.c(context2);
                    if (appCompatActivityC != null) {
                        PlayletEntity playletEntity2 = playerContainerView3.getMViewModel().E;
                        String t_book_id2 = playletEntity2 != null ? playletEntity2.getT_book_id() : null;
                        String str3 = t_book_id2 == null ? "" : t_book_id2;
                        EpisodeEntity episodeEntity = playerContainerView3.getMViewModel().F;
                        String chapter_id = episodeEntity != null ? episodeEntity.getChapter_id() : null;
                        String str4 = chapter_id == null ? "" : chapter_id;
                        EpisodeEntity episodeEntity2 = playerContainerView3.getMViewModel().F;
                        int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
                        String str5 = playerContainerView3.getMViewModel().R0;
                        String str6 = playerContainerView3.getMViewModel().x1;
                        PlayletEntity playletEntity3 = playerContainerView3.getMViewModel().E;
                        Integer book_source = playletEntity3 != null ? playletEntity3.getBook_source() : null;
                        CopyOnWriteArrayList copyOnWriteArrayList = playerContainerView3.getMViewModel().t;
                        PlayletEntity playletEntity4 = playerContainerView3.getMViewModel().E;
                        com.newleaf.app.android.victor.lottery.a.f(appCompatActivityC, str, str3, str4, serial_number, str5, str6, book_source, com.newleaf.app.android.victor.lottery.a.a(copyOnWriteArrayList, playletEntity4 != null ? Integer.valueOf(playletEntity4.getChapter_count()) : null), new PlayerContainerView2$handleRechargeSuccessEvent$1(playerContainerView3.getMViewModel()), new t97(11, playerContainerView3, fo8Var));
                        return;
                    }
                }
                playerContainerView3.W(fo8Var);
                return;
            default:
                EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) callback;
                Integer num2 = (Integer) obj;
                Regex regex = EpisodePlayerActivity.c0;
                if (num2 != null && num2.intValue() == -1) {
                    episodePlayerActivity.N().dismiss();
                    xw3 xw3Var = episodePlayerActivity.Z;
                    if (xw3Var != null) {
                        xw3Var.dismiss();
                    }
                    PlayerContainerView2 playerContainerView4 = episodePlayerActivity.a0;
                    if (playerContainerView4 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    if (playerContainerView4.U(playerContainerView4.getMCurrentPosition(), PipManager$Status.ERROR_IN_ACTIVITY, "")) {
                        ((wu7) episodePlayerActivity.C()).q.k();
                    } else {
                        ((wu7) episodePlayerActivity.C()).q.i();
                    }
                    ((wu7) episodePlayerActivity.C()).q.setOnClickRefresh(new la3(episodePlayerActivity, i4));
                    if (episodePlayerActivity.a0 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    rv.C("PlayCommon", "Net work error play Or API Fail");
                    PlayerContainerView2 playerContainerView5 = episodePlayerActivity.a0;
                    if (playerContainerView5 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView5.R.hide();
                    PlayerContainerView2 playerContainerView6 = episodePlayerActivity.a0;
                    if (playerContainerView6 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView6.f1(false, false);
                    PlayerContainerView2 playerContainerView7 = episodePlayerActivity.a0;
                    if (playerContainerView7 == null) {
                        Intrinsics.h("playerContainer");
                        throw null;
                    }
                    playerContainerView7.getMViewModel().C();
                    playerContainerView7.getMViewModel().H1.f();
                    if (u8b.n(episodePlayerActivity)) {
                        Window window = episodePlayerActivity.getWindow();
                        if (window != null) {
                            u8b.j(window, true);
                        }
                    } else {
                        Window window2 = episodePlayerActivity.getWindow();
                        if (window2 != null) {
                            u8b.x(window2);
                        }
                    }
                    PlayletEntity playletEntity5 = ((h) episodePlayerActivity.D()).E;
                    if (playletEntity5 == null || playletEntity5.getStatus() != 2) {
                        return;
                    }
                    rea.l(R.string.book_offline_tips);
                    Observable<Object> observable = LiveEventBus.get("book_offline");
                    PlayletEntity playletEntity6 = ((h) episodePlayerActivity.D()).E;
                    observable.post(playletEntity6 != null ? playletEntity6.getBook_id() : null);
                    Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.c(null, null, null, new EpisodePlayerActivity$observe$1$2(episodePlayerActivity, null));
                    PlayletEntity playletEntity7 = ((h) episodePlayerActivity.D()).E;
                    rv.S("PlayEpisode", "[Init] playletEntity status is 2, finish activity, bookId:" + (playletEntity7 != null ? playletEntity7.getBook_id() : null));
                    episodePlayerActivity.finish();
                    return;
                }
                if (num2 == null || num2.intValue() != -2) {
                    if (num2 != null && num2.intValue() == -3) {
                        PlayerContainerView2 playerContainerView8 = episodePlayerActivity.a0;
                        if (playerContainerView8 == null) {
                            Intrinsics.h("playerContainer");
                            throw null;
                        }
                        if (playerContainerView8.U(playerContainerView8.getMCurrentPosition(), PipManager$Status.ERROR_IN_ACTIVITY, "")) {
                            ((wu7) episodePlayerActivity.C()).q.k();
                        } else {
                            ((wu7) episodePlayerActivity.C()).q.i();
                        }
                        ((wu7) episodePlayerActivity.C()).q.setOnClickRefresh(new la3(episodePlayerActivity, i5));
                        return;
                    }
                    if (num2 != null && num2.intValue() == -4) {
                        return;
                    }
                    if (num2 != null && num2.intValue() == -5) {
                        ((wu7) episodePlayerActivity.C()).q.f();
                        if (episodePlayerActivity.N().isShowing()) {
                            episodePlayerActivity.N().dismiss();
                            return;
                        }
                        return;
                    }
                    if (num2 != null && num2.intValue() == 0) {
                        if (episodePlayerActivity.N().isShowing()) {
                            episodePlayerActivity.N().dismiss();
                            return;
                        }
                        return;
                    } else {
                        if (num2 != null && num2.intValue() == 1) {
                            if (((h) episodePlayerActivity.D()).E == null) {
                                ((wu7) episodePlayerActivity.C()).q.k();
                                return;
                            } else {
                                episodePlayerActivity.N().show();
                                return;
                            }
                        }
                        return;
                    }
                }
                PlayletEntity playletEntity8 = ((h) episodePlayerActivity.D()).E;
                if (playletEntity8 != null && playletEntity8.getStatus() == 2) {
                    rea.l(R.string.book_offline_tips);
                    Observable<Object> observable2 = LiveEventBus.get("book_offline");
                    PlayletEntity playletEntity9 = ((h) episodePlayerActivity.D()).E;
                    observable2.post(playletEntity9 != null ? playletEntity9.getBook_id() : null);
                    Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.c(null, null, null, new EpisodePlayerActivity$observe$1$3(episodePlayerActivity, null));
                    PlayletEntity playletEntity10 = ((h) episodePlayerActivity.D()).E;
                    rv.S("PlayEpisode", "[Init] UI_STATUS_PLAYLET_CATALOGUE_SUCCESS finish activity, bookId:" + (playletEntity10 != null ? playletEntity10.getBook_id() : null));
                    episodePlayerActivity.finish();
                    return;
                }
                PlayletEntity playletEntity11 = ((h) episodePlayerActivity.D()).E;
                if (playletEntity11 != null && playletEntity11.getScreen_mode() == 1) {
                    episodePlayerActivity.S();
                }
                if (((h) episodePlayerActivity.D()).P) {
                    PlayletEntity playletEntity12 = ((h) episodePlayerActivity.D()).E;
                    if (playletEntity12 != null) {
                        playletEntity12.setAdult_content_remind(0);
                    }
                } else if (!((h) episodePlayerActivity.D()).O && !((h) episodePlayerActivity.D()).Y()) {
                    ((wu7) episodePlayerActivity.C()).q.f();
                    if (u8b.n(episodePlayerActivity)) {
                        Window window3 = episodePlayerActivity.getWindow();
                        if (window3 != null) {
                            u8b.j(window3, true);
                        }
                    } else {
                        Window window4 = episodePlayerActivity.getWindow();
                        if (window4 != null) {
                            u8b.x(window4);
                        }
                    }
                    PlayletEntity playletEntity13 = ((h) episodePlayerActivity.D()).E;
                    String adult_content_remind_text = playletEntity13 != null ? playletEntity13.getAdult_content_remind_text() : null;
                    PlayletEntity playletEntity14 = ((h) episodePlayerActivity.D()).E;
                    String str7 = (playletEntity14 == null || (book_id = playletEntity14.getBook_id()) == null) ? "" : book_id;
                    PlayletEntity playletEntity15 = ((h) episodePlayerActivity.D()).E;
                    String str8 = (playletEntity15 == null || (t_book_id = playletEntity15.getT_book_id()) == null) ? "" : t_book_id;
                    PlayletEntity playletEntity16 = ((h) episodePlayerActivity.D()).E;
                    int screen_mode = playletEntity16 != null ? playletEntity16.getScreen_mode() : 0;
                    PlayletEntity playletEntity17 = ((h) episodePlayerActivity.D()).E;
                    xw3 xw3Var2 = new xw3(episodePlayerActivity, adult_content_remind_text, str7, str8, screen_mode, playletEntity17 != null ? playletEntity17.getAdult_content_remind() : 1, new la3(episodePlayerActivity, i3), new la3(episodePlayerActivity, 4));
                    episodePlayerActivity.Z = xw3Var2;
                    xw3Var2.show();
                    return;
                }
                episodePlayerActivity.O();
                return;
        }
    }
}
