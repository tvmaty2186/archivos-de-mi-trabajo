package defpackage;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.Map;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qz9 extends hn {
    public final wv6 e;
    public final Map f;

    public qz9(ReadableMap readableMap, wv6 wv6Var) {
        readableMap.getClass();
        this.e = wv6Var;
        ReadableMap map = readableMap.getMap("style");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        MapBuilder mapBuilder = new MapBuilder();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            mapBuilder.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
        this.f = mapBuilder.build();
    }

    @Override // defpackage.hn
    public final String c() {
        return "StyleAnimatedNode[" + this.d + "] mPropMapping: " + this.f;
    }
}
