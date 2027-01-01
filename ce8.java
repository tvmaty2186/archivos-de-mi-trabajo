package defpackage;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ce8 implements xl3 {
    public static final Charset c = Charset.forName(C.UTF8_NAME);
    public final File a;
    public be8 b;

    public ce8(File file) {
        this.a = file;
    }

    public final void a() {
        File file = this.a;
        if (this.b == null) {
            try {
                this.b = new be8(file);
            } catch (IOException e) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @Override // defpackage.xl3
    public final byte[] b() {
        qc0 qc0Var;
        if (this.a.exists()) {
            a();
            be8 be8Var = this.b;
            if (be8Var == null) {
                qc0Var = null;
            } else {
                int[] iArr = {0};
                byte[] bArr = new byte[be8Var.p()];
                try {
                    this.b.c(new ah6(9, bArr, iArr));
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e);
                }
                qc0Var = new qc0(bArr, iArr[0]);
            }
        } else {
            qc0Var = null;
        }
        if (qc0Var == null) {
            return null;
        }
        int i2 = qc0Var.b;
        byte[] bArr2 = new byte[i2];
        System.arraycopy(qc0Var.a, 0, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.xl3
    public final void d() {
        l();
        this.a.delete();
    }

    @Override // defpackage.xl3
    public final void j(long j, String str) {
        a();
        if (this.b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "...".concat(str.substring(str.length() - 16384));
            }
            this.b.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(c));
            while (!this.b.d() && this.b.p() > 65536) {
                this.b.k();
            }
        } catch (IOException e) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
        }
    }

    @Override // defpackage.xl3
    public final void l() {
        ki1.i(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override // defpackage.xl3
    public final String o() {
        byte[] bArrB = b();
        if (bArrB != null) {
            return new String(bArrB, c);
        }
        return null;
    }
}
