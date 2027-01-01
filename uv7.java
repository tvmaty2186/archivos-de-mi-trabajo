package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.i;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.bean.VoteEntrance;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.dialog.EpisodeCatalogFragment;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.SerialBeforeCompleteView;
import com.newleaf.app.android.victor.player.view.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class uv7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerContainerView2 b;

    public /* synthetic */ uv7(PlayerContainerView2 playerContainerView2, int i2) {
        this.a = i2;
        this.b = playerContainerView2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String chapter_id;
        VoteEntrance vote_entrance;
        String vote_id;
        String video_id;
        CatalogDialog2 catalogDialog2;
        PlayletEntity playletEntity;
        SerialBeforeCompleteView serialBeforeCompleteView;
        int i2;
        int i3 = this.a;
        String str = "";
        PlayerContainerView2 playerContainerView2 = this.b;
        switch (i3) {
            case 0:
                String str2 = (String) obj;
                int i4 = PlayerContainerView2.m0;
                str2.getClass();
                PlayletEntity playletEntity2 = playerContainerView2.getMViewModel().E;
                if (playletEntity2 != null) {
                    PlayletEntity playletEntity3 = new PlayletEntity(playletEntity2.getBook_id(), 0, null, null, 14, null);
                    playletEntity3.setBook_title(playletEntity2.getBook_title());
                    playletEntity3.setBook_pic(playletEntity2.getBook_pic());
                    EpisodeEntity episodeEntity = playerContainerView2.getMViewModel().F;
                    if (episodeEntity != null) {
                        EpisodeEntity episodeEntity2 = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
                        episodeEntity2.setBook_id(episodeEntity.getBook_id());
                        String chapter_id2 = episodeEntity.getChapter_id();
                        episodeEntity2.setChapter_id(chapter_id2 != null ? chapter_id2 : "");
                        episodeEntity2.setSerial_number(episodeEntity.getSerial_number());
                        episodeEntity2.setVideo_type(episodeEntity.getVideo_type());
                        episodeEntity2.set_lock(episodeEntity.getIs_lock());
                        playletEntity3.setCurEpisodeEntity(episodeEntity2);
                    }
                    int i5 = PlayingDetailActivity.G;
                    Context context = playerContainerView2.getContext();
                    context.getClass();
                    u57.j(context, "player", str2, playerContainerView2.getMViewModel().x1, playletEntity3, null, 32);
                }
                return Unit.a;
            case 1:
                ((Integer) obj).getClass();
                playerContainerView2.f2247h = null;
                playerContainerView2.playerLayoutManager.e = true;
                rp4.c(playerContainerView2, false, null, false, 7);
                return Unit.a;
            case 2:
                ((Integer) obj).getClass();
                playerContainerView2.f2247h = null;
                playerContainerView2.playerLayoutManager.e = true;
                EpisodeEntity episodeEntity3 = playerContainerView2.getMViewModel().F;
                if (episodeEntity3 == null || episodeEntity3.getIs_lock() != 1) {
                    rp4.c(playerContainerView2, false, null, false, 7);
                } else {
                    playerContainerView2.j1();
                }
                return Unit.a;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    int i6 = PlayerContainerView2.m0;
                    rp4.a(playerContainerView2, "PlayerContainerView2.beforeCompleteRecommendDialog.open", 6);
                } else if (!playerContainerView2.isUserPause) {
                    rp4.c(playerContainerView2, false, null, false, 7);
                }
                return Unit.a;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                int i7 = playerContainerView2.mCurrentPosition;
                if (i7 > 0 && i7 >= iIntValue) {
                    int i8 = i7 - 1;
                    playerContainerView2.mCurrentPosition = i8;
                    playerContainerView2.playerLayoutManager.d = i8;
                }
                return Unit.a;
            case 5:
                Arguments arguments = (Arguments) obj;
                int i9 = PlayerContainerView2.m0;
                arguments.getClass();
                PlayletEntity playletEntity4 = playerContainerView2.getMViewModel().E;
                playletEntity4.getClass();
                arguments.setBookId(playletEntity4.getBook_id());
                EpisodeEntity episodeEntity4 = playerContainerView2.getMViewModel().F;
                if (episodeEntity4 == null || (chapter_id = episodeEntity4.getChapter_id()) == null) {
                    chapter_id = "";
                }
                arguments.setChapId(chapter_id);
                EpisodeEntity episodeEntity5 = playerContainerView2.getMViewModel().F;
                arguments.setChapOrderId(episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0);
                PlayletEntity playletEntity5 = playerContainerView2.getMViewModel().E;
                if (playletEntity5 != null && (vote_entrance = playletEntity5.getVote_entrance()) != null && (vote_id = vote_entrance.getVote_id()) != null) {
                    str = vote_id;
                }
                arguments.setVoteId(str);
                arguments.setFromPlayer(true);
                return Unit.a;
            case 6:
                return PlayerContainerView2.n(playerContainerView2, ((Boolean) obj).booleanValue());
            case 7:
                ((Boolean) obj).getClass();
                int i10 = PlayerContainerView2.m0;
                PlayletEntity playletEntity6 = playerContainerView2.getMViewModel().E;
                playerContainerView2.i1(playletEntity6 != null ? playletEntity6.getBook_id() : null, true);
                return Unit.a;
            case 8:
                return PlayerContainerView2.f(playerContainerView2, ((Boolean) obj).booleanValue());
            case 9:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i11 = PlayerContainerView2.m0;
                EpisodeEntity episodeEntity6 = playerContainerView2.getMViewModel().F;
                if (episodeEntity6 != null && playerContainerView2.getMViewModel().G != null) {
                    c cVar = lt8.a;
                    AdvertPopBean advertPopBean = playerContainerView2.getMViewModel().G;
                    advertPopBean.getClass();
                    String strD = ji1.D(advertPopBean);
                    String book_id = episodeEntity6.getBook_id();
                    String chapter_id3 = episodeEntity6.getChapter_id();
                    int serial_number = episodeEntity6.getSerial_number();
                    String video_id2 = episodeEntity6.getVideo_id();
                    int video_type = episodeEntity6.getVideo_type();
                    AdvertPopBean advertPopBean2 = playerContainerView2.getMViewModel().G;
                    advertPopBean2.getClass();
                    c.w(cVar, "click", "chap_play_scene", "player", strD, book_id, chapter_id3, serial_number, video_id2, video_type, advertPopBean2.getPop_up_second(), zBooleanValue ? 2 : 1, 0, null, null, null, null, null, null, null, 522240);
                }
                AdvertPopBean advertPopBean3 = playerContainerView2.getMViewModel().G;
                if (advertPopBean3 != null) {
                    EpisodeEntity episodeEntity7 = playerContainerView2.getMViewModel().F;
                    i.a(advertPopBean3, 99001, (episodeEntity7 == null || (video_id = episodeEntity7.getVideo_id()) == null) ? "" : video_id, null, 0, 0, 0, null, null, null, "player", 0, 0, null, null, "chap_play_scene", 63476);
                }
                return Unit.a;
            case 10:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i12 = PlayerContainerView2.m0;
                try {
                    EpisodeEntity episodeEntity8 = playerContainerView2.getMViewModel().F;
                    if (episodeEntity8 != null && playerContainerView2.getMViewModel().G != null) {
                        c cVar2 = lt8.a;
                        AdvertPopBean advertPopBean4 = playerContainerView2.getMViewModel().G;
                        advertPopBean4.getClass();
                        String strD2 = ji1.D(advertPopBean4);
                        String book_id2 = episodeEntity8.getBook_id();
                        String chapter_id4 = episodeEntity8.getChapter_id();
                        int serial_number2 = episodeEntity8.getSerial_number();
                        String video_id3 = episodeEntity8.getVideo_id();
                        int video_type2 = episodeEntity8.getVideo_type();
                        AdvertPopBean advertPopBean5 = playerContainerView2.getMViewModel().G;
                        advertPopBean5.getClass();
                        int pop_up_second = advertPopBean5.getPop_up_second();
                        int i13 = zBooleanValue2 ? 2 : 1;
                        Context context2 = playerContainerView2.getContext();
                        c.w(cVar2, "show", "chap_play_scene", "player", strD2, book_id2, chapter_id4, serial_number2, video_id3, video_type2, pop_up_second, i13, 0, null, null, null, null, null, null, context2 instanceof AppCompatActivity ? (AppCompatActivity) context2 : null, 260096);
                    }
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return Unit.a;
            case 11:
                nz7 nz7Var = (nz7) obj;
                int i14 = PlayerContainerView2.m0;
                PlayletEntity playletEntity7 = playerContainerView2.getMViewModel().E;
                if (!Intrinsics.b(playletEntity7 != null ? playletEntity7.getBook_id() : null, nz7Var.a)) {
                    return Unit.a;
                }
                playerContainerView2.c0 = false;
                playerContainerView2.J0(Integer.valueOf(nz7Var.b));
                return Unit.a;
            case 12:
                CatalogDialog2 catalogDialog3 = playerContainerView2.C;
                if (catalogDialog3 != null && catalogDialog3.d) {
                    EpisodeEntity episodeEntityL = playerContainerView2.getMViewModel().L();
                    catalogDialog3.B(episodeEntityL != null ? episodeEntityL.getChapter_id() : null, playerContainerView2.getMViewModel().t);
                }
                return Unit.a;
            case 13:
                Boolean bool = (Boolean) obj;
                int i15 = PlayerContainerView2.m0;
                if (bool.booleanValue() && (playletEntity = playerContainerView2.getMViewModel().E) != null && (serialBeforeCompleteView = playerContainerView2.q) != null) {
                    serialBeforeCompleteView.d(playletEntity);
                }
                if (playerContainerView2.needShowCatalogDialog && bool.booleanValue() && (((catalogDialog2 = playerContainerView2.C) == null || !catalogDialog2.d) && !playerContainerView2.getMViewModel().o0())) {
                    playerContainerView2.R0();
                }
                return Unit.a;
            case 14:
                return PlayerContainerView2.t(playerContainerView2, (Integer) obj);
            case 15:
                return PlayerContainerView2.q(playerContainerView2, (Boolean) obj);
            case 16:
                Boolean bool2 = (Boolean) obj;
                tp4 tp4Var = playerContainerView2.R;
                bool2.getClass();
                tp4Var.setCleanScreen(bool2.booleanValue());
                return Unit.a;
            case 17:
                Boolean bool3 = (Boolean) obj;
                if (bool3 != null) {
                    playerContainerView2.R.o(!bool3.booleanValue());
                    return Unit.a;
                }
                int i16 = PlayerContainerView2.m0;
                return Unit.a;
            case 18:
                int i17 = PlayerContainerView2.m0;
                Context context3 = playerContainerView2.getContext();
                context3.getClass();
                rea.i((AppCompatActivity) context3, (String) obj);
                return Unit.a;
            case 19:
                int i18 = PlayerContainerView2.m0;
                playerContainerView2.L();
                return Unit.a;
            case 20:
                int i19 = PlayerContainerView2.m0;
                playerContainerView2.L();
                return Unit.a;
            case 21:
                l lVar = playerContainerView2.d;
                if (lVar != null) {
                    lVar.notifyItemRangeChanged(0, lVar.getItemCount(), "playlist_info");
                }
                return Unit.a;
            case 22:
                l lVar2 = playerContainerView2.d;
                if (lVar2 != null) {
                    lVar2.notifyItemRangeChanged(0, lVar2.getItemCount(), "playlist_info");
                }
                return Unit.a;
            case 23:
                y19 y19Var = (y19) obj;
                int i20 = PlayerContainerView2.m0;
                if (y19Var != null && y19Var.a == xxa.a.z() && (i2 = y19Var.c) > 0) {
                    int i21 = y19Var.b;
                    Context context4 = playerContainerView2.getContext();
                    Activity activity = context4 instanceof Activity ? (Activity) context4 : null;
                    if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && i2 > 0 && (i21 == 1 || i21 == 2)) {
                        rea.e(activity, R.layout.layout_toast_recharge_success, 17, 0, new xv7(i21, activity, i2));
                    }
                }
                return Unit.a;
            case 24:
                l lVar3 = playerContainerView2.d;
                if (lVar3 != null) {
                    lVar3.notifyItemRangeChanged(0, lVar3.getItemCount(), "playlist_info");
                }
                return Unit.a;
            case 25:
                List list = (List) obj;
                l lVar4 = playerContainerView2.d;
                if (lVar4 != null) {
                    lVar4.f4656i.b(list, null);
                }
                return Unit.a;
            default:
                List list2 = (List) obj;
                CatalogDialog2 catalogDialog4 = playerContainerView2.C;
                CatalogDialog2 catalogDialog5 = catalogDialog4 != null ? catalogDialog4 : null;
                if (catalogDialog5 != null) {
                    list2.getClass();
                    catalogDialog5.x = list2;
                    EpisodeCatalogFragment episodeCatalogFragmentZ = catalogDialog5.z();
                    if (episodeCatalogFragmentZ != null) {
                        episodeCatalogFragmentZ.f2182i = list2;
                    }
                    yu7 yu7Var = (yu7) catalogDialog5.c;
                    if (yu7Var != null) {
                        catalogDialog5.E(yu7Var);
                    }
                }
                return Unit.a;
        }
    }
}
