package defpackage;

import android.view.View;
import android.widget.VideoView;
import com.applovin.impl.f1;
import com.applovin.impl.p1;
import com.applovin.impl.y1;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.VerifyCodeView;
import com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.ui.view.k;
import com.vungle.ads.internal.ui.view.m;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import io.bidmachine.rendering.internal.view.privacy.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sz9 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sz9(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                StyledPlayerControlView.a((StyledPlayerControlView) obj);
                return;
            case 1:
                StyledPlayerControlView styledPlayerControlView = ((tz9) obj).m;
                tu7 tu7Var = styledPlayerControlView.h0;
                if (tu7Var == null) {
                    return;
                }
                qb2 qb2VarT = ((sf3) tu7Var).t();
                tu7 tu7Var2 = styledPlayerControlView.h0;
                int i3 = iya.a;
                qb2VarT.getClass();
                ob2 ob2Var = new ob2(qb2VarT);
                ob2Var.a(1);
                ob2Var.e(1);
                ((sf3) tu7Var2).P(new qb2(ob2Var));
                styledPlayerControlView.f.j[1] = styledPlayerControlView.getResources().getString(R.string.exo_track_selection_auto);
                styledPlayerControlView.k.dismiss();
                return;
            case 2:
                xz9 xz9Var = (xz9) obj;
                StyledPlayerControlView styledPlayerControlView2 = xz9Var.f;
                int adapterPosition = xz9Var.getAdapterPosition();
                View view2 = styledPlayerControlView2.z;
                if (adapterPosition == 0) {
                    ww7 ww7Var = styledPlayerControlView2.g;
                    view2.getClass();
                    styledPlayerControlView2.d(ww7Var, view2);
                    return;
                } else {
                    if (adapterPosition != 1) {
                        styledPlayerControlView2.k.dismiss();
                        return;
                    }
                    tz9 tz9Var = styledPlayerControlView2.f977i;
                    view2.getClass();
                    styledPlayerControlView2.d(tz9Var, view2);
                    return;
                }
            case 3:
                StyledPlayerControlView styledPlayerControlView3 = ((tz9) obj).m;
                tu7 tu7Var3 = styledPlayerControlView3.h0;
                if (tu7Var3 != null) {
                    qb2 qb2VarT2 = ((sf3) tu7Var3).t();
                    tu7 tu7Var4 = styledPlayerControlView3.h0;
                    qb2VarT2.getClass();
                    ob2 ob2Var2 = new ob2(qb2VarT2);
                    ob2Var2.a(3);
                    ob2Var2.u = -3;
                    ((sf3) tu7Var4).P(new qb2(ob2Var2));
                    styledPlayerControlView3.k.dismiss();
                    return;
                }
                return;
            case 4:
                nx7 nx7Var = (nx7) obj;
                nx7Var.i();
                if (view.getId() == R.id.exo_overflow_show) {
                    nx7Var.q.start();
                    return;
                } else {
                    if (view.getId() == R.id.exo_overflow_hide) {
                        nx7Var.r.start();
                        return;
                    }
                    return;
                }
            case 5:
                SubscribeLimitTimeDiscountFloatView subscribeLimitTimeDiscountFloatView = (SubscribeLimitTimeDiscountFloatView) obj;
                int i4 = SubscribeLimitTimeDiscountFloatView.F;
                try {
                    subscribeLimitTimeDiscountFloatView.m();
                    g gVar = g.a;
                    VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = subscribeLimitTimeDiscountFloatView.B;
                    String cfgId = vipLimitTimeDiscountInfo != null ? vipLimitTimeDiscountInfo.getCfgId() : null;
                    if (cfgId != null && cfgId.length() > 0) {
                        int iG = g.G(cfgId);
                        g58 g58Var = g.b;
                        if (g58Var == null) {
                            Intrinsics.h("preferences");
                            throw null;
                        }
                        g58Var.h(iG + 1, dv9.k(cfgId, SubSlotAdStatusManager.SPLIT_S, xxa.a.A(), "#vip_limit_discount_float_close_count"));
                    }
                    SubscribeLimitTimeDiscountFloatView.n(subscribeLimitTimeDiscountFloatView, "close");
                    Function0 function0 = subscribeLimitTimeDiscountFloatView.E;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 6:
                yea yeaVar = (yea) obj;
                if (st1.a.contains(yea.class)) {
                    return;
                }
                try {
                    yeaVar.a();
                    return;
                } catch (Throwable th) {
                    st1.a(yea.class, th);
                    return;
                }
            case 7:
                ((VerifyCodeView) obj).a.requestFocus();
                return;
            case 8:
                VideoPlayerActivity videoPlayerActivity = (VideoPlayerActivity) obj;
                MediaView mediaView = VideoPlayerActivity.e;
                MediaView mediaView2 = videoPlayerActivity.d;
                if (mediaView2 != null) {
                    VideoView videoView = videoPlayerActivity.c;
                    mediaView2.n((videoView == null || !videoView.isPlaying()) ? 0 : videoView.getCurrentPosition(), false);
                }
                VideoPlayerActivity.e = null;
                videoPlayerActivity.runOnUiThread(new rz9(videoPlayerActivity, 20));
                videoPlayerActivity.finish();
                return;
            case 9:
                int i5 = VipMainActivityV2.W;
                ((VipMainActivityV2) obj).finish();
                return;
            case 10:
                ((lhb) obj).dismiss();
                c.i0(lt8.a, "confirm", "vip_extra_coins", "main_scene", "discover", null, 48);
                return;
            case 11:
                ((os2) obj).invoke();
                return;
            case 12:
                int i6 = b.c;
                ((b) obj).b.invoke();
                return;
            case 13:
                ((f1) obj).a(view);
                return;
            case 14:
                k.a((o1) obj, view);
                return;
            case 15:
                m.a((m) obj, view);
                return;
            case 16:
                ((p1) obj).a(view);
                return;
            default:
                ((y1) obj).a(view);
                return;
        }
    }
}
