package defpackage;

import com.newleaf.app.android.victor.profile.ugcPlayList.edit.UgcPlaylistEditFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class gqa implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ UgcPlaylistEditFragment b;

    public /* synthetic */ gqa(UgcPlaylistEditFragment ugcPlaylistEditFragment, int i2) {
        this.a = i2;
        this.b = ugcPlaylistEditFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        UgcPlaylistEditFragment ugcPlaylistEditFragment = this.b;
        switch (i2) {
            case 0:
                if (ugcPlaylistEditFragment.isAdded()) {
                    ugcPlaylistEditFragment.v();
                }
                break;
            case 1:
                if (ugcPlaylistEditFragment.isAdded()) {
                    ugcPlaylistEditFragment.v();
                }
                break;
            default:
                if (ugcPlaylistEditFragment.isAdded()) {
                    ugcPlaylistEditFragment.v();
                }
                break;
        }
    }
}
