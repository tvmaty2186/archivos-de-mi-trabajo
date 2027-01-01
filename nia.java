package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nia extends hn {
    public final wv6 e;
    public final List f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, lia, mia] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object, kia, mia] */
    public nia(ReadableMap readableMap, wv6 wv6Var) {
        List list;
        ?? liaVar;
        readableMap.getClass();
        this.e = wv6Var;
        ReadableArray array = readableMap.getArray("transforms");
        if (array == null) {
            list = EmptyList.INSTANCE;
        } else {
            int size = array.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                ReadableMap map = array.getMap(i2);
                if (map == null) {
                    j2b.h("Required value was null.");
                    throw null;
                }
                String string = map.getString("property");
                if (Intrinsics.b(map.getString("type"), "animated")) {
                    liaVar = new kia();
                    liaVar.a = string;
                    liaVar.b = map.getInt("nodeTag");
                } else {
                    liaVar = new lia();
                    liaVar.a = string;
                    liaVar.b = map.getDouble("value");
                }
                arrayList.add(liaVar);
            }
            list = arrayList;
        }
        this.f = list;
    }

    @Override // defpackage.hn
    public final String c() {
        return "TransformAnimatedNode[" + this.d + "]: transformConfigs: " + this.f;
    }
}
