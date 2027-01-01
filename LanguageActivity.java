package com.newleaf.app.android.victor.profile.language;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseActivity;
import com.newleaf.app.android.victor.bean.UserSysConfigInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.profile.language.LanguageActivity;
import defpackage.f8;
import defpackage.h63;
import defpackage.r32;
import defpackage.uw4;
import defpackage.w17;
import defpackage.w34;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/profile/language/LanguageActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseActivity;", "Lf8;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LanguageActivity extends BaseActivity<f8> {
    public static final /* synthetic */ int F = 0;
    public String E;

    public LanguageActivity() {
        super(true);
    }

    public static int H(String str, String str2) {
        return TextUtils.equals(str, str2) ? R.drawable.check_selected2 : R.drawable.check_unselecte2;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final int C() {
        return R.layout.activity_language;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void D() {
        this.E = r32.s();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:96:0x0143  */
    @Override // com.newleaf.app.android.victor.base.mvvm.BaseActivity
    public final void E() {
        TextView textView;
        f8 f8Var = (f8) B();
        switch (r32.s()) {
            case "ar":
                textView = f8Var.N;
                break;
            case "bg":
                textView = f8Var.O;
                break;
            case "cs":
                textView = f8Var.Q;
                break;
            case "de":
                textView = f8Var.R;
                break;
            case "es":
                textView = f8Var.e0;
                break;
            case "fr":
                textView = f8Var.U;
                break;
            case "hi":
                textView = f8Var.V;
                break;
            case "id":
            case "in":
                textView = f8Var.W;
                break;
            case "it":
                textView = f8Var.X;
                break;
            case "ja":
                textView = f8Var.Y;
                break;
            case "ko":
                textView = f8Var.Z;
                break;
            case "pl":
                textView = f8Var.a0;
                break;
            case "pt":
                textView = f8Var.b0;
                break;
            case "ro":
                textView = f8Var.c0;
                break;
            case "ru":
                textView = f8Var.d0;
                break;
            case "th":
                textView = f8Var.f0;
                break;
            case "tr":
                textView = f8Var.g0;
                break;
            case "vi":
                textView = f8Var.i0;
                break;
            case "zh":
                textView = f8Var.P;
                break;
            case "fil":
                textView = f8Var.T;
                break;
            case "zh-HK":
            case "zh-MO":
            case "zh-TW":
                textView = f8Var.h0;
                break;
            default:
                textView = f8Var.S;
                break;
        }
        textView.getClass();
        final int i2 = 3;
        w34.L(textView, R.drawable.check_selected2, 3);
        f8 f8Var2 = (f8) B();
        View view = f8Var2.j0;
        ConstraintLayout constraintLayout = f8Var2.s;
        uw4 uw4Var = f8Var2.M;
        final int i3 = 4;
        uw4Var.r.setVisibility(4);
        uw4Var.v.setText(getString(R.string.language));
        final int i4 = 10;
        uw4Var.q.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i5 = i4;
                LanguageActivity languageActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i7 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i8 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i9 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i10 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i11 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i16 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i17 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i5 = 2;
        f8Var2.v.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i6 = i5;
                LanguageActivity languageActivity = this.b;
                switch (i6) {
                    case 0:
                        int i7 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i8 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i9 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i10 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i11 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i17 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i18 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i6 = 6;
        f8Var2.H.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i7 = i6;
                LanguageActivity languageActivity = this.b;
                switch (i7) {
                    case 0:
                        int i8 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i9 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i10 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i11 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i18 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i19 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i7 = 7;
        f8Var2.E.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i8 = i7;
                LanguageActivity languageActivity = this.b;
                switch (i8) {
                    case 0:
                        int i9 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i10 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i11 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i19 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i110 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i8 = 8;
        f8Var2.I.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i9 = i8;
                LanguageActivity languageActivity = this.b;
                switch (i9) {
                    case 0:
                        int i10 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i11 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i110 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i111 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i9 = 9;
        f8Var2.z.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i10 = i9;
                LanguageActivity languageActivity = this.b;
                switch (i10) {
                    case 0:
                        int i11 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i10 = 11;
        f8Var2.u.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i11 = i10;
                LanguageActivity languageActivity = this.b;
                switch (i11) {
                    case 0:
                        int i12 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i112 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i113 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i11 = 12;
        f8Var2.x.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i12 = i11;
                LanguageActivity languageActivity = this.b;
                switch (i12) {
                    case 0:
                        int i13 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i113 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i114 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i12 = 13;
        f8Var2.y.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i13 = i12;
                LanguageActivity languageActivity = this.b;
                switch (i13) {
                    case 0:
                        int i14 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i114 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i115 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i13 = 14;
        f8Var2.J.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i14 = i13;
                LanguageActivity languageActivity = this.b;
                switch (i14) {
                    case 0:
                        int i15 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i115 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i116 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i14 = 15;
        f8Var2.w.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i15 = i14;
                LanguageActivity languageActivity = this.b;
                switch (i15) {
                    case 0:
                        int i16 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i116 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i117 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i15 = 16;
        f8Var2.B.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i16 = i15;
                LanguageActivity languageActivity = this.b;
                switch (i16) {
                    case 0:
                        int i17 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i117 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i118 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i16 = 17;
        f8Var2.C.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i17 = i16;
                LanguageActivity languageActivity = this.b;
                switch (i17) {
                    case 0:
                        int i18 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i118 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i119 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1111 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i17 = 18;
        f8Var2.G.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i18 = i17;
                LanguageActivity languageActivity = this.b;
                switch (i18) {
                    case 0:
                        int i19 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i119 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1111 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i18 = 19;
        f8Var2.K.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i19 = i18;
                LanguageActivity languageActivity = this.b;
                switch (i19) {
                    case 0:
                        int i110 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1110 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1111 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i19 = 20;
        f8Var2.q.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i19;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i20 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i20 = 21;
        f8Var2.D.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i20;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i21 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i21 = 22;
        f8Var2.A.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i21;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i22 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i210 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i22 = 0;
        f8Var2.F.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i22;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i23 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i210 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i211 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        final int i23 = 1;
        f8Var2.t.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i23;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i210 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i211 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i212 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        f8Var2.r.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i2;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i210 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i211 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i212 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        f8Var2.L.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i3;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i24 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i210 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i211 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i212 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
        UserSysConfigInfo userSysConfigInfoT = k.k.t();
        if (userSysConfigInfoT == null || userSysConfigInfoT.isAllowUser() != 1) {
            constraintLayout.getClass();
            constraintLayout.setVisibility(8);
            view.getClass();
            view.setVisibility(8);
            return;
        }
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        view.getClass();
        view.setVisibility(0);
        final int i24 = 5;
        constraintLayout.setOnClickListener(new View.OnClickListener(this) { // from class: tn5
            public final /* synthetic */ LanguageActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i110 = i24;
                LanguageActivity languageActivity = this.b;
                switch (i110) {
                    case 0:
                        int i111 = LanguageActivity.F;
                        languageActivity.I("ro");
                        break;
                    case 1:
                        int i112 = LanguageActivity.F;
                        languageActivity.I("cs");
                        break;
                    case 2:
                        int i113 = LanguageActivity.F;
                        languageActivity.I("en");
                        break;
                    case 3:
                        int i114 = LanguageActivity.F;
                        languageActivity.I("bg");
                        break;
                    case 4:
                        int i115 = LanguageActivity.F;
                        languageActivity.I("vi");
                        break;
                    case 5:
                        int i116 = LanguageActivity.F;
                        languageActivity.I("zh");
                        break;
                    case 6:
                        int i117 = LanguageActivity.F;
                        languageActivity.I("es");
                        break;
                    case 7:
                        int i118 = LanguageActivity.F;
                        languageActivity.I("pt");
                        break;
                    case 8:
                        int i119 = LanguageActivity.F;
                        languageActivity.I("th");
                        break;
                    case 9:
                        int i1110 = LanguageActivity.F;
                        languageActivity.I("in");
                        break;
                    case 10:
                        int i1111 = LanguageActivity.F;
                        languageActivity.finish();
                        break;
                    case 11:
                        int i1112 = LanguageActivity.F;
                        languageActivity.I(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR);
                        break;
                    case 12:
                        int i1113 = LanguageActivity.F;
                        languageActivity.I("fr");
                        break;
                    case 13:
                        int i1114 = LanguageActivity.F;
                        languageActivity.I("hi");
                        break;
                    case 14:
                        int i25 = LanguageActivity.F;
                        languageActivity.I("tr");
                        break;
                    case 15:
                        int i26 = LanguageActivity.F;
                        languageActivity.I("fil");
                        break;
                    case 16:
                        int i27 = LanguageActivity.F;
                        languageActivity.I("ja");
                        break;
                    case 17:
                        int i28 = LanguageActivity.F;
                        languageActivity.I("ko");
                        break;
                    case 18:
                        int i29 = LanguageActivity.F;
                        languageActivity.I("ru");
                        break;
                    case 19:
                        int i210 = LanguageActivity.F;
                        languageActivity.I("zh-TW");
                        break;
                    case 20:
                        int i211 = LanguageActivity.F;
                        languageActivity.I("ar");
                        break;
                    case 21:
                        int i212 = LanguageActivity.F;
                        languageActivity.I("pl");
                        break;
                    default:
                        int i213 = LanguageActivity.F;
                        languageActivity.I("it");
                        break;
                }
            }
        });
    }

    public final void I(String str) {
        if (TextUtils.equals(this.E, str)) {
            return;
        }
        new w17(this, new h63(15, this, str)).show();
    }
}
