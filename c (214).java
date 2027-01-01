package com.newleaf.app.android.victor.player.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public static void a(Context context, String str, String str2, Long l, boolean z, String str3, boolean z2, int i2, boolean z3, String str4, StartPlay startPlay, String str5, boolean z4, RecommendData recommendData, String str6, boolean z5, int i3, boolean z6, int i4, int i5, String str7, String str8, LandingPageRecBook landingPageRecBook, String str9, boolean z7, Function1 function1, String str10, boolean z8, boolean z9) {
        context.getClass();
        str3.getClass();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new EpisodePlayerActivity$Companion$jumpToEpisodePlayerActivity$1(z8, str, startPlay, l, str2, null));
        Intent intent = new Intent(context, (Class<?>) EpisodePlayerActivity.class);
        intent.putExtra("book_id", str);
        intent.putExtra("play_list_id", str10);
        intent.putExtra("chapter_id", str2);
        intent.putExtra("seek_to_duration", l);
        intent.putExtra("is_from_for_you", z);
        intent.putExtra("page_from", str3);
        intent.putExtra("is_from_deeplink", z2);
        intent.putExtra("is_from_push", z6);
        intent.putExtra("shelf_id", i2);
        intent.putExtra("play_trace_id", str4);
        if (z3) {
            intent.addFlags(67108864);
        }
        intent.putExtra("start_play", startPlay);
        intent.putExtra("play_type", str5);
        intent.putExtra("fixed_chapter", z5);
        intent.putExtra("need_show_exit_recommend", z4);
        intent.putExtra("report_info", str6);
        intent.putExtra("hall_data_id", i4);
        intent.putExtra("first_channel_id", i5);
        intent.putExtra("second_channel_id", str7);
        if (recommendData != null) {
            intent.putExtra("extras_finish_recommend", recommendData);
        }
        intent.putExtra("from_web_scene", str8);
        intent.putExtra("landing_rec_book", landingPageRecBook);
        intent.putExtra("from_spm_id", str9);
        intent.putExtra("opening_anim_candidate", z9);
        if (z7) {
            intent.addFlags(268435456);
        }
        try {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
                context.startActivity(intent);
            } else if (i3 < 0 || z7) {
                ((Activity) context).startActivity(intent);
            } else {
                ((Activity) context).startActivityForResult(intent, i3);
            }
        } catch (RuntimeException e) {
            if (function1 == null) {
                throw e;
            }
            function1.invoke(e);
        }
    }

    public static void b(Fragment fragment, HallBookBean hallBookBean, long j, int i2, String str, String str2) {
        Regex regex = EpisodePlayerActivity.c0;
        fragment.getClass();
        Intent intent = new Intent(fragment.getContext(), (Class<?>) EpisodePlayerActivity.class);
        intent.putExtra("book_id", hallBookBean.getBook_id());
        SeriesCombineInfo playList = hallBookBean.getPlayList();
        intent.putExtra("play_list_id", playList != null ? playList.getId() : null);
        intent.putExtra("is_from_for_you", true);
        intent.putExtra("page_from", "for_you");
        intent.putExtra("shelf_id", i2);
        intent.putExtra("from_video_type", hallBookBean.getVideo_type());
        intent.putExtra("video_pic", hallBookBean.getVideo_pic());
        intent.putExtra("seek_to_duration", j);
        intent.putExtra("need_show_catalog", false);
        intent.putExtra("preVideoId", hallBookBean.getVideo_id());
        intent.putExtra("play_info", "");
        intent.putExtra("hall_book_bean", hallBookBean);
        intent.putExtra("play_trace_id", str);
        intent.putExtra("start_play", hallBookBean.getStart_play());
        intent.putExtra("report_info", str2);
        fragment.startActivityForResult(intent, 1);
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new EpisodePlayerActivity$Companion$jumpToPlayerFromFouYou$2(hallBookBean, j, null));
    }
}
