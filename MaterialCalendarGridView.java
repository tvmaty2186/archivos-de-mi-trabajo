package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.flexbox.FlexItem;
import defpackage.bya;
import defpackage.cy0;
import defpackage.d7b;
import defpackage.dy0;
import defpackage.f94;
import defpackage.j13;
import defpackage.m53;
import defpackage.xj7;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar a;
    public final boolean b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = bya.g(null);
        if (MaterialDatePicker.l(R.attr.windowFullscreen, getContext())) {
            setNextFocusLeftId(com.newleaf.app.android.victor.R.id.cancel_button);
            setNextFocusRightId(com.newleaf.app.android.victor.R.id.confirm_button);
        }
        this.b = MaterialDatePicker.l(com.newleaf.app.android.victor.R.attr.nestedScrollable, getContext());
        d7b.o(this, new j13(3));
    }

    public final n a() {
        return (n) super.getAdapter();
    }

    public final View b(int i2) {
        return getChildAt(i2 - getFirstVisiblePosition());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (n) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((n) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iA;
        int width;
        int iA2;
        int width2;
        int i2;
        int width3;
        int right;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        n nVar = (n) super.getAdapter();
        DateSelector dateSelector = nVar.b;
        Month month = nVar.a;
        dy0 dy0Var = nVar.d;
        int iMax = Math.max(nVar.a(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(nVar.c(), materialCalendarGridView.getLastVisiblePosition());
        Long item = nVar.getItem(iMax);
        Long item2 = nVar.getItem(iMin);
        Iterator<xj7> it = dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            xj7 next = it.next();
            Object obj = next.a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (next.b != null) {
                Long l = (Long) obj;
                long jLongValue = l.longValue();
                Long l2 = (Long) next.b;
                long jLongValue2 = l2.longValue();
                if (item == null || item2 == null || l.longValue() > item2.longValue() || l2.longValue() < item.longValue()) {
                    materialCalendarGridView = this;
                    month = month;
                    it = it;
                    nVar = nVar;
                } else {
                    boolean zY = f94.y(materialCalendarGridView);
                    long jLongValue3 = item.longValue();
                    Calendar calendar = materialCalendarGridView.a;
                    if (jLongValue < jLongValue3) {
                        if (iMax % month.c == 0) {
                            right = 0;
                        } else {
                            right = !zY ? materialCalendarGridView.b(iMax - 1).getRight() : materialCalendarGridView.b(iMax - 1).getLeft();
                        }
                        width = right;
                        iA = iMax;
                    } else {
                        calendar.setTimeInMillis(jLongValue);
                        iA = nVar.a() + (calendar.get(5) - 1);
                        View viewB = materialCalendarGridView.b(iA);
                        width = (viewB.getWidth() / 2) + viewB.getLeft();
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if ((iMin + 1) % month.c == 0) {
                            width2 = materialCalendarGridView.getWidth();
                        } else {
                            width2 = !zY ? materialCalendarGridView.b(iMin).getRight() : materialCalendarGridView.b(iMin).getLeft();
                        }
                        iA2 = iMin;
                    } else {
                        calendar.setTimeInMillis(jLongValue2);
                        iA2 = nVar.a() + (calendar.get(5) - 1);
                        View viewB2 = materialCalendarGridView.b(iA2);
                        width2 = (viewB2.getWidth() / 2) + viewB2.getLeft();
                    }
                    int itemId = (int) nVar.getItemId(iA);
                    Iterator<xj7> it2 = it;
                    Month month2 = month;
                    int itemId2 = (int) nVar.getItemId(iA2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        n nVar2 = nVar;
                        int numColumns2 = (materialCalendarGridView.getNumColumns() + numColumns) - 1;
                        View viewB3 = materialCalendarGridView.b(numColumns);
                        int top = viewB3.getTop() + ((Rect) ((cy0) dy0Var.a).b).top;
                        int i3 = itemId2;
                        int bottom = viewB3.getBottom() - ((Rect) ((cy0) dy0Var.a).b).bottom;
                        if (zY) {
                            int i4 = iA2 > numColumns2 ? 0 : width2;
                            int width4 = numColumns > iA ? getWidth() : width;
                            i2 = i4;
                            width3 = width4;
                        } else {
                            i2 = numColumns > iA ? 0 : width;
                            width3 = iA2 > numColumns2 ? getWidth() : width2;
                        }
                        canvas.drawRect(i2, top, width3, bottom, (Paint) dy0Var.f2649h);
                        itemId++;
                        materialCalendarGridView = this;
                        nVar = nVar2;
                        itemId2 = i3;
                    }
                    materialCalendarGridView = this;
                    month = month2;
                    it = it2;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i2, Rect rect) {
        if (!z) {
            super.onFocusChanged(false, i2, rect);
            return;
        }
        if (i2 == 33) {
            setSelection(((n) super.getAdapter()).c());
        } else if (i2 == 130) {
            setSelection(((n) super.getAdapter()).a());
        } else {
            super.onFocusChanged(true, i2, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!super.onKeyDown(i2, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= ((n) super.getAdapter()).a()) {
            return true;
        }
        if (19 != i2) {
            return false;
        }
        setSelection(((n) super.getAdapter()).a());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (!this.b) {
            super.onMeasure(i2, i3);
            return;
        }
        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(FlexItem.MAX_SIZE, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof n) {
            super.setAdapter(listAdapter);
        } else {
            m53.j("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), n.class.getCanonicalName()});
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i2) {
        if (i2 < ((n) super.getAdapter()).a()) {
            super.setSelection(((n) super.getAdapter()).a());
        } else {
            super.setSelection(i2);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (n) super.getAdapter();
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }
}
