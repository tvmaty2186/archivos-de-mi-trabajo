package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import com.newleaf.app.android.victor.player.media.ExoTextureView;
import defpackage.ki1;
import defpackage.qq2;
import defpackage.rv;
import defpackage.yt9;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    public final /* synthetic */ qq2 a;
    public final /* synthetic */ ExoTextureView b;
    public final /* synthetic */ HallBannerInfo c;
    public final /* synthetic */ int d;

    public c(qq2 qq2Var, HallBannerInfo hallBannerInfo, int i2, ExoTextureView exoTextureView) {
        this.a = qq2Var;
        this.b = exoTextureView;
        this.c = hallBannerInfo;
        this.d = i2;
    }

    public final void a(String str) {
        this.a.getClass();
        ExoTextureView exoTextureView = this.b;
        Object tag = exoTextureView.getTag(R.id.list_auto_player_video);
        HallBannerInfo hallBannerInfo = tag instanceof HallBannerInfo ? (HallBannerInfo) tag : null;
        if (Intrinsics.b(hallBannerInfo != null ? hallBannerInfo.getPlay_url() : null, str)) {
            exoTextureView.setVisibility(8);
        }
    }

    public final void b(File file, String str) {
        str.getClass();
        file.getClass();
        qq2 qq2Var = this.a;
        qq2Var.getClass();
        ExoTextureView exoTextureView = this.b;
        Object tag = exoTextureView.getTag(R.id.list_auto_player_video);
        HallBannerInfo hallBannerInfo = tag instanceof HallBannerInfo ? (HallBannerInfo) tag : null;
        if (Intrinsics.b(hallBannerInfo != null ? hallBannerInfo.getPlay_url() : null, str)) {
            try {
                yt9 yt9Var = qq2Var.e;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                qq2Var.e = ki1.C(androidx.lifecycle.b.a(qq2Var.a), null, null, new DiscoverNewBannerViewHolder2$startPlayer$1$onSuccess$1(this.a, this.b, file, this.c, this.d, hallBannerInfo, null), 3);
            } catch (Exception e) {
                rv.C("HallAutoPlayerHelper", e.toString());
                exoTextureView.setVisibility(8);
            }
        }
    }
}
