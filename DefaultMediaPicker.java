package io.bidmachine.iab.vast.processor;

import android.content.Context;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.hr;
import defpackage.sya;
import defpackage.uza;
import io.bidmachine.iab.vast.tags.LinearCreativeTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class DefaultMediaPicker extends VastMediaPicker<MediaFileTag> {
    private int a;
    private boolean b;

    public DefaultMediaPicker(@NonNull Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        a(displayMetrics.widthPixels, displayMetrics.heightPixels);
        Handler handler = sya.a;
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        int i2 = context.getResources().getConfiguration().orientation;
        char c = '\t';
        if (i2 == 1) {
            if (rotation != 2 && rotation != 3) {
                c = 1;
            }
        } else if (i2 == 2) {
            c = (rotation == 2 || rotation == 3) ? '\b' : (char) 0;
        }
        this.b = c == 0 || c == '\b' || c == 6;
    }

    private Pair a(List list) {
        uza.a("DefaultMediaPicker", "getBestMatch", new Object[0]);
        Iterator it = list.iterator();
        Pair pair = null;
        while (it.hasNext()) {
            Pair pair2 = (Pair) it.next();
            if (a((MediaFileTag) pair2.second)) {
                if (b((MediaFileTag) pair2.second)) {
                    return pair2;
                }
                if (pair == null) {
                    pair = pair2;
                }
            }
        }
        return pair;
    }

    public boolean b(MediaFileTag mediaFileTag) {
        return (mediaFileTag.getWidth() > mediaFileTag.getHeight()) == this.b;
    }

    @Override // io.bidmachine.iab.vast.processor.VastMediaPicker
    @Nullable
    public Pair<LinearCreativeTag, MediaFileTag> pickVideo(@Nullable List<Pair<LinearCreativeTag, MediaFileTag>> list) {
        if (list == null) {
            return null;
        }
        Collections.sort(list, new hr(this, 1));
        return a(list);
    }

    private void a(int i2, int i3) {
        this.a = i2 * i3;
    }

    public boolean a(MediaFileTag mediaFileTag) {
        String type = mediaFileTag.getType();
        return type != null && type.matches("video/.*(?i)(mp4|3gpp|mp2t|webm|matroska)");
    }

    public DefaultMediaPicker(int i2, int i3) {
        a(i2, i3);
    }
}
