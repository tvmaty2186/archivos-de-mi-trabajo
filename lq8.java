package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.vungle.ads.internal.protos.Sdk;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lq8 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f3592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3593i;
    public long j;
    public long k;

    public lq8(Context context) {
        super(context, R.style.commonDialog);
        this.f3592h = a.b(new nw7(this, 7));
    }

    public static String p(long j) {
        if (1 <= j && j < 100000000000L) {
            j *= 1000;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(new Date(j));
        str.getClass();
        return str;
    }

    @Override // defpackage.td0
    public final void h() {
        em2 em2Var = (em2) this.f3592h.getValue();
        if (em2Var != null) {
            m(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, em2Var.r, em2Var.q);
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.f3592h;
        em2 em2Var = (em2) lazy.getValue();
        if (em2Var != null) {
            final int i2 = 0;
            em2Var.s.setOnClickListener(new View.OnClickListener(this) { // from class: kq8
                public final /* synthetic */ lq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    lq8 lq8Var = this.b;
                    switch (i3) {
                        case 0:
                            lq8Var.dismiss();
                            break;
                        default:
                            lq8Var.dismiss();
                            break;
                    }
                }
            });
            final int i3 = 1;
            em2Var.r.setOnClickListener(new View.OnClickListener(this) { // from class: kq8
                public final /* synthetic */ lq8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    lq8 lq8Var = this.b;
                    switch (i4) {
                        case 0:
                            lq8Var.dismiss();
                            break;
                        default:
                            lq8Var.dismiss();
                            break;
                    }
                }
            });
        }
        em2 em2Var2 = (em2) lazy.getValue();
        if (em2Var2 != null) {
            m(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, em2Var2.r, em2Var2.q);
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        Pair pair;
        Pair pair2;
        String str;
        em2 em2Var;
        em2 em2Var2;
        TextView textView;
        TextView textView2;
        super.show();
        int i2 = this.f3593i;
        if (i2 != -10000) {
            switch (i2) {
                case 6400001:
                case 6400002:
                    pair2 = new Pair(getContext().getString(R.string.exchange_singtel_error_code_unavailable_title), getContext().getString(R.string.exchange_singtel_error_code_unavailable_desc));
                    break;
                case 6400003:
                    pair2 = new Pair(getContext().getString(R.string.exchange_singtel_error_code_already_title), getContext().getString(R.string.exchange_singtel_error_code_already_desc));
                    break;
                case 6400004:
                    String string = this.j != 0 ? getContext().getString(R.string.exchange_singtel_error_code_not_active_desc, p(this.j)) : getContext().getString(R.string.exchange_singtel_error_code_not_active_desc);
                    string.getClass();
                    pair = new Pair(getContext().getString(R.string.exchange_singtel_error_code_not_active_title), string);
                    break;
                case 6400005:
                    pair2 = new Pair(getContext().getString(R.string.exchange_singtel_error_code_expired_title), getContext().getString(R.string.exchange_singtel_error_code_expired_desc));
                    break;
                default:
                    pair2 = new Pair("", "");
                    break;
            }
            str = (String) pair2.component1();
            String str2 = (String) pair2.component2();
            Lazy lazy = this.f3592h;
            em2Var = (em2) lazy.getValue();
            if (em2Var != null && (textView2 = em2Var.u) != null) {
                textView2.setText(str);
            }
            em2Var2 = (em2) lazy.getValue();
            if (em2Var2 != null || (textView = em2Var2.t) == null) {
            }
            textView.setText(str2);
            return;
        }
        String string2 = this.k != 0 ? getContext().getString(R.string.exchange_singtel_activation_invalid_desc, p(this.k)) : getContext().getString(R.string.exchange_singtel_activation_invalid_desc);
        string2.getClass();
        pair = new Pair(getContext().getString(R.string.exchange_singtel_activation_invalid_title), string2);
        pair2 = pair;
        str = (String) pair2.component1();
        String str3 = (String) pair2.component2();
        Lazy lazy2 = this.f3592h;
        em2Var = (em2) lazy2.getValue();
        if (em2Var != null) {
            textView2.setText(str);
        }
        em2Var2 = (em2) lazy2.getValue();
        if (em2Var2 != null) {
        }
    }
}
