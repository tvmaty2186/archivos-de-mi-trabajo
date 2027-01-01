package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class h16 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ LotteryFloatingView b;
    public final /* synthetic */ String c;

    public /* synthetic */ h16(LotteryFloatingView lotteryFloatingView, String str, int i2) {
        this.a = i2;
        this.b = lotteryFloatingView;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        final LotteryFloatingView lotteryFloatingView = this.b;
        final int i3 = 1;
        switch (i2) {
            case 0:
                boolean z = lotteryFloatingView.M;
                b16 b16Var = lotteryFloatingView.C;
                if (!z) {
                    Context context = lotteryFloatingView.getContext();
                    FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
                    final int i4 = 0;
                    if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                        lotteryFloatingView.n(false);
                    } else {
                        w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        WebPageParams webPageParams = new WebPageParams(null, this.c, (String) b16Var.invoke(), lotteryFloatingView.getContext() instanceof EpisodePlayerActivity ? "chap_play_scene" : "main_scene", (String) b16Var.invoke(), false, 0, "LotteryFloatingView", null, null, null, null, null, null, null, null, null, false, null, false, 524065, null);
                        lotteryFloatingView.H = webPageParams;
                        WebFragment2 webFragment2 = new WebFragment2();
                        Bundle bundle = new Bundle();
                        bundle.putParcelable(CommonWebViewConfigKt.WEBPAGE_CONFIG, webPageParams);
                        webFragment2.setArguments(bundle);
                        webFragment2.r = new Function0() { // from class: g16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws JSONException {
                                int i5 = i4;
                                LotteryFloatingView lotteryFloatingView2 = lotteryFloatingView;
                                switch (i5) {
                                    case 0:
                                        if (!lotteryFloatingView2.M && !lotteryFloatingView2.closeRequestSent) {
                                            lotteryFloatingView2.S = true;
                                            lotteryFloatingView2.K.removeCallbacksAndMessages(null);
                                            lotteryFloatingView2.F.invoke();
                                        }
                                        break;
                                    case 1:
                                        int i6 = LotteryFloatingView.T;
                                        lotteryFloatingView2.n(true);
                                        break;
                                    default:
                                        int i7 = LotteryFloatingView.T;
                                        rv.C("LotteryFloating", "stage=web_load_failed");
                                        lotteryFloatingView2.n(false);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        webFragment2.s = new d16(lotteryFloatingView, i3);
                        webFragment2.t = new Function0() { // from class: g16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws JSONException {
                                int i5 = i3;
                                LotteryFloatingView lotteryFloatingView2 = lotteryFloatingView;
                                switch (i5) {
                                    case 0:
                                        if (!lotteryFloatingView2.M && !lotteryFloatingView2.closeRequestSent) {
                                            lotteryFloatingView2.S = true;
                                            lotteryFloatingView2.K.removeCallbacksAndMessages(null);
                                            lotteryFloatingView2.F.invoke();
                                        }
                                        break;
                                    case 1:
                                        int i6 = LotteryFloatingView.T;
                                        lotteryFloatingView2.n(true);
                                        break;
                                    default:
                                        int i7 = LotteryFloatingView.T;
                                        rv.C("LotteryFloating", "stage=web_load_failed");
                                        lotteryFloatingView2.n(false);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        final int i5 = 2;
                        webFragment2.y = new Function0() { // from class: g16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws JSONException {
                                int i6 = i5;
                                LotteryFloatingView lotteryFloatingView2 = lotteryFloatingView;
                                switch (i6) {
                                    case 0:
                                        if (!lotteryFloatingView2.M && !lotteryFloatingView2.closeRequestSent) {
                                            lotteryFloatingView2.S = true;
                                            lotteryFloatingView2.K.removeCallbacksAndMessages(null);
                                            lotteryFloatingView2.F.invoke();
                                        }
                                        break;
                                    case 1:
                                        int i7 = LotteryFloatingView.T;
                                        lotteryFloatingView2.n(true);
                                        break;
                                    default:
                                        int i8 = LotteryFloatingView.T;
                                        rv.C("LotteryFloating", "stage=web_load_failed");
                                        lotteryFloatingView2.n(false);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        lotteryFloatingView.G = webFragment2;
                        supportFragmentManager.U(lotteryFloatingView.J, false);
                        try {
                            a aVar = new a(supportFragmentManager);
                            aVar.d(R.id.lottery_web_container, webFragment2, null);
                            aVar.h();
                        } catch (Exception e) {
                            rv.C("LotteryFloating", "stage=fragment_attach_failed,errorType=".concat(e.getClass().getSimpleName()));
                            lotteryFloatingView.n(false);
                            return;
                        }
                    }
                    break;
                }
                break;
            default:
                if (!lotteryFloatingView.M) {
                    rv.C("LotteryFloating", "stage=close_timeout,reason=".concat(this.c));
                    lotteryFloatingView.n(true);
                }
                break;
        }
    }
}
