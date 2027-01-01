package defpackage;

import android.animation.ValueAnimator;
import android.app.Service;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ara implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ int b;
    public /* synthetic */ Object c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;

    public ara(UgcSelectedPanelView ugcSelectedPanelView, int i2, UgcSelectedPanelView ugcSelectedPanelView2, Float f) {
        this.a = 0;
        this.c = ugcSelectedPanelView;
        this.b = i2;
        this.d = ugcSelectedPanelView2;
        this.e = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i2 = this.b;
                UgcSelectedPanelView ugcSelectedPanelView = (UgcSelectedPanelView) this.d;
                if (i2 == ugcSelectedPanelView.B) {
                    ugcSelectedPanelView.A = null;
                    if (ugcSelectedPanelView.x) {
                        if (!ugcSelectedPanelView.isAttachedToWindow()) {
                            ugcSelectedPanelView.y = false;
                        } else {
                            float panelHiddenTranslation = ugcSelectedPanelView.getPanelHiddenTranslation();
                            Float f = (Float) this.e;
                            float fC = f != null ? jg8.c(f.floatValue(), 0.0f, panelHiddenTranslation) : panelHiddenTranslation;
                            if (fC > 0.0f) {
                                ugcSelectedPanelView.setTranslationY(fC);
                                float fC2 = jg8.c(fC / panelHiddenTranslation, 0.0f, 1.0f);
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fC, 0.0f);
                                long jD = m96.d(240.0f * fC2);
                                if (jD < 1) {
                                    jD = 1;
                                }
                                valueAnimatorOfFloat.setDuration(jD);
                                valueAnimatorOfFloat.setInterpolator(ugcSelectedPanelView.D);
                                valueAnimatorOfFloat.addUpdateListener(new lg(ugcSelectedPanelView, 24));
                                valueAnimatorOfFloat.addListener(new i5(ugcSelectedPanelView, 20));
                                ugcSelectedPanelView.z = valueAnimatorOfFloat;
                                valueAnimatorOfFloat.start();
                            } else {
                                ugcSelectedPanelView.setTranslationY(0.0f);
                                ugcSelectedPanelView.u(0);
                                ugcSelectedPanelView.y = false;
                                Function1 function1 = ugcSelectedPanelView.onPanelHeightChanged;
                                if (function1 != null) {
                                    function1.invoke(Integer.valueOf(ugcSelectedPanelView.getHeight()));
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap = ((eac) ((x9c) this.c).c).c;
                String str = (String) this.d;
                tac tacVar = (tac) concurrentHashMap.remove(str);
                if (tacVar != null) {
                    String str2 = (String) this.e;
                    int i3 = this.b;
                    Bundle bundle = new Bundle();
                    bundle.putString("targetPackage", str);
                    bundle.putInt(ErrorResponseData.JSON_ERROR_CODE, i3);
                    bundle.putString(ErrorResponseData.JSON_ERROR_MESSAGE, str2);
                    tacVar.b.onError(bundle);
                    break;
                }
                break;
            case 2:
                qza qzaVar = (qza) this.c;
                int i4 = this.b;
                odc odcVar = (odc) this.d;
                Intent intent = (Intent) this.e;
                ComponentCallbacks2 componentCallbacks2 = (Service) qzaVar.a;
                if (((lgc) componentCallbacks2).zza(i4)) {
                    odcVar.o.b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i4));
                    qzaVar.c().o.a("Completed wakeful intent.");
                    ((lgc) componentCallbacks2).a(intent);
                }
                break;
            default:
                eac eacVar = (eac) this.c;
                String str3 = (String) this.d;
                int i5 = this.b;
                Runnable runnable = (Runnable) this.e;
                tac tacVar2 = (tac) eacVar.c.get(str3);
                if (tacVar2 != null && tacVar2.a(i5) && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ara(Object obj, String str, int i2, Object obj2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = str;
        this.b = i2;
        this.e = obj2;
    }
}
