package defpackage;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.fabric.FabricUIManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nh2 implements ReactMarker.FabricMarkerListener {
    public static final x06 c = new x06();
    public static final x06 d = new x06();
    public static final x06 e = new x06();
    public static final x06 f = new x06();
    public static final x06 g = new x06();
    public final LinkedHashMap a = new LinkedHashMap();
    public final ArrayList b = new ArrayList();

    @Override // com.facebook.react.bridge.ReactMarker.FabricMarkerListener
    public final void logFabricMarker(ReactMarkerConstants reactMarkerConstants, String str, int i2, long j, int i3) {
        reactMarkerConstants.getClass();
        if (reactMarkerConstants == ReactMarkerConstants.FABRIC_COMMIT_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_COMMIT_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_DIFF_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_DIFF_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_LAYOUT_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_LAYOUT_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START || reactMarkerConstants == ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END || reactMarkerConstants == ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES) {
            Integer numValueOf = Integer.valueOf(i2);
            LinkedHashMap linkedHashMap = this.a;
            lh2 lh2Var = (lh2) linkedHashMap.get(numValueOf);
            if (lh2Var == null) {
                lh2Var = new lh2(i2);
                linkedHashMap.put(Integer.valueOf(i2), lh2Var);
            }
            lh2Var.b.put(reactMarkerConstants, new mh2(j));
            if (reactMarkerConstants != ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END || j <= 0) {
                return;
            }
            ArrayList arrayList = this.b;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ((dj3) ((kh2) obj)).getClass();
                FabricUIManager.lambda$static$0(lh2Var);
            }
            linkedHashMap.remove(Integer.valueOf(i2));
        }
    }

    @Override // com.facebook.react.bridge.ReactMarker.FabricMarkerListener
    public final void logFabricMarker(ReactMarkerConstants reactMarkerConstants, String str, int i2, long j) {
        reactMarkerConstants.getClass();
        logFabricMarker(reactMarkerConstants, str, i2, j, 0);
    }
}
