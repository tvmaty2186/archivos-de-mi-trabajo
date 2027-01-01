package com.facebook.ads.internal.dynamicloading;

import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InvocationHandler {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Method f887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Method f888i;

    public a(ArrayList arrayList, HashMap map, ArrayList arrayList2, ArrayList arrayList3, HashMap map2, ArrayList arrayList4, ArrayList arrayList5, Method method, Method method2) {
        this.a = arrayList;
        this.b = map;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = map2;
        this.f = arrayList4;
        this.g = arrayList5;
        this.f887h = method;
        this.f888i = method2;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        HashMap map;
        boolean zIsPrimitive = method.getReturnType().isPrimitive();
        HashMap map2 = this.b;
        int i2 = 0;
        if (zIsPrimitive) {
            if (!method.getReturnType().equals(Void.TYPE)) {
                return Array.get(Array.newInstance(method.getReturnType(), 1), 0);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (DynamicLoaderFallback.equalsMethods(method, (Method) obj2) && DynamicLoaderFallback.reportError(obj, map2)) {
                    break;
                }
            }
            ArrayList arrayList2 = this.c;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                if (DynamicLoaderFallback.equalsMethods(method, (Method) obj3) && DynamicLoaderFallback.reportError(obj, map2)) {
                    return null;
                }
            }
            return null;
        }
        if (method.getReturnType().equals(String.class)) {
            return "";
        }
        Object objNewProxyInstance = method.getReturnType().equals(obj.getClass().getInterfaces()[0]) ? obj : Proxy.newProxyInstance(DynamicLoaderFallback.class.getClassLoader(), new Class[]{method.getReturnType()}, this);
        ArrayList arrayList3 = this.d;
        int size3 = arrayList3.size();
        int i4 = 0;
        while (true) {
            map = this.e;
            if (i4 >= size3) {
                break;
            }
            Object obj4 = arrayList3.get(i4);
            i4++;
            if (DynamicLoaderFallback.equalsMethods(method, (Method) obj4)) {
                DynamicLoaderFallback.sApiProxyToAdListenersMap.put(map.get(obj), (AdListener) objArr[0]);
                break;
            }
        }
        ArrayList arrayList4 = this.f;
        int size4 = arrayList4.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList4.get(i5);
            i5++;
            if (DynamicLoaderFallback.equalsMethods(method, (Method) obj5)) {
                map.put(objNewProxyInstance, obj);
            }
        }
        ArrayList arrayList5 = this.g;
        int size5 = arrayList5.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList5.get(i6);
            i6++;
            if (DynamicLoaderFallback.equalsMethods(method, (Method) obj6)) {
                for (Object obj7 : objArr) {
                    if (obj7 instanceof Ad) {
                        map2.put(objNewProxyInstance, (Ad) obj7);
                    }
                }
            }
        }
        if (DynamicLoaderFallback.equalsMethods(method, this.f887h)) {
            map2.put(objArr[1], (Ad) objArr[0]);
        }
        if (DynamicLoaderFallback.equalsMethods(method, this.f888i)) {
            map2.put(objArr[1], (Ad) objArr[0]);
        }
        return objNewProxyInstance;
    }
}
