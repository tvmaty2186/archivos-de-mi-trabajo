package defpackage;

import android.os.Trace;
import com.facebook.d;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class fj8 implements UIConstantsProviderBinding.ConstantsForViewManagerProvider, UIConstantsProviderBinding.ConstantsProvider {
    public final /* synthetic */ ReactInstance a;
    public final /* synthetic */ HashMap b;

    public /* synthetic */ fj8(ReactInstance reactInstance, HashMap map) {
        this.a = reactInstance;
        this.b = map;
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsProvider
    public NativeMap getConstants() {
        HashMap map = this.b;
        int i2 = ReactInstance.f938h;
        ve9 ve9Var = this.a.d;
        ArrayList arrayList = new ArrayList(((HashMap) ve9Var.E()).values());
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        Trace.beginSection(rv.r0("CreateUIManagerConstants"));
        try {
            LinkedHashMap linkedHashMapR = lu0.R(arrayList, null, map);
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            HashSet hashSetI = ve9Var.I();
            if (!hashSetI.isEmpty()) {
                linkedHashMapR.put("ViewManagerNames", new ArrayList(hashSetI));
                linkedHashMapR.put("LazyViewManagersEnabled", Boolean.TRUE);
            }
            return Arguments.makeNativeMap(linkedHashMapR);
        } catch (Throwable th) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            throw th;
        }
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsForViewManagerProvider
    public NativeMap getConstantsForViewManager(String str) {
        HashMap map = this.b;
        int i2 = ReactInstance.f938h;
        str.getClass();
        ViewManager viewManagerJ = this.a.d.J(str);
        if (viewManagerJ == null) {
            return null;
        }
        d dVar = new d("ReactInstance.getConstantsForViewManager");
        String name = viewManagerJ.getName();
        name.getClass();
        dVar.i(name, "ViewManager");
        dVar.i(Boolean.TRUE, "Lazy");
        dVar.j();
        try {
            return Arguments.makeNativeMap(lu0.S(viewManagerJ, null, map));
        } finally {
            Trace.endSection();
        }
    }
}
