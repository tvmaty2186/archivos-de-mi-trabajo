package defpackage;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x16 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ x16(Context context, String str, int i2, String str2) {
        this.a = i2;
        this.b = context;
        this.c = str;
        this.d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        v16 v16Var;
        r26 r26Var;
        v16 v16Var2;
        Pair pair;
        r26 r26VarH;
        gz6 gz6Var;
        switch (this.a) {
            case 0:
                Context context = this.b;
                String str = this.c;
                String str2 = this.d;
                oz6 oz6Var = um5.b;
                int i2 = 0;
                if (oz6Var == null) {
                    synchronized (oz6.class) {
                        try {
                            oz6Var = um5.b;
                            if (oz6Var == null) {
                                Context applicationContext = context.getApplicationContext();
                                gz6 gz6Var2 = um5.c;
                                if (gz6Var2 == null) {
                                    synchronized (gz6.class) {
                                        try {
                                            gz6Var = um5.c;
                                            if (gz6Var == null) {
                                                gz6Var = new gz6(new st0(applicationContext), i2);
                                                um5.c = gz6Var;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                        break;
                                    }
                                    gz6Var2 = gz6Var;
                                }
                                oz6Var = new oz6(gz6Var2, new kl4(7));
                                um5.b = oz6Var;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                AutoCloseable autoCloseable = null;
                if (str2 != null) {
                    try {
                        File fileU = ((gz6) oz6Var.b).u(str);
                        if (fileU == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileU);
                            FileExtension fileExtension = fileU.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : fileU.getAbsolutePath().endsWith(".gz") ? FileExtension.GZIP : FileExtension.JSON;
                            fileU.getAbsolutePath();
                            dz5.a();
                            pair = new Pair(fileExtension, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        v16Var = null;
                    } else {
                        FileExtension fileExtension2 = (FileExtension) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int i3 = nz6.a[fileExtension2.ordinal()];
                        if (i3 == 1) {
                            r26VarH = a26.h(context, new ZipInputStream(inputStream), str2);
                        } else if (i3 != 2) {
                            r26VarH = a26.e(inputStream, str2);
                        } else {
                            try {
                                r26VarH = a26.e(new GZIPInputStream(inputStream), str2);
                            } catch (IOException e) {
                                r26VarH = new r26(e);
                            }
                        }
                        v16Var = r26VarH.a;
                        if (v16Var == null) {
                            v16Var = null;
                        }
                    }
                    break;
                } else {
                    v16Var = null;
                }
                if (v16Var == null) {
                    dz5.a();
                    dz5.a();
                    try {
                        try {
                            kx1 kx1VarO = kl4.o(str);
                            HttpURLConnection httpURLConnection = (HttpURLConnection) kx1VarO.b;
                            try {
                                if (httpURLConnection.getResponseCode() / 100 == 2) {
                                    i2 = 1;
                                }
                            } catch (IOException unused2) {
                            }
                            if (i2 != 0) {
                                r26Var = oz6Var.C(context, str, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str2);
                                v16 v16Var3 = r26Var.a;
                                dz5.a();
                            } else {
                                r26Var = new r26(new IllegalArgumentException(kx1VarO.d()));
                            }
                            try {
                                kx1VarO.close();
                            } catch (IOException unused3) {
                                dz5.c("LottieFetchResult close failed ");
                            }
                            break;
                        } catch (Throwable th3) {
                            if (0 == 0) {
                                throw th3;
                            }
                            try {
                                autoCloseable.close();
                                throw th3;
                            } catch (IOException unused4) {
                                dz5.c("LottieFetchResult close failed ");
                                throw th3;
                            }
                        }
                    } catch (Exception e2) {
                        r26 r26Var2 = new r26(e2);
                        if (0 != 0) {
                            try {
                                autoCloseable.close();
                            } catch (IOException unused5) {
                                dz5.c("LottieFetchResult close failed ");
                            }
                        }
                        r26Var = r26Var2;
                        break;
                    }
                } else {
                    r26Var = new r26(v16Var);
                }
                if (str2 != null && (v16Var2 = r26Var.a) != null) {
                    w16.b.a.put(str2, v16Var2);
                }
                return r26Var;
            default:
                return a26.b(this.b, this.c, this.d);
        }
    }
}
