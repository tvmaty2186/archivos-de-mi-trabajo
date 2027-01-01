package defpackage;

import androidx.core.app.NotificationCompat;
import com.google.firebase.crashlytics.internal.settings.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gv1 {
    public static final Charset e = Charset.forName(C.UTF8_NAME);
    public static final int f = 15;
    public static final fv1 g = new fv1();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f2890h = new u(10);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final tt1 f2891i = new tt1(2);
    public final AtomicInteger a = new AtomicInteger(0);
    public final em3 b;
    public final a c;
    public final ut1 d;

    public gv1(em3 em3Var, a aVar, ut1 ut1Var) {
        this.b = em3Var;
        this.c = aVar;
        this.d = ut1Var;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String e(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void f(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        em3 em3Var = this.b;
        arrayList.addAll(em3.k(((File) em3Var.f).listFiles()));
        arrayList.addAll(em3.k(((File) em3Var.g).listFiles()));
        u uVar = f2890h;
        Collections.sort(arrayList, uVar);
        List listK = em3.k(((File) em3Var.e).listFiles());
        Collections.sort(listK, uVar);
        arrayList.addAll(listK);
        return arrayList;
    }

    public final NavigableSet c() {
        return new TreeSet(em3.k(((File) this.b.d).list())).descendingSet();
    }

    public final void d(zu1 zu1Var, String str, boolean z) {
        em3 em3Var = this.b;
        int i2 = this.c.b().a.a;
        g.getClass();
        try {
            f(em3Var.f(str, yz0.h(NotificationCompat.CATEGORY_EVENT, String.format(Locale.US, "%010d", Integer.valueOf(this.a.getAndIncrement())), z ? "_" : "")), fv1.a.c(zu1Var));
        } catch (IOException unused) {
        }
        tt1 tt1Var = new tt1(3);
        em3Var.getClass();
        File file = new File((File) em3Var.d, str);
        file.mkdirs();
        List<File> listK = em3.k(file.listFiles(tt1Var));
        Collections.sort(listK, new u(11));
        int size = listK.size();
        for (File file2 : listK) {
            if (size <= i2) {
                return;
            }
            em3.j(file2);
            size--;
        }
    }
}
