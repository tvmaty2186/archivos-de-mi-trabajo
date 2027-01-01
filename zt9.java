package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zt9 implements mb6, nb6 {
    public final /* synthetic */ int a;
    public boolean b;
    public long c;
    public long d;
    public final Object e;
    public Object f;

    public zt9(ydc ydcVar, String str, long j) {
        this.a = 2;
        this.f = ydcVar;
        Preconditions.checkNotEmpty(str);
        this.e = str;
        this.c = j;
    }

    @Override // defpackage.nb6
    public void a(zt7 zt7Var) {
        if (this.b) {
            d(getPositionUs());
        }
        this.f = zt7Var;
    }

    @Override // defpackage.mb6
    public void b(au7 au7Var) {
        if (this.b) {
            d(getPositionUs());
        }
        this.f = au7Var;
    }

    public void d(long j) {
        switch (this.a) {
            case 0:
                this.c = j;
                if (this.b) {
                    ((h5a) this.e).getClass();
                    this.d = SystemClock.elapsedRealtime();
                }
                break;
            default:
                this.c = j;
                if (this.b) {
                    ((g5a) this.e).getClass();
                    this.d = SystemClock.elapsedRealtime();
                }
                break;
        }
    }

    public void e() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    ((h5a) this.e).getClass();
                    this.d = SystemClock.elapsedRealtime();
                    this.b = true;
                }
                break;
            default:
                if (!this.b) {
                    ((g5a) this.e).getClass();
                    this.d = SystemClock.elapsedRealtime();
                    this.b = true;
                }
                break;
        }
    }

    public long f() {
        if (!this.b) {
            this.b = true;
            this.d = ((ydc) this.f).P().getLong((String) this.e, this.c);
        }
        return this.d;
    }

    public void g(long j) {
        SharedPreferences.Editor editorEdit = ((ydc) this.f).P().edit();
        editorEdit.putLong((String) this.e, j);
        editorEdit.apply();
        this.d = j;
    }

    @Override // defpackage.nb6
    /* JADX INFO: renamed from: getPlaybackParameters */
    public zt7 mo825getPlaybackParameters() {
        return (zt7) this.f;
    }

    @Override // defpackage.mb6, defpackage.nb6
    public long getPositionUs() {
        int i2 = this.a;
        Object obj = this.e;
        switch (i2) {
            case 0:
                long j = this.c;
                if (!this.b) {
                    return j;
                }
                ((h5a) obj).getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
                au7 au7Var = (au7) this.f;
                return au7Var.a == 1.0f ? j + jya.O(jElapsedRealtime) : j + (jElapsedRealtime * ((long) au7Var.c));
            default:
                long j2 = this.c;
                if (!this.b) {
                    return j2;
                }
                ((g5a) obj).getClass();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.d;
                zt7 zt7Var = (zt7) this.f;
                return zt7Var.a == 1.0f ? j2 + iya.y(jElapsedRealtime2) : j2 + (jElapsedRealtime2 * ((long) zt7Var.c));
        }
    }

    @Override // defpackage.mb6
    public au7 getPlaybackParameters() {
        return (au7) this.f;
    }

    public zt9(g5a g5aVar) {
        this.a = 1;
        this.e = g5aVar;
        this.f = zt7.d;
    }

    public zt9(h5a h5aVar) {
        this.a = 0;
        this.e = h5aVar;
        this.f = au7.d;
    }
}
