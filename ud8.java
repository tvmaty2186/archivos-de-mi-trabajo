package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ud8 implements i12 {
    public static final String[] k = {"_data"};
    public final Context a;
    public final ql6 b;
    public final ql6 c;
    public final Uri d;
    public final int e;
    public final int f;
    public final ih7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f4283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4284i;
    public volatile i12 j;

    public ud8(Context context, ql6 ql6Var, ql6 ql6Var2, Uri uri, int i2, int i3, ih7 ih7Var, Class cls) {
        this.a = context.getApplicationContext();
        this.b = ql6Var;
        this.c = ql6Var2;
        this.d = uri;
        this.e = i2;
        this.f = i3;
        this.g = ih7Var;
        this.f4283h = cls;
    }

    @Override // defpackage.i12
    public final Class a() {
        return this.f4283h;
    }

    @Override // defpackage.i12
    public final void b() {
        i12 i12Var = this.j;
        if (i12Var != null) {
            i12Var.b();
        }
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) throws Throwable {
        try {
            i12 i12VarE = e();
            if (i12VarE == null) {
                h12Var.f(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
            } else {
                this.j = i12VarE;
                if (this.f4284i) {
                    cancel();
                } else {
                    i12VarE.c(priority, h12Var);
                }
            }
        } catch (FileNotFoundException e) {
            h12Var.f(e);
        }
    }

    @Override // defpackage.i12
    public final void cancel() {
        this.f4284i = true;
        i12 i12Var = this.j;
        if (i12Var != null) {
            i12Var.cancel();
        }
    }

    @Override // defpackage.i12
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    public final i12 e() throws Throwable {
        pl6 pl6VarA;
        Throwable th;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        ih7 ih7Var = this.g;
        int i2 = this.f;
        int i3 = this.e;
        Context context = this.a;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.d;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, k, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            pl6VarA = this.b.a(file, i3, i2, ih7Var);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor == null) {
                            throw th;
                        }
                        cursor.close();
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int iCheckSelfPermission = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            Uri requireOriginal = this.d;
            if (iCheckSelfPermission == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            pl6VarA = this.c.a(requireOriginal, i3, i2, ih7Var);
        }
        if (pl6VarA != null) {
            return pl6VarA.c;
        }
        return null;
    }
}
