package defpackage;

import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.safeareaview.ReactSafeAreaView;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gk8 extends GuardedRunnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk8(ReactSafeAreaView reactSafeAreaView, wy4 wy4Var, qba qbaVar) {
        super(qbaVar);
        this.b = reactSafeAreaView;
        this.c = wy4Var;
    }

    @Override // com.facebook.react.bridge.GuardedRunnable
    public final void runGuarded() {
        switch (this.a) {
            case 0:
                ReactSafeAreaView reactSafeAreaView = (ReactSafeAreaView) this.b;
                UIManagerModule uIManagerModule = (UIManagerModule) reactSafeAreaView.getReactContext().a.getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    int id = reactSafeAreaView.getId();
                    wy4 wy4Var = (wy4) this.c;
                    uIManagerModule.updateInsetsPadding(id, wy4Var.b, wy4Var.a, wy4Var.d, wy4Var.c);
                }
                break;
            default:
                if (!((g3a) this.c).a) {
                    if (this.b.getId() == ((g3a) this.c).o) {
                        ReactSoftExceptionLogger.logSoftException("g3a", new IllegalViewOperationException(js1.k(new StringBuilder("Race condition in addRootView detected. Trying to set an id of ["), "] on the RootView, but that id has already been set. ", ((g3a) this.c).o)));
                    } else if (this.b.getId() != -1) {
                        xi3.h("g3a", "Trying to add RootTag to RootView that already has a tag: existing tag: [%d] new tag: [%d]", Integer.valueOf(this.b.getId()), Integer.valueOf(((g3a) this.c).o));
                        ReactSoftExceptionLogger.logSoftException("g3a", new IllegalViewOperationException("Trying to add a root view with an explicit id already set. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID before calling addRootView."));
                    }
                    this.b.setId(((g3a) this.c).o);
                    KeyEvent.Callback callback = this.b;
                    if (callback instanceof fk8) {
                        ((fk8) callback).setRootViewTag(((g3a) this.c).o);
                    }
                    g3a g3aVar = (g3a) this.c;
                    gz6 gz6Var = g3aVar.f2826i;
                    ArrayDeque arrayDeque = g3aVar.e;
                    yn6 yn6Var = ((FabricUIManager) gz6Var.b).mMountItemDispatcher;
                    yn6Var.getClass();
                    arrayDeque.getClass();
                    while (!arrayDeque.isEmpty()) {
                        Object objPoll = arrayDeque.poll();
                        if (objPoll == null) {
                            zg0.p("MountItem should not be null");
                            break;
                        } else {
                            MountItem mountItem = (MountItem) objPoll;
                            try {
                                mountItem.execute(yn6Var.a);
                            } catch (RetryableMountingLayerException e) {
                                if (mountItem instanceof gw2) {
                                    gw2 gw2Var = (gw2) mountItem;
                                    int i2 = gw2Var.a;
                                    if (i2 == 0) {
                                        gw2Var.a = i2 + 1;
                                        yn6Var.a(gw2Var);
                                    }
                                } else {
                                    kl4.i(mountItem, "dispatchExternalMountItems: mounting failed with " + e.getMessage());
                                }
                            }
                        }
                    }
                    ((g3a) this.c).b = true;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk8(g3a g3aVar, ReactContext reactContext, View view) {
        super(reactContext);
        this.c = g3aVar;
        this.b = view;
    }
}
