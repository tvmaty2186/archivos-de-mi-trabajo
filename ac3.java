package defpackage;

import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ac3 {
    public boolean a;
    public String b;
    public Double c;
    public Struct.Builder d;

    public final void a(Map map) {
        Struct.Builder builderNewBuilder = this.d;
        if (builderNewBuilder == null) {
            builderNewBuilder = Struct.newBuilder();
            this.d = builderNewBuilder;
            builderNewBuilder.getClass();
        }
        for (Map.Entry entry : map.entrySet()) {
            Value valueC0 = jr0.c0(entry.getValue());
            if (valueC0 != null) {
                builderNewBuilder.putFields((String) entry.getKey(), valueC0);
            }
        }
    }
}
