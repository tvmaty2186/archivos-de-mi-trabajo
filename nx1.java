package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nx1 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public Context d;
    public int e;
    public w3 f;
    public mx1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ox1 f3761h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                w3 w3Var = this.f;
                if (w3Var != null) {
                    cursor2.unregisterContentObserver(w3Var);
                }
                mx1 mx1Var = this.g;
                if (mx1Var != null) {
                    cursor2.unregisterDataSetObserver(mx1Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                w3 w3Var2 = this.f;
                if (w3Var2 != null) {
                    cursor.registerContentObserver(w3Var2);
                }
                mx1 mx1Var2 = this.g;
                if (mx1Var2 != null) {
                    cursor.registerDataSetObserver(mx1Var2);
                }
                this.e = cursor.getColumnIndexOrThrow(DynamicRoomEventStore.ID_COLUMN);
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.e = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i2, View view, ViewGroup viewGroup) {
        if (!this.a) {
            return null;
        }
        this.c.moveToPosition(i2);
        if (view == null) {
            h2a h2aVar = (h2a) this;
            view = h2aVar.k.inflate(h2aVar.j, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f3761h == null) {
            ox1 ox1Var = new ox1();
            ox1Var.a = this;
            this.f3761h = ox1Var;
        }
        return this.f3761h;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i2);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null && cursor.moveToPosition(i2)) {
            return this.c.getLong(this.e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        if (!this.a) {
            j2b.h("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i2)) {
            j2b.h(dv9.h("couldn't move cursor to position ", i2));
            return null;
        }
        if (view == null) {
            h2a h2aVar = (h2a) this;
            view = h2aVar.k.inflate(h2aVar.f2906i, viewGroup, false);
            view.setTag(new g2a(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(h2aVar.p);
        }
        a(view, this.c);
        return view;
    }
}
