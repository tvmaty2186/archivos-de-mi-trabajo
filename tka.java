package defpackage;

import android.text.TextPaint;
import android.view.Choreographer;
import android.view.animation.LinearInterpolator;
import com.cms.ad.sdk.util.UniqueIdGenerator;
import com.facebook.react.bridge.UiThreadUtil;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.VideoChapterAdDaoRepository;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.VerticalRollingView;
import io.ktor.client.plugins.cache.storage.UnlimitedCacheStorage;
import io.ktor.util.collections.ConcurrentSetKt$ConcurrentSet$1;
import io.ktor.util.date.DateJvmKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tka implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ tka(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return UiThreadUtil.mainHandler_delegate$lambda$0();
            case 2:
                return UniqueIdGenerator.defaultSnowflake_delegate$lambda$0();
            case 3:
                int i2 = UnlimitedCacheStorage.d;
                return new ConcurrentSetKt$ConcurrentSet$1();
            case 4:
                int i3 = UnlimitedCacheStorage.d;
                return new ConcurrentSetKt$ConcurrentSet$1();
            case 5:
                return new ConcurrentSetKt$ConcurrentSet$1();
            case 6:
                return new ConcurrentSetKt$ConcurrentSet$1();
            case 7:
                TimeZone timeZone = DateJvmKt.a;
                return Long.valueOf(System.currentTimeMillis());
            case 8:
                return Choreographer.getInstance();
            case 9:
                int i4 = VerticalRollingView.p;
                return new TextPaint(1);
            case 10:
                return new int[]{80, 80};
            case 11:
                return new int[]{160, 160};
            case 12:
                return new int[]{255, 255};
            case 13:
                return new int[]{160, 0, 160, 0, 160, 0};
            case 14:
                g gVar = g.a;
                return g.F();
            case 15:
                return new LinkedHashMap();
            case 16:
                return new LinkedHashSet();
            case 17:
                return new LinkedHashMap();
            case 18:
                return new ArrayList();
            case 19:
                return VideoChapterAdDaoRepository.instance_delegate$lambda$0();
            case 20:
                return new ArrayList();
            case 21:
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                return Unit.a;
            case 22:
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                return Unit.a;
            case 23:
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(0);
                return Unit.a;
            case 24:
                return new LinearInterpolator();
            case 25:
                return Unit.a;
            case 26:
                return Unit.a;
            case 27:
                return (gi1) ji1.n(gi1.class);
            case 28:
                return new HashMap();
            default:
                return new HashMap();
        }
    }
}
