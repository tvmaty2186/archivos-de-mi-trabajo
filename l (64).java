package com.facebook.react;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.CxxModuleWrapper;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import defpackage.d12;
import defpackage.pj8;
import defpackage.rj8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l extends TurboModuleManagerDelegate {

    @NotNull
    private final List<k> moduleProviders;

    @NotNull
    private final Map<k, Map<String, ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(final ReactApplicationContext reactApplicationContext, List list, HybridData hybridData) {
        String name;
        super(hybridData);
        reactApplicationContext.getClass();
        list.getClass();
        hybridData.getClass();
        this.moduleProviders = new ArrayList();
        this.packageModuleInfos = new LinkedHashMap();
        rj8 rj8Var = d12.c;
        this.shouldEnableLegacyModuleInterop = rj8Var.enableBridgelessArchitecture() && rj8Var.useTurboModuleInterop();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            if (hVar instanceof a) {
                final a aVar = (a) hVar;
                k kVar = new k() { // from class: com.facebook.react.i
                    @Override // com.facebook.react.k
                    public final NativeModule getModule(String str) {
                        str.getClass();
                        return aVar.e(reactApplicationContext, str);
                    }
                };
                this.moduleProviders.add(kVar);
                this.packageModuleInfos.put(kVar, aVar.f().k());
            } else {
                unstable_shouldEnableLegacyModuleInterop();
                if (unstable_shouldEnableLegacyModuleInterop()) {
                    List<NativeModule> listB = hVar.b(reactApplicationContext);
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (NativeModule nativeModule : listB) {
                        Class<?> cls = nativeModule.getClass();
                        pj8 pj8Var = (pj8) cls.getAnnotation(pj8.class);
                        if (pj8Var == null || (name = pj8Var.name()) == null) {
                            name = nativeModule.getName();
                            name.getClass();
                        }
                        String str = name;
                        linkedHashMap2.put(str, pj8Var != null ? new ReactModuleInfo(str, cls.getName(), pj8Var.canOverrideExistingModule(), true, pj8Var.isCxxModule(), TurboModule.class.isAssignableFrom(cls)) : new ReactModuleInfo(str, cls.getName(), nativeModule.canOverrideExistingModule(), true, CxxModuleWrapper.class.isAssignableFrom(cls), TurboModule.class.isAssignableFrom(cls)));
                        linkedHashMap.put(str, nativeModule);
                    }
                    k kVar2 = new k() { // from class: com.facebook.react.j
                        @Override // com.facebook.react.k
                        public final NativeModule getModule(String str2) {
                            str2.getClass();
                            return (NativeModule) linkedHashMap.get(str2);
                        }
                    };
                    this.moduleProviders.add(kVar2);
                    this.packageModuleInfos.put(kVar2, linkedHashMap2);
                }
            }
        }
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    @NotNull
    public List<String> getEagerInitModuleNames() {
        Collection<ReactModuleInfo> collectionValues;
        ListBuilder listBuilderA = kotlin.collections.a.a();
        Iterator<k> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collectionValues = map.values()) == null) {
                collectionValues = EmptyList.INSTANCE;
            }
            for (ReactModuleInfo reactModuleInfo : collectionValues) {
                if (reactModuleInfo.f && reactModuleInfo.d) {
                    listBuilderA.add(reactModuleInfo.a);
                }
            }
        }
        return listBuilderA.build();
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    @Nullable
    public NativeModule getLegacyModule(@NotNull String str) {
        str.getClass();
        if (unstable_shouldEnableLegacyModuleInterop()) {
            NativeModule nativeModule = null;
            for (k kVar : this.moduleProviders) {
                Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(kVar);
                ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
                if (reactModuleInfo != null && !reactModuleInfo.f && (nativeModule == null || reactModuleInfo.c)) {
                    NativeModule module = kVar.getModule(str);
                    if (module != null) {
                        nativeModule = module;
                    }
                }
            }
            if (!(nativeModule instanceof TurboModule)) {
                return nativeModule;
            }
        }
        return null;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    @Nullable
    public TurboModule getModule(@NotNull String str) {
        str.getClass();
        NativeModule nativeModule = null;
        for (k kVar : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(kVar);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.f && (nativeModule == null || reactModuleInfo.c)) {
                NativeModule module = kVar.getModule(str);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        nativeModule.getClass();
        return (TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(@NotNull String str) {
        str.getClass();
        Iterator<k> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(@NotNull String str) {
        str.getClass();
        Iterator<k> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_shouldEnableLegacyModuleInterop() {
        return this.shouldEnableLegacyModuleInterop;
    }
}
