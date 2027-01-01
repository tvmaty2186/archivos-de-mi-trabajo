package defpackage;

import android.app.Application;
import android.graphics.Color;
import android.graphics.Path;
import android.os.Handler;
import android.os.Looper;
import com.crazymaple.common.base.AppConfig;
import com.facebook.appevents.j;
import com.facebook.internal.h;
import com.newleaf.app.android.victor.database.ForyouCacheRepository;
import com.newleaf.app.android.victor.download.c;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.tag.FilterTagBookActivity;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleAnimatorView;
import com.newleaf.app.android.victor.rewards.widget.EarnRewardBubbleShimmerView;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.http.FileContentTypeKt;
import io.ktor.http.MimesKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.CaseInsensitiveMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nt2 implements Function0 {
    public final /* synthetic */ int a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return hya.O(new Pair(0, 8));
            case 1:
                return hya.O(new Pair(0, 12));
            case 2:
                return hya.O(new Pair(0, 8));
            case 3:
                return hya.O(new Pair(0, 6));
            case 4:
                return hya.O(new Pair(0, 12));
            case 5:
                return r32.z();
            case 6:
                return Integer.valueOf(Color.parseColor("#99000000"));
            case 7:
                return Integer.valueOf(Color.parseColor("#FE4167"));
            case 8:
                return new int[]{Color.parseColor("#FFA000"), Color.parseColor("#8AA8D4"), Color.parseColor("#F3A093"), Color.parseColor("#FFFFFF")};
            case 9:
                return b.d();
            case 10:
                AttributeKey attributeKey = DoubleReceivePluginKt.a;
                cz5 cz5VarB = fz5.b("io.ktor.client.plugins.SaveBody");
                cz5VarB.getClass();
                return cz5VarB;
            case 11:
                int i2 = EarnRewardBubbleAnimatorView.E;
                Path path = new Path();
                path.moveTo(1.0f, 1.0f);
                path.lineTo(0.5f, 0.5f);
                return path;
            case 12:
                int i3 = EarnRewardBubbleShimmerView.w;
                return Float.valueOf(z69.b(8.0f));
            case 13:
                int i4 = EarnRewardBubbleShimmerView.w;
                return Float.valueOf(z69.b(4.0f));
            case 14:
                return Unit.a;
            case 15:
                return Unit.a;
            case 16:
                return Unit.a;
            case 17:
                return new ei1(Controller.RECOMMEND);
            case 18:
                return Unit.a;
            case 19:
                return new h();
            case 20:
                Application application = AppConfig.INSTANCE.getApplication();
                application.getClass();
                return new j(application);
            case 21:
                return new com.newleaf.app.android.victor.skin.b();
            case 22:
                Lazy lazy = FileContentTypeKt.a;
                CaseInsensitiveMap caseInsensitiveMap = new CaseInsensitiveMap();
                caseInsensitiveMap.putAll(FileContentTypeKt.a(CollectionsKt.F((List) MimesKt.a.getValue())));
                return caseInsensitiveMap;
            case 23:
                Lazy lazy2 = FileContentTypeKt.a;
                return FileContentTypeKt.a(a.j(CollectionsKt.F((List) MimesKt.a.getValue()), new b73(9)));
            case 24:
                return new c(new i93());
            case 25:
                return -1;
            case 26:
                int i5 = FilterTagBookActivity.H;
                return Boolean.valueOf(xxa.a.V());
            case 27:
                Handler handler = new Handler(Looper.getMainLooper());
                int i6 = zg4.a;
                return new yg4(handler, "FoldableDeviceHelper", false);
            case 28:
                return new ForYouChannelFragment();
            default:
                return ForyouCacheRepository.instance_delegate$lambda$0();
        }
    }

    public /* synthetic */ nt2(int i2) {
        this.a = i2;
    }
}
