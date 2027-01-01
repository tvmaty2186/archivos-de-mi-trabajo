package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ct4 extends my3 {
    public long b;
    public boolean c;
    public final bt0 d;
    public final /* synthetic */ dt4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct4(dt4 dt4Var, lt0 lt0Var) {
        super(lt0Var);
        this.e = dt4Var;
        this.d = new bt0();
    }

    @Override // defpackage.my3, defpackage.fq9
    public final long read(bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        long j2 = super.read(bt0Var, j);
        bt0 bt0Var2 = this.d;
        if (j2 > 0) {
            long j3 = PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH - bt0Var2.b;
            if (j3 > 0) {
                bt0Var.p(bt0Var.b - j2, this.d, Math.min(j2, j3));
            }
            this.b += j2;
            return j2;
        }
        if (j2 == -1 && !this.c) {
            this.c = true;
            dt4 dt4Var = this.e;
            try {
                px8 px8Var = Result.Companion;
                Triple tripleA = et4.a(bt0Var2);
                String str = dt4Var.d;
                long j4 = dt4Var.f;
                long j5 = this.b;
                ((Number) tripleA.getFirst()).intValue();
                ((Number) tripleA.getSecond()).intValue();
                String str2 = (String) tripleA.getThird();
                long jCurrentTimeMillis = System.currentTimeMillis() - dt4Var.g;
                cg6 cg6VarContentType = dt4Var.e.contentType();
                et4.d(str, str2, cg6VarContentType != null ? cg6VarContentType.a : null, j4, j5, jCurrentTimeMillis, dt4Var.f2641h);
                Result.m806constructorimpl(Unit.a);
                return j2;
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        return j2;
    }
}
