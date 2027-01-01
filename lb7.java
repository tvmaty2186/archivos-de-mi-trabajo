package defpackage;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lb7 extends hn {
    public final wv6 e;
    public final JavaOnlyMap f;

    public lb7(ReadableMap readableMap, wv6 wv6Var) {
        readableMap.getClass();
        this.e = wv6Var;
        this.f = JavaOnlyMap.INSTANCE.deepClone(readableMap);
    }

    @Override // defpackage.hn
    public final String c() {
        return "ObjectAnimatedNode[" + this.d + "]: mConfig: " + this.f;
    }

    public final void e(String str, JavaOnlyMap javaOnlyMap) {
        str.getClass();
        javaOnlyMap.getClass();
        JavaOnlyMap javaOnlyMap2 = this.f;
        ReadableType type = javaOnlyMap2.getType("value");
        if (type == ReadableType.Map) {
            javaOnlyMap.putMap(str, g(javaOnlyMap2.getMap("value")));
        } else if (type == ReadableType.Array) {
            javaOnlyMap.putArray(str, f(javaOnlyMap2.getArray("value")));
        } else {
            zg0.p("Invalid value type for ObjectAnimatedNode");
        }
    }

    public final JavaOnlyArray f(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            switch (kb7.$EnumSwitchMapping$0[readableArray.getType(i2).ordinal()]) {
                case 1:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray.getBoolean(i2));
                    break;
                case 3:
                    javaOnlyArray.pushDouble(readableArray.getDouble(i2));
                    break;
                case 4:
                    javaOnlyArray.pushString(readableArray.getString(i2));
                    break;
                case 5:
                    ReadableMap map = readableArray.getMap(i2);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        hn hnVarI = this.e.i(map.getInt("nodeTag"));
                        if (hnVarI == null) {
                            zg0.p("Mapped value node does not exist");
                            return null;
                        }
                        if (hnVarI instanceof eza) {
                            eza ezaVar = (eza) hnVarI;
                            Object objE = ezaVar.e();
                            if (objE instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) objE).intValue());
                            } else if (objE instanceof String) {
                                javaOnlyArray.pushString((String) objE);
                            } else {
                                javaOnlyArray.pushDouble(ezaVar.f());
                            }
                        } else if (hnVarI instanceof ld1) {
                            javaOnlyArray.pushInt(((ld1) hnVarI).e());
                        }
                    } else {
                        javaOnlyArray.pushMap(g(readableArray.getMap(i2)));
                    }
                    break;
                case 6:
                    javaOnlyArray.pushArray(f(readableArray.getArray(i2)));
                    break;
                default:
                    l2c.g();
                    return null;
            }
        }
        return javaOnlyArray;
    }

    public final JavaOnlyMap g(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (kb7.$EnumSwitchMapping$0[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(strNextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    ReadableMap map = readableMap.getMap(strNextKey);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        hn hnVarI = this.e.i(map.getInt("nodeTag"));
                        if (hnVarI == null) {
                            zg0.p("Mapped value node does not exist");
                            return null;
                        }
                        if (hnVarI instanceof eza) {
                            eza ezaVar = (eza) hnVarI;
                            Object objE = ezaVar.e();
                            if (objE instanceof Integer) {
                                javaOnlyMap.putInt(strNextKey, ((Number) objE).intValue());
                            } else if (!(objE instanceof String)) {
                                javaOnlyMap.putDouble(strNextKey, ezaVar.f());
                            } else {
                                javaOnlyMap.putString(strNextKey, (String) objE);
                            }
                        } else if (hnVarI instanceof ld1) {
                            javaOnlyMap.putInt(strNextKey, ((ld1) hnVarI).e());
                        }
                    } else {
                        javaOnlyMap.putMap(strNextKey, g(map));
                    }
                    break;
                case 6:
                    javaOnlyMap.putArray(strNextKey, f(readableMap.getArray(strNextKey)));
                    break;
                default:
                    l2c.g();
                    return null;
            }
        }
        return javaOnlyMap;
    }
}
