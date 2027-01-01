package com.bytedance.sdk.openadsdk.common;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class pmi {
    private static volatile pmi lud;
    private final Map<String, List<com.bytedance.sdk.openadsdk.component.lud.zb>> ycx = new ConcurrentHashMap();
    private final Map<String, List<String>> zb = new ConcurrentHashMap();
    private final Map<String, AdSlot> sya = new ConcurrentHashMap();
    private final Object dj = new Object();
    private final Runnable lt = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.pmi.1
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(2);
            com.bytedance.sdk.component.lt.ycx.ul.ycx.ycx().postDelayed(pmi.this.lt, com.bytedance.sdk.openadsdk.component.ul.ycx.jc());
        }
    };

    private pmi() {
    }

    private void zb(AdSlot adSlot) {
        if (adSlot == null || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        String codeId = adSlot.getCodeId();
        if (TextUtils.isEmpty(codeId)) {
            return;
        }
        if (this.sya.size() < com.bytedance.sdk.openadsdk.component.ul.ycx.ok() && !this.sya.containsKey(codeId)) {
            this.sya.put(codeId, adSlot);
            Objects.toString(this.sya.keySet());
        }
    }

    public void dj() {
        com.bytedance.sdk.component.lt.ycx.ul.ycx.ycx().postDelayed(this.lt, com.bytedance.sdk.openadsdk.component.ul.ycx.jc());
    }

    public Map<String, AdSlot> sya() {
        return this.sya;
    }

    public void ycx(tn tnVar, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        AdSlot adSlotQn;
        if (tnVar == null || ycxVar == null || (adSlotQn = tnVar.qn()) == null || tnVar.oiz() || !TextUtils.isEmpty(adSlotQn.getBidAdm()) || tnVar.zs() == 2) {
            return;
        }
        String codeId = adSlotQn.getCodeId();
        if (TextUtils.isEmpty(codeId)) {
            return;
        }
        synchronized (this.dj) {
            try {
                int iOk = com.bytedance.sdk.openadsdk.component.ul.ycx.ok();
                if (!this.ycx.containsKey(codeId) && this.ycx.size() >= iOk) {
                    this.ycx.size();
                    return;
                }
                com.bytedance.sdk.openadsdk.component.lud.zb zbVarZb = zb(tnVar, ycxVar);
                List<com.bytedance.sdk.openadsdk.component.lud.zb> arrayList = this.ycx.get(codeId);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                ycx(arrayList);
                int iFby = com.bytedance.sdk.openadsdk.component.ul.ycx.fby();
                if (arrayList.size() >= iFby) {
                    if (ycx(arrayList, adSlotQn) && arrayList.size() < iFby) {
                        arrayList.add(zbVarZb);
                        ycx(codeId, arrayList);
                    }
                    return;
                }
                arrayList.size();
                com.bytedance.sdk.openadsdk.component.dj.zb.ycx(tnVar, arrayList.size(), adSlotQn.getCacheScene(), false);
                arrayList.add(zbVarZb);
                this.ycx.put(codeId, arrayList);
                ycx(adSlotQn, tnVar.ac());
                ycx(codeId, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void zb() {
        try {
            synchronized (this.dj) {
                this.ycx.clear();
                this.zb.clear();
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_material_cache_origin");
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_material_cache_encrypt");
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXvphV0=", "WOIolBGdZcs=", 461);
        }
    }

    private void zb(String str) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_material_cache_origin", "material".concat(String.valueOf(str)));
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_material_cache_encrypt", "material".concat(String.valueOf(str)));
    }

    private com.bytedance.sdk.openadsdk.component.lud.zb zb(tn tnVar, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        if (tnVar == null || tnVar.qn() == null || ycxVar == null) {
            return null;
        }
        String codeId = tnVar.qn().getCodeId();
        String strAc = tnVar.ac();
        return new com.bytedance.sdk.openadsdk.component.lud.zb(codeId, ycxVar.ok(), tnVar.gi(), System.currentTimeMillis(), tnVar.nf(), strAc);
    }

    public static pmi ycx() {
        if (lud == null) {
            synchronized (pmi.class) {
                try {
                    if (lud == null) {
                        lud = new pmi();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lud;
    }

    private List<com.bytedance.sdk.openadsdk.component.lud.zb> ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("tt_openad_material_cache_origin", "material".concat(String.valueOf(str)), (String) null);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(strZb)) {
            try {
                JSONArray jSONArray = new JSONArray(strZb);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(com.bytedance.sdk.openadsdk.component.lud.zb.ycx(jSONArray.getJSONObject(i2)));
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXvphV0=", "V+EskSWuZsqzeg==", 79);
                return arrayList;
            }
        }
        return arrayList;
    }

    private void ycx(String str, List<com.bytedance.sdk.openadsdk.component.lud.zb> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (com.bytedance.sdk.openadsdk.component.lud.zb zbVar : list) {
            if (zbVar != null) {
                try {
                    jSONArray.put(zbVar.ycx());
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oMhROTecKOa9N+jRKoLXbvI5QEuXvphV0=", "SO87kDezWvc=", 99);
                }
            }
        }
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_openad_material_cache_origin", "material".concat(String.valueOf(str)), jSONArray.toString());
    }

    public boolean ycx(String str, int i2, int i3) {
        boolean z = true;
        if (!com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
            return i3 <= 0;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int iFby = com.bytedance.sdk.openadsdk.component.ul.ycx.fby();
        synchronized (this.dj) {
            try {
                List<com.bytedance.sdk.openadsdk.component.lud.zb> list = this.ycx.get(str);
                if (list != null && !list.isEmpty()) {
                    int size = list.size();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jJw = com.bytedance.sdk.openadsdk.component.ul.ycx.jw();
                    for (com.bytedance.sdk.openadsdk.component.lud.zb zbVar : list) {
                        if (zbVar != null && (jCurrentTimeMillis / 1000 > zbVar.sya() || jCurrentTimeMillis - zbVar.dj() > jJw)) {
                            size--;
                        }
                    }
                    if (i2 + size >= iFby) {
                        z = false;
                    }
                    list.size();
                    return z;
                }
                if (i2 >= iFby) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.bytedance.sdk.openadsdk.component.lud.zb ycx(AdSlot adSlot) {
        if (adSlot == null) {
            return null;
        }
        String codeId = adSlot.getCodeId();
        if (TextUtils.isEmpty(codeId)) {
            return null;
        }
        synchronized (this.dj) {
            try {
                ycx(codeId, adSlot);
                List<com.bytedance.sdk.openadsdk.component.lud.zb> list = this.ycx.get(codeId);
                List<String> list2 = this.zb.get(codeId);
                if (list != null && !list.isEmpty()) {
                    boolean zYcx = ycx(list);
                    if (list.isEmpty()) {
                        list.size();
                        ycx(codeId, (String) null);
                        return null;
                    }
                    if (zYcx) {
                        ycx(codeId, list);
                    }
                    List<com.bytedance.sdk.openadsdk.component.lud.zb> listYcx = ycx(list, adSlot, list2);
                    if (listYcx != null && !listYcx.isEmpty()) {
                        Collections.sort(listYcx, com.bytedance.sdk.openadsdk.component.lud.zb.ycx);
                        com.bytedance.sdk.openadsdk.component.lud.zb zbVar = listYcx.get(0);
                        if (com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(adSlot) && list2 != null) {
                            if (list2.size() >= list.size()) {
                                return null;
                            }
                            list2.add(zbVar.lt());
                        }
                        return zbVar;
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void ycx(AdSlot adSlot, String str) {
        if (adSlot == null || TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = adSlot.getCacheScene() != 0;
        String codeId = adSlot.getCodeId();
        if (TextUtils.isEmpty(codeId) || z || !com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(adSlot)) {
            return;
        }
        List<String> arrayList = this.zb.get(codeId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(str)) {
            return;
        }
        arrayList.add(str);
        this.zb.put(codeId, arrayList);
    }

    private void ycx(String str, AdSlot adSlot) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iOk = com.bytedance.sdk.openadsdk.component.ul.ycx.ok();
        if (!this.ycx.containsKey(str) && this.ycx.size() >= iOk) {
            this.ycx.size();
            return;
        }
        List<com.bytedance.sdk.openadsdk.component.lud.zb> list = this.ycx.get(str);
        if (list == null || list.isEmpty()) {
            List<com.bytedance.sdk.openadsdk.component.lud.zb> listYcx = ycx(str);
            if (listYcx == null) {
                listYcx = new ArrayList<>();
            }
            this.ycx.put(str, listYcx);
        }
        if (!this.zb.containsKey(str)) {
            this.zb.put(str, new ArrayList());
        }
        zb(adSlot);
    }

    private boolean ycx(List<com.bytedance.sdk.openadsdk.component.lud.zb> list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator<com.bytedance.sdk.openadsdk.component.lud.zb> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.openadsdk.component.lud.zb next = it.next();
                if (next != null && jCurrentTimeMillis > next.sya()) {
                    com.bytedance.sdk.openadsdk.component.lt.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(next.zb());
                    it.remove();
                    z = true;
                }
            }
        }
        return z;
    }

    private boolean ycx(List<com.bytedance.sdk.openadsdk.component.lud.zb> list, AdSlot adSlot) {
        if (list != null && !list.isEmpty() && adSlot != null) {
            long jJw = com.bytedance.sdk.openadsdk.component.ul.ycx.jw();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<com.bytedance.sdk.openadsdk.component.lud.zb> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.openadsdk.component.lud.zb next = it.next();
                if (next != null && jCurrentTimeMillis - next.dj() > jJw) {
                    it.remove();
                    com.bytedance.sdk.openadsdk.component.dj.zb.ycx(next.zb(), list.size(), adSlot.getCacheScene(), true);
                    return true;
                }
            }
        }
        return false;
    }

    private List<com.bytedance.sdk.openadsdk.component.lud.zb> ycx(List<com.bytedance.sdk.openadsdk.component.lud.zb> list, AdSlot adSlot, List<String> list2) {
        if (adSlot == null || list == null || list.isEmpty() || list2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.component.lud.zb zbVar : list) {
            if (zbVar != null) {
                if (com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(adSlot) && list2.contains(zbVar.lt())) {
                    adSlot.getCodeId();
                    zbVar.lt();
                } else {
                    arrayList.add(zbVar);
                }
            }
        }
        return arrayList;
    }

    public void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.dj) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    this.ycx.remove(str);
                    zb(str);
                    return;
                }
                List<com.bytedance.sdk.openadsdk.component.lud.zb> list = this.ycx.get(str);
                if (list != null && !list.isEmpty()) {
                    Iterator<com.bytedance.sdk.openadsdk.component.lud.zb> it = list.iterator();
                    while (it.hasNext()) {
                        com.bytedance.sdk.openadsdk.component.lud.zb next = it.next();
                        if (next != null && str2.equals(next.lt())) {
                            list.size();
                            it.remove();
                        }
                    }
                    if (list.isEmpty()) {
                        list.size();
                        this.ycx.remove(str);
                        zb(str);
                    } else if (list.size() < com.bytedance.sdk.openadsdk.component.ul.ycx.fby()) {
                        list.size();
                        ycx(str, list);
                    }
                    List<String> list2 = this.zb.get(str);
                    if (list2 != null && !list2.isEmpty()) {
                        if (TextUtils.isEmpty(str2)) {
                            this.zb.remove(str);
                        } else {
                            list2.remove(str2);
                            if (list2.isEmpty()) {
                                this.zb.remove(str);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
