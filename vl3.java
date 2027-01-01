package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.a;
import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vl3 implements i12 {
    public final /* synthetic */ int a;
    public final Comparable b;
    public final Object c;
    public Object d;

    public /* synthetic */ vl3(int i2, Comparable comparable, Object obj) {
        this.a = i2;
        this.b = comparable;
        this.c = obj;
    }

    public static vl3 e(Context context, Uri uri, lca lcaVar) {
        return new vl3(1, uri, new ve9(a.b(context).c.a().e(), lcaVar, a.b(context).d, context.getContentResolver()));
    }

    @Override // defpackage.i12
    public final Class a() {
        switch (this.a) {
            case 0:
                return ((wl3) this.c).a();
            default:
                return InputStream.class;
        }
    }

    @Override // defpackage.i12
    public final void b() {
        switch (this.a) {
            case 0:
                Object obj = this.d;
                if (obj != null) {
                    try {
                        ((wl3) this.c).r(obj);
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            default:
                InputStream inputStream = (InputStream) this.d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // defpackage.i12
    public final void c(Priority priority, h12 h12Var) throws Throwable {
        switch (this.a) {
            case 0:
                try {
                    Object objG = ((wl3) this.c).g((File) this.b);
                    this.d = objG;
                    h12Var.e(objG);
                } catch (FileNotFoundException e) {
                    h12Var.f(e);
                    return;
                }
                break;
            default:
                try {
                    InputStream inputStreamH = h();
                    this.d = inputStreamH;
                    h12Var.e(inputStreamH);
                } catch (FileNotFoundException e2) {
                    h12Var.f(e2);
                }
                break;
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
        }
        return DataSource.LOCAL;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public InputStream h() throws Throwable {
        Cursor cursorO;
        String string;
        File file;
        InputStream inputStreamOpenInputStream;
        int iP0;
        ve9 ve9Var = (ve9) this.c;
        ContentResolver contentResolver = (ContentResolver) ve9Var.d;
        Uri uri = (Uri) this.b;
        Cursor cursor = null;
        inputStreamOpenInputStream = null;
        inputStreamOpenInputStream = null;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                cursorO = ((lca) ve9Var.b).o(uri);
                if (cursorO != null) {
                    try {
                        try {
                            if (cursorO.moveToFirst()) {
                                string = cursorO.getString(0);
                                cursorO.close();
                            }
                        } catch (SecurityException unused) {
                            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                Objects.toString(uri);
                            }
                            if (cursorO != null) {
                            }
                            string = null;
                            if (TextUtils.isEmpty(string)) {
                                inputStreamOpenInputStream = null;
                            } else {
                                file = new File(string);
                                if (file.exists()) {
                                    inputStreamOpenInputStream = null;
                                } else {
                                    inputStreamOpenInputStream = null;
                                }
                            }
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iP0 = in7.p0((ArrayList) ve9Var.e, inputStreamOpenInputStream2, (a36) ve9Var.c);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                } catch (IOException | NullPointerException unused3) {
                                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                        Objects.toString(uri);
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    iP0 = -1;
                                }
                            } else {
                                iP0 = -1;
                            }
                            if (iP0 != -1) {
                                return new ne3(inputStreamOpenInputStream, iP0);
                            }
                            return inputStreamOpenInputStream;
                        }
                        if (TextUtils.isEmpty(string)) {
                            inputStreamOpenInputStream = null;
                        } else {
                            file = new File(string);
                            if (file.exists() || 0 >= file.length()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                Uri uriFromFile = Uri.fromFile(file);
                                try {
                                    inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                                } catch (NullPointerException e) {
                                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e));
                                }
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                            iP0 = in7.p0((ArrayList) ve9Var.e, inputStreamOpenInputStream2, (a36) ve9Var.c);
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                        } else {
                            iP0 = -1;
                        }
                        if (iP0 != -1) {
                            return new ne3(inputStreamOpenInputStream, iP0);
                        }
                        return inputStreamOpenInputStream;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorO;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorO != null) {
                    cursorO.close();
                }
            } catch (SecurityException unused5) {
                cursorO = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                iP0 = in7.p0((ArrayList) ve9Var.e, inputStreamOpenInputStream2, (a36) ve9Var.c);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
            } else {
                iP0 = -1;
            }
            if (iP0 != -1) {
                return new ne3(inputStreamOpenInputStream, iP0);
            }
            return inputStreamOpenInputStream;
        } catch (Throwable th3) {
            if (inputStreamOpenInputStream2 != null) {
                try {
                    inputStreamOpenInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            throw th3;
        }
        string = null;
        if (TextUtils.isEmpty(string)) {
            inputStreamOpenInputStream = null;
        } else {
            file = new File(string);
            if (file.exists()) {
                inputStreamOpenInputStream = null;
            } else {
                inputStreamOpenInputStream = null;
            }
        }
    }

    private final void f() {
    }

    private final void g() {
    }
}
