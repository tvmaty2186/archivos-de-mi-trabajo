package defpackage;

import io.bidmachine.AdsFormat;
import io.bidmachine.protobuf.Waterfall;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class xlb implements kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ylb b;

    public /* synthetic */ xlb(ylb ylbVar, int i2) {
        this.a = i2;
        this.b = ylbVar;
    }

    @Override // defpackage.kq5
    public final Object get() {
        int i2 = this.a;
        ylb ylbVar = this.b;
        switch (i2) {
            case 0:
                AdsFormat adsFormat = ylbVar.d;
                String str = ylbVar.j;
                int size = ylbVar.k.size();
                StringBuilder sb = new StringBuilder("(");
                sb.append(adsFormat);
                sb.append(") Polling started (waterfallId - ");
                sb.append(str);
                sb.append(", ad unit count - ");
                return js1.k(sb, ")", size);
            case 1:
                AdsFormat adsFormat2 = ylbVar.d;
                String str2 = ylbVar.j;
                ConcurrentLinkedQueue<Waterfall.Result.AdUnit> concurrentLinkedQueue = ylbVar.l;
                int size2 = concurrentLinkedQueue.size();
                StringBuilder sb2 = new StringBuilder("(");
                sb2.append(adsFormat2);
                sb2.append(") Polling completed (waterfallId - ");
                sb2.append(str2);
                sb2.append(", ad unit count - ");
                StringBuilder sb3 = new StringBuilder(js1.k(sb2, ")", size2));
                for (Waterfall.Result.AdUnit adUnit : concurrentLinkedQueue) {
                    sb3.append("\n> ".concat("adUnitId - " + adUnit.getAdUnitId() + ", price - " + adUnit.getPrice() + ", status - " + adUnit.getStatus()));
                }
                return sb3.toString();
            case 2:
                return "(" + ylbVar.d + ") Stop polling. Waterfall already filled with expensive ads";
            default:
                return "(" + ylbVar.d + ") Can't create InternalAd";
        }
    }
}
