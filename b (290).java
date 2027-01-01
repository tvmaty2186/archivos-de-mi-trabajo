package com.newleaf.app.android.victor.player.realPlayer;

import android.os.SystemClock;
import android.util.SparseArray;
import com.aliyun.loader.MediaLoaderV2;
import com.newleaf.app.android.victor.bean.BackupInfo;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.bean.PlayMapInfo;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.f6c;
import defpackage.fi1;
import defpackage.ie;
import defpackage.ki1;
import defpackage.ox7;
import defpackage.rv;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final AtomicInteger c = new AtomicInteger(-1);
    public final SparseArray d = new SparseArray();
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public List f;
    public Boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f2229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2230i;

    public b() {
        this.f = ox7.b() ? kotlin.collections.a.b(1) : cd1.i(2, 3);
        this.f2229h = new HashMap();
    }

    public final void a(int i2, PlayInfo playInfo) {
        synchronized (this.d) {
            String playURL = playInfo.getPlayURL();
            if (playURL != null && !StringsKt.V(playURL)) {
                this.d.put(i2, playInfo);
                Unit unit = Unit.a;
                return;
            }
            rv.C("CommonPreload", "addCommon skip blank playUrl index=" + i2 + ",multiBit=" + playInfo.getMultiBit() + ",encode=" + playInfo.getEncode());
        }
    }

    public final void b(String str, PlayInfo playInfo) {
        str.getClass();
        String playURL = playInfo.getPlayURL();
        if (playURL != null && !StringsKt.V(playURL)) {
            this.f2229h.put(str, playInfo);
            return;
        }
        rv.C("CommonPreload", "addCommon skip blank playUrl uuid=" + str + ",multiBit=" + playInfo.getMultiBit() + ",encode=" + playInfo.getEncode());
    }

    public final void c() {
        ConcurrentHashMap concurrentHashMap = this.e;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            PreloadResult preloadResult = (PreloadResult) entry.getValue();
            Integer taskResult = preloadResult.getTaskResult();
            if (taskResult != null && taskResult.intValue() == 0) {
                MediaLoaderV2 mediaLoaderV2 = a.a;
                a.a(iIntValue, preloadResult.getTaskID());
            }
        }
        concurrentHashMap.clear();
    }

    public final void d(int i2) {
        Integer taskResult;
        PreloadResult preloadResult = (PreloadResult) this.e.get(Integer.valueOf(i2));
        if (preloadResult == null || (taskResult = preloadResult.getTaskResult()) == null || taskResult.intValue() != 1) {
            MediaLoaderV2 mediaLoaderV2 = a.a;
            a.a(i2, preloadResult != null ? preloadResult.getTaskID() : null);
        }
    }

    public final void e(int i2, int i3) {
        if (i2 != -1 && i(i2, this.f)) {
            SparseArray sparseArray = this.d;
            int size = sparseArray.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                sparseArray.keyAt(i5);
                PlayInfo playInfo = (PlayInfo) sparseArray.valueAt(i5);
                if (playInfo != null) {
                    f6c.P(playInfo, Integer.valueOf(i3));
                }
            }
            for (Map.Entry entry : this.f2229h.entrySet()) {
                f6c.P((PlayInfo) entry.getValue(), Integer.valueOf(i3));
            }
            ArrayList arrayList = this.b;
            int size2 = arrayList.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj = arrayList.get(i6);
                i6++;
                d(((Number) obj).intValue());
            }
            ArrayList arrayList2 = this.a;
            arrayList2.clear();
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((Number) it.next()).intValue() + i2));
            }
            int size3 = arrayList2.size();
            while (i4 < size3) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                int iIntValue = ((Number) obj2).intValue();
                PlayInfo playInfo2 = (PlayInfo) sparseArray.get(iIntValue);
                if (playInfo2 != null) {
                    l(iIntValue, playInfo2);
                }
            }
            AtomicInteger atomicInteger = this.c;
            if (atomicInteger.get() == -1) {
                atomicInteger.set(i2);
                if (this.g == null) {
                    this.g = Boolean.TRUE;
                }
            }
        }
    }

    public final void f() {
        c();
        this.c.set(-1);
        this.d.clear();
        this.f2230i = false;
    }

    public final PlayInfo g(int i2) {
        PlayInfo playInfo;
        synchronized (this.d) {
            playInfo = (PlayInfo) this.d.get(i2);
        }
        return playInfo;
    }

    public final PlayInfo h(String str) {
        str.getClass();
        return (PlayInfo) this.f2229h.get(str);
    }

    public final boolean i(int i2, List list) {
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (this.d.get(((Number) it.next()).intValue() + i2) != null) {
                return true;
            }
        }
        return false;
    }

    public final void j(int i2) {
        AtomicInteger atomicInteger = this.c;
        if (atomicInteger.get() == i2) {
            return;
        }
        int i3 = 0;
        boolean z = i2 > atomicInteger.get();
        List list = this.f;
        if (!z) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(-((Number) it.next()).intValue()));
            }
            list = arrayList;
        }
        boolean zEquals = Boolean.valueOf(z).equals(this.g);
        if (i(i2, list)) {
            SparseArray sparseArray = this.d;
            if (zEquals) {
                ArrayList arrayList2 = this.a;
                arrayList2.clear();
                ArrayList arrayList3 = this.b;
                arrayList3.clear();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    arrayList2.add(Integer.valueOf(i2 + iIntValue));
                    arrayList3.add(Integer.valueOf(atomicInteger.get() + iIntValue));
                }
                LinkedHashSet linkedHashSetS = CollectionsKt.S(arrayList2, CollectionsKt.t0(arrayList3));
                arrayList3.removeAll(linkedHashSetS);
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList3.get(i4);
                    i4++;
                    d(((Number) obj).intValue());
                }
                arrayList2.removeAll(linkedHashSetS);
                int size2 = arrayList2.size();
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    int iIntValue2 = ((Number) obj2).intValue();
                    PlayInfo playInfo = (PlayInfo) sparseArray.get(iIntValue2);
                    if (playInfo != null) {
                        l(iIntValue2, playInfo);
                    }
                }
            } else {
                this.g = Boolean.valueOf(z);
                c();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    int iIntValue3 = ((Number) it3.next()).intValue() + i2;
                    PlayInfo playInfo2 = (PlayInfo) sparseArray.get(iIntValue3);
                    if (playInfo2 != null) {
                        l(iIntValue3, playInfo2);
                    }
                }
            }
            atomicInteger.set(i2);
        }
    }

    public final void k(int i2, int i3, String str, String str2) {
        Long startElapsedRealtimeMs;
        Long startElapsedRealtimeMs2;
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = this.e;
        PreloadResult preloadResult = (PreloadResult) concurrentHashMap.get(numValueOf);
        Object obj = null;
        if (Intrinsics.b(preloadResult != null ? preloadResult.getTaskID() : null, str)) {
            preloadResult.setTaskResult(Integer.valueOf(i3));
            if (i3 == 1 && (startElapsedRealtimeMs2 = preloadResult.getStartElapsedRealtimeMs()) != null) {
                preloadResult.setSuccessCallbackCostMs(Long.valueOf(SystemClock.elapsedRealtime() - startElapsedRealtimeMs2.longValue()));
                return;
            }
            return;
        }
        Set setEntrySet = concurrentHashMap.entrySet();
        setEntrySet.getClass();
        for (Object obj2 : setEntrySet) {
            if (Intrinsics.b(((PreloadResult) ((Map.Entry) obj2).getValue()).getTaskID(), str)) {
                obj = obj2;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            ((PreloadResult) entry.getValue()).setTaskResult(Integer.valueOf(i3));
            Object value = entry.getValue();
            value.getClass();
            PreloadResult preloadResult2 = (PreloadResult) value;
            if (i3 == 1 && (startElapsedRealtimeMs = preloadResult2.getStartElapsedRealtimeMs()) != null) {
                preloadResult2.setSuccessCallbackCostMs(Long.valueOf(SystemClock.elapsedRealtime() - startElapsedRealtimeMs.longValue()));
            }
            rv.S("CommonPreload", "updatePreloadTaskResult byTaskId position=" + entry.getKey() + ", taskId=" + str + ", taskResult=" + i3 + ", errorMsg=" + str2);
        }
    }

    public final void l(int i2, PlayInfo playInfo) {
        String playURL;
        BackupInfo backupInfo;
        MediaLoaderV2 mediaLoaderV2 = a.a;
        String strValueOf = String.valueOf(i2);
        if (!this.f2230i || (backupInfo = playInfo.getBackupInfo()) == null || (playURL = backupInfo.getPlayURL()) == null) {
            playURL = playInfo.getPlayURL();
        }
        if (playURL == null) {
            playURL = "";
        }
        String str = playURL;
        PlayMapInfo currentMapInfo = playInfo.getCurrentMapInfo();
        int width = currentMapInfo != null ? currentMapInfo.getWidth() : 0;
        PlayMapInfo currentMapInfo2 = playInfo.getCurrentMapInfo();
        ki1.C(a.b, null, null, new AliPlayerPreload2$preloadMedia$1(new fi1(this, i2), str, Integer.valueOf(width * (currentMapInfo2 != null ? currentMapInfo2.getHeight() : 0)), playInfo.getStartPlayPostion() + 1000, new ie(this, i2, 1), strValueOf, null), 3);
    }
}
