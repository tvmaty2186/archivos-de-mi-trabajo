package defpackage;

import android.os.SystemClock;
import io.bidmachine.rendering.internal.view.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class m3c implements u6c {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m3c(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.h49
    public final void p() {
        q0c q0cVar;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((i54) ((jw0) obj)).m();
                break;
            case 1:
                ((i54) ((jw0) obj)).k();
                break;
            case 2:
                ((i54) ((jw0) obj)).k();
                break;
            case 3:
                ((i54) ((jw0) obj)).k();
                break;
            case 4:
                ((i54) ((jw0) obj)).k();
                break;
            case 5:
                ((z4c) obj).c();
                break;
            case 6:
                ((z4c) obj).c();
                break;
            case 7:
                ((z4c) obj).c();
                break;
            case 8:
                ((z4c) obj).c();
                break;
            case 9:
                ((s43) obj).n();
                break;
            case 10:
                ((s43) obj).n();
                break;
            case 11:
                ((s43) obj).n();
                break;
            case 12:
                ((s43) obj).n();
                break;
            case 13:
                ((v0c) obj).b();
                break;
            case 14:
                ((v0c) obj).b();
                break;
            case 15:
                ((v0c) obj).b();
                break;
            case 16:
                ((v0c) obj).b();
                break;
            case 17:
                ((v0c) obj).i();
                break;
            case 18:
                ((v0c) obj).i();
                break;
            case 19:
                ((v0c) obj).i();
                break;
            case 20:
                ((v0c) obj).i();
                break;
            case 21:
                ((i54) ((jw0) obj)).m();
                break;
            case 22:
                ((i54) ((jw0) obj)).m();
                break;
            case 23:
                ((i54) ((jw0) obj)).m();
                break;
            default:
                b bVar = (b) obj;
                int i3 = b.r;
                o0c o0cVar = bVar.g;
                if (o0cVar.a) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    o0cVar.c = Math.min(o0cVar.b, o0cVar.c + (jElapsedRealtime - o0cVar.d));
                    o0cVar.d = jElapsedRealtime;
                }
                long j = o0cVar.b;
                long j2 = o0cVar.c;
                float f = (j2 * 100.0f) / j;
                int iCeil = (int) Math.ceil((j - j2) / 1000.0d);
                bVar.o = jg8.c(f, 0.0f, 100.0f);
                bVar.p = iCeil;
                bVar.postInvalidate();
                if (o0cVar.c < o0cVar.b) {
                    fra.a.a(this, bVar.d);
                    break;
                } else if (bVar.f3265i.get() && bVar.f3264h.compareAndSet(false, true) && (q0cVar = bVar.j) != null) {
                    q0cVar.a();
                    break;
                }
                break;
        }
    }
}
