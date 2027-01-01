package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import defpackage.js1;
import defpackage.kd4;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends b0 implements t {
    public final ArrayList e;
    public boolean f;

    public b(Context context, String str, boolean z) {
        super(context, str, z);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = false;
        arrayList.add(new o(context, str, new File(context.getApplicationInfo().sourceDir)));
        if (context.getApplicationInfo().splitSourceDirs == null) {
            return;
        }
        try {
            for (String str2 : context.getApplicationInfo().splitSourceDirs) {
                o oVar = new o(context, str, new File(str2));
                n nVar = new n(oVar, oVar);
                try {
                    boolean z2 = nVar.k().length != 0;
                    nVar.close();
                    if (z2) {
                        oVar.toString();
                        this.e.add(oVar);
                    }
                } catch (Throwable th) {
                    try {
                        nVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException unused) {
        }
    }

    @Override // com.facebook.soloader.t
    public final u a(Context context) {
        b bVar = new b(context, this.a.getName(), true);
        try {
            bVar.d(0);
            return bVar;
        } catch (IOException e) {
            kd4.k(e);
            return null;
        }
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String b() {
        return "BackupSoSource";
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final int c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        if (this.f) {
            return super.c(str, i2, threadPolicy);
        }
        return 0;
    }

    @Override // com.facebook.soloader.b0, com.facebook.soloader.u
    public final void d(int i2) {
        if ((i2 & 8) != 0) {
            return;
        }
        super.d(i2);
        this.f = true;
    }

    @Override // com.facebook.soloader.b0
    public final byte[] e() {
        int i2;
        ArrayList arrayList = this.e;
        Context context = this.d;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeByte((byte) 3);
            PackageManager packageManager = context.getPackageManager();
            int i3 = 0;
            if (packageManager != null) {
                try {
                    i2 = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                    i2 = 0;
                }
            } else {
                i2 = 0;
            }
            parcelObtain.writeInt(i2);
            parcelObtain.writeInt(arrayList.size());
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                parcelObtain.writeByteArray(((o) obj).e());
            }
            String str = context.getApplicationInfo().sourceDir;
            if (str == null) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            File canonicalFile = new File(str).getCanonicalFile();
            if (!canonicalFile.exists()) {
                parcelObtain.writeByte((byte) 1);
                return parcelObtain.marshall();
            }
            parcelObtain.writeByte((byte) 2);
            parcelObtain.writeString(canonicalFile.getPath());
            parcelObtain.writeLong(canonicalFile.lastModified());
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.facebook.soloader.b0
    public final z[] f() throws IOException {
        o oVar = (o) this.e.get(0);
        oVar.getClass();
        n nVar = new n(oVar, oVar);
        try {
            m[] mVarArrK = nVar.a;
            if (mVarArrK == null) {
                mVarArrK = nVar.k();
                nVar.a = mVarArrK;
            }
            nVar.close();
            return mVarArrK;
        } catch (Throwable th) {
            try {
                nVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // com.facebook.soloader.b0
    public final a0 g() {
        return new j(this);
    }

    public final boolean j(String str) {
        for (z zVar : new j(this).d()) {
            if (zVar.a.equals(str)) {
                Log.e("SoLoader", "Found " + str + " in BackupSoSource");
                Log.e("SoLoader", "Preparing BackupSoSource");
                d(0);
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.u
    public final String toString() {
        String name;
        File file = this.a;
        try {
            name = String.valueOf(file.getCanonicalPath());
        } catch (IOException unused) {
            name = file.getName();
        }
        StringBuilder sbO = js1.o("BackupSoSource[root = ", name, " flags = ");
        sbO.append(this.b);
        sbO.append(" apks = ");
        sbO.append(this.e.toString());
        sbO.append("]");
        return sbO.toString();
    }
}
