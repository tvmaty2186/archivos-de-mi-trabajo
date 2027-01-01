package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.marketing.a;
import com.newleaf.app.android.victor.util.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fr5 implements jc7 {
    public final /* synthetic */ int a;

    @Override // defpackage.jc7
    public final void onChanged(Object obj) {
        WatchVideoTask watchVideoTask;
        WatchTaskConfig watchVideo;
        switch (this.a) {
            case 0:
                break;
            case 1:
                e16 e16Var = e16.a;
                e16.g();
                break;
            case 2:
                e16 e16Var2 = e16.a;
                e16.d(false);
                e16.c = xxa.a.A();
                e16.d.clear();
                e16.e = false;
                break;
            case 3:
                e16 e16Var3 = e16.a;
                e16.g();
                break;
            case 4:
                e16 e16Var4 = e16.a;
                e16.g();
                break;
            case 5:
                e16 e16Var5 = e16.a;
                e16.g();
                break;
            case 6:
                boolean z = MainActivity.P;
                AdFromChannel adFromChannel = c.a;
                c.p();
                break;
            case 7:
                boolean z2 = MainActivity.P;
                a aVar = a.a;
                if (xxa.a.B() != null && a.c()) {
                    a.m = true;
                    aVar.f("subscribe", true);
                    break;
                }
                break;
            case 8:
                LinkedHashSet linkedHashSet = MainFragment.L;
                Lazy lazy = g.u;
                n39.o().d().f = null;
                n39.o().g().f = null;
                break;
            case 9:
                LinkedHashSet linkedHashSet2 = MainFragment.L;
                if (((Boolean) obj).booleanValue()) {
                    b.m();
                }
                break;
            case 10:
                LinkedHashSet linkedHashSet3 = MainFragment.L;
                break;
            case 11:
                LinkedHashSet linkedHashSet4 = MainFragment.L;
                Iterator it = nk2.a.entrySet().iterator();
                while (it.hasNext()) {
                    ((com.newleaf.app.android.victor.common.b) ((Map.Entry) it.next()).getValue()).g();
                }
                gf8.f2860i.b(1, null);
                break;
            case 12:
                break;
            case 13:
                File[] fileArrListFiles = new File(com.newleaf.app.android.victor.manager.g.c).listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isFile()) {
                            file.delete();
                        }
                    }
                }
                break;
            case 14:
                gf8.f2860i.b(1, null);
                com.newleaf.app.android.victor.fcm.b.a = null;
                com.newleaf.app.android.victor.fcm.b.b = null;
                break;
            case 15:
                ((Integer) obj).getClass();
                ArrayList arrayList = tm9.b;
                try {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        SkuDetail skuDetail = (SkuDetail) it2.next();
                        if (skuDetail.getCount_down() > 0) {
                            skuDetail.setCount_down(skuDetail.getCount_down() - 1);
                        } else {
                            LiveEventBus.get(EventBusConfigKt.EVENT_SKU_COUNT_DOWN_INVALID).postDelay(-1, 2000L);
                            it2.remove();
                        }
                    }
                    if (arrayList.isEmpty()) {
                        tm9.b();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            default:
                ((Integer) obj).getClass();
                Lazy lazy2 = q.a;
                List list = q.d;
                if (list == null || (watchVideoTask = (WatchVideoTask) CollectionsKt.R(0, list)) == null || (watchVideo = watchVideoTask.getWatchVideo()) == null) {
                    q.b();
                } else {
                    watchVideo.setCountDown(watchVideo.getCountDown() - 1);
                    if (watchVideo.getCountDown() <= 0) {
                        zy5 zy5Var = zy5.a;
                        q.b();
                        q.l();
                    }
                }
                break;
        }
    }

    public /* synthetic */ fr5(int i2) {
        this.a = i2;
    }

    private final void a(Object obj) {
    }

    private final void b(Object obj) {
    }
}
