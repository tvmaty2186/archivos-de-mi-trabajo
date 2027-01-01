package defpackage;

import com.explorestack.protobuf.Message;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zg implements Runnable {
    public final /* synthetic */ br7 a;
    public final /* synthetic */ ContextProvider b;
    public final /* synthetic */ pra c;
    public final /* synthetic */ Collection d;
    public final /* synthetic */ List e;
    public final /* synthetic */ AdPlacementConfig f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f4732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f4733i;
    public final /* synthetic */ AdsType j;

    public zg(AdsType adsType, br7 br7Var, ContextProvider contextProvider, pra praVar, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i2, List list2, CountDownLatch countDownLatch) {
        this.j = adsType;
        this.a = br7Var;
        this.b = contextProvider;
        this.c = praVar;
        this.d = collection;
        this.e = list;
        this.f = adPlacementConfig;
        this.g = i2;
        this.f4732h = list2;
        this.f4733i = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Message.Builder builderD = this.a.d(this.b, this.c, this.j, this.d, this.e, this.f, this.g);
            synchronized (this.f4732h) {
                this.f4732h.add(builderD);
            }
            this.f4733i.countDown();
        } catch (Exception e) {
            az5.i(e);
            this.f4733i.countDown();
        }
    }
}
