package com.cms.ad.sdk.serviceconfig;

import defpackage.dd1;
import defpackage.hd1;
import defpackage.t76;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\r\u001a\u00020\n2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005¨\u0006\u0011"}, d2 = {"Lcom/cms/ad/sdk/serviceconfig/AdUnitLoadPolicy;", "", "<init>", "()V", "buildSharedIndex", "", "", "", "subSlots", "", "Lcom/cms/ad/sdk/serviceconfig/SubSlot;", "isTrafficPriorityActive", "", "subSlot", "getRequestableUnits", "Lcom/cms/ad/sdk/serviceconfig/UnitConfig;", "sharedIndex", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdUnitLoadPolicy {

    @NotNull
    public static final AdUnitLoadPolicy INSTANCE = new AdUnitLoadPolicy();

    private AdUnitLoadPolicy() {
    }

    @NotNull
    public final Map<String, Set<String>> buildSharedIndex(@NotNull List<SubSlot> subSlots) {
        subSlots.getClass();
        ArrayList arrayList = new ArrayList();
        for (SubSlot subSlot : subSlots) {
            List<UnitConfig> adUnitList = subSlot.getAdUnitList();
            ArrayList arrayList2 = new ArrayList(dd1.o(adUnitList, 10));
            Iterator<T> it = adUnitList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new Pair(((UnitConfig) it.next()).getAdUnitId(), subSlot.getSubSlotId()));
            }
            hd1.s(arrayList2, arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Pair pair = (Pair) obj;
            String str = (String) pair.getFirst();
            Object arrayList3 = linkedHashMap.get(str);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(str, arrayList3);
            }
            ((List) arrayList3).add((String) pair.getSecond());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(t76.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt.t0((List) entry.getValue()));
        }
        return linkedHashMap2;
    }

    @NotNull
    public final List<UnitConfig> getRequestableUnits(@NotNull SubSlot subSlot, @NotNull Map<String, ? extends Set<String>> sharedIndex) {
        subSlot.getClass();
        sharedIndex.getClass();
        if (!isTrafficPriorityActive(subSlot)) {
            return subSlot.getAdUnitList();
        }
        List<UnitConfig> adUnitList = subSlot.getAdUnitList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : adUnitList) {
            UnitConfig unitConfig = (UnitConfig) obj;
            if (!unitConfig.isGamDirect()) {
                Set<String> set = sharedIndex.get(unitConfig.getAdUnitId());
                if ((set != null ? set.size() : 0) > 1) {
                }
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public final boolean isTrafficPriorityActive(@NotNull SubSlot subSlot) {
        subSlot.getClass();
        if (!subSlot.getGamTrafficPriority()) {
            return false;
        }
        List<UnitConfig> adUnitList = subSlot.getAdUnitList();
        if ((adUnitList instanceof Collection) && adUnitList.isEmpty()) {
            return false;
        }
        Iterator<T> it = adUnitList.iterator();
        while (it.hasNext()) {
            if (((UnitConfig) it.next()).isGamDirect()) {
                return true;
            }
        }
        return false;
    }
}
