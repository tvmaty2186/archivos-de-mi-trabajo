package defpackage;

import android.media.SoundPool;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d39 implements SoundPool.OnLoadCompleteListener {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ MovieEntity b;
    public final /* synthetic */ Function0 c;

    public d39(Ref$IntRef ref$IntRef, MovieEntity movieEntity, Function0 function0) {
        this.a = ref$IntRef;
        this.b = movieEntity;
        this.c = function0;
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
        Ref$IntRef ref$IntRef = this.a;
        int i4 = ref$IntRef.element + 1;
        ref$IntRef.element = i4;
        List<AudioEntity> list = this.b.audios;
        list.getClass();
        if (i4 >= list.size()) {
            this.c.invoke();
        }
    }
}
