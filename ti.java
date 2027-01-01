package defpackage;

import com.aliyun.thumbnail.ThumbnailHelper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ti implements ThumbnailHelper.OnPrepareListener {
    public final /* synthetic */ wi a;

    public ti(wi wiVar) {
        this.a = wiVar;
    }

    @Override // com.aliyun.thumbnail.ThumbnailHelper.OnPrepareListener
    public final void onPrepareFail() {
        rv.S("PlayerCore", "Load thumbnail fail");
        this.a.K = Boolean.FALSE;
    }

    @Override // com.aliyun.thumbnail.ThumbnailHelper.OnPrepareListener
    public final void onPrepareSuccess() {
        rv.S("PlayerCore", "Load thumbnail su");
        this.a.K = Boolean.TRUE;
    }
}
