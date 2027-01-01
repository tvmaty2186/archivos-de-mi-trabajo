package com.newleaf.app.android.victor.cmsrn.manifest;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.au0;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.n39;
import defpackage.o1b;
import defpackage.t76;
import defpackage.xt6;
import defpackage.zw0;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final Function0 a = new xt6(5);

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(d dVar, List list, ArrayList arrayList, ContinuationImpl continuationImpl) {
        NetworkManifestSource$getBundleList$1 networkManifestSource$getBundleList$1;
        dVar.getClass();
        if (continuationImpl instanceof NetworkManifestSource$getBundleList$1) {
            networkManifestSource$getBundleList$1 = (NetworkManifestSource$getBundleList$1) continuationImpl;
            int i2 = networkManifestSource$getBundleList$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                networkManifestSource$getBundleList$1.label = i2 - Integer.MIN_VALUE;
            } else {
                networkManifestSource$getBundleList$1 = new NetworkManifestSource$getBundleList$1(dVar, continuationImpl);
            }
        } else {
            networkManifestSource$getBundleList$1 = new NetworkManifestSource$getBundleList$1(dVar, continuationImpl);
        }
        Object objA = networkManifestSource$getBundleList$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = networkManifestSource$getBundleList$1.label;
        if (i3 == 0) {
            kotlin.b.b(objA);
            a aVar = new a(AppConstants.APPID, list, arrayList);
            zw0 zw0Var = (zw0) dVar.a.invoke();
            networkManifestSource$getBundleList$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
            networkManifestSource$getBundleList$1.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            networkManifestSource$getBundleList$1.L$2 = SpillingKt.nullOutSpilledVariable(aVar);
            networkManifestSource$getBundleList$1.label = 1;
            objA = zw0Var.a(aVar, networkManifestSource$getBundleList$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(objA);
        }
        BaseResp baseResp = (BaseResp) objA;
        int i4 = baseResp.code;
        if (i4 != 0) {
            zy5.a.e("CMSRN-NetworkManifest", jl5.f(i4, "bundlelist code=", " msg=", baseResp.msg));
            throw new IllegalStateException(("manifest code=" + baseResp.code).toString());
        }
        BundleListData bundleListData = (BundleListData) baseResp.data;
        List<BundleItemDto> list2 = bundleListData != null ? bundleListData.getList() : null;
        if (list2 == null) {
            list2 = EmptyList.INSTANCE;
        }
        List<BundleItemDto> list3 = list2;
        ArrayList arrayList2 = new ArrayList(dd1.o(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((BundleItemDto) it.next()).toEntry());
        }
        BundleListData bundleListData2 = (BundleListData) baseResp.data;
        List<ToDeleteDto> toDelete = bundleListData2 != null ? bundleListData2.getToDelete() : null;
        if (toDelete == null) {
            toDelete = EmptyList.INSTANCE;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : toDelete) {
            ToDeleteDto toDeleteDto = (ToDeleteDto) obj;
            Regex regex = au0.d;
            if (n39.z(toDeleteDto.getName()) != null) {
                Regex regex2 = o1b.a;
                String version = toDeleteDto.getVersion();
                version.getClass();
                if (o1b.a.matches(version)) {
                    arrayList3.add(obj);
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList3.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            ToDeleteDto toDeleteDto2 = (ToDeleteDto) obj2;
            String name = toDeleteDto2.getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(toDeleteDto2.getVersion());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(t76.b(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt.t0((List) entry.getValue()));
        }
        return new ManifestFetch(arrayList2, linkedHashMap2);
    }
}
