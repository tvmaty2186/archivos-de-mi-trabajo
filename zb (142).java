package com.bytedance.sdk.component.lt.ycx.ycx;

import android.text.TextUtils;
import com.bytedance.sdk.component.lt.ycx.ul;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends ycx {
    private final Queue<String> sya;
    private final dj ycx;
    private final sya zb;

    public zb() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.sya = concurrentLinkedQueue;
        this.ycx = new lt(concurrentLinkedQueue);
        this.zb = new sya();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public synchronized List<com.bytedance.sdk.component.lt.ycx.dj.ycx> ycx(int i2, int i3, List<String> list) {
        List list2;
        try {
            List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx = this.ycx.ycx(i2, i3, list);
            int i4 = 0;
            if (listYcx == null || listYcx.size() == 0) {
                ArrayList arrayList = new ArrayList(this.sya);
                if (list != null && !list.isEmpty()) {
                    arrayList.addAll(list);
                }
                List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listYcx2 = this.zb.ycx(i2, i3, arrayList);
                if (listYcx2 != null && listYcx2.size() != 0) {
                    HashMap map = new HashMap();
                    for (com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar : listYcx2) {
                        map.put(ycxVar.sya(), ycxVar);
                    }
                    arrayList.size();
                    if (arrayList.size() != 0) {
                        int size = arrayList.size();
                        while (i4 < size) {
                            Object obj = arrayList.get(i4);
                            i4++;
                            String str = (String) obj;
                            if (map.get(str) != null) {
                                map.remove(str);
                            }
                        }
                    }
                    listYcx2.clear();
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        listYcx2.add(map.get((String) it.next()));
                    }
                }
                list2 = listYcx2;
            } else {
                listYcx.size();
                if (i2 == 1 || i2 == 2) {
                    list2 = listYcx;
                    List<com.bytedance.sdk.component.lt.ycx.dj.ycx> listZb = this.zb.zb((com.bytedance.sdk.component.lt.ycx.dj.ycx) listYcx.get(0), listYcx.size());
                    list2 = listYcx;
                    if (listZb != null && listZb.size() != 0) {
                        list2 = listYcx;
                        listZb.size();
                        HashMap map2 = new HashMap();
                        for (com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar2 : listZb) {
                            map2.put(ycxVar2.sya(), ycxVar2);
                        }
                        ArrayList arrayList2 = new ArrayList(this.sya);
                        for (com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar3 : listZb) {
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                if (TextUtils.equals(ycxVar3.sya(), (String) obj2)) {
                                    map2.remove(ycxVar3.sya());
                                    break;
                                }
                            }
                        }
                        for (com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar4 : listYcx) {
                            map2.put(ycxVar4.sya(), ycxVar4);
                        }
                        listYcx.clear();
                        Iterator it2 = map2.keySet().iterator();
                        while (it2.hasNext()) {
                            listYcx.add(map2.get((String) it2.next()));
                        }
                        listZb.clear();
                        list2 = listYcx;
                    }
                }
            }
            if (list2 != null && !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    this.sya.offer(((com.bytedance.sdk.component.lt.ycx.dj.ycx) it3.next()).sya());
                }
                return list2;
            }
            return new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public synchronized void ycx(int i2, List<com.bytedance.sdk.component.lt.ycx.dj.ycx> list) {
        try {
            Iterator<com.bytedance.sdk.component.lt.ycx.dj.ycx> it = list.iterator();
            while (it.hasNext()) {
                this.sya.remove(it.next().sya());
            }
            dj djVar = this.ycx;
            if (djVar != null) {
                djVar.ycx(i2, list);
            }
            sya syaVar = this.zb;
            if (syaVar != null) {
                syaVar.ycx(i2, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public synchronized void ycx(com.bytedance.sdk.component.lt.ycx.dj.ycx ycxVar, int i2) {
        dj djVar;
        if (i2 != 5) {
            try {
                if (ul.lt().syc().ycx(ul.lt().lud()) && (djVar = this.ycx) != null && ycxVar != null) {
                    djVar.ycx(ycxVar, i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sya syaVar = this.zb;
        if (syaVar != null && ycxVar != null) {
            syaVar.ycx(ycxVar, i2);
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public synchronized boolean ycx(int i2, boolean z) {
        if (this.ycx.ycx(i2, z)) {
            com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.aeu(), 1);
            return true;
        }
        if ((i2 != 1 && i2 != 2) || !this.zb.ycx(i2, z)) {
            return false;
        }
        com.bytedance.sdk.component.lt.ycx.sya.zb.ycx(com.bytedance.sdk.component.lt.ycx.zb.dj.dj.xz(), 1);
        return true;
    }

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.dj
    public void ycx(int i2, long j) {
        this.zb.ycx(i2, j);
        this.ycx.ycx(i2, j);
    }
}
