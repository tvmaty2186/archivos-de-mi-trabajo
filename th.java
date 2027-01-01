package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class th extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f4201h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th(Context context) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f4201h = a.b(new a5(this, 1));
    }

    public static void p(String str) {
        lt8.a.I("m_custom_event", "phone_restore_membership_popup", v10.n("_action", str, "_page_name", "profile_main"));
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        int iA;
        super.onCreate(bundle);
        xi2 xi2Var = (xi2) this.f4201h.getValue();
        if (xi2Var != null) {
            final int i2 = 0;
            xi2Var.q.setOnClickListener(new View.OnClickListener(this) { // from class: sh
                public final /* synthetic */ th b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    th thVar = this.b;
                    switch (i3) {
                        case 0:
                            th.p("close");
                            thVar.dismiss();
                            break;
                        default:
                            th.p("click_other_methods");
                            int i4 = StoreActivity.E;
                            Context context = thVar.getContext();
                            context.getClass();
                            ql4.F(context, "setting", null, 0, null, null, 60);
                            thVar.dismiss();
                            break;
                    }
                }
            });
            final int i3 = 1;
            xi2Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: sh
                public final /* synthetic */ th b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    th thVar = this.b;
                    switch (i4) {
                        case 0:
                            th.p("close");
                            thVar.dismiss();
                            break;
                        default:
                            th.p("click_other_methods");
                            int i5 = StoreActivity.E;
                            Context context = thVar.getContext();
                            context.getClass();
                            ql4.F(context, "setting", null, 0, null, null, 60);
                            thVar.dismiss();
                            break;
                    }
                }
            });
        }
        Window window = getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        try {
            Context context = this.d;
            context.getClass();
            iA = z69.m((Activity) context) ? z69.a(375.0f) : -1;
        } catch (Exception unused) {
            iA = z69.a(375.0f);
        }
        attributes.width = iA;
        attributes.height = -2;
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        p("show");
    }
}
