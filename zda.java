package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.facebook.g;
import com.facebook.internal.g1;
import com.facebook.internal.t0;
import com.facebook.j0;
import com.facebook.o0;
import com.facebook.q0;
import com.facebook.s0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;
import kotlin.text.Charsets;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class zda implements o0 {
    public boolean a;
    public boolean b;
    public Object c;
    public Object d;

    public zda(FilterOutputStream filterOutputStream, t0 t0Var, boolean z) {
        this.c = filterOutputStream;
        this.d = t0Var;
        this.a = true;
        this.b = z;
    }

    @Override // com.facebook.o0
    public void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        d(str, null, null);
        g("%s", str2);
        i();
        ((t0) this.d).a();
    }

    public void b() {
        this.c = null;
        this.b = false;
        this.d = null;
        this.a = false;
    }

    public void c(String str, Object... objArr) throws IOException {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        if (this.b) {
            Locale locale = Locale.US;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String strEncode = URLEncoder.encode(String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), C.UTF8_NAME);
            strEncode.getClass();
            byte[] bytes = strEncode.getBytes(Charsets.UTF_8);
            bytes.getClass();
            filterOutputStream.write(bytes);
            return;
        }
        if (this.a) {
            Charset charset = Charsets.UTF_8;
            byte[] bytes2 = "--".getBytes(charset);
            bytes2.getClass();
            filterOutputStream.write(bytes2);
            byte[] bytes3 = q0.j.getBytes(charset);
            bytes3.getClass();
            filterOutputStream.write(bytes3);
            byte[] bytes4 = "\r\n".getBytes(charset);
            bytes4.getClass();
            filterOutputStream.write(bytes4);
            this.a = false;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
        byte[] bytes5 = String.format(str, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)).getBytes(Charsets.UTF_8);
        bytes5.getClass();
        filterOutputStream.write(bytes5);
    }

    public void d(String str, String str2, String str3) throws IOException {
        if (this.b) {
            FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
            byte[] bytes = String.format("%s=", Arrays.copyOf(new Object[]{str}, 1)).getBytes(Charsets.UTF_8);
            bytes.getClass();
            filterOutputStream.write(bytes);
            return;
        }
        c("Content-Disposition: form-data; name=\"%s\"", str);
        if (str2 != null) {
            c("; filename=\"%s\"", str2);
        }
        g("", new Object[0]);
        if (str3 != null) {
            g("%s: %s", "Content-Type", str3);
        }
        g("", new Object[0]);
    }

    public void e(Uri uri, String str, String str2) throws Throwable {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        str.getClass();
        uri.getClass();
        if (str2 == null) {
            str2 = "content/unknown";
        }
        d(str, str, str2);
        int iJ = g1.j(j0.a().getContentResolver().openInputStream(uri), filterOutputStream);
        g("", new Object[0]);
        i();
        t0 t0Var = (t0) this.d;
        String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iJ)}, 1));
        t0Var.a();
    }

    public void f(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws Throwable {
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        str.getClass();
        parcelFileDescriptor.getClass();
        if (str2 == null) {
            str2 = "content/unknown";
        }
        d(str, str, str2);
        int iJ = g1.j(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), filterOutputStream);
        g("", new Object[0]);
        i();
        t0 t0Var = (t0) this.d;
        String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(iJ)}, 1));
        t0Var.a();
    }

    public void g(String str, Object... objArr) throws IOException {
        c(str, Arrays.copyOf(objArr, objArr.length));
        if (this.b) {
            return;
        }
        c("\r\n", new Object[0]);
    }

    public void h(String str, Object obj, q0 q0Var) {
        t0 t0Var = (t0) this.d;
        str.getClass();
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        String str2 = q0.j;
        if (g.n(obj)) {
            a(str, g.b(obj));
            return;
        }
        if (obj instanceof Bitmap) {
            d(str, str, "image/png");
            ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 100, filterOutputStream);
            g("", new Object[0]);
            i();
            t0Var.a();
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            d(str, str, "content/unknown");
            filterOutputStream.write(bArr);
            g("", new Object[0]);
            i();
            String.format(Locale.ROOT, "<Data: %d>", Arrays.copyOf(new Object[]{Integer.valueOf(bArr.length)}, 1));
            t0Var.a();
            return;
        }
        if (obj instanceof Uri) {
            e((Uri) obj, str, null);
            return;
        }
        if (obj instanceof ParcelFileDescriptor) {
            f(str, (ParcelFileDescriptor) obj, null);
            return;
        }
        if (!(obj instanceof GraphRequest$ParcelableResourceWithMimeType)) {
            zg0.p("value is not a supported type.");
            return;
        }
        GraphRequest$ParcelableResourceWithMimeType graphRequest$ParcelableResourceWithMimeType = (GraphRequest$ParcelableResourceWithMimeType) obj;
        Parcelable resource = graphRequest$ParcelableResourceWithMimeType.getResource();
        String mimeType = graphRequest$ParcelableResourceWithMimeType.getMimeType();
        if (resource instanceof ParcelFileDescriptor) {
            f(str, (ParcelFileDescriptor) resource, mimeType);
        } else if (resource instanceof Uri) {
            e((Uri) resource, str, mimeType);
        } else {
            zg0.p("value is not a supported type.");
        }
    }

    public void i() throws IOException {
        if (!this.b) {
            g("--%s", q0.j);
            return;
        }
        FilterOutputStream filterOutputStream = (FilterOutputStream) this.c;
        byte[] bytes = "&".getBytes(Charsets.UTF_8);
        bytes.getClass();
        filterOutputStream.write(bytes);
    }

    public void j(JSONArray jSONArray, s0 s0Var) {
        s0Var.getClass();
        String string = jSONArray.toString();
        string.getClass();
        a("batch", string);
    }

    public zda() {
    }
}
