package defpackage;

import android.media.MediaPlayer;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.database.MapleAdEntity;
import java.io.IOException;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f76 extends a {
    public final Lazy g = kotlin.a.b(new jx5(27));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2744i;
    public MapleAdEntity j;

    public final MediaPlayer j() {
        return (MediaPlayer) this.g.getValue();
    }

    public final void k() throws IOException {
        MapleAdEntity mapleAdEntity = this.j;
        if (mapleAdEntity != null) {
            j().setDataSource(mapleAdEntity.getVideoPath());
            j().setVideoScalingMode(1);
            j().prepare();
            j().setOnCompletionListener(new ko4(this, 1));
            j().setOnErrorListener(new d76());
            j().setOnPreparedListener(new e76());
        }
    }
}
