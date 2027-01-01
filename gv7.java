package defpackage;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.tiktok.util.TTConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gv7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;
    public final /* synthetic */ oq8 c;

    public /* synthetic */ gv7(a aVar, oq8 oq8Var, int i2) {
        this.a = i2;
        this.b = aVar;
        this.c = oq8Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0184  */
    /* JADX WARN: Code duplicated, block: B:102:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0196  */
    /* JADX WARN: Code duplicated, block: B:104:0x019d  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:121:0x0209  */
    /* JADX WARN: Code duplicated, block: B:124:0x020f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0222  */
    /* JADX WARN: Code duplicated, block: B:133:0x0226  */
    /* JADX WARN: Code duplicated, block: B:137:0x0235  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    /* JADX WARN: Code duplicated, block: B:92:0x016a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0171  */
    /* JADX WARN: Code duplicated, block: B:98:0x017b  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x01b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x01d2, please report this as an issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PlayerContainerView2 playerContainerView2;
        h hVar;
        Integer numValueOf;
        Integer numValueOf2;
        EpisodeEntity episodeEntity;
        String str;
        EpisodeEntity episodeEntity2;
        String str2;
        EpisodeEntity episodeEntity3;
        String str3;
        String t_book_id;
        String chapter_id;
        String book_id;
        String t_book_id2;
        String chapter_id2;
        String book_id2;
        String t_book_id3;
        String chapter_id3;
        String book_id3;
        switch (this.a) {
            case 0:
                a aVar = this.b;
                oq8 oq8Var = this.c;
                float fFloatValue = ((Float) obj).floatValue();
                int i2 = (int) fFloatValue;
                boolean zA = ofa.A(i2);
                String strValueOf = TTConst.TRACK_TYPE_AUTO;
                if (!zA || ofa.w()) {
                    playerContainerView2 = aVar.d;
                    hVar = aVar.b;
                    playerContainerView2.getR().p();
                    rea.j(ji1.o(R.string.player_definition_toast_ing));
                    if (oq8Var != null) {
                        numValueOf = Integer.valueOf(oq8Var.k);
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf != null || numValueOf.intValue() != i2) {
                        js1.q(i2, "[Quality] showPlayQualityDialog changeTo ", "PlayView");
                        if (i2 == 0) {
                            rv.S("PlayView", "[Quality] user select Auto mode");
                            playerContainerView2.setSwitchQualityType(0);
                            if (xxa.a.c0()) {
                                if (oq8Var != null) {
                                    numValueOf2 = Integer.valueOf(oq8Var.l);
                                } else {
                                    numValueOf2 = null;
                                }
                                rv.S("PlayView", "[Quality] auto mode abr open " + numValueOf2);
                                playerContainerView2.R.E();
                            } else {
                                rv.S("PlayView", "[Quality] auto mode abr close " + hVar.O());
                                playerContainerView2.h1(hVar.O());
                            }
                        } else {
                            rv.S("PlayView", "[Quality] user select manual mode " + fFloatValue);
                            playerContainerView2.setSwitchQualityType(1);
                            playerContainerView2.h1(i2);
                        }
                    }
                    c cVar = lt8.a;
                    episodeEntity = hVar.F;
                    if (episodeEntity != null || (book_id = episodeEntity.getBook_id()) == null) {
                        str = "";
                    } else {
                        str = book_id;
                    }
                    episodeEntity2 = hVar.F;
                    if (episodeEntity2 != null || (chapter_id = episodeEntity2.getChapter_id()) == null) {
                        str2 = "";
                    } else {
                        str2 = chapter_id;
                    }
                    EpisodeEntity episodeEntity4 = hVar.F;
                    int serial_number = episodeEntity4 != null ? episodeEntity4.getSerial_number() : 0;
                    episodeEntity3 = hVar.F;
                    if (episodeEntity3 != null || (t_book_id = episodeEntity3.getT_book_id()) == null) {
                        str3 = "";
                    } else {
                        str3 = t_book_id;
                    }
                    String strValueOf2 = String.valueOf(oq8Var != null ? Integer.valueOf(oq8Var.g) : null);
                    if (i2 != 0) {
                        strValueOf = String.valueOf(i2);
                    }
                    cVar.E0(serial_number, "panel_click", str, str2, str3, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf2);
                } else {
                    h hVar2 = aVar.b;
                    if (hVar2.e1 == 1) {
                        playerContainerView2 = aVar.d;
                        hVar = aVar.b;
                        playerContainerView2.getR().p();
                        rea.j(ji1.o(R.string.player_definition_toast_ing));
                        if (oq8Var != null) {
                            numValueOf = Integer.valueOf(oq8Var.k);
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            js1.q(i2, "[Quality] showPlayQualityDialog changeTo ", "PlayView");
                            if (i2 == 0) {
                                rv.S("PlayView", "[Quality] user select Auto mode");
                                playerContainerView2.setSwitchQualityType(0);
                                if (xxa.a.c0()) {
                                    if (oq8Var != null) {
                                        numValueOf2 = Integer.valueOf(oq8Var.l);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    rv.S("PlayView", "[Quality] auto mode abr open " + numValueOf2);
                                    playerContainerView2.R.E();
                                } else {
                                    rv.S("PlayView", "[Quality] auto mode abr close " + hVar.O());
                                    playerContainerView2.h1(hVar.O());
                                }
                            } else {
                                rv.S("PlayView", "[Quality] user select manual mode " + fFloatValue);
                                playerContainerView2.setSwitchQualityType(1);
                                playerContainerView2.h1(i2);
                            }
                        } else {
                            js1.q(i2, "[Quality] showPlayQualityDialog changeTo ", "PlayView");
                            if (i2 == 0) {
                                rv.S("PlayView", "[Quality] user select Auto mode");
                                playerContainerView2.setSwitchQualityType(0);
                                if (xxa.a.c0()) {
                                    if (oq8Var != null) {
                                        numValueOf2 = Integer.valueOf(oq8Var.l);
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    rv.S("PlayView", "[Quality] auto mode abr open " + numValueOf2);
                                    playerContainerView2.R.E();
                                } else {
                                    rv.S("PlayView", "[Quality] auto mode abr close " + hVar.O());
                                    playerContainerView2.h1(hVar.O());
                                }
                            } else {
                                rv.S("PlayView", "[Quality] user select manual mode " + fFloatValue);
                                playerContainerView2.setSwitchQualityType(1);
                                playerContainerView2.h1(i2);
                            }
                        }
                        c cVar2 = lt8.a;
                        episodeEntity = hVar.F;
                        if (episodeEntity != null) {
                            str = "";
                        } else {
                            str = "";
                        }
                        episodeEntity2 = hVar.F;
                        if (episodeEntity2 != null) {
                            str2 = "";
                        } else {
                            str2 = "";
                        }
                        EpisodeEntity episodeEntity5 = hVar.F;
                        int serial_number2 = episodeEntity5 != null ? episodeEntity5.getSerial_number() : 0;
                        episodeEntity3 = hVar.F;
                        if (episodeEntity3 != null) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        String strValueOf3 = String.valueOf(oq8Var != null ? Integer.valueOf(oq8Var.g) : null);
                        if (i2 != 0) {
                            strValueOf = String.valueOf(i2);
                        }
                        cVar2.E0(serial_number2, "panel_click", str, str2, str3, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf3);
                    } else {
                        aVar.o();
                        c cVar3 = lt8.a;
                        EpisodeEntity episodeEntity6 = hVar2.F;
                        String str4 = (episodeEntity6 == null || (book_id2 = episodeEntity6.getBook_id()) == null) ? "" : book_id2;
                        EpisodeEntity episodeEntity7 = hVar2.F;
                        String str5 = (episodeEntity7 == null || (chapter_id2 = episodeEntity7.getChapter_id()) == null) ? "" : chapter_id2;
                        EpisodeEntity episodeEntity8 = hVar2.F;
                        int serial_number3 = episodeEntity8 != null ? episodeEntity8.getSerial_number() : 0;
                        EpisodeEntity episodeEntity9 = hVar2.F;
                        String str6 = (episodeEntity9 == null || (t_book_id2 = episodeEntity9.getT_book_id()) == null) ? "" : t_book_id2;
                        String strValueOf4 = String.valueOf(oq8Var != null ? Integer.valueOf(oq8Var.g) : null);
                        if (oq8Var == null || oq8Var.k != 0) {
                            strValueOf = String.valueOf(oq8Var != null ? Integer.valueOf(oq8Var.k) : null);
                        }
                        cVar3.E0(serial_number3, "go_my_vip", str4, str5, str6, (96 & 32) != 0 ? "" : strValueOf, "", strValueOf4);
                        cVar3.j1("appEntry_click", "clarity_panel", null);
                    }
                }
                break;
            default:
                a aVar2 = this.b;
                oq8 oq8Var2 = this.c;
                Float f = (Float) obj;
                float fFloatValue2 = f.floatValue();
                aVar2.d.getR().p();
                if (!aVar2.b.d1 || fFloatValue2 <= 1.0f) {
                    Float fValueOf = oq8Var2 != null ? Float.valueOf(oq8Var2.b) : null;
                    if (fValueOf == null || fFloatValue2 != fValueOf.floatValue()) {
                        tp4.b(aVar2.d.getR(), f, null, 2);
                        if (oq8Var2 != null) {
                            oq8Var2.b = fFloatValue2;
                        }
                        aVar2.b.Y0 = fFloatValue2;
                        rea.c(ji1.p(R.string.player_switch_speed_des, String.valueOf(fFloatValue2)));
                    }
                } else {
                    rea.c(ji1.o(R.string.playback_issue));
                }
                c cVar4 = lt8.a;
                EpisodeEntity episodeEntity10 = aVar2.b.F;
                String str7 = (episodeEntity10 == null || (book_id3 = episodeEntity10.getBook_id()) == null) ? "" : book_id3;
                EpisodeEntity episodeEntity11 = aVar2.b.F;
                String str8 = (episodeEntity11 == null || (chapter_id3 = episodeEntity11.getChapter_id()) == null) ? "" : chapter_id3;
                EpisodeEntity episodeEntity12 = aVar2.b.F;
                int serial_number4 = episodeEntity12 != null ? episodeEntity12.getSerial_number() : 0;
                EpisodeEntity episodeEntity13 = aVar2.b.F;
                cVar4.G0(serial_number4, "panel_click", "chap_play_scene", "player", str7, str8, (episodeEntity13 == null || (t_book_id3 = episodeEntity13.getT_book_id()) == null) ? "" : t_book_id3, String.valueOf(fFloatValue2));
                break;
        }
        return Unit.a;
    }
}
