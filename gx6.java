package defpackage;

import com.mbridge.msdk.MBridgeConstans;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gx6 implements ep6 {
    public static final List a = Arrays.asList("readFile", "writeFile", "readDefaults", "writeDefaults");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x004f A[RETURN] */
    @Override // defpackage.ep6
    public final boolean a(String str, Map map) {
        switch (str) {
            case "writeFile":
            case "writeDefaults":
                if (map.containsKey(MBridgeConstans.DYNAMIC_VIEW_WX_PATH) && map.containsKey("data")) {
                    return true;
                }
                return false;
            case "readFile":
            case "readDefaults":
                return map.containsKey(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            default:
                return true;
        }
    }

    @Override // defpackage.ep6
    public final String e(String str) {
        return str.substring(16);
    }

    @Override // defpackage.ep6
    public final boolean m(String str) {
        return a.contains(str);
    }
}
