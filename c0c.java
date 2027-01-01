package defpackage;

import com.applovin.impl.m5;
import com.applovin.impl.sdk.ad.b;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0c implements d54 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ c0c(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // defpackage.d54
    public final Object apply(Object obj) {
        int i2 = this.a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                return bVar.i((m5) obj);
            case 1:
                return bVar.k((m5) obj);
            case 2:
                return bVar.d((m5) obj);
            case 3:
                return bVar.m((m5) obj);
            case 4:
                return bVar.g((m5) obj);
            case 5:
                return bVar.e((m5) obj);
            case 6:
                return bVar.f((m5) obj);
            case 7:
                return bVar.j((m5) obj);
            case 8:
                return bVar.a((JSONArray) obj);
            case 9:
                return bVar.b((m5) obj);
            case 10:
                return bVar.c((m5) obj);
            default:
                return bVar.a((m5) obj);
        }
    }
}
