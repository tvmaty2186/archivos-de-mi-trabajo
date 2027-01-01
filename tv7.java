package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.VoteEntrance;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.d;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.SharedPUtil$SerialBookFollowGuideScene;
import com.newleaf.app.android.victor.util.g;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tv7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ tv7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01e8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String chapter_id;
        String book_id;
        String chapter_id2;
        String book_id2;
        VoteEntrance vote_entrance;
        String chapter_id3;
        String book_id3;
        String str;
        String t_book_id;
        String chapter_id4;
        String book_id4;
        int i2;
        int serial_status;
        String t_book_id2;
        String chapter_id5;
        String book_id5;
        int i3 = this.a;
        int i4 = 3;
        int i5 = 5;
        int i6 = 26;
        int i7 = 2;
        int i8 = 0;
        int i9 = 1;
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i3) {
            case 0:
                int i10 = PlayerContainerView2.m0;
                playerContainerView2.W0(true);
                return Unit.a;
            case 1:
                a aVar = playerContainerView2.f2248i;
                if (aVar != null) {
                    aVar.o();
                }
                if (playerContainerView2.getMViewModel().e1 == 1) {
                    c cVar = lt8.a;
                    EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                    String str2 = (episodeEntity == null || (book_id2 = episodeEntity.getBook_id()) == null) ? "" : book_id2;
                    EpisodeEntity episodeEntity2 = playerContainerView2.getMViewModel().F;
                    String str3 = (episodeEntity2 == null || (chapter_id2 = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id2;
                    EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
                    cVar.C0("click_free_trial", "", str2, episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0, str3, playerContainerView2.getReportVideoRealQuality(), playerContainerView2.getMViewModel().R0);
                } else if (playerContainerView2.getMViewModel().e1 == 2) {
                    c cVar2 = lt8.a;
                    EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
                    String str4 = (episodeEntity4 == null || (book_id = episodeEntity4.getBook_id()) == null) ? "" : book_id;
                    EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
                    String str5 = (episodeEntity5 == null || (chapter_id = episodeEntity5.getChapter_id()) == null) ? "" : chapter_id;
                    EpisodeEntity episodeEntity6 = playerContainerView2.getMViewModel().F;
                    cVar2.C0("click_trial_end", "", str4, episodeEntity6 != null ? episodeEntity6.getSerial_number() : 0, str5, playerContainerView2.getReportVideoRealQuality(), playerContainerView2.getMViewModel().R0);
                }
                return Unit.a;
            case 2:
                int i11 = PlayerContainerView2.m0;
                try {
                    Activity activityD = os6.a.d();
                    activityD.getClass();
                    w supportFragmentManager = ((AppCompatActivity) activityD).getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    uv7 uv7Var = new uv7(playerContainerView2, i5);
                    EpisodeVoteDialog episodeVoteDialog = new EpisodeVoteDialog();
                    Bundle bundle = new Bundle();
                    Arguments arguments = new Arguments(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
                    uv7Var.invoke(arguments);
                    Unit unit = Unit.a;
                    bundle.putParcelable("argument_extra", arguments);
                    episodeVoteDialog.setArguments(bundle);
                    episodeVoteDialog.D(supportFragmentManager);
                    playerContainerView2.u = episodeVoteDialog;
                    episodeVoteDialog.g = new tv7(playerContainerView2, 14);
                    if (playerContainerView2.R.isPlaying() || playerContainerView2.R.getPlayState() == 4) {
                        playerContainerView2.h0 = true;
                        rp4.a(playerContainerView2, "PlayerContainerView2.showVoteDialog", 6);
                    }
                    EpisodeEntity episodeEntity7 = playerContainerView2.getMViewModel().F;
                    String str6 = (episodeEntity7 == null || (book_id3 = episodeEntity7.getBook_id()) == null) ? "" : book_id3;
                    EpisodeEntity episodeEntity8 = playerContainerView2.getMViewModel().F;
                    String str7 = (episodeEntity8 == null || (chapter_id3 = episodeEntity8.getChapter_id()) == null) ? "" : chapter_id3;
                    EpisodeEntity episodeEntity9 = playerContainerView2.getMViewModel().F;
                    int serial_number = episodeEntity9 != null ? episodeEntity9.getSerial_number() : 0;
                    PlayletEntity playletEntity = playerContainerView2.getMViewModel().E;
                    p57.p("click", "chap_play_scene", "player", str6, str7, serial_number, (playletEntity == null || (vote_entrance = playletEntity.getVote_entrance()) == null) ? 0 : vote_entrance.getVote_number(), 0, 0, 0, 0, null, null, null, 0, 32640);
                    break;
                } catch (Exception e) {
                    zy5 zy5Var = zy5.a;
                    yz0.D("onVoteClick exception ==>", e);
                }
                return Unit.a;
            case 3:
                playerContainerView2.R.t();
                return Unit.a;
            case 4:
                playerContainerView2.R.e();
                return Unit.a;
            case 5:
                int i12 = PlayerContainerView2.m0;
                playerContainerView2.U0(true);
                return Unit.a;
            case 6:
                int i13 = PlayerContainerView2.m0;
                playerContainerView2.U0(false);
                return Unit.a;
            case 7:
                return playerContainerView2.R;
            case 8:
                a aVar2 = playerContainerView2.f2248i;
                if (aVar2 != null) {
                    h hVar = aVar2.b;
                    PlayerContainerView2 playerContainerView3 = aVar2.d;
                    if (hVar != null && hVar.E != null) {
                        EpisodeEntity episodeEntity10 = hVar.F;
                        if (episodeEntity10 == null || episodeEntity10.getIs_lock() != 1 || hVar.X()) {
                            oq8 t = playerContainerView3.getT();
                            PlayerMoreDialog playerMoreDialog = aVar2.e;
                            if (playerMoreDialog != null) {
                                playerMoreDialog.dismissAllowingStateLoss();
                            }
                            if (hVar.V0.size() <= 1) {
                                str = TJAdUnitConstants.String.FALSE;
                            } else if (t == null || t.k != 0) {
                                str = (t != null ? Integer.valueOf(t.k) : null) + "p";
                            } else {
                                str = ji1.o(R.string.auto) + "(" + Integer.valueOf(t.l) + "p)";
                            }
                            PlayerMoreDialog playerMoreDialog2 = new PlayerMoreDialog();
                            float f = hVar.Y0;
                            String str8 = hVar.Z0;
                            if (str8 == null) {
                                str8 = "";
                            }
                            int j = playerContainerView3.getJ();
                            playerMoreDialog2.n = 1;
                            playerMoreDialog2.o = f;
                            playerMoreDialog2.p = str;
                            playerMoreDialog2.q = str8;
                            playerMoreDialog2.r = j;
                            aVar2.e = playerMoreDialog2;
                            playerMoreDialog2.m = playerContainerView3;
                            tp4.D(playerContainerView3.getR(), false, false, 4);
                            PlayerMoreDialog playerMoreDialog3 = aVar2.e;
                            if (playerMoreDialog3 != null) {
                                playerMoreDialog3.g = new ev7(aVar2, i8);
                                playerMoreDialog3.f2187h = new r55(i6, aVar2, playerMoreDialog3);
                                playerMoreDialog3.j = new ev7(aVar2, i9);
                                playerMoreDialog3.l = new ev7(aVar2, i7);
                                playerMoreDialog3.k = new ev7(aVar2, i4);
                            }
                            if (playerMoreDialog3 != null) {
                                Context context = aVar2.a;
                                context.getClass();
                                playerMoreDialog3.show(((FragmentActivity) context).getSupportFragmentManager(), "PlayerMenuDialog");
                            }
                            playerContainerView3.getR().B();
                            String str9 = hVar.Z0;
                            if (str9 != null && str9.length() > 0 && !pq8.a()) {
                                g58 g58Var = g.b;
                                if (g58Var == null) {
                                    Intrinsics.h("preferences");
                                    throw null;
                                }
                                g58Var.g("user_configure_valid_language_record", true);
                                pq8.b = Boolean.TRUE;
                            }
                            c cVar3 = lt8.a;
                            EpisodeEntity episodeEntity11 = hVar.F;
                            String str10 = (episodeEntity11 == null || (book_id4 = episodeEntity11.getBook_id()) == null) ? "" : book_id4;
                            EpisodeEntity episodeEntity12 = hVar.F;
                            String str11 = (episodeEntity12 == null || (chapter_id4 = episodeEntity12.getChapter_id()) == null) ? "" : chapter_id4;
                            EpisodeEntity episodeEntity13 = hVar.F;
                            int serial_number2 = episodeEntity13 != null ? episodeEntity13.getSerial_number() : 0;
                            EpisodeEntity episodeEntity14 = hVar.F;
                            String str12 = (episodeEntity14 == null || (t_book_id = episodeEntity14.getT_book_id()) == null) ? "" : t_book_id;
                            EpisodeEntity episodeEntity15 = hVar.F;
                            cVar3.D0("open", "player", serial_number2, "chap_play_scene", str10, episodeEntity15 != null ? Integer.valueOf(episodeEntity15.getVideo_type()) : null, Integer.valueOf(hVar.I), str11, str12);
                        } else {
                            playerContainerView3.a1();
                        }
                    }
                }
                return Unit.a;
            case 9:
                int i14 = PlayerContainerView2.m0;
                playerContainerView2.R0();
                EpisodeEntity episodeEntity16 = playerContainerView2.getMViewModel().F;
                if (episodeEntity16 != null) {
                    PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                    if (playletEntity2 == null || !xxa.a.i0() || 1 > (serial_status = playletEntity2.getSerial_status()) || serial_status >= 3) {
                        i2 = 0;
                    } else {
                        g gVar = g.a;
                        if (g.U(SharedPUtil$SerialBookFollowGuideScene.CATALOG)) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                    }
                    c cVar4 = lt8.a;
                    String book_id6 = episodeEntity16.getBook_id();
                    String chapter_id6 = episodeEntity16.getChapter_id();
                    int serial_number3 = episodeEntity16.getSerial_number();
                    int i15 = episodeEntity16.getIs_lock() == 1 ? 0 : 1;
                    String t_book_id3 = episodeEntity16.getT_book_id();
                    int i16 = playerContainerView2.getMViewModel().F1;
                    List list = playerContainerView2.getMViewModel().o0;
                    int serial_status2 = playletEntity2 != null ? playletEntity2.getSerial_status() : 0;
                    Type type = rd8.a;
                    Map mapA = rd8.a(playletEntity2 != null ? playletEntity2.getUpdate_schedule() : null);
                    if (mapA == null) {
                        mapA = b.d();
                    }
                    c.J0(cVar4, "chap_play_scene", "player", "list_click", book_id6, chapter_id6, serial_number3, i15, t_book_id3, null, null, i16, list, serial_status2, mapA, i2, 768);
                }
                return Unit.a;
            case 10:
                a aVar3 = playerContainerView2.f2248i;
                if (aVar3 != null) {
                    h hVar2 = aVar3.b;
                    PlayerContainerView2 playerContainerView4 = aVar3.d;
                    if (hVar2 != null) {
                        oq8 t2 = playerContainerView4.getT();
                        tp4.D(playerContainerView4.getR(), false, false, 4);
                        PlayerSpeedLandDialog playerSpeedLandDialog = new PlayerSpeedLandDialog();
                        aVar3.f = playerSpeedLandDialog;
                        if (t2 != null) {
                            playerSpeedLandDialog.d = t2.b;
                        }
                        playerSpeedLandDialog.g = new ev7(aVar3, i5);
                        playerSpeedLandDialog.f = new gv7(aVar3, t2, i9);
                        Context context2 = aVar3.a;
                        context2.getClass();
                        w supportFragmentManager2 = ((AppCompatActivity) context2).getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        if (!supportFragmentManager2.N()) {
                            playerSpeedLandDialog.show(supportFragmentManager2, PlayerSpeedLandDialog.class.getName());
                        }
                        c cVar5 = lt8.a;
                        EpisodeEntity episodeEntity17 = hVar2.F;
                        String str13 = (episodeEntity17 == null || (book_id5 = episodeEntity17.getBook_id()) == null) ? "" : book_id5;
                        EpisodeEntity episodeEntity18 = hVar2.F;
                        String str14 = (episodeEntity18 == null || (chapter_id5 = episodeEntity18.getChapter_id()) == null) ? "" : chapter_id5;
                        EpisodeEntity episodeEntity19 = hVar2.F;
                        int serial_number4 = episodeEntity19 != null ? episodeEntity19.getSerial_number() : 0;
                        EpisodeEntity episodeEntity20 = hVar2.F;
                        String str15 = (episodeEntity20 == null || (t_book_id2 = episodeEntity20.getT_book_id()) == null) ? "" : t_book_id2;
                        PlayerSpeedLandDialog playerSpeedLandDialog2 = aVar3.f;
                        cVar5.G0(serial_number4, "panel_show", "chap_play_scene", "player", str13, str14, str15, String.valueOf(playerSpeedLandDialog2 != null ? Float.valueOf(playerSpeedLandDialog2.d) : null));
                    }
                }
                return Unit.a;
            case 11:
                playerContainerView2.j = null;
                if (!playerContainerView2.isUserPause) {
                    rp4.c(playerContainerView2, false, null, false, 7);
                }
                return Unit.a;
            case 12:
                ExitRecommendV3Dialog exitRecommendV3Dialog = playerContainerView2.g;
                if (exitRecommendV3Dialog != null) {
                    exitRecommendV3Dialog.dismissAllowingStateLoss();
                }
                Context context3 = playerContainerView2.getContext();
                context3.getClass();
                ((AppCompatActivity) context3).finish();
                return Unit.a;
            case 13:
                return Integer.valueOf(playerContainerView2.mCurrentPosition);
            case 14:
                if (playerContainerView2.h0) {
                    rp4.c(playerContainerView2, false, null, false, 7);
                }
                playerContainerView2.h0 = false;
                return Unit.a;
            case 15:
                return PlayerContainerView2.o(playerContainerView2);
            case 16:
                return Boolean.valueOf(PlayerContainerView2.p(playerContainerView2));
            case 17:
                int i17 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().N1.setValue(Boolean.FALSE);
                playerContainerView2.playerLayoutManager.e = true;
                return Unit.a;
            case 18:
                int i18 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().N1.setValue(Boolean.TRUE);
                playerContainerView2.playerLayoutManager.e = false;
                playerContainerView2.s0();
                return Unit.a;
            case 19:
                playerContainerView2.playerLayoutManager.e = true;
                return Unit.a;
            case 20:
                int i19 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().N1.setValue(Boolean.FALSE);
                return Unit.a;
            case 21:
                return PlayerContainerView2.m(playerContainerView2);
            case 22:
                PlayerContainerView2.e1(playerContainerView2, 0L, 1);
                return Unit.a;
            case 23:
                int i20 = PlayerContainerView2.m0;
                return Boolean.valueOf(playerContainerView2.getMViewModel().U);
            case 24:
                int i21 = PlayerContainerView2.m0;
                return new com.newleaf.app.android.victor.player.opening.h(new tv7(playerContainerView2, 23), new tv7(playerContainerView2, 25), new tv7(playerContainerView2, i6), new tv7(playerContainerView2, 27));
            case 25:
                int i22 = PlayerContainerView2.m0;
                return playerContainerView2.getMViewModel().V;
            case 26:
                return PlayerContainerView2.l(playerContainerView2);
            case 27:
                int i23 = PlayerContainerView2.m0;
                oq7 oq7Var = playerContainerView2.getMViewModel().w1;
                AtomicBoolean atomicBoolean = oq7.o;
                return Boolean.valueOf(oq7Var.e(null));
            case 28:
                playerContainerView2.isUserPause = true;
                rp4.a(playerContainerView2, "PlayerContainerView2.middleIma.cmpReject", 2);
                return Unit.a;
            default:
                int i24 = PlayerContainerView2.m0;
                d dVar = new d();
                dVar.a = playerContainerView2;
                dVar.b = playerContainerView2.getMViewModel();
                return dVar;
        }
    }
}
