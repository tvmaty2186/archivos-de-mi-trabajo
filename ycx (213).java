package com.bytedance.adsdk.ycx.zb;

import com.bytedance.adsdk.ycx.zb.sya.ycx.dj;
import com.bytedance.adsdk.ycx.zb.sya.ycx.fby;
import com.bytedance.adsdk.ycx.zb.sya.ycx.jc;
import com.bytedance.adsdk.ycx.zb.sya.ycx.jw;
import com.bytedance.adsdk.ycx.zb.sya.ycx.lt;
import com.bytedance.adsdk.ycx.zb.sya.ycx.lud;
import com.bytedance.adsdk.ycx.zb.sya.ycx.sya;
import com.bytedance.adsdk.ycx.zb.sya.ycx.ul;
import com.bytedance.adsdk.ycx.zb.sya.ycx.zb;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private static final com.bytedance.adsdk.ycx.zb.sya.ycx ycx;
    private Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> dj = new LinkedList();
    private String lud;
    private com.bytedance.adsdk.ycx.zb.zb.ycx sya;
    private final com.bytedance.adsdk.ycx.zb.sya.ycx zb;

    static {
        int i2 = 8;
        lt[] ltVarArr = {new jc(), new dj(), new jw(), new zb(), new lud(), new com.bytedance.adsdk.ycx.zb.sya.ycx.ycx(), new ul(), new sya(), new fby()};
        final com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar = new com.bytedance.adsdk.ycx.zb.sya.ycx() { // from class: com.bytedance.adsdk.ycx.zb.ycx.1
            @Override // com.bytedance.adsdk.ycx.zb.sya.ycx
            public int ycx(String str, int i3, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque) {
                return i3;
            }
        };
        while (i2 >= 0) {
            final lt ltVar = ltVarArr[i2];
            i2--;
            ycxVar = new com.bytedance.adsdk.ycx.zb.sya.ycx() { // from class: com.bytedance.adsdk.ycx.zb.ycx.2
                @Override // com.bytedance.adsdk.ycx.zb.sya.ycx
                public int ycx(String str, int i3, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque) {
                    return ltVar.ycx(str, i3, deque, ycxVar);
                }
            };
        }
        ycx = ycxVar;
    }

    private ycx(String str, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        this.zb = ycxVar;
        this.lud = str;
        try {
            ycx();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.ycx.ycx.zb(str, e);
        }
    }

    private void ycx() {
        int length = this.lud.length();
        int i2 = 0;
        while (i2 < length) {
            int iYcx = this.zb.ycx(this.lud, i2, this.dj);
            if (iYcx == i2) {
                zg0.p("Unrecognized expression, unrecognized characters encountered during parsing:".concat(this.lud.substring(0, i2)));
                return;
            }
            i2 = iYcx;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.ycx.zb.zb.ycx ycxVarPollFirst = this.dj.pollFirst();
            if (ycxVarPollFirst == null) {
                this.sya = com.bytedance.adsdk.ycx.zb.lud.zb.ycx(arrayList, this.lud, i2);
                this.dj = null;
                return;
            }
            arrayList.add(0, ycxVarPollFirst);
        }
    }

    public static ycx ycx(String str) {
        return new ycx(str, ycx);
    }

    public <T> T ycx(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("default_key", jSONObject);
        return (T) ycx(map);
    }

    public <T> T ycx(Map<String, JSONObject> map) {
        return (T) this.sya.ycx(map);
    }
}
