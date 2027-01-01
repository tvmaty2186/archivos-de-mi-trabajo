package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.c0;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdInfo;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractClipEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractPlayletEntity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.a;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class mv7 implements jc7 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ PlayerContainerFragment b;
    public final /* synthetic */ FragmentActivity c;

    public /* synthetic */ mv7(FragmentActivity fragmentActivity, PlayerContainerFragment playerContainerFragment) {
        this.c = fragmentActivity;
        this.b = playerContainerFragment;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x041c  */
    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        Context contextRequireContext;
        InteractEntity interactEntity;
        String str;
        String str2;
        List<String> grade_tag;
        Context context;
        InteractPlayletEntity interactPlayletEntity;
        int i2 = this.a;
        PlayerContainerFragment playerContainerFragment = this.b;
        switch (i2) {
            case 0:
                FragmentActivity fragmentActivity = this.c;
                xl0.b(new xl0(fragmentActivity), fragmentActivity, "play_scene_", playerContainerFragment.J().R.getUnlock_flow(), false, null, new ya(playerContainerFragment, 25), 168);
                break;
            default:
                InteractEntity interactEntity2 = (InteractEntity) obj;
                a aVarJ = playerContainerFragment.J();
                ai aiVar = playerContainerFragment.t;
                if (!aVarJ.l && interactEntity2 != null) {
                    if (interactEntity2.getStatus() != 2) {
                        if (interactEntity2.getIs_collect() == 1 && (interactPlayletEntity = playerContainerFragment.J().r) != null && interactPlayletEntity.is_collect() == 0) {
                            InteractPlayletEntity interactPlayletEntity2 = playerContainerFragment.J().r;
                            if (interactPlayletEntity2 != null) {
                                interactPlayletEntity2.set_collect(interactEntity2.getIs_collect());
                            }
                            ((r25) playerContainerFragment.k()).r.b();
                        }
                        int iS = playerContainerFragment.J().s(interactEntity2.getChapter_id());
                        if (iS < 0) {
                            iS = 0;
                        }
                        if (interactEntity2.getCost_coins() > 0) {
                            c cVar = lt8.a;
                            String book_id = interactEntity2.getBook_id();
                            String chapter_id = interactEntity2.getChapter_id();
                            Integer numValueOf = Integer.valueOf(interactEntity2.getSerial_number());
                            Integer numValueOf2 = Integer.valueOf(interactEntity2.getCost_coins());
                            Integer numValueOf3 = Integer.valueOf(interactEntity2.getBonus() + interactEntity2.getCoins());
                            String str3 = Intrinsics.b(playerContainerFragment.J().u, interactEntity2.getChapter_id()) ? "manual_unlock_exp" : "auto_unlock_exp";
                            InteractPlayletEntity interactPlayletEntity3 = playerContainerFragment.J().r;
                            String t_book_id = interactPlayletEntity3 != null ? interactPlayletEntity3.getT_book_id() : null;
                            String str4 = playerContainerFragment.J().w;
                            InteractClipEntity interactClipEntity = (InteractClipEntity) CollectionsKt.R(0, interactEntity2.getClipEntitys());
                            cVar.O("chap_play_scene", "player", book_id, chapter_id, numValueOf, "vc_01", numValueOf2, numValueOf3, str3, t_book_id, (13312 & 1024) != 0 ? null : null, (13312 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str4, (13312 & 4096) != 0 ? "" : interactClipEntity != null ? interactClipEntity.getClip_id() : null, (13312 & 8192) != 0 ? "" : null, (13312 & 16384) != 0 ? "" : playerContainerFragment.J().W);
                            String book_id2 = interactEntity2.getBook_id();
                            String chapter_id2 = interactEntity2.getChapter_id();
                            int serial_number = interactEntity2.getSerial_number();
                            int cost_coins = interactEntity2.getCost_coins();
                            int i3 = !Intrinsics.b(playerContainerFragment.J().u, interactEntity2.getChapter_id()) ? 1 : 0;
                            InteractPlayletEntity interactPlayletEntity4 = playerContainerFragment.J().r;
                            c.e1(cVar, book_id2, chapter_id2, serial_number, cost_coins, i3, 1, interactPlayletEntity4 != null ? interactPlayletEntity4.getT_book_id() : null, 0, playerContainerFragment.J().w, playerContainerFragment.J().W, 384);
                        } else if (interactEntity2.is_adv_unlock() == 1) {
                            c cVar2 = lt8.a;
                            String book_id3 = interactEntity2.getBook_id();
                            String chapter_id3 = interactEntity2.getChapter_id();
                            int serial_number2 = interactEntity2.getSerial_number();
                            int cost_coins2 = interactEntity2.getCost_coins();
                            InteractPlayletEntity interactPlayletEntity5 = playerContainerFragment.J().r;
                            String t_book_id2 = interactPlayletEntity5 != null ? interactPlayletEntity5.getT_book_id() : null;
                            List<String> advUnlockChapters = interactEntity2.getAdvUnlockChapters();
                            c.e1(cVar2, book_id3, chapter_id3, serial_number2, cost_coins2, 0, 3, t_book_id2, advUnlockChapters != null ? advUnlockChapters.size() : 1, playerContainerFragment.J().w, playerContainerFragment.J().W, 256);
                        } else if (interactEntity2.isVipFreeAdvUnlock() == 1) {
                            c cVar3 = lt8.a;
                            String book_id4 = interactEntity2.getBook_id();
                            String chapter_id4 = interactEntity2.getChapter_id();
                            int serial_number3 = interactEntity2.getSerial_number();
                            int cost_coins3 = interactEntity2.getCost_coins();
                            int iIs_auto = interactEntity2.is_auto();
                            InteractPlayletEntity interactPlayletEntity6 = playerContainerFragment.J().r;
                            c.e1(cVar3, book_id4, chapter_id4, serial_number3, cost_coins3, iIs_auto, 4, interactPlayletEntity6 != null ? interactPlayletEntity6.getT_book_id() : null, 0, playerContainerFragment.J().w, playerContainerFragment.J().W, 384);
                        } else if (interactEntity2.getAccount_bind_unlock() == 1) {
                            c cVar4 = lt8.a;
                            String book_id5 = interactEntity2.getBook_id();
                            String chapter_id5 = interactEntity2.getChapter_id();
                            int serial_number4 = interactEntity2.getSerial_number();
                            int cost_coins4 = interactEntity2.getCost_coins();
                            int iIs_auto2 = interactEntity2.is_auto();
                            InteractPlayletEntity interactPlayletEntity7 = playerContainerFragment.J().r;
                            c.e1(cVar4, book_id5, chapter_id5, serial_number4, cost_coins4, iIs_auto2, 5, interactPlayletEntity7 != null ? interactPlayletEntity7.getT_book_id() : null, 0, playerContainerFragment.J().w, playerContainerFragment.J().W, 384);
                        } else if (interactEntity2.getWatch_coupon_status() > 0) {
                            c cVar5 = lt8.a;
                            c.W(cVar5, "chap_play_scene", "player", interactEntity2.getBook_id(), interactEntity2.getChapter_id(), Integer.valueOf(interactEntity2.getSerial_number()), "movie_ticket", 0, 1, "unlock_exp", null, null, null, 0, null, 0, 32256);
                            String book_id6 = interactEntity2.getBook_id();
                            String chapter_id6 = interactEntity2.getChapter_id();
                            int serial_number5 = interactEntity2.getSerial_number();
                            int cost_coins5 = interactEntity2.getCost_coins();
                            int iIs_auto3 = interactEntity2.is_auto();
                            InteractPlayletEntity interactPlayletEntity8 = playerContainerFragment.J().r;
                            c.e1(cVar5, book_id6, chapter_id6, serial_number5, cost_coins5, iIs_auto3, 6, interactPlayletEntity8 != null ? interactPlayletEntity8.getT_book_id() : null, 0, playerContainerFragment.J().w, playerContainerFragment.J().W, 384);
                        }
                        MapleAdInfo advert = interactEntity2.getAdvert();
                        if (advert != null) {
                            InteractCatalogBean interactCatalogBean = (InteractCatalogBean) gf8.z(iS + 1, playerContainerFragment.J().j);
                            if (interactCatalogBean != null && interactCatalogBean.is_lock() == 1 && advert.getPlay_url() != null && (context = playerContainerFragment.getContext()) != null) {
                                com.newleaf.app.android.victor.ad.mapleAd.a aVar = com.newleaf.app.android.victor.ad.mapleAd.a.a;
                                com.newleaf.app.android.victor.ad.mapleAd.a.g(context, MapleAdInfo.copy$default(advert, null, null, null, null, 0, null, null, 0, 0L, 0, 2, null, 3071, null));
                            }
                        }
                        if (interactEntity2.getAccount_bind_unlock() == 1) {
                            playerContainerFragment.J().b.setValue(0);
                        }
                        if (interactEntity2.isFirstLoad()) {
                            if (playerContainerFragment.J().J || !k.k.r().getPlayer_grade_switch()) {
                                ((r25) playerContainerFragment.k()).q.q.setVisibility(8);
                                aiVar.removeMessages(1022);
                            } else {
                                InteractPlayletEntity interactPlayletEntity9 = playerContainerFragment.J().r;
                                if (ji1.s(interactPlayletEntity9 != null ? interactPlayletEntity9.getGrade_tag() : null)) {
                                    ((r25) playerContainerFragment.k()).q.q.setVisibility(8);
                                    aiVar.removeMessages(1022);
                                } else {
                                    ((r25) playerContainerFragment.k()).q.q.setVisibility(0);
                                    AppCompatTextView appCompatTextView = ((r25) playerContainerFragment.k()).q.r;
                                    Context context2 = playerContainerFragment.getContext();
                                    if (context2 != null) {
                                        Locale locale = Locale.ENGLISH;
                                        String string = context2.getString(R.string.rated);
                                        string.getClass();
                                        InteractPlayletEntity interactPlayletEntity10 = playerContainerFragment.J().r;
                                        if (interactPlayletEntity10 == null || (grade_tag = interactPlayletEntity10.getGrade_tag()) == null || (str2 = grade_tag.get(0)) == null) {
                                            str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
                                        }
                                        str = String.format(locale, string, Arrays.copyOf(new Object[]{str2}, 1));
                                    } else {
                                        str = null;
                                    }
                                    appCompatTextView.setText(str);
                                    InteractPlayletEntity interactPlayletEntity11 = playerContainerFragment.J().r;
                                    if (TextUtils.isEmpty(interactPlayletEntity11 != null ? interactPlayletEntity11.getGrade_content() : null)) {
                                        ((r25) playerContainerFragment.k()).q.s.setVisibility(8);
                                    } else {
                                        ((r25) playerContainerFragment.k()).q.s.setVisibility(0);
                                        AppCompatTextView appCompatTextView2 = ((r25) playerContainerFragment.k()).q.s;
                                        InteractPlayletEntity interactPlayletEntity12 = playerContainerFragment.J().r;
                                        appCompatTextView2.setText(interactPlayletEntity12 != null ? interactPlayletEntity12.getGrade_content() : null);
                                    }
                                    aiVar.sendEmptyMessageDelayed(1022, playerContainerFragment.s);
                                }
                            }
                            ConstraintLayout constraintLayout = ((r25) playerContainerFragment.k()).q.q;
                            constraintLayout.getClass();
                            if (constraintLayout.getVisibility() != 0) {
                                playerContainerFragment.g0(true);
                            }
                        }
                        String chapter_id7 = interactEntity2.getChapter_id();
                        int is_lock = interactEntity2.getIs_lock();
                        int vip_status = interactEntity2.getVip_status();
                        StringBuilder sbL = v10.l(is_lock, "LOAD_NEXT_EPISODE_SUCCESS chapterId= ", chapter_id7, " is_lock= ", " vipStatus=");
                        sbL.append(vip_status);
                        rv.S("PlayInteract", sbL.toString());
                        if (playerContainerFragment.j != iS) {
                            playerContainerFragment.J();
                            InteractClipEntity interactClipEntityQ = a.q(interactEntity2, "");
                            if (interactClipEntityQ != null) {
                                playerContainerFragment.y(interactClipEntityQ);
                            }
                        } else {
                            playerContainerFragment.J().s = interactEntity2;
                            a aVarJ2 = playerContainerFragment.J();
                            playerContainerFragment.J();
                            InteractClipEntity interactClipEntityQ2 = a.q(interactEntity2, ((sx7) playerContainerFragment.l()).f4153h);
                            if (interactClipEntityQ2 != null) {
                                playerContainerFragment.y(interactClipEntityQ2);
                                playerContainerFragment.W(interactClipEntityQ2);
                                ((r25) playerContainerFragment.k()).r.c(interactEntity2, interactClipEntityQ2, !playerContainerFragment.P());
                                sx7 sx7Var = (sx7) playerContainerFragment.l();
                                String clip_id = interactClipEntityQ2.getClip_id();
                                clip_id.getClass();
                                sx7Var.f4153h = clip_id;
                            } else {
                                interactClipEntityQ2 = null;
                            }
                            aVarJ2.O(interactClipEntityQ2);
                            if (playerContainerFragment.J().t == null) {
                                rea.j("片段数据为空");
                            }
                            if (!playerContainerFragment.J().I()) {
                                if (interactEntity2.getWatch_coupon_status() > 0 && (interactEntity = playerContainerFragment.J().s) != null) {
                                    interactEntity.setWatch_coupon_hasShowed(true);
                                }
                                int watch_coupon_status = interactEntity2.getWatch_coupon_status();
                                if (watch_coupon_status == 1) {
                                    rea.g(R.string.gift_coupons_used);
                                } else if (watch_coupon_status == 2) {
                                    rea.g(R.string.coupons_over_with_coins);
                                }
                                c0 c0VarFindViewHolderForAdapterPosition = ((r25) playerContainerFragment.k()).t.findViewHolderForAdapterPosition(iS);
                                if (c0VarFindViewHolderForAdapterPosition != null) {
                                    ((y25) c0VarFindViewHolderForAdapterPosition).c.C.f();
                                }
                                try {
                                    contextRequireContext = playerContainerFragment.requireContext();
                                } catch (Exception unused) {
                                    contextRequireContext = null;
                                }
                                if (contextRequireContext != null) {
                                    playerContainerFragment.J().n(contextRequireContext);
                                }
                                if (playerContainerFragment.P() || playerContainerFragment.J().P) {
                                    InteractEntity interactEntity3 = playerContainerFragment.J().s;
                                    rv.S("PlayInteract", "load episode success but is playing now=" + (interactEntity3 != null ? interactEntity3.getChapter_id() : null));
                                    if (interactEntity2.getIs_lock() == 1) {
                                        ((r25) playerContainerFragment.k()).t.scrollToPosition(0);
                                    } else {
                                        playerContainerFragment.x();
                                        playerContainerFragment.R();
                                    }
                                    playerContainerFragment.E(playerContainerFragment.J().s);
                                } else {
                                    InteractEntity interactEntity4 = playerContainerFragment.J().s;
                                    interactEntity4.getClass();
                                    if (interactEntity4.getIs_lock() != 1 && Intrinsics.b(playerContainerFragment.J().S.getValue(), Boolean.TRUE)) {
                                        playerContainerFragment.V();
                                        if (playerContainerFragment.J().z()) {
                                            if (interactEntity2.isFirstLoad()) {
                                                PlayerContainerFragment.m0(playerContainerFragment, playerContainerFragment.J().q, 2);
                                            } else {
                                                PlayerContainerFragment.m0(playerContainerFragment, 0L, 3);
                                            }
                                        }
                                        if (playerContainerFragment.J().J()) {
                                            rea.g(R.string.free_start);
                                            playerContainerFragment.J().O = true;
                                            InteractPlayletEntity interactPlayletEntity13 = playerContainerFragment.J().r;
                                            if (interactPlayletEntity13 != null) {
                                                interactPlayletEntity13.setHasShowFreeToast(true);
                                            }
                                        }
                                        playerContainerFragment.k0(playerContainerFragment.J().s);
                                        if (playerContainerFragment.Q()) {
                                            ((r25) playerContainerFragment.k()).v.d();
                                        }
                                        playerContainerFragment.z(false, false);
                                        playerContainerFragment.x();
                                        a aVarJ3 = playerContainerFragment.J();
                                        long jM = playerContainerFragment.M();
                                        InteractClipEntity interactClipEntity2 = playerContainerFragment.J().t;
                                        aVarJ3.x(jM, Boolean.valueOf(interactClipEntity2 != null && interactClipEntity2.getIsLastClip() == 1), new jv7(playerContainerFragment, 7));
                                    } else {
                                        aiVar.removeMessages(1021);
                                        aiVar.removeMessages(1020);
                                        playerContainerFragment.j0(false);
                                        playerContainerFragment.n0(false, true);
                                        ((r25) playerContainerFragment.k()).r.k();
                                        ((r25) playerContainerFragment.k()).r.m();
                                        if (c0VarFindViewHolderForAdapterPosition != null) {
                                            ((y25) c0VarFindViewHolderForAdapterPosition).c.C.f();
                                        }
                                        if (playerContainerFragment.J().z()) {
                                            playerContainerFragment.i0(true);
                                        }
                                    }
                                }
                            } else {
                                rv.S("PlayInteract", "LOAD_NEXT_EPISODE_SUCCESS needReset");
                                playerContainerFragment.c0();
                            }
                        }
                    } else {
                        rea.l(R.string.book_offline_tips);
                        Observable<Object> observable = LiveEventBus.get("book_offline");
                        InteractPlayletEntity interactPlayletEntity14 = playerContainerFragment.J().r;
                        observable.post(interactPlayletEntity14 != null ? interactPlayletEntity14.getBook_id() : null);
                        playerContainerFragment.J().l = true;
                        String str5 = ex0.a;
                        long jZ = xxa.a.z();
                        InteractPlayletEntity interactPlayletEntity15 = playerContainerFragment.J().r;
                        interactPlayletEntity15.getClass();
                        ex0.c(str5 + "/" + jZ + "/" + interactPlayletEntity15.getBook_id() + ".text");
                        this.c.finish();
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mv7(PlayerContainerFragment playerContainerFragment, FragmentActivity fragmentActivity) {
        this.b = playerContainerFragment;
        this.c = fragmentActivity;
    }
}
