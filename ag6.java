package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ag6 implements i12 {
    public static final String[] d = {"_data"};
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;

    public /* synthetic */ ag6(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.i12
    public final Class a() {
        switch (this.a) {
            case 0:
                return File.class;
            case 1:
                return ((uu0) this.c).a();
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.i12
    public final void b() {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                try {
                    ((ByteArrayInputStream) this.c).close();
                } catch (IOException unused) {
                    return;
                }
                break;
        }
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Cursor cursorQuery = ((Context) obj).getContentResolver().query((Uri) this.c, d, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    h12Var.e(new File(string));
                    return;
                }
                h12Var.f(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.c)));
                return;
            case 1:
                h12Var.e(((uu0) this.c).d((byte[]) obj));
                return;
            default:
                try {
                    ByteArrayInputStream byteArrayInputStreamD = gc1.d((String) obj);
                    this.c = byteArrayInputStreamD;
                    h12Var.e(byteArrayInputStreamD);
                    return;
                } catch (IllegalArgumentException e) {
                    h12Var.f(e);
                    return;
                }
        }
    }

    @Override // defpackage.i12
    public final void cancel() {
        int i2 = this.a;
    }

    @Override // defpackage.i12
    public final DataSource d() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return DataSource.LOCAL;
    }

    public ag6(String str, gc1 gc1Var) {
        this.a = 2;
        this.b = str;
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }
}
