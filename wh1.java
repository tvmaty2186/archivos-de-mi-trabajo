package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import com.newleaf.app.android.victor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class wh1 extends td0 implements LifecycleObserver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public vh1 f4495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public hf6 f4496i;
    public String j;
    public String k;
    public String l;
    public String m;
    public View n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public boolean s;
    public final boolean t;
    public float u;
    public float v;

    public wh1(Context context) {
        super(context, R.style.commonDialog);
        this.s = true;
        this.t = true;
        this.u = 0.0f;
        this.v = 0.0f;
        if (context instanceof ComponentActivity) {
            ((ComponentActivity) context).getLifecycle().a(this);
        }
    }

    @me7(Lifecycle$Event.ON_DESTROY)
    public void destoryDialog() {
        dismiss();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.common_dialog_common_layout);
        this.p = (TextView) findViewById(R.id.tv_title);
        this.o = (TextView) findViewById(R.id.tv_content);
        this.q = (TextView) findViewById(R.id.tv_left);
        this.r = (TextView) findViewById(R.id.tv_right);
        this.n = findViewById(R.id.iv_close);
        float f = this.u;
        if (f != 0.0f) {
            this.p.setTextSize(f);
        }
        float f2 = this.v;
        if (f2 != 0.0f) {
            this.o.setTextSize(f2);
        }
        boolean z = this.s;
        View view = this.n;
        final int i2 = 0;
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
        TextView textView = this.q;
        if (this.t) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        String str = this.m;
        if (str == null || str.length() == 0) {
            this.p.setVisibility(8);
        } else {
            this.p.setText(this.m);
        }
        goa.n(new Function0(this) { // from class: uh1
            public final /* synthetic */ wh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                wh1 wh1Var = this.b;
                switch (i3) {
                    case 0:
                        wh1Var.dismiss();
                        hf6 hf6Var = wh1Var.f4496i;
                        if (hf6Var != null) {
                            String str2 = (String) hf6Var.b;
                            Function0 function0 = (Function0) hf6Var.c;
                            lt8.a.A0("deny_click", str2);
                            function0.invoke();
                        }
                        break;
                    case 1:
                        wh1Var.dismiss();
                        break;
                    default:
                        wh1Var.dismiss();
                        vh1 vh1Var = wh1Var.f4495h;
                        if (vh1Var != null) {
                            vh1Var.a();
                        }
                        break;
                }
                return Unit.a;
            }
        }, this.q);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: uh1
            public final /* synthetic */ wh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                wh1 wh1Var = this.b;
                switch (i4) {
                    case 0:
                        wh1Var.dismiss();
                        hf6 hf6Var = wh1Var.f4496i;
                        if (hf6Var != null) {
                            String str2 = (String) hf6Var.b;
                            Function0 function0 = (Function0) hf6Var.c;
                            lt8.a.A0("deny_click", str2);
                            function0.invoke();
                        }
                        break;
                    case 1:
                        wh1Var.dismiss();
                        break;
                    default:
                        wh1Var.dismiss();
                        vh1 vh1Var = wh1Var.f4495h;
                        if (vh1Var != null) {
                            vh1Var.a();
                        }
                        break;
                }
                return Unit.a;
            }
        }, this.n);
        final int i4 = 2;
        goa.n(new Function0(this) { // from class: uh1
            public final /* synthetic */ wh1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                wh1 wh1Var = this.b;
                switch (i5) {
                    case 0:
                        wh1Var.dismiss();
                        hf6 hf6Var = wh1Var.f4496i;
                        if (hf6Var != null) {
                            String str2 = (String) hf6Var.b;
                            Function0 function0 = (Function0) hf6Var.c;
                            lt8.a.A0("deny_click", str2);
                            function0.invoke();
                        }
                        break;
                    case 1:
                        wh1Var.dismiss();
                        break;
                    default:
                        wh1Var.dismiss();
                        vh1 vh1Var = wh1Var.f4495h;
                        if (vh1Var != null) {
                            vh1Var.a();
                        }
                        break;
                }
                return Unit.a;
            }
        }, this.r);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = z69.c ? z69.a(352.0f) : z69.i() - ((z69.i() * 107) / 375);
        attributes.height = -2;
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.r != null && !TextUtils.isEmpty(this.j)) {
            this.r.setText(this.j);
        }
        if (this.q != null && !TextUtils.isEmpty(this.k)) {
            this.q.setText(this.k);
        }
        if (this.o == null || TextUtils.isEmpty(this.l)) {
            return;
        }
        this.o.setText(this.l);
    }
}
