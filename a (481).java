package com.facebook.react;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import defpackage.qj8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements h {
    @Override // com.facebook.react.h
    public List a(ReactApplicationContext reactApplicationContext) {
        List listG = g(reactApplicationContext);
        List list = listG;
        if (list == null || list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            Object obj = ((ModuleSpec) it.next()).provider().get();
            obj.getClass();
            arrayList.add((ViewManager) obj);
        }
        return arrayList;
    }

    @Override // com.facebook.react.h
    public final List b(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        throw new UnsupportedOperationException("createNativeModules method is not supported. Use getModule() method instead.");
    }

    public abstract NativeModule e(ReactApplicationContext reactApplicationContext, String str);

    public abstract qj8 f();

    public List g(ReactApplicationContext reactApplicationContext) {
        return EmptyList.INSTANCE;
    }
}
