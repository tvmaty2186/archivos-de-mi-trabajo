package defpackage;

import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.MyWebChromeClient;
import com.newleaf.app.android.victor.notice.c;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ehb implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ehb(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                rea.g(R.string.v_subscribe_restore_none);
                return Unit.a;
            case 1:
                ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#1B100D"), 1.0f));
                CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
                return new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), z69.b(16.0f), new rx1(cd1.k(new qx1(Color.parseColor("#FFF7EE"), 0.0f), new qx1(Color.parseColor("#C79D6B"), 0.05f), new qx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable$Angle), z69.b(0.5f), 0.0f, null, 0.0f, 0.0f, 496);
            case 2:
                return new fu9();
            case 3:
                return new eh();
            case 4:
                return new ll4(16);
            case 5:
                return new s62(4);
            case 6:
                return Unit.a;
            case 7:
                return new x85();
            case 8:
                return new c(11);
            case 9:
                return new x85();
            case 10:
                return Unit.a;
            case 11:
                return new x85();
            case 12:
                return Unit.a;
            case 13:
                return (gi1) fy8.j.e().create(gi1.class);
            case 14:
                int i2 = WebActivity.R;
                return new MyWebChromeClient();
            case 15:
                Regex regex = WebFragment2.M;
                return new Handler(Looper.getMainLooper());
            case 16:
                Regex regex2 = WebFragment2.M;
                return Unit.a;
            case 17:
                Regex regex3 = WebFragment2.M;
                return null;
            case 18:
                Regex regex4 = WebFragment2.M;
                return Unit.a;
            case 19:
                LiveEventBus.get(EventBusConfigKt.EVENT_AIS_ACTIVATE_SUCCESS).post(Boolean.TRUE);
                return Unit.a;
            case 20:
                return WebViewAdPlayer.sendActivityDestroyed$lambda$19();
            default:
                return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public /* synthetic */ ehb(du4 du4Var, int i2) {
        this.a = i2;
    }
}
