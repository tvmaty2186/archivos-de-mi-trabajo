package defpackage;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.download.ActiveSource;
import com.newleaf.app.android.victor.download.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bz2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    public /* synthetic */ bz2(c cVar, int i2) {
        this.a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        int i3 = 0;
        c cVar = this.b;
        switch (i2) {
            case 0:
                i93 i93Var = cVar.a;
                Collection collectionValues = ((ConcurrentHashMap) ((j8c) i93Var.b).a).values();
                collectionValues.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionValues) {
                    e6 e6Var = (e6) obj;
                    if (e6Var.e == ActiveSource.QUEUED && e6Var.f) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    arrayList2.add(Integer.valueOf(((e6) obj2).c));
                }
                zy5.a.f("CMSRN-DownloadEngine", "pause queue runningTaskIds=" + arrayList2 + " activeCount=" + ((ConcurrentHashMap) ((j8c) i93Var.b).a).size());
                ph6 ph6Var = (ph6) i93Var.c;
                ph6Var.getClass();
                ConcurrentHashMap.KeySetView keySetView = (ConcurrentHashMap.KeySetView) ph6Var.b;
                keySetView.getClass();
                hd1.s(arrayList2, keySetView);
                try {
                    ((kz2) i93Var.d).m();
                    return Unit.a;
                } catch (Throwable th) {
                    ((ph6) i93Var.c).e(arrayList2);
                    zy5.a.f("CMSRN-DownloadEngine", "pause queue exception=" + th);
                    i93.P(i93Var, null, CampaignEx.JSON_NATIVE_VIDEO_PAUSE, "pause_queue", th, "engine_pause_exception", null, 192);
                    throw th;
                }
            default:
                i93 i93Var2 = cVar.a;
                zy5.a.f("CMSRN-DownloadEngine", "resume queue activeCount=" + ((ConcurrentHashMap) ((j8c) i93Var2.b).a).size());
                try {
                    kz2 kz2Var = (kz2) i93Var2.d;
                    synchronized (kz2Var) {
                        if (kz2Var.b) {
                            kz2Var.b = false;
                            if (!kz2Var.d.isEmpty() && !kz2Var.a) {
                                kz2Var.a = true;
                                kz2.f.execute(kz2Var);
                            }
                        } else {
                            kz2Var.d.size();
                        }
                    }
                    return Unit.a;
                } catch (Throwable th2) {
                    zy5.a.f("CMSRN-DownloadEngine", "resume queue exception=" + th2);
                    i93.P(i93Var2, null, CampaignEx.JSON_NATIVE_VIDEO_RESUME, "resume_queue", th2, "engine_resume_exception", null, 192);
                    throw th2;
                }
        }
    }
}
