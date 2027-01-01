package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.common.internal.Preconditions;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class r6c implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ int a = 1;
    public /* synthetic */ Object b;

    public r6c(pz pzVar) {
        this.b = pzVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.a) {
            case 0:
                ((pz) this.b).m(sharedPreferences, str);
                break;
            default:
                bfc bfcVar = (bfc) this.b;
                if (AndroidTcfDataSource.TCF_TCSTRING_KEY.equals(str)) {
                    bfcVar.zzj().o.a("IABTCF_TCString change picked up in listener.");
                    ((ibc) Preconditions.checkNotNull(bfcVar.w)).b(500L);
                }
                break;
        }
    }

    public /* synthetic */ r6c() {
    }
}
