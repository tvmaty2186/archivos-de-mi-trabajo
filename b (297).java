package com.newleaf.app.android.victor.interackPlayer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.util.c;
import defpackage.bq7;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static void a(Context context, String str, String str2, Long l, String str3, boolean z, int i2, boolean z2, String str4, StartPlay startPlay, RecommendData recommendData, boolean z3, String str5, int i3, boolean z4, boolean z5, int i4, int i5, String str6, String str7) {
        context.getClass();
        str3.getClass();
        bq7.a(false);
        Lazy lazy = c.a;
        c.c(null, null, null, new InteractPlayerActivity$Companion$jumpToInteractPlayerActivity$1(str, str2, startPlay, null));
        Intent intent = new Intent(context, (Class<?>) InteractPlayerActivity.class);
        intent.putExtra("book_id", str);
        intent.putExtra("chapter_id", str2);
        intent.putExtra("seek_to_duration", l);
        intent.putExtra("page_from", str3);
        intent.putExtra("is_from_deeplink", z);
        intent.putExtra("is_from_push", z4);
        intent.putExtra("shelf_id", i2);
        intent.putExtra("play_trace_id", str4);
        if (z2) {
            intent.addFlags(67108864);
        }
        intent.putExtra("start_play", startPlay);
        if (recommendData != null) {
            intent.putExtra("extras_finish_recommend", recommendData);
        }
        intent.putExtra("need_show_exit_recommend", z3);
        intent.putExtra("report_info", str5);
        intent.putExtra("fixed_chapter", z5);
        intent.putExtra("hall_data_id", i4);
        intent.putExtra("first_channel_id", i5);
        intent.putExtra("second_channel_id", str6);
        intent.putExtra("from_web_scene", str7);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } else if (i3 >= 0) {
            ((Activity) context).startActivityForResult(intent, i3);
        } else {
            ((Activity) context).startActivity(intent);
        }
    }
}
