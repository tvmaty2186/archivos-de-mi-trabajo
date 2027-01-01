package defpackage;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2;
import com.newleaf.app.android.victor.splash.a;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.view.ShimmerOverlayTextView;
import com.newleaf.app.android.victor.view.TagMarqueeRowsView;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ue9 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ue9(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        bt1 bt1Var;
        Object objH;
        switch (this.a) {
            case 0:
                return ServiceProvider.initialize$lambda$246$lambda$161();
            case 1:
                return ServiceProvider.initialize$lambda$246$lambda$170();
            case 2:
                return ServiceProvider.initialize$lambda$246$lambda$182();
            case 3:
                return ServiceProvider.initialize$lambda$246$lambda$183();
            case 4:
                return ServiceProvider.initialize$lambda$246$lambda$188();
            case 5:
                return AppConfig.INSTANCE.getApplication().getSharedPreferences("cmsrn_jserror", 0);
            case 6:
                int i2 = SettingActivityV2.J;
                lt8.a.o0("show");
                return Unit.a;
            case 7:
                int i3 = SettingActivityV2.J;
                lt8.a.o0("cancel");
                return Unit.a;
            case 8:
                int i4 = ShimmerOverlayTextView.u;
                return new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP);
            case 9:
                return new Handler(Looper.getMainLooper());
            case 10:
                tm9.b.clear();
                fr5 fr5Var = tm9.a;
                if (fr5Var != null) {
                    ab6 ab6Var = ct1.a;
                    if (ab6Var.B().containsKey(1000)) {
                        bt1Var = (bt1) js1.g(1000, ab6Var.B());
                    } else {
                        bt1Var = new bt1(1000);
                        ab6Var.B().put(1000, bt1Var);
                    }
                    bt1Var.d(fr5Var);
                }
                tm9.a = null;
                return Unit.a;
            case 11:
                return new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
            case 12:
                return Float.valueOf(z69.b(4.0f));
            case 13:
                return Float.valueOf(z69.b(0.5f));
            case 14:
                return new a();
            case 15:
                return new Regex("^startup metric ([^=\\s]+)=(\\d+)ms async=(true|false) ok=(true|false) cancelled=(true|false)$");
            case 16:
                return new Regex("^MainActivity initializer ([^\\s]+) wall=(\\d+)ms$");
            case 17:
                return new Regex("^MainActivity startup total\\(wall\\)=(\\d+)ms$");
            case 18:
                return Unit.a;
            case 19:
                rea.g(R.string.v_subscribe_restore_none);
                return Unit.a;
            case 20:
                return new StringBuilder();
            case 21:
                ArrayList arrayListK = cd1.k(new tx1(Color.parseColor("#1B100D"), 1.0f));
                CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
                return new wx1(cd1.k(new ux1(arrayListK, customBackgroundLinearDrawable2$Angle)), z69.b(16.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_TOP, new ux1(cd1.k(new tx1(Color.parseColor("#FFF7EE"), 0.0f), new tx1(Color.parseColor("#C79D6B"), 0.05f), new tx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable2$Angle), z69.b(0.5f), 32);
            case 22:
                ArrayList arrayListK2 = cd1.k(new tx1(Color.parseColor("#1B100D"), 1.0f));
                CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle2 = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
                return new wx1(cd1.k(new ux1(arrayListK2, customBackgroundLinearDrawable2$Angle2)), z69.b(16.0f), ji1.x() ? CustomBackgroundLinearDrawable2$RoundType.ROUND_RIGHT : CustomBackgroundLinearDrawable2$RoundType.ROUND_LEFT, new ux1(cd1.k(new tx1(Color.parseColor("#FFF7EE"), 0.0f), new tx1(Color.parseColor("#C79D6B"), 0.05f), new tx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable2$Angle2), z69.b(0.5f), 32);
            case 23:
                return Unit.a;
            case 24:
                return new rl9(0, 0, z69.a(24.0f), true);
            case 25:
                return Unit.a;
            case 26:
                return Unit.a;
            case 27:
                File file = new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "SubtitleFonts");
                file.mkdirs();
                return file;
            case 28:
                HandlerThread handlerThread = new HandlerThread("asyncExecuteWorker");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            default:
                int i5 = TagMarqueeRowsView.I;
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(Boolean.valueOf(r32.z().equals(Boolean.TRUE)));
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Boolean bool = Boolean.TRUE;
                if (Result.m812isFailureimpl(objH)) {
                    objH = bool;
                }
                Boolean bool2 = (Boolean) objH;
                bool2.booleanValue();
                return bool2;
        }
    }
}
