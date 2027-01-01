package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.PlayerQualityDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedRateDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSubtitleDialog;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tiktok.util.TTConst;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ev7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ ev7(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String t_book_id;
        String chapter_id;
        String book_id;
        String strValueOf;
        String t_book_id2;
        String chapter_id2;
        String book_id2;
        String chapter_id3;
        String book_id3;
        String t_book_id3;
        String chapter_id4;
        String book_id4;
        String chapter_id5;
        String book_id5;
        String book_id6;
        String chapter_id6;
        String t_book_id4;
        String book_id7;
        String chapter_id7;
        String t_book_id5;
        int i2 = this.a;
        int i3 = 4;
        String str = "";
        int serial_number = 0;
        a aVar = this.b;
        switch (i2) {
            case 0:
                aVar.d.getR().p();
                c cVar = lt8.a;
                h hVar = aVar.b;
                EpisodeEntity episodeEntity = hVar.F;
                String str2 = (episodeEntity == null || (book_id = episodeEntity.getBook_id()) == null) ? "" : book_id;
                EpisodeEntity episodeEntity2 = hVar.F;
                String str3 = (episodeEntity2 == null || (chapter_id = episodeEntity2.getChapter_id()) == null) ? "" : chapter_id;
                EpisodeEntity episodeEntity3 = hVar.F;
                int serial_number2 = episodeEntity3 != null ? episodeEntity3.getSerial_number() : 0;
                EpisodeEntity episodeEntity4 = hVar.F;
                String str4 = (episodeEntity4 == null || (t_book_id = episodeEntity4.getT_book_id()) == null) ? "" : t_book_id;
                EpisodeEntity episodeEntity5 = hVar.F;
                cVar.D0("close", "player", serial_number2, "chap_play_scene", str2, episodeEntity5 != null ? Integer.valueOf(episodeEntity5.getVideo_type()) : null, Integer.valueOf(hVar.I), str3, str4);
                aVar.e = null;
                break;
            case 1:
                h hVar2 = aVar.b;
                PlayerContainerView2 playerContainerView2 = aVar.d;
                if (hVar2 != null) {
                    oq8 t = playerContainerView2.getT();
                    ArrayList arrayList = hVar2.V0;
                    float f = t != null ? t.k : 0.0f;
                    int i4 = t != null ? t.l : 540;
                    if (!arrayList.isEmpty()) {
                        tp4.D(playerContainerView2.getR(), false, false, 4);
                        PlayerQualityDialog playerQualityDialog = aVar.g;
                        if (playerQualityDialog != null) {
                            playerQualityDialog.dismissAllowingStateLoss();
                        }
                        PlayerQualityDialog playerQualityDialog2 = new PlayerQualityDialog();
                        boolean z = hVar2.e1 == 1;
                        int j = playerContainerView2.getJ();
                        playerQualityDialog2.f2190i = arrayList;
                        playerQualityDialog2.j = f;
                        playerQualityDialog2.k = i4;
                        playerQualityDialog2.l = z;
                        playerQualityDialog2.m = j;
                        aVar.g = playerQualityDialog2;
                        playerQualityDialog2.f2189h = new r55(27, aVar, t);
                        playerQualityDialog2.g = new gv7(aVar, t, serial_number);
                        Context context = aVar.a;
                        context.getClass();
                        playerQualityDialog2.show(((FragmentActivity) context).getSupportFragmentManager(), "PlayerMenuDialog");
                        c cVar2 = lt8.a;
                        EpisodeEntity episodeEntity6 = hVar2.F;
                        String str5 = (episodeEntity6 == null || (book_id2 = episodeEntity6.getBook_id()) == null) ? "" : book_id2;
                        EpisodeEntity episodeEntity7 = hVar2.F;
                        String str6 = (episodeEntity7 == null || (chapter_id2 = episodeEntity7.getChapter_id()) == null) ? "" : chapter_id2;
                        EpisodeEntity episodeEntity8 = hVar2.F;
                        int serial_number3 = episodeEntity8 != null ? episodeEntity8.getSerial_number() : 0;
                        EpisodeEntity episodeEntity9 = hVar2.F;
                        String str7 = (episodeEntity9 == null || (t_book_id2 = episodeEntity9.getT_book_id()) == null) ? "" : t_book_id2;
                        String strValueOf2 = String.valueOf(t != null ? Integer.valueOf(t.g) : null);
                        if (t == null || t.k != 0) {
                            strValueOf = String.valueOf(t != null ? Integer.valueOf(t.k) : null);
                        } else {
                            strValueOf = TTConst.TRACK_TYPE_AUTO;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            arrayList2.add(String.valueOf((int) ((Number) obj).floatValue()));
                        }
                        arrayList2.add(0, TTConst.TRACK_TYPE_AUTO);
                        String json = qc4.a.toJson(arrayList2);
                        cVar2.E0(serial_number3, "panel_show", str5, str6, str7, strValueOf, json == null ? "" : json, strValueOf2);
                    }
                }
                break;
            case 2:
                h hVar3 = aVar.b;
                PlayerContainerView2 playerContainerView3 = aVar.d;
                if (hVar3 != null) {
                    ArrayList arrayList3 = hVar3.a1;
                    Boolean boolQ = playerContainerView3.getR().q();
                    if (Intrinsics.b(boolQ, Boolean.FALSE)) {
                        rv.C("PlayView", "[Subtitle] ali MediaPlay get SubtitleList is null");
                    } else {
                        String str8 = hVar3.Z0;
                        if (str8 == null || str8.length() == 0) {
                            rv.C("PlayView", "[Subtitle] curSubtitleList is null");
                        } else {
                            rv.S("PlayView", "[Subtitle] showNewSubtitleDialog=" + arrayList3);
                            rv.S("PlayView", "[Subtitle] mediaSubtitleList=" + boolQ);
                            tp4.D(playerContainerView3.getR(), false, false, 4);
                            PlayerSubtitleDialog playerSubtitleDialog = aVar.j;
                            if (playerSubtitleDialog != null) {
                                playerSubtitleDialog.dismissAllowingStateLoss();
                            }
                            String str9 = hVar3.Z0;
                            if (str9 != null) {
                                int j2 = playerContainerView3.getJ();
                                PlayerSubtitleDialog playerSubtitleDialog2 = new PlayerSubtitleDialog();
                                Bundle bundle = new Bundle();
                                bundle.putStringArrayList("arg_items", arrayList3 != null ? new ArrayList<>(arrayList3) : null);
                                bundle.putString("arg_cur_option", str9);
                                bundle.putInt("arg_view_strategy", j2);
                                playerSubtitleDialog2.setArguments(bundle);
                                aVar.j = playerSubtitleDialog2;
                            }
                            PlayerSubtitleDialog playerSubtitleDialog3 = aVar.j;
                            if (playerSubtitleDialog3 != null) {
                                playerSubtitleDialog3.f2195h = new ev7(aVar, 8);
                                playerSubtitleDialog3.g = new fv7(aVar, i3);
                            }
                            if (playerSubtitleDialog3 != null) {
                                Context context2 = aVar.a;
                                context2.getClass();
                                playerSubtitleDialog3.show(((FragmentActivity) context2).getSupportFragmentManager(), "PlayerMenuDialog");
                            }
                            c cVar3 = lt8.a;
                            EpisodeEntity episodeEntity10 = hVar3.F;
                            String str10 = (episodeEntity10 == null || (book_id3 = episodeEntity10.getBook_id()) == null) ? "" : book_id3;
                            EpisodeEntity episodeEntity11 = hVar3.F;
                            String str11 = (episodeEntity11 == null || (chapter_id3 = episodeEntity11.getChapter_id()) == null) ? "" : chapter_id3;
                            EpisodeEntity episodeEntity12 = hVar3.F;
                            cVar3.I0(episodeEntity12 != null ? episodeEntity12.getSerial_number() : 0, "show", str10, str11, hVar3.Z0, "");
                        }
                    }
                }
                break;
            case 3:
                h hVar4 = aVar.b;
                PlayerContainerView2 playerContainerView4 = aVar.d;
                if (hVar4 != null) {
                    tp4.D(playerContainerView4.getR(), false, false, 4);
                    PlayerSpeedRateDialog playerSpeedRateDialog = aVar.m;
                    if (playerSpeedRateDialog != null) {
                        playerSpeedRateDialog.dismissAllowingStateLoss();
                    }
                    float f2 = hVar4.Y0;
                    PlayerSpeedRateDialog playerSpeedRateDialog2 = new PlayerSpeedRateDialog();
                    int j3 = playerContainerView4.getJ();
                    playerSpeedRateDialog2.f2194i = f2;
                    playerSpeedRateDialog2.j = j3;
                    aVar.m = playerSpeedRateDialog2;
                    playerSpeedRateDialog2.f2193h = new ev7(aVar, 9);
                    playerSpeedRateDialog2.g = new fv7(aVar, 5);
                    Context context3 = aVar.a;
                    context3.getClass();
                    playerSpeedRateDialog2.show(((FragmentActivity) context3).getSupportFragmentManager(), "PlayerSpeedDialog");
                    c cVar4 = lt8.a;
                    EpisodeEntity episodeEntity13 = hVar4.F;
                    String str12 = (episodeEntity13 == null || (book_id4 = episodeEntity13.getBook_id()) == null) ? "" : book_id4;
                    EpisodeEntity episodeEntity14 = hVar4.F;
                    String str13 = (episodeEntity14 == null || (chapter_id4 = episodeEntity14.getChapter_id()) == null) ? "" : chapter_id4;
                    EpisodeEntity episodeEntity15 = hVar4.F;
                    int serial_number4 = episodeEntity15 != null ? episodeEntity15.getSerial_number() : 0;
                    EpisodeEntity episodeEntity16 = hVar4.F;
                    String str14 = (episodeEntity16 == null || (t_book_id3 = episodeEntity16.getT_book_id()) == null) ? "" : t_book_id3;
                    PlayerSpeedRateDialog playerSpeedRateDialog3 = aVar.m;
                    cVar4.G0(serial_number4, "panel_show", "chap_play_scene", "player", str12, str13, str14, String.valueOf(playerSpeedRateDialog3 != null ? Float.valueOf(playerSpeedRateDialog3.f2194i) : null));
                }
                break;
            case 4:
                aVar.o();
                PlayerContainerView2 playerContainerView5 = aVar.d;
                c cVar5 = lt8.a;
                h hVar5 = aVar.b;
                EpisodeEntity episodeEntity17 = hVar5.F;
                String str15 = (episodeEntity17 == null || (book_id5 = episodeEntity17.getBook_id()) == null) ? "" : book_id5;
                EpisodeEntity episodeEntity18 = hVar5.F;
                String str16 = (episodeEntity18 == null || (chapter_id5 = episodeEntity18.getChapter_id()) == null) ? "" : chapter_id5;
                EpisodeEntity episodeEntity19 = hVar5.F;
                cVar5.C0("click_buy", "", str15, episodeEntity19 != null ? episodeEntity19.getSerial_number() : 0, str16, playerContainerView5.getReportVideoRealQuality(), hVar5.R0);
                playerContainerView5.Y();
                break;
            case 5:
                aVar.d.getR().p();
                c cVar6 = lt8.a;
                h hVar6 = aVar.b;
                EpisodeEntity episodeEntity20 = hVar6.F;
                if (episodeEntity20 == null || (book_id6 = episodeEntity20.getBook_id()) == null) {
                    book_id6 = "";
                }
                EpisodeEntity episodeEntity21 = hVar6.F;
                if (episodeEntity21 == null || (chapter_id6 = episodeEntity21.getChapter_id()) == null) {
                    chapter_id6 = "";
                }
                EpisodeEntity episodeEntity22 = hVar6.F;
                serial_number = episodeEntity22 != null ? episodeEntity22.getSerial_number() : 0;
                EpisodeEntity episodeEntity23 = hVar6.F;
                if (episodeEntity23 != null && (t_book_id4 = episodeEntity23.getT_book_id()) != null) {
                    str = t_book_id4;
                }
                cVar6.G0(serial_number, "close", "chap_play_scene", "player", book_id6, chapter_id6, str, "");
                aVar.f = null;
                break;
            case 6:
                aVar.k = null;
                break;
            case 7:
                aVar.k = null;
                break;
            case 8:
                aVar.d.getR().p();
                aVar.j = null;
                break;
            case 9:
                aVar.d.getR().p();
                c cVar7 = lt8.a;
                h hVar7 = aVar.b;
                EpisodeEntity episodeEntity24 = hVar7.F;
                if (episodeEntity24 == null || (book_id7 = episodeEntity24.getBook_id()) == null) {
                    book_id7 = "";
                }
                EpisodeEntity episodeEntity25 = hVar7.F;
                if (episodeEntity25 == null || (chapter_id7 = episodeEntity25.getChapter_id()) == null) {
                    chapter_id7 = "";
                }
                EpisodeEntity episodeEntity26 = hVar7.F;
                serial_number = episodeEntity26 != null ? episodeEntity26.getSerial_number() : 0;
                EpisodeEntity episodeEntity27 = hVar7.F;
                if (episodeEntity27 != null && (t_book_id5 = episodeEntity27.getT_book_id()) != null) {
                    str = t_book_id5;
                }
                cVar7.G0(serial_number, "close", "chap_play_scene", "player", book_id7, chapter_id7, str, "");
                aVar.m = null;
                break;
            case 10:
                aVar.k = null;
                break;
            default:
                aVar.k = null;
                break;
        }
        return Unit.a;
    }
}
