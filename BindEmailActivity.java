package com.newleaf.app.android.victor.rewards;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.util.e;
import defpackage.fb;
import defpackage.goa;
import defpackage.p6;
import defpackage.ql0;
import defpackage.rl0;
import defpackage.xi1;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/BindEmailActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lp6;", "Lcom/newleaf/app/android/victor/rewards/a;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BindEmailActivity extends BaseVMActivity<p6, a> {
    public static final /* synthetic */ int G = 0;
    public final Lazy E;
    public boolean F;

    public BindEmailActivity() {
        super(0);
        this.E = kotlin.a.b(new ql0(this, 0));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_bind_email;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        if (getIntent().getBooleanExtra("data", false)) {
            ConstraintLayout constraintLayout = ((p6) C()).r;
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            ConstraintLayout constraintLayout2 = ((p6) C()).q;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(0);
            ((p6) C()).B.setText(getIntent().getStringExtra("email"));
        } else {
            ConstraintLayout constraintLayout3 = ((p6) C()).r;
            constraintLayout3.getClass();
            constraintLayout3.setVisibility(0);
            ConstraintLayout constraintLayout4 = ((p6) C()).q;
            constraintLayout4.getClass();
            constraintLayout4.setVisibility(8);
            e.c(((p6) C()).s);
        }
        EditText editText = ((p6) C()).s;
        editText.getClass();
        goa.a(editText, new rl0(this, 2));
        goa.n(new ql0(this, 4), ((p6) C()).D);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        ((p6) C()).d.setBackground(new xi1(1));
        ((p6) C()).w.getClass();
        ((p6) C()).z.getClass();
        ((p6) C()).s.getClass();
        goa.n(new ql0(this, 1), ((p6) C()).t);
        goa.n(new ql0(this, 2), ((p6) C()).C);
        goa.n(new ql0(this, 3), ((p6) C()).A);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return a.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        ((a) D()).g.observe(this, new fb(7, new rl0(this, 0)));
        ((a) D()).f2317h.observe(this, new fb(7, new rl0(this, 1)));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View currentFocus;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0 && (currentFocus = getCurrentFocus()) != null && (currentFocus instanceof EditText)) {
            int[] iArr = {0, 0};
            currentFocus.getLocationInWindow(iArr);
            int i2 = iArr[0];
            int i3 = iArr[1];
            int height = currentFocus.getHeight() + i3;
            int width = currentFocus.getWidth() + i2;
            if ((motionEvent.getRawX() <= i2 || motionEvent.getRawX() >= width || motionEvent.getRawY() <= i3 || motionEvent.getRawY() >= height) && e.b(this)) {
                View currentFocus2 = getCurrentFocus();
                if (currentFocus2 == null) {
                    View decorView = getWindow().getDecorView();
                    View viewFindViewWithTag = decorView.findViewWithTag("keyboardTagView");
                    if (viewFindViewWithTag == null) {
                        viewFindViewWithTag = new EditText(this);
                        viewFindViewWithTag.setTag("keyboardTagView");
                        ((ViewGroup) decorView).addView(viewFindViewWithTag, 0, 0);
                    }
                    currentFocus2 = viewFindViewWithTag;
                    currentFocus2.requestFocus();
                }
                e.a(currentFocus2);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public final void finish() {
        if (this.F) {
            setResult(AppConstants.EMAIL_BIND_ACTIVITY_RESULT_CODE);
        }
        super.finish();
    }
}
