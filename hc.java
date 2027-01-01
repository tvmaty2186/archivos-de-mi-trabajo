package defpackage;

import android.os.SystemClock;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hc {
    public final ds5 a;
    public gc b;

    public hc(ds5 ds5Var) {
        ds5Var.getClass();
        this.a = ds5Var;
    }

    public final void a() {
        bt1 bt1Var;
        if (this.b != null) {
            ab6 ab6Var = ct1.a;
            if (ab6Var.B().containsKey(1000)) {
                bt1Var = (bt1) js1.g(1000, ab6Var.B());
            } else {
                bt1Var = new bt1(1000);
                ab6Var.B().put(1000, bt1Var);
            }
            gc gcVar = this.b;
            gcVar.getClass();
            bt1Var.d(gcVar);
            this.b = null;
        }
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [gc] */
    public final boolean b(final AdvUnlockEntity advUnlockEntity, final AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        String str;
        bt1 bt1Var;
        appCompatTextView.getClass();
        appCompatTextView2.getClass();
        String btn_subtitle = advUnlockEntity.getBtn_subtitle();
        if (btn_subtitle == null || btn_subtitle.length() == 0) {
            try {
                r34.H(appCompatTextView, goa.e(8.0f), goa.e(16.0f));
            } catch (Exception e) {
                yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e);
            }
            appCompatTextView2.setVisibility(8);
        } else {
            try {
                r34.H(appCompatTextView, goa.e(8.0f), goa.e(14.0f));
            } catch (Exception e2) {
                yz0.p("UnlockUIHelper.setTextViewAutoSize error=", e2);
            }
            appCompatTextView2.setVisibility(0);
            String btn_subtitle2 = advUnlockEntity.getBtn_subtitle();
            if (btn_subtitle2 == null) {
                btn_subtitle2 = "";
            }
            if (StringsKt.M(btn_subtitle2, "-F_P-", false)) {
                btn_subtitle2 = d.u(btn_subtitle2, "-F_P-", String.valueOf(advUnlockEntity.getAdv_used_times()), false);
            }
            if (StringsKt.M(btn_subtitle2, "-S_P-", false)) {
                btn_subtitle2 = d.u(btn_subtitle2, "-S_P-", String.valueOf(advUnlockEntity.getAdv_limit_times()), false);
            }
            appCompatTextView2.setText(btn_subtitle2);
        }
        if (advUnlockEntity.getAdv_used_times() < advUnlockEntity.getAdv_limit_times()) {
            String btn_title = advUnlockEntity.getBtn_title();
            str = btn_title != null ? btn_title : "";
            if (StringsKt.M(str, "-F_P-", false)) {
                appCompatTextView.setText(d.u(str, "-F_P-", String.valueOf(advUnlockEntity.getRequire_watch()), false));
            } else {
                appCompatTextView.setText(str);
            }
            return false;
        }
        String btn_title2 = advUnlockEntity.getBtn_title();
        str = btn_title2 != null ? btn_title2 : "";
        if (!StringsKt.M(str, "-D_P-", false)) {
            appCompatTextView.setText(str);
            return true;
        }
        String strU = d.u(str, "-D_P-", mq5.f(0L), false);
        lb0.L(appCompatTextView, strU);
        appCompatTextView.setText(strU);
        a();
        this.b = new jc7() { // from class: gc
            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                ((Integer) obj).getClass();
                AdvUnlockEntity advUnlockEntity2 = advUnlockEntity;
                long count_down = ((long) advUnlockEntity2.getCount_down()) - ((SystemClock.elapsedRealtime() - advUnlockEntity2.getRequestLocalTime()) / 1000);
                String btn_title3 = advUnlockEntity2.getBtn_title();
                if (btn_title3 == null) {
                    btn_title3 = "";
                }
                boolean zM = StringsKt.M(btn_title3, "-D_P-", false);
                TextView textView = appCompatTextView;
                if (zM) {
                    textView.setText(d.u(btn_title3, "-D_P-", mq5.f(count_down), false));
                } else {
                    textView.setText(btn_title3);
                }
                if (count_down <= 0) {
                    this.a();
                }
            }
        };
        ab6 ab6Var = ct1.a;
        if (ab6Var.B().containsKey(1000)) {
            Object obj = ab6Var.B().get(1000);
            obj.getClass();
            bt1Var = (bt1) obj;
        } else {
            bt1Var = new bt1(1000);
            ab6Var.B().put(1000, bt1Var);
        }
        gc gcVar = this.b;
        gcVar.getClass();
        bt1Var.c(this.a, gcVar);
        return true;
    }
}
