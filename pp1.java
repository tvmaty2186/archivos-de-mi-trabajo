package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pp1 implements op1, qp1 {
    public final /* synthetic */ int a = 0;
    public ClipData b;
    public int c;
    public int d;
    public Uri e;
    public Bundle f;

    public pp1(pp1 pp1Var) {
        ClipData clipData = pp1Var.b;
        clipData.getClass();
        this.b = clipData;
        int i2 = pp1Var.c;
        if (i2 < 0) {
            Locale locale = Locale.US;
            zg0.p("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i2 > 5) {
            Locale locale2 = Locale.US;
            zg0.p("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = i2;
        int i3 = pp1Var.d;
        if ((i3 & 1) != i3) {
            kd4.i("Requested flags 0x", Integer.toHexString(i3), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.d = i3;
        this.e = pp1Var.e;
        this.f = pp1Var.f;
    }

    @Override // defpackage.op1
    public void a(Uri uri) {
        this.e = uri;
    }

    @Override // defpackage.qp1
    public ContentInfo b() {
        return null;
    }

    @Override // defpackage.op1
    public rp1 build() {
        return new rp1(new pp1(this));
    }

    @Override // defpackage.qp1
    public ClipData c() {
        return this.b;
    }

    @Override // defpackage.op1
    public void d(int i2) {
        this.d = i2;
    }

    @Override // defpackage.qp1
    public int e() {
        return this.d;
    }

    @Override // defpackage.qp1
    public int getSource() {
        return this.c;
    }

    @Override // defpackage.op1
    public void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.a) {
            case 1:
                Uri uri = this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.b.getDescription());
                sb.append(", source=");
                int i2 = this.c;
                if (i2 == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i2 == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i2 == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i2 == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i2 != 4) {
                    strValueOf = i2 != 5 ? String.valueOf(i2) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i3 = this.d;
                sb.append((i3 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i3));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return dv9.l(sb, this.f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ pp1() {
    }
}
