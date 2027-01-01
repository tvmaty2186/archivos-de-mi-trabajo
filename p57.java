package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.aliyun.player.AliPlayerFactory;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoz;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.dialog.web.IAPGiftWebDialog;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.PlayBackReport$CommonParameter;
import com.newleaf.app.android.victor.player.PlayBackStatistics$PopupTypes;
import com.newleaf.app.android.victor.player.bean.IAPGiftActiveInfo;
import com.newleaf.app.android.victor.player.realPlayer.PreloadResult;
import com.newleaf.app.android.victor.profile.myprops.MyPropsManageActivity;
import com.newleaf.app.android.victor.util.g;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.BuildConfig;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.SocketFactory;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.RealCall;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p57 implements sk1, zx, f12, w35, mi2, bh4, mc3, dd7, z3b, ycc {
    public static p57 b;
    public static final p57 c = new p57(1);
    public final /* synthetic */ int a;

    public /* synthetic */ p57(int i2) {
        this.a = i2;
    }

    public static int[] e(Bitmap bitmap, Rect rect) {
        bitmap.getClass();
        rect.getClass();
        int[] iArr = new int[rect.height() * rect.width()];
        bitmap.getPixels(iArr, 0, rect.width(), rect.left, rect.top, rect.width(), rect.height());
        return iArr;
    }

    public static LinkedHashMap f(PlayBackReport$CommonParameter playBackReport$CommonParameter) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_story_id", playBackReport$CommonParameter.getBookId());
        linkedHashMap.put("_chap_id", playBackReport$CommonParameter.getChapterIde());
        linkedHashMap.put(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, Integer.valueOf(playBackReport$CommonParameter.getChapterIndex()));
        linkedHashMap.put("s_id", playBackReport$CommonParameter.getChapSessionID());
        linkedHashMap.put("scene_type", Integer.valueOf(playBackReport$CommonParameter.getSceneType()));
        linkedHashMap.put("w", Integer.valueOf(playBackReport$CommonParameter.getWidth()));
        linkedHashMap.put("h", Integer.valueOf(playBackReport$CommonParameter.getHeight()));
        linkedHashMap.put("pos", Long.valueOf(playBackReport$CommonParameter.getPosition()));
        if (bxb.f == null) {
            bxb.f = xxa.a.U() ? "1.4.0" : AliPlayerFactory.getSdkVersion();
        }
        String str = bxb.f;
        if (str == null) {
            str = " ";
        }
        linkedHashMap.put("ver", str);
        if (playBackReport$CommonParameter.getSceneType() == 4) {
            linkedHashMap.put("c_id", playBackReport$CommonParameter.getClipId());
            linkedHashMap.put("c_duration", playBackReport$CommonParameter.getClipTotalDuration());
        }
        linkedHashMap.put("first", Integer.valueOf(playBackReport$CommonParameter.getFirstPlayer()));
        if (playBackReport$CommonParameter.getFirstPlayer() == 1) {
            if (Intrinsics.b(playBackReport$CommonParameter.getFromSpmId(), "home.Banner")) {
                linkedHashMap.put("source", Integer.valueOf(DescriptorProtos$Edition.EDITION_99999_TEST_ONLY_VALUE));
            } else {
                linkedHashMap.put("source", Integer.valueOf(playBackReport$CommonParameter.getSource()));
            }
        }
        linkedHashMap.put("or", Integer.valueOf(playBackReport$CommonParameter.getPlayOrder()));
        if (r32.z().booleanValue()) {
            linkedHashMap.put("low", 1);
        }
        linkedHashMap.put("type", playBackReport$CommonParameter.getVideoType());
        Integer videoType = playBackReport$CommonParameter.getVideoType();
        if ((videoType != null ? videoType.intValue() : 0) > 1) {
            linkedHashMap.put(Keys.WebAuth.QUERY_LANGUAGE, playBackReport$CommonParameter.getLang());
        }
        String strQ = xxa.a.q();
        if (!strQ.equals("-1")) {
            linkedHashMap.put("abr", strQ);
        }
        Boolean boolIsUserBackupString = playBackReport$CommonParameter.getIsUserBackupString();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.b(boolIsUserBackupString, bool)) {
            linkedHashMap.put("x264", bool);
        }
        if (playBackReport$CommonParameter.getIsHitReusablePlayer()) {
            linkedHashMap.put("hit_reusable", 1);
        }
        if (playBackReport$CommonParameter.getIsDelayInitPlayer()) {
            linkedHashMap.put("delay_init_player", 1);
        }
        Object obj = ox7.a;
        if (ox7.f) {
            linkedHashMap.put("oom_static_hit", 1);
        }
        if (ox7.g) {
            linkedHashMap.put("oom_dynamic_hit", 1);
        }
        return linkedHashMap;
    }

    public static IAPGiftWebDialog h(String str, String str2, IAPGiftActiveInfo iAPGiftActiveInfo, String str3, String str4, String str5, Integer num, String str6, String str7) {
        iAPGiftActiveInfo.getClass();
        IAPGiftWebDialog iAPGiftWebDialog = new IAPGiftWebDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("argument_data", iAPGiftActiveInfo);
        bundle.putString("book_id", str3);
        bundle.putString("t_book_id", str4);
        bundle.putString("chapter_id", str5);
        bundle.putInt("_chap_order_id", num != null ? num.intValue() : 0);
        bundle.putString("clip_id", null);
        bundle.putString("play_trace_id", str6);
        bundle.putString("report_info", str7);
        bundle.putString("_page_name", str);
        bundle.putString("_scene_name", str2);
        iAPGiftWebDialog.setArguments(bundle);
        return iAPGiftWebDialog;
    }

    public static void k(Context context, String str, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str2, String str3, int i9) {
        int i10 = FilterRankingBookActivity.G;
        if ((i9 & 2) != 0) {
            str = "discover";
        }
        if ((i9 & 256) != 0) {
            i8 = 87;
        }
        if ((i9 & 512) != 0) {
            str2 = null;
        }
        if ((i9 & 1024) != 0) {
            str3 = null;
        }
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) FilterRankingBookActivity.class);
        intent.putExtra("rule_style", i3);
        intent.putExtra("shelf_id", i2);
        intent.putExtra("see_all_jump_mode", i5);
        intent.putExtra("shelf_id_position", i4);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("channel_id", i6);
        Integer numValueOf = i8 > 0 ? Integer.valueOf(i8) : null;
        intent.putExtra("ranking_rule", numValueOf != null ? numValueOf.intValue() : 87);
        intent.putExtra("ranking_period", i7);
        intent.putExtra("rank_id", str2);
        intent.putExtra("hall_show_session_id", str3);
        context.startActivity(intent);
    }

    public static void l(Context context, String str, String str2) {
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) MyPropsManageActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("switch_channel", str2);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void m(String str, Long l, Boolean bool, String str2, String str3, PlayBackReport$CommonParameter playBackReport$CommonParameter) {
        LinkedHashMap linkedHashMapF = f(playBackReport$CommonParameter);
        linkedHashMapF.put("_action", "player_error");
        linkedHashMapF.put("clarity", str);
        linkedHashMapF.put("v_duration", l);
        linkedHashMapF.put("hw_decode", Integer.valueOf(!Intrinsics.b(bool, Boolean.FALSE) ? 1 : 0));
        linkedHashMapF.put("error_id", str2);
        linkedHashMapF.put("error_msg", str3);
        if (pq8.c()) {
            int cdnCst = playBackReport$CommonParameter.getCdnCst();
            Integer numValueOf = Integer.valueOf(cdnCst);
            if (cdnCst <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                linkedHashMapF.put("cdn_cst", Integer.valueOf(numValueOf.intValue()));
            }
            String cdnPrd = playBackReport$CommonParameter.getCdnPrd();
            if (cdnPrd != null) {
                if (cdnPrd.length() <= 0) {
                    cdnPrd = null;
                }
                if (cdnPrd != null) {
                    linkedHashMapF.put("cdn_prd", cdnPrd);
                }
            }
            String pHost = playBackReport$CommonParameter.getPHost();
            if (pHost.length() <= 0) {
                pHost = null;
            }
            if (pHost != null) {
                linkedHashMapF.put("p_host", pHost);
            }
            String cdnAds = playBackReport$CommonParameter.getCdnAds();
            String str4 = cdnAds.length() > 0 ? cdnAds : null;
            if (str4 != null) {
                linkedHashMapF.put("cdn_ads", str4);
            }
        }
        is5 is5Var = js5.b;
        linkedHashMapF.put("m_java", Integer.valueOf((int) Math.rint(is5Var.b * 9.5367431640625E-7d)));
        linkedHashMapF.put("m_native", Integer.valueOf((int) Math.rint(is5Var.d * 9.5367431640625E-7d)));
        if (r32.z().booleanValue()) {
            linkedHashMapF.put("total_java", Integer.valueOf((int) Math.rint(is5Var.g * 9.765625E-4d)));
            linkedHashMapF.put("total_native", Integer.valueOf((int) Math.rint(is5Var.f3320h * 9.765625E-4d)));
        }
        tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
    }

    public static void n(long j, String str, String str2, PlayBackReport$CommonParameter playBackReport$CommonParameter) {
        LinkedHashMap linkedHashMapF = f(playBackReport$CommonParameter);
        linkedHashMapF.put("_action", "player_fail");
        linkedHashMapF.put("open_time", Long.valueOf(j));
        linkedHashMapF.put("error_id", str);
        linkedHashMapF.put("error_msg", str2);
        if (pq8.c()) {
            int cdnCst = playBackReport$CommonParameter.getCdnCst();
            Integer numValueOf = Integer.valueOf(cdnCst);
            if (cdnCst <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                linkedHashMapF.put("cdn_cst", Integer.valueOf(numValueOf.intValue()));
            }
            String cdnPrd = playBackReport$CommonParameter.getCdnPrd();
            if (cdnPrd != null) {
                if (cdnPrd.length() <= 0) {
                    cdnPrd = null;
                }
                if (cdnPrd != null) {
                    linkedHashMapF.put("cdn_prd", cdnPrd);
                }
            }
            String pHost = playBackReport$CommonParameter.getPHost();
            if (pHost.length() <= 0) {
                pHost = null;
            }
            if (pHost != null) {
                linkedHashMapF.put("p_host", pHost);
            }
            String cdnAds = playBackReport$CommonParameter.getCdnAds();
            String str3 = cdnAds.length() > 0 ? cdnAds : null;
            if (str3 != null) {
                linkedHashMapF.put("cdn_ads", str3);
            }
        }
        is5 is5Var = js5.b;
        linkedHashMapF.put("m_java", Integer.valueOf((int) Math.rint(is5Var.b * 9.5367431640625E-7d)));
        linkedHashMapF.put("m_native", Integer.valueOf((int) Math.rint(is5Var.d * 9.5367431640625E-7d)));
        if (r32.z().booleanValue()) {
            linkedHashMapF.put("total_java", Integer.valueOf((int) Math.rint(is5Var.g * 9.765625E-4d)));
            linkedHashMapF.put("total_native", Integer.valueOf((int) Math.rint(is5Var.f3320h * 9.765625E-4d)));
        }
        tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
    }

    public static void p(String str, String str2, String str3, String str4, String str5, int i2, int i3, int i4, int i5, int i6, int i7, String str6, String str7, String str8, int i8, int i9) {
        String str9 = (i9 & 8) != 0 ? "" : str4;
        String str10 = (i9 & 16) != 0 ? "" : str5;
        int i10 = (i9 & 32) != 0 ? -1 : i2;
        int i11 = (i9 & 64) != 0 ? -1 : i3;
        int i12 = (i9 & 128) != 0 ? -1 : i4;
        int i13 = (i9 & 256) != 0 ? -1 : i5;
        int i14 = (i9 & 512) != 0 ? -1 : i6;
        int i15 = (i9 & 1024) != 0 ? -1 : i7;
        String str11 = (i9 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str6;
        String str12 = (i9 & 4096) != 0 ? "" : str7;
        String str13 = (i9 & 8192) == 0 ? str8 : "";
        int i16 = (i9 & 16384) != 0 ? 0 : i8;
        LinkedHashMap linkedHashMapP = dv9.p(str3, str11, "_action", str);
        linkedHashMapP.put("_scene_name", str2);
        linkedHashMapP.put("_page_name", str3);
        if (str9.length() > 0) {
            linkedHashMapP.put("_story_id", str9);
        }
        linkedHashMapP.put("sub_type", Integer.valueOf(xxa.a.x()));
        if (str10.length() > 0) {
            linkedHashMapP.put("_chap_id", str10);
        }
        if (i10 != -1) {
            linkedHashMapP.put("_chap_order_id", Integer.valueOf(i10));
        }
        if (i11 != -1) {
            linkedHashMapP.put("story_vote", Integer.valueOf(i11));
        }
        if (i12 != -1) {
            linkedHashMapP.put("vote", Integer.valueOf(i12));
        }
        if (i13 != -1) {
            linkedHashMapP.put("agree_cnt", Integer.valueOf(i13));
        }
        if (i14 != -1) {
            linkedHashMapP.put("vote_left", Integer.valueOf(i14));
        }
        if (i15 != -1) {
            linkedHashMapP.put("ranking", Integer.valueOf(i15));
        }
        if (str11.length() > 0) {
            linkedHashMapP.put("vote_id", str11);
        }
        if (str12.length() > 0) {
            linkedHashMapP.put("appEntry", str12);
        }
        if (str13.length() > 0) {
            linkedHashMapP.put("tab_name", str13);
        }
        linkedHashMapP.put("popup_type", Integer.valueOf(i16));
        lt8.a.I("m_custom_event", "story_vote", linkedHashMapP);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0168  */
    public static void q(String str, String str2, int i2, long j, int i3, int i4, Long l, Long l2, Long l3, ps7 ps7Var, oq8 oq8Var, Integer num, Float f, Integer num2, String str3, int i5, String str4, Long l4, int i6) {
        int i7;
        Integer numValueOf;
        Long lValueOf;
        String strValueOf;
        Long lValueOf2;
        Integer videoType;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        int i8 = (i6 & 32) != 0 ? 0 : i4;
        Integer num3 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? Integer.MIN_VALUE : num;
        Float fValueOf = (i6 & 4096) != 0 ? Float.valueOf(-1.0f) : f;
        Integer num4 = (i6 & 8192) != 0 ? 0 : num2;
        String str5 = (i6 & 16384) != 0 ? "" : str3;
        int i9 = (32768 & i6) != 0 ? 0 : i5;
        String str6 = (65536 & i6) != 0 ? "" : str4;
        Long l5 = (i6 & 131072) != 0 ? 0L : l4;
        str5.getClass();
        if (ps7Var == null || ((int) ps7Var.g()) != 0) {
            i7 = (ps7Var == null || ps7Var.k != Integer.MIN_VALUE) ? 3 : 0;
        } else {
            i7 = ps7Var.k == Integer.MIN_VALUE ? 1 : 2;
        }
        int i10 = oq8Var != null ? oq8Var.c : 0;
        int i11 = oq8Var != null ? oq8Var.d : 0;
        long j2 = ps7Var != null ? ps7Var.o / 1000 : 0L;
        String str7 = ps7Var != null ? ps7Var.s : null;
        String str8 = str7 == null ? "" : str7;
        int i12 = (ps7Var == null || !ps7Var.l) ? 0 : 1;
        int i13 = ps7Var != null ? ps7Var.m : -1;
        String str9 = ps7Var != null ? ps7Var.n : BuildConfig.FLAVOR;
        int i14 = ps7Var != null ? ps7Var.p : 1;
        Integer numValueOf2 = (ps7Var == null || (playBackStatistics$PopupTypes = ps7Var.r) == null) ? null : Integer.valueOf(playBackStatistics$PopupTypes.ordinal());
        Boolean boolValueOf = oq8Var != null ? Boolean.valueOf(oq8Var.j) : null;
        String str10 = oq8Var != null ? oq8Var.t : null;
        PlayBackReport$CommonParameter playBackReport$CommonParameter = new PlayBackReport$CommonParameter(str, str2, i2, Long.valueOf(j), i10, i11, j2, i3, i12, i13, str6, l5, str9, i14, numValueOf2, num4, str5, boolValueOf, str8, str10 == null ? "" : str10, oq8Var != null ? oq8Var.u : 0, null, oq8Var != null && oq8Var.y, oq8Var != null && oq8Var.z, 2097152, null);
        if (l == null) {
            numValueOf = null;
        } else {
            Long l6 = l.longValue() > 0 ? l : null;
            if (l6 != null) {
                numValueOf = Integer.valueOf((int) ((l3.longValue() / (l6.longValue() * 1000)) * 100.0f));
            } else {
                numValueOf = null;
            }
        }
        String strValueOf2 = String.valueOf(oq8Var != null ? Integer.valueOf(oq8Var.g) : null);
        Boolean boolValueOf2 = oq8Var != null ? Boolean.valueOf(oq8Var.n) : null;
        Integer numValueOf3 = Integer.valueOf(i7);
        Integer numValueOf4 = ps7Var != null ? Integer.valueOf(ps7Var.c) : null;
        int i15 = i8;
        if (ps7Var != null) {
            if (((int) ps7Var.d) != 0) {
                ps7Var.c();
            }
            lValueOf = Long.valueOf(ps7Var.e);
        } else {
            lValueOf = null;
        }
        int i16 = ps7Var != null ? ps7Var.a : 0;
        int i17 = ps7Var != null ? ps7Var.b : 0;
        long jLongValue = ((i7 == 0 || i7 == 3) && l2 != null) ? (l2.longValue() + 999999) / 1000000 : 0L;
        int iIntValue = ((i7 == 0 || i7 == 3) && numValueOf != null) ? numValueOf.intValue() : 0;
        if (i7 != 1) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(ps7Var != null ? Long.valueOf(ps7Var.f()) : null);
        }
        int i18 = i9;
        if (ps7Var != null) {
            long j3 = ps7Var.g;
            ps7Var.g = 0L;
            lValueOf2 = Long.valueOf(j3);
        } else {
            lValueOf2 = null;
        }
        String str11 = oq8Var != null ? oq8Var.w : null;
        if (str11 == null) {
            str11 = "";
        }
        LinkedHashMap linkedHashMapF = f(playBackReport$CommonParameter);
        int i19 = i16;
        linkedHashMapF.put("_action", "player_end");
        if (i18 > 0) {
            linkedHashMapF.put("overlap", Integer.valueOf(i18));
        }
        linkedHashMapF.put("clarity", strValueOf2);
        if (i15 > 0 && (videoType = playBackReport$CommonParameter.getVideoType()) != null && videoType.intValue() == 2) {
            linkedHashMapF.put("bit_rate", Integer.valueOf(i15));
        }
        linkedHashMapF.put("hw_decode", Integer.valueOf(!Intrinsics.b(boolValueOf2, Boolean.FALSE) ? 1 : 0));
        if (pq8.c()) {
            String cdnPrd = playBackReport$CommonParameter.getCdnPrd();
            if (cdnPrd != null) {
                if (cdnPrd.length() <= 0) {
                    cdnPrd = null;
                }
                if (cdnPrd != null) {
                    linkedHashMapF.put("cdn_prd", cdnPrd);
                }
            }
            String pHost = playBackReport$CommonParameter.getPHost();
            if (pHost.length() <= 0) {
                pHost = null;
            }
            if (pHost != null) {
                linkedHashMapF.put("p_host", pHost);
            }
        }
        linkedHashMapF.put("end_type", numValueOf3);
        if (numValueOf4 != null && numValueOf4.intValue() > 0) {
            linkedHashMapF.put("buffer_count", numValueOf4);
            linkedHashMapF.put("buffer_time", lValueOf);
        }
        if (i19 > 0) {
            linkedHashMapF.put("s_buffer", Integer.valueOf(i19));
        }
        if (i17 > 0) {
            linkedHashMapF.put("d_buffer", Integer.valueOf(i17));
        }
        linkedHashMapF.put("p_duration", Long.valueOf(jLongValue >= 0 ? jLongValue : 0L));
        if (iIntValue > 100) {
            iIntValue = 100;
        }
        linkedHashMapF.put("progress", Integer.valueOf(iIntValue));
        if (i7 == 1 || i7 == 2) {
            linkedHashMapF.put("load_time", strValueOf);
            linkedHashMapF.put("pre_time", lValueOf2);
            linkedHashMapF.put("state", num3);
            linkedHashMapF.put("network", fValueOf);
            linkedHashMapF.put("error_type", 0);
            if (pq8.b()) {
                linkedHashMapF.put("vps", str11);
            }
        }
        int iC = js5.c();
        int iD = js5.d();
        if (iC > 0) {
            linkedHashMapF.put(NotificationCompat.CATEGORY_ALARM, Integer.valueOf(js5.c()));
        }
        if (iD > 0) {
            linkedHashMapF.put("nalarm", Integer.valueOf(js5.d()));
        }
        tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
    }

    public static void r(String str, String str2, int i2, long j, int i3, String str3, String str4, Long l, ps7 ps7Var, oq8 oq8Var, int i4) {
        int i5;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        oq8Var.getClass();
        int i6 = oq8Var.k;
        if (i6 == 0) {
            i6 = oq8Var.l;
        }
        if (i6 != 360) {
            i5 = 540;
            if (i6 != 480) {
                if (i6 == 540) {
                    i5 = 960;
                } else if (i6 == 720) {
                    i5 = 1280;
                } else if (i6 == 1080) {
                    i5 = 1920;
                } else if (i6 != 1440) {
                    i5 = i6 != 2160 ? 0 : 3840;
                } else {
                    i5 = 2560;
                }
            }
        } else {
            i5 = 640;
        }
        int i7 = i4 == 1 ? i6 : i5;
        int i8 = i4 == 1 ? i5 : i6;
        long j2 = ps7Var != null ? ps7Var.o / 1000 : 0L;
        Integer numValueOf = null;
        String str5 = ps7Var != null ? ps7Var.s : null;
        String str6 = str5 == null ? "" : str5;
        int i9 = (ps7Var == null || !ps7Var.l) ? 0 : 1;
        int i10 = ps7Var != null ? ps7Var.m : -1;
        String str7 = ps7Var != null ? ps7Var.n : BuildConfig.FLAVOR;
        int i11 = ps7Var != null ? ps7Var.p : 1;
        if (ps7Var != null && (playBackStatistics$PopupTypes = ps7Var.r) != null) {
            numValueOf = Integer.valueOf(playBackStatistics$PopupTypes.ordinal());
        }
        PlayBackReport$CommonParameter playBackReport$CommonParameter = new PlayBackReport$CommonParameter(str, str2, i2, Long.valueOf(j), i7, i8, j2, i3, i9, i10, "", 0L, str7, i11, numValueOf, Integer.valueOf(oq8Var.f3834i), oq8Var.f3833h, Boolean.valueOf(oq8Var.j), str6, oq8Var.t, oq8Var.u, oq8Var.v, oq8Var.y, oq8Var.z);
        js5.b();
        if (ps7Var == null || ((int) ps7Var.g()) != 0) {
            m(String.valueOf(oq8Var.g), l, Boolean.valueOf(oq8Var.n), str3, str4, playBackReport$CommonParameter);
        } else {
            n(ps7Var.f(), str3, str4, playBackReport$CommonParameter);
        }
    }

    public static void s(String str, String str2, int i2, long j, int i3, Integer num, int i4, ps7 ps7Var, Integer num2, String str3, Boolean bool, boolean z, boolean z2, String str4, Long l, int i5) {
        int iIntValue;
        int iIntValue2;
        int i6;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        Integer num3 = (i5 & 256) != 0 ? 0 : num2;
        String str5 = (i5 & 512) != 0 ? "" : str3;
        Boolean bool2 = (i5 & 1024) != 0 ? Boolean.FALSE : bool;
        boolean z3 = (i5 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? false : z;
        boolean z4 = (i5 & 4096) != 0 ? false : z2;
        String str6 = (i5 & 8192) != 0 ? "" : str4;
        Long l2 = (i5 & 16384) != 0 ? 0L : l;
        if (num != null && num.intValue() == 360) {
            iIntValue = 640;
        } else {
            iIntValue = 540;
            if (num == null || num.intValue() != 480) {
                if (num != null && num.intValue() == 540) {
                    iIntValue = 960;
                } else if (num != null && num.intValue() == 720) {
                    iIntValue = 1280;
                } else if (num != null && num.intValue() == 1080) {
                    iIntValue = 1920;
                } else if (num != null && num.intValue() == 1440) {
                    iIntValue = 2560;
                } else {
                    iIntValue = (num != null && num.intValue() == 2160) ? 3840 : 0;
                }
            }
        }
        if (i4 == 1) {
            iIntValue2 = num != null ? num.intValue() : 0;
        } else {
            iIntValue2 = iIntValue;
        }
        if (i4 == 1) {
            i6 = iIntValue;
        } else if (num != null) {
            iIntValue = num.intValue();
            i6 = iIntValue;
        } else {
            i6 = 0;
        }
        long j2 = ps7Var != null ? ps7Var.o / 1000 : 0L;
        String str7 = ps7Var != null ? ps7Var.s : null;
        PlayBackReport$CommonParameter playBackReport$CommonParameter = new PlayBackReport$CommonParameter(str, str2, i2, Long.valueOf(j), iIntValue2, i6, j2, i3, (ps7Var == null || !ps7Var.l) ? 0 : 1, ps7Var != null ? ps7Var.m : -1, str6, l2, ps7Var != null ? ps7Var.n : BuildConfig.FLAVOR, ps7Var != null ? ps7Var.p : 1, (ps7Var == null || (playBackStatistics$PopupTypes = ps7Var.r) == null) ? null : Integer.valueOf(playBackStatistics$PopupTypes.ordinal()), num3, str5, bool2, str7 == null ? "" : str7, null, 0, null, z3, z4, 3670016, null);
        LinkedHashMap linkedHashMapF = f(playBackReport$CommonParameter);
        if (pq8.c()) {
            String pHost = playBackReport$CommonParameter.getPHost();
            String str8 = pHost.length() > 0 ? pHost : null;
            if (str8 != null) {
                linkedHashMapF.put("p_host", str8);
            }
        }
        linkedHashMapF.put("_action", "player_start");
        tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
    }

    public static void t(String str, String str2, int i2, long j, int i3, ps7 ps7Var, oq8 oq8Var, Integer num, String str3, PreloadResult preloadResult, String str4, Long l, int i4) {
        long j2;
        Long lValueOf;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        Integer num2 = (i4 & 256) != 0 ? 0 : num;
        String str5 = (i4 & 512) != 0 ? "" : str3;
        PreloadResult preloadResult2 = (i4 & 1024) != 0 ? null : preloadResult;
        String str6 = (i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str4;
        Long l2 = (i4 & 4096) != 0 ? 0L : l;
        oq8Var.getClass();
        int i5 = oq8Var.c;
        int i6 = oq8Var.d;
        long j3 = ps7Var != null ? ps7Var.o / 1000 : 0L;
        String str7 = ps7Var != null ? ps7Var.s : null;
        PreloadResult preloadResult3 = preloadResult2;
        PlayBackReport$CommonParameter playBackReport$CommonParameter = new PlayBackReport$CommonParameter(str, str2, i2, Long.valueOf(j), i5, i6, j3, i3, (ps7Var == null || !ps7Var.l) ? 0 : 1, ps7Var != null ? ps7Var.m : -1, str6, l2, ps7Var != null ? ps7Var.n : BuildConfig.FLAVOR, ps7Var != null ? ps7Var.p : 1, (ps7Var == null || (playBackStatistics$PopupTypes = ps7Var.r) == null) ? null : Integer.valueOf(playBackStatistics$PopupTypes.ordinal()), num2, str5, Boolean.valueOf(oq8Var.j), str7 == null ? "" : str7, null, oq8Var.u, null, oq8Var.y, oq8Var.z, 2621440, null);
        if (ps7Var == null || ps7Var.v != 3) {
            j2 = oq8Var.o > 0 ? 1L : 0L;
        } else {
            j2 = 2;
        }
        String strValueOf = String.valueOf(oq8Var.g);
        Boolean boolValueOf = Boolean.valueOf(oq8Var.n);
        if (ps7Var != null) {
            long j4 = ps7Var.g;
            ps7Var.g = 0L;
            lValueOf = Long.valueOf(j4);
        } else {
            lValueOf = null;
        }
        Long lValueOf2 = ps7Var != null ? Long.valueOf(ps7Var.g()) : null;
        long j5 = oq8Var.o;
        Long lValueOf3 = ps7Var != null ? Long.valueOf(jg8.e(ps7Var.F, 0L, 800000L)) : null;
        Boolean boolValueOf2 = Boolean.valueOf(oq8Var.x);
        Integer taskResult = preloadResult3 != null ? preloadResult3.getTaskResult() : null;
        Integer resolution = preloadResult3 != null ? preloadResult3.getResolution() : null;
        Integer bufferDuration = preloadResult3 != null ? preloadResult3.getBufferDuration() : null;
        Long successCallbackCostMs = preloadResult3 != null ? preloadResult3.getSuccessCallbackCostMs() : null;
        LinkedHashMap linkedHashMapF = f(playBackReport$CommonParameter);
        long j6 = j2;
        linkedHashMapF.put("_action", "player_success");
        linkedHashMapF.put("clarity", strValueOf);
        linkedHashMapF.put("hw_decode", Integer.valueOf(!boolValueOf.equals(Boolean.FALSE) ? 1 : 0));
        linkedHashMapF.put("t1", lValueOf3);
        linkedHashMapF.put("t2", Long.valueOf(j5 / 1024));
        linkedHashMapF.put("t3", Integer.valueOf(bxb.g));
        linkedHashMapF.put("prepare_time", lValueOf);
        linkedHashMapF.put("open_time", lValueOf2);
        if (pq8.c()) {
            String pHost = playBackReport$CommonParameter.getPHost();
            if (pHost.length() <= 0) {
                pHost = null;
            }
            if (pHost != null) {
                linkedHashMapF.put("p_host", pHost);
            }
            int cdnCst = playBackReport$CommonParameter.getCdnCst();
            Integer numValueOf = cdnCst > 0 ? Integer.valueOf(cdnCst) : null;
            if (numValueOf != null) {
                linkedHashMapF.put("cdn_cst", Integer.valueOf(numValueOf.intValue()));
            }
        }
        linkedHashMapF.put("cache", Long.valueOf(j6));
        Boolean bool = Boolean.TRUE;
        if (boolValueOf2.equals(bool)) {
            linkedHashMapF.put("change", bool);
        }
        if (pq8.d()) {
            linkedHashMapF.put("taskResult", Integer.valueOf(taskResult != null ? taskResult.intValue() : -10));
            linkedHashMapF.put("pixel", Integer.valueOf(resolution != null ? resolution.intValue() : -10));
            linkedHashMapF.put("bD", Integer.valueOf(bufferDuration != null ? bufferDuration.intValue() : -10));
            linkedHashMapF.put("pC", Long.valueOf(successCallbackCostMs != null ? successCallbackCostMs.longValue() : -10L));
        }
        tt8.a.m("m_performance_event", "play_stat", linkedHashMapF);
    }

    public static void u(String str, String str2, int i2, Long l, String str3, String str4, Long l2, ps7 ps7Var, fy7 fy7Var, String str5, Long l3) {
        int i3;
        PlayBackStatistics$PopupTypes playBackStatistics$PopupTypes;
        Integer numValueOf = Integer.valueOf(fy7Var.f2812i);
        int iIntValue = numValueOf.intValue() == 0 ? fy7Var.j : numValueOf.intValue();
        if (iIntValue == 0) {
            iIntValue = fy7Var.c();
        }
        int i4 = iIntValue;
        int i5 = 540;
        if (i4 == 360 || i4 == 480) {
            i3 = i5;
        } else {
            if (i4 != 540) {
                i5 = 1080;
                if (i4 != 720) {
                    if (i4 != 1080) {
                        i3 = 0;
                    } else {
                        i5 = 1920;
                    }
                }
            } else {
                i5 = 960;
            }
            i3 = i5;
        }
        long j = ps7Var != null ? ps7Var.o / 1000 : 0L;
        Integer numValueOf2 = null;
        String str6 = ps7Var != null ? ps7Var.s : null;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = str6;
        int i6 = (ps7Var == null || !ps7Var.l) ? 0 : 1;
        if (ps7Var != null && (playBackStatistics$PopupTypes = ps7Var.r) != null) {
            numValueOf2 = Integer.valueOf(playBackStatistics$PopupTypes.ordinal());
        }
        PlayBackReport$CommonParameter playBackReport$CommonParameter = new PlayBackReport$CommonParameter(str, str2, i2, l, i4, i3, j, 4, i6, 0, str5, l3, null, 0, numValueOf2, null, null, null, str7, null, 0, null, false, false, 16495104, null);
        if (ps7Var == null || ((int) ps7Var.g()) != 0) {
            m(String.valueOf(Integer.valueOf(fy7Var.f2811h)), l2, Boolean.valueOf(fy7Var.s), str3, str4, playBackReport$CommonParameter);
        } else {
            n(ps7Var.f(), str3, str4, playBackReport$CommonParameter);
        }
    }

    @Override // defpackage.mc3
    public nc3 a(RealCall realCall) {
        List listF;
        k.k.getClass();
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.a("network_monitor_switch", false).booleanValue() && (listF = k.f()) != null) {
            String path = realCall.request().a.m().getPath();
            path.getClass();
            if (listF.contains(path.substring(1))) {
                return new kf8();
            }
        }
        return new qt8();
    }

    @Override // defpackage.zx
    public void b(xe2 xe2Var, int i2, int[] iArr, int[] iArr2) {
        xe2Var.getClass();
        iArr.getClass();
        iArr2.getClass();
        iArr.getClass();
        iArr2.getClass();
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int i6 = iArr[i3];
            iArr2[i4] = i5;
            i5 += i6;
            i3++;
            i4++;
        }
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        Object objC = trVar.c(new xd8(eo0.class, Executor.class));
        objC.getClass();
        return xz8.B((Executor) objC);
    }

    @Override // defpackage.dd7
    public m99 createSeekMap() {
        return new na0(C.TIME_UNSET);
    }

    @Override // defpackage.dd7
    public long d(di3 di3Var) {
        return -1L;
    }

    @Override // defpackage.z3b
    public void g(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new y3b((ByteBuffer) obj));
    }

    @Override // defpackage.f12
    public Integer i(Object obj) {
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        return null;
    }

    @Override // defpackage.mi2
    public void o(String str, String str2, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
        aqa aqaVar = (aqa) obj;
        int i2 = aqaVar.o == "quic" ? 1 : 0;
        String strAddToTaskMap = Diagnosis.addToTaskMap(new ni2(str, jSONObject, aqaVar));
        if (strAddToTaskMap != null) {
            Diagnosis.startUdpDetect(strAddToTaskMap, str, j, str2, aqaVar.b, aqaVar.m, aqaVar.n, aqaVar.d, aqaVar.e, aqaVar.f, aqaVar.g, i2, i2);
            StringBuilder sb = new StringBuilder("start udp detect ");
            sb.append(aqaVar.b);
            sb.append(":");
            sb.append(aqaVar.m);
            sb.append(", maxTimes: ");
            sb.append(aqaVar.d);
            sb.append(", timeout: ");
            sb.append(aqaVar.e);
            sb.append(", interval: ");
            y02.p(aqaVar.f, " by ", str2, " with netId: ", sb);
            sb.append(j);
            Log.c("Diagnosis", sb.toString());
        }
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }

    public Double v(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        return null;
    }

    public Float x(Object obj) {
        if (obj instanceof Float) {
            return (Float) obj;
        }
        return null;
    }

    public String y(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzau());
            case 20:
                return Long.valueOf(zznu.zzr());
            case 21:
                return Integer.valueOf((int) zznu.zzc());
            default:
                return Boolean.valueOf(zzoz.zza());
        }
    }

    @Override // defpackage.dd7, defpackage.ed7
    public void startSeek(long j) {
    }

    @Override // defpackage.mi2
    public void w(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, ul4 ul4Var, li2 li2Var) {
    }
}
