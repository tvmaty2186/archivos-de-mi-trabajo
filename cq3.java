package defpackage;

import android.view.View;
import com.google.android.flexbox.a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface cq3 {
    void a(View view, int i2, int i3, a aVar);

    View b(int i2);

    int c(int i2, int i3, int i4);

    int d(View view);

    View e(int i2);

    int f(View view, int i2, int i3);

    int g(int i2, int i3, int i4);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(a aVar);

    void i(int i2, View view);

    boolean j();

    void setFlexLines(List list);
}
