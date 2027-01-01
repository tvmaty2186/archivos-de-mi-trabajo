package defpackage;

import android.view.TextureView;
import com.aliyun.player.bean.InfoBean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface t4b {
    void f();

    void g(InfoBean infoBean);

    void j(int i2);

    void onClick();

    void onCompletion();

    void onError(int i2, String str);

    void onLoadingBegin();

    void onLoadingEnd();

    void onPrepared();

    default void e(TextureView textureView, int i2) {
    }

    default void m(TextureView textureView, String str) {
    }
}
