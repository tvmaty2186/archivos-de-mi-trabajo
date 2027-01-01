package defpackage;

import android.app.Service;
import android.net.Uri;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.UmpCallback;
import com.google.android.gms.common.internal.Preconditions;
import io.bidmachine.AdProcessCallback;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qza implements dh7, UmpCallback, gu8 {
    public final Object a;

    public qza() {
        this.a = ByteBuffer.allocate(8);
    }

    @Override // defpackage.dh7
    public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.a)) {
            ((ByteBuffer) this.a).position(0);
            messageDigest.update(((ByteBuffer) this.a).putLong(l.longValue()).array());
        }
    }

    public void b(yza yzaVar, yq4 yq4Var) {
        int i2 = yq4Var.a;
        Object obj = (tra) this.a;
        if (i2 == 6) {
            ((ve) obj).y();
            return;
        }
        eb0 eb0VarJ = jx6.J(yq4Var);
        ve veVar = (ve) obj;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0VarJ);
    }

    public odc c() {
        odc odcVar = oec.a((Service) this.a, null, null).f3800i;
        oec.e(odcVar);
        return odcVar;
    }

    @Override // com.cms.ad.sdk.api.UmpCallback
    public void fail(AdError adError) {
        adError.getClass();
        SparseArray sparseArray = rc7.a;
        rc7.a((FragmentActivity) this.a);
    }

    @Override // defpackage.gu8
    public void onError(eb3 eb3Var) {
        eb3Var.getClass();
        ((uyb) this.a).E(eb3Var);
    }

    @Override // defpackage.qx8
    public void onSuccess(Object obj) {
        Uri uri = (Uri) obj;
        uri.getClass();
        gra.a(new yrb(8, (uyb) this.a, uri));
    }

    @Override // com.cms.ad.sdk.api.UmpCallback
    public void success() {
        SparseArray sparseArray = rc7.a;
        rc7.a((FragmentActivity) this.a);
    }

    public qza(tra traVar) {
        traVar.getClass();
        this.a = traVar;
    }

    public qza(Service service) {
        Preconditions.checkNotNull(service);
        this.a = service;
    }

    public /* synthetic */ qza(Object obj) {
        this.a = obj;
    }
}
