package defpackage;

import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.newleaf.app.android.victor.player.realPlayer.PreloadResult;
import com.newleaf.app.android.victor.player.realPlayer.b;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import io.bidmachine.AdResponse;
import io.bidmachine.AdResponseAdProcessCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ie implements kq5, x58, kv5, jv5, ud7, w4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ie(int i2, AdResponse adResponse) {
        this.a = 0;
        this.b = i2;
        this.c = adResponse;
    }

    @Override // defpackage.x58
    public void c(PreloadResult preloadResult) {
        ((b) this.c).e.put(Integer.valueOf(this.b), preloadResult);
    }

    @Override // defpackage.kq5
    public Object get() {
        return AdResponseAdProcessCallback.processViewabilityEvent$lambda$25(this.b, (AdResponse) this.c);
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        ((SideSheetBehavior) this.c).w(this.b);
        return true;
    }

    @Override // defpackage.kv5
    public void invoke(Object obj) {
        switch (this.a) {
            case 2:
                ((pu7) obj).D((td6) this.c, this.b);
                break;
            case 3:
                lda ldaVar = ((xt7) this.c).a;
                ((ou7) obj).b(this.b);
                break;
            default:
                ((ou7) obj).A((ud6) this.c, this.b);
                break;
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        RedeemCodeActivity redeemCodeActivity = (RedeemCodeActivity) this.c;
        int i2 = RedeemCodeActivity.H;
        view.getClass();
        itb itbVar = ktbVar.a;
        int i3 = itbVar.f(8).d - itbVar.f(7).d;
        if (i3 < 0) {
            i3 = 0;
        }
        NestedScrollView nestedScrollView = ((u9) redeemCodeActivity.C()).s;
        nestedScrollView.getClass();
        nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), nestedScrollView.getPaddingTop(), nestedScrollView.getPaddingRight(), this.b + i3);
        if (i3 > 0 && ((u9) redeemCodeActivity.C()).r.hasFocus()) {
            NestedScrollView nestedScrollView2 = ((u9) redeemCodeActivity.C()).s;
            nestedScrollView2.getClass();
            nestedScrollView2.addOnLayoutChangeListener(new qh(redeemCodeActivity, 13));
        }
        return ktbVar;
    }

    public /* synthetic */ ie(Object obj, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.b = i2;
    }
}
