package defpackage;

import android.database.Cursor;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nz2 {
    public final String a;
    public final Uri b;
    public int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3771i;
    public final String j;
    public boolean k;
    public final Boolean l;
    public Integer m;

    public nz2(String str, String str2, String str3) {
        String string;
        Uri uriFromFile = Uri.fromFile(new File(str2));
        this.d = 4096;
        this.e = 16384;
        this.f = 65536;
        this.g = 2000;
        this.f3770h = true;
        this.f3771i = 3000;
        this.k = true;
        this.a = str;
        this.b = uriFromFile;
        if (uriFromFile.getScheme().equals("content")) {
            Cursor cursorQuery = fd7.c().f2761h.getContentResolver().query(uriFromFile, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            } else {
                string = null;
            }
            this.j = string;
        }
        if (jx6.z(str3)) {
            this.l = Boolean.TRUE;
        } else {
            this.j = str3;
        }
    }

    public final pz2 a() {
        return new pz2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f3770h, this.f3771i, this.j, this.k, this.l, this.m);
    }
}
