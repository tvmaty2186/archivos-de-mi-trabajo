package com.newleaf.app.android.victor.common;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.StartPlay;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.player.bean.RecommendData;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.unity3d.ads.BuildConfig;
import defpackage.bq7;
import defpackage.gd7;
import defpackage.ki1;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ps6;
import defpackage.rea;
import defpackage.u82;
import defpackage.ws1;
import defpackage.y69;
import defpackage.y7;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static void a(ws1 ws1Var, long j, Function0 function0) {
        ws1Var.getClass();
        pa2 pa2Var = ow2.a;
        ki1.C(ws1Var, u82.b, null, new ActivityExtKt$delayToMain$1(j, null, function0, null), 2);
    }

    public static final Activity b(Context context) {
        context.getClass();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        baseContext.getClass();
        return b(baseContext);
    }

    public static final AppCompatActivity c(Context context) {
        context.getClass();
        Activity activityB = b(context);
        if (activityB instanceof AppCompatActivity) {
            return (AppCompatActivity) activityB;
        }
        return null;
    }

    public static final int d(AppCompatActivity appCompatActivity, int i2) {
        float fG = z69.g();
        if (z69.m(appCompatActivity) || i2 == 0) {
            return 0;
        }
        double d = fG;
        return (d >= 2.0d || d <= 0.5d) ? 0 : 1;
    }

    public static final int e(int i2, float f, int i3, int i4) {
        y69 y69Var;
        float f2 = (f <= 0.0f || Math.abs(f) > Float.MAX_VALUE) ? 0.0f : 1.0f / f;
        boolean z = z69.a;
        float f3 = (i3 <= 0 || i4 <= 0) ? 0.0f : i4 / i3;
        if (f3 != 0.0f) {
            f2 = f3;
        }
        if (f2 <= 0.0f || Float.isNaN(f2) || Float.isInfinite(f2)) {
            y69Var = null;
        } else {
            float fG = z69.g();
            if (Math.abs(fG - f2) < 1.0E-4f) {
                y69Var = new y69(0.0f, 0.0f, 0.0f, "None");
            } else {
                float fMax = Math.max(0.0f, Math.min(1.0f - (Math.min(f2, fG) / Math.max(f2, fG)), 1.0f));
                float f4 = fMax / 2.0f;
                y69Var = fG > f2 ? new y69(fMax, f4, i3 * f4, "LeftRight") : new y69(fMax, f4, i4 * f4, "DownUp");
            }
        }
        return (z69.c || i2 == 0 || (y69Var != null ? y69Var.b : Float.MAX_VALUE) > 0.12f) ? 0 : 1;
    }

    public static void f(Context context, String str, int i2, String str2, Long l, String str3, boolean z, int i3, String str4, StartPlay startPlay, String str5, RecommendData recommendData, String str6, boolean z2, int i4, int i5, String str7, String str8, LandingPageRecBook landingPageRecBook, gd7 gd7Var, String str9, boolean z3, boolean z4, int i6) {
        Activity activityC;
        Activity activityC2;
        String str10 = (i6 & 4) != 0 ? null : str2;
        Long l2 = (i6 & 8) != 0 ? 0L : l;
        boolean z5 = (i6 & 64) != 0 ? false : z;
        int i7 = (i6 & 128) != 0 ? 0 : i3;
        boolean z6 = (i6 & 256) == 0;
        StartPlay startPlay2 = (i6 & 1024) != 0 ? null : startPlay;
        String str11 = (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str5;
        boolean z7 = (i6 & 4096) != 0;
        RecommendData recommendData2 = (i6 & 8192) != 0 ? null : recommendData;
        String str12 = (i6 & 16384) != 0 ? null : str6;
        int i8 = (32768 & i6) != 0 ? 0 : -1;
        boolean z8 = (65536 & i6) == 0;
        boolean z9 = (131072 & i6) != 0 ? false : z2;
        int i9 = (262144 & i6) != 0 ? -1 : i4;
        int i10 = (524288 & i6) != 0 ? -1 : i5;
        String str13 = (1048576 & i6) != 0 ? "" : str7;
        String str14 = (2097152 & i6) != 0 ? "" : str8;
        LandingPageRecBook landingPageRecBook2 = (i6 & 4194304) != 0 ? null : landingPageRecBook;
        String str15 = (i6 & 8388608) != 0 ? BuildConfig.FLAVOR : "home.Banner";
        boolean z10 = (i6 & 16777216) == 0;
        gd7 gd7Var2 = (i6 & 33554432) != 0 ? null : gd7Var;
        String str16 = (i6 & 67108864) != 0 ? "" : str9;
        boolean z11 = (i6 & 134217728) != 0 ? false : z3;
        boolean z12 = (i6 & 268435456) != 0 ? false : z4;
        context.getClass();
        str3.getClass();
        ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
        com.newleaf.app.android.victor.ad.backup.a.a(str);
        if (i2 == 1) {
            String str17 = str12;
            int i11 = i8;
            int i12 = i9;
            ps6 ps6Var = os6.a;
            if (ps6Var.f("InteractPlayerActivity") && (activityC = ps6Var.c("InteractPlayerActivity")) != null) {
                activityC.finish();
            }
            Regex regex = EpisodePlayerActivity.c0;
            RecommendData recommendData3 = recommendData2;
            com.newleaf.app.android.victor.player.view.c.a(context, str, str10, l2, false, str3, z5, i7, z6, str4, startPlay2, str11, z7, recommendData3, str17 == null ? "" : str17, z9, i11, z8, i12, i10, str13, str14 == null ? "" : str14, landingPageRecBook2, str15, z10, gd7Var2, str16, z11, z12);
            return;
        }
        if (i2 == 2) {
            String str18 = str12;
            ps6 ps6Var2 = os6.a;
            if (ps6Var2.f("EpisodePlayerActivity") && (activityC2 = ps6Var2.c("EpisodePlayerActivity")) != null) {
                activityC2.finish();
            }
            Regex regex2 = InteractPlayerActivity.X;
            com.newleaf.app.android.victor.interackPlayer.b.a(context, str, str10, l2, str3, z5, i7, z6, str4, startPlay2, recommendData2, z7, str18 == null ? "" : str18, i8, z8, z9, i9, i10, str13, str14 == null ? "" : str14);
            return;
        }
        if (i2 == 3) {
            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new ActivityExtKt$jumpToPlayerActivity$1(str, z5, str12, context, str3, str10, i7, str4, i9, i10, str13, z9, null));
        } else {
            if (i2 != 4) {
                return;
            }
            Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
            com.newleaf.app.android.victor.util.c.c(null, null, null, new ActivityExtKt$jumpToPlayerActivity$2(str, z5, str12, context, str3, str10, i7, str4, i9, i10, str13, z9, null));
        }
    }

    public static final void g(ForYouNewFragment forYouNewFragment, HallBookBean hallBookBean, long j, int i2, String str) {
        forYouNewFragment.getClass();
        ArrayList arrayList = com.newleaf.app.android.victor.ad.backup.a.a;
        com.newleaf.app.android.victor.ad.backup.a.a(hallBookBean.getBook_id());
        if (hallBookBean.getBook_type() != 2) {
            if (hallBookBean.getBook_type() == 1) {
                Regex regex = EpisodePlayerActivity.c0;
                String report = hallBookBean.getReport();
                com.newleaf.app.android.victor.player.view.c.b(forYouNewFragment, hallBookBean, j, i2, str, report == null ? "" : report);
                return;
            }
            return;
        }
        Regex regex2 = InteractPlayerActivity.X;
        String report2 = hallBookBean.getReport();
        String str2 = report2 != null ? report2 : "";
        bq7.a(false);
        Intent intent = new Intent(forYouNewFragment.getContext(), (Class<?>) InteractPlayerActivity.class);
        intent.putExtra("book_id", hallBookBean.getBook_id());
        intent.putExtra("chapter_id", hallBookBean.getChapter_id());
        intent.putExtra("is_from_for_you", true);
        intent.putExtra("page_from", "for_you");
        intent.putExtra("shelf_id", i2);
        intent.putExtra("from_video_type", hallBookBean.getVideo_type());
        intent.putExtra("video_pic", hallBookBean.getVideo_pic());
        intent.putExtra("seek_to_duration", j);
        intent.putExtra("need_show_catalog", false);
        intent.putExtra("preVideoId", hallBookBean.getVideo_id());
        intent.putExtra("hall_book_bean", hallBookBean);
        intent.putExtra("play_trace_id", str);
        intent.putExtra("start_play", hallBookBean.getStart_play());
        intent.putExtra("report_info", str2);
        forYouNewFragment.startActivityForResult(intent, 1);
    }

    public static final void h(int i2, Activity activity, int i3) {
        if ((i2 <= 0 && i3 <= 0) || activity == null || activity.isFinishing()) {
            return;
        }
        try {
            rea.e(activity, R.layout.layout_toast_recharge_success, 17, 0, new y7(i2, i3, 0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
