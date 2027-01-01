package com.newleaf.app.android.victor.base.multitype;

import com.google.android.gms.ads.RequestConfiguration;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.hd1;
import defpackage.nd4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0012\b\u0002\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000f\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0006H\u0016J\u0014\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0006\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0014\u0010\u0019\u001a\u00020\u00032\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/base/multitype/MutableTypes;", "Lcom/newleaf/app/android/victor/base/multitype/Types;", "initialCapacity", "", "types", "", "Lcom/newleaf/app/android/victor/base/multitype/Type;", "<init>", "(ILjava/util/List;)V", "getInitialCapacity", "()I", "getTypes", "()Ljava/util/List;", TJAdUnitConstants.String.SIZE, "getSize", "register", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "type", "unregister", "", "clazz", "Ljava/lang/Class;", "getType", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "firstIndexOf", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MutableTypes implements Types {
    private final int initialCapacity;

    @NotNull
    private final List<Type<?>> types;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MutableTypes(int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        i2 = (i3 & 1) != 0 ? 0 : i2;
        this(i2, (i3 & 2) != 0 ? new ArrayList(i2) : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unregister$lambda$0(Class cls, Type type) {
        type.getClass();
        return Intrinsics.b(type.getClazz(), cls);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.Types
    public int firstIndexOf(@NotNull Class<?> clazz) {
        clazz.getClass();
        Iterator<Type<?>> it = getTypes().iterator();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (Intrinsics.b(it.next().getClazz(), clazz)) {
                break;
            }
            i3++;
        }
        if (i3 != -1) {
            return i3;
        }
        Iterator<Type<?>> it2 = getTypes().iterator();
        while (it2.hasNext()) {
            if (it2.next().getClazz().isAssignableFrom(clazz)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public int getInitialCapacity() {
        return this.initialCapacity;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.Types
    public int getSize() {
        return getTypes().size();
    }

    @Override // com.newleaf.app.android.victor.base.multitype.Types
    @NotNull
    public <T> Type<T> getType(int index) {
        Object obj = getTypes().get(index);
        obj.getClass();
        return (Type) obj;
    }

    @NotNull
    public List<Type<?>> getTypes() {
        return this.types;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.Types
    public <T> void register(@NotNull Type<T> type) {
        type.getClass();
        getTypes().add(type);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.Types
    public boolean unregister(@NotNull Class<?> clazz) {
        clazz.getClass();
        return hd1.w(new nd4(clazz, 27), getTypes());
    }

    public MutableTypes(int i2, @NotNull List<Type<?>> list) {
        list.getClass();
        this.initialCapacity = i2;
        this.types = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MutableTypes() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }
}
