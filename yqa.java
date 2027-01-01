package defpackage;

import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectedPanelView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class yqa implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcSelectedPanelView b;

    public /* synthetic */ yqa(UgcSelectedPanelView ugcSelectedPanelView, int i2) {
        this.a = i2;
        this.b = ugcSelectedPanelView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1;
        int i2 = this.a;
        UgcSelectedPanelView ugcSelectedPanelView = this.b;
        switch (i2) {
            case 0:
                if (ugcSelectedPanelView.x && !ugcSelectedPanelView.y && ugcSelectedPanelView.isAttachedToWindow() && (function1 = ugcSelectedPanelView.w) != null) {
                    function1.invoke(Integer.valueOf(ugcSelectedPanelView.getHeight()));
                    break;
                }
                break;
            default:
                if (!ugcSelectedPanelView.x) {
                    ugcSelectedPanelView.y = false;
                    ugcSelectedPanelView.setVisibility(8);
                    Function1 function2 = ugcSelectedPanelView.w;
                    if (function2 != null) {
                        function2.invoke(0);
                    }
                }
                break;
        }
    }
}
