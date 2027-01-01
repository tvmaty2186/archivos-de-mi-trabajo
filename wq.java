package defpackage;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class wq implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yq b;

    public /* synthetic */ wq(yq yqVar, int i2) {
        this.a = i2;
        this.b = yqVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        JSONArray jSONArray;
        int i2 = this.a;
        yq yqVar = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(yqVar.n);
            default:
                synchronized (yqVar.s) {
                    jSONArray = new JSONArray((Collection) CollectionsKt.q0(yqVar.s));
                }
                return jSONArray;
        }
    }
}
