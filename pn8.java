package defpackage;

import android.text.TextUtils;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzgc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class pn8 extends d36 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn8(cec cecVar) {
        super(20);
        this.b = cecVar;
    }

    @Override // defpackage.d36
    public Object create(Object obj) {
        zzgc.zzd zzdVar;
        switch (this.a) {
            case 1:
                String str = (String) obj;
                Preconditions.checkNotEmpty(str);
                cec cecVar = (cec) this.b;
                cecVar.M();
                uy uyVar = cecVar.f431i;
                Preconditions.checkNotEmpty(str);
                if (TextUtils.isEmpty(str) || (zzdVar = (zzgc.zzd) uyVar.get(str)) == null || zzdVar.zza() == 0) {
                    return null;
                }
                if (!uyVar.containsKey(str) || uyVar.get(str) == null) {
                    cecVar.g0(str);
                } else {
                    cecVar.V(str, (zzgc.zzd) uyVar.get(str));
                }
                return (zzb) cecVar.k.snapshot().get(str);
            default:
                return super.create(obj);
        }
    }

    @Override // defpackage.d36
    public void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                on8 on8Var = (on8) obj2;
                ((m10) ((ah6) this.b).b).x((MemoryCache$Key) obj, on8Var.a, on8Var.b, on8Var.c);
                break;
            default:
                super.entryRemoved(z, obj, obj2, obj3);
                break;
        }
    }

    @Override // defpackage.d36
    public int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((on8) obj2).c;
            default:
                return super.sizeOf(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn8(int i2, ah6 ah6Var) {
        super(i2);
        this.b = ah6Var;
    }
}
