package com.newleaf.app.android.victor.player.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.dialog.PlayerQualityDialog;
import defpackage.cd1;
import defpackage.goa;
import defpackage.gv7;
import defpackage.ji1;
import defpackage.ks6;
import defpackage.l25;
import defpackage.lt8;
import defpackage.ofa;
import defpackage.pl2;
import defpackage.r55;
import defpackage.rea;
import defpackage.rv;
import defpackage.u8b;
import defpackage.w34;
import defpackage.x57;
import defpackage.z69;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/PlayerQualityDialog;", "Lcom/newleaf/app/android/victor/base/mvvm/BottomSheetVMDialogFragment;", "Lpl2;", "Lx57;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerQualityDialog extends BottomSheetVMDialogFragment<pl2, x57> {
    public gv7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r55 f2189h;
    public float j;
    public boolean l;
    public int m;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f2190i = cd1.i(Float.valueOf(540.0f), Float.valueOf(720.0f), Float.valueOf(1080.0f));
    public int k = 720;

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int m() {
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        r55 r55Var = this.f2189h;
        if (r55Var != null) {
            r55Var.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setDimAmount(0.0f);
        if (this.m == 1) {
            u8b.l(window);
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final int s() {
        return R.layout.dialog_player_quality;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void t() {
        l();
        rv.Y(this, new ks6(this, 25));
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void u() {
        TextView textView = ((pl2) o()).P;
        textView.getClass();
        final int i2 = 1;
        w34.P(textView, null);
        TextView textView2 = ((pl2) o()).J;
        textView2.getClass();
        w34.P(textView2, null);
        TextView textView3 = ((pl2) o()).O;
        textView3.getClass();
        w34.P(textView3, null);
        TextView textView4 = ((pl2) o()).N;
        textView4.getClass();
        w34.P(textView4, null);
        TextView textView5 = ((pl2) o()).Q;
        textView5.getClass();
        w34.P(textView5, 1);
        TextView textView6 = ((pl2) o()).X;
        textView6.getClass();
        w34.P(textView6, 1);
        if (k.k.q()) {
            LinearLayout linearLayout = ((pl2) o()).z;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        final int i3 = 0;
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(ji1.g(R.color.color_white8));
        gradientDrawable.setSize(-1, z69.a(0.5f));
        ((pl2) o()).q.setDividerDrawable(new InsetDrawable((Drawable) gradientDrawable, z69.a(16.0f), 0, z69.a(16.0f), 0));
        final int i4 = 2;
        ((pl2) o()).q.setShowDividers(2);
        goa.n(new l25(this, 22), ((pl2) o()).r);
        Iterator it = this.f2190i.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            if (fFloatValue == 360.0f) {
                ((pl2) o()).E.setVisibility(0);
            } else if (fFloatValue == 540.0f) {
                ((pl2) o()).G.setVisibility(0);
            } else if (fFloatValue == 720.0f) {
                ((pl2) o()).H.setVisibility(0);
            } else if (fFloatValue == 1080.0f) {
                ((pl2) o()).C.setVisibility(0);
                ((pl2) o()).z.setPadding(ji1.x() ? 0 : z69.a(8.0f), 0, ji1.x() ? z69.a(8.0f) : 0, 0);
                if (this.l) {
                    ((pl2) o()).R.setVisibility(0);
                }
                lt8.a.j1("appEntry_show", "clarity_panel", null);
            } else if (fFloatValue == 1440.0f) {
                ((pl2) o()).D.setVisibility(0);
                ((pl2) o()).A.setPadding(ji1.x() ? 0 : z69.a(8.0f), 0, ji1.x() ? z69.a(8.0f) : 0, 0);
                if (this.l) {
                    ((pl2) o()).S.setVisibility(0);
                }
            } else if (fFloatValue == 2160.0f) {
                ((pl2) o()).F.setVisibility(0);
                ((pl2) o()).B.setPadding(ji1.x() ? 0 : z69.a(8.0f), 0, ji1.x() ? z69.a(8.0f) : 0, 0);
                if (this.l) {
                    ((pl2) o()).T.setVisibility(0);
                }
            }
        }
        float f = this.j;
        if (f == 0.0f) {
            ((pl2) o()).y.setVisibility(0);
            ((pl2) o()).P.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            ((pl2) o()).P.setText(ji1.o(R.string.auto) + "(" + this.k + "p)");
            TextView textView7 = ((pl2) o()).P;
            textView7.getClass();
            w34.N(textView7, null);
        } else if (f == 360.0f) {
            ((pl2) o()).u.setVisibility(0);
            ((pl2) o()).L.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            TextView textView8 = ((pl2) o()).L;
            textView8.getClass();
            w34.N(textView8, null);
        } else if (f == 540.0f) {
            ((pl2) o()).w.setVisibility(0);
            ((pl2) o()).N.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            TextView textView9 = ((pl2) o()).N;
            textView9.getClass();
            w34.N(textView9, null);
        } else if (f == 720.0f) {
            ((pl2) o()).x.setVisibility(0);
            ((pl2) o()).O.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            TextView textView10 = ((pl2) o()).O;
            textView10.getClass();
            w34.N(textView10, null);
        } else if (f == 1080.0f) {
            ((pl2) o()).s.setVisibility(0);
            ((pl2) o()).J.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            TextView textView11 = ((pl2) o()).J;
            textView11.getClass();
            w34.N(textView11, null);
        } else if (f == 1440.0f) {
            ((pl2) o()).t.setVisibility(0);
            ((pl2) o()).K.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            TextView textView12 = ((pl2) o()).K;
            textView12.getClass();
            w34.N(textView12, null);
        } else if (f == 2160.0f) {
            ((pl2) o()).v.setVisibility(0);
            ((pl2) o()).M.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            TextView textView13 = ((pl2) o()).M;
            textView13.getClass();
            w34.N(textView13, null);
        }
        ((pl2) o()).I.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i3;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i5) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
        ((pl2) o()).E.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i2;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i5) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
        ((pl2) o()).G.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i4;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i5) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
        final int i5 = 3;
        ((pl2) o()).H.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = i5;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i6) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
        final int i6 = 4;
        ((pl2) o()).C.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i7) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
        final int i7 = 5;
        ((pl2) o()).D.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = i7;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i8) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
        final int i8 = 6;
        ((pl2) o()).F.setOnClickListener(new View.OnClickListener(this) { // from class: ry7
            public final /* synthetic */ PlayerQualityDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = i8;
                PlayerQualityDialog playerQualityDialog = this.b;
                switch (i9) {
                    case 0:
                        playerQualityDialog.y(0.0f);
                        break;
                    case 1:
                        playerQualityDialog.y(360.0f);
                        break;
                    case 2:
                        playerQualityDialog.y(540.0f);
                        break;
                    case 3:
                        playerQualityDialog.y(720.0f);
                        break;
                    case 4:
                        playerQualityDialog.y(1080.0f);
                        break;
                    case 5:
                        playerQualityDialog.y(1440.0f);
                        break;
                    default:
                        playerQualityDialog.y(2160.0f);
                        break;
                }
            }
        });
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final Class v() {
        return x57.class;
    }

    public final void y(float f) {
        rv.S("VideoPlay", "onClick   mCurOption=" + f);
        if (!ji1.w(AppConfig.INSTANCE.getApplication())) {
            rea.j(ji1.o(R.string.common_load_fail_network_error));
            return;
        }
        if (this.j == f) {
            return;
        }
        gv7 gv7Var = this.g;
        if (gv7Var != null) {
            gv7Var.invoke(Float.valueOf(f));
        }
        if (!ofa.A((int) f) || ofa.w() || this.l) {
            dismiss();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BottomSheetVMDialogFragment
    public final void w() {
    }
}
