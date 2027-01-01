package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import com.facebook.react.views.image.ReactImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class cj8 extends ng0 {
    public final /* synthetic */ ReactImageView c;

    public cj8(ReactImageView reactImageView) {
        this.c = reactImageView;
    }

    @Override // defpackage.ng0, defpackage.c48
    public final u62 a(Bitmap bitmap, pz pzVar) {
        bitmap.getClass();
        pzVar.getClass();
        ReactImageView reactImageView = this.c;
        Rect rect = new Rect(0, 0, reactImageView.getWidth(), reactImageView.getHeight());
        d69 d69Var = reactImageView.p;
        Matrix matrix = ReactImageView.B;
        ((yzb) d69Var).w(matrix, rect, bitmap.getWidth(), bitmap.getHeight(), 0.0f, 0.0f);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = reactImageView.q;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        u62 u62VarU = pzVar.U(reactImageView.getWidth(), reactImageView.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            new Canvas((Bitmap) u62VarU.r()).drawRect(rect, paint);
            return u62VarU.clone();
        } finally {
            u62VarU.close();
        }
    }
}
