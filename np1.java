package defpackage;

import android.content.ClipData;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class np1 implements op1, qp1 {
    public final /* synthetic */ int a;
    public Object b;

    public np1() {
        this.a = 2;
        this.b = LogSessionId.LOG_SESSION_ID_NONE;
    }

    @Override // defpackage.op1
    public void a(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    @Override // defpackage.qp1
    public ContentInfo b() {
        return (ContentInfo) this.b;
    }

    @Override // defpackage.op1
    public rp1 build() {
        return new rp1(new np1(((ContentInfo.Builder) this.b).build()));
    }

    @Override // defpackage.qp1
    public ClipData c() {
        return ((ContentInfo) this.b).getClip();
    }

    @Override // defpackage.op1
    public void d(int i2) {
        ((ContentInfo.Builder) this.b).setFlags(i2);
    }

    @Override // defpackage.qp1
    public int e() {
        return ((ContentInfo) this.b).getFlags();
    }

    public void f(LogSessionId logSessionId) {
        bxb.m(((LogSessionId) this.b).equals(LogSessionId.LOG_SESSION_ID_NONE));
        this.b = logSessionId;
    }

    @Override // defpackage.qp1
    public int getSource() {
        return ((ContentInfo) this.b).getSource();
    }

    @Override // defpackage.op1
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ContentInfoCompat{" + ((ContentInfo) this.b) + "}";
            default:
                return super.toString();
        }
    }

    public np1(ContentInfo contentInfo) {
        this.a = 1;
        contentInfo.getClass();
        this.b = contentInfo;
    }

    public np1(ClipData clipData, int i2) {
        this.a = 0;
        this.b = mp1.a(clipData, i2);
    }
}
