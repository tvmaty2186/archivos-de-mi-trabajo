package defpackage;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g62 extends AudioTrack$StreamEventCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g62(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i2) {
        i62 i62Var;
        du4 du4Var;
        uf3 uf3Var;
        j62 j62Var;
        h9c h9cVar;
        vf3 vf3Var;
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                if (audioTrack.equals(((i62) ((h62) obj).d).v) && (du4Var = (i62Var = (i62) ((h62) obj).d).r) != null && i62Var.V && (uf3Var = ((ub6) du4Var.a).F) != null) {
                    uf3Var.a();
                }
                break;
            default:
                if (audioTrack.equals(((j62) ((h62) obj).d).u) && (h9cVar = (j62Var = (j62) ((h62) obj).d).r) != null && j62Var.U && (vf3Var = ((vb6) h9cVar.b).O0) != null) {
                    vf3Var.a.f968h.c(2);
                }
                break;
        }
    }

    public void onPresentationEnded(AudioTrack audioTrack) {
        switch (this.a) {
            case 0:
                Object obj = this.b;
                if (audioTrack.equals(((i62) ((h62) obj).d).v)) {
                    ((i62) ((h62) obj).d).U = true;
                    break;
                }
                break;
            default:
                super.onPresentationEnded(audioTrack);
                break;
        }
    }

    public final void onTearDown(AudioTrack audioTrack) {
        i62 i62Var;
        du4 du4Var;
        uf3 uf3Var;
        j62 j62Var;
        h9c h9cVar;
        vf3 vf3Var;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                if (audioTrack.equals(((i62) ((h62) obj).d).v) && (du4Var = (i62Var = (i62) ((h62) obj).d).r) != null && i62Var.V && (uf3Var = ((ub6) du4Var.a).F) != null) {
                    uf3Var.a();
                }
                break;
            default:
                if (audioTrack.equals(((j62) ((h62) obj).d).u) && (h9cVar = (j62Var = (j62) ((h62) obj).d).r) != null && j62Var.U && (vf3Var = ((vb6) h9cVar.b).O0) != null) {
                    vf3Var.a.f968h.c(2);
                }
                break;
        }
    }
}
