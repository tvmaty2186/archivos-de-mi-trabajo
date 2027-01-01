package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.tn;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.do3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj {
    public static tn<com.bytedance.sdk.openadsdk.dj.ycx> ycx;
    private static final com.bytedance.sdk.openadsdk.dj.ycx.ycx zb = com.bytedance.sdk.openadsdk.dj.ycx.ycx.ycx();

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, ArrayList<jw>> dj(List<jw> list) {
        HashMap<String, ArrayList<jw>> map = new HashMap<>();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jw jwVar = list.get(i2);
            String strOptString = jwVar.sya().optString("app_log_url");
            ArrayList<jw> arrayList = map.get(strOptString);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(strOptString, arrayList);
            }
            arrayList.add(jwVar);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.dj.lud lt(List<com.bytedance.sdk.openadsdk.dj.ycx> list) {
        if (ycx == null) {
            ycx = pmi.sya();
        }
        if (ycx == null) {
            return null;
        }
        int i2 = lt.ycx() != 3 ? -1 : 3;
        com.bytedance.sdk.openadsdk.dj.ycx.ycx ycxVar = zb;
        return ycx.ycx(ycxVar.ycx(ycxVar.ycx(list, i2), System.currentTimeMillis(), ycxVar.zb()), ycxVar.ycx(list), ycxVar.zb(list));
    }

    private static boolean lud(List<com.bytedance.sdk.openadsdk.dj.ycx> list) {
        JSONObject jSONObjectDj;
        if (list == null || list.isEmpty() || (jSONObjectDj = list.get(0).dj()) == null) {
            return true;
        }
        return TextUtils.isEmpty(jSONObjectDj.optString("app_log_url"));
    }

    public static com.bytedance.sdk.openadsdk.dj.lud ycx(List<com.bytedance.sdk.openadsdk.dy.zb.dj.ycx> list) {
        if (ycx == null) {
            ycx = pmi.sya();
        }
        if (ycx != null && list != null && !list.isEmpty() && com.bytedance.sdk.openadsdk.core.settings.ul.ycx()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<com.bytedance.sdk.openadsdk.dy.zb.dj.ycx> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().zb);
                }
                jSONObject.putOpt("stats_list", jSONArray);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = jCurrentTimeMillis / 1000;
                jSONObject.putOpt(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(j));
                jSONObject.putOpt("ts_ms", Long.valueOf(jCurrentTimeMillis));
                String strDj = com.bytedance.sdk.openadsdk.core.jc.zb().dj();
                if (strDj == null) {
                    strDj = "";
                }
                StringBuilder sb = new StringBuilder(tru.ycx());
                sb.append("-");
                sb.append(jCurrentTimeMillis);
                jSONObject.putOpt("req_sign", com.bytedance.sdk.component.utils.lud.ycx(strDj + j + BuildConfig.VERSION_NAME));
                jSONObject.putOpt("req_uniq", com.bytedance.sdk.component.utils.lud.ycx(sb.toString()));
                return ycx.zb(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static void zb(final ArrayList<ea> arrayList, @Nullable final com.bytedance.ycx.sya.zb<ea> zbVar) {
        if (arrayList == null || arrayList.isEmpty() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            return;
        }
        int i2 = 0;
        if (arrayList.get(0) == null) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.dy.sya.zb()) {
            if (zbVar != null) {
                zbVar.ycx(arrayList, true);
                return;
            }
            return;
        }
        final ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            ea eaVar = arrayList.get(i2);
            i2++;
            ea eaVar2 = eaVar;
            arrayList2.add(new com.bytedance.sdk.openadsdk.dy.zb.dj.ycx(eaVar2.lt(), eaVar2.sya()));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.3
            @Override // com.bytedance.sdk.openadsdk.pmi.dj
            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                return do3.b("stats_2");
            }
        });
        yzp.lud(new com.bytedance.sdk.component.fby.zb.sya("upload_stats_event", 6) { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.dj.lud ludVarYcx = dj.ycx(arrayList2);
                if (ludVarYcx == null) {
                    ludVarYcx = new com.bytedance.sdk.openadsdk.dj.lud(false, -2000, "result is null", false);
                }
                if (zbVar != null) {
                    zbVar.ycx(arrayList, new com.bytedance.sdk.component.lt.ycx.zb.zb.zb(ludVarYcx.ycx, ludVarYcx.zb, ludVarYcx.sya, ludVarYcx.dj, "").ycx);
                    if (ludVarYcx.zb == 200) {
                        com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.4.1
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                return do3.b("stats_2");
                            }
                        });
                    } else if (ludVarYcx.dj) {
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.4.2
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                return do3.b("stats_2");
                            }
                        });
                    } else {
                        com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.4.3
                            @Override // com.bytedance.sdk.openadsdk.pmi.dj
                            public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                return do3.b("stats_2");
                            }
                        });
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zb(List<com.bytedance.sdk.openadsdk.dj.ycx> list, com.bytedance.sdk.openadsdk.dj.lud ludVar) {
        int i2;
        return !lud(list) && (i2 = ludVar.zb) >= 400 && i2 < 500;
    }

    public static void ycx(final ArrayList<jw> arrayList, final com.bytedance.ycx.sya.zb<jw> zbVar) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lud()) {
            if (zbVar != null) {
                zbVar.ycx(arrayList, false);
            }
        } else {
            if (arrayList.get(0) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.1
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("applog_2");
                }
            });
            yzp.lud(new com.bytedance.sdk.component.fby.zb.sya("upload_ad_event", 7) { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it;
                    try {
                        it = dj.dj(arrayList).entrySet().iterator();
                    } catch (Throwable th) {
                        htf.sya("OverSeaEventUploadImp", th.getMessage());
                        it = null;
                    }
                    Iterator it2 = it;
                    if (it2 == null) {
                        com.bytedance.ycx.sya.zb zbVar2 = zbVar;
                        if (zbVar2 != null) {
                            zbVar2.ycx(arrayList, false);
                            return;
                        }
                        return;
                    }
                    while (it2.hasNext()) {
                        try {
                            ArrayList arrayList2 = (ArrayList) ((Map.Entry) it2.next()).getValue();
                            ArrayList arrayList3 = new ArrayList();
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                jw jwVar = (jw) obj;
                                arrayList3.add(new com.bytedance.sdk.openadsdk.dj.ycx(jwVar.lt(), jwVar.sya()));
                            }
                            com.bytedance.sdk.openadsdk.dj.lud ludVarLt = dj.lt(arrayList3);
                            if (ludVarLt == null) {
                                ludVarLt = new com.bytedance.sdk.openadsdk.dj.lud(false, -2000, "result is null", false);
                            }
                            if (zbVar != null) {
                                boolean z = ludVarLt.dj;
                                if (dj.zb(arrayList3, ludVarLt)) {
                                    z = true;
                                }
                                boolean z2 = z;
                                zbVar.ycx(arrayList2, new com.bytedance.sdk.component.lt.ycx.zb.zb.zb(ludVarLt.ycx, ludVarLt.zb, ludVarLt.sya, z2, "").ycx);
                                if (ludVarLt.zb == 200) {
                                    com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.2.1
                                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                            return do3.b("applog_2");
                                        }
                                    });
                                } else if (z2) {
                                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.2.2
                                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                            return do3.b("applog_2");
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.ycx.dj.2.3
                                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                            return do3.b("applog_2");
                                        }
                                    });
                                }
                            }
                        } catch (Throwable th2) {
                            htf.sya("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                }
            });
        }
    }
}
