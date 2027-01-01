package defpackage;

import io.bidmachine.media3.common.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface fg3 {
    void c(boolean z);

    boolean d(int i2, long j);

    void disable();

    int e(b bVar);

    void enable();

    int evaluateQueueSize(long j, List list);

    default boolean f(long j, s61 s61Var, List list) {
        return false;
    }

    boolean g(int i2, long j);

    b getFormat(int i2);

    int getIndexInTrackGroup(int i2);

    b getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    uga getTrackGroup();

    void h(long j, long j2, long j3, List list, lb6[] lb6VarArr);

    int indexOf(int i2);

    int length();

    void onPlaybackSpeed(float f);

    default void a() {
    }

    default void b() {
    }
}
