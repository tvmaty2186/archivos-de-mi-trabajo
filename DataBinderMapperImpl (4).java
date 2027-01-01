package com.newleaf.app.android.victor;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.imageutils.TiffUtil;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.newleaf.app.android.victor.common.vote.VoteCountDownText;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverImageView;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardSlideItemView;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;
import com.newleaf.app.android.victor.player.view.LandControlView;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.widgetView.PreviewLayout;
import com.newleaf.app.android.victor.search.view.SearchHistoryFlowLayout;
import com.newleaf.app.android.victor.view.AnimatablePillProgressView;
import com.newleaf.app.android.victor.view.AutoPollRecyclerView;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;
import com.newleaf.app.android.victor.view.RecyclerViewAtViewPager2;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.ScrollTextView;
import com.newleaf.app.android.victor.view.UserAvatarView;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import com.newleaf.app.android.victor.view.VerticalScrollSearchView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import com.newleaf.app.android.victor.view.bannertextview.TextBannerView;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;
import com.opensource.svgaplayer.SVGAImageView;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.a04;
import defpackage.a14;
import defpackage.a47;
import defpackage.a57;
import defpackage.a65;
import defpackage.a75;
import defpackage.a8;
import defpackage.a85;
import defpackage.a8b;
import defpackage.a9;
import defpackage.a95;
import defpackage.aa5;
import defpackage.ab5;
import defpackage.ac5;
import defpackage.ad5;
import defpackage.ae5;
import defpackage.af5;
import defpackage.ag5;
import defpackage.aj2;
import defpackage.ak2;
import defpackage.al2;
import defpackage.an2;
import defpackage.av7;
import defpackage.az3;
import defpackage.b04;
import defpackage.b14;
import defpackage.b47;
import defpackage.b65;
import defpackage.b75;
import defpackage.b8;
import defpackage.b85;
import defpackage.b9;
import defpackage.b95;
import defpackage.b9b;
import defpackage.ba5;
import defpackage.bab;
import defpackage.bb5;
import defpackage.bc5;
import defpackage.bd5;
import defpackage.be5;
import defpackage.bf5;
import defpackage.bg5;
import defpackage.bj2;
import defpackage.bl2;
import defpackage.bn2;
import defpackage.by7;
import defpackage.bz3;
import defpackage.c04;
import defpackage.c06;
import defpackage.c14;
import defpackage.c65;
import defpackage.c75;
import defpackage.c85;
import defpackage.c8b;
import defpackage.c9;
import defpackage.c95;
import defpackage.ca5;
import defpackage.cb5;
import defpackage.cc5;
import defpackage.cd5;
import defpackage.ce5;
import defpackage.cf5;
import defpackage.cg5;
import defpackage.cj2;
import defpackage.ck2;
import defpackage.cl2;
import defpackage.cn2;
import defpackage.cv7;
import defpackage.cz3;
import defpackage.d04;
import defpackage.d06;
import defpackage.d14;
import defpackage.d25;
import defpackage.d65;
import defpackage.d75;
import defpackage.d8;
import defpackage.d85;
import defpackage.d9;
import defpackage.d95;
import defpackage.d9b;
import defpackage.da5;
import defpackage.db5;
import defpackage.dc5;
import defpackage.dd5;
import defpackage.ddb;
import defpackage.de5;
import defpackage.deb;
import defpackage.df5;
import defpackage.dg5;
import defpackage.dj2;
import defpackage.dk2;
import defpackage.dm2;
import defpackage.dn2;
import defpackage.dv7;
import defpackage.dz3;
import defpackage.dz7;
import defpackage.e04;
import defpackage.e14;
import defpackage.e65;
import defpackage.e6b;
import defpackage.e75;
import defpackage.e8;
import defpackage.e85;
import defpackage.e8b;
import defpackage.e9;
import defpackage.e95;
import defpackage.ea5;
import defpackage.eb5;
import defpackage.ec5;
import defpackage.edb;
import defpackage.ee5;
import defpackage.eeb;
import defpackage.ef5;
import defpackage.eg5;
import defpackage.ej2;
import defpackage.ek2;
import defpackage.em2;
import defpackage.en2;
import defpackage.ey7;
import defpackage.ez3;
import defpackage.f6;
import defpackage.f65;
import defpackage.f75;
import defpackage.f7b;
import defpackage.f8;
import defpackage.f85;
import defpackage.f8b;
import defpackage.f9;
import defpackage.fa5;
import defpackage.fb5;
import defpackage.fc5;
import defpackage.fd5;
import defpackage.fe5;
import defpackage.ff5;
import defpackage.fg5;
import defpackage.fj2;
import defpackage.fl2;
import defpackage.fm2;
import defpackage.fn2;
import defpackage.ft1;
import defpackage.g04;
import defpackage.g14;
import defpackage.g6;
import defpackage.g65;
import defpackage.g75;
import defpackage.g85;
import defpackage.g8b;
import defpackage.g9;
import defpackage.ga5;
import defpackage.gb5;
import defpackage.gc5;
import defpackage.gd5;
import defpackage.gdb;
import defpackage.ge5;
import defpackage.geb;
import defpackage.gf5;
import defpackage.gg5;
import defpackage.gl2;
import defpackage.gm2;
import defpackage.gn2;
import defpackage.gx7;
import defpackage.h04;
import defpackage.h6;
import defpackage.h65;
import defpackage.h75;
import defpackage.h85;
import defpackage.h9;
import defpackage.h95;
import defpackage.ha5;
import defpackage.hab;
import defpackage.hb5;
import defpackage.hbb;
import defpackage.hc5;
import defpackage.hd5;
import defpackage.he5;
import defpackage.hf5;
import defpackage.hg5;
import defpackage.hi6;
import defpackage.hm2;
import defpackage.hn2;
import defpackage.ht1;
import defpackage.i14;
import defpackage.i6;
import defpackage.i65;
import defpackage.i75;
import defpackage.i85;
import defpackage.i9;
import defpackage.i95;
import defpackage.ia;
import defpackage.ia5;
import defpackage.ib5;
import defpackage.ibb;
import defpackage.ic5;
import defpackage.id5;
import defpackage.ie5;
import defpackage.iea;
import defpackage.ieb;
import defpackage.ig5;
import defpackage.ii6;
import defpackage.ik2;
import defpackage.im2;
import defpackage.in2;
import defpackage.ix7;
import defpackage.iz3;
import defpackage.j14;
import defpackage.j6;
import defpackage.j65;
import defpackage.j6b;
import defpackage.j7;
import defpackage.j72;
import defpackage.j85;
import defpackage.j8b;
import defpackage.j95;
import defpackage.ja;
import defpackage.ja5;
import defpackage.jb5;
import defpackage.jbb;
import defpackage.jc5;
import defpackage.jd5;
import defpackage.je5;
import defpackage.jf5;
import defpackage.jg5;
import defpackage.jj2;
import defpackage.jk2;
import defpackage.jm2;
import defpackage.jn2;
import defpackage.jp5;
import defpackage.jz3;
import defpackage.k14;
import defpackage.k24;
import defpackage.k6;
import defpackage.k65;
import defpackage.k7;
import defpackage.k75;
import defpackage.k8;
import defpackage.k85;
import defpackage.k8b;
import defpackage.k9;
import defpackage.k95;
import defpackage.ka;
import defpackage.ka5;
import defpackage.kb5;
import defpackage.kbb;
import defpackage.kc5;
import defpackage.kd5;
import defpackage.ke5;
import defpackage.kg5;
import defpackage.kj2;
import defpackage.kk2;
import defpackage.km2;
import defpackage.kp5;
import defpackage.kz3;
import defpackage.l24;
import defpackage.l6;
import defpackage.l65;
import defpackage.l6b;
import defpackage.l7;
import defpackage.l75;
import defpackage.l8;
import defpackage.l85;
import defpackage.l9;
import defpackage.l95;
import defpackage.l9b;
import defpackage.la;
import defpackage.la5;
import defpackage.lb5;
import defpackage.lc5;
import defpackage.ld5;
import defpackage.lf5;
import defpackage.lg5;
import defpackage.lj2;
import defpackage.lk2;
import defpackage.ll2;
import defpackage.lm2;
import defpackage.lz3;
import defpackage.m14;
import defpackage.m24;
import defpackage.m6;
import defpackage.m65;
import defpackage.m7;
import defpackage.m75;
import defpackage.m8;
import defpackage.m85;
import defpackage.m9;
import defpackage.m95;
import defpackage.ma;
import defpackage.ma5;
import defpackage.mb5;
import defpackage.mbb;
import defpackage.mc5;
import defpackage.md5;
import defpackage.mdb;
import defpackage.me5;
import defpackage.meb;
import defpackage.mg5;
import defpackage.mj2;
import defpackage.mk2;
import defpackage.ml2;
import defpackage.mm2;
import defpackage.my5;
import defpackage.mz3;
import defpackage.n14;
import defpackage.n24;
import defpackage.n6;
import defpackage.n65;
import defpackage.n8;
import defpackage.n85;
import defpackage.n9;
import defpackage.n95;
import defpackage.n9b;
import defpackage.na;
import defpackage.na5;
import defpackage.nb5;
import defpackage.nc5;
import defpackage.ndb;
import defpackage.ne5;
import defpackage.nf5;
import defpackage.nfb;
import defpackage.nj2;
import defpackage.nl2;
import defpackage.nm2;
import defpackage.ny7;
import defpackage.nz3;
import defpackage.o02;
import defpackage.o6;
import defpackage.o65;
import defpackage.o7;
import defpackage.o75;
import defpackage.o8;
import defpackage.o85;
import defpackage.o9;
import defpackage.oa;
import defpackage.oa5;
import defpackage.ob5;
import defpackage.obb;
import defpackage.oc5;
import defpackage.od5;
import defpackage.oe5;
import defpackage.of5;
import defpackage.ofb;
import defpackage.og5;
import defpackage.ol2;
import defpackage.oo5;
import defpackage.op5;
import defpackage.oy7;
import defpackage.oz3;
import defpackage.p24;
import defpackage.p6;
import defpackage.p61;
import defpackage.p65;
import defpackage.p7;
import defpackage.p75;
import defpackage.p7b;
import defpackage.p8;
import defpackage.p85;
import defpackage.p9;
import defpackage.p95;
import defpackage.pa;
import defpackage.pa5;
import defpackage.pb5;
import defpackage.pc5;
import defpackage.pd5;
import defpackage.pdb;
import defpackage.pe5;
import defpackage.pg5;
import defpackage.pj2;
import defpackage.pl2;
import defpackage.pm2;
import defpackage.po5;
import defpackage.pw4;
import defpackage.pz3;
import defpackage.q24;
import defpackage.q65;
import defpackage.q7;
import defpackage.q75;
import defpackage.q7b;
import defpackage.q8;
import defpackage.q85;
import defpackage.q95;
import defpackage.qa;
import defpackage.qa5;
import defpackage.qb5;
import defpackage.qbb;
import defpackage.qc5;
import defpackage.qd5;
import defpackage.qf5;
import defpackage.qfb;
import defpackage.qg5;
import defpackage.qj2;
import defpackage.ql2;
import defpackage.qm2;
import defpackage.qo5;
import defpackage.qw4;
import defpackage.qy7;
import defpackage.qz3;
import defpackage.r24;
import defpackage.r25;
import defpackage.r6;
import defpackage.r65;
import defpackage.r7;
import defpackage.r75;
import defpackage.r7b;
import defpackage.r8;
import defpackage.r85;
import defpackage.r9;
import defpackage.r95;
import defpackage.ra;
import defpackage.ra5;
import defpackage.rb5;
import defpackage.rc5;
import defpackage.rd5;
import defpackage.rdb;
import defpackage.rf5;
import defpackage.rg5;
import defpackage.rj2;
import defpackage.rl2;
import defpackage.ro5;
import defpackage.rv3;
import defpackage.rw4;
import defpackage.rz3;
import defpackage.s24;
import defpackage.s38;
import defpackage.s6;
import defpackage.s65;
import defpackage.s7;
import defpackage.s75;
import defpackage.s8;
import defpackage.s85;
import defpackage.s95;
import defpackage.sa;
import defpackage.sa5;
import defpackage.sb5;
import defpackage.sbb;
import defpackage.sc5;
import defpackage.sd5;
import defpackage.sf5;
import defpackage.sfb;
import defpackage.si2;
import defpackage.sj2;
import defpackage.sl2;
import defpackage.sm2;
import defpackage.so5;
import defpackage.sv3;
import defpackage.sy7;
import defpackage.sz3;
import defpackage.t24;
import defpackage.t38;
import defpackage.t6;
import defpackage.t65;
import defpackage.t7;
import defpackage.t75;
import defpackage.t7b;
import defpackage.t8;
import defpackage.t85;
import defpackage.t95;
import defpackage.ta;
import defpackage.ta5;
import defpackage.tb5;
import defpackage.tbb;
import defpackage.tc5;
import defpackage.td5;
import defpackage.tdb;
import defpackage.tf5;
import defpackage.tg5;
import defpackage.tj2;
import defpackage.tl2;
import defpackage.tm2;
import defpackage.tw4;
import defpackage.tz3;
import defpackage.u02;
import defpackage.u04;
import defpackage.u6;
import defpackage.u65;
import defpackage.u7;
import defpackage.u75;
import defpackage.u8;
import defpackage.u85;
import defpackage.u9;
import defpackage.u95;
import defpackage.u9b;
import defpackage.ua;
import defpackage.ua5;
import defpackage.ub5;
import defpackage.ubb;
import defpackage.ud5;
import defpackage.uf5;
import defpackage.ufb;
import defpackage.ui2;
import defpackage.uk2;
import defpackage.ul2;
import defpackage.um2;
import defpackage.uz3;
import defpackage.v04;
import defpackage.v14;
import defpackage.v5b;
import defpackage.v6;
import defpackage.v65;
import defpackage.v7;
import defpackage.v75;
import defpackage.v8;
import defpackage.v85;
import defpackage.v9;
import defpackage.v95;
import defpackage.v9b;
import defpackage.va;
import defpackage.va5;
import defpackage.vc5;
import defpackage.vcb;
import defpackage.veb;
import defpackage.vf5;
import defpackage.vi2;
import defpackage.vj2;
import defpackage.vk2;
import defpackage.vm2;
import defpackage.vw4;
import defpackage.vz3;
import defpackage.w04;
import defpackage.w6;
import defpackage.w7;
import defpackage.w75;
import defpackage.w7b;
import defpackage.w8;
import defpackage.w85;
import defpackage.w8b;
import defpackage.w9;
import defpackage.w95;
import defpackage.w9b;
import defpackage.wa;
import defpackage.wa5;
import defpackage.wbb;
import defpackage.wd5;
import defpackage.wdb;
import defpackage.wf5;
import defpackage.wi2;
import defpackage.wj2;
import defpackage.wk2;
import defpackage.wl2;
import defpackage.wm2;
import defpackage.wu7;
import defpackage.ww4;
import defpackage.wx7;
import defpackage.wz3;
import defpackage.x04;
import defpackage.x55;
import defpackage.x5b;
import defpackage.x65;
import defpackage.x7;
import defpackage.x75;
import defpackage.x8;
import defpackage.x8b;
import defpackage.x95;
import defpackage.x9b;
import defpackage.xa5;
import defpackage.xb5;
import defpackage.xbb;
import defpackage.xc5;
import defpackage.xcb;
import defpackage.xe5;
import defpackage.xeb;
import defpackage.xf5;
import defpackage.xi2;
import defpackage.xj2;
import defpackage.xk2;
import defpackage.xl2;
import defpackage.xm2;
import defpackage.xw4;
import defpackage.xx7;
import defpackage.xy3;
import defpackage.xy7;
import defpackage.xz3;
import defpackage.y02;
import defpackage.y04;
import defpackage.y0a;
import defpackage.y15;
import defpackage.y55;
import defpackage.y65;
import defpackage.y75;
import defpackage.y7b;
import defpackage.y8;
import defpackage.y85;
import defpackage.y95;
import defpackage.y9b;
import defpackage.ya5;
import defpackage.yb5;
import defpackage.yc5;
import defpackage.ycb;
import defpackage.yd5;
import defpackage.ye5;
import defpackage.yeb;
import defpackage.yf5;
import defpackage.yi2;
import defpackage.yj2;
import defpackage.yk2;
import defpackage.ym2;
import defpackage.yy3;
import defpackage.yy7;
import defpackage.yz3;
import defpackage.z04;
import defpackage.z47;
import defpackage.z55;
import defpackage.z5b;
import defpackage.z65;
import defpackage.z7;
import defpackage.z75;
import defpackage.z8;
import defpackage.z85;
import defpackage.z8b;
import defpackage.z95;
import defpackage.z9b;
import defpackage.za5;
import defpackage.zb5;
import defpackage.zc5;
import defpackage.zd5;
import defpackage.ze5;
import defpackage.zf5;
import defpackage.zg0;
import defpackage.zi2;
import defpackage.zj2;
import defpackage.zk2;
import defpackage.zu7;
import defpackage.zz3;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.List;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class DataBinderMapperImpl extends o02 {
    public static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE);
        a = sparseIntArray;
        o();
        sparseIntArray.put(R.layout.item_vip_points_history_layout, 501);
        sparseIntArray.put(R.layout.item_vip_recommend_book_layout, 502);
        sparseIntArray.put(R.layout.item_vip_subscribe_layout_v4, 503);
        sparseIntArray.put(R.layout.item_vip_subscribe_more_button_layout, 504);
        sparseIntArray.put(R.layout.item_vip_subscribe_play_layout_new, 505);
        sparseIntArray.put(R.layout.item_vip_subscribe_play_layout_v2_large, 506);
        sparseIntArray.put(R.layout.item_vip_subscribe_play_layout_v3, 507);
        sparseIntArray.put(R.layout.item_vote_all_ranking_layout, 508);
        sparseIntArray.put(R.layout.item_vote_content_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_EXPIRED_VALUE);
        sparseIntArray.put(R.layout.item_vote_head_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
        sparseIntArray.put(R.layout.item_vote_history_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE);
        sparseIntArray.put(R.layout.item_vote_previous_wins_layout, 512);
        sparseIntArray.put(R.layout.item_vote_recommend_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE);
        sparseIntArray.put(R.layout.layout_early_access_tips, EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE);
        sparseIntArray.put(R.layout.layout_exit_play_retain, EventTypeExtended.EVENT_TYPE_EXTENDED_BROKEN_CREATIVE_DETECTOR_VALUE);
        sparseIntArray.put(R.layout.layout_exit_recommend_book, 516);
        sparseIntArray.put(R.layout.layout_exit_recommend_v3, 517);
        sparseIntArray.put(R.layout.layout_exit_retain_coupon, 518);
        sparseIntArray.put(R.layout.layout_land_control_view, 519);
        sparseIntArray.put(R.layout.layout_player_catalog_book_info, 520);
        sparseIntArray.put(R.layout.layout_profile_content_v2, 521);
        sparseIntArray.put(R.layout.layout_toast_recharge_success, 522);
        sparseIntArray.put(R.layout.login_style_a_layout, 523);
        sparseIntArray.put(R.layout.login_style_b_layout, 524);
        sparseIntArray.put(R.layout.merge_layout_player_control_foryou_group2, 525);
        sparseIntArray.put(R.layout.merge_layout_player_control_foryou_playlist, 526);
        sparseIntArray.put(R.layout.new_player_ad_sub_unlock_dialog, 527);
        sparseIntArray.put(R.layout.new_subscribe_unlock_dialog, 528);
        sparseIntArray.put(R.layout.player_activity_layout, 529);
        sparseIntArray.put(R.layout.player_catalog_layout2, 530);
        sparseIntArray.put(R.layout.player_charge_new_layout, 531);
        sparseIntArray.put(R.layout.player_control_view_land, 532);
        sparseIntArray.put(R.layout.player_control_view_layout2, 533);
        sparseIntArray.put(R.layout.player_hd_experience_popup_layout, 534);
        sparseIntArray.put(R.layout.player_hd_experience_su_layout, 535);
        sparseIntArray.put(R.layout.player_ima_layout, 536);
        sparseIntArray.put(R.layout.player_m_view_layout, 537);
        sparseIntArray.put(R.layout.player_native_ad_item_layout, 538);
        sparseIntArray.put(R.layout.player_new_unlock_ad_layout, 539);
        sparseIntArray.put(R.layout.player_preview_float_layout, 540);
        sparseIntArray.put(R.layout.player_recommend_float_layout, 541);
        sparseIntArray.put(R.layout.player_recommend_view, 542);
        sparseIntArray.put(R.layout.player_remind_float_layout, 543);
        sparseIntArray.put(R.layout.player_video_item2, 544);
        sparseIntArray.put(R.layout.popup_discover_pull_down_filter_layout, 545);
        sparseIntArray.put(R.layout.popup_discover_pull_down_sort_layout, 546);
        sparseIntArray.put(R.layout.subscribe_web_custom_layout, 547);
        sparseIntArray.put(R.layout.toast_coin_bag_rewards_receive_success, 548);
        sparseIntArray.put(R.layout.view_ai_level_tag_layout, 549);
        sparseIntArray.put(R.layout.view_app_task_image_desc_detail_layout, 550);
        sparseIntArray.put(R.layout.view_bind_phone_success, 551);
        sparseIntArray.put(R.layout.view_book_cover, 552);
        sparseIntArray.put(R.layout.view_catalog_layout, 553);
        sparseIntArray.put(R.layout.view_category_filter_sticky_v2, 554);
        sparseIntArray.put(R.layout.view_complete_play_reward, 555);
        sparseIntArray.put(R.layout.view_continue_to_watch_top_hint, 556);
        sparseIntArray.put(R.layout.view_continue_watch_layout, 557);
        sparseIntArray.put(R.layout.view_create_watchlist_layout, 558);
        sparseIntArray.put(R.layout.view_cur_vote_count, 559);
        sparseIntArray.put(R.layout.view_delete_history, 560);
        sparseIntArray.put(R.layout.view_delete_library, 561);
        sparseIntArray.put(R.layout.view_discover_category_filter_sticky_v2, TTAdConstant.STYLE_SIZE_RADIO_9_16);
        sparseIntArray.put(R.layout.view_discover_category_filter_v2, 563);
        sparseIntArray.put(R.layout.view_discover_filter_layout, 564);
        sparseIntArray.put(R.layout.view_discover_second_layout, 565);
        sparseIntArray.put(R.layout.view_earn_reward_bubble_animator_layout, 566);
        sparseIntArray.put(R.layout.view_earn_reward_guide_float_layout, 567);
        sparseIntArray.put(R.layout.view_for_you_guide, 568);
        sparseIntArray.put(R.layout.view_for_you_two_player_layout, 569);
        sparseIntArray.put(R.layout.view_foryou_continue_watch_card_layout, 570);
        sparseIntArray.put(R.layout.view_grid_series_combine_cover, 571);
        sparseIntArray.put(R.layout.view_grid_series_combine_cover_v2, 572);
        sparseIntArray.put(R.layout.view_have_vip_head_layout, 573);
        sparseIntArray.put(R.layout.view_hd_over_layout, 574);
        sparseIntArray.put(R.layout.view_history_guide_layout, 575);
        sparseIntArray.put(R.layout.view_interact_player_options_panel, 576);
        sparseIntArray.put(R.layout.view_item_hall_base_group_v2_layout, 577);
        sparseIntArray.put(R.layout.view_item_hall_plant_grass_series_list_layout, 578);
        sparseIntArray.put(R.layout.view_item_hall_today_update_group_layout, 579);
        sparseIntArray.put(R.layout.view_item_hall_today_update_group_v2_layout, 580);
        sparseIntArray.put(R.layout.view_item_hall_watch_history_group_layout, 581);
        sparseIntArray.put(R.layout.view_ko_level_tag_layout, 582);
        sparseIntArray.put(R.layout.view_lottery_floating, 583);
        sparseIntArray.put(R.layout.view_my_list_books_edit, 584);
        sparseIntArray.put(R.layout.view_my_list_layout, 585);
        sparseIntArray.put(R.layout.view_my_vip_subscribe_vip_holder_layout, 586);
        sparseIntArray.put(R.layout.view_native_ad_item_layout, 587);
        sparseIntArray.put(R.layout.view_new_delete_book_layout, 588);
        sparseIntArray.put(R.layout.view_new_delete_history, 589);
        sparseIntArray.put(R.layout.view_new_edit_bottom_action_layout, 590);
        sparseIntArray.put(R.layout.view_new_my_list_delete_layout, 591);
        sparseIntArray.put(R.layout.view_new_my_list_layout, 592);
        sparseIntArray.put(R.layout.view_new_my_list_watchlist_edit_layout, 593);
        sparseIntArray.put(R.layout.view_new_payment_method_layout, 594);
        sparseIntArray.put(R.layout.view_new_player_panel, 595);
        sparseIntArray.put(R.layout.view_plant_grass_series_combine_layout, 596);
        sparseIntArray.put(R.layout.view_play_watch_task_float_test3_layout, 597);
        sparseIntArray.put(R.layout.view_player_speed_layout, 598);
        sparseIntArray.put(R.layout.view_preference_saved_tip, CommonGatewayClient.CODE_599);
        sparseIntArray.put(R.layout.view_profile_v2_wallet_asset, 600);
        sparseIntArray.put(R.layout.view_promotion_layout, 601);
        sparseIntArray.put(R.layout.view_resume_subscription_module, EventTypeExtended.EVENT_TYPE_EXTENDED_MIDPOINT_VALUE);
        sparseIntArray.put(R.layout.view_reward_float_web_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE);
        sparseIntArray.put(R.layout.view_serial_before_complete, EventTypeExtended.EVENT_TYPE_EXTENDED_COMPLETE_VALUE);
        sparseIntArray.put(R.layout.view_series_combine_cover, EventTypeExtended.EVENT_TYPE_EXTENDED_MUTE_VALUE);
        sparseIntArray.put(R.layout.view_series_combine_cover_v2, EventTypeExtended.EVENT_TYPE_EXTENDED_UNMUTE_VALUE);
        sparseIntArray.put(R.layout.view_splash_skip, EventTypeExtended.EVENT_TYPE_EXTENDED_SKIP_VALUE);
        sparseIntArray.put(R.layout.view_stub_layout_seek_thumbnail, EventTypeExtended.EVENT_TYPE_EXTENDED_PAUSE_VALUE);
        sparseIntArray.put(R.layout.view_stub_mark_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_REWIND_VALUE);
        sparseIntArray.put(R.layout.view_subscribe_limit_time_discount_float_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE);
        sparseIntArray.put(R.layout.view_test_player, EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE);
        sparseIntArray.put(R.layout.view_ugc_selected_panel, EventTypeExtended.EVENT_TYPE_EXTENDED_EXPAND_VALUE);
        sparseIntArray.put(R.layout.view_unlock_panel_balance_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_COLLAPSE_VALUE);
        sparseIntArray.put(R.layout.view_user_avatar_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE);
        sparseIntArray.put(R.layout.view_vip_container_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE);
        sparseIntArray.put(R.layout.view_vip_discount_des_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_CREATIVE_VIEW_VALUE);
        sparseIntArray.put(R.layout.view_vip_reward_bubble_layout, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE);
        sparseIntArray.put(R.layout.view_vote_entrance, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE);
        sparseIntArray.put(R.layout.view_watch_task_retract_guide, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE);
    }

    public static w7b e(View view, int i2, Object obj) {
        int i3 = 0;
        Object obj2 = null;
        switch (i2) {
            case 1:
                if ("layout/activity_about_us_0".equals(obj)) {
                    return new f6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_about_us is invalid. Received: "));
                return null;
            case 2:
                if ("layout/activity_activate_vip_0".equals(obj)) {
                    return new g6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_activate_vip is invalid. Received: "));
                return null;
            case 3:
                if ("layout/activity_actor_detail_0".equals(obj)) {
                    return new h6(0, view);
                }
                zg0.p(y02.m(obj, "The tag for activity_actor_detail is invalid. Received: "));
                return null;
            case 4:
                if ("layout/activity_ad_backup_play_0".equals(obj)) {
                    return new i6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_ad_backup_play is invalid. Received: "));
                return null;
            case 5:
                if ("layout/activity_affirm_delete_account_layout_0".equals(obj)) {
                    return new j6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_affirm_delete_account_layout is invalid. Received: "));
                return null;
            case 6:
                if ("layout/activity_ais_change_phone_number_layout_0".equals(obj)) {
                    return new k6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_ais_change_phone_number_layout is invalid. Received: "));
                return null;
            case 7:
                if ("layout/activity_ais_double_vip_layout_0".equals(obj)) {
                    return new l6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_ais_double_vip_layout is invalid. Received: "));
                return null;
            case 8:
                if ("layout/activity_app_channel_layout_0".equals(obj)) {
                    return new m6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_app_channel_layout is invalid. Received: "));
                return null;
            case 9:
                if ("layout/activity_auto_unlock_list_0".equals(obj)) {
                    return new n6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_auto_unlock_list is invalid. Received: "));
                return null;
            case 10:
                if ("layout/activity_bill_record_layout_0".equals(obj)) {
                    return new o6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_bill_record_layout is invalid. Received: "));
                return null;
            case 11:
                if ("layout/activity_bind_email_0".equals(obj)) {
                    return new p6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_bind_email is invalid. Received: "));
                return null;
            case 12:
                if (!"layout/activity_bind_email_code_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for activity_bind_email_code is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 10, r6.B, r6.C);
                r6 r6Var = new r6(null, view, (View) objArrM[2], (ConstraintLayout) objArrM[0], (VerifyCodeView) objArrM[6], (ImageView) objArrM[3], (tw4) objArrM[1], (TextView) objArrM[8], (TextView) objArrM[7], (TextView) objArrM[9], (TextView) objArrM[5], (TextView) objArrM[4]);
                r6Var.A = -1L;
                r6Var.r.setTag(null);
                tw4 tw4Var = r6Var.u;
                if (tw4Var != null) {
                    tw4Var.f4466i = r6Var;
                }
                view.setTag(R.id.dataBinding, r6Var);
                r6Var.k();
                return r6Var;
            case 13:
                if ("layout/activity_bind_email_success_0".equals(obj)) {
                    return new s6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_bind_email_success is invalid. Received: "));
                return null;
            case 14:
                if ("layout/activity_bind_email_v2_0".equals(obj)) {
                    return new t6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_bind_email_v2 is invalid. Received: "));
                return null;
            case 15:
                if ("layout/activity_bind_phone_0".equals(obj)) {
                    return new u6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_bind_phone is invalid. Received: "));
                return null;
            case 16:
                if ("layout/activity_bonus_validity_record_0".equals(obj)) {
                    return new v6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_bonus_validity_record is invalid. Received: "));
                return null;
            case 17:
                if ("layout/activity_category_filter_0".equals(obj)) {
                    return new w6(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_category_filter is invalid. Received: "));
                return null;
            case 18:
                if ("layout/activity_delete_account_layout_0".equals(obj)) {
                    return new j7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_delete_account_layout is invalid. Received: "));
                return null;
            case 19:
                if (!"layout/activity_delete_account_v2_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for activity_delete_account_v2 is invalid. Received: "));
                    return null;
                }
                FragmentContainerView fragmentContainerView = (FragmentContainerView) w7b.m(view, 1, null, null)[0];
                k7 k7Var = new k7(obj2, view, i3, i3);
                k7Var.r = -1L;
                fragmentContainerView.setTag(null);
                view.setTag(R.id.dataBinding, k7Var);
                k7Var.k();
                return k7Var;
            case 20:
                if ("layout/activity_download_layout_0".equals(obj)) {
                    return new l7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_download_layout is invalid. Received: "));
                return null;
            case 21:
                if ("layout/activity_earn_rewards_0".equals(obj)) {
                    return new h6(1, view);
                }
                zg0.p(y02.m(obj, "The tag for activity_earn_rewards is invalid. Received: "));
                return null;
            case 22:
                if ("layout/activity_email_binding_account_0".equals(obj)) {
                    return new m7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_binding_account is invalid. Received: "));
                return null;
            case 23:
                if (!"layout/activity_email_code_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for activity_email_code_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 10, o7.B, o7.C);
                o7 o7Var = new o7(null, view, (View) objArrM2[2], (ConstraintLayout) objArrM2[0], (VerifyCodeView) objArrM2[6], (ImageView) objArrM2[3], (tw4) objArrM2[1], (TextView) objArrM2[8], (TextView) objArrM2[7], (TextView) objArrM2[9], (TextView) objArrM2[5], (TextView) objArrM2[4]);
                o7Var.A = -1L;
                o7Var.r.setTag(null);
                tw4 tw4Var2 = o7Var.u;
                if (tw4Var2 != null) {
                    tw4Var2.f4466i = o7Var;
                }
                view.setTag(R.id.dataBinding, o7Var);
                o7Var.k();
                return o7Var;
            case 24:
                if ("layout/activity_email_code_verify_0".equals(obj)) {
                    return new p7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_code_verify is invalid. Received: "));
                return null;
            case 25:
                if ("layout/activity_email_login_0".equals(obj)) {
                    return new q7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_login is invalid. Received: "));
                return null;
            case 26:
                if ("layout/activity_email_login_v2_0".equals(obj)) {
                    return new r7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_login_v2 is invalid. Received: "));
                return null;
            case 27:
                if ("layout/activity_email_operate_success_0".equals(obj)) {
                    return new s7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_operate_success is invalid. Received: "));
                return null;
            case 28:
                if ("layout/activity_email_password_setting_0".equals(obj)) {
                    return new t7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_password_setting is invalid. Received: "));
                return null;
            case 29:
                if ("layout/activity_email_sign_up_0".equals(obj)) {
                    return new u7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_sign_up is invalid. Received: "));
                return null;
            case 30:
                if ("layout/activity_email_success_layout_0".equals(obj)) {
                    return new v7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_email_success_layout is invalid. Received: "));
                return null;
            case 31:
                if ("layout/activity_enter_email_layout_0".equals(obj)) {
                    return new w7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_enter_email_layout is invalid. Received: "));
                return null;
            case 32:
                if (!"layout/activity_episode_vote_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for activity_episode_vote_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM3 = w7b.m(view, 2, null, x7.r);
                x7 x7Var = new x7(view, 0, null);
                x7Var.q = -1L;
                ((ConstraintLayout) objArrM3[0]).setTag(null);
                view.setTag(R.id.dataBinding, x7Var);
                x7Var.k();
                return x7Var;
            case 33:
                if ("layout/activity_filter_ranking_book_0".equals(obj)) {
                    return new z7(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_filter_ranking_book is invalid. Received: "));
                return null;
            case 34:
                if ("layout/activity_filter_tag_book_0".equals(obj)) {
                    return new a8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_filter_tag_book is invalid. Received: "));
                return null;
            case 35:
                if ("layout/activity_forget_email_password_0".equals(obj)) {
                    return new b8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_forget_email_password is invalid. Received: "));
                return null;
            case 36:
                if ("layout/activity_interactive_list_layout_0".equals(obj)) {
                    return new d8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_interactive_list_layout is invalid. Received: "));
                return null;
            case 37:
                if ("layout/activity_landing_page_layout_0".equals(obj)) {
                    return new e8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_landing_page_layout is invalid. Received: "));
                return null;
            case 38:
                if ("layout/activity_language_0".equals(obj)) {
                    return new f8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_language is invalid. Received: "));
                return null;
            case 39:
                if ("layout/activity_main_0".equals(obj)) {
                    return new k8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_main is invalid. Received: "));
                return null;
            case 40:
                if ("layout/activity_maple_ad_0".equals(obj)) {
                    return new l8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_maple_ad is invalid. Received: "));
                return null;
            case 41:
                if ("layout/activity_message_center_layout_0".equals(obj)) {
                    return new m8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_message_center_layout is invalid. Received: "));
                return null;
            case 42:
                if ("layout/activity_my_followed_actor_0".equals(obj)) {
                    return new n8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_my_followed_actor is invalid. Received: "));
                return null;
            case 43:
                if ("layout/activity_my_props_manage_layout_0".equals(obj)) {
                    return new o8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_my_props_manage_layout is invalid. Received: "));
                return null;
            case 44:
                if ("layout/activity_mylist_layout_0".equals(obj)) {
                    return new h6(2, view);
                }
                zg0.p(y02.m(obj, "The tag for activity_mylist_layout is invalid. Received: "));
                return null;
            case 45:
                if ("layout/activity_mylist_view_all_layout_0".equals(obj)) {
                    return new p8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_mylist_view_all_layout is invalid. Received: "));
                return null;
            case 46:
                if ("layout/activity_new_history_view_all_layout_0".equals(obj)) {
                    return new q8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_new_history_view_all_layout is invalid. Received: "));
                return null;
            case 47:
                if ("layout/activity_notification_image_progress_bar_a_0".equals(obj)) {
                    return new r8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_image_progress_bar_a is invalid. Received: "));
                return null;
            case 48:
                if ("layout/activity_notification_left_string_right_image_a_0".equals(obj)) {
                    return new s8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_left_string_right_image_a is invalid. Received: "));
                return null;
            case 49:
                if ("layout/activity_notification_left_string_right_image_b_0".equals(obj)) {
                    return new t8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_left_string_right_image_b is invalid. Received: "));
                return null;
            case 50:
                if ("layout/activity_notification_left_string_right_image_c_0".equals(obj)) {
                    return new u8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_left_string_right_image_c is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b f(View view, int i2, Object obj) {
        switch (i2) {
            case 51:
                if ("layout/activity_notification_sign_in_a_0".equals(obj)) {
                    return new v8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_sign_in_a is invalid. Received: "));
                return null;
            case 52:
                if ("layout/activity_notification_sign_in_b_0".equals(obj)) {
                    return new w8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_sign_in_b is invalid. Received: "));
                return null;
            case 53:
                if ("layout/activity_notification_sign_in_c_0".equals(obj)) {
                    return new x8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_sign_in_c is invalid. Received: "));
                return null;
            case 54:
                if ("layout/activity_notification_simple_image_a_0".equals(obj)) {
                    return new y8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_simple_image_a is invalid. Received: "));
                return null;
            case 55:
                if ("layout/activity_notification_simple_image_b_0".equals(obj)) {
                    return new z8(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_simple_image_b is invalid. Received: "));
                return null;
            case 56:
                if ("layout/activity_notification_simple_image_c_0".equals(obj)) {
                    return new a9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_simple_image_c is invalid. Received: "));
                return null;
            case 57:
                if ("layout/activity_notification_string_progress_bar_a_0".equals(obj)) {
                    return new b9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_string_progress_bar_a is invalid. Received: "));
                return null;
            case 58:
                if ("layout/activity_notification_string_progress_bar_b_0".equals(obj)) {
                    return new c9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_string_progress_bar_b is invalid. Received: "));
                return null;
            case 59:
                if ("layout/activity_notification_top_image_bottom_string_a_0".equals(obj)) {
                    return new d9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_top_image_bottom_string_a is invalid. Received: "));
                return null;
            case 60:
                if ("layout/activity_notification_top_image_bottom_string_b_0".equals(obj)) {
                    return new e9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_top_image_bottom_string_b is invalid. Received: "));
                return null;
            case 61:
                if ("layout/activity_notification_top_image_bottom_string_c_0".equals(obj)) {
                    return new f9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_top_image_bottom_string_c is invalid. Received: "));
                return null;
            case 62:
                if ("layout/activity_notification_top_string_bottom_image_a_0".equals(obj)) {
                    return new g9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_top_string_bottom_image_a is invalid. Received: "));
                return null;
            case 63:
                if ("layout/activity_notification_top_string_bottom_image_b_0".equals(obj)) {
                    return new h9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_top_string_bottom_image_b is invalid. Received: "));
                return null;
            case 64:
                if ("layout/activity_notification_top_string_bottom_image_c_0".equals(obj)) {
                    return new i9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_notification_top_string_bottom_image_c is invalid. Received: "));
                return null;
            case 65:
                if ("layout/activity_phone_login_0".equals(obj)) {
                    return new k9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_phone_login is invalid. Received: "));
                return null;
            case 66:
                if ("layout/activity_plant_grass_series_detail_0".equals(obj)) {
                    return new l9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_plant_grass_series_detail is invalid. Received: "));
                return null;
            case 67:
                if ("layout/activity_playing_detail_0".equals(obj)) {
                    return new h6(3, view);
                }
                zg0.p(y02.m(obj, "The tag for activity_playing_detail is invalid. Received: "));
                return null;
            case 68:
                if ("layout/activity_playlist_creator_studio_0".equals(obj)) {
                    return new m9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_playlist_creator_studio is invalid. Received: "));
                return null;
            case 69:
                if ("layout/activity_preferences_0".equals(obj)) {
                    return new n9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_preferences is invalid. Received: "));
                return null;
            case 70:
                if ("layout/activity_privacy_settings_detail_0".equals(obj)) {
                    return new o9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_privacy_settings_detail is invalid. Received: "));
                return null;
            case 71:
                if ("layout/activity_props_history_layout_0".equals(obj)) {
                    return new p9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_props_history_layout is invalid. Received: "));
                return null;
            case 72:
                if ("layout/activity_record_list_0".equals(obj)) {
                    return new r9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_record_list is invalid. Received: "));
                return null;
            case 73:
                if ("layout/activity_redeem_code_0".equals(obj)) {
                    return new u9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_redeem_code is invalid. Received: "));
                return null;
            case 74:
                if ("layout/activity_report_0".equals(obj)) {
                    return new v9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_report is invalid. Received: "));
                return null;
            case BANNER_SIZE_NEGOTIATED_VALUE:
                if ("layout/activity_reset_email_password_0".equals(obj)) {
                    return new w9(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_reset_email_password is invalid. Received: "));
                return null;
            case DNS_OVER_HTTP_FLOW_VALUE:
                if (!"layout/activity_reward_web_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for activity_reward_web_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 2, null, ia.r);
                ia iaVar = new ia(view, 0, null);
                iaVar.q = -1L;
                ((RelativeLayout) objArrM[0]).setTag(null);
                view.setTag(R.id.dataBinding, iaVar);
                iaVar.k();
                return iaVar;
            case 77:
                if ("layout/activity_search_0".equals(obj)) {
                    return new ja(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_search is invalid. Received: "));
                return null;
            case 78:
                if ("layout/activity_see_all_0".equals(obj)) {
                    return new ka(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_see_all is invalid. Received: "));
                return null;
            case 79:
                if ("layout/activity_series_book_0".equals(obj)) {
                    return new la(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_series_book is invalid. Received: "));
                return null;
            case 80:
                if ("layout/activity_series_second_0".equals(obj)) {
                    return new ma(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_series_second is invalid. Received: "));
                return null;
            case 81:
                if ("layout/activity_series_secondary_list_0".equals(obj)) {
                    return new na(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_series_secondary_list is invalid. Received: "));
                return null;
            case 82:
                if ("layout/activity_setting_group_v2_0".equals(obj)) {
                    return new oa(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_setting_group_v2 is invalid. Received: "));
                return null;
            case 83:
                if ("layout/activity_setting_v2_0".equals(obj)) {
                    return new pa(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_setting_v2 is invalid. Received: "));
                return null;
            case 84:
                if ("layout/activity_store_0".equals(obj)) {
                    return new h6(4, view);
                }
                zg0.p(y02.m(obj, "The tag for activity_store is invalid. Received: "));
                return null;
            case 85:
                if ("layout/activity_subscribe_manage_0".equals(obj)) {
                    return new qa(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_subscribe_manage is invalid. Received: "));
                return null;
            case 86:
                if ("layout/activity_test_dialog_0".equals(obj)) {
                    return new ra(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_test_dialog is invalid. Received: "));
                return null;
            case 87:
                if ("layout/activity_ugc_playlist_publish_0".equals(obj)) {
                    return new h6(5, view);
                }
                zg0.p(y02.m(obj, "The tag for activity_ugc_playlist_publish is invalid. Received: "));
                return null;
            case PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED /* 88 */:
                if ("layout/activity_user_login_new_0".equals(obj)) {
                    return new sa(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_user_login_new is invalid. Received: "));
                return null;
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                if ("layout/activity_vip_main_v2_layout_0".equals(obj)) {
                    return new ta(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_vip_main_v2_layout is invalid. Received: "));
                return null;
            case 90:
                if ("layout/activity_vip_point_history_0".equals(obj)) {
                    return new ua(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_vip_point_history is invalid. Received: "));
                return null;
            case 91:
                if ("layout/activity_wallet_0".equals(obj)) {
                    return new va(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_wallet is invalid. Received: "));
                return null;
            case 92:
                if ("layout/activity_web_0".equals(obj)) {
                    return new wa(view);
                }
                zg0.p(y02.m(obj, "The tag for activity_web is invalid. Received: "));
                return null;
            case 93:
                if ("layout/choose_uid_dialog_layout_0".equals(obj)) {
                    return new p61(view);
                }
                zg0.p(y02.m(obj, "The tag for choose_uid_dialog_layout is invalid. Received: "));
                return null;
            case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                if ("layout/countdown_day_text_layout_0".equals(obj)) {
                    return new ft1(view);
                }
                zg0.p(y02.m(obj, "The tag for countdown_day_text_layout is invalid. Received: "));
                return null;
            case 95:
                if (!"layout/countdown_text_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for countdown_text_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 5, null, ht1.v);
                ht1 ht1Var = new ht1(null, view, (TextView) objArrM2[1], (TextView) objArrM2[2], (TextView) objArrM2[3], (TextView) objArrM2[4]);
                ht1Var.u = -1L;
                ((LinearLayout) objArrM2[0]).setTag(null);
                view.setTag(R.id.dataBinding, ht1Var);
                ht1Var.k();
                return ht1Var;
            case 96:
                if ("layout/dialog_account_banned_layout_0".equals(obj)) {
                    return new si2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_account_banned_layout is invalid. Received: "));
                return null;
            case 97:
                if ("layout/dialog_ad_vip_upgrade_layout_0".equals(obj)) {
                    Object[] objArrM3 = w7b.m(view, 4, null, ui2.w);
                    ui2 ui2Var = new ui2(null, view, (ConstraintLayout) objArrM3[0], (ImageView) objArrM3[1], (MaxHeightRecyclerView) objArrM3[3], null, (TextView) objArrM3[2]);
                    ui2Var.v = -1L;
                    ui2Var.q.setTag(null);
                    view.setTag(R.id.dataBinding, ui2Var);
                    ui2Var.k();
                    return ui2Var;
                }
                if (!"layout-land/dialog_ad_vip_upgrade_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for dialog_ad_vip_upgrade_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM4 = w7b.m(view, 5, null, vi2.w);
                vi2 vi2Var = new vi2(null, view, (ConstraintLayout) objArrM4[1], (ImageView) objArrM4[2], (MaxHeightRecyclerView) objArrM4[4], (FrameLayout) objArrM4[0], (TextView) objArrM4[3]);
                vi2Var.v = -1L;
                vi2Var.t.setTag(null);
                view.setTag(R.id.dataBinding, vi2Var);
                vi2Var.k();
                return vi2Var;
            case 98:
                if ("layout/dialog_ais_vip_activate_0".equals(obj)) {
                    return new wi2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_ais_vip_activate is invalid. Received: "));
                return null;
            case 99:
                if ("layout/dialog_ais_vip_recover_layout_0".equals(obj)) {
                    return new xi2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_ais_vip_recover_layout is invalid. Received: "));
                return null;
            case 100:
                if ("layout/dialog_bill_record_filter_layout_0".equals(obj)) {
                    return new yi2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_bill_record_filter_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b g(View view, int i2, Object obj) {
        int i3 = 0;
        Object obj2 = null;
        switch (i2) {
            case 501:
                if ("layout/item_vip_points_history_layout_0".equals(obj)) {
                    return new fg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_points_history_layout is invalid. Received: "));
                return null;
            case 502:
                if ("layout/item_vip_recommend_book_layout_0".equals(obj)) {
                    return new gg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_recommend_book_layout is invalid. Received: "));
                return null;
            case 503:
                if ("layout/item_vip_subscribe_layout_v4_0".equals(obj)) {
                    return new hg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_subscribe_layout_v4 is invalid. Received: "));
                return null;
            case 504:
                if ("layout/item_vip_subscribe_more_button_layout_0".equals(obj)) {
                    return new ig5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_subscribe_more_button_layout is invalid. Received: "));
                return null;
            case 505:
                if ("layout/item_vip_subscribe_play_layout_new_0".equals(obj)) {
                    return new jg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_subscribe_play_layout_new is invalid. Received: "));
                return null;
            case 506:
                if ("layout/item_vip_subscribe_play_layout_v2_large_0".equals(obj)) {
                    return new kg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_subscribe_play_layout_v2_large is invalid. Received: "));
                return null;
            case 507:
                if ("layout/item_vip_subscribe_play_layout_v3_0".equals(obj)) {
                    return new lg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_subscribe_play_layout_v3 is invalid. Received: "));
                return null;
            case 508:
                if ("layout/item_vote_all_ranking_layout_0".equals(obj)) {
                    return new mg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vote_all_ranking_layout is invalid. Received: "));
                return null;
            case EVENT_TYPE_EXTENDED_REQUEST_EXPIRED_VALUE:
                if (!"layout/item_vote_content_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_vote_content_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 28, null, og5.N);
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM[0];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM[16];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM[13];
                Group group = (Group) objArrM[27];
                og5 og5Var = new og5(null, view, constraintLayout, constraintLayout2, constraintLayout3, group, (LottieAnimationView) objArrM[22], (View) objArrM[5], (View) objArrM[9], (RecyclerView) objArrM[24], (AppCompatTextView) objArrM[21], (AppCompatTextView) objArrM[25], (AppCompatTextView) objArrM[3], (AppCompatTextView) objArrM[4], (TextView) objArrM[19], (TextView) objArrM[20], (TextView) objArrM[15], (AppCompatTextView) objArrM[11], (AppCompatTextView) objArrM[12], (AppCompatTextView) objArrM[7], (ScrollTextView) objArrM[8], (View) objArrM[23], (View) objArrM[17], (View) objArrM[18]);
                og5Var.M = -1L;
                og5Var.q.setTag(null);
                view.setTag(R.id.dataBinding, og5Var);
                og5Var.k();
                return og5Var;
            case EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE:
                if ("layout/item_vote_head_layout_0".equals(obj)) {
                    return new pg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vote_head_layout is invalid. Received: "));
                return null;
            case EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE:
                if ("layout/item_vote_history_layout_0".equals(obj)) {
                    return new qg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vote_history_layout is invalid. Received: "));
                return null;
            case 512:
                if ("layout/item_vote_previous_wins_layout_0".equals(obj)) {
                    return new rg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vote_previous_wins_layout is invalid. Received: "));
                return null;
            case EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE:
                if (!"layout/item_vote_recommend_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_vote_recommend_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 12, null, tg5.C);
                View view2 = (View) objArrM2[9];
                ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrM2[8];
                ConstraintLayout constraintLayout5 = (ConstraintLayout) objArrM2[0];
                FrameLayout frameLayout = (FrameLayout) objArrM2[11];
                Group group2 = (Group) objArrM2[5];
                ImageView imageView = (ImageView) objArrM2[3];
                tg5 tg5Var = new tg5(null, view, view2, constraintLayout4, constraintLayout5, frameLayout, group2, imageView, (ImageView) objArrM2[10], (ConstraintLayout) objArrM2[1], (AppCompatTextView) objArrM2[6], (TextView) objArrM2[7], (View) objArrM2[2]);
                tg5Var.B = -1L;
                tg5Var.s.setTag(null);
                view.setTag(R.id.dataBinding, tg5Var);
                tg5Var.k();
                return tg5Var;
            case EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE:
                if ("layout/layout_early_access_tips_0".equals(obj)) {
                    return new oo5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_early_access_tips is invalid. Received: "));
                return null;
            case EVENT_TYPE_EXTENDED_BROKEN_CREATIVE_DETECTOR_VALUE:
                if ("layout/layout_exit_play_retain_0".equals(obj)) {
                    return new po5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_exit_play_retain is invalid. Received: "));
                return null;
            case 516:
                if ("layout/layout_exit_recommend_book_0".equals(obj)) {
                    return new qo5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_exit_recommend_book is invalid. Received: "));
                return null;
            case 517:
                if ("layout/layout_exit_recommend_v3_0".equals(obj)) {
                    return new ro5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_exit_recommend_v3 is invalid. Received: "));
                return null;
            case 518:
                if ("layout/layout_exit_retain_coupon_0".equals(obj)) {
                    return new so5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_exit_retain_coupon is invalid. Received: "));
                return null;
            case 519:
                if (!"layout/layout_land_control_view_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for layout_land_control_view is invalid. Received: "));
                    return null;
                }
                LandControlView landControlView = (LandControlView) w7b.m(view, 1, null, null)[0];
                k7 k7Var = new k7(obj2, view, i3, 8);
                k7Var.r = -1L;
                landControlView.setTag(null);
                view.setTag(R.id.dataBinding, k7Var);
                k7Var.k();
                return k7Var;
            case 520:
                if ("layout/layout_player_catalog_book_info_0".equals(obj)) {
                    return new jp5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_player_catalog_book_info is invalid. Received: "));
                return null;
            case 521:
                if ("layout/layout_profile_content_v2_0".equals(obj)) {
                    return new kp5(view);
                }
                zg0.p(y02.m(obj, "The tag for layout_profile_content_v2 is invalid. Received: "));
                return null;
            case 522:
                if (!"layout/layout_toast_recharge_success_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for layout_toast_recharge_success is invalid. Received: "));
                    return null;
                }
                Object[] objArrM3 = w7b.m(view, 7, null, op5.r);
                op5 op5Var = new op5(view, 0, null);
                op5Var.q = -1L;
                ((ConstraintLayout) objArrM3[0]).setTag(null);
                view.setTag(R.id.dataBinding, op5Var);
                op5Var.k();
                return op5Var;
            case 523:
                if ("layout/login_style_a_layout_0".equals(obj)) {
                    return new c06(view);
                }
                zg0.p(y02.m(obj, "The tag for login_style_a_layout is invalid. Received: "));
                return null;
            case 524:
                if ("layout/login_style_b_layout_0".equals(obj)) {
                    return new d06(view);
                }
                zg0.p(y02.m(obj, "The tag for login_style_b_layout is invalid. Received: "));
                return null;
            case 525:
                if ("layout/merge_layout_player_control_foryou_group2_0".equals(obj)) {
                    return new hi6(new View[]{view});
                }
                zg0.p(y02.m(obj, "The tag for merge_layout_player_control_foryou_group2 is invalid. Received: "));
                return null;
            case 526:
                if ("layout/merge_layout_player_control_foryou_playlist_0".equals(obj)) {
                    return new ii6(new View[]{view});
                }
                zg0.p(y02.m(obj, "The tag for merge_layout_player_control_foryou_playlist is invalid. Received: "));
                return null;
            case 527:
                if ("layout-land/new_player_ad_sub_unlock_dialog_0".equals(obj)) {
                    Object[] objArrM4 = w7b.m(view, 7, null, b47.y);
                    b47 b47Var = new b47(null, view, (ConstraintLayout) objArrM4[1], (ImageView) objArrM4[4], (ImageView) objArrM4[2], (MaxHeightRecyclerView) objArrM4[6], (FrameLayout) objArrM4[0], (TextView) objArrM4[5], (TextView) objArrM4[3]);
                    b47Var.x = -1L;
                    b47Var.u.setTag(null);
                    view.setTag(R.id.dataBinding, b47Var);
                    b47Var.k();
                    return b47Var;
                }
                if (!"layout/new_player_ad_sub_unlock_dialog_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for new_player_ad_sub_unlock_dialog is invalid. Received: "));
                    return null;
                }
                Object[] objArrM5 = w7b.m(view, 6, null, a47.y);
                a47 a47Var = new a47(null, view, (ConstraintLayout) objArrM5[0], (ImageView) objArrM5[3], (ImageView) objArrM5[1], (MaxHeightRecyclerView) objArrM5[5], null, (TextView) objArrM5[4], (TextView) objArrM5[2]);
                a47Var.x = -1L;
                a47Var.q.setTag(null);
                view.setTag(R.id.dataBinding, a47Var);
                a47Var.k();
                return a47Var;
            case 528:
                if ("layout-land/new_subscribe_unlock_dialog_0".equals(obj)) {
                    Object[] objArrM6 = w7b.m(view, 9, null, a57.A);
                    a57 a57Var = new a57(null, view, (ConstraintLayout) objArrM6[1], (LoadFailView) objArrM6[7], (ImageView) objArrM6[3], (ImageView) objArrM6[8], (MaxHeightRecyclerView) objArrM6[6], (FrameLayout) objArrM6[0], (TextView) objArrM6[4], (AppCompatTextView) objArrM6[5], (TextView) objArrM6[2]);
                    a57Var.z = -1L;
                    a57Var.v.setTag(null);
                    view.setTag(R.id.dataBinding, a57Var);
                    a57Var.k();
                    return a57Var;
                }
                if (!"layout/new_subscribe_unlock_dialog_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for new_subscribe_unlock_dialog is invalid. Received: "));
                    return null;
                }
                Object[] objArrM7 = w7b.m(view, 8, null, z47.A);
                z47 z47Var = new z47(null, view, (ConstraintLayout) objArrM7[0], (LoadFailView) objArrM7[6], (ImageView) objArrM7[2], (ImageView) objArrM7[7], (MaxHeightRecyclerView) objArrM7[5], null, (TextView) objArrM7[3], (AppCompatTextView) objArrM7[4], (TextView) objArrM7[1]);
                z47Var.z = -1L;
                z47Var.q.setTag(null);
                view.setTag(R.id.dataBinding, z47Var);
                z47Var.k();
                return z47Var;
            case 529:
                if ("layout/player_activity_layout_0".equals(obj)) {
                    return new wu7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_activity_layout is invalid. Received: "));
                return null;
            case 530:
                if ("layout/player_catalog_layout2_0".equals(obj)) {
                    Object[] objArrM8 = w7b.m(view, 9, zu7.A, zu7.B);
                    zu7 zu7Var = new zu7(null, view, (jp5) objArrM8[2], (ConstraintLayout) objArrM8[1], (ImageView) objArrM8[6], (LinearLayout) objArrM8[5], (HorizontalScrollView) objArrM8[4], (FrameLayout) objArrM8[0], (XSlidingTabLayout2) objArrM8[3], (View) objArrM8[7], (ViewPager2) objArrM8[8]);
                    zu7Var.z = -1L;
                    jp5 jp5Var = zu7Var.q;
                    if (jp5Var != null) {
                        jp5Var.f4466i = zu7Var;
                    }
                    zu7Var.r.setTag(null);
                    zu7Var.v.setTag(null);
                    view.setTag(R.id.dataBinding, zu7Var);
                    zu7Var.k();
                    return zu7Var;
                }
                if (!"layout-land/player_catalog_layout2_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for player_catalog_layout2 is invalid. Received: "));
                    return null;
                }
                Object[] objArrM9 = w7b.m(view, 9, av7.A, av7.B);
                av7 av7Var = new av7(null, view, (jp5) objArrM9[2], (ConstraintLayout) objArrM9[1], (ImageView) objArrM9[6], (LinearLayout) objArrM9[5], (HorizontalScrollView) objArrM9[4], (FrameLayout) objArrM9[0], (XSlidingTabLayout2) objArrM9[3], (View) objArrM9[7], (ViewPager2) objArrM9[8]);
                av7Var.z = -1L;
                jp5 jp5Var2 = av7Var.q;
                if (jp5Var2 != null) {
                    jp5Var2.f4466i = av7Var;
                }
                av7Var.r.setTag(null);
                av7Var.v.setTag(null);
                view.setTag(R.id.dataBinding, av7Var);
                av7Var.k();
                return av7Var;
            case 531:
                if ("layout/player_charge_new_layout_0".equals(obj)) {
                    Object[] objArrM10 = w7b.m(view, 26, null, cv7.N);
                    ConstraintLayout constraintLayout6 = (ConstraintLayout) objArrM10[0];
                    Group group3 = (Group) objArrM10[17];
                    LoadFailView loadFailView = (LoadFailView) objArrM10[25];
                    Group group4 = (Group) objArrM10[6];
                    Group group5 = (Group) objArrM10[2];
                    ImageView imageView2 = (ImageView) objArrM10[8];
                    ImageView imageView3 = (ImageView) objArrM10[4];
                    ImageView imageView4 = (ImageView) objArrM10[15];
                    ImageView imageView5 = (ImageView) objArrM10[23];
                    View view3 = (View) objArrM10[10];
                    MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) objArrM10[24];
                    cv7 cv7Var = new cv7(null, view, constraintLayout6, group3, loadFailView, group4, group5, imageView2, imageView3, imageView4, imageView5, view3, maxHeightRecyclerView, null, (TextView) objArrM10[16], (TextView) objArrM10[14], (TextView) objArrM10[12], (TextView) objArrM10[22], (TextView) objArrM10[19], (TextView) objArrM10[20], (TextView) objArrM10[9], (TextView) objArrM10[7], (TextView) objArrM10[5], (TextView) objArrM10[3]);
                    cv7Var.M = -1L;
                    cv7Var.q.setTag(null);
                    view.setTag(R.id.dataBinding, cv7Var);
                    cv7Var.k();
                    return cv7Var;
                }
                if (!"layout-land/player_charge_new_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for player_charge_new_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM11 = w7b.m(view, 27, null, dv7.N);
                ConstraintLayout constraintLayout7 = (ConstraintLayout) objArrM11[1];
                Group group6 = (Group) objArrM11[18];
                LoadFailView loadFailView2 = (LoadFailView) objArrM11[26];
                Group group7 = (Group) objArrM11[7];
                Group group8 = (Group) objArrM11[3];
                ImageView imageView6 = (ImageView) objArrM11[9];
                ImageView imageView7 = (ImageView) objArrM11[5];
                ImageView imageView8 = (ImageView) objArrM11[16];
                ImageView imageView9 = (ImageView) objArrM11[24];
                View view4 = (View) objArrM11[11];
                MaxHeightRecyclerView maxHeightRecyclerView2 = (MaxHeightRecyclerView) objArrM11[25];
                FrameLayout frameLayout2 = (FrameLayout) objArrM11[0];
                dv7 dv7Var = new dv7(null, view, constraintLayout7, group6, loadFailView2, group7, group8, imageView6, imageView7, imageView8, imageView9, view4, maxHeightRecyclerView2, frameLayout2, (TextView) objArrM11[17], (TextView) objArrM11[15], (TextView) objArrM11[13], (TextView) objArrM11[23], (TextView) objArrM11[20], (TextView) objArrM11[21], (TextView) objArrM11[10], (TextView) objArrM11[8], (TextView) objArrM11[6], (TextView) objArrM11[4]);
                dv7Var.M = -1L;
                dv7Var.B.setTag(null);
                view.setTag(R.id.dataBinding, dv7Var);
                dv7Var.k();
                return dv7Var;
            case 532:
                if ("layout/player_control_view_land_0".equals(obj)) {
                    return new gx7(new View[]{view});
                }
                zg0.p(y02.m(obj, "The tag for player_control_view_land is invalid. Received: "));
                return null;
            case 533:
                if ("layout/player_control_view_layout2_0".equals(obj)) {
                    return new ix7(new View[]{view});
                }
                zg0.p(y02.m(obj, "The tag for player_control_view_layout2 is invalid. Received: "));
                return null;
            case 534:
                if (!"layout/player_hd_experience_popup_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for player_hd_experience_popup_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM12 = w7b.m(view, 5, null, wx7.w);
                wx7 wx7Var = new wx7(null, view, (ImageView) objArrM12[2], (ConstraintLayout) objArrM12[0], (AppCompatTextView) objArrM12[3], (AppCompatTextView) objArrM12[4], (View) objArrM12[1]);
                wx7Var.v = -1L;
                wx7Var.r.setTag(null);
                view.setTag(R.id.dataBinding, wx7Var);
                wx7Var.k();
                return wx7Var;
            case 535:
                if ("layout/player_hd_experience_su_layout_0".equals(obj)) {
                    return new xx7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_hd_experience_su_layout is invalid. Received: "));
                return null;
            case 536:
                if ("layout/player_ima_layout_0".equals(obj)) {
                    return new by7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_ima_layout is invalid. Received: "));
                return null;
            case 537:
                if (!"layout/player_m_view_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for player_m_view_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM13 = w7b.m(view, 25, ey7.Q, ey7.R);
                ey7 ey7Var = new ey7(null, view, new geb((ViewStub) objArrM13[20]), (pw4) objArrM13[2], (RelativeLayout) objArrM13[0], (PlayerMultipleControlView2) objArrM13[7], (RecommendView) objArrM13[13], (FrameLayout) objArrM13[18], (RecyclerViewAtPlayer) objArrM13[3], (tw4) objArrM13[1], (AppCompatTextView) objArrM13[6], (TextView) objArrM13[11], (UnlockControlHelpView) objArrM13[19], (CompletePlayRewardView) objArrM13[15], (KoLevelTagView) objArrM13[4], (PlayStatisticsFloatContainer) objArrM13[10], new geb((ViewStub) objArrM13[23]), new geb((ViewStub) objArrM13[22]), new geb((ViewStub) objArrM13[8]), (WatchTaskFloatContainer) objArrM13[9], new geb((ViewStub) objArrM13[5]), new geb((ViewStub) objArrM13[24]), (PreviewLayout) objArrM13[12], new geb((ViewStub) objArrM13[16]), new geb((ViewStub) objArrM13[17]), new geb((ViewStub) objArrM13[14]), new geb((ViewStub) objArrM13[21]));
                ey7Var.P = -1L;
                ey7Var.q.c = ey7Var;
                pw4 pw4Var = ey7Var.r;
                if (pw4Var != null) {
                    pw4Var.f4466i = ey7Var;
                }
                ey7Var.s.setTag(null);
                tw4 tw4Var = ey7Var.x;
                if (tw4Var != null) {
                    tw4Var.f4466i = ey7Var;
                }
                ey7Var.E.c = ey7Var;
                ey7Var.F.c = ey7Var;
                ey7Var.G.c = ey7Var;
                ey7Var.I.c = ey7Var;
                ey7Var.J.c = ey7Var;
                ey7Var.L.c = ey7Var;
                ey7Var.M.c = ey7Var;
                ey7Var.N.c = ey7Var;
                ey7Var.O.c = ey7Var;
                view.setTag(R.id.dataBinding, ey7Var);
                ey7Var.k();
                return ey7Var;
            case 538:
                if ("layout/player_native_ad_item_layout_0".equals(obj)) {
                    return new ny7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_native_ad_item_layout is invalid. Received: "));
                return null;
            case 539:
                if ("layout/player_new_unlock_ad_layout_0".equals(obj)) {
                    return new oy7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_new_unlock_ad_layout is invalid. Received: "));
                return null;
            case 540:
                if (!"layout/player_preview_float_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for player_preview_float_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM14 = w7b.m(view, 9, null, qy7.y);
                ConstraintLayout constraintLayout8 = (ConstraintLayout) objArrM14[0];
                qy7 qy7Var = new qy7(null, view, constraintLayout8, (TextView) objArrM14[4], (TextView) objArrM14[6], (TextView) objArrM14[3], (TextView) objArrM14[5], (TextView) objArrM14[8], (View) objArrM14[1]);
                qy7Var.x = -1L;
                qy7Var.q.setTag(null);
                view.setTag(R.id.dataBinding, qy7Var);
                qy7Var.k();
                return qy7Var;
            case 541:
                if ("layout/player_recommend_float_layout_0".equals(obj)) {
                    return new sy7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_recommend_float_layout is invalid. Received: "));
                return null;
            case 542:
                if (!"layout/player_recommend_view_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for player_recommend_view is invalid. Received: "));
                    return null;
                }
                Object[] objArrM15 = w7b.m(view, 5, null, xy7.v);
                xy7 xy7Var = new xy7(null, view, (ImageView) objArrM15[1], (ImageView) objArrM15[2], (ImageView) objArrM15[4], (RecyclerView) objArrM15[3]);
                xy7Var.u = -1L;
                ((RelativeLayout) objArrM15[0]).setTag(null);
                view.setTag(R.id.dataBinding, xy7Var);
                xy7Var.k();
                return xy7Var;
            case 543:
                if ("layout/player_remind_float_layout_0".equals(obj)) {
                    return new yy7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_remind_float_layout is invalid. Received: "));
                return null;
            case 544:
                if ("layout/player_video_item2_0".equals(obj)) {
                    return new dz7(view);
                }
                zg0.p(y02.m(obj, "The tag for player_video_item2 is invalid. Received: "));
                return null;
            case 545:
                if ("layout/popup_discover_pull_down_filter_layout_0".equals(obj)) {
                    return new s38(view);
                }
                zg0.p(y02.m(obj, "The tag for popup_discover_pull_down_filter_layout is invalid. Received: "));
                return null;
            case 546:
                if ("layout/popup_discover_pull_down_sort_layout_0".equals(obj)) {
                    return new t38(view);
                }
                zg0.p(y02.m(obj, "The tag for popup_discover_pull_down_sort_layout is invalid. Received: "));
                return null;
            case 547:
                if ("layout/subscribe_web_custom_layout_0".equals(obj)) {
                    return new y0a(view);
                }
                zg0.p(y02.m(obj, "The tag for subscribe_web_custom_layout is invalid. Received: "));
                return null;
            case 548:
                if ("layout/toast_coin_bag_rewards_receive_success_0".equals(obj)) {
                    return new iea(view);
                }
                zg0.p(y02.m(obj, "The tag for toast_coin_bag_rewards_receive_success is invalid. Received: "));
                return null;
            case 549:
                if (!"layout/view_ai_level_tag_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for view_ai_level_tag_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM16 = w7b.m(view, 3, null, v5b.r);
                ConstraintLayout constraintLayout9 = (ConstraintLayout) objArrM16[0];
                v5b v5bVar = new v5b(view, 0, null);
                v5bVar.q = -1L;
                constraintLayout9.setTag(null);
                view.setTag(R.id.dataBinding, v5bVar);
                v5bVar.k();
                return v5bVar;
            case 550:
                if ("layout/view_app_task_image_desc_detail_layout_0".equals(obj)) {
                    return new x5b(view);
                }
                zg0.p(y02.m(obj, "The tag for view_app_task_image_desc_detail_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b h(View view, int i2, Object obj) {
        switch (i2) {
            case 101:
                if ("layout/dialog_bind_email_0".equals(obj)) {
                    return new zi2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_bind_email is invalid. Received: "));
                return null;
            case 102:
                if ("layout/dialog_bind_phone_error_0".equals(obj)) {
                    return new aj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_bind_phone_error is invalid. Received: "));
                return null;
            case 103:
                if ("layout/dialog_binding_login_0".equals(obj)) {
                    return new bj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_binding_login is invalid. Received: "));
                return null;
            case 104:
                if ("layout/dialog_book_detail_new_0".equals(obj)) {
                    return new cj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_book_detail_new is invalid. Received: "));
                return null;
            case 105:
                if ("layout/dialog_book_introduction_layout_0".equals(obj)) {
                    return new dj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_book_introduction_layout is invalid. Received: "));
                return null;
            case 106:
                if ("layout/dialog_change_bind_email_layout_0".equals(obj)) {
                    return new ej2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_change_bind_email_layout is invalid. Received: "));
                return null;
            case 107:
                if ("layout/dialog_check_in_web_layout_0".equals(obj)) {
                    return new fj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_check_in_web_layout is invalid. Received: "));
                return null;
            case 108:
                if ("layout/dialog_christmas_web_layout_0".equals(obj)) {
                    return new jj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_christmas_web_layout is invalid. Received: "));
                return null;
            case 109:
                if ("layout/dialog_claim_vote_layout_0".equals(obj)) {
                    return new kj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_claim_vote_layout is invalid. Received: "));
                return null;
            case 110:
                if ("layout/dialog_coins_experience_0".equals(obj)) {
                    return new lj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_coins_experience is invalid. Received: "));
                return null;
            case 111:
                if ("layout/dialog_comic_catalog_layout_0".equals(obj)) {
                    return new mj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_comic_catalog_layout is invalid. Received: "));
                return null;
            case 112:
                if ("layout/dialog_common_coupons_layout_0".equals(obj)) {
                    return new nj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_common_coupons_layout is invalid. Received: "));
                return null;
            case 113:
                if ("layout/dialog_compesation_layout_0".equals(obj)) {
                    return new pj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_compesation_layout is invalid. Received: "));
                return null;
            case 114:
                if ("layout/dialog_completed_play_feedback_layout_0".equals(obj)) {
                    return new qj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_completed_play_feedback_layout is invalid. Received: "));
                return null;
            case 115:
                if ("layout/dialog_completed_play_feedback_sub_layout_0".equals(obj)) {
                    return new rj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_completed_play_feedback_sub_layout is invalid. Received: "));
                return null;
            case GZIP_ENCODE_ERROR_VALUE:
                if ("layout/dialog_confirm_layout_0".equals(obj)) {
                    return new sj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_confirm_layout is invalid. Received: "));
                return null;
            case ASSET_FAILED_STATUS_CODE_VALUE:
                if ("layout/dialog_continue_to_watch_top_hint_0".equals(obj)) {
                    return new tj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_continue_to_watch_top_hint is invalid. Received: "));
                return null;
            case PROTOBUF_SERIALIZATION_ERROR_VALUE:
                if ("layout/dialog_delete_account_confirm_v2_0".equals(obj)) {
                    return new vj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_delete_account_confirm_v2 is invalid. Received: "));
                return null;
            case JSON_ENCODE_ERROR_VALUE:
                if ("layout/dialog_delete_account_limit_v2_0".equals(obj)) {
                    return new wj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_delete_account_limit_v2 is invalid. Received: "));
                return null;
            case 120:
                if ("layout/dialog_discover_preference_0".equals(obj)) {
                    return new xj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_discover_preference is invalid. Received: "));
                return null;
            case TPAT_ERROR_VALUE:
                if ("layout/dialog_discover_push_permision_layout_0".equals(obj)) {
                    return new yj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_discover_push_permision_layout is invalid. Received: "));
                return null;
            case INVALID_ADS_ENDPOINT_VALUE:
                if ("layout/dialog_episode_vote_layout_0".equals(obj)) {
                    return new zj2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_episode_vote_layout is invalid. Received: "));
                return null;
            case INVALID_RI_ENDPOINT_VALUE:
                if ("layout/dialog_exchange_success_layout_0".equals(obj)) {
                    return new ak2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_exchange_success_layout is invalid. Received: "));
                return null;
            case INVALID_LOG_ERROR_ENDPOINT_VALUE:
                if ("layout/dialog_forbidden_18_layout_0".equals(obj)) {
                    Object[] objArrM = w7b.m(view, 8, null, ck2.y);
                    TextView textView = (TextView) objArrM[7];
                    TextView textView2 = (TextView) objArrM[6];
                    ck2 ck2Var = new ck2(null, view, textView, textView2, (ImageView) objArrM[1], (ConstraintLayout) objArrM[0], (View) objArrM[2], (TextView) objArrM[4], (TextView) objArrM[5]);
                    ck2Var.x = -1L;
                    ck2Var.t.setTag(null);
                    view.setTag(R.id.dataBinding, ck2Var);
                    ck2Var.k();
                    return ck2Var;
                }
                if (!"layout-land/dialog_forbidden_18_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for dialog_forbidden_18_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 8, null, dk2.y);
                TextView textView3 = (TextView) objArrM2[7];
                TextView textView4 = (TextView) objArrM2[6];
                dk2 dk2Var = new dk2(null, view, textView3, textView4, (ImageView) objArrM2[1], (ConstraintLayout) objArrM2[0], (View) objArrM2[2], (TextView) objArrM2[4], (TextView) objArrM2[5]);
                dk2Var.x = -1L;
                dk2Var.t.setTag(null);
                view.setTag(R.id.dataBinding, dk2Var);
                dk2Var.k();
                return dk2Var;
            case INVALID_METRICS_ENDPOINT_VALUE:
                if ("layout/dialog_forward_to_settings_layout_0".equals(obj)) {
                    return new ek2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_forward_to_settings_layout is invalid. Received: "));
                return null;
            case 126:
                if ("layout/dialog_fragment_toast_0".equals(obj)) {
                    return new ik2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_fragment_toast is invalid. Received: "));
                return null;
            case 127:
                if ("layout/dialog_get_bonus_0".equals(obj)) {
                    return new jk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_get_bonus is invalid. Received: "));
                return null;
            case 128:
                if ("layout/dialog_h5_popup_layout_0".equals(obj)) {
                    return new kk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_h5_popup_layout is invalid. Received: "));
                return null;
            case 129:
                if ("layout/dialog_hd_experience_to_watch_bottom_hint_0".equals(obj)) {
                    return new lk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_hd_experience_to_watch_bottom_hint is invalid. Received: "));
                return null;
            case 130:
                if ("layout/dialog_login_reward_0".equals(obj)) {
                    return new mk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_login_reward is invalid. Received: "));
                return null;
            case MRAID_JS_WRITE_FAILED_VALUE:
                if ("layout/dialog_negative_feed_back_tips_layout_0".equals(obj)) {
                    return new uk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_negative_feed_back_tips_layout is invalid. Received: "));
                return null;
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                if ("layout/dialog_negative_feedback_layout_0".equals(obj)) {
                    return new vk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_negative_feedback_layout is invalid. Received: "));
                return null;
            case OMSDK_JS_WRITE_FAILED_VALUE:
                if ("layout/dialog_new_bind_email_layout_0".equals(obj)) {
                    return new wk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_new_bind_email_layout is invalid. Received: "));
                return null;
            case 134:
                if ("layout/dialog_new_vip_benefits_layout_0".equals(obj)) {
                    return new xk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_new_vip_benefits_layout is invalid. Received: "));
                return null;
            case 135:
                if ("layout/dialog_normal_apply_notification_permision_layout_0".equals(obj)) {
                    return new yk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_normal_apply_notification_permision_layout is invalid. Received: "));
                return null;
            case 136:
                if ("layout/dialog_notice_layout_0".equals(obj)) {
                    return new zk2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_notice_layout is invalid. Received: "));
                return null;
            case TPAT_RETRY_FAILED_VALUE:
                if ("layout/dialog_notice_subscribe_layout_0".equals(obj)) {
                    return new al2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_notice_subscribe_layout is invalid. Received: "));
                return null;
            case 138:
                if ("layout/dialog_novel_catalog_layout_0".equals(obj)) {
                    return new bl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_novel_catalog_layout is invalid. Received: "));
                return null;
            case 139:
                if ("layout/dialog_novel_setting_0".equals(obj)) {
                    return new cl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_novel_setting is invalid. Received: "));
                return null;
            case 140:
                if ("layout/dialog_pay_pending_content_0".equals(obj)) {
                    Object[] objArrM3 = w7b.m(view, 4, null, fl2.u);
                    RelativeLayout relativeLayout = (RelativeLayout) objArrM3[0];
                    fl2 fl2Var = new fl2(null, view, relativeLayout, (TextView) objArrM3[1], (TextView) objArrM3[2]);
                    fl2Var.t = -1L;
                    fl2Var.q.setTag(null);
                    view.setTag(R.id.dataBinding, fl2Var);
                    fl2Var.k();
                    return fl2Var;
                }
                if (!"layout-land/dialog_pay_pending_content_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for dialog_pay_pending_content is invalid. Received: "));
                    return null;
                }
                Object[] objArrM4 = w7b.m(view, 4, null, gl2.u);
                RelativeLayout relativeLayout2 = (RelativeLayout) objArrM4[0];
                gl2 gl2Var = new gl2(null, view, relativeLayout2, (TextView) objArrM4[1], (TextView) objArrM4[2]);
                gl2Var.t = -1L;
                gl2Var.q.setTag(null);
                view.setTag(R.id.dataBinding, gl2Var);
                gl2Var.k();
                return gl2Var;
            case 141:
                if ("layout/dialog_phone_country_region_0".equals(obj)) {
                    return new ll2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_phone_country_region is invalid. Received: "));
                return null;
            case 142:
                if ("layout/dialog_plant_grass_series_collect_success_0".equals(obj)) {
                    return new ml2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_plant_grass_series_collect_success is invalid. Received: "));
                return null;
            case 143:
                if ("layout/dialog_play_before_recommend_0".equals(obj)) {
                    return new nl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_play_before_recommend is invalid. Received: "));
                return null;
            case 144:
                if ("layout/dialog_player_more_0".equals(obj)) {
                    return new ol2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_player_more is invalid. Received: "));
                return null;
            case 145:
                if ("layout/dialog_player_quality_0".equals(obj)) {
                    return new pl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_player_quality is invalid. Received: "));
                return null;
            case 146:
                if ("layout/dialog_player_speed_0".equals(obj)) {
                    return new ql2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_player_speed is invalid. Received: "));
                return null;
            case 147:
                if ("layout/dialog_player_subtitle_0".equals(obj)) {
                    return new rl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_player_subtitle is invalid. Received: "));
                return null;
            case 148:
                if ("layout/dialog_playing_detail_samecast_0".equals(obj)) {
                    return new sl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_playing_detail_samecast is invalid. Received: "));
                return null;
            case 149:
                if ("layout/dialog_playing_detail_sametag_0".equals(obj)) {
                    return new tl2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_playing_detail_sametag is invalid. Received: "));
                return null;
            case 150:
                if ("layout/dialog_purchase_failed_layout_0".equals(obj)) {
                    return new ul2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_purchase_failed_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b i(View view, int i2, Object obj) {
        switch (i2) {
            case 151:
                if ("layout-land/dialog_purchase_failed_type_layout_0".equals(obj)) {
                    Object[] objArrM = w7b.m(view, 10, null, xl2.z);
                    ImageView imageView = (ImageView) objArrM[2];
                    ImageView imageView2 = (ImageView) objArrM[3];
                    xl2 xl2Var = new xl2(null, view, imageView, imageView2, (TextView) objArrM[8], (TextView) objArrM[5], (TextView) objArrM[7], (TextView) objArrM[6], (TextView) objArrM[4], (View) objArrM[1]);
                    xl2Var.y = -1L;
                    ((ConstraintLayout) objArrM[0]).setTag(null);
                    view.setTag(R.id.dataBinding, xl2Var);
                    xl2Var.k();
                    return xl2Var;
                }
                if (!"layout/dialog_purchase_failed_type_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for dialog_purchase_failed_type_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 10, null, wl2.z);
                ImageView imageView3 = (ImageView) objArrM2[2];
                ImageView imageView4 = (ImageView) objArrM2[3];
                wl2 wl2Var = new wl2(null, view, imageView3, imageView4, (TextView) objArrM2[8], (TextView) objArrM2[5], (TextView) objArrM2[7], (TextView) objArrM2[6], (TextView) objArrM2[4], (View) objArrM2[1]);
                wl2Var.y = -1L;
                ((ConstraintLayout) objArrM2[0]).setTag(null);
                view.setTag(R.id.dataBinding, wl2Var);
                wl2Var.k();
                return wl2Var;
            case 152:
                if ("layout/dialog_recommend_works_layout_0".equals(obj)) {
                    return new dm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_recommend_works_layout is invalid. Received: "));
                return null;
            case AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA /* 153 */:
                if ("layout/dialog_redeem_code_error_0".equals(obj)) {
                    return new em2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_redeem_code_error is invalid. Received: "));
                return null;
            case 154:
                if ("layout/dialog_replay_warn_layout_0".equals(obj)) {
                    return new fm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_replay_warn_layout is invalid. Received: "));
                return null;
            case 155:
                if ("layout/dialog_report_more_0".equals(obj)) {
                    return new gm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_report_more is invalid. Received: "));
                return null;
            case 156:
                if ("layout/dialog_resume_subscription_payment_0".equals(obj)) {
                    return new hm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_resume_subscription_payment is invalid. Received: "));
                return null;
            case 157:
                if ("layout/dialog_reward_guide_0".equals(obj)) {
                    return new im2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_reward_guide is invalid. Received: "));
                return null;
            case 158:
                if ("layout/dialog_rstv_auth_0".equals(obj)) {
                    return new jm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_rstv_auth is invalid. Received: "));
                return null;
            case 159:
                if ("layout/dialog_scoring_layout_0".equals(obj)) {
                    return new km2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_scoring_layout is invalid. Received: "));
                return null;
            case 160:
                if ("layout/dialog_serial_reminder_permission_0".equals(obj)) {
                    return new lm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_serial_reminder_permission is invalid. Received: "));
                return null;
            case 161:
                if ("layout/dialog_series_book_0".equals(obj)) {
                    return new mm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_series_book is invalid. Received: "));
                return null;
            case 162:
                if ("layout/dialog_single_content_0".equals(obj)) {
                    return new nm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_single_content is invalid. Received: "));
                return null;
            case 163:
                if ("layout-land/dialog_subscribe_interest_transfer_layout_0".equals(obj)) {
                    Object[] objArrM3 = w7b.m(view, 12, null, qm2.B);
                    UserAvatarView userAvatarView = (UserAvatarView) objArrM3[7];
                    UserAvatarView userAvatarView2 = (UserAvatarView) objArrM3[3];
                    qm2 qm2Var = new qm2(null, view, userAvatarView, userAvatarView2, (TextView) objArrM3[9], (TextView) objArrM3[10], (TextView) objArrM3[1], (TextView) objArrM3[8], (TextView) objArrM3[4], (TextView) objArrM3[5], (View) objArrM3[6], (View) objArrM3[2]);
                    qm2Var.A = -1L;
                    ((LinearLayout) objArrM3[0]).setTag(null);
                    view.setTag(R.id.dataBinding, qm2Var);
                    qm2Var.k();
                    return qm2Var;
                }
                if (!"layout/dialog_subscribe_interest_transfer_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for dialog_subscribe_interest_transfer_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM4 = w7b.m(view, 12, null, pm2.B);
                UserAvatarView userAvatarView3 = (UserAvatarView) objArrM4[7];
                UserAvatarView userAvatarView4 = (UserAvatarView) objArrM4[3];
                pm2 pm2Var = new pm2(null, view, userAvatarView3, userAvatarView4, (TextView) objArrM4[9], (TextView) objArrM4[10], (TextView) objArrM4[1], (TextView) objArrM4[8], (TextView) objArrM4[4], (TextView) objArrM4[5], (View) objArrM4[6], (View) objArrM4[2]);
                pm2Var.A = -1L;
                ((LinearLayout) objArrM4[0]).setTag(null);
                view.setTag(R.id.dataBinding, pm2Var);
                pm2Var.k();
                return pm2Var;
            case 164:
                if (!"layout-land/dialog_subscribe_success_layout_0".equals(obj)) {
                    if ("layout/dialog_subscribe_success_layout_0".equals(obj)) {
                        return new sm2(view);
                    }
                    zg0.p(y02.m(obj, "The tag for dialog_subscribe_success_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM5 = w7b.m(view, 21, null, tm2.H);
                Group group = (Group) objArrM5[5];
                ImageView imageView5 = (ImageView) objArrM5[20];
                ImageView imageView6 = (ImageView) objArrM5[6];
                ImageView imageView7 = (ImageView) objArrM5[11];
                ImageView imageView8 = (ImageView) objArrM5[8];
                ImageView imageView9 = (ImageView) objArrM5[2];
                AutoPollRecyclerView autoPollRecyclerView = (AutoPollRecyclerView) objArrM5[13];
                FrameLayout frameLayout = (FrameLayout) objArrM5[0];
                tm2 tm2Var = new tm2(null, view, group, imageView5, imageView6, imageView7, imageView8, imageView9, autoPollRecyclerView, frameLayout, (TextView) objArrM5[18], (TextView) objArrM5[19], (TextView) objArrM5[10], (TextView) objArrM5[9], (TextView) objArrM5[4], (View) objArrM5[17], (View) objArrM5[16], (ConstraintLayout) objArrM5[1]);
                tm2Var.G = -1L;
                tm2Var.x.setTag(null);
                view.setTag(R.id.dataBinding, tm2Var);
                tm2Var.k();
                return tm2Var;
            case 165:
                if ("layout/dialog_target_guide_0".equals(obj)) {
                    return new um2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_target_guide is invalid. Received: "));
                return null;
            case 166:
                if ("layout/dialog_user_protocol_0".equals(obj)) {
                    return new vm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_user_protocol is invalid. Received: "));
                return null;
            case 167:
                if ("layout/dialog_victor_notice_layout_0".equals(obj)) {
                    return new wm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_victor_notice_layout is invalid. Received: "));
                return null;
            case 168:
                if ("layout/dialog_vip_benefit_layout_0".equals(obj)) {
                    return new xm2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vip_benefit_layout is invalid. Received: "));
                return null;
            case 169:
                if ("layout/dialog_vip_reward_coins_layout_0".equals(obj)) {
                    return new ym2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vip_reward_coins_layout is invalid. Received: "));
                return null;
            case 170:
                if (!"layout/dialog_vote_close_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for dialog_vote_close_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM6 = w7b.m(view, 5, null, an2.w);
                an2 an2Var = new an2(null, view, (ConstraintLayout) objArrM6[0], (AppCompatTextView) objArrM6[4], (AppCompatTextView) objArrM6[3], (AppCompatTextView) objArrM6[2], (AppCompatTextView) objArrM6[1]);
                an2Var.v = -1L;
                an2Var.q.setTag(null);
                view.setTag(R.id.dataBinding, an2Var);
                an2Var.k();
                return an2Var;
            case 171:
                if ("layout/dialog_vote_expired_layout_0".equals(obj)) {
                    return new bn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_expired_layout is invalid. Received: "));
                return null;
            case 172:
                if ("layout/dialog_vote_previous_win_top_layout_0".equals(obj)) {
                    return new cn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_previous_win_top_layout is invalid. Received: "));
                return null;
            case TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173 /* 173 */:
                if ("layout/dialog_vote_previous_wins_layout_0".equals(obj)) {
                    return new dn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_previous_wins_layout is invalid. Received: "));
                return null;
            case 174:
                if ("layout/dialog_vote_ranking_empty_layout_0".equals(obj)) {
                    return new en2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_ranking_empty_layout is invalid. Received: "));
                return null;
            case 175:
                if ("layout/dialog_vote_retention_layout_0".equals(obj)) {
                    return new fn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_retention_layout is invalid. Received: "));
                return null;
            case 176:
                if ("layout/dialog_vote_reward_web_layout_0".equals(obj)) {
                    return new gn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_reward_web_layout is invalid. Received: "));
                return null;
            case 177:
                if ("layout/dialog_vote_rule_layout_0".equals(obj)) {
                    return new hn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vote_rule_layout is invalid. Received: "));
                return null;
            case 178:
                if ("layout/dialog_vpn_forbid_0".equals(obj)) {
                    return new in2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_vpn_forbid is invalid. Received: "));
                return null;
            case 179:
                if ("layout/dialog_web_check_in_layout_0".equals(obj)) {
                    return new jn2(view);
                }
                zg0.p(y02.m(obj, "The tag for dialog_web_check_in_layout is invalid. Received: "));
                return null;
            case 180:
                if ("layout/foot_view_no_more_data_layout_0".equals(obj)) {
                    return new sv3(view);
                }
                zg0.p(y02.m(obj, "The tag for foot_view_no_more_data_layout is invalid. Received: "));
                return null;
            case 181:
                if ("layout/foot_view_no_more_data_layout_2_0".equals(obj)) {
                    return new rv3(view);
                }
                zg0.p(y02.m(obj, "The tag for foot_view_no_more_data_layout_2 is invalid. Received: "));
                return null;
            case 182:
                if ("layout/fragment_actor_detail_0".equals(obj)) {
                    return new xy3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_actor_detail is invalid. Received: "));
                return null;
            case 183:
                if ("layout/fragment_actor_series_0".equals(obj)) {
                    return new yy3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_actor_series is invalid. Received: "));
                return null;
            case 184:
                if ("layout/fragment_catalog_related_books_0".equals(obj)) {
                    return new az3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_catalog_related_books is invalid. Received: "));
                return null;
            case 185:
                if ("layout/fragment_category_filter_layout_0".equals(obj)) {
                    return new bz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_category_filter_layout is invalid. Received: "));
                return null;
            case 186:
                if ("layout/fragment_comic_book_detail_0".equals(obj)) {
                    return new cz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_comic_book_detail is invalid. Received: "));
                return null;
            case 187:
                if ("layout/fragment_comic_catalog_layout_0".equals(obj)) {
                    return new dz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_comic_catalog_layout is invalid. Received: "));
                return null;
            case 188:
                if ("layout/fragment_comic_control_panel_0".equals(obj)) {
                    return new ez3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_comic_control_panel is invalid. Received: "));
                return null;
            case PsExtractor.PRIVATE_STREAM_1 /* 189 */:
                if ("layout/fragment_delete_account_confirm_v2_0".equals(obj)) {
                    return new iz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_delete_account_confirm_v2 is invalid. Received: "));
                return null;
            case 190:
                if ("layout/fragment_delete_account_reason_v2_0".equals(obj)) {
                    return new jz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_delete_account_reason_v2 is invalid. Received: "));
                return null;
            case 191:
                if ("layout/fragment_discover_filter_ranking_0".equals(obj)) {
                    return new kz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_discover_filter_ranking is invalid. Received: "));
                return null;
            case 192:
                if ("layout/fragment_discover_filter_ranking_book_0".equals(obj)) {
                    return new lz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_discover_filter_ranking_book is invalid. Received: "));
                return null;
            case 193:
                if ("layout/fragment_discover_web_layout_0".equals(obj)) {
                    return new mz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_discover_web_layout is invalid. Received: "));
                return null;
            case 194:
                if ("layout/fragment_earn_rewards_web_0".equals(obj)) {
                    return new nz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_earn_rewards_web is invalid. Received: "));
                return null;
            case 195:
                if ("layout/fragment_episode_vote_channel_layout_0".equals(obj)) {
                    return new oz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_episode_vote_channel_layout is invalid. Received: "));
                return null;
            case 196:
                if ("layout/fragment_episode_vote_v2_layout_0".equals(obj)) {
                    return new pz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_episode_vote_v2_layout is invalid. Received: "));
                return null;
            case 197:
                if ("layout/fragment_filter_ranking_book_0".equals(obj)) {
                    return new qz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_filter_ranking_book is invalid. Received: "));
                return null;
            case 198:
                if ("layout/fragment_foryou_home_0".equals(obj)) {
                    return new rz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_foryou_home is invalid. Received: "));
                return null;
            case 199:
                if ("layout/fragment_foryou_newbook_layout_0".equals(obj)) {
                    return new sz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_foryou_newbook_layout is invalid. Received: "));
                return null;
            case 200:
                if ("layout/fragment_foryou_playlist_layout_0".equals(obj)) {
                    return new tz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_foryou_playlist_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b j(View view, int i2, Object obj) {
        int i3 = 1;
        int i4 = 0;
        Object obj2 = null;
        switch (i2) {
            case 201:
                if ("layout/fragment_hall_discover_category_book_list_v2_layout_0".equals(obj)) {
                    return new uz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_discover_category_book_list_v2_layout is invalid. Received: "));
                return null;
            case 202:
                if ("layout/fragment_hall_discover_category_layout_0".equals(obj)) {
                    return new vz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_discover_category_layout is invalid. Received: "));
                return null;
            case 203:
                if ("layout/fragment_hall_discover_category_v2_layout_0".equals(obj)) {
                    return new wz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_discover_category_v2_layout is invalid. Received: "));
                return null;
            case 204:
                if ("layout/fragment_hall_discover_content_layout_0".equals(obj)) {
                    return new xz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_discover_content_layout is invalid. Received: "));
                return null;
            case 205:
                if (!"layout/fragment_hall_discover_first_channel_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for fragment_hall_discover_first_channel is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 11, null, yz3.C);
                yz3 yz3Var = new yz3(null, view, (ConstraintLayout) objArrM[2], new geb((ViewStub) objArrM[10]), (LottieAnimationView) objArrM[9], (FrameLayout) objArrM[0], (VerticalScrollSearchView) objArrM[5], (XSlidingTabLayout3) objArrM[6], (XSlidingTabLayout3) objArrM[7], (ConstraintLayout) objArrM[4], (View) objArrM[1], (ViewPager2) objArrM[3], (View) objArrM[8]);
                yz3Var.B = -1L;
                yz3Var.r.c = yz3Var;
                yz3Var.t.setTag(null);
                yz3Var.y.setTag(null);
                view.setTag(R.id.dataBinding, yz3Var);
                yz3Var.k();
                return yz3Var;
            case 206:
                if ("layout/fragment_hall_discover_second_channel_0".equals(obj)) {
                    return new zz3(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_discover_second_channel is invalid. Received: "));
                return null;
            case 207:
                if ("layout/fragment_hall_discover_series_combine_layout_0".equals(obj)) {
                    return new a04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_discover_series_combine_layout is invalid. Received: "));
                return null;
            case 208:
                if ("layout/fragment_hall_foryou_channel_layout_0".equals(obj)) {
                    return new b04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_foryou_channel_layout is invalid. Received: "));
                return null;
            case 209:
                if ("layout/fragment_hall_foryou_new_0".equals(obj)) {
                    return new c04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_hall_foryou_new is invalid. Received: "));
                return null;
            case 210:
                if ("layout/fragment_history_0".equals(obj)) {
                    return new d04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_history is invalid. Received: "));
                return null;
            case LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE:
                if ("layout/fragment_history_new_layout_0".equals(obj)) {
                    return new e04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_history_new_layout is invalid. Received: "));
                return null;
            case 212:
                if ("layout/fragment_interact_player_options_0".equals(obj)) {
                    return new g04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_interact_player_options is invalid. Received: "));
                return null;
            case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                if ("layout/fragment_library_0".equals(obj)) {
                    return new h04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_library is invalid. Received: "));
                return null;
            case INVALID_GZIP_BID_PAYLOAD_VALUE:
                if (!"layout/fragment_library_home_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for fragment_library_home_layout is invalid. Received: "));
                    return null;
                }
                FragmentContainerView fragmentContainerView = (FragmentContainerView) w7b.m(view, 1, null, null)[0];
                k7 k7Var = new k7(obj2, view, i4, i3);
                k7Var.r = -1L;
                fragmentContainerView.setTag(null);
                view.setTag(R.id.dataBinding, k7Var);
                k7Var.k();
                return k7Var;
            case 215:
                if ("layout/fragment_message_list_layout_0".equals(obj)) {
                    return new u04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_message_list_layout is invalid. Received: "));
                return null;
            case 216:
                if ("layout/fragment_my_coupons_layout_0".equals(obj)) {
                    return new v04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_my_coupons_layout is invalid. Received: "));
                return null;
            case 217:
                if ("layout/fragment_my_list_books_0".equals(obj)) {
                    return new w04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_my_list_books is invalid. Received: "));
                return null;
            case 218:
                if ("layout/fragment_my_list_layout_0".equals(obj)) {
                    return new x04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_my_list_layout is invalid. Received: "));
                return null;
            case MRAID_JS_COPY_FAILED_VALUE:
                if ("layout/fragment_my_props_layout_0".equals(obj)) {
                    return new y04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_my_props_layout is invalid. Received: "));
                return null;
            case AD_RESPONSE_RETRY_AFTER_VALUE:
                if ("layout/fragment_new_history_view_all_layout_0".equals(obj)) {
                    return new z04(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_new_history_view_all_layout is invalid. Received: "));
                return null;
            case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                if ("layout/fragment_new_my_list_layout_0".equals(obj)) {
                    return new a14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_new_my_list_layout is invalid. Received: "));
                return null;
            case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                if ("layout/fragment_new_my_list_saved_layout_0".equals(obj)) {
                    return new b14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_new_my_list_saved_layout is invalid. Received: "));
                return null;
            case STALE_CACHED_RESPONSE_VALUE:
                if ("layout/fragment_new_my_list_watchlist_layout_0".equals(obj)) {
                    return new c14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_new_my_list_watchlist_layout is invalid. Received: "));
                return null;
            case 224:
                if ("layout/fragment_novel_book_detail_0".equals(obj)) {
                    return new d14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_novel_book_detail is invalid. Received: "));
                return null;
            case 225:
                if ("layout/fragment_novel_control_panel_0".equals(obj)) {
                    return new e14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_novel_control_panel is invalid. Received: "));
                return null;
            case PRIVACY_ICON_FALLBACK_ERROR_VALUE:
                if ("layout/fragment_old_store_0".equals(obj)) {
                    return new g14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_old_store is invalid. Received: "));
                return null;
            case INVALID_CSB_DATA_VALUE:
                if ("layout/fragment_player_catalog_content_0".equals(obj)) {
                    return new i14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_player_catalog_content is invalid. Received: "));
                return null;
            case 228:
                if ("layout/fragment_playing_detail_0".equals(obj)) {
                    return new j14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_playing_detail is invalid. Received: "));
                return null;
            case 229:
                if ("layout/fragment_profile_0".equals(obj)) {
                    return new k14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_profile is invalid. Received: "));
                return null;
            case 230:
                if ("layout/fragment_series_book_0".equals(obj)) {
                    return new m14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_series_book is invalid. Received: "));
                return null;
            case 231:
                if ("layout/fragment_series_secondary_list_0".equals(obj)) {
                    return new n14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_series_secondary_list is invalid. Received: "));
                return null;
            case 232:
                if ("layout/fragment_tag_recommend_0".equals(obj)) {
                    return new v14(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_tag_recommend is invalid. Received: "));
                return null;
            case 233:
                if ("layout/fragment_ugc_playlist_edit_0".equals(obj)) {
                    return new k24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_ugc_playlist_edit is invalid. Received: "));
                return null;
            case 234:
                if ("layout/fragment_ugc_remove_series_0".equals(obj)) {
                    return new l24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_ugc_remove_series is invalid. Received: "));
                return null;
            case 235:
                if ("layout/fragment_ugc_select_series_0".equals(obj)) {
                    return new m24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_ugc_select_series is invalid. Received: "));
                return null;
            case 236:
                if ("layout/fragment_ugc_select_series_book_0".equals(obj)) {
                    return new n24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_ugc_select_series_book is invalid. Received: "));
                return null;
            case 237:
                if ("layout/fragment_vote_current_ranking_layout_0".equals(obj)) {
                    return new p24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_vote_current_ranking_layout is invalid. Received: "));
                return null;
            case 238:
                if ("layout/fragment_vote_history_layout_0".equals(obj)) {
                    return new q24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_vote_history_layout is invalid. Received: "));
                return null;
            case 239:
                if ("layout/fragment_vote_previous_win_layout_0".equals(obj)) {
                    return new r24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_vote_previous_win_layout is invalid. Received: "));
                return null;
            case PsExtractor.VIDEO_STREAM_MASK /* 240 */:
                if ("layout/fragment_web_layout_0".equals(obj)) {
                    return new s24(view);
                }
                zg0.p(y02.m(obj, "The tag for fragment_web_layout is invalid. Received: "));
                return null;
            case 241:
                if (!"layout/fragment_wrapper_earn_rewards_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for fragment_wrapper_earn_rewards_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 2, null, t24.r);
                t24 t24Var = new t24(view, 0, null);
                t24Var.q = -1L;
                ((ConstraintLayout) objArrM2[0]).setTag(null);
                view.setTag(R.id.dataBinding, t24Var);
                t24Var.k();
                return t24Var;
            case 242:
                if ("layout/include_layout_level_tag_0".equals(obj)) {
                    return new pw4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_layout_level_tag is invalid. Received: "));
                return null;
            case 243:
                if ("layout/include_layout_player_control_0".equals(obj)) {
                    return new qw4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_layout_player_control is invalid. Received: "));
                return null;
            case 244:
                if ("layout/include_layout_player_control_foryou_0".equals(obj)) {
                    return new rw4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_layout_player_control_foryou is invalid. Received: "));
                return null;
            case 245:
                if ("layout/include_statusbar_space_0".equals(obj)) {
                    return new tw4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_statusbar_space is invalid. Received: "));
                return null;
            case 246:
                if ("layout/include_title_playing_detail_0".equals(obj)) {
                    return new vw4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_title_playing_detail is invalid. Received: "));
                return null;
            case 247:
                if ("layout/include_title_transparent_background_bar_0".equals(obj)) {
                    return new ww4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_title_transparent_background_bar is invalid. Received: "));
                return null;
            case 248:
                if ("layout/include_title_vote_ranking_0".equals(obj)) {
                    return new xw4(view);
                }
                zg0.p(y02.m(obj, "The tag for include_title_vote_ranking is invalid. Received: "));
                return null;
            case 249:
                if ("layout/interact_play_guide_0".equals(obj)) {
                    return new y15(view);
                }
                zg0.p(y02.m(obj, "The tag for interact_play_guide is invalid. Received: "));
                return null;
            case 250:
                if ("layout/interact_player_activity_layout_0".equals(obj)) {
                    return new d25(view);
                }
                zg0.p(y02.m(obj, "The tag for interact_player_activity_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b k(View view, int i2, Object obj) {
        int i3 = 2;
        int i4 = 0;
        Object obj2 = null;
        switch (i2) {
            case 251:
                if ("layout/interact_player_view_layout_0".equals(obj)) {
                    return new r25(view);
                }
                zg0.p(y02.m(obj, "The tag for interact_player_view_layout is invalid. Received: "));
                return null;
            case 252:
                if ("layout/item_about_us_option_layout_0".equals(obj)) {
                    return new x55(view);
                }
                zg0.p(y02.m(obj, "The tag for item_about_us_option_layout is invalid. Received: "));
                return null;
            case 253:
                if ("layout/item_actor_ranking_0".equals(obj)) {
                    return new y55(view);
                }
                zg0.p(y02.m(obj, "The tag for item_actor_ranking is invalid. Received: "));
                return null;
            case 254:
                if ("layout/item_ad_vip_subscribe_card_0".equals(obj)) {
                    return new z55(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ad_vip_subscribe_card is invalid. Received: "));
                return null;
            case 255:
                if ("layout/item_ad_vip_upgrade_option_0".equals(obj)) {
                    return new a65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ad_vip_upgrade_option is invalid. Received: "));
                return null;
            case 256:
                if ("layout/item_app_task_daily_claim_view_0".equals(obj)) {
                    return new b65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_app_task_daily_claim_view is invalid. Received: "));
                return null;
            case 257:
                if ("layout/item_app_task_desc_img_view_0".equals(obj)) {
                    return new c65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_app_task_desc_img_view is invalid. Received: "));
                return null;
            case 258:
                if ("layout/item_app_task_more_game_view_0".equals(obj)) {
                    return new d65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_app_task_more_game_view is invalid. Received: "));
                return null;
            case 259:
                if ("layout/item_auto_unlock_setting_0".equals(obj)) {
                    return new e65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_auto_unlock_setting is invalid. Received: "));
                return null;
            case 260:
                if ("layout/item_banner_layout_0".equals(obj)) {
                    return new h65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_banner_layout is invalid. Received: "));
                return null;
            case 261:
                if ("layout/item_banner_layout3_0".equals(obj)) {
                    return new f65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_banner_layout3 is invalid. Received: "));
                return null;
            case 262:
                if ("layout/item_banner_layout4_0".equals(obj)) {
                    return new g65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_banner_layout4 is invalid. Received: "));
                return null;
            case 263:
                if ("layout/item_banner_pad_layout3_0".equals(obj)) {
                    return new i65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_banner_pad_layout3 is invalid. Received: "));
                return null;
            case 264:
                if ("layout/item_bill_record_filter_item_layout_0".equals(obj)) {
                    return new j65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bill_record_filter_item_layout is invalid. Received: "));
                return null;
            case 265:
                if ("layout/item_bill_record_filter_option_layout_0".equals(obj)) {
                    return new k65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bill_record_filter_option_layout is invalid. Received: "));
                return null;
            case 266:
                if ("layout/item_bill_record_first_content_0".equals(obj)) {
                    return new l65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bill_record_first_content is invalid. Received: "));
                return null;
            case 267:
                if ("layout/item_bill_record_last_content_0".equals(obj)) {
                    return new m65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bill_record_last_content is invalid. Received: "));
                return null;
            case 268:
                if ("layout/item_bill_record_middle_content_0".equals(obj)) {
                    return new n65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bill_record_middle_content is invalid. Received: "));
                return null;
            case 269:
                if ("layout/item_bill_record_title_layout_0".equals(obj)) {
                    return new o65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bill_record_title_layout is invalid. Received: "));
                return null;
            case 270:
                if ("layout/item_bonus_record_layout_0".equals(obj)) {
                    return new p65(0, view);
                }
                zg0.p(y02.m(obj, "The tag for item_bonus_record_layout is invalid. Received: "));
                return null;
            case 271:
                if ("layout/item_bonus_validity_record_layout_0".equals(obj)) {
                    return new q65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_bonus_validity_record_layout is invalid. Received: "));
                return null;
            case 272:
                if ("layout/item_book_detail_actor_layout_0".equals(obj)) {
                    return new r65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_book_detail_actor_layout is invalid. Received: "));
                return null;
            case 273:
                if ("layout/item_book_detail_common_tag_layout_0".equals(obj)) {
                    return new s65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_book_detail_common_tag_layout is invalid. Received: "));
                return null;
            case TiffUtil.TIFF_TAG_ORIENTATION /* 274 */:
                if ("layout/item_book_detail_common_title_layout_0".equals(obj)) {
                    return new t65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_book_detail_common_title_layout is invalid. Received: "));
                return null;
            case 275:
                if ("layout/item_book_detail_recommend_book_layout_0".equals(obj)) {
                    return new u65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_book_detail_recommend_book_layout is invalid. Received: "));
                return null;
            case 276:
                if ("layout/item_business_button_layout_0".equals(obj)) {
                    return new v65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_business_button_layout is invalid. Received: "));
                return null;
            case 277:
                if (!"layout/item_cast_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_cast is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 4, null, x65.u);
                x65 x65Var = new x65(null, view, (ImageView) objArrM[3], (UserAvatarView) objArrM[1], (AppCompatTextView) objArrM[2]);
                x65Var.t = -1L;
                ((ConstraintLayout) objArrM[0]).setTag(null);
                view.setTag(R.id.dataBinding, x65Var);
                x65Var.k();
                return x65Var;
            case 278:
                if ("layout/item_catalog_chapter_0".equals(obj)) {
                    return new y65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_catalog_chapter is invalid. Received: "));
                return null;
            case 279:
                if ("layout/item_catalog_group_name_0".equals(obj)) {
                    return new z65(view);
                }
                zg0.p(y02.m(obj, "The tag for item_catalog_group_name is invalid. Received: "));
                return null;
            case 280:
                if ("layout/item_catalog_related_book_0".equals(obj)) {
                    return new a75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_catalog_related_book is invalid. Received: "));
                return null;
            case 281:
                if ("layout/item_category_group_expand_v2_view_0".equals(obj)) {
                    return new b75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_category_group_expand_v2_view is invalid. Received: "));
                return null;
            case 282:
                if ("layout/item_category_group_expand_view_0".equals(obj)) {
                    return new c75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_category_group_expand_view is invalid. Received: "));
                return null;
            case 283:
                if ("layout/item_category_group_v2_view_0".equals(obj)) {
                    return new d75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_category_group_v2_view is invalid. Received: "));
                return null;
            case 284:
                if ("layout/item_category_group_view_0".equals(obj)) {
                    return new e75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_category_group_view is invalid. Received: "));
                return null;
            case 285:
                if (!"layout/item_category_v2_view_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_category_v2_view is invalid. Received: "));
                    return null;
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) w7b.m(view, 1, null, null)[0];
                k7 k7Var = new k7(obj2, view, i4, i3);
                k7Var.r = -1L;
                appCompatTextView.setTag(null);
                view.setTag(R.id.dataBinding, k7Var);
                k7Var.k();
                return k7Var;
            case 286:
                if ("layout/item_category_view_0".equals(obj)) {
                    return new f75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_category_view is invalid. Received: "));
                return null;
            case MBSupportMuteAdType.INTERSTITIAL_VIDEO /* 287 */:
                if ("layout/item_comic_book_chapter_layout_0".equals(obj)) {
                    return new g75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_comic_book_chapter_layout is invalid. Received: "));
                return null;
            case 288:
                if ("layout/item_comic_book_detail_catalog_entry_layout_0".equals(obj)) {
                    return new h75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_comic_book_detail_catalog_entry_layout is invalid. Received: "));
                return null;
            case 289:
                if ("layout/item_comic_book_detail_head_layout_0".equals(obj)) {
                    return new i75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_comic_book_detail_head_layout is invalid. Received: "));
                return null;
            case 290:
                if ("layout/item_comic_unlock_panel_0".equals(obj)) {
                    return new k75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_comic_unlock_panel is invalid. Received: "));
                return null;
            case 291:
                if ("layout/item_common_login_channel_layout_0".equals(obj)) {
                    return new l75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_common_login_channel_layout is invalid. Received: "));
                return null;
            case 292:
                if ("layout/item_coupon_0".equals(obj)) {
                    return new m75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_coupon is invalid. Received: "));
                return null;
            case 293:
                if ("layout/item_delete_account_balance_0".equals(obj)) {
                    return new o75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_balance is invalid. Received: "));
                return null;
            case 294:
                if ("layout/item_delete_account_confirm_header_v2_0".equals(obj)) {
                    return new p75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_confirm_header_v2 is invalid. Received: "));
                return null;
            case 295:
                if ("layout/item_delete_account_confirm_info_v2_0".equals(obj)) {
                    return new q75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_confirm_info_v2 is invalid. Received: "));
                return null;
            case 296:
                if ("layout/item_delete_account_confirm_wallet_v2_0".equals(obj)) {
                    return new r75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_confirm_wallet_v2 is invalid. Received: "));
                return null;
            case 297:
                if ("layout/item_delete_account_des_layout_0".equals(obj)) {
                    return new s75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_des_layout is invalid. Received: "));
                return null;
            case 298:
                if ("layout/item_delete_account_other_reason_v2_0".equals(obj)) {
                    return new t75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_other_reason_v2 is invalid. Received: "));
                return null;
            case 299:
                if ("layout/item_delete_account_reason_v2_0".equals(obj)) {
                    return new u75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_reason_v2 is invalid. Received: "));
                return null;
            case 300:
                if ("layout/item_delete_account_vip_0".equals(obj)) {
                    return new v75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_delete_account_vip is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b l(View view, int i2, Object obj) {
        int i3 = 3;
        int i4 = 4;
        int i5 = 0;
        Object obj2 = null;
        switch (i2) {
            case MRAID_ERROR_VALUE:
                if ("layout/item_discover_base_grid_item_layout_0".equals(obj)) {
                    return new w75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_base_grid_item_layout is invalid. Received: "));
                return null;
            case INVALID_IFA_STATUS_VALUE:
                if ("layout/item_discover_best_item_layout_0".equals(obj)) {
                    return new x75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_best_item_layout is invalid. Received: "));
                return null;
            case 303:
                if ("layout/item_discover_filter_layout_0".equals(obj)) {
                    return new y75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_filter_layout is invalid. Received: "));
                return null;
            case AD_EXPIRED_VALUE:
                if ("layout/item_discover_second_tab_layout_0".equals(obj)) {
                    return new z75(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_second_tab_layout is invalid. Received: "));
                return null;
            case MRAID_BRIDGE_ERROR_VALUE:
                if ("layout/item_discover_second_tab_v2_layout_0".equals(obj)) {
                    return new a85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_second_tab_v2_layout is invalid. Received: "));
                return null;
            case 306:
                if ("layout/item_discover_sort_option_layout_0".equals(obj)) {
                    return new b85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_sort_option_layout is invalid. Received: "));
                return null;
            case 307:
                if ("layout/item_discover_staggered_actor_ranking_0".equals(obj)) {
                    return new c85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_actor_ranking is invalid. Received: "));
                return null;
            case 308:
                if ("layout/item_discover_staggered_actor_ranking_child_0".equals(obj)) {
                    return new d85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_actor_ranking_child is invalid. Received: "));
                return null;
            case ASSET_FAILED_TO_DELETE_VALUE:
                if ("layout/item_discover_staggered_grid_ranking_child_v2_layout_0".equals(obj)) {
                    return new e85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_ranking_child_v2_layout is invalid. Received: "));
                return null;
            case AD_HTML_FAILED_TO_LOAD_VALUE:
                if ("layout/item_discover_staggered_grid_ranking_v2_layout_0".equals(obj)) {
                    return new f85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_ranking_v2_layout is invalid. Received: "));
                return null;
            case MRAID_JS_CALL_EMPTY_VALUE:
                if ("layout/item_discover_staggered_grid_recommend_layout_0".equals(obj)) {
                    return new g85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_recommend_layout is invalid. Received: "));
                return null;
            case DEEPLINK_OPEN_FAILED_VALUE:
                if ("layout/item_discover_staggered_grid_recommend_v2_layout_0".equals(obj)) {
                    return new h85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_recommend_v2_layout is invalid. Received: "));
                return null;
            case EVALUATE_JAVASCRIPT_FAILED_VALUE:
                if ("layout/item_discover_staggered_grid_series_book_child_layout_0".equals(obj)) {
                    return new i85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_series_book_child_layout is invalid. Received: "));
                return null;
            case LINK_COMMAND_OPEN_FAILED_VALUE:
                if ("layout/item_discover_staggered_grid_series_book_list_layout_0".equals(obj)) {
                    return new j85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_series_book_list_layout is invalid. Received: "));
                return null;
            case JSON_PARAMS_ENCODE_ERROR_VALUE:
                if ("layout/item_discover_staggered_grid_series_child_v2_layout_0".equals(obj)) {
                    return new k85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_series_child_v2_layout is invalid. Received: "));
                return null;
            case GENERATE_JSON_DATA_ERROR_VALUE:
                if ("layout/item_discover_staggered_grid_series_list_item_layout_0".equals(obj)) {
                    return new l85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_series_list_item_layout is invalid. Received: "));
                return null;
            case AD_CLOSED_TEMPLATE_ERROR_VALUE:
                if ("layout/item_discover_staggered_grid_series_list_v2_layout_0".equals(obj)) {
                    return new m85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_series_list_v2_layout is invalid. Received: "));
                return null;
            case AD_CLOSED_MISSING_HEARTBEAT_VALUE:
                if ("layout/item_discover_staggered_grid_tag_child_v2_layout_0".equals(obj)) {
                    return new n85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_tag_child_v2_layout is invalid. Received: "));
                return null;
            case SILENT_MODE_MONITOR_ERROR_VALUE:
                if ("layout/item_discover_staggered_grid_tag_v2_layout_0".equals(obj)) {
                    return new o85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_grid_tag_v2_layout is invalid. Received: "));
                return null;
            case WEBVIEW_ERROR_VALUE:
                if ("layout/item_discover_staggered_plant_grass_series_cover_layout_0".equals(obj)) {
                    return new p85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_plant_grass_series_cover_layout is invalid. Received: "));
                return null;
            case BLACK_SCREEN_DETECTION_ERROR_VALUE:
                if ("layout/item_discover_staggered_plant_grass_series_layout_0".equals(obj)) {
                    return new q85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_plant_grass_series_layout is invalid. Received: "));
                return null;
            case MRAID_UNRECOGNIZED_COMMAND_VALUE:
                if ("layout/item_discover_staggered_plant_grass_series_v2_layout_0".equals(obj)) {
                    return new r85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_plant_grass_series_v2_layout is invalid. Received: "));
                return null;
            case 323:
                if ("layout/item_discover_staggered_preference_card_0".equals(obj)) {
                    return new s85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_preference_card is invalid. Received: "));
                return null;
            case 324:
                if ("layout/item_discover_staggered_preference_card_v2_0".equals(obj)) {
                    return new t85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_discover_staggered_preference_card_v2 is invalid. Received: "));
                return null;
            case 325:
                if ("layout/item_filter_ranking_book_layout_0".equals(obj)) {
                    return new u85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_filter_ranking_book_layout is invalid. Received: "));
                return null;
            case 326:
                if ("layout/item_filter_tag_book_layout_0".equals(obj)) {
                    return new v85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_filter_tag_book_layout is invalid. Received: "));
                return null;
            case 327:
                if ("layout/item_filter_tag_book_v2_layout_0".equals(obj)) {
                    return new w85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_filter_tag_book_v2_layout is invalid. Received: "));
                return null;
            case 328:
                if ("layout/item_foryou_newbook_theme_0".equals(obj)) {
                    return new y85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_foryou_newbook_theme is invalid. Received: "));
                return null;
            case 329:
                if ("layout/item_foryou_preference_card_0".equals(obj)) {
                    return new z85(view);
                }
                zg0.p(y02.m(obj, "The tag for item_foryou_preference_card is invalid. Received: "));
                return null;
            case 330:
                if ("layout/item_hall_banner_new_layout2_0".equals(obj)) {
                    return new a95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_banner_new_layout2 is invalid. Received: "));
                return null;
            case 331:
                if ("layout/item_hall_banner_new_layout3_0".equals(obj)) {
                    return new b95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_banner_new_layout3 is invalid. Received: "));
                return null;
            case 332:
                if ("layout/item_hall_banner_new_layout4_0".equals(obj)) {
                    return new c95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_banner_new_layout4 is invalid. Received: "));
                return null;
            case 333:
                if (!"layout/item_hall_base_book_v2_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_hall_base_book_v2_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 1, null, null);
                k7 k7Var = new k7(obj2, view, i5, i3);
                k7Var.r = -1L;
                ((BookCoverView) objArrM[0]).setTag(null);
                view.setTag(R.id.dataBinding, k7Var);
                k7Var.k();
                return k7Var;
            case 334:
                if ("layout/item_hall_base_type_small_layout_0".equals(obj)) {
                    return new d95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_base_type_small_layout is invalid. Received: "));
                return null;
            case 335:
                if ("layout/item_hall_base_view_all_v2_0".equals(obj)) {
                    return new e95(0, view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_base_view_all_v2 is invalid. Received: "));
                return null;
            case 336:
                if ("layout/item_hall_grid_type_layout_0".equals(obj)) {
                    return new h95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_grid_type_layout is invalid. Received: "));
                return null;
            case 337:
                if ("layout/item_hall_grid_type_layout_new_0".equals(obj)) {
                    return new i95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_grid_type_layout_new is invalid. Received: "));
                return null;
            case 338:
                if ("layout/item_hall_grid_type_layout_v2_0".equals(obj)) {
                    return new j95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_grid_type_layout_v2 is invalid. Received: "));
                return null;
            case 339:
                if ("layout/item_hall_grid_type_small_layout_0".equals(obj)) {
                    return new k95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_grid_type_small_layout is invalid. Received: "));
                return null;
            case 340:
                if ("layout/item_hall_plant_grass_series_list_child_layout_0".equals(obj)) {
                    return new l95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_plant_grass_series_list_child_layout is invalid. Received: "));
                return null;
            case 341:
                if ("layout/item_hall_rank_type_small_layout_0".equals(obj)) {
                    return new m95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_rank_type_small_layout is invalid. Received: "));
                return null;
            case 342:
                if ("layout/item_hall_today_update_book_layout_0".equals(obj)) {
                    return new n95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_today_update_book_layout is invalid. Received: "));
                return null;
            case 343:
                if (!"layout/item_hall_today_update_book_v2_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_hall_today_update_book_v2_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 1, null, null);
                k7 k7Var2 = new k7(obj2, view, i5, i4);
                k7Var2.r = -1L;
                ((BookCoverView) objArrM2[0]).setTag(null);
                view.setTag(R.id.dataBinding, k7Var2);
                k7Var2.k();
                return k7Var2;
            case 344:
                if ("layout/item_hall_today_update_view_all_v2_0".equals(obj)) {
                    return new e95(1, view);
                }
                zg0.p(y02.m(obj, "The tag for item_hall_today_update_view_all_v2 is invalid. Received: "));
                return null;
            case 345:
                if (!"layout/item_hall_trailer_type_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_hall_trailer_type_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM3 = w7b.m(view, 10, null, p95.B);
                BookMarkView bookMarkView = (BookMarkView) objArrM3[2];
                FrameLayout frameLayout = (FrameLayout) objArrM3[8];
                p95 p95Var = new p95(null, view, bookMarkView, frameLayout, (RoundImageView) objArrM3[1], (View) objArrM3[6], (TextView) objArrM3[3], (TextView) objArrM3[5], (TextBannerView) objArrM3[9], (View) objArrM3[7]);
                p95Var.A = -1L;
                p95Var.q.setTag(null);
                p95Var.s.setTag(null);
                ((ConstraintLayout) objArrM3[0]).setTag(null);
                p95Var.u.setTag(null);
                view.setTag(R.id.dataBinding, p95Var);
                p95Var.k();
                return p95Var;
            case 346:
                if ("layout/item_have_vip_benefits_list_layout_0".equals(obj)) {
                    return new q95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_have_vip_benefits_list_layout is invalid. Received: "));
                return null;
            case 347:
                if ("layout/item_have_vip_interest_content_layout_0".equals(obj)) {
                    return new r95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_have_vip_interest_content_layout is invalid. Received: "));
                return null;
            case 348:
                if ("layout/item_interact_player_option_0".equals(obj)) {
                    return new s95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_interact_player_option is invalid. Received: "));
                return null;
            case 349:
                if ("layout/item_interactive_list_layout_0".equals(obj)) {
                    return new t95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_interactive_list_layout is invalid. Received: "));
                return null;
            case 350:
                if ("layout/item_ko_level_tag_icon_layout_0".equals(obj)) {
                    return new u95(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ko_level_tag_icon_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b m(View view, int i2, Object obj) {
        switch (i2) {
            case TTAdConstant.MATE_IS_NULL_CODE /* 401 */:
                if ("layout/item_new_my_list_title_layout_0".equals(obj)) {
                    return new pb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_new_my_list_title_layout is invalid. Received: "));
                return null;
            case TTAdConstant.AD_ID_IS_NULL_CODE /* 402 */:
                if ("layout/item_new_my_list_view_all_0".equals(obj)) {
                    return new qb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_new_my_list_view_all is invalid. Received: "));
                return null;
            case TTAdConstant.DEEPLINK_UNAVAILABLE_CODE /* 403 */:
                if ("layout/item_new_my_list_watchlist_edit_layout_0".equals(obj)) {
                    return new rb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_new_my_list_watchlist_edit_layout is invalid. Received: "));
                return null;
            case 404:
                if ("layout/item_novel_book_chapter_layout_0".equals(obj)) {
                    return new sb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_novel_book_chapter_layout is invalid. Received: "));
                return null;
            case TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE /* 405 */:
                if ("layout/item_novel_book_detail_catalog_entry_layout_0".equals(obj)) {
                    return new tb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_novel_book_detail_catalog_entry_layout is invalid. Received: "));
                return null;
            case TTAdConstant.LANDING_PAGE_TYPE_CODE /* 406 */:
                if ("layout/item_novel_book_detail_head_layout_0".equals(obj)) {
                    return new ub5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_novel_book_detail_head_layout is invalid. Received: "));
                return null;
            case TTAdConstant.DOWNLOAD_APP_INFO_CODE /* 407 */:
                if ("layout/item_novel_unlock_panel_0".equals(obj)) {
                    return new xb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_novel_unlock_panel is invalid. Received: "));
                return null;
            case TTAdConstant.DOWNLOAD_URL_CODE /* 408 */:
                if ("layout/item_other_login_channel_layout_0".equals(obj)) {
                    return new yb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_other_login_channel_layout is invalid. Received: "));
                return null;
            case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                if ("layout/item_pay_record_layout_0".equals(obj)) {
                    return new p65(1, view);
                }
                zg0.p(y02.m(obj, "The tag for item_pay_record_layout is invalid. Received: "));
                return null;
            case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                if ("layout/item_payment_button_layout_0".equals(obj)) {
                    return new zb5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_payment_button_layout is invalid. Received: "));
                return null;
            case TTAdConstant.IMAGE_CODE /* 411 */:
                if ("layout/item_paywall_iap_card_style3_0".equals(obj)) {
                    return new ac5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_paywall_iap_card_style3 is invalid. Received: "));
                return null;
            case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                if ("layout/item_paywall_vip_card_style3_0".equals(obj)) {
                    return new bc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_paywall_vip_card_style3 is invalid. Received: "));
                return null;
            case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                if ("layout/item_phone_country_region_0".equals(obj)) {
                    return new cc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_phone_country_region is invalid. Received: "));
                return null;
            case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                if ("layout/item_plant_grass_series_combine_book_layout_0".equals(obj)) {
                    return new dc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_plant_grass_series_combine_book_layout is invalid. Received: "));
                return null;
            case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                if ("layout/item_plant_grass_series_detail_book_0".equals(obj)) {
                    return new ec5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_plant_grass_series_detail_book is invalid. Received: "));
                return null;
            case TTAdConstant.PACKAGE_NAME_CODE /* 416 */:
                if ("layout/item_plant_grass_series_detail_header_0".equals(obj)) {
                    return new fc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_plant_grass_series_detail_header is invalid. Received: "));
                return null;
            case TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME /* 417 */:
                if ("layout/item_play_exit_recommend_v3_0".equals(obj)) {
                    return new gc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_play_exit_recommend_v3 is invalid. Received: "));
                return null;
            case TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE /* 418 */:
                if ("layout/item_play_history_0".equals(obj)) {
                    return new hc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_play_history is invalid. Received: "));
                return null;
            case 419:
                if ("layout/item_player_iaa_unlock_panel_ad_layout_0".equals(obj)) {
                    return new ic5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_player_iaa_unlock_panel_ad_layout is invalid. Received: "));
                return null;
            case 420:
                if ("layout/item_player_iaa_unlock_panel_vip_child_layout_0".equals(obj)) {
                    return new jc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_player_iaa_unlock_panel_vip_child_layout is invalid. Received: "));
                return null;
            case 421:
                if ("layout/item_player_iaa_unlock_panel_vip_group_layout_0".equals(obj)) {
                    return new kc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_player_iaa_unlock_panel_vip_group_layout is invalid. Received: "));
                return null;
            case 422:
                if ("layout/item_player_speed_option_layout_0".equals(obj)) {
                    return new lc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_player_speed_option_layout is invalid. Received: "));
                return null;
            case 423:
                if ("layout/item_player_subtitle_option_layout_0".equals(obj)) {
                    return new mc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_player_subtitle_option_layout is invalid. Received: "));
                return null;
            case 424:
                if ("layout/item_playing_detail_banner_0".equals(obj)) {
                    return new nc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_banner is invalid. Received: "));
                return null;
            case 425:
                if ("layout/item_playing_detail_book_0".equals(obj)) {
                    return new oc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_book is invalid. Received: "));
                return null;
            case 426:
                if ("layout/item_playing_detail_book_v2_0".equals(obj)) {
                    return new pc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_book_v2 is invalid. Received: "));
                return null;
            case 427:
                if ("layout/item_playing_detail_des_0".equals(obj)) {
                    return new qc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_des is invalid. Received: "));
                return null;
            case 428:
                if ("layout/item_playing_detail_more_0".equals(obj)) {
                    return new rc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_more is invalid. Received: "));
                return null;
            case CommonGatewayClient.CODE_TOO_MANY_REQUESTS /* 429 */:
                if ("layout/item_playing_detail_related_book_0".equals(obj)) {
                    return new sc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_related_book is invalid. Received: "));
                return null;
            case 430:
                if ("layout/item_playing_detail_related_book_title_0".equals(obj)) {
                    return new tc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_related_book_title is invalid. Received: "));
                return null;
            case 431:
                if (!"layout/item_playing_detail_samecast_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_playing_detail_samecast is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 7, null, vc5.x);
                vc5 vc5Var = new vc5(null, view, (AppCompatTextView) objArrM[5], (View) objArrM[3], (UserAvatarView) objArrM[1], (RecyclerViewAtViewPager2) objArrM[6], (AppCompatTextView) objArrM[2], (TextView) objArrM[4]);
                vc5Var.w = -1L;
                ((ConstraintLayout) objArrM[0]).setTag(null);
                view.setTag(R.id.dataBinding, vc5Var);
                vc5Var.k();
                return vc5Var;
            case 432:
                if (!"layout/item_playing_detail_samecast_v2_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_playing_detail_samecast_v2 is invalid. Received: "));
                    return null;
                }
                Object[] objArrM2 = w7b.m(view, 7, null, xc5.w);
                AppCompatTextView appCompatTextView = (AppCompatTextView) objArrM2[5];
                xc5 xc5Var = new xc5(null, view, appCompatTextView, (UserAvatarView) objArrM2[1], (RecyclerViewAtViewPager2) objArrM2[6], (AppCompatTextView) objArrM2[2], (AppCompatTextView) objArrM2[4]);
                xc5Var.v = -1L;
                ((ConstraintLayout) objArrM2[0]).setTag(null);
                view.setTag(R.id.dataBinding, xc5Var);
                xc5Var.k();
                return xc5Var;
            case 433:
                if ("layout/item_playing_detail_series_book_0".equals(obj)) {
                    return new zc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_series_book is invalid. Received: "));
                return null;
            case 434:
                if ("layout/item_playing_detail_series_book_all_0".equals(obj)) {
                    return new yc5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_playing_detail_series_book_all is invalid. Received: "));
                return null;
            case 435:
                if ("layout/item_preference_header_0".equals(obj)) {
                    return new ad5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_preference_header is invalid. Received: "));
                return null;
            case 436:
                if ("layout/item_preference_tag_0".equals(obj)) {
                    return new bd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_preference_tag is invalid. Received: "));
                return null;
            case 437:
                if ("layout/item_preference_title_0".equals(obj)) {
                    return new cd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_preference_title is invalid. Received: "));
                return null;
            case 438:
                if ("layout/item_privacy_settings_detail_0".equals(obj)) {
                    return new dd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_privacy_settings_detail is invalid. Received: "));
                return null;
            case 439:
                if (!"layout/item_profile_list_entry_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_profile_list_entry is invalid. Received: "));
                    return null;
                }
                Object[] objArrM3 = w7b.m(view, 8, null, fd5.A);
                fd5 fd5Var = new fd5(null, view, (ImageView) objArrM3[7], (TextView) objArrM3[5], (ImageView) objArrM3[1], (View) objArrM3[6], (ConstraintLayout) objArrM3[0], (TextView) objArrM3[3], (TextView) objArrM3[2], (TextView) objArrM3[4]);
                fd5Var.z = -1L;
                fd5Var.u.setTag(null);
                view.setTag(R.id.dataBinding, fd5Var);
                fd5Var.k();
                return fd5Var;
            case 440:
                if (!"layout/item_profile_list_group_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_profile_list_group is invalid. Received: "));
                    return null;
                }
                gd5 gd5Var = new gd5(null, view, (RecyclerView) w7b.m(view, 1, null, null)[0]);
                gd5Var.r = -1L;
                gd5Var.q.setTag(null);
                view.setTag(R.id.dataBinding, gd5Var);
                gd5Var.k();
                return gd5Var;
            case 441:
                if ("layout/item_profile_vip_benefits_list_layout_0".equals(obj)) {
                    return new hd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_profile_vip_benefits_list_layout is invalid. Received: "));
                return null;
            case 442:
                if ("layout/item_props_history_layout_0".equals(obj)) {
                    return new id5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_props_history_layout is invalid. Received: "));
                return null;
            case 443:
                if ("layout/item_push_permission_layout_0".equals(obj)) {
                    return new jd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_push_permission_layout is invalid. Received: "));
                return null;
            case 444:
                if ("layout/item_recommend_layout_0".equals(obj)) {
                    return new kd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_recommend_layout is invalid. Received: "));
                return null;
            case 445:
                if ("layout/item_report_other_reason_0".equals(obj)) {
                    return new ld5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_report_other_reason is invalid. Received: "));
                return null;
            case 446:
                if ("layout/item_report_reason_0".equals(obj)) {
                    return new md5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_report_reason is invalid. Received: "));
                return null;
            case 447:
                if (!"layout/item_resume_subscription_coupon_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_resume_subscription_coupon is invalid. Received: "));
                    return null;
                }
                Object[] objArrM4 = w7b.m(view, 8, null, od5.z);
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM4[7];
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrM4[0];
                ImageView imageView = (ImageView) objArrM4[1];
                od5 od5Var = new od5(null, view, appCompatTextView2, constraintLayout, imageView, (AppCompatTextView) objArrM4[5], (AppCompatTextView) objArrM4[4], (AppCompatTextView) objArrM4[3], (AppCompatTextView) objArrM4[2]);
                od5Var.y = -1L;
                od5Var.r.setTag(null);
                view.setTag(R.id.dataBinding, od5Var);
                od5Var.k();
                return od5Var;
            case 448:
                if ("layout/item_resume_subscription_module_0".equals(obj)) {
                    return new pd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_resume_subscription_module is invalid. Received: "));
                return null;
            case 449:
                if ("layout/item_same_cast_view_all_0".equals(obj)) {
                    return new qd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_same_cast_view_all is invalid. Received: "));
                return null;
            case 450:
                if ("layout/item_same_cast_view_all_v2_0".equals(obj)) {
                    return new rd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_same_cast_view_all_v2 is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static w7b n(View view, int i2, Object obj) {
        switch (i2) {
            case 451:
                if ("layout/item_search_best_type_layout_0".equals(obj)) {
                    return new sd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_best_type_layout is invalid. Received: "));
                return null;
            case 452:
                if ("layout/item_search_book_0".equals(obj)) {
                    return new td5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_book is invalid. Received: "));
                return null;
            case 453:
                if ("layout/item_search_empty_0".equals(obj)) {
                    return new ud5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_empty is invalid. Received: "));
                return null;
            case 454:
                if (!"layout/item_search_history_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_search_history is invalid. Received: "));
                    return null;
                }
                Object[] objArrM = w7b.m(view, 7, null, wd5.x);
                wd5 wd5Var = new wd5(null, view, (TextView) objArrM[3], (TextView) objArrM[5], (ImageView) objArrM[2], (SearchHistoryFlowLayout) objArrM[6], (View) objArrM[4], (TextView) objArrM[1]);
                wd5Var.w = -1L;
                ((ConstraintLayout) objArrM[0]).setTag(null);
                view.setTag(R.id.dataBinding, wd5Var);
                wd5Var.k();
                return wd5Var;
            case 455:
                if ("layout/item_search_series_0".equals(obj)) {
                    return new yd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_series is invalid. Received: "));
                return null;
            case 456:
                if ("layout/item_search_series_book_0".equals(obj)) {
                    return new zd5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_series_book is invalid. Received: "));
                return null;
            case 457:
                if ("layout/item_search_tag_0".equals(obj)) {
                    return new ae5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_tag is invalid. Received: "));
                return null;
            case 458:
                if ("layout/item_search_title_0".equals(obj)) {
                    return new be5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_search_title is invalid. Received: "));
                return null;
            case 459:
                if ("layout/item_series_book_0".equals(obj)) {
                    return new ce5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_series_book is invalid. Received: "));
                return null;
            case 460:
                if ("layout/item_series_secondary_list_book_layout_0".equals(obj)) {
                    return new de5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_series_secondary_list_book_layout is invalid. Received: "));
                return null;
            case 461:
                if ("layout/item_series_secondary_list_book_v2_layout_0".equals(obj)) {
                    return new ee5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_series_secondary_list_book_v2_layout is invalid. Received: "));
                return null;
            case 462:
                if ("layout/item_series_vote_0".equals(obj)) {
                    return new fe5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_series_vote is invalid. Received: "));
                return null;
            case 463:
                if ("layout/item_store_banner_layout_0".equals(obj)) {
                    return new ge5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_store_banner_layout is invalid. Received: "));
                return null;
            case 464:
                if ("layout/item_store_bottom_layout_0".equals(obj)) {
                    return new he5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_store_bottom_layout is invalid. Received: "));
                return null;
            case 465:
                if ("layout/item_store_sku_title_view_0".equals(obj)) {
                    return new ie5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_store_sku_title_view is invalid. Received: "));
                return null;
            case 466:
                if ("layout/item_store_top_balance_layout_0".equals(obj)) {
                    return new je5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_store_top_balance_layout is invalid. Received: "));
                return null;
            case 467:
                if ("layout/item_store_valentine_layout_0".equals(obj)) {
                    return new ke5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_store_valentine_layout is invalid. Received: "));
                return null;
            case 468:
                if ("layout/item_subscribed_vip_interest_list_layout_0".equals(obj)) {
                    Object[] objArrM2 = w7b.m(view, 4, null, me5.u);
                    ImageView imageView = (ImageView) objArrM2[1];
                    ConstraintLayout constraintLayout = (ConstraintLayout) objArrM2[0];
                    me5 me5Var = new me5(null, view, imageView, constraintLayout, (TextView) objArrM2[2]);
                    me5Var.t = -1L;
                    me5Var.r.setTag(null);
                    view.setTag(R.id.dataBinding, me5Var);
                    me5Var.k();
                    return me5Var;
                }
                if (!"layout-land/item_subscribed_vip_interest_list_layout_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_subscribed_vip_interest_list_layout is invalid. Received: "));
                    return null;
                }
                Object[] objArrM3 = w7b.m(view, 4, null, ne5.u);
                ImageView imageView2 = (ImageView) objArrM3[1];
                ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM3[0];
                ne5 ne5Var = new ne5(null, view, imageView2, constraintLayout2, (TextView) objArrM3[2]);
                ne5Var.t = -1L;
                ne5Var.r.setTag(null);
                view.setTag(R.id.dataBinding, ne5Var);
                ne5Var.k();
                return ne5Var;
            case 469:
                if ("layout/item_tag_0".equals(obj)) {
                    return new oe5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_tag is invalid. Received: "));
                return null;
            case 470:
                if ("layout/item_test_player_view_0".equals(obj)) {
                    return new pe5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_test_player_view is invalid. Received: "));
                return null;
            case 471:
                if ("layout/item_transition_free_ad_divider_0".equals(obj)) {
                    return new xe5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_transition_free_ad_divider is invalid. Received: "));
                return null;
            case 472:
                if (!"layout/item_transition_free_expand_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_transition_free_expand is invalid. Received: "));
                    return null;
                }
                AppCompatTextView appCompatTextView = (AppCompatTextView) w7b.m(view, 1, null, null)[0];
                ye5 ye5Var = new ye5(view, 0, null);
                ye5Var.q = -1L;
                appCompatTextView.setTag(null);
                view.setTag(R.id.dataBinding, ye5Var);
                ye5Var.k();
                return ye5Var;
            case 473:
                if ("layout/item_transition_free_vip_child_layout_0".equals(obj)) {
                    return new ze5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_transition_free_vip_child_layout is invalid. Received: "));
                return null;
            case 474:
                if ("layout/item_ugc_edit_book_0".equals(obj)) {
                    return new af5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ugc_edit_book is invalid. Received: "));
                return null;
            case 475:
                if ("layout/item_ugc_edit_header_0".equals(obj)) {
                    return new bf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ugc_edit_header is invalid. Received: "));
                return null;
            case 476:
                if ("layout/item_ugc_remove_book_0".equals(obj)) {
                    return new cf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ugc_remove_book is invalid. Received: "));
                return null;
            case 477:
                if ("layout/item_ugc_select_book_0".equals(obj)) {
                    return new df5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ugc_select_book is invalid. Received: "));
                return null;
            case 478:
                if ("layout/item_ugc_selected_book_0".equals(obj)) {
                    return new ef5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_ugc_selected_book is invalid. Received: "));
                return null;
            case 479:
                if ("layout/item_unlock_buffer_buttom_0".equals(obj)) {
                    return new ff5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_unlock_buffer_buttom is invalid. Received: "));
                return null;
            case 480:
                if ("layout/item_unlock_button_layout_0".equals(obj)) {
                    return new gf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_unlock_button_layout is invalid. Received: "));
                return null;
            case 481:
                if ("layout/item_unlock_record_layout_0".equals(obj)) {
                    return new hf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_unlock_record_layout is invalid. Received: "));
                return null;
            case 482:
                j72 j72VarB = null;
                if (!"layout/item_video_card_common_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_video_card_common is invalid. Received: "));
                    return null;
                }
                Object[] objArrM4 = w7b.m(view, 8, jf5.y, jf5.z);
                AppCompatImageView appCompatImageView = (AppCompatImageView) objArrM4[3];
                Object obj2 = objArrM4[1];
                if (obj2 != null) {
                    j72VarB = j72.b((View) obj2);
                }
                jf5 jf5Var = new jf5(null, view, appCompatImageView, j72VarB, (AppCompatImageView) objArrM4[4], (FrameLayout) objArrM4[6], (LottieAnimationView) objArrM4[7], (ww4) objArrM4[2], (AppCompatTextView) objArrM4[5]);
                jf5Var.x = -1L;
                ((ConstraintLayout) objArrM4[0]).setTag(null);
                ww4 ww4Var = jf5Var.v;
                if (ww4Var != null) {
                    ww4Var.f4466i = jf5Var;
                }
                view.setTag(R.id.dataBinding, jf5Var);
                jf5Var.k();
                return jf5Var;
            case 483:
                if (!"layout/item_video_card_recommend_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_video_card_recommend is invalid. Received: "));
                    return null;
                }
                Object[] objArrM5 = w7b.m(view, 19, lf5.H, lf5.I);
                FrameLayout frameLayout = (FrameLayout) objArrM5[3];
                ImageView imageView3 = (ImageView) objArrM5[8];
                RoundImageView roundImageView = (RoundImageView) objArrM5[11];
                Object obj3 = objArrM5[1];
                j72 j72VarB2 = obj3 != null ? j72.b((View) obj3) : null;
                ImageView imageView4 = (ImageView) objArrM5[13];
                LinearLayout linearLayout = (LinearLayout) objArrM5[5];
                LinearLayout linearLayout2 = (LinearLayout) objArrM5[7];
                LinearLayout linearLayout3 = (LinearLayout) objArrM5[6];
                lf5 lf5Var = new lf5(null, view, frameLayout, imageView3, roundImageView, j72VarB2, imageView4, linearLayout, linearLayout2, linearLayout3, (FrameLayout) objArrM5[17], (LottieAnimationView) objArrM5[18], (ww4) objArrM5[2], (AppCompatTextView) objArrM5[9], (AppCompatTextView) objArrM5[10], (TextView) objArrM5[15], (TextView) objArrM5[16], (TextView) objArrM5[12]);
                lf5Var.G = -1L;
                ((ConstraintLayout) objArrM5[0]).setTag(null);
                ww4 ww4Var2 = lf5Var.A;
                if (ww4Var2 != null) {
                    ww4Var2.f4466i = lf5Var;
                }
                view.setTag(R.id.dataBinding, lf5Var);
                lf5Var.k();
                return lf5Var;
            case 484:
                if (!"layout/item_video_card_reward_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_video_card_reward is invalid. Received: "));
                    return null;
                }
                Object[] objArrM6 = w7b.m(view, 17, nf5.G, nf5.H);
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrM6[3];
                ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM6[6];
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) objArrM6[13];
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrM6[14];
                Object obj4 = objArrM6[1];
                nf5 nf5Var = new nf5(null, view, appCompatImageView2, constraintLayout3, appCompatTextView2, appCompatImageView3, obj4 != null ? j72.b((View) obj4) : null, (AppCompatImageView) objArrM6[12], (AppCompatImageView) objArrM6[9], (FrameLayout) objArrM6[15], (LottieAnimationView) objArrM6[16], (RewardVideoCardSlideItemView) objArrM6[11], (ww4) objArrM6[2], (AppCompatTextView) objArrM6[10], (AppCompatTextView) objArrM6[7], (AppCompatTextView) objArrM6[8], (View) objArrM6[4]);
                nf5Var.F = -1L;
                ((ConstraintLayout) objArrM6[0]).setTag(null);
                ww4 ww4Var3 = nf5Var.A;
                if (ww4Var3 != null) {
                    ww4Var3.f4466i = nf5Var;
                }
                view.setTag(R.id.dataBinding, nf5Var);
                nf5Var.k();
                return nf5Var;
            case 485:
                if ("layout/item_video_card_reward_slide_item_0".equals(obj)) {
                    return new of5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_video_card_reward_slide_item is invalid. Received: "));
                return null;
            case 486:
                if (!"layout/item_video_card_vip_sub_0".equals(obj)) {
                    zg0.p(y02.m(obj, "The tag for item_video_card_vip_sub is invalid. Received: "));
                    return null;
                }
                Object[] objArrM7 = w7b.m(view, 17, qf5.H, qf5.I);
                FrameLayout frameLayout2 = (FrameLayout) objArrM7[3];
                Object obj5 = objArrM7[1];
                qf5 qf5Var = new qf5(null, view, frameLayout2, obj5 != null ? j72.b((View) obj5) : null, (AppCompatImageView) objArrM7[13], (ImageView) objArrM7[4], (ImageView) objArrM7[9], (FrameLayout) objArrM7[15], (LottieAnimationView) objArrM7[16], (AutoPollRecyclerView) objArrM7[10], (ww4) objArrM7[2], (TextView) objArrM7[14], (TextView) objArrM7[8], (View) objArrM7[7], (View) objArrM7[11], (View) objArrM7[12], (View) objArrM7[6], (View) objArrM7[5]);
                qf5Var.G = -1L;
                ((ConstraintLayout) objArrM7[0]).setTag(null);
                ww4 ww4Var4 = qf5Var.y;
                if (ww4Var4 != null) {
                    ww4Var4.f4466i = qf5Var;
                }
                view.setTag(R.id.dataBinding, qf5Var);
                qf5Var.k();
                return qf5Var;
            case 487:
                if ("layout/item_video_for_you2_0".equals(obj)) {
                    return new rf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_video_for_you2 is invalid. Received: "));
                return null;
            case 488:
                if ("layout/item_view_binder_foryou_coupons_0".equals(obj)) {
                    return new sf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_view_binder_foryou_coupons is invalid. Received: "));
                return null;
            case 489:
                if ("layout/item_view_binder_foryou_newbook_0".equals(obj)) {
                    return new tf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_view_binder_foryou_newbook is invalid. Received: "));
                return null;
            case 490:
                if ("layout/item_vip_ais_activate_entry_layout_0".equals(obj)) {
                    return new uf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_ais_activate_entry_layout is invalid. Received: "));
                return null;
            case 491:
                if ("layout/item_vip_ais_expired_layout_0".equals(obj)) {
                    return new vf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_ais_expired_layout is invalid. Received: "));
                return null;
            case 492:
                if ("layout/item_vip_benefits_list_layout_0".equals(obj)) {
                    return new wf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_benefits_list_layout is invalid. Received: "));
                return null;
            case 493:
                if ("layout/item_vip_coming_soon_layout_0".equals(obj)) {
                    return new xf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_coming_soon_layout is invalid. Received: "));
                return null;
            case 494:
                if ("layout/item_vip_interest_content_layout_0".equals(obj)) {
                    return new yf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_interest_content_layout is invalid. Received: "));
                return null;
            case 495:
                if ("layout/item_vip_list_benefits_list_layout_0".equals(obj)) {
                    return new zf5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_list_benefits_list_layout is invalid. Received: "));
                return null;
            case 496:
                if ("layout/item_vip_list_benefits_list_layout_v3_0".equals(obj)) {
                    return new ag5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_list_benefits_list_layout_v3 is invalid. Received: "));
                return null;
            case 497:
                if ("layout/item_vip_main_new_vip_view_0".equals(obj)) {
                    return new bg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_main_new_vip_view is invalid. Received: "));
                return null;
            case 498:
                if ("layout/item_vip_main_paywall_view_0".equals(obj)) {
                    return new cg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_main_paywall_view is invalid. Received: "));
                return null;
            case 499:
                if ("layout/item_vip_new_benefits_layout_0".equals(obj)) {
                    return new dg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_new_benefits_layout is invalid. Received: "));
                return null;
            case 500:
                if ("layout/item_vip_paused_subscription_layout_0".equals(obj)) {
                    return new eg5(view);
                }
                zg0.p(y02.m(obj, "The tag for item_vip_paused_subscription_layout is invalid. Received: "));
                return null;
            default:
                return null;
        }
    }

    public static void o() {
        SparseIntArray sparseIntArray = a;
        sparseIntArray.put(R.layout.activity_about_us, 1);
        sparseIntArray.put(R.layout.activity_activate_vip, 2);
        sparseIntArray.put(R.layout.activity_actor_detail, 3);
        sparseIntArray.put(R.layout.activity_ad_backup_play, 4);
        sparseIntArray.put(R.layout.activity_affirm_delete_account_layout, 5);
        sparseIntArray.put(R.layout.activity_ais_change_phone_number_layout, 6);
        sparseIntArray.put(R.layout.activity_ais_double_vip_layout, 7);
        sparseIntArray.put(R.layout.activity_app_channel_layout, 8);
        sparseIntArray.put(R.layout.activity_auto_unlock_list, 9);
        sparseIntArray.put(R.layout.activity_bill_record_layout, 10);
        sparseIntArray.put(R.layout.activity_bind_email, 11);
        sparseIntArray.put(R.layout.activity_bind_email_code, 12);
        sparseIntArray.put(R.layout.activity_bind_email_success, 13);
        sparseIntArray.put(R.layout.activity_bind_email_v2, 14);
        sparseIntArray.put(R.layout.activity_bind_phone, 15);
        sparseIntArray.put(R.layout.activity_bonus_validity_record, 16);
        sparseIntArray.put(R.layout.activity_category_filter, 17);
        sparseIntArray.put(R.layout.activity_delete_account_layout, 18);
        sparseIntArray.put(R.layout.activity_delete_account_v2, 19);
        sparseIntArray.put(R.layout.activity_download_layout, 20);
        sparseIntArray.put(R.layout.activity_earn_rewards, 21);
        sparseIntArray.put(R.layout.activity_email_binding_account, 22);
        sparseIntArray.put(R.layout.activity_email_code_layout, 23);
        sparseIntArray.put(R.layout.activity_email_code_verify, 24);
        sparseIntArray.put(R.layout.activity_email_login, 25);
        sparseIntArray.put(R.layout.activity_email_login_v2, 26);
        sparseIntArray.put(R.layout.activity_email_operate_success, 27);
        sparseIntArray.put(R.layout.activity_email_password_setting, 28);
        sparseIntArray.put(R.layout.activity_email_sign_up, 29);
        sparseIntArray.put(R.layout.activity_email_success_layout, 30);
        sparseIntArray.put(R.layout.activity_enter_email_layout, 31);
        sparseIntArray.put(R.layout.activity_episode_vote_layout, 32);
        sparseIntArray.put(R.layout.activity_filter_ranking_book, 33);
        sparseIntArray.put(R.layout.activity_filter_tag_book, 34);
        sparseIntArray.put(R.layout.activity_forget_email_password, 35);
        sparseIntArray.put(R.layout.activity_interactive_list_layout, 36);
        sparseIntArray.put(R.layout.activity_landing_page_layout, 37);
        sparseIntArray.put(R.layout.activity_language, 38);
        sparseIntArray.put(R.layout.activity_main, 39);
        sparseIntArray.put(R.layout.activity_maple_ad, 40);
        sparseIntArray.put(R.layout.activity_message_center_layout, 41);
        sparseIntArray.put(R.layout.activity_my_followed_actor, 42);
        sparseIntArray.put(R.layout.activity_my_props_manage_layout, 43);
        sparseIntArray.put(R.layout.activity_mylist_layout, 44);
        sparseIntArray.put(R.layout.activity_mylist_view_all_layout, 45);
        sparseIntArray.put(R.layout.activity_new_history_view_all_layout, 46);
        sparseIntArray.put(R.layout.activity_notification_image_progress_bar_a, 47);
        sparseIntArray.put(R.layout.activity_notification_left_string_right_image_a, 48);
        sparseIntArray.put(R.layout.activity_notification_left_string_right_image_b, 49);
        sparseIntArray.put(R.layout.activity_notification_left_string_right_image_c, 50);
        sparseIntArray.put(R.layout.activity_notification_sign_in_a, 51);
        sparseIntArray.put(R.layout.activity_notification_sign_in_b, 52);
        sparseIntArray.put(R.layout.activity_notification_sign_in_c, 53);
        sparseIntArray.put(R.layout.activity_notification_simple_image_a, 54);
        sparseIntArray.put(R.layout.activity_notification_simple_image_b, 55);
        sparseIntArray.put(R.layout.activity_notification_simple_image_c, 56);
        sparseIntArray.put(R.layout.activity_notification_string_progress_bar_a, 57);
        sparseIntArray.put(R.layout.activity_notification_string_progress_bar_b, 58);
        sparseIntArray.put(R.layout.activity_notification_top_image_bottom_string_a, 59);
        sparseIntArray.put(R.layout.activity_notification_top_image_bottom_string_b, 60);
        sparseIntArray.put(R.layout.activity_notification_top_image_bottom_string_c, 61);
        sparseIntArray.put(R.layout.activity_notification_top_string_bottom_image_a, 62);
        sparseIntArray.put(R.layout.activity_notification_top_string_bottom_image_b, 63);
        sparseIntArray.put(R.layout.activity_notification_top_string_bottom_image_c, 64);
        sparseIntArray.put(R.layout.activity_phone_login, 65);
        sparseIntArray.put(R.layout.activity_plant_grass_series_detail, 66);
        sparseIntArray.put(R.layout.activity_playing_detail, 67);
        sparseIntArray.put(R.layout.activity_playlist_creator_studio, 68);
        sparseIntArray.put(R.layout.activity_preferences, 69);
        sparseIntArray.put(R.layout.activity_privacy_settings_detail, 70);
        sparseIntArray.put(R.layout.activity_props_history_layout, 71);
        sparseIntArray.put(R.layout.activity_record_list, 72);
        sparseIntArray.put(R.layout.activity_redeem_code, 73);
        sparseIntArray.put(R.layout.activity_report, 74);
        sparseIntArray.put(R.layout.activity_reset_email_password, 75);
        sparseIntArray.put(R.layout.activity_reward_web_layout, 76);
        sparseIntArray.put(R.layout.activity_search, 77);
        sparseIntArray.put(R.layout.activity_see_all, 78);
        sparseIntArray.put(R.layout.activity_series_book, 79);
        sparseIntArray.put(R.layout.activity_series_second, 80);
        sparseIntArray.put(R.layout.activity_series_secondary_list, 81);
        sparseIntArray.put(R.layout.activity_setting_group_v2, 82);
        sparseIntArray.put(R.layout.activity_setting_v2, 83);
        sparseIntArray.put(R.layout.activity_store, 84);
        sparseIntArray.put(R.layout.activity_subscribe_manage, 85);
        sparseIntArray.put(R.layout.activity_test_dialog, 86);
        sparseIntArray.put(R.layout.activity_ugc_playlist_publish, 87);
        sparseIntArray.put(R.layout.activity_user_login_new, 88);
        sparseIntArray.put(R.layout.activity_vip_main_v2_layout, 89);
        sparseIntArray.put(R.layout.activity_vip_point_history, 90);
        sparseIntArray.put(R.layout.activity_wallet, 91);
        sparseIntArray.put(R.layout.activity_web, 92);
        sparseIntArray.put(R.layout.choose_uid_dialog_layout, 93);
        sparseIntArray.put(R.layout.countdown_day_text_layout, 94);
        sparseIntArray.put(R.layout.countdown_text_layout, 95);
        sparseIntArray.put(R.layout.dialog_account_banned_layout, 96);
        sparseIntArray.put(R.layout.dialog_ad_vip_upgrade_layout, 97);
        sparseIntArray.put(R.layout.dialog_ais_vip_activate, 98);
        sparseIntArray.put(R.layout.dialog_ais_vip_recover_layout, 99);
        sparseIntArray.put(R.layout.dialog_bill_record_filter_layout, 100);
        sparseIntArray.put(R.layout.dialog_bind_email, 101);
        sparseIntArray.put(R.layout.dialog_bind_phone_error, 102);
        sparseIntArray.put(R.layout.dialog_binding_login, 103);
        sparseIntArray.put(R.layout.dialog_book_detail_new, 104);
        sparseIntArray.put(R.layout.dialog_book_introduction_layout, 105);
        sparseIntArray.put(R.layout.dialog_change_bind_email_layout, 106);
        sparseIntArray.put(R.layout.dialog_check_in_web_layout, 107);
        sparseIntArray.put(R.layout.dialog_christmas_web_layout, 108);
        sparseIntArray.put(R.layout.dialog_claim_vote_layout, 109);
        sparseIntArray.put(R.layout.dialog_coins_experience, 110);
        sparseIntArray.put(R.layout.dialog_comic_catalog_layout, 111);
        sparseIntArray.put(R.layout.dialog_common_coupons_layout, 112);
        sparseIntArray.put(R.layout.dialog_compesation_layout, 113);
        sparseIntArray.put(R.layout.dialog_completed_play_feedback_layout, 114);
        sparseIntArray.put(R.layout.dialog_completed_play_feedback_sub_layout, 115);
        sparseIntArray.put(R.layout.dialog_confirm_layout, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE);
        sparseIntArray.put(R.layout.dialog_continue_to_watch_top_hint, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        sparseIntArray.put(R.layout.dialog_delete_account_confirm_v2, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        sparseIntArray.put(R.layout.dialog_delete_account_limit_v2, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        sparseIntArray.put(R.layout.dialog_discover_preference, 120);
        sparseIntArray.put(R.layout.dialog_discover_push_permision_layout, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        sparseIntArray.put(R.layout.dialog_episode_vote_layout, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        sparseIntArray.put(R.layout.dialog_exchange_success_layout, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        sparseIntArray.put(R.layout.dialog_forbidden_18_layout, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        sparseIntArray.put(R.layout.dialog_forward_to_settings_layout, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        sparseIntArray.put(R.layout.dialog_fragment_toast, 126);
        sparseIntArray.put(R.layout.dialog_get_bonus, 127);
        sparseIntArray.put(R.layout.dialog_h5_popup_layout, 128);
        sparseIntArray.put(R.layout.dialog_hd_experience_to_watch_bottom_hint, 129);
        sparseIntArray.put(R.layout.dialog_login_reward, 130);
        sparseIntArray.put(R.layout.dialog_negative_feed_back_tips_layout, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE);
        sparseIntArray.put(R.layout.dialog_negative_feedback_layout, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE);
        sparseIntArray.put(R.layout.dialog_new_bind_email_layout, Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE);
        sparseIntArray.put(R.layout.dialog_new_vip_benefits_layout, 134);
        sparseIntArray.put(R.layout.dialog_normal_apply_notification_permision_layout, 135);
        sparseIntArray.put(R.layout.dialog_notice_layout, 136);
        sparseIntArray.put(R.layout.dialog_notice_subscribe_layout, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        sparseIntArray.put(R.layout.dialog_novel_catalog_layout, 138);
        sparseIntArray.put(R.layout.dialog_novel_setting, 139);
        sparseIntArray.put(R.layout.dialog_pay_pending_content, 140);
        sparseIntArray.put(R.layout.dialog_phone_country_region, 141);
        sparseIntArray.put(R.layout.dialog_plant_grass_series_collect_success, 142);
        sparseIntArray.put(R.layout.dialog_play_before_recommend, 143);
        sparseIntArray.put(R.layout.dialog_player_more, 144);
        sparseIntArray.put(R.layout.dialog_player_quality, 145);
        sparseIntArray.put(R.layout.dialog_player_speed, 146);
        sparseIntArray.put(R.layout.dialog_player_subtitle, 147);
        sparseIntArray.put(R.layout.dialog_playing_detail_samecast, 148);
        sparseIntArray.put(R.layout.dialog_playing_detail_sametag, 149);
        sparseIntArray.put(R.layout.dialog_purchase_failed_layout, 150);
        sparseIntArray.put(R.layout.dialog_purchase_failed_type_layout, 151);
        sparseIntArray.put(R.layout.dialog_recommend_works_layout, 152);
        sparseIntArray.put(R.layout.dialog_redeem_code_error, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA);
        sparseIntArray.put(R.layout.dialog_replay_warn_layout, 154);
        sparseIntArray.put(R.layout.dialog_report_more, 155);
        sparseIntArray.put(R.layout.dialog_resume_subscription_payment, 156);
        sparseIntArray.put(R.layout.dialog_reward_guide, 157);
        sparseIntArray.put(R.layout.dialog_rstv_auth, 158);
        sparseIntArray.put(R.layout.dialog_scoring_layout, 159);
        sparseIntArray.put(R.layout.dialog_serial_reminder_permission, 160);
        sparseIntArray.put(R.layout.dialog_series_book, 161);
        sparseIntArray.put(R.layout.dialog_single_content, 162);
        sparseIntArray.put(R.layout.dialog_subscribe_interest_transfer_layout, 163);
        sparseIntArray.put(R.layout.dialog_subscribe_success_layout, 164);
        sparseIntArray.put(R.layout.dialog_target_guide, 165);
        sparseIntArray.put(R.layout.dialog_user_protocol, 166);
        sparseIntArray.put(R.layout.dialog_victor_notice_layout, 167);
        sparseIntArray.put(R.layout.dialog_vip_benefit_layout, 168);
        sparseIntArray.put(R.layout.dialog_vip_reward_coins_layout, 169);
        sparseIntArray.put(R.layout.dialog_vote_close_layout, 170);
        sparseIntArray.put(R.layout.dialog_vote_expired_layout, 171);
        sparseIntArray.put(R.layout.dialog_vote_previous_win_top_layout, 172);
        sparseIntArray.put(R.layout.dialog_vote_previous_wins_layout, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173);
        sparseIntArray.put(R.layout.dialog_vote_ranking_empty_layout, 174);
        sparseIntArray.put(R.layout.dialog_vote_retention_layout, 175);
        sparseIntArray.put(R.layout.dialog_vote_reward_web_layout, 176);
        sparseIntArray.put(R.layout.dialog_vote_rule_layout, 177);
        sparseIntArray.put(R.layout.dialog_vpn_forbid, 178);
        sparseIntArray.put(R.layout.dialog_web_check_in_layout, 179);
        sparseIntArray.put(R.layout.foot_view_no_more_data_layout, 180);
        sparseIntArray.put(R.layout.foot_view_no_more_data_layout_2, 181);
        sparseIntArray.put(R.layout.fragment_actor_detail, 182);
        sparseIntArray.put(R.layout.fragment_actor_series, 183);
        sparseIntArray.put(R.layout.fragment_catalog_related_books, 184);
        sparseIntArray.put(R.layout.fragment_category_filter_layout, 185);
        sparseIntArray.put(R.layout.fragment_comic_book_detail, 186);
        sparseIntArray.put(R.layout.fragment_comic_catalog_layout, 187);
        sparseIntArray.put(R.layout.fragment_comic_control_panel, 188);
        sparseIntArray.put(R.layout.fragment_delete_account_confirm_v2, PsExtractor.PRIVATE_STREAM_1);
        sparseIntArray.put(R.layout.fragment_delete_account_reason_v2, 190);
        sparseIntArray.put(R.layout.fragment_discover_filter_ranking, 191);
        sparseIntArray.put(R.layout.fragment_discover_filter_ranking_book, 192);
        sparseIntArray.put(R.layout.fragment_discover_web_layout, 193);
        sparseIntArray.put(R.layout.fragment_earn_rewards_web, 194);
        sparseIntArray.put(R.layout.fragment_episode_vote_channel_layout, 195);
        sparseIntArray.put(R.layout.fragment_episode_vote_v2_layout, 196);
        sparseIntArray.put(R.layout.fragment_filter_ranking_book, 197);
        sparseIntArray.put(R.layout.fragment_foryou_home, 198);
        sparseIntArray.put(R.layout.fragment_foryou_newbook_layout, 199);
        sparseIntArray.put(R.layout.fragment_foryou_playlist_layout, 200);
        sparseIntArray.put(R.layout.fragment_hall_discover_category_book_list_v2_layout, 201);
        sparseIntArray.put(R.layout.fragment_hall_discover_category_layout, 202);
        sparseIntArray.put(R.layout.fragment_hall_discover_category_v2_layout, 203);
        sparseIntArray.put(R.layout.fragment_hall_discover_content_layout, 204);
        sparseIntArray.put(R.layout.fragment_hall_discover_first_channel, 205);
        sparseIntArray.put(R.layout.fragment_hall_discover_second_channel, 206);
        sparseIntArray.put(R.layout.fragment_hall_discover_series_combine_layout, 207);
        sparseIntArray.put(R.layout.fragment_hall_foryou_channel_layout, 208);
        sparseIntArray.put(R.layout.fragment_hall_foryou_new, 209);
        sparseIntArray.put(R.layout.fragment_history, 210);
        sparseIntArray.put(R.layout.fragment_history_new_layout, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
        sparseIntArray.put(R.layout.fragment_interact_player_options, 212);
        sparseIntArray.put(R.layout.fragment_library, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);
        sparseIntArray.put(R.layout.fragment_library_home_layout, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
        sparseIntArray.put(R.layout.fragment_message_list_layout, 215);
        sparseIntArray.put(R.layout.fragment_my_coupons_layout, 216);
        sparseIntArray.put(R.layout.fragment_my_list_books, 217);
        sparseIntArray.put(R.layout.fragment_my_list_layout, 218);
        sparseIntArray.put(R.layout.fragment_my_props_layout, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE);
        sparseIntArray.put(R.layout.fragment_new_history_view_all_layout, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
        sparseIntArray.put(R.layout.fragment_new_my_list_layout, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE);
        sparseIntArray.put(R.layout.fragment_new_my_list_saved_layout, Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
        sparseIntArray.put(R.layout.fragment_new_my_list_watchlist_layout, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
        sparseIntArray.put(R.layout.fragment_novel_book_detail, 224);
        sparseIntArray.put(R.layout.fragment_novel_control_panel, 225);
        sparseIntArray.put(R.layout.fragment_old_store, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE);
        sparseIntArray.put(R.layout.fragment_player_catalog_content, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE);
        sparseIntArray.put(R.layout.fragment_playing_detail, 228);
        sparseIntArray.put(R.layout.fragment_profile, 229);
        sparseIntArray.put(R.layout.fragment_series_book, 230);
        sparseIntArray.put(R.layout.fragment_series_secondary_list, 231);
        sparseIntArray.put(R.layout.fragment_tag_recommend, 232);
        sparseIntArray.put(R.layout.fragment_ugc_playlist_edit, 233);
        sparseIntArray.put(R.layout.fragment_ugc_remove_series, 234);
        sparseIntArray.put(R.layout.fragment_ugc_select_series, 235);
        sparseIntArray.put(R.layout.fragment_ugc_select_series_book, 236);
        sparseIntArray.put(R.layout.fragment_vote_current_ranking_layout, 237);
        sparseIntArray.put(R.layout.fragment_vote_history_layout, 238);
        sparseIntArray.put(R.layout.fragment_vote_previous_win_layout, 239);
        sparseIntArray.put(R.layout.fragment_web_layout, PsExtractor.VIDEO_STREAM_MASK);
        sparseIntArray.put(R.layout.fragment_wrapper_earn_rewards_layout, 241);
        sparseIntArray.put(R.layout.include_layout_level_tag, 242);
        sparseIntArray.put(R.layout.include_layout_player_control, 243);
        sparseIntArray.put(R.layout.include_layout_player_control_foryou, 244);
        sparseIntArray.put(R.layout.include_statusbar_space, 245);
        sparseIntArray.put(R.layout.include_title_playing_detail, 246);
        sparseIntArray.put(R.layout.include_title_transparent_background_bar, 247);
        sparseIntArray.put(R.layout.include_title_vote_ranking, 248);
        sparseIntArray.put(R.layout.interact_play_guide, 249);
        sparseIntArray.put(R.layout.interact_player_activity_layout, 250);
        sparseIntArray.put(R.layout.interact_player_view_layout, 251);
        sparseIntArray.put(R.layout.item_about_us_option_layout, 252);
        sparseIntArray.put(R.layout.item_actor_ranking, 253);
        sparseIntArray.put(R.layout.item_ad_vip_subscribe_card, 254);
        sparseIntArray.put(R.layout.item_ad_vip_upgrade_option, 255);
        sparseIntArray.put(R.layout.item_app_task_daily_claim_view, 256);
        sparseIntArray.put(R.layout.item_app_task_desc_img_view, 257);
        sparseIntArray.put(R.layout.item_app_task_more_game_view, 258);
        sparseIntArray.put(R.layout.item_auto_unlock_setting, 259);
        sparseIntArray.put(R.layout.item_banner_layout, 260);
        sparseIntArray.put(R.layout.item_banner_layout3, 261);
        sparseIntArray.put(R.layout.item_banner_layout4, 262);
        sparseIntArray.put(R.layout.item_banner_pad_layout3, 263);
        sparseIntArray.put(R.layout.item_bill_record_filter_item_layout, 264);
        sparseIntArray.put(R.layout.item_bill_record_filter_option_layout, 265);
        sparseIntArray.put(R.layout.item_bill_record_first_content, 266);
        sparseIntArray.put(R.layout.item_bill_record_last_content, 267);
        sparseIntArray.put(R.layout.item_bill_record_middle_content, 268);
        sparseIntArray.put(R.layout.item_bill_record_title_layout, 269);
        sparseIntArray.put(R.layout.item_bonus_record_layout, 270);
        sparseIntArray.put(R.layout.item_bonus_validity_record_layout, 271);
        sparseIntArray.put(R.layout.item_book_detail_actor_layout, 272);
        sparseIntArray.put(R.layout.item_book_detail_common_tag_layout, 273);
        sparseIntArray.put(R.layout.item_book_detail_common_title_layout, TiffUtil.TIFF_TAG_ORIENTATION);
        sparseIntArray.put(R.layout.item_book_detail_recommend_book_layout, 275);
        sparseIntArray.put(R.layout.item_business_button_layout, 276);
        sparseIntArray.put(R.layout.item_cast, 277);
        sparseIntArray.put(R.layout.item_catalog_chapter, 278);
        sparseIntArray.put(R.layout.item_catalog_group_name, 279);
        sparseIntArray.put(R.layout.item_catalog_related_book, 280);
        sparseIntArray.put(R.layout.item_category_group_expand_v2_view, 281);
        sparseIntArray.put(R.layout.item_category_group_expand_view, 282);
        sparseIntArray.put(R.layout.item_category_group_v2_view, 283);
        sparseIntArray.put(R.layout.item_category_group_view, 284);
        sparseIntArray.put(R.layout.item_category_v2_view, 285);
        sparseIntArray.put(R.layout.item_category_view, 286);
        sparseIntArray.put(R.layout.item_comic_book_chapter_layout, MBSupportMuteAdType.INTERSTITIAL_VIDEO);
        sparseIntArray.put(R.layout.item_comic_book_detail_catalog_entry_layout, 288);
        sparseIntArray.put(R.layout.item_comic_book_detail_head_layout, 289);
        sparseIntArray.put(R.layout.item_comic_unlock_panel, 290);
        sparseIntArray.put(R.layout.item_common_login_channel_layout, 291);
        sparseIntArray.put(R.layout.item_coupon, 292);
        sparseIntArray.put(R.layout.item_delete_account_balance, 293);
        sparseIntArray.put(R.layout.item_delete_account_confirm_header_v2, 294);
        sparseIntArray.put(R.layout.item_delete_account_confirm_info_v2, 295);
        sparseIntArray.put(R.layout.item_delete_account_confirm_wallet_v2, 296);
        sparseIntArray.put(R.layout.item_delete_account_des_layout, 297);
        sparseIntArray.put(R.layout.item_delete_account_other_reason_v2, 298);
        sparseIntArray.put(R.layout.item_delete_account_reason_v2, 299);
        sparseIntArray.put(R.layout.item_delete_account_vip, 300);
        sparseIntArray.put(R.layout.item_discover_base_grid_item_layout, Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_best_item_layout, Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
        sparseIntArray.put(R.layout.item_discover_filter_layout, 303);
        sparseIntArray.put(R.layout.item_discover_second_tab_layout, Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
        sparseIntArray.put(R.layout.item_discover_second_tab_v2_layout, Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_sort_option_layout, 306);
        sparseIntArray.put(R.layout.item_discover_staggered_actor_ranking, 307);
        sparseIntArray.put(R.layout.item_discover_staggered_actor_ranking_child, 308);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_ranking_child_v2_layout, Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_ranking_v2_layout, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_recommend_layout, Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_recommend_v2_layout, Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_series_book_child_layout, Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_series_book_list_layout, Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_series_child_v2_layout, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_series_list_item_layout, Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_series_list_v2_layout, Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_tag_child_v2_layout, Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_grid_tag_v2_layout, Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_plant_grass_series_cover_layout, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_plant_grass_series_layout, Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_plant_grass_series_v2_layout, Sdk.SDKError.Reason.MRAID_UNRECOGNIZED_COMMAND_VALUE);
        sparseIntArray.put(R.layout.item_discover_staggered_preference_card, 323);
        sparseIntArray.put(R.layout.item_discover_staggered_preference_card_v2, 324);
        sparseIntArray.put(R.layout.item_filter_ranking_book_layout, 325);
        sparseIntArray.put(R.layout.item_filter_tag_book_layout, 326);
        sparseIntArray.put(R.layout.item_filter_tag_book_v2_layout, 327);
        sparseIntArray.put(R.layout.item_foryou_newbook_theme, 328);
        sparseIntArray.put(R.layout.item_foryou_preference_card, 329);
        sparseIntArray.put(R.layout.item_hall_banner_new_layout2, 330);
        sparseIntArray.put(R.layout.item_hall_banner_new_layout3, 331);
        sparseIntArray.put(R.layout.item_hall_banner_new_layout4, 332);
        sparseIntArray.put(R.layout.item_hall_base_book_v2_layout, 333);
        sparseIntArray.put(R.layout.item_hall_base_type_small_layout, 334);
        sparseIntArray.put(R.layout.item_hall_base_view_all_v2, 335);
        sparseIntArray.put(R.layout.item_hall_grid_type_layout, 336);
        sparseIntArray.put(R.layout.item_hall_grid_type_layout_new, 337);
        sparseIntArray.put(R.layout.item_hall_grid_type_layout_v2, 338);
        sparseIntArray.put(R.layout.item_hall_grid_type_small_layout, 339);
        sparseIntArray.put(R.layout.item_hall_plant_grass_series_list_child_layout, 340);
        sparseIntArray.put(R.layout.item_hall_rank_type_small_layout, 341);
        sparseIntArray.put(R.layout.item_hall_today_update_book_layout, 342);
        sparseIntArray.put(R.layout.item_hall_today_update_book_v2_layout, 343);
        sparseIntArray.put(R.layout.item_hall_today_update_view_all_v2, 344);
        sparseIntArray.put(R.layout.item_hall_trailer_type_layout, 345);
        sparseIntArray.put(R.layout.item_have_vip_benefits_list_layout, 346);
        sparseIntArray.put(R.layout.item_have_vip_interest_content_layout, 347);
        sparseIntArray.put(R.layout.item_interact_player_option, 348);
        sparseIntArray.put(R.layout.item_interactive_list_layout, 349);
        sparseIntArray.put(R.layout.item_ko_level_tag_icon_layout, 350);
        sparseIntArray.put(R.layout.item_ko_level_tag_line_layout, 351);
        sparseIntArray.put(R.layout.item_landing_layout, 352);
        sparseIntArray.put(R.layout.item_last_login_channel_layout, 353);
        sparseIntArray.put(R.layout.item_layout_balance_and_sku, 354);
        sparseIntArray.put(R.layout.item_layout_balance_and_sku_style3, 355);
        sparseIntArray.put(R.layout.item_layout_balance_and_sku_v2, 356);
        sparseIntArray.put(R.layout.item_layout_balance_v2, 357);
        sparseIntArray.put(R.layout.item_layout_check_more, 358);
        sparseIntArray.put(R.layout.item_layout_line_white10, 359);
        sparseIntArray.put(R.layout.item_layout_novel_paywall_sku_iap_bag, 360);
        sparseIntArray.put(R.layout.item_layout_novel_recharge_panel_view_all, 361);
        sparseIntArray.put(R.layout.item_layout_price_unlock, 362);
        sparseIntArray.put(R.layout.item_layout_sku_details, 363);
        sparseIntArray.put(R.layout.item_layout_sku_details_v1_v2, 364);
        sparseIntArray.put(R.layout.item_layout_sku_details_v2, 365);
        sparseIntArray.put(R.layout.item_layout_sku_details_v2_v2, 366);
        sparseIntArray.put(R.layout.item_layout_sku_details_v3, 367);
        sparseIntArray.put(R.layout.item_layout_sku_details_v4, 368);
        sparseIntArray.put(R.layout.item_layout_unlock_panel, 369);
        sparseIntArray.put(R.layout.item_layout_unlock_view_balance_and_sku, 370);
        sparseIntArray.put(R.layout.item_layout_vip_child_book_list, 371);
        sparseIntArray.put(R.layout.item_layout_vip_list, 372);
        sparseIntArray.put(R.layout.item_layout_vip_list_v2, 373);
        sparseIntArray.put(R.layout.item_layout_vip_list_v3, 374);
        sparseIntArray.put(R.layout.item_layout_vip_list_v4, 375);
        sparseIntArray.put(R.layout.item_layout_vip_tips_rule, 376);
        sparseIntArray.put(R.layout.item_library_book, 377);
        sparseIntArray.put(R.layout.item_library_vip_sub, 378);
        sparseIntArray.put(R.layout.item_message_actor_list_layout, 379);
        sparseIntArray.put(R.layout.item_message_actor_overlap_layout, 380);
        sparseIntArray.put(R.layout.item_message_book_info_layout, 381);
        sparseIntArray.put(R.layout.item_message_common_system_layout, 382);
        sparseIntArray.put(R.layout.item_message_title_date_layout, 383);
        sparseIntArray.put(R.layout.item_my_followed_actor, 384);
        sparseIntArray.put(R.layout.item_my_history_book, 385);
        sparseIntArray.put(R.layout.item_my_list_book, 386);
        sparseIntArray.put(R.layout.item_my_list_empty_data_layout, 387);
        sparseIntArray.put(R.layout.item_my_list_title_layout, 388);
        sparseIntArray.put(R.layout.item_my_list_view_all, 389);
        sparseIntArray.put(R.layout.item_my_props_layout, 390);
        sparseIntArray.put(R.layout.item_negative_feedback_option_layout, 391);
        sparseIntArray.put(R.layout.item_new_history_book_layout, 392);
        sparseIntArray.put(R.layout.item_new_history_view_all_book_layout, 393);
        sparseIntArray.put(R.layout.item_new_library_book_layout, 394);
        sparseIntArray.put(R.layout.item_new_library_recommend_layout, 395);
        sparseIntArray.put(R.layout.item_new_my_list_empty_data_layout, 396);
        sparseIntArray.put(R.layout.item_new_my_list_history_book_layout, 397);
        sparseIntArray.put(R.layout.item_new_my_list_library_book_layout, 398);
        sparseIntArray.put(R.layout.item_new_my_list_library_recommend_layout, 399);
        sparseIntArray.put(R.layout.item_new_my_list_recommend_title_layout, 400);
        sparseIntArray.put(R.layout.item_new_my_list_title_layout, TTAdConstant.MATE_IS_NULL_CODE);
        sparseIntArray.put(R.layout.item_new_my_list_view_all, TTAdConstant.AD_ID_IS_NULL_CODE);
        sparseIntArray.put(R.layout.item_new_my_list_watchlist_edit_layout, TTAdConstant.DEEPLINK_UNAVAILABLE_CODE);
        sparseIntArray.put(R.layout.item_novel_book_chapter_layout, 404);
        sparseIntArray.put(R.layout.item_novel_book_detail_catalog_entry_layout, TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE);
        sparseIntArray.put(R.layout.item_novel_book_detail_head_layout, TTAdConstant.LANDING_PAGE_TYPE_CODE);
        sparseIntArray.put(R.layout.item_novel_unlock_panel, TTAdConstant.DOWNLOAD_APP_INFO_CODE);
        sparseIntArray.put(R.layout.item_other_login_channel_layout, TTAdConstant.DOWNLOAD_URL_CODE);
        sparseIntArray.put(R.layout.item_pay_record_layout, TTAdConstant.IMAGE_LIST_CODE);
        sparseIntArray.put(R.layout.item_payment_button_layout, TTAdConstant.IMAGE_LIST_SIZE_CODE);
        sparseIntArray.put(R.layout.item_paywall_iap_card_style3, TTAdConstant.IMAGE_CODE);
        sparseIntArray.put(R.layout.item_paywall_vip_card_style3, TTAdConstant.IMAGE_URL_CODE);
        sparseIntArray.put(R.layout.item_phone_country_region, TTAdConstant.VIDEO_INFO_CODE);
        sparseIntArray.put(R.layout.item_plant_grass_series_combine_book_layout, TTAdConstant.VIDEO_URL_CODE);
        sparseIntArray.put(R.layout.item_plant_grass_series_detail_book, TTAdConstant.VIDEO_COVER_URL_CODE);
        sparseIntArray.put(R.layout.item_plant_grass_series_detail_header, TTAdConstant.PACKAGE_NAME_CODE);
        sparseIntArray.put(R.layout.item_play_exit_recommend_v3, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME);
        sparseIntArray.put(R.layout.item_play_history, TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE);
        sparseIntArray.put(R.layout.item_player_iaa_unlock_panel_ad_layout, 419);
        sparseIntArray.put(R.layout.item_player_iaa_unlock_panel_vip_child_layout, 420);
        sparseIntArray.put(R.layout.item_player_iaa_unlock_panel_vip_group_layout, 421);
        sparseIntArray.put(R.layout.item_player_speed_option_layout, 422);
        sparseIntArray.put(R.layout.item_player_subtitle_option_layout, 423);
        sparseIntArray.put(R.layout.item_playing_detail_banner, 424);
        sparseIntArray.put(R.layout.item_playing_detail_book, 425);
        sparseIntArray.put(R.layout.item_playing_detail_book_v2, 426);
        sparseIntArray.put(R.layout.item_playing_detail_des, 427);
        sparseIntArray.put(R.layout.item_playing_detail_more, 428);
        sparseIntArray.put(R.layout.item_playing_detail_related_book, CommonGatewayClient.CODE_TOO_MANY_REQUESTS);
        sparseIntArray.put(R.layout.item_playing_detail_related_book_title, 430);
        sparseIntArray.put(R.layout.item_playing_detail_samecast, 431);
        sparseIntArray.put(R.layout.item_playing_detail_samecast_v2, 432);
        sparseIntArray.put(R.layout.item_playing_detail_series_book, 433);
        sparseIntArray.put(R.layout.item_playing_detail_series_book_all, 434);
        sparseIntArray.put(R.layout.item_preference_header, 435);
        sparseIntArray.put(R.layout.item_preference_tag, 436);
        sparseIntArray.put(R.layout.item_preference_title, 437);
        sparseIntArray.put(R.layout.item_privacy_settings_detail, 438);
        sparseIntArray.put(R.layout.item_profile_list_entry, 439);
        sparseIntArray.put(R.layout.item_profile_list_group, 440);
        sparseIntArray.put(R.layout.item_profile_vip_benefits_list_layout, 441);
        sparseIntArray.put(R.layout.item_props_history_layout, 442);
        sparseIntArray.put(R.layout.item_push_permission_layout, 443);
        sparseIntArray.put(R.layout.item_recommend_layout, 444);
        sparseIntArray.put(R.layout.item_report_other_reason, 445);
        sparseIntArray.put(R.layout.item_report_reason, 446);
        sparseIntArray.put(R.layout.item_resume_subscription_coupon, 447);
        sparseIntArray.put(R.layout.item_resume_subscription_module, 448);
        sparseIntArray.put(R.layout.item_same_cast_view_all, 449);
        sparseIntArray.put(R.layout.item_same_cast_view_all_v2, 450);
        sparseIntArray.put(R.layout.item_search_best_type_layout, 451);
        sparseIntArray.put(R.layout.item_search_book, 452);
        sparseIntArray.put(R.layout.item_search_empty, 453);
        sparseIntArray.put(R.layout.item_search_history, 454);
        sparseIntArray.put(R.layout.item_search_series, 455);
        sparseIntArray.put(R.layout.item_search_series_book, 456);
        sparseIntArray.put(R.layout.item_search_tag, 457);
        sparseIntArray.put(R.layout.item_search_title, 458);
        sparseIntArray.put(R.layout.item_series_book, 459);
        sparseIntArray.put(R.layout.item_series_secondary_list_book_layout, 460);
        sparseIntArray.put(R.layout.item_series_secondary_list_book_v2_layout, 461);
        sparseIntArray.put(R.layout.item_series_vote, 462);
        sparseIntArray.put(R.layout.item_store_banner_layout, 463);
        sparseIntArray.put(R.layout.item_store_bottom_layout, 464);
        sparseIntArray.put(R.layout.item_store_sku_title_view, 465);
        sparseIntArray.put(R.layout.item_store_top_balance_layout, 466);
        sparseIntArray.put(R.layout.item_store_valentine_layout, 467);
        sparseIntArray.put(R.layout.item_subscribed_vip_interest_list_layout, 468);
        sparseIntArray.put(R.layout.item_tag, 469);
        sparseIntArray.put(R.layout.item_test_player_view, 470);
        sparseIntArray.put(R.layout.item_transition_free_ad_divider, 471);
        sparseIntArray.put(R.layout.item_transition_free_expand, 472);
        sparseIntArray.put(R.layout.item_transition_free_vip_child_layout, 473);
        sparseIntArray.put(R.layout.item_ugc_edit_book, 474);
        sparseIntArray.put(R.layout.item_ugc_edit_header, 475);
        sparseIntArray.put(R.layout.item_ugc_remove_book, 476);
        sparseIntArray.put(R.layout.item_ugc_select_book, 477);
        sparseIntArray.put(R.layout.item_ugc_selected_book, 478);
        sparseIntArray.put(R.layout.item_unlock_buffer_buttom, 479);
        sparseIntArray.put(R.layout.item_unlock_button_layout, 480);
        sparseIntArray.put(R.layout.item_unlock_record_layout, 481);
        sparseIntArray.put(R.layout.item_video_card_common, 482);
        sparseIntArray.put(R.layout.item_video_card_recommend, 483);
        sparseIntArray.put(R.layout.item_video_card_reward, 484);
        sparseIntArray.put(R.layout.item_video_card_reward_slide_item, 485);
        sparseIntArray.put(R.layout.item_video_card_vip_sub, 486);
        sparseIntArray.put(R.layout.item_video_for_you2, 487);
        sparseIntArray.put(R.layout.item_view_binder_foryou_coupons, 488);
        sparseIntArray.put(R.layout.item_view_binder_foryou_newbook, 489);
        sparseIntArray.put(R.layout.item_vip_ais_activate_entry_layout, 490);
        sparseIntArray.put(R.layout.item_vip_ais_expired_layout, 491);
        sparseIntArray.put(R.layout.item_vip_benefits_list_layout, 492);
        sparseIntArray.put(R.layout.item_vip_coming_soon_layout, 493);
        sparseIntArray.put(R.layout.item_vip_interest_content_layout, 494);
        sparseIntArray.put(R.layout.item_vip_list_benefits_list_layout, 495);
        sparseIntArray.put(R.layout.item_vip_list_benefits_list_layout_v3, 496);
        sparseIntArray.put(R.layout.item_vip_main_new_vip_view, 497);
        sparseIntArray.put(R.layout.item_vip_main_paywall_view, 498);
        sparseIntArray.put(R.layout.item_vip_new_benefits_layout, 499);
        sparseIntArray.put(R.layout.item_vip_paused_subscription_layout, 500);
    }

    @Override // defpackage.o02
    public final List a() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.crazymaple.reelshort.baseread.DataBinderMapperImpl());
        arrayList.add(new com.crazymaple.reelshort.comic.DataBinderMapperImpl());
        arrayList.add(new com.crazymaple.reelshort.novel.DataBinderMapperImpl());
        arrayList.add(new com.liulishuo.okdownload.DataBinderMapperImpl());
        arrayList.add(new com.maplehouse.common.DataBinderMapperImpl());
        arrayList.add(new com.permissionx.guolindev.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // defpackage.o02
    public final w7b b(int i2, View view) {
        int i3 = a.get(i2);
        Object obj = null;
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            my5.h("view must have a tag");
            return null;
        }
        int i4 = 7;
        int i5 = 6;
        int i6 = 9;
        int i7 = 0;
        int i8 = 5;
        switch ((i3 - 1) / 50) {
            case 0:
                return e(view, i3, tag);
            case 1:
                return f(view, i3, tag);
            case 2:
                return h(view, i3, tag);
            case 3:
                return i(view, i3, tag);
            case 4:
                return j(view, i3, tag);
            case 5:
                return k(view, i3, tag);
            case 6:
                return l(view, i3, tag);
            case 7:
                switch (i3) {
                    case 351:
                        if ("layout/item_ko_level_tag_line_layout_0".equals(tag)) {
                            return new v95(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_ko_level_tag_line_layout is invalid. Received: "));
                        break;
                    case 352:
                        if ("layout/item_landing_layout_0".equals(tag)) {
                            return new w95(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_landing_layout is invalid. Received: "));
                        break;
                    case 353:
                        if ("layout/item_last_login_channel_layout_0".equals(tag)) {
                            return new x95(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_last_login_channel_layout is invalid. Received: "));
                        break;
                    case 354:
                        if ("layout/item_layout_balance_and_sku_0".equals(tag)) {
                            return new y95(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_balance_and_sku is invalid. Received: "));
                        break;
                    case 355:
                        if ("layout/item_layout_balance_and_sku_style3_0".equals(tag)) {
                            return new z95(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_balance_and_sku_style3 is invalid. Received: "));
                        break;
                    case 356:
                        if ("layout/item_layout_balance_and_sku_v2_0".equals(tag)) {
                            return new aa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_balance_and_sku_v2 is invalid. Received: "));
                        break;
                    case 357:
                        if ("layout/item_layout_balance_v2_0".equals(tag)) {
                            return new ba5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_balance_v2 is invalid. Received: "));
                        break;
                    case 358:
                        if ("layout/item_layout_check_more_0".equals(tag)) {
                            return new ca5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_check_more is invalid. Received: "));
                        break;
                    case 359:
                        if ("layout/item_layout_line_white10_0".equals(tag)) {
                            return new h6(6, view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_line_white10 is invalid. Received: "));
                        break;
                    case 360:
                        if ("layout/item_layout_novel_paywall_sku_iap_bag_0".equals(tag)) {
                            return new da5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_novel_paywall_sku_iap_bag is invalid. Received: "));
                        break;
                    case 361:
                        if ("layout/item_layout_novel_recharge_panel_view_all_0".equals(tag)) {
                            return new ea5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_novel_recharge_panel_view_all is invalid. Received: "));
                        break;
                    case 362:
                        if ("layout/item_layout_price_unlock_0".equals(tag)) {
                            return new fa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_price_unlock is invalid. Received: "));
                        break;
                    case 363:
                        if ("layout/item_layout_sku_details_0".equals(tag)) {
                            return new ga5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_sku_details is invalid. Received: "));
                        break;
                    case 364:
                        if ("layout/item_layout_sku_details_v1_v2_0".equals(tag)) {
                            return new ha5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_sku_details_v1_v2 is invalid. Received: "));
                        break;
                    case 365:
                        if ("layout/item_layout_sku_details_v2_0".equals(tag)) {
                            return new ia5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_sku_details_v2 is invalid. Received: "));
                        break;
                    case 366:
                        if ("layout/item_layout_sku_details_v2_v2_0".equals(tag)) {
                            return new ja5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_sku_details_v2_v2 is invalid. Received: "));
                        break;
                    case 367:
                        if ("layout/item_layout_sku_details_v3_0".equals(tag)) {
                            return new ka5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_sku_details_v3 is invalid. Received: "));
                        break;
                    case 368:
                        if ("layout/item_layout_sku_details_v4_0".equals(tag)) {
                            return new la5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_sku_details_v4 is invalid. Received: "));
                        break;
                    case 369:
                        if ("layout/item_layout_unlock_panel_0".equals(tag)) {
                            return new ma5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_unlock_panel is invalid. Received: "));
                        break;
                    case 370:
                        if ("layout/item_layout_unlock_view_balance_and_sku_0".equals(tag)) {
                            return new na5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_unlock_view_balance_and_sku is invalid. Received: "));
                        break;
                    case 371:
                        if ("layout/item_layout_vip_child_book_list_0".equals(tag)) {
                            return new oa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_vip_child_book_list is invalid. Received: "));
                        break;
                    case 372:
                        if ("layout/item_layout_vip_list_0".equals(tag)) {
                            return new pa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_vip_list is invalid. Received: "));
                        break;
                    case 373:
                        if ("layout/item_layout_vip_list_v2_0".equals(tag)) {
                            return new qa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_vip_list_v2 is invalid. Received: "));
                        break;
                    case 374:
                        if ("layout/item_layout_vip_list_v3_0".equals(tag)) {
                            return new ra5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_vip_list_v3 is invalid. Received: "));
                        break;
                    case 375:
                        if ("layout/item_layout_vip_list_v4_0".equals(tag)) {
                            return new sa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_vip_list_v4 is invalid. Received: "));
                        break;
                    case 376:
                        if ("layout/item_layout_vip_tips_rule_0".equals(tag)) {
                            return new ta5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_layout_vip_tips_rule is invalid. Received: "));
                        break;
                    case 377:
                        if ("layout/item_library_book_0".equals(tag)) {
                            return new ua5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_library_book is invalid. Received: "));
                        break;
                    case 378:
                        if ("layout/item_library_vip_sub_0".equals(tag)) {
                            return new va5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_library_vip_sub is invalid. Received: "));
                        break;
                    case 379:
                        if ("layout/item_message_actor_list_layout_0".equals(tag)) {
                            return new wa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_message_actor_list_layout is invalid. Received: "));
                        break;
                    case 380:
                        if ("layout/item_message_actor_overlap_layout_0".equals(tag)) {
                            return new xa5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_message_actor_overlap_layout is invalid. Received: "));
                        break;
                    case 381:
                        if ("layout/item_message_book_info_layout_0".equals(tag)) {
                            return new ya5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_message_book_info_layout is invalid. Received: "));
                        break;
                    case 382:
                        if ("layout/item_message_common_system_layout_0".equals(tag)) {
                            return new za5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_message_common_system_layout is invalid. Received: "));
                        break;
                    case 383:
                        if ("layout/item_message_title_date_layout_0".equals(tag)) {
                            return new ab5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_message_title_date_layout is invalid. Received: "));
                        break;
                    case 384:
                        if ("layout/item_my_followed_actor_0".equals(tag)) {
                            return new bb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_followed_actor is invalid. Received: "));
                        break;
                    case 385:
                        if ("layout/item_my_history_book_0".equals(tag)) {
                            return new cb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_history_book is invalid. Received: "));
                        break;
                    case 386:
                        if ("layout/item_my_list_book_0".equals(tag)) {
                            return new db5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_list_book is invalid. Received: "));
                        break;
                    case 387:
                        if ("layout/item_my_list_empty_data_layout_0".equals(tag)) {
                            Object[] objArrM = w7b.m(view, 1, null, null);
                            k7 k7Var = new k7(obj, view, 0, i8);
                            k7Var.r = -1L;
                            ((LoadFailView) objArrM[0]).setTag(null);
                            view.setTag(R.id.dataBinding, k7Var);
                            k7Var.k();
                            return k7Var;
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_list_empty_data_layout is invalid. Received: "));
                        break;
                    case 388:
                        if ("layout/item_my_list_title_layout_0".equals(tag)) {
                            return new eb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_list_title_layout is invalid. Received: "));
                        break;
                    case 389:
                        if ("layout/item_my_list_view_all_0".equals(tag)) {
                            return new fb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_list_view_all is invalid. Received: "));
                        break;
                    case 390:
                        if ("layout/item_my_props_layout_0".equals(tag)) {
                            return new gb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_my_props_layout is invalid. Received: "));
                        break;
                    case 391:
                        if ("layout/item_negative_feedback_option_layout_0".equals(tag)) {
                            return new hb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_negative_feedback_option_layout is invalid. Received: "));
                        break;
                    case 392:
                        if ("layout/item_new_history_book_layout_0".equals(tag)) {
                            return new ib5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_history_book_layout is invalid. Received: "));
                        break;
                    case 393:
                        if ("layout/item_new_history_view_all_book_layout_0".equals(tag)) {
                            return new jb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_history_view_all_book_layout is invalid. Received: "));
                        break;
                    case 394:
                        if ("layout/item_new_library_book_layout_0".equals(tag)) {
                            return new kb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_library_book_layout is invalid. Received: "));
                        break;
                    case 395:
                        if ("layout/item_new_library_recommend_layout_0".equals(tag)) {
                            return new lb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_library_recommend_layout is invalid. Received: "));
                        break;
                    case 396:
                        if ("layout/item_new_my_list_empty_data_layout_0".equals(tag)) {
                            Object[] objArrM2 = w7b.m(view, 1, null, null);
                            k7 k7Var2 = new k7(obj, view, 0, i5);
                            k7Var2.r = -1L;
                            ((LoadFailView) objArrM2[0]).setTag(null);
                            view.setTag(R.id.dataBinding, k7Var2);
                            k7Var2.k();
                            return k7Var2;
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_my_list_empty_data_layout is invalid. Received: "));
                        break;
                    case 397:
                        if ("layout/item_new_my_list_history_book_layout_0".equals(tag)) {
                            return new mb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_my_list_history_book_layout is invalid. Received: "));
                        break;
                    case 398:
                        if ("layout/item_new_my_list_library_book_layout_0".equals(tag)) {
                            return new nb5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_my_list_library_book_layout is invalid. Received: "));
                        break;
                    case 399:
                        if ("layout/item_new_my_list_library_recommend_layout_0".equals(tag)) {
                            return new ob5(view);
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_my_list_library_recommend_layout is invalid. Received: "));
                        break;
                    case 400:
                        if ("layout/item_new_my_list_recommend_title_layout_0".equals(tag)) {
                            Object[] objArrM3 = w7b.m(view, 1, null, null);
                            k7 k7Var3 = new k7(obj, view, 0, i4);
                            k7Var3.r = -1L;
                            ((AppCompatTextView) objArrM3[0]).setTag(null);
                            view.setTag(R.id.dataBinding, k7Var3);
                            k7Var3.k();
                            return k7Var3;
                        }
                        zg0.p(y02.m(tag, "The tag for item_new_my_list_recommend_title_layout is invalid. Received: "));
                        break;
                }
                return null;
            case 8:
                return m(view, i3, tag);
            case 9:
                return n(view, i3, tag);
            case 10:
                return g(view, i3, tag);
            case 11:
                switch (i3) {
                    case 551:
                        if ("layout/view_bind_phone_success_0".equals(tag)) {
                            return new z5b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_bind_phone_success is invalid. Received: "));
                        return null;
                    case 552:
                        if ("layout/view_book_cover_0".equals(tag)) {
                            return new e6b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_book_cover is invalid. Received: "));
                        return null;
                    case 553:
                        if ("layout/view_catalog_layout_0".equals(tag)) {
                            return new j6b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_catalog_layout is invalid. Received: "));
                        return null;
                    case 554:
                        if (!"layout/view_category_filter_sticky_v2_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_category_filter_sticky_v2 is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM4 = w7b.m(view, 3, null, l6b.s);
                        l6b l6bVar = new l6b(null, view, (AppCompatTextView) objArrM4[1]);
                        l6bVar.r = -1L;
                        ((ConstraintLayout) objArrM4[0]).setTag(null);
                        view.setTag(R.id.dataBinding, l6bVar);
                        l6bVar.k();
                        return l6bVar;
                    case 555:
                        if ("layout/view_complete_play_reward_0".equals(tag)) {
                            return new f7b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_complete_play_reward is invalid. Received: "));
                        return null;
                    case 556:
                        if (!"layout/view_continue_to_watch_top_hint_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_continue_to_watch_top_hint is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM5 = w7b.m(view, 5, null, p7b.u);
                        p7b p7bVar = new p7b(null, view, (AppCompatTextView) objArrM5[4], (AppCompatTextView) objArrM5[3], (View) objArrM5[1]);
                        p7bVar.t = -1L;
                        ((ConstraintLayout) objArrM5[0]).setTag(null);
                        view.setTag(R.id.dataBinding, p7bVar);
                        p7bVar.k();
                        return p7bVar;
                    case 557:
                        if ("layout/view_continue_watch_layout_0".equals(tag)) {
                            return new q7b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_continue_watch_layout is invalid. Received: "));
                        return null;
                    case 558:
                        if (!"layout/view_create_watchlist_layout_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_create_watchlist_layout is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM6 = w7b.m(view, 3, null, r7b.r);
                        r7b r7bVar = new r7b(view, 0, null);
                        r7bVar.q = -1L;
                        ((ConstraintLayout) objArrM6[0]).setTag(null);
                        view.setTag(R.id.dataBinding, r7bVar);
                        r7bVar.k();
                        return r7bVar;
                    case 559:
                        if (!"layout/view_cur_vote_count_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_cur_vote_count is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM7 = w7b.m(view, 12, null, t7b.z);
                        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM7[0];
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrM7[8];
                        ImageView imageView = (ImageView) objArrM7[11];
                        t7b t7bVar = new t7b(null, view, constraintLayout, constraintLayout2, imageView, (AppCompatTextView) objArrM7[6], (AppCompatTextView) objArrM7[7], (AppCompatTextView) objArrM7[3], (AppCompatTextView) objArrM7[10], (AppCompatTextView) objArrM7[5]);
                        t7bVar.y = -1L;
                        t7bVar.q.setTag(null);
                        view.setTag(R.id.dataBinding, t7bVar);
                        t7bVar.k();
                        return t7bVar;
                    case 560:
                        if ("layout/view_delete_history_0".equals(tag)) {
                            return new y7b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_delete_history is invalid. Received: "));
                        return null;
                    case 561:
                        if ("layout/view_delete_library_0".equals(tag)) {
                            return new a8b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_delete_library is invalid. Received: "));
                        return null;
                    case TTAdConstant.STYLE_SIZE_RADIO_9_16 /* 562 */:
                        if (!"layout/view_discover_category_filter_sticky_v2_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_discover_category_filter_sticky_v2 is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM8 = w7b.m(view, 3, null, c8b.s);
                        c8b c8bVar = new c8b(null, view, (AppCompatTextView) objArrM8[1]);
                        c8bVar.r = -1L;
                        ((ConstraintLayout) objArrM8[0]).setTag(null);
                        view.setTag(R.id.dataBinding, c8bVar);
                        c8bVar.k();
                        return c8bVar;
                    case 563:
                        if (!"layout/view_discover_category_filter_v2_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_discover_category_filter_v2 is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM9 = w7b.m(view, 2, null, e8b.s);
                        e8b e8bVar = new e8b(null, view, (CategoryFilterViewV2) objArrM9[1]);
                        e8bVar.r = -1L;
                        ((LinearLayout) objArrM9[0]).setTag(null);
                        view.setTag(R.id.dataBinding, e8bVar);
                        e8bVar.k();
                        return e8bVar;
                    case 564:
                        if ("layout/view_discover_filter_layout_0".equals(tag)) {
                            return new f8b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_discover_filter_layout is invalid. Received: "));
                        return null;
                    case 565:
                        if ("layout/view_discover_second_layout_0".equals(tag)) {
                            return new g8b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_discover_second_layout is invalid. Received: "));
                        return null;
                    case 566:
                        if ("layout/view_earn_reward_bubble_animator_layout_0".equals(tag)) {
                            return new j8b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_earn_reward_bubble_animator_layout is invalid. Received: "));
                        return null;
                    case 567:
                        if ("layout/view_earn_reward_guide_float_layout_0".equals(tag)) {
                            return new k8b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_earn_reward_guide_float_layout is invalid. Received: "));
                        return null;
                    case 568:
                        if ("layout/view_for_you_guide_0".equals(tag)) {
                            return new w8b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_for_you_guide is invalid. Received: "));
                        return null;
                    case 569:
                        if ("layout/view_for_you_two_player_layout_0".equals(tag)) {
                            return new x8b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_for_you_two_player_layout is invalid. Received: "));
                        return null;
                    case 570:
                        if ("layout/view_foryou_continue_watch_card_layout_0".equals(tag)) {
                            return new z8b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_foryou_continue_watch_card_layout is invalid. Received: "));
                        return null;
                    case 571:
                        if (!"layout/view_grid_series_combine_cover_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_grid_series_combine_cover is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM10 = w7b.m(view, 5, null, b9b.w);
                        b9b b9bVar = new b9b(null, view, (ConstraintLayout) objArrM10[0], (AppCompatTextView) objArrM10[4], (View) objArrM10[1], (SeriesCombineCoverImageView) objArrM10[3], (View) objArrM10[2]);
                        b9bVar.v = -1L;
                        b9bVar.q.setTag(null);
                        view.setTag(R.id.dataBinding, b9bVar);
                        b9bVar.k();
                        return b9bVar;
                    case 572:
                        if (!"layout/view_grid_series_combine_cover_v2_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_grid_series_combine_cover_v2 is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM11 = w7b.m(view, 5, null, d9b.w);
                        d9b d9bVar = new d9b(null, view, (ConstraintLayout) objArrM11[0], (AppCompatTextView) objArrM11[4], (AppCompatTextView) objArrM11[3], (SeriesCombineCoverImageView) objArrM11[2], (View) objArrM11[1]);
                        d9bVar.v = -1L;
                        d9bVar.q.setTag(null);
                        view.setTag(R.id.dataBinding, d9bVar);
                        d9bVar.k();
                        return d9bVar;
                    case 573:
                        if ("layout/view_have_vip_head_layout_0".equals(tag)) {
                            return new l9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_have_vip_head_layout is invalid. Received: "));
                        return null;
                    case 574:
                        if (!"layout/view_hd_over_layout_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_hd_over_layout is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM12 = w7b.m(view, 1, null, null);
                        k7 k7Var4 = new k7(obj, view, i7, i6);
                        k7Var4.r = -1L;
                        ((ConstraintLayout) objArrM12[0]).setTag(null);
                        view.setTag(R.id.dataBinding, k7Var4);
                        k7Var4.k();
                        return k7Var4;
                    case 575:
                        if ("layout/view_history_guide_layout_0".equals(tag)) {
                            return new n9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_history_guide_layout is invalid. Received: "));
                        return null;
                    case 576:
                        if ("layout/view_interact_player_options_panel_0".equals(tag)) {
                            return new u9b(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_interact_player_options_panel is invalid. Received: "));
                        return null;
                    case 577:
                        if ("layout/view_item_hall_base_group_v2_layout_0".equals(tag)) {
                            return new v9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_item_hall_base_group_v2_layout is invalid. Received: "));
                        return null;
                    case 578:
                        if ("layout/view_item_hall_plant_grass_series_list_layout_0".equals(tag)) {
                            return new w9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_item_hall_plant_grass_series_list_layout is invalid. Received: "));
                        return null;
                    case 579:
                        if ("layout/view_item_hall_today_update_group_layout_0".equals(tag)) {
                            return new x9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_item_hall_today_update_group_layout is invalid. Received: "));
                        return null;
                    case 580:
                        if ("layout/view_item_hall_today_update_group_v2_layout_0".equals(tag)) {
                            return new y9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_item_hall_today_update_group_v2_layout is invalid. Received: "));
                        return null;
                    case 581:
                        if ("layout/view_item_hall_watch_history_group_layout_0".equals(tag)) {
                            return new z9b(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_item_hall_watch_history_group_layout is invalid. Received: "));
                        return null;
                    case 582:
                        if ("layout/view_ko_level_tag_layout_0".equals(tag)) {
                            return new bab(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_ko_level_tag_layout is invalid. Received: "));
                        return null;
                    case 583:
                        if ("layout/view_lottery_floating_0".equals(tag)) {
                            return new hab(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_lottery_floating is invalid. Received: "));
                        return null;
                    case 584:
                        if ("layout/view_my_list_books_edit_0".equals(tag)) {
                            return new hbb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_my_list_books_edit is invalid. Received: "));
                        return null;
                    case 585:
                        if ("layout/view_my_list_layout_0".equals(tag)) {
                            return new ibb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_my_list_layout is invalid. Received: "));
                        return null;
                    case 586:
                        if ("layout/view_my_vip_subscribe_vip_holder_layout_0".equals(tag)) {
                            return new jbb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_my_vip_subscribe_vip_holder_layout is invalid. Received: "));
                        return null;
                    case 587:
                        if ("layout/view_native_ad_item_layout_0".equals(tag)) {
                            return new kbb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_native_ad_item_layout is invalid. Received: "));
                        return null;
                    case 588:
                        if ("layout/view_new_delete_book_layout_0".equals(tag)) {
                            return new mbb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_delete_book_layout is invalid. Received: "));
                        return null;
                    case 589:
                        if ("layout/view_new_delete_history_0".equals(tag)) {
                            return new obb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_delete_history is invalid. Received: "));
                        return null;
                    case 590:
                        if (!"layout/view_new_edit_bottom_action_layout_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_new_edit_bottom_action_layout is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM13 = w7b.m(view, 7, null, qbb.x);
                        qbb qbbVar = new qbb(null, view, (CheckBox) objArrM13[2], (LinearLayout) objArrM13[1], (ImageView) objArrM13[5], (LinearLayout) objArrM13[4], (TextView) objArrM13[6], (TextView) objArrM13[3]);
                        qbbVar.w = -1L;
                        ((ConstraintLayout) objArrM13[0]).setTag(null);
                        view.setTag(R.id.dataBinding, qbbVar);
                        qbbVar.k();
                        return qbbVar;
                    case 591:
                        if ("layout/view_new_my_list_delete_layout_0".equals(tag)) {
                            return new sbb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_my_list_delete_layout is invalid. Received: "));
                        return null;
                    case 592:
                        if ("layout/view_new_my_list_layout_0".equals(tag)) {
                            return new tbb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_my_list_layout is invalid. Received: "));
                        return null;
                    case 593:
                        if ("layout/view_new_my_list_watchlist_edit_layout_0".equals(tag)) {
                            return new ubb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_my_list_watchlist_edit_layout is invalid. Received: "));
                        return null;
                    case 594:
                        if ("layout/view_new_payment_method_layout_0".equals(tag)) {
                            return new wbb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_payment_method_layout is invalid. Received: "));
                        return null;
                    case 595:
                        if ("layout/view_new_player_panel_0".equals(tag)) {
                            return new xbb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_player_panel is invalid. Received: "));
                        return null;
                    case 596:
                        if ("layout/view_plant_grass_series_combine_layout_0".equals(tag)) {
                            return new vcb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_plant_grass_series_combine_layout is invalid. Received: "));
                        return null;
                    case 597:
                        if (!"layout/view_play_watch_task_float_test3_layout_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_play_watch_task_float_test3_layout is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM14 = w7b.m(view, 9, null, xcb.A);
                        xcb xcbVar = new xcb(null, view, (TextView) objArrM14[5], (TextView) objArrM14[6], (ConstraintLayout) objArrM14[0], (ImageView) objArrM14[4], (AnimatablePillProgressView) objArrM14[1], (LottieAnimationView) objArrM14[8], (ConstraintLayout) objArrM14[7], (AppCompatTextView) objArrM14[3], (AppCompatTextView) objArrM14[2]);
                        xcbVar.z = -1L;
                        xcbVar.s.setTag(null);
                        view.setTag(R.id.dataBinding, xcbVar);
                        xcbVar.k();
                        return xcbVar;
                    case 598:
                        if ("layout/view_player_speed_layout_0".equals(tag)) {
                            return new ycb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_player_speed_layout is invalid. Received: "));
                        return null;
                    case CommonGatewayClient.CODE_599 /* 599 */:
                        if ("layout/view_preference_saved_tip_0".equals(tag)) {
                            return new ddb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_preference_saved_tip is invalid. Received: "));
                        return null;
                    case 600:
                        if ("layout/view_profile_v2_wallet_asset_0".equals(tag)) {
                            return new edb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_profile_v2_wallet_asset is invalid. Received: "));
                        return null;
                    default:
                        return null;
                }
            case 12:
                switch (i3) {
                    case 601:
                        if ("layout/view_promotion_layout_0".equals(tag)) {
                            return new gdb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_promotion_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_MIDPOINT_VALUE:
                        if (!"layout/view_resume_subscription_module_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_resume_subscription_module is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM15 = w7b.m(view, 3, null, mdb.v);
                        mdb mdbVar = new mdb(null, view, (LinearLayout) objArrM15[2], (LinearLayout) objArrM15[0], (AppCompatTextView) objArrM15[1]);
                        mdbVar.u = -1L;
                        mdbVar.r.setTag(null);
                        view.setTag(R.id.dataBinding, mdbVar);
                        mdbVar.k();
                        return mdbVar;
                    case EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE:
                        if ("layout/view_reward_float_web_layout_0".equals(tag)) {
                            return new ndb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_reward_float_web_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_COMPLETE_VALUE:
                        if (!"layout/view_serial_before_complete_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_serial_before_complete is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM16 = w7b.m(view, 11, null, pdb.B);
                        pdb pdbVar = new pdb(null, view, (LinearLayout) objArrM16[7], (ConstraintLayout) objArrM16[2], (FrameLayout) objArrM16[10], (ImageView) objArrM16[8], (ImageView) objArrM16[1], (AppCompatTextView) objArrM16[9], (AppCompatTextView) objArrM16[6], (AppCompatTextView) objArrM16[5], (AppCompatTextView) objArrM16[4], (AppCompatTextView) objArrM16[3]);
                        pdbVar.A = -1L;
                        ((ConstraintLayout) objArrM16[0]).setTag(null);
                        view.setTag(R.id.dataBinding, pdbVar);
                        pdbVar.k();
                        return pdbVar;
                    case EVENT_TYPE_EXTENDED_MUTE_VALUE:
                        if ("layout/view_series_combine_cover_0".equals(tag)) {
                            return new rdb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_series_combine_cover is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_UNMUTE_VALUE:
                        if ("layout/view_series_combine_cover_v2_0".equals(tag)) {
                            return new tdb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_series_combine_cover_v2 is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_SKIP_VALUE:
                        if ("layout/view_splash_skip_0".equals(tag)) {
                            return new wdb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_splash_skip is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_PAUSE_VALUE:
                        if ("layout/view_stub_layout_seek_thumbnail_0".equals(tag)) {
                            return new deb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_stub_layout_seek_thumbnail is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_REWIND_VALUE:
                        if ("layout/view_stub_mark_layout_0".equals(tag)) {
                            return new eeb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_stub_mark_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_RESUME_VALUE:
                        if (!"layout/view_subscribe_limit_time_discount_float_layout_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_subscribe_limit_time_discount_float_layout is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM17 = w7b.m(view, 5, null, ieb.v);
                        ieb iebVar = new ieb(null, view, (ConstraintLayout) objArrM17[0], (SVGAImageView) objArrM17[3], (AppCompatTextView) objArrM17[4], (View) objArrM17[1]);
                        iebVar.u = -1L;
                        iebVar.q.setTag(null);
                        view.setTag(R.id.dataBinding, iebVar);
                        iebVar.k();
                        return iebVar;
                    case EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE:
                        if ("layout/view_test_player_0".equals(tag)) {
                            return new meb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_test_player is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_EXPAND_VALUE:
                        if ("layout/view_ugc_selected_panel_0".equals(tag)) {
                            return new veb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_ugc_selected_panel is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_COLLAPSE_VALUE:
                        if (!"layout/view_unlock_panel_balance_layout_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_unlock_panel_balance_layout is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM18 = w7b.m(view, 14, null, xeb.E);
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrM18[0];
                        ImageView imageView2 = (ImageView) objArrM18[12];
                        xeb xebVar = new xeb(null, view, constraintLayout3, imageView2, (ImageView) objArrM18[8], (ImageView) objArrM18[5], (ConstraintLayout) objArrM18[3], (TextView) objArrM18[13], (TextView) objArrM18[11], (TextView) objArrM18[4], (TextView) objArrM18[9], (TextView) objArrM18[6], (TextView) objArrM18[7], (View) objArrM18[1], (View) objArrM18[2]);
                        xebVar.D = -1L;
                        xebVar.q.setTag(null);
                        view.setTag(R.id.dataBinding, xebVar);
                        xebVar.k();
                        return xebVar;
                    case EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE:
                        if ("layout/view_user_avatar_layout_0".equals(tag)) {
                            return new yeb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_user_avatar_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_CLOSE_VALUE:
                        if ("layout/view_vip_container_layout_0".equals(tag)) {
                            return new nfb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_vip_container_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_CREATIVE_VIEW_VALUE:
                        if ("layout/view_vip_discount_des_layout_0".equals(tag)) {
                            return new ofb(view);
                        }
                        zg0.p(y02.m(tag, "The tag for view_vip_discount_des_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE:
                        if ("layout/view_vip_reward_bubble_layout_0".equals(tag)) {
                            return new qfb(new View[]{view});
                        }
                        zg0.p(y02.m(tag, "The tag for view_vip_reward_bubble_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE:
                        if (!"layout/view_vote_entrance_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_vote_entrance is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM19 = w7b.m(view, 10, null, sfb.y);
                        ImageView imageView3 = (ImageView) objArrM19[9];
                        ImageView imageView4 = (ImageView) objArrM19[2];
                        sfb sfbVar = new sfb(null, view, imageView3, imageView4, (LinearLayout) objArrM19[6], (VoteCountDownText) objArrM19[5], (AppCompatTextView) objArrM19[4], (AppCompatTextView) objArrM19[8], (View) objArrM19[3]);
                        sfbVar.x = -1L;
                        ((ConstraintLayout) objArrM19[0]).setTag(null);
                        view.setTag(R.id.dataBinding, sfbVar);
                        sfbVar.k();
                        return sfbVar;
                    case EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE:
                        if (!"layout/view_watch_task_retract_guide_0".equals(tag)) {
                            zg0.p(y02.m(tag, "The tag for view_watch_task_retract_guide is invalid. Received: "));
                            return null;
                        }
                        Object[] objArrM20 = w7b.m(view, 3, null, ufb.u);
                        ufb ufbVar = new ufb(null, view, (ConstraintLayout) objArrM20[0], (AppCompatImageView) objArrM20[1], (AppCompatTextView) objArrM20[2]);
                        ufbVar.t = -1L;
                        ufbVar.q.setTag(null);
                        view.setTag(R.id.dataBinding, ufbVar);
                        ufbVar.k();
                        return ufbVar;
                    default:
                        return null;
                }
            default:
                return null;
        }
    }

    @Override // defpackage.o02
    public final w7b c(View[] viewArr, int i2) {
        int i3;
        if (viewArr.length != 0 && (i3 = a.get(i2)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag != null) {
                switch (i3) {
                    case 525:
                        if ("layout/merge_layout_player_control_foryou_group2_0".equals(tag)) {
                            return new hi6(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for merge_layout_player_control_foryou_group2 is invalid. Received: "));
                        return null;
                    case 526:
                        if ("layout/merge_layout_player_control_foryou_playlist_0".equals(tag)) {
                            return new ii6(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for merge_layout_player_control_foryou_playlist is invalid. Received: "));
                        return null;
                    case 532:
                        if ("layout/player_control_view_land_0".equals(tag)) {
                            return new gx7(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for player_control_view_land is invalid. Received: "));
                        return null;
                    case 533:
                        if ("layout/player_control_view_layout2_0".equals(tag)) {
                            return new ix7(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for player_control_view_layout2 is invalid. Received: "));
                        return null;
                    case 552:
                        if ("layout/view_book_cover_0".equals(tag)) {
                            return new e6b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_book_cover is invalid. Received: "));
                        return null;
                    case 553:
                        if ("layout/view_catalog_layout_0".equals(tag)) {
                            return new j6b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_catalog_layout is invalid. Received: "));
                        return null;
                    case 555:
                        if ("layout/view_complete_play_reward_0".equals(tag)) {
                            return new f7b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_complete_play_reward is invalid. Received: "));
                        return null;
                    case 557:
                        if ("layout/view_continue_watch_layout_0".equals(tag)) {
                            return new q7b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_continue_watch_layout is invalid. Received: "));
                        return null;
                    case 560:
                        if ("layout/view_delete_history_0".equals(tag)) {
                            return new y7b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_delete_history is invalid. Received: "));
                        return null;
                    case 561:
                        if ("layout/view_delete_library_0".equals(tag)) {
                            return new a8b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_delete_library is invalid. Received: "));
                        return null;
                    case 566:
                        if ("layout/view_earn_reward_bubble_animator_layout_0".equals(tag)) {
                            return new j8b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_earn_reward_bubble_animator_layout is invalid. Received: "));
                        return null;
                    case 568:
                        if ("layout/view_for_you_guide_0".equals(tag)) {
                            return new w8b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_for_you_guide is invalid. Received: "));
                        return null;
                    case 570:
                        if ("layout/view_foryou_continue_watch_card_layout_0".equals(tag)) {
                            return new z8b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_foryou_continue_watch_card_layout is invalid. Received: "));
                        return null;
                    case 576:
                        if ("layout/view_interact_player_options_panel_0".equals(tag)) {
                            return new u9b(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_interact_player_options_panel is invalid. Received: "));
                        return null;
                    case 582:
                        if ("layout/view_ko_level_tag_layout_0".equals(tag)) {
                            return new bab(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_ko_level_tag_layout is invalid. Received: "));
                        return null;
                    case 584:
                        if ("layout/view_my_list_books_edit_0".equals(tag)) {
                            return new hbb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_my_list_books_edit is invalid. Received: "));
                        return null;
                    case 585:
                        if ("layout/view_my_list_layout_0".equals(tag)) {
                            return new ibb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_my_list_layout is invalid. Received: "));
                        return null;
                    case 588:
                        if ("layout/view_new_delete_book_layout_0".equals(tag)) {
                            return new mbb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_delete_book_layout is invalid. Received: "));
                        return null;
                    case 589:
                        if ("layout/view_new_delete_history_0".equals(tag)) {
                            return new obb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_delete_history is invalid. Received: "));
                        return null;
                    case 591:
                        if ("layout/view_new_my_list_delete_layout_0".equals(tag)) {
                            return new sbb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_my_list_delete_layout is invalid. Received: "));
                        return null;
                    case 592:
                        if ("layout/view_new_my_list_layout_0".equals(tag)) {
                            return new tbb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_my_list_layout is invalid. Received: "));
                        return null;
                    case 593:
                        if ("layout/view_new_my_list_watchlist_edit_layout_0".equals(tag)) {
                            return new ubb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_my_list_watchlist_edit_layout is invalid. Received: "));
                        return null;
                    case 594:
                        if ("layout/view_new_payment_method_layout_0".equals(tag)) {
                            return new wbb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_new_payment_method_layout is invalid. Received: "));
                        return null;
                    case CommonGatewayClient.CODE_599 /* 599 */:
                        if ("layout/view_preference_saved_tip_0".equals(tag)) {
                            return new ddb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_preference_saved_tip is invalid. Received: "));
                        return null;
                    case 601:
                        if ("layout/view_promotion_layout_0".equals(tag)) {
                            return new gdb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_promotion_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_SKIP_VALUE:
                        if ("layout/view_splash_skip_0".equals(tag)) {
                            return new wdb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_splash_skip is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE:
                        if ("layout/view_test_player_0".equals(tag)) {
                            return new meb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_test_player is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE:
                        if ("layout/view_user_avatar_layout_0".equals(tag)) {
                            return new yeb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_user_avatar_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_CLOSE_VALUE:
                        if ("layout/view_vip_container_layout_0".equals(tag)) {
                            return new nfb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_vip_container_layout is invalid. Received: "));
                        return null;
                    case EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE:
                        if ("layout/view_vip_reward_bubble_layout_0".equals(tag)) {
                            return new qfb(viewArr);
                        }
                        zg0.p(y02.m(tag, "The tag for view_vip_reward_bubble_layout is invalid. Received: "));
                        return null;
                }
            }
            my5.h("view must have a tag");
        }
        return null;
    }

    @Override // defpackage.o02
    public final int d(String str) {
        Integer num = (Integer) u02.a.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }
}
