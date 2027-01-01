package defpackage;

import android.graphics.Rect;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.config.MyWebChromeClient;
import com.newleaf.app.android.victor.database.BookWatchRecordRepository;
import com.newleaf.app.android.victor.database.CacheBookRepository;
import com.newleaf.app.android.victor.hall.category.CategoryFilterActivity;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import com.newleaf.app.android.victor.view.BezierOvalView;
import com.newleaf.app.android.victor.webReward.BaseRewardWebView;
import io.ktor.client.plugins.cache.storage.CacheStorage;
import io.ktor.client.plugins.cache.storage.UnlimitedStorage;
import io.ktor.http.content.BlockingBridgeKt;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.CharDirectionality;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xc0 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ xc0(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return r32.a(0, 7, null);
            case 1:
                return r32.a(0, 7, null);
            case 2:
                return new mr6();
            case 3:
                return new mr6();
            case 4:
                int i2 = BaseRewardWebView.e;
                return new MyWebChromeClient();
            case 5:
                int i3 = BezierOvalView.f;
                return new ux7();
            case 6:
                int i4 = BezierOvalView.f;
                return new Rect();
            case 7:
                File cacheDir = AppConfig.INSTANCE.getApplication().getCacheDir();
                File file = cacheDir == null ? null : new File(cacheDir, "bgm_file");
                if (file == null) {
                    return null;
                }
                if (file.isDirectory() || file.mkdirs()) {
                    return new dw2(file, 104857600L);
                }
                return null;
            case 8:
                Lazy lazy = BlockingBridgeKt.a;
                try {
                    return Class.forName("io.ktor.utils.io.jvm.javaio.PollersKt").getMethod("isParkingAllowed", null);
                } catch (Throwable unused) {
                    return null;
                }
            case 9:
                return Unit.a;
            case 10:
                return new rl9(0, 0, z69.a(24.0f), true);
            case 11:
                return BookWatchRecordRepository.instance_delegate$lambda$0();
            case 12:
                return new Gson();
            case 13:
                return rv.a();
            case 14:
                return Pattern.compile("[-/ ]");
            case 15:
                int i5 = CMSReactActivity.L;
                return r32.s();
            case 16:
                return new zi5(new ve9(6));
            case 17:
                return CacheBookRepository.instance_delegate$lambda$0();
            case 18:
                CacheStorage.Companion companion = CacheStorage.Companion.a;
                return new UnlimitedStorage();
            case 19:
                return Unit.a;
            case 20:
                int i6 = CategoryFilterActivity.J;
                return Boolean.valueOf(xxa.a.R());
            case 21:
                return Integer.valueOf(z69.c ? 4 : 3);
            case 22:
                return Integer.valueOf(z69.a(5.0f));
            case 23:
                return Boolean.valueOf(xxa.a.R());
            case 24:
                int i7 = CategoryFilterView.f1997h;
                return new ObservableArrayList();
            case 25:
                int i8 = CategoryFilterView.f1997h;
                return new ArrayList();
            case 26:
                int i9 = CategoryFilterViewV2.f1998h;
                return new ObservableArrayList();
            case 27:
                int i10 = CategoryFilterViewV2.f1998h;
                return new ArrayList();
            case 28:
                return cd1.e(ji1.o(R.string.categories_page_default_sort), ji1.o(R.string.sort_most_popular), ji1.o(R.string.sort_latest));
            default:
                return CharDirectionality.directionalityMap_delegate$lambda$0();
        }
    }
}
