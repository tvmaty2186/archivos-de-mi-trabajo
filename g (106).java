package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c0;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.ima.IMAPlayerAdapterWithPreload$PlayerState;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.bean.UserTestGroupInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.manager.PipManager$Status;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.CoinsExperience;
import com.newleaf.app.android.victor.player.bean.CompletePlayRewardResp;
import com.newleaf.app.android.victor.player.bean.DrainageBook;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.player.dialog.beforeComplete.BeforeCompleteRecommendDialog;
import com.newleaf.app.android.victor.player.realPlayer.PreloadResult;
import com.tiktok.util.TTConst;
import defpackage.cq4;
import defpackage.cw7;
import defpackage.dd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ev7;
import defpackage.fv7;
import defpackage.g58;
import defpackage.gf8;
import defpackage.go4;
import defpackage.goa;
import defpackage.i14;
import defpackage.ij6;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k5b;
import defpackage.kl4;
import defpackage.l5b;
import defpackage.lb0;
import defpackage.lp0;
import defpackage.lt8;
import defpackage.nq7;
import defpackage.oq7;
import defpackage.oq8;
import defpackage.ow7;
import defpackage.p57;
import defpackage.ps7;
import defpackage.qy9;
import defpackage.rea;
import defpackage.rv;
import defpackage.to4;
import defpackage.tp4;
import defpackage.u36;
import defpackage.v10;
import defpackage.wi;
import defpackage.xxa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements cq4 {
    public final /* synthetic */ PlayerContainerView2 a;

    public g(PlayerContainerView2 playerContainerView2) {
        this.a = playerContainerView2;
    }

    /* JADX WARN: Code duplicated, block: B:226:0x0535  */
    /* JADX WARN: Code duplicated, block: B:250:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:258:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:262:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:264:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:266:0x0605  */
    /* JADX WARN: Code duplicated, block: B:270:0x060d  */
    /* JADX WARN: Code duplicated, block: B:277:0x062c  */
    /* JADX WARN: Code duplicated, block: B:278:0x062f  */
    /* JADX WARN: Code duplicated, block: B:280:0x0637  */
    /* JADX WARN: Code duplicated, block: B:281:0x063a  */
    @Override // defpackage.cq4
    public final void B(TextureView textureView, int i2, String str, oq8 oq8Var) {
        String str2;
        int i3;
        String str3;
        int i4;
        String str4;
        int i5;
        int i6;
        Object lottery_prop;
        PlayletEntity playletEntity;
        String str5;
        CoinsExperience coins;
        PlayerContainerView2 playerContainerView2;
        EpisodeEntity episodeEntity;
        Integer index;
        com.newleaf.app.android.victor.player.dialog.a aVar;
        String chapter_id;
        String book_id;
        String chapter_id2;
        String book_id2;
        Integer intOrNull;
        UserInfoDetail user_info;
        EpisodePlayerActivity episodePlayerActivity;
        TextureView textureView2;
        PlayerContainerView2 playerContainerView3;
        EpisodeEntity episodeEntity2;
        Object next;
        EpisodeCatalogFragment episodeCatalogFragmentZ;
        i14 i14Var;
        CatalogView catalogView;
        str.getClass();
        oq8Var.getClass();
        EpisodeEntity episodeEntity3 = this.a.getMViewModel().F;
        if (!Intrinsics.b(episodeEntity3 != null ? episodeEntity3.getEntityUUID() : null, str)) {
            rv.C("PlayCommon", "startPlay callback error uid=" + str + " p=" + i2);
            return;
        }
        PlayerContainerView2 playerContainerView4 = this.a;
        EpisodeEntity episodeEntity4 = playerContainerView4.getMViewModel().F;
        if (episodeEntity4 != null && episodeEntity4.getViewType() == 0) {
            h mViewModel = playerContainerView4.getMViewModel();
            String chapter_id3 = episodeEntity4.getChapter_id();
            mViewModel.getClass();
            chapter_id3.getClass();
            if (chapter_id3.length() > 0) {
                ((Set) mViewModel.u.get()).add(chapter_id3);
                mViewModel.v.add(chapter_id3);
            }
            Iterator it = playerContainerView4.getMViewModel().t.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((CatalogBean) next).getChapter_id(), episodeEntity4.getChapter_id()));
            CatalogBean catalogBean = (CatalogBean) next;
            if (catalogBean != null) {
                catalogBean.set_watched(1);
                catalogBean.set_recent_update(0);
                CatalogDialog2 catalogDialog2 = playerContainerView4.C;
                if (catalogDialog2 != null && (episodeCatalogFragmentZ = catalogDialog2.z()) != null && (i14Var = episodeCatalogFragmentZ.b) != null && (catalogView = i14Var.r) != null) {
                    catalogView.e();
                }
            }
        }
        AtomicBoolean atomicBoolean = this.a.i0;
        if (atomicBoolean.compareAndSet(false, true)) {
            WeakReference weakReference = u36.a;
            if (!u36.b(3)) {
                atomicBoolean.set(false);
            }
        }
        this.a.T = oq8.a(oq8Var);
        if (this.a.getMViewModel().W0 == null) {
            this.a.getMViewModel().W0 = Integer.valueOf(oq8Var.k);
            this.a.getMViewModel().Y0 = oq8Var.b;
        }
        if (this.a.getMViewModel().Y0 != oq8Var.b) {
            PlayerContainerView2 playerContainerView5 = this.a;
            tp4.b(playerContainerView5.R, Float.valueOf(playerContainerView5.getMViewModel().Y0), null, 2);
        }
        if (this.a.getMViewModel().i1 != null) {
            PlayerContainerView2 playerContainerView6 = this.a;
            EpisodeEntity episodeEntity5 = playerContainerView6.getMViewModel().F;
            if (episodeEntity5 != null && episodeEntity5.getHdExperienceStatus() == 0) {
                playerContainerView6.f0();
                com.newleaf.app.android.victor.player.dialog.a aVar2 = playerContainerView6.f2248i;
                if (aVar2 != null) {
                    aVar2.l();
                }
            }
            playerContainerView6.getMViewModel().i1 = null;
        }
        Integer num = this.a.getMViewModel().W0;
        if (num != null) {
            PlayerContainerView2 playerContainerView7 = this.a;
            int iIntValue = num.intValue();
            int i7 = oq8Var.k;
            if (iIntValue != i7) {
                rv.S("PlayCommon", "start switch resolution " + iIntValue + "," + i7);
                if (iIntValue == 0) {
                    playerContainerView7.I = 2;
                    if (xxa.a.c0()) {
                        oq8 oq8Var2 = playerContainerView7.T;
                        rv.S("PlayCommon", "start switch auto mode abr open " + (oq8Var2 != null ? Integer.valueOf(oq8Var2.l) : null));
                        playerContainerView7.R.E();
                    } else {
                        playerContainerView7.h1(playerContainerView7.getMViewModel().O());
                    }
                } else {
                    playerContainerView7.I = 3;
                    playerContainerView7.h1(iIntValue);
                }
            }
        }
        if (!Intrinsics.b(this.a.getMViewModel().Z0, oq8Var.q)) {
            ij6.x("start switch subtitleLang wanted=", this.a.getMViewModel().Z0, ",player=", oq8Var.q, "PlayCommon");
            String str6 = this.a.getMViewModel().Z0;
            if (str6 != null) {
                this.a.R.setExtSubtitleUrl(str6);
            }
        }
        oq7 oq7Var = this.a.getMViewModel().w1;
        oq7Var.getClass();
        AtomicBoolean atomicBoolean2 = oq7.o;
        if (lb0.E()) {
            oq7Var.f3831h = textureView;
        }
        h mViewModel2 = this.a.getMViewModel();
        int mCurrentPosition = this.a.getMCurrentPosition();
        PlayletEntity playletEntity2 = mViewModel2.E;
        if (playletEntity2 != null && (episodeEntity2 = (EpisodeEntity) gf8.z(mCurrentPosition, mViewModel2.P())) != null) {
            mViewModel2.h(null, null, new PlayerViewModel$recordHistoricalProgress$1$1$1(episodeEntity2, mCurrentPosition, playletEntity2, null));
        }
        this.a.getMViewModel().getClass();
        this.a.getMViewModel().v1.e();
        this.a.getOpeningAnimInterceptor().getClass();
        EpisodeEntity episodeEntity6 = this.a.getMViewModel().F;
        if (episodeEntity6 != null) {
            PlayerContainerView2 playerContainerView8 = this.a;
            if (playerContainerView8.getMViewModel().v1.y) {
                str2 = "PlayCommon";
                i3 = 1;
                str3 = ",";
                playerContainerView3 = playerContainerView8;
            } else {
                String t_book_id = episodeEntity6.getT_book_id();
                if (t_book_id.length() == 0) {
                    PlayletEntity playletEntity3 = playerContainerView8.getMViewModel().E;
                    t_book_id = playletEntity3 != null ? playletEntity3.getT_book_id() : null;
                }
                String chapter_id4 = episodeEntity6.getChapter_id();
                int serial_number = episodeEntity6.getSerial_number();
                long j = playerContainerView8.getMViewModel().u1;
                episodeEntity6.getDuration();
                ps7 ps7Var = playerContainerView8.getMViewModel().v1;
                oq8 oq8Var3 = playerContainerView8.T;
                Integer numValueOf = oq8Var3 != null ? Integer.valueOf(oq8Var3.f3834i) : null;
                String str7 = playerContainerView8.getMViewModel().Z0;
                if (str7 == null) {
                    str7 = "";
                }
                str3 = ",";
                str2 = "PlayCommon";
                i3 = 1;
                p57.t(t_book_id, chapter_id4, serial_number, j, 3, ps7Var, oq8Var, numValueOf, str7, (PreloadResult) playerContainerView8.getMViewModel().H1.e.get(Integer.valueOf(playerContainerView8.getMCurrentPosition())), null, null, 6144);
                playerContainerView8.getMViewModel().v1.y = true;
                playerContainerView3 = playerContainerView8;
            }
            playerContainerView3.S(episodeEntity6);
            playerContainerView3.T();
        } else {
            str2 = "PlayCommon";
            i3 = 1;
            str3 = ",";
        }
        this.a.getActionHandler().removeMessages(1021);
        this.a.getActionHandler().removeMessages(1020);
        if (oq8Var.p == Integer.MIN_VALUE) {
            i4 = 0;
            this.a.b1(false);
        } else {
            i4 = 0;
        }
        this.a.g0();
        PlayerContainerView2 playerContainerView9 = this.a;
        try {
            oq7 oq7Var2 = playerContainerView9.getMViewModel().w1;
            EpisodeEntity episodeEntity7 = playerContainerView9.getMViewModel().F;
            int screen_mode = episodeEntity7 != null ? episodeEntity7.getScreen_mode() : i4;
            int i8 = oq8Var.c;
            int i9 = oq8Var.d;
            oq7Var2.getClass();
            if (lb0.E() && (episodePlayerActivity = oq7Var2.n) != null && (textureView2 = oq7Var2.f3831h) != null) {
                if (!textureView2.isLaidOut() || textureView2.isLayoutRequested()) {
                    textureView2.addOnLayoutChangeListener(new nq7(oq7Var2, episodePlayerActivity, screen_mode, i8, i9));
                } else if (Build.VERSION.SDK_INT >= 31) {
                    oq7.i(oq7Var2, episodePlayerActivity, screen_mode, i8, i9, 48);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (oq8Var.x) {
            EpisodeEntity episodeEntity8 = this.a.getMViewModel().F;
            str4 = str2;
            jl5.t("onShouldChangeResolution ", episodeEntity8 != null ? episodeEntity8.getEntityUUID() : null, str4);
            Integer num2 = (Integer) this.a.getMViewModel().U0.get(Integer.valueOf(oq8Var.c));
            if (num2 != null) {
                PlayerContainerView2 playerContainerView10 = this.a;
                int iIntValue2 = num2.intValue();
                playerContainerView10.getMViewModel().H1.e(playerContainerView10.getMCurrentPosition(), iIntValue2);
                playerContainerView10.getMViewModel().X0 = Integer.valueOf(iIntValue2);
                oq8 oq8Var4 = playerContainerView10.T;
                if (oq8Var4 != null) {
                    oq8Var4.l = num2.intValue();
                }
                playerContainerView10.R.j(i4, iIntValue2);
            }
        } else {
            str4 = str2;
        }
        boolean zN = this.a.getMViewModel().W().n(new cw7(this.a, 10));
        rv.S(str4, "adStrategyFreeChapterManager record position=" + this.a.getMCurrentPosition() + " result=" + zN);
        if (!zN) {
            this.a.s0();
        }
        HashMap map = this.a.getMViewModel().I1;
        EpisodeEntity episodeEntity9 = this.a.getMViewModel().F;
        Integer num3 = (Integer) map.get(episodeEntity9 != null ? episodeEntity9.getChapter_id() : null);
        if (num3 == null || num3.intValue() != i3) {
            if (num3 != null) {
                i5 = 2;
                if (num3.intValue() == 2) {
                }
                playletEntity = this.a.getMViewModel().E;
                if (playletEntity != null && (coins = playletEntity.getCoins()) != null) {
                    playerContainerView2 = this.a;
                    episodeEntity = playerContainerView2.getMViewModel().F;
                    if (episodeEntity != null) {
                        lottery_prop = episodeEntity.getLottery_prop();
                    }
                    if (lottery_prop == null) {
                        index = coins.getIndex();
                        EpisodeEntity episodeEntity10 = playerContainerView2.getMViewModel().F;
                        int serial_number2 = (episodeEntity10 != null ? episodeEntity10.getSerial_number() : Integer.MIN_VALUE) + i3;
                        if (index != null && index.intValue() == serial_number2 && (aVar = playerContainerView2.f2248i) != null) {
                            aVar.k(coins);
                        }
                    }
                }
                int mCurrentPosition2 = this.a.getMCurrentPosition();
                if (this.a.getMViewModel().v1.v == i6) {
                    str5 = "preRender";
                } else if (oq8Var.o > 0) {
                    str5 = "preLoad";
                } else {
                    str5 = "no";
                }
                boolean z = this.a.getMViewModel().j1;
                long jG = this.a.getMViewModel().v1.g();
                long j2 = oq8Var.o;
                String str8 = this.a.getMViewModel().Z0;
                StringBuilder sbN = dv9.n(mCurrentPosition2, "start su cur=", ",msg=", str5, ", ***");
                sbN.append(z);
                String str9 = str3;
                sbN.append(str9);
                sbN.append(jG);
                ij6.y(sbN, j2, str9, ",curSub=");
                sbN.append(str8);
                rv.S(str4, sbN.toString());
            }
            i6 = 3;
            lottery_prop = null;
            playletEntity = this.a.getMViewModel().E;
            if (playletEntity != null) {
                playerContainerView2 = this.a;
                episodeEntity = playerContainerView2.getMViewModel().F;
                if (episodeEntity != null) {
                    lottery_prop = episodeEntity.getLottery_prop();
                }
                if (lottery_prop == null) {
                    index = coins.getIndex();
                    EpisodeEntity episodeEntity11 = playerContainerView2.getMViewModel().F;
                    int serial_number3 = (episodeEntity11 != null ? episodeEntity11.getSerial_number() : Integer.MIN_VALUE) + i3;
                    if (index != null) {
                        aVar.k(coins);
                    }
                }
            }
            int mCurrentPosition3 = this.a.getMCurrentPosition();
            if (this.a.getMViewModel().v1.v == i6) {
                str5 = "preRender";
            } else if (oq8Var.o > 0) {
                str5 = "preLoad";
            } else {
                str5 = "no";
            }
            boolean z2 = this.a.getMViewModel().j1;
            long jG2 = this.a.getMViewModel().v1.g();
            long j3 = oq8Var.o;
            String str10 = this.a.getMViewModel().Z0;
            StringBuilder sbN2 = dv9.n(mCurrentPosition3, "start su cur=", ",msg=", str5, ", ***");
            sbN2.append(z2);
            String str11 = str3;
            sbN2.append(str11);
            sbN2.append(jG2);
            ij6.y(sbN2, j3, str11, ",curSub=");
            sbN2.append(str10);
            rv.S(str4, sbN2.toString());
        }
        i5 = 2;
        com.newleaf.app.android.victor.player.dialog.a aVar3 = this.a.f2248i;
        if (aVar3 != null) {
            PlayerContainerView2 playerContainerView11 = aVar3.d;
            Context context = aVar3.a;
            h hVar = aVar3.b;
            if (hVar == null || hVar.b0()) {
                i6 = 3;
                lottery_prop = null;
            } else {
                lottery_prop = null;
                if (hVar.w1.e(null) || aVar3.n > 0 || hVar.w(null)) {
                    i6 = 3;
                } else {
                    com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                    UserInfo userInfoB = lVar.B();
                    String coinVisibilityFrequency = (userInfoB == null || (user_info = userInfoB.getUser_info()) == null) ? null : user_info.getCoinVisibilityFrequency();
                    int iIntValue3 = (coinVisibilityFrequency == null || (intOrNull = StringsKt.toIntOrNull(coinVisibilityFrequency)) == null) ? i4 : intOrNull.intValue();
                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                    String strI = do3.i(lVar.A(), "#user_coins_experience_dialog_counts");
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    int iIntValue4 = g58Var.b(i4, strI).intValue();
                    if (iIntValue3 <= iIntValue4) {
                        i6 = 3;
                    } else {
                        if (num3 != null && num3.intValue() == i3) {
                            String strO = ji1.o(R.string.coins_unlock_free);
                            context.getClass();
                            strO.getClass();
                            aVar3.k = kl4.w((AppCompatActivity) context, strO, 4, false, new ev7(aVar3, 6), new fv7(aVar3, i5), null, 200);
                            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                            EpisodeEntity episodeEntity12 = hVar.F;
                            String str12 = (episodeEntity12 == null || (book_id2 = episodeEntity12.getBook_id()) == null) ? "" : book_id2;
                            EpisodeEntity episodeEntity13 = hVar.F;
                            String str13 = (episodeEntity13 == null || (chapter_id2 = episodeEntity13.getChapter_id()) == null) ? "" : chapter_id2;
                            EpisodeEntity episodeEntity14 = hVar.F;
                            cVar.C0("trial_end_show", "player_coins_unlock", str12, episodeEntity14 != null ? episodeEntity14.getSerial_number() : i4, str13, playerContainerView11.getReportVideoRealQuality(), hVar.R0);
                            com.newleaf.app.android.victor.util.g.i0(iIntValue4 + i3);
                        } else if (num3 != null && num3.intValue() == i5) {
                            String strO2 = ji1.o(R.string.vip_unlock_free);
                            context.getClass();
                            strO2.getClass();
                            i6 = 3;
                            aVar3.k = kl4.w((AppCompatActivity) context, strO2, 3, false, new ev7(aVar3, 7), new fv7(aVar3, 3), null, 200);
                            com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                            EpisodeEntity episodeEntity15 = hVar.F;
                            String str14 = (episodeEntity15 == null || (book_id = episodeEntity15.getBook_id()) == null) ? "" : book_id;
                            EpisodeEntity episodeEntity16 = hVar.F;
                            String str15 = (episodeEntity16 == null || (chapter_id = episodeEntity16.getChapter_id()) == null) ? "" : chapter_id;
                            EpisodeEntity episodeEntity17 = hVar.F;
                            cVar2.C0("trial_end_show", "player_vip_unlock", str14, episodeEntity17 != null ? episodeEntity17.getSerial_number() : i4, str15, playerContainerView11.getReportVideoRealQuality(), hVar.R0);
                            com.newleaf.app.android.victor.util.g.i0(iIntValue4 + i3);
                        }
                        i6 = 3;
                    }
                }
            }
        } else {
            i6 = 3;
            lottery_prop = null;
        }
        HashMap map2 = this.a.getMViewModel().I1;
        EpisodeEntity episodeEntity18 = this.a.getMViewModel().F;
        map2.put(episodeEntity18 != null ? episodeEntity18.getChapter_id() : lottery_prop, -1);
        playletEntity = this.a.getMViewModel().E;
        if (playletEntity != null) {
            playerContainerView2 = this.a;
            episodeEntity = playerContainerView2.getMViewModel().F;
            if (episodeEntity != null) {
                lottery_prop = episodeEntity.getLottery_prop();
            }
            if (lottery_prop == null) {
                index = coins.getIndex();
                EpisodeEntity episodeEntity19 = playerContainerView2.getMViewModel().F;
                int serial_number4 = (episodeEntity19 != null ? episodeEntity19.getSerial_number() : Integer.MIN_VALUE) + i3;
                if (index != null) {
                    aVar.k(coins);
                }
            }
        }
        int mCurrentPosition4 = this.a.getMCurrentPosition();
        if (this.a.getMViewModel().v1.v == i6) {
            str5 = "preRender";
        } else if (oq8Var.o > 0) {
            str5 = "preLoad";
        } else {
            str5 = "no";
        }
        boolean z3 = this.a.getMViewModel().j1;
        long jG3 = this.a.getMViewModel().v1.g();
        long j4 = oq8Var.o;
        String str16 = this.a.getMViewModel().Z0;
        StringBuilder sbN3 = dv9.n(mCurrentPosition4, "start su cur=", ",msg=", str5, ", ***");
        sbN3.append(z3);
        String str17 = str3;
        sbN3.append(str17);
        sbN3.append(jG3);
        ij6.y(sbN3, j4, str17, ",curSub=");
        sbN3.append(str16);
        rv.S(str4, sbN3.toString());
    }

    @Override // defpackage.cq4
    public final void C(int i2, String str) {
        str.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (str.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
            playerContainerView2.c = false;
        }
        playerContainerView2.b1(false);
        playerContainerView2.getMViewModel().v1.c();
        rv.S("PlayCommon", "endBuffer,rea=" + i2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    @Override // defpackage.cq4
    public final void F(int i2, long j, String str) {
        Integer num;
        String book_id;
        String chapter_id;
        int iIntValue;
        Object objPrevious;
        str.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (str.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
            playerContainerView2.c = true;
            com.newleaf.app.android.victor.player.statistics.c cVar = playerContainerView2.b;
            if (cVar != null) {
                cVar.c();
            }
        }
        playerContainerView2.getMViewModel().v1.b(i2);
        playerContainerView2.getMViewModel().v1.p(i2);
        playerContainerView2.b1(true);
        rv.S("PlayCommon", "startBuffer,rea=" + i2);
        if (i2 == 2) {
            h mViewModel = playerContainerView2.getMViewModel();
            Integer num2 = mViewModel.W0;
            if (num2 == null || (iIntValue = num2.intValue()) == 0) {
                num = null;
            } else {
                ArrayList arrayList = mViewModel.V0;
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    arrayList2.add(Integer.valueOf((int) ((Number) obj).floatValue()));
                }
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    if (((Number) obj2).intValue() > 0) {
                        arrayList3.add(obj2);
                    }
                }
                List listH0 = CollectionsKt.h0(CollectionsKt.q0(CollectionsKt.s0(arrayList3)));
                if (!listH0.isEmpty() && iIntValue > ((Number) CollectionsKt.P(listH0)).intValue()) {
                    ListIterator listIterator = listH0.listIterator(listH0.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (((Number) objPrevious).intValue() >= iIntValue);
                    num = (Integer) objPrevious;
                } else {
                    num = null;
                }
            }
            if (num == null) {
                rv.S("PlayCommon", "currentType=" + playerContainerView2.getMViewModel().W0 + ", " + playerContainerView2.getMViewModel().V0 + "  no targetQuality for weak net guide");
                return;
            }
            com.newleaf.app.android.victor.player.dialog.a aVar = playerContainerView2.f2248i;
            if (aVar != null) {
                int iIntValue2 = num.intValue();
                h hVar = aVar.b;
                if (hVar != null) {
                    oq7 oq7Var = hVar.w1;
                    AtomicBoolean atomicBoolean = oq7.o;
                    if (oq7Var.e(null)) {
                        hVar.g1 = 1;
                        return;
                    }
                    g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                    if (System.currentTimeMillis() - g58Var.d(0L, lVar.A() + "player_show_loading_time").longValue() < 300000) {
                        return;
                    }
                    long j2 = aVar.o;
                    if (j2 == Long.MAX_VALUE) {
                        return;
                    }
                    if (j2 == 0) {
                        aVar.o = j;
                        return;
                    }
                    if (j - j2 > 30000000) {
                        aVar.o = j;
                        return;
                    }
                    rv.S("PlayView", "[WeakNet] playDuration " + j + " to down resolution");
                    aVar.o = Long.MAX_VALUE;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    g58 g58Var2 = com.newleaf.app.android.victor.util.g.b;
                    if (g58Var2 == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    g58Var2.i(jCurrentTimeMillis, lVar.A() + "player_show_loading_time");
                    rea.j(ji1.o(R.string.player_definition_toast_ing));
                    String strO = ji1.o(R.string.player_definition_weak_network_desc);
                    Context context = aVar.a;
                    context.getClass();
                    strO.getClass();
                    aVar.k = kl4.w((AppCompatActivity) context, strO, 5, hVar.b0(), new lp0(aVar, iIntValue2, 5), new fv7(aVar, 0), null, 192);
                    LinkedHashMap linkedHashMapN = v10.n("_action", "show", "_scene_name", "chap_play_scene");
                    linkedHashMapN.put("_page_name", "player");
                    EpisodeEntity episodeEntity2 = hVar.F;
                    String str2 = "";
                    if (episodeEntity2 == null || (book_id = episodeEntity2.getBook_id()) == null) {
                        book_id = "";
                    }
                    linkedHashMapN.put("_story_id", book_id);
                    EpisodeEntity episodeEntity3 = hVar.F;
                    if (episodeEntity3 != null && (chapter_id = episodeEntity3.getChapter_id()) != null) {
                        str2 = chapter_id;
                    }
                    linkedHashMapN.put("_chap_id", str2);
                    EpisodeEntity episodeEntity4 = hVar.F;
                    linkedHashMapN.put("_chap_order_id", Integer.valueOf(episodeEntity4 != null ? episodeEntity4.getSerial_number() : 0));
                    lt8.a.I("m_custom_event", "lower_clarity_tip_click", linkedHashMapN);
                }
            }
        }
    }

    @Override // defpackage.cq4
    public final void G(String str, Long l, Long l2, int i2, Float f, boolean z, long j, int i3, int i4, oq8 oq8Var) {
        str.getClass();
        oq8Var.getClass();
        if (z) {
            PlayerContainerView2 playerContainerView2 = this.a;
            if (playerContainerView2.getMViewModel().v1.z) {
                return;
            }
            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
            String t_book_id = episodeEntity != null ? episodeEntity.getT_book_id() : null;
            Lazy lazy = qy9.a;
            String str2 = t_book_id == null ? "" : t_book_id;
            String strP0 = StringsKt.p0(str, "_");
            EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
            int serial_number = episodeEntity2 != null ? episodeEntity2.getSerial_number() : 0;
            long j2 = oq8Var.a;
            Long lValueOf = Long.valueOf(j / 1000);
            ps7 ps7Var = playerContainerView2.getMViewModel().v1;
            Integer numValueOf = Integer.valueOf(i2);
            oq8 oq8Var2 = playerContainerView2.T;
            Integer numValueOf2 = oq8Var2 != null ? Integer.valueOf(oq8Var2.f3834i) : null;
            String str3 = playerContainerView2.getMViewModel().Z0;
            p57.q(str2, strP0, serial_number, j2, 3, i4, lValueOf, l, l2, ps7Var, oq8Var, numValueOf, f, numValueOf2, str3 == null ? "" : str3, i3, null, null, 196608);
            playerContainerView2.getMViewModel().v1.z = true;
            playerContainerView2.getMViewModel().v1.l = false;
            playerContainerView2.getOpeningAnimInterceptor().getClass();
        }
    }

    @Override // defpackage.cq4
    public final void H(int i2, String str, String str2, oq8 oq8Var) {
        com.newleaf.app.android.victor.player.statistics.c cVar;
        str.getClass();
        str2.getClass();
        oq8Var.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (str2.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null) && (cVar = playerContainerView2.b) != null) {
            cVar.c();
        }
        rv.C("PlayCommon", " onError  errorCode=" + i2 + "   errorMsg=" + str + "  ");
        if (playerContainerView2.getMViewModel().v1.A) {
            return;
        }
        playerContainerView2.getMViewModel().v1.A = true;
        try {
            EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
            if (episodeEntity2 != null) {
                playerContainerView2.getMViewModel().v1.k = i2;
                p57.r(episodeEntity2.getT_book_id(), episodeEntity2.getChapter_id(), episodeEntity2.getSerial_number(), playerContainerView2.getMViewModel().u1 <= 0 ? 1000000001L : playerContainerView2.getMViewModel().u1, 3, String.valueOf(i2), str, Long.valueOf(episodeEntity2.getDuration()), playerContainerView2.getMViewModel().v1, oq8Var, episodeEntity2.getScreen_mode());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.cq4
    public final void K(String str) {
        str.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (!Intrinsics.b(episodeEntity != null ? episodeEntity.getEntityUUID() : null, str)) {
            rv.S("PlayCommon", "onPrepared=su back,".concat(str));
            return;
        }
        rv.S("PlayCommon", "onPrepared=su,".concat(str));
        if (!playerContainerView2.isUserAlreadyExecutorStart) {
            rv.C("PlayCommon", "onPrepared_start =fail");
        } else {
            rv.S("PlayCommon", "onPrepared_start =su");
            playerContainerView2.d1(playerContainerView2.getMViewModel().y);
        }
    }

    @Override // defpackage.cq4
    public final void L(String str) {
        str.getClass();
        EpisodeEntity episodeEntity = this.a.getMViewModel().F;
        if (episodeEntity != null) {
            if (Intrinsics.b(episodeEntity.getEntityUUID(), str)) {
                rv.S("PlayCommon", "onRenderFirstFrame=su u=".concat(str));
            } else {
                rv.S("PlayCommon", "onRenderFirstFrame=su back u=".concat(str));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cq4
    public final void N(InfoBean infoBean, String str) {
        String group;
        SerialBeforeCompleteView serialBeforeCompleteView;
        SerialBeforeCompleteView serialBeforeCompleteView2;
        SerialBeforeCompleteView serialBeforeCompleteView3;
        BeforeCompleteRecommendDialog beforeCompleteRecommendDialog;
        String book_id;
        String book_id2;
        ArrayList<UserTestGroupInfo> test_group;
        str.getClass();
        InfoCode code = infoBean.getCode();
        int i2 = code == null ? -1 : ow7.$EnumSwitchMapping$0[code.ordinal()];
        PlayerContainerView2 playerContainerView2 = this.a;
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            rv.S("PlayCommon", "AutoPlayStart");
            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
            if (episodeEntity == null || episodeEntity.getIs_lock() != 1 || playerContainerView2.getMViewModel().X()) {
                playerContainerView2.R.v();
                return;
            }
            return;
        }
        long extraValue = infoBean.getExtraValue();
        try {
            if (extraValue != playerContainerView2.getVideoPositionTime()) {
                EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                UserTestGroupInfo userTestGroupInfo = null;
                if (str.equals(episodeEntity2 != null ? episodeEntity2.getEntityUUID() : null)) {
                    playerContainerView2.getMViewModel().o.setValue(Long.valueOf(extraValue));
                    com.newleaf.app.android.victor.player.statistics.c cVar = playerContainerView2.b;
                    if (cVar != null) {
                        cVar.b(extraValue);
                    }
                    playerContainerView2.R.M(playerContainerView2.getVideoPositionTime());
                    oq7 oq7Var = playerContainerView2.getMViewModel().w1;
                    AtomicBoolean atomicBoolean = oq7.o;
                    if (oq7Var.e(null)) {
                        if (playerContainerView2.getMViewModel().e1 != 0) {
                            playerContainerView2.getHdExperienceRight();
                            return;
                        }
                        return;
                    }
                    playerContainerView2.getMViewModel().A0(extraValue);
                    h mViewModel = playerContainerView2.getMViewModel();
                    long videoPositionTime = playerContainerView2.getVideoPositionTime();
                    PlayletEntity playletEntity = mViewModel.E;
                    if (playletEntity != null && playletEntity.is_preview() == 1) {
                        EpisodeEntity episodeEntity3 = mViewModel.F;
                        Long lValueOf = episodeEntity3 != null ? Long.valueOf(episodeEntity3.getDuration()) : null;
                        lValueOf.getClass();
                        if (lValueOf.longValue() - (videoPositionTime / 1000) < 5 && !mViewModel.Y && !mViewModel.H0 && playerContainerView2.getMViewModel().F1 != 2) {
                            PlayerContainerView2.H(playerContainerView2);
                        }
                    }
                    if (playerContainerView2.getMViewModel().p1) {
                        playerContainerView2.Y0(playerContainerView2.getVideoPositionTime(), true, true);
                        return;
                    }
                    UserInfo userInfoB = xxa.a.B();
                    if (userInfoB != null && (test_group = userInfoB.getTest_group()) != null) {
                        int size = test_group.size();
                        int i3 = 0;
                        while (i3 < size) {
                            UserTestGroupInfo userTestGroupInfo2 = test_group.get(i3);
                            i3++;
                            if ("dev32.5_book_finish_read".equals(userTestGroupInfo2.getName())) {
                                userTestGroupInfo = userTestGroupInfo2;
                                break;
                            }
                        }
                        userTestGroupInfo = userTestGroupInfo;
                    }
                    String str2 = "";
                    if (userTestGroupInfo == null || (group = userTestGroupInfo.getGroup()) == null) {
                        group = "";
                    }
                    if (group.equals("1")) {
                        playerContainerView2.getMViewModel().E();
                        CompletePlayRewardView completePlayRewardView = playerContainerView2.getMBinding().B;
                        completePlayRewardView.getClass();
                        if (completePlayRewardView.getVisibility() != 0 && playerContainerView2.getMViewModel().l0(playerContainerView2.getVideoPositionTime())) {
                            LinkedHashMap linkedHashMap = playerContainerView2.getMViewModel().a2;
                            PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                            if (playletEntity2 == null || (book_id = playletEntity2.getBook_id()) == null) {
                                book_id = "";
                            }
                            linkedHashMap.put(book_id, Boolean.TRUE);
                            LinkedHashMap linkedHashMap2 = playerContainerView2.getMViewModel().Z1;
                            PlayletEntity playletEntity3 = playerContainerView2.getMViewModel().E;
                            if (playletEntity3 != null && (book_id2 = playletEntity3.getBook_id()) != null) {
                                str2 = book_id2;
                            }
                            BaseResp baseResp = (BaseResp) linkedHashMap2.get(str2);
                            if (baseResp != null && baseResp.isResponceOk()) {
                                playerContainerView2.getMBinding().B.setMarginBottom(playerContainerView2.getMViewModel().F1 == 2 ? goa.e(32.0f) : goa.e(60.0f));
                                CompletePlayRewardView completePlayRewardView2 = playerContainerView2.getMBinding().B;
                                T t = baseResp.data;
                                t.getClass();
                                completePlayRewardView2.setContent((CompletePlayRewardResp) t);
                                CompletePlayRewardView completePlayRewardView3 = playerContainerView2.getMBinding().B;
                                completePlayRewardView3.getClass();
                                completePlayRewardView3.setVisibility(0);
                                playerContainerView2.getMBinding().B.u();
                            }
                        }
                    }
                    if (playerContainerView2.getMViewModel().F1 == 2) {
                        playerContainerView2.getHdExperienceRight();
                        return;
                    }
                    if (playerContainerView2.getMBinding().u.getVisibility() == 8 && (((serialBeforeCompleteView3 = playerContainerView2.q) == null || serialBeforeCompleteView3.getVisibility() != 0) && (((beforeCompleteRecommendDialog = playerContainerView2.j) == null || !beforeCompleteRecommendDialog.isAdded()) && playerContainerView2.getMViewModel().n0(playerContainerView2.getVideoPositionTime())))) {
                        PlayerContainerView2.G(playerContainerView2);
                    }
                    h mViewModel2 = playerContainerView2.getMViewModel();
                    long videoPositionTime2 = playerContainerView2.getVideoPositionTime();
                    mViewModel2.getClass();
                    try {
                        EpisodeEntity episodeEntity4 = mViewModel2.F;
                        episodeEntity4.getClass();
                        AdvertPopBean adPobBean = episodeEntity4.getAdPobBean();
                        if (adPobBean != null && videoPositionTime2 / 1000 > adPobBean.getPop_up_second()) {
                            EpisodeEntity episodeEntity5 = mViewModel2.F;
                            episodeEntity5.getClass();
                            if (!episodeEntity5.getHasShowedADPob() && playerContainerView2.getMBinding().v.getVisibility() == 8 && playerContainerView2.getMBinding().u.getVisibility() == 8 && ((serialBeforeCompleteView2 = playerContainerView2.q) == null || serialBeforeCompleteView2.getVisibility() != 0)) {
                                if (playerContainerView2.getRecommendBookLayout() != null) {
                                    View recommendBookLayout = playerContainerView2.getRecommendBookLayout();
                                    recommendBookLayout.getClass();
                                    recommendBookLayout.setVisibility(8);
                                    playerContainerView2.getActionHandler().removeMessages(1023);
                                }
                                playerContainerView2.Q0();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    DrainageBook drainageBookB0 = playerContainerView2.getMViewModel().B0(playerContainerView2.getVideoPositionTime());
                    if (playerContainerView2.getMBinding().v.getVisibility() == 8 && playerContainerView2.getMBinding().u.getVisibility() == 8 && (((serialBeforeCompleteView = playerContainerView2.q) == null || serialBeforeCompleteView.getVisibility() != 0) && drainageBookB0 != null)) {
                        playerContainerView2.Z0(drainageBookB0);
                    }
                    playerContainerView2.getHdExperienceRight();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // defpackage.cq4
    public final void a(int i2, String str) {
        str.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        if (i2 == playerContainerView2.getMCurrentPosition()) {
            js1.q(i2, "cur po=", "PlayCommon");
        } else {
            playerContainerView2.k = i2;
            js1.q(i2, "next po=", "PlayCommon");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d1 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01dc A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:118:0x0203  */
    /* JADX WARN: Code duplicated, block: B:121:0x0209 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0210  */
    /* JADX WARN: Code duplicated, block: B:129:0x0220  */
    /* JADX WARN: Code duplicated, block: B:131:0x0224 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x022b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x023b A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0242  */
    /* JADX WARN: Code duplicated, block: B:143:0x0251 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0279 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0282 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0290  */
    /* JADX WARN: Code duplicated, block: B:150:0x0293 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0297 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02a9 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ce A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:177:0x02e4 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:184:0x02f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x02fb A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0302  */
    /* JADX WARN: Code duplicated, block: B:86:0x0172 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x019d A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a8 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b4 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01b8 A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cd A[Catch: Exception -> 0x00cb, TryCatch #0 {Exception -> 0x00cb, blocks: (B:19:0x0071, B:30:0x009a, B:32:0x00a2, B:35:0x00a8, B:37:0x00ae, B:39:0x00c5, B:43:0x00d0, B:45:0x00df, B:47:0x00e3, B:48:0x00e5, B:50:0x00fb, B:55:0x0107, B:57:0x010b, B:62:0x0117, B:64:0x011b, B:66:0x0124, B:68:0x0128, B:74:0x0136, B:76:0x013e, B:78:0x0144, B:85:0x015a, B:82:0x014d, B:84:0x0155, B:86:0x0172, B:88:0x019d, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:105:0x01e3, B:107:0x01e9, B:112:0x01f5, B:114:0x01f9, B:119:0x0205, B:121:0x0209, B:123:0x0212, B:125:0x0216, B:131:0x0224, B:133:0x022c, B:135:0x0232, B:142:0x0248, B:139:0x023b, B:141:0x0243, B:99:0x01cd, B:101:0x01d1, B:103:0x01d9, B:104:0x01dc, B:143:0x0251, B:145:0x0279, B:147:0x0282, B:150:0x0293, B:152:0x0297, B:153:0x0299, B:155:0x02a9, B:156:0x02b0, B:158:0x02b6, B:161:0x02be, B:163:0x02c2, B:166:0x02ca, B:168:0x02ce, B:169:0x02d3, B:171:0x02d7, B:177:0x02e4, B:179:0x02ec, B:181:0x02f2, B:188:0x0308, B:185:0x02fb, B:187:0x0303), top: B:193:0x0071 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:143:0x0251, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x0172, please report this as an issue */
    @Override // defpackage.cq4
    public final void l(int i2, int i3, String str) {
        int serial_number;
        EpisodeEntity episodeEntity;
        String book_id;
        EpisodeEntity episodeEntity2;
        String chapter_id;
        EpisodeEntity episodeEntity3;
        EpisodeEntity episodeEntity4;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        String t_book_id;
        EpisodeEntity episodeEntity5;
        String str3;
        EpisodeEntity episodeEntity6;
        String str4;
        EpisodeEntity episodeEntity7;
        int serial_number2;
        EpisodeEntity episodeEntity8;
        String str5;
        Integer numValueOf3;
        Integer numValueOf4;
        String t_book_id2;
        String chapter_id2;
        String book_id2;
        boolean z;
        Integer num;
        String t_book_id3;
        String chapter_id3;
        String book_id3;
        str.getClass();
        oq8 oq8Var = this.a.T;
        rv.S("PlayCommon", " onVideoResolutionChanged resolution=" + i2 + ",curQuality=" + (oq8Var != null ? Integer.valueOf(oq8Var.k) : null));
        EpisodeEntity episodeEntity9 = this.a.getMViewModel().F;
        if (str.equals(episodeEntity9 != null ? episodeEntity9.getEntityUUID() : null)) {
            PlayerContainerView2 playerContainerView2 = this.a;
            com.newleaf.app.android.victor.player.dialog.a aVar = playerContainerView2.f2248i;
            if (aVar != null) {
                int i4 = playerContainerView2.I;
                PlayerContainerView2 playerContainerView3 = aVar.d;
                h hVar = aVar.b;
                if (hVar != null) {
                    tp4 r = playerContainerView3.getR();
                    oq8 t = playerContainerView3.getT();
                    int mCurrentPosition = playerContainerView3.getMCurrentPosition();
                    try {
                        Integer num2 = (Integer) hVar.U0.get(Integer.valueOf(i2));
                        if (num2 != null) {
                            String strValueOf = TTConst.TRACK_TYPE_AUTO;
                            if (i4 == 0) {
                                rv.S("PlayView", "[Quality] auto mode change=" + num2);
                                r.j(0, num2.intValue());
                                tp4.b(r, null, 0, 1);
                                if (xxa.a.r().equals("1")) {
                                    com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                                    com.newleaf.app.android.victor.util.g.d0(0);
                                }
                                if (t != null) {
                                    t.m = t.l;
                                    serial_number = 0;
                                    t.k = 0;
                                    t.l = num2.intValue();
                                } else {
                                    serial_number = 0;
                                }
                                if (t != null) {
                                    t.c = i2;
                                }
                                if (t != null) {
                                    t.d = i3;
                                }
                                hVar.W0 = 0;
                                hVar.H1.e(mCurrentPosition, num2.intValue());
                                hVar.h1 = true;
                                if (i4 == 0) {
                                    rea.j(ji1.o(R.string.player_definition_toast_suc));
                                }
                                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                                episodeEntity = hVar.F;
                                if (episodeEntity != null || (book_id = episodeEntity.getBook_id()) == null) {
                                    book_id = "";
                                }
                                episodeEntity2 = hVar.F;
                                if (episodeEntity2 != null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
                                    chapter_id = "";
                                }
                                episodeEntity3 = hVar.F;
                                if (episodeEntity3 != null) {
                                    serial_number = episodeEntity3.getSerial_number();
                                }
                                episodeEntity4 = hVar.F;
                                if (episodeEntity4 != null || (t_book_id = episodeEntity4.getT_book_id()) == null) {
                                    str2 = "";
                                } else {
                                    str2 = t_book_id;
                                }
                                if (t != null) {
                                    numValueOf = Integer.valueOf(t.g);
                                } else {
                                    numValueOf = null;
                                }
                                String strValueOf2 = String.valueOf(numValueOf);
                                if (t != null || t.k != 0) {
                                    if (t != null) {
                                        numValueOf2 = Integer.valueOf(t.k);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    strValueOf = String.valueOf(numValueOf2);
                                }
                                cVar.E0(serial_number, "switch_success", book_id, chapter_id, str2, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf2);
                            } else if (i4 == 1) {
                                rv.S("PlayView", "[Quality] manual mode change=" + num2);
                                r.j(num2.intValue(), num2.intValue());
                                tp4.b(r, null, num2, 1);
                                if (xxa.a.r().equals("1")) {
                                    com.newleaf.app.android.victor.util.g gVar2 = com.newleaf.app.android.victor.util.g.a;
                                    com.newleaf.app.android.victor.util.g.d0(num2.intValue());
                                }
                                if (t != null) {
                                    t.m = t.k;
                                    t.k = num2.intValue();
                                }
                                if (t != null) {
                                    t.c = i2;
                                }
                                if (t != null) {
                                    t.d = i3;
                                }
                                hVar.W0 = num2;
                                hVar.H1.e(mCurrentPosition, num2.intValue());
                                hVar.h1 = true;
                                if (i4 != 1) {
                                    rea.j(ji1.o(R.string.player_definition_toast_suc));
                                } else if (i4 == 4) {
                                    if (hVar.f1) {
                                        z = false;
                                        hVar.f1 = false;
                                        playerContainerView3.V0();
                                    } else {
                                        z = false;
                                    }
                                    hVar.h1 = z;
                                }
                                com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                                episodeEntity5 = hVar.F;
                                if (episodeEntity5 != null || (book_id2 = episodeEntity5.getBook_id()) == null) {
                                    str3 = "";
                                } else {
                                    str3 = book_id2;
                                }
                                episodeEntity6 = hVar.F;
                                if (episodeEntity6 != null || (chapter_id2 = episodeEntity6.getChapter_id()) == null) {
                                    str4 = "";
                                } else {
                                    str4 = chapter_id2;
                                }
                                episodeEntity7 = hVar.F;
                                if (episodeEntity7 != null) {
                                    serial_number2 = episodeEntity7.getSerial_number();
                                } else {
                                    serial_number2 = 0;
                                }
                                episodeEntity8 = hVar.F;
                                if (episodeEntity8 != null || (t_book_id2 = episodeEntity8.getT_book_id()) == null) {
                                    str5 = "";
                                } else {
                                    str5 = t_book_id2;
                                }
                                if (t != null) {
                                    numValueOf3 = Integer.valueOf(t.g);
                                } else {
                                    numValueOf3 = null;
                                }
                                String strValueOf3 = String.valueOf(numValueOf3);
                                if (t != null || t.k != 0) {
                                    if (t != null) {
                                        numValueOf4 = Integer.valueOf(t.k);
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    strValueOf = String.valueOf(numValueOf4);
                                }
                                cVar2.E0(serial_number2, "switch_success", str3, str4, str5, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf3);
                            } else if (i4 == 2) {
                                rv.S("PlayView", "[Quality] auto mode change=" + num2);
                                r.j(0, num2.intValue());
                                tp4.b(r, null, 0, 1);
                                if (xxa.a.r().equals("1")) {
                                    com.newleaf.app.android.victor.util.g gVar3 = com.newleaf.app.android.victor.util.g.a;
                                    com.newleaf.app.android.victor.util.g.d0(0);
                                }
                                if (t != null) {
                                    t.m = t.l;
                                    serial_number = 0;
                                    t.k = 0;
                                    t.l = num2.intValue();
                                } else {
                                    serial_number = 0;
                                }
                                if (t != null) {
                                    t.c = i2;
                                }
                                if (t != null) {
                                    t.d = i3;
                                }
                                hVar.W0 = 0;
                                hVar.H1.e(mCurrentPosition, num2.intValue());
                                hVar.h1 = true;
                                if (i4 == 0) {
                                    rea.j(ji1.o(R.string.player_definition_toast_suc));
                                }
                                com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                                episodeEntity = hVar.F;
                                if (episodeEntity != null) {
                                    book_id = "";
                                } else {
                                    book_id = "";
                                }
                                episodeEntity2 = hVar.F;
                                if (episodeEntity2 != null) {
                                    chapter_id = "";
                                } else {
                                    chapter_id = "";
                                }
                                episodeEntity3 = hVar.F;
                                if (episodeEntity3 != null) {
                                    serial_number = episodeEntity3.getSerial_number();
                                }
                                episodeEntity4 = hVar.F;
                                if (episodeEntity4 != null) {
                                    str2 = "";
                                } else {
                                    str2 = "";
                                }
                                if (t != null) {
                                    numValueOf = Integer.valueOf(t.g);
                                } else {
                                    numValueOf = null;
                                }
                                String strValueOf4 = String.valueOf(numValueOf);
                                if (t != null) {
                                    if (t != null) {
                                        numValueOf2 = Integer.valueOf(t.k);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    strValueOf = String.valueOf(numValueOf2);
                                } else {
                                    if (t != null) {
                                        numValueOf2 = Integer.valueOf(t.k);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    strValueOf = String.valueOf(numValueOf2);
                                }
                                cVar3.E0(serial_number, "switch_success", book_id, chapter_id, str2, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf4);
                            } else if (i4 == 3 || i4 == 4) {
                                rv.S("PlayView", "[Quality] manual mode change=" + num2);
                                r.j(num2.intValue(), num2.intValue());
                                tp4.b(r, null, num2, 1);
                                if (xxa.a.r().equals("1")) {
                                    com.newleaf.app.android.victor.util.g gVar4 = com.newleaf.app.android.victor.util.g.a;
                                    com.newleaf.app.android.victor.util.g.d0(num2.intValue());
                                }
                                if (t != null) {
                                    t.m = t.k;
                                    t.k = num2.intValue();
                                }
                                if (t != null) {
                                    t.c = i2;
                                }
                                if (t != null) {
                                    t.d = i3;
                                }
                                hVar.W0 = num2;
                                hVar.H1.e(mCurrentPosition, num2.intValue());
                                hVar.h1 = true;
                                if (i4 != 1) {
                                    rea.j(ji1.o(R.string.player_definition_toast_suc));
                                } else if (i4 == 4) {
                                    if (hVar.f1) {
                                        z = false;
                                        hVar.f1 = false;
                                        playerContainerView3.V0();
                                    } else {
                                        z = false;
                                    }
                                    hVar.h1 = z;
                                }
                                com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
                                episodeEntity5 = hVar.F;
                                if (episodeEntity5 != null) {
                                    str3 = "";
                                } else {
                                    str3 = "";
                                }
                                episodeEntity6 = hVar.F;
                                if (episodeEntity6 != null) {
                                    str4 = "";
                                } else {
                                    str4 = "";
                                }
                                episodeEntity7 = hVar.F;
                                if (episodeEntity7 != null) {
                                    serial_number2 = episodeEntity7.getSerial_number();
                                } else {
                                    serial_number2 = 0;
                                }
                                episodeEntity8 = hVar.F;
                                if (episodeEntity8 != null) {
                                    str5 = "";
                                } else {
                                    str5 = "";
                                }
                                if (t != null) {
                                    numValueOf3 = Integer.valueOf(t.g);
                                } else {
                                    numValueOf3 = null;
                                }
                                String strValueOf5 = String.valueOf(numValueOf3);
                                if (t != null) {
                                    if (t != null) {
                                        numValueOf4 = Integer.valueOf(t.k);
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    strValueOf = String.valueOf(numValueOf4);
                                } else {
                                    if (t != null) {
                                        numValueOf4 = Integer.valueOf(t.k);
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    strValueOf = String.valueOf(numValueOf4);
                                }
                                cVar4.E0(serial_number2, "switch_success", str3, str4, str5, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf5);
                            } else {
                                com.newleaf.app.android.victor.manager.l lVar = xxa.a;
                                if (lVar.c0() && (num = hVar.W0) != null && num.intValue() == 0) {
                                    r.j(0, num2.intValue());
                                    tp4.b(r, null, 0, 1);
                                    if (lVar.r().equals("1")) {
                                        com.newleaf.app.android.victor.util.g gVar5 = com.newleaf.app.android.victor.util.g.a;
                                        com.newleaf.app.android.victor.util.g.d0(0);
                                    }
                                    if (t != null) {
                                        t.m = t.l;
                                        t.k = 0;
                                        t.l = num2.intValue();
                                    }
                                    if (t != null) {
                                        t.c = i2;
                                    }
                                    if (t != null) {
                                        t.d = i3;
                                    }
                                    hVar.W0 = 0;
                                    hVar.X0 = num2;
                                    hVar.H1.e(mCurrentPosition, num2.intValue());
                                    hVar.h1 = false;
                                    com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
                                    EpisodeEntity episodeEntity10 = hVar.F;
                                    String str6 = (episodeEntity10 == null || (book_id3 = episodeEntity10.getBook_id()) == null) ? "" : book_id3;
                                    EpisodeEntity episodeEntity11 = hVar.F;
                                    String str7 = (episodeEntity11 == null || (chapter_id3 = episodeEntity11.getChapter_id()) == null) ? "" : chapter_id3;
                                    EpisodeEntity episodeEntity12 = hVar.F;
                                    int serial_number3 = episodeEntity12 != null ? episodeEntity12.getSerial_number() : 0;
                                    EpisodeEntity episodeEntity13 = hVar.F;
                                    String str8 = (episodeEntity13 == null || (t_book_id3 = episodeEntity13.getT_book_id()) == null) ? "" : t_book_id3;
                                    String strValueOf6 = String.valueOf(t != null ? Integer.valueOf(t.g) : null);
                                    if (t == null || t.k != 0) {
                                        strValueOf = String.valueOf(t != null ? Integer.valueOf(t.k) : null);
                                    }
                                    cVar5.E0(serial_number3, "switch_success", str6, str7, str8, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf6);
                                    rv.S("PlayView", "[Quality] ABR open change to " + num2);
                                }
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.a.I = -1;
        }
    }

    @Override // defpackage.cq4
    public final void p(Bitmap bitmap, String str) {
        bitmap.getClass();
        str.getClass();
        this.a.R.r(bitmap);
    }

    @Override // defpackage.cq4
    public final void s(int i2, String str) {
        com.newleaf.app.android.victor.player.statistics.c cVar;
        str.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        if (Intrinsics.b(episodeEntity != null ? episodeEntity.getEntityUUID() : null, str)) {
            playerContainerView2.getMViewModel().z = i2;
            if (i2 != 5 && (cVar = playerContainerView2.b) != null) {
                cVar.c();
            }
            if (i2 == 5) {
                playerContainerView2.getActionHandler().removeMessages(1021);
                rv.S("PlayCommon", "onPlayStateChange=playing sId=" + playerContainerView2.getMViewModel().u1);
                playerContainerView2.getActionHandler().removeMessages(1020);
            }
        }
    }

    @Override // defpackage.cq4
    public final void t(String str) {
        str.getClass();
        EpisodeEntity episodeEntity = this.a.getMViewModel().F;
        if (str.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
            PlayerContainerView2 playerContainerView2 = this.a;
            playerContainerView2.c = true;
            com.newleaf.app.android.victor.player.statistics.c cVar = playerContainerView2.b;
            if (cVar != null) {
                cVar.c();
            }
        }
        oq8 oq8Var = this.a.T;
        rv.S("PlayCommon", "onAVNotLoadingBegin,speed=" + (oq8Var != null ? Float.valueOf(oq8Var.b) : null));
        this.a.getMViewModel().v1.b(3);
        this.a.getMViewModel().v1.p(3);
        this.a.b1(true);
        this.a.getMViewModel().b1 = true;
        PlayerContainerView2 playerContainerView3 = this.a;
        com.newleaf.app.android.victor.player.dialog.a aVar = playerContainerView3.f2248i;
        if (aVar != null) {
            aVar.d(playerContainerView3.getMCurrentPosition(), this.a.k);
        }
    }

    @Override // defpackage.cq4
    public final void u(String str) {
        to4 to4Var;
        com.newleaf.app.android.victor.player.statistics.c cVar;
        str.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        if (playerContainerView2.r) {
            EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
            if (str.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
                playerContainerView2.s = str;
                return;
            }
            return;
        }
        EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
        if (str.equals(episodeEntity2 != null ? episodeEntity2.getEntityUUID() : null) && (cVar = playerContainerView2.b) != null) {
            cVar.c();
        }
        EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
        if (episodeEntity3 != null) {
            episodeEntity3.setComplete(true);
        }
        EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
        String chapter_id = episodeEntity4 != null ? episodeEntity4.getChapter_id() : null;
        CatalogBean catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(playerContainerView2.getMViewModel().t));
        if (Intrinsics.b(chapter_id, catalogBean != null ? catalogBean.getChapter_id() : null)) {
            rv.C("PlayCommon", "onCompletion currentPosition=" + playerContainerView2.getMCurrentPosition() + "," + playerContainerView2.getMViewModel().t.size());
            go4 go4Var = playerContainerView2.N;
            if (go4Var != null) {
                go4Var.c();
            }
            go4 go4Var2 = playerContainerView2.N;
            if (go4Var2 != null) {
                go4Var2.b();
            }
            playerContainerView2.G0(playerContainerView2.getMViewModel().F, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
            int mCurrentPosition = playerContainerView2.getMCurrentPosition();
            PipManager$Status pipManager$Status = PipManager$Status.COMPLETE;
            String strO = ji1.o(R.string.v_pip_play_end);
            strO.getClass();
            if (playerContainerView2.U(mCurrentPosition, pipManager$Status, strO)) {
                rv.C("PlayCommon", "onCompletion pip nextPosition=" + playerContainerView2.getMCurrentPosition());
                return;
            }
            playerContainerView2.setCompletionState(true);
            PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
            if (playletEntity == null || playletEntity.is_preview() != 1) {
                com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                if (com.newleaf.app.android.victor.manager.k.k.p(com.newleaf.app.android.victor.util.g.f0())) {
                    LiveEventBus.get(EventBusConfigKt.EVENT_HALL_SHOW_APP_RATE_DIALOG).post("book_end");
                }
            }
            playerContainerView2.getMViewModel().v0();
            playerContainerView2.a0(true);
            js1.q(playerContainerView2.getMCurrentPosition(), "onCompletion doFinishRecommend nextPosition=", "PlayCommon");
            return;
        }
        rv.C("PlayCommon", "onCompletion. currentPosition=" + playerContainerView2.getMCurrentPosition());
        if (playerContainerView2.getMBinding().w.getScrollState() != 0) {
            playerContainerView2.R.s("PlayerContainerView2.onCompletion.recyclerViewScrolling");
            js1.q(playerContainerView2.getMCurrentPosition(), "onCompletion playerControlView.pausePlay ", "PlayCommon");
            return;
        }
        go4 go4Var3 = playerContainerView2.N;
        if (go4Var3 != null) {
            go4Var3.c();
        }
        go4 go4Var4 = playerContainerView2.N;
        if (go4Var4 != null && (to4Var = go4Var4.k) != null && to4Var.k && to4Var.b.v == IMAPlayerAdapterWithPreload$PlayerState.PREPARED) {
            EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
            String chapter_id2 = episodeEntity5 != null ? episodeEntity5.getChapter_id() : null;
            CatalogBean catalogBean2 = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(playerContainerView2.getMViewModel().t));
            if (!Intrinsics.b(chapter_id2, catalogBean2 != null ? catalogBean2.getChapter_id() : null)) {
                rv.C("PlayCommon", "onCompletion playerControlView.imaManager " + playerContainerView2.getMCurrentPosition());
                return;
            }
        }
        go4 go4Var5 = playerContainerView2.N;
        if (go4Var5 != null) {
            go4Var5.b();
        }
        if (playerContainerView2.getMViewModel().k1 == 0) {
            playerContainerView2.getMBinding().w.smoothScrollToPosition(playerContainerView2.getMCurrentPosition() + 1);
            return;
        }
        rv.C("PlayCommon", "isInFastPlayMode complete");
        playerContainerView2.R.M(0L);
        playerContainerView2.U0(false);
        playerContainerView2.setMCurrentPosition(playerContainerView2.getMCurrentPosition() + 1);
        playerContainerView2.C0(playerContainerView2.getMCurrentPosition());
    }

    @Override // defpackage.cq4
    public final void x(String str, String str2) {
        k5b k5bVarA;
        String str3;
        String str4;
        k5b k5bVarA2;
        str.getClass();
        str2.getClass();
        PlayerContainerView2 playerContainerView2 = this.a;
        StringBuilder sbO = dv9.o("onSubtitleChanged.subtitleLang=", str, ",cur=", playerContainerView2.getMViewModel().Z0, ",");
        sbO.append(str2);
        rv.S("PlayCommon", sbO.toString());
        EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
        String str5 = null;
        if (!str2.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
            c0 c0VarFindViewHolderForAdapterPosition = playerContainerView2.getMBinding().w.findViewHolderForAdapterPosition(playerContainerView2.k);
            l5b l5bVar = c0VarFindViewHolderForAdapterPosition instanceof l5b ? (l5b) c0VarFindViewHolderForAdapterPosition : null;
            if (l5bVar == null || (k5bVarA2 = l5bVar.a()) == null) {
                return;
            }
            if (str.equals("off")) {
                k5bVarA2.Q(false);
            } else {
                k5bVarA2.Q(true);
            }
            EpisodeEntity episodeEntity2 = (EpisodeEntity) gf8.z(playerContainerView2.k, playerContainerView2.getMViewModel().P());
            if (episodeEntity2 != null) {
                episodeEntity2.setSubtitleLanguage(playerContainerView2.getMViewModel().Z0);
                return;
            }
            return;
        }
        playerContainerView2.getMViewModel().Z0 = str;
        EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
        if (episodeEntity3 != null) {
            episodeEntity3.setSubtitleLanguage(playerContainerView2.getMViewModel().Z0);
        }
        if (Intrinsics.b(playerContainerView2.getMViewModel().Z0, "off") || (str4 = playerContainerView2.getMViewModel().Z0) == null || str4.length() == 0) {
            playerContainerView2.R.setSubtitleViewStatus(false);
        } else {
            playerContainerView2.R.setSubtitleViewStatus(true);
        }
        if (playerContainerView2.k != playerContainerView2.getMCurrentPosition()) {
            c0 c0VarFindViewHolderForAdapterPosition2 = playerContainerView2.getMBinding().w.findViewHolderForAdapterPosition(playerContainerView2.k);
            l5b l5bVar2 = c0VarFindViewHolderForAdapterPosition2 instanceof l5b ? (l5b) c0VarFindViewHolderForAdapterPosition2 : null;
            if (l5bVar2 == null || (k5bVarA = l5bVar2.a()) == null) {
                return;
            }
            wi wiVar = k5bVarA.c;
            if (!Intrinsics.b(wiVar != null ? wiVar.H : null, Boolean.TRUE) || (str3 = playerContainerView2.getMViewModel().Z0) == null) {
                return;
            }
            wi wiVar2 = k5bVarA.c;
            if (wiVar2 != null) {
                boolean z = wiVar2.D;
                oq8 oq8Var = wiVar2.m;
                str5 = z ? oq8Var.q : oq8Var.f3833h;
            }
            if (str3.equals(str5)) {
                return;
            }
            rv.S("PlayCommon", "onSubtitleChanged subtitle switch nextPosition=" + playerContainerView2.k + ",lang=" + playerContainerView2.getMViewModel().Z0);
            k5bVarA.p(str3);
        }
    }

    @Override // defpackage.cq4
    public final void y(String str) {
        str.getClass();
        EpisodeEntity episodeEntity = this.a.getMViewModel().F;
        if (str.equals(episodeEntity != null ? episodeEntity.getEntityUUID() : null)) {
            this.a.c = false;
        }
        this.a.b1(false);
        this.a.getMViewModel().v1.c();
        this.a.getMViewModel().b1 = false;
        oq8 oq8Var = this.a.T;
        rv.S("PlayCommon", "onAVNotLoadingEnd,speed=" + (oq8Var != null ? Float.valueOf(oq8Var.b) : null));
    }
}
