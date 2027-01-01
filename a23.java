package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.cms.ad.sdk.strategy.admob.AdMobStrategy;
import com.facebook.internal.r;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.AdRequest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a23 implements hi3, r, OnAdInspectorClosedListener, ju0, kq5 {
    public static final a23 b = new a23(0);
    public static final a23 c = new a23(1);
    public static final a23 d = new a23(2);
    public static final a23 e = new a23(3);
    public static final a23 f = new a23(4);
    public final /* synthetic */ int a;

    public /* synthetic */ a23(int i2) {
        this.a = i2;
    }

    public static /* synthetic */ void h(String str) {
        throw new ArrayIndexOutOfBoundsException(str);
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        qd[] qdVarArr;
        switch (this.a) {
            case 25:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(1, 36));
                if (parcelableArrayList == null) {
                    qdVarArr = new qd[0];
                } else {
                    qd[] qdVarArr2 = new qd[parcelableArrayList.size()];
                    for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                        qdVarArr2[i2] = (qd) qd.f3953i.b((Bundle) parcelableArrayList.get(i2));
                    }
                    qdVarArr = qdVarArr2;
                }
                return new sd(qdVarArr, bundle.getLong(Integer.toString(2, 36), 0L), bundle.getLong(Integer.toString(3, 36), C.TIME_UNSET), bundle.getInt(Integer.toString(4, 36)));
            default:
                long j = bundle.getLong(Integer.toString(0, 36));
                int i3 = bundle.getInt(Integer.toString(1, 36), -1);
                int i4 = bundle.getInt(Integer.toString(7, 36), -1);
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(2, 36));
                int[] intArray = bundle.getIntArray(Integer.toString(3, 36));
                long[] longArray = bundle.getLongArray(Integer.toString(4, 36));
                long j2 = bundle.getLong(Integer.toString(5, 36));
                boolean z = bundle.getBoolean(Integer.toString(6, 36));
                if (intArray == null) {
                    intArray = new int[0];
                }
                int[] iArr = intArray;
                Uri[] uriArr = parcelableArrayList2 == null ? new Uri[0] : (Uri[]) parcelableArrayList2.toArray(new Uri[0]);
                if (longArray == null) {
                    longArray = new long[0];
                }
                return new qd(j, i3, i4, iArr, uriArr, longArray, j2, z);
        }
    }

    @Override // com.facebook.internal.r
    public void c(boolean z) {
        if (z) {
            hc1 hc1Var = hc1.a;
            if (st1.a.contains(hc1.class)) {
                return;
            }
            try {
                hc1.f.set(true);
                return;
            } catch (Throwable th) {
                st1.a(hc1.class, th);
                return;
            }
        }
        hc1 hc1Var2 = hc1.a;
        if (st1.a.contains(hc1.class)) {
            return;
        }
        try {
            hc1.f.set(false);
        } catch (Throwable th2) {
            st1.a(hc1.class, th2);
        }
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        switch (this.a) {
            case 6:
                return new bi3[]{new g3()};
            default:
                return new bi3[]{new k3()};
        }
    }

    public List d(String str, boolean z, boolean z2) {
        return nc6.e(str, z, z2);
    }

    @Override // defpackage.kq5
    public Object get() {
        switch (this.a) {
            case 27:
                return AdRequest.lambda$notifyMediationWin$6();
            case 28:
                return AdRequest.lambda$destroy$8();
            default:
                return AdRequest.lambda$processExpired$9();
        }
    }

    @Override // com.google.android.gms.ads.OnAdInspectorClosedListener
    public void onAdInspectorClosed(AdInspectorError adInspectorError) {
        AdMobStrategy.showDebug$lambda$0(adInspectorError);
    }

    public void u() {
        int i2 = this.a;
    }

    private final void v() {
    }

    private final void w() {
    }
}
