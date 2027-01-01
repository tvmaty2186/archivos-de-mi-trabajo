package defpackage;

import com.google.api.client.util.GenericData$Flags;
import java.util.AbstractMap;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class c74 extends AbstractMap implements Cloneable {
    final a81 classInfo;
    Map<String, Object> unknownFields;

    public c74(EnumSet enumSet) {
        this.unknownFields = ty.b();
        this.classInfo = a81.b(getClass(), enumSet.contains(GenericData$Flags.IGNORE_CASE));
    }

    @Override // java.util.AbstractMap
    public c74 clone() {
        try {
            c74 c74Var = (c74) super.clone();
            m02.b(this, c74Var);
            c74Var.unknownFields = (Map) m02.a(this.unknownFields);
            return c74Var;
        } catch (CloneNotSupportedException e) {
            gha.q(e);
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return new b74(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof c74)) {
            c74 c74Var = (c74) obj;
            if (super.equals(c74Var) && this.classInfo == c74Var.classInfo) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        yk3 yk3VarA = this.classInfo.a(lowerCase);
        if (yk3VarA != null) {
            return yk3.a(yk3VarA.b, this);
        }
        if (this.classInfo.a) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.unknownFields.get(lowerCase);
    }

    public final a81 getClassInfo() {
        return this.classInfo;
    }

    public final Map<String, Object> getUnknownKeys() {
        return this.unknownFields;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.classInfo);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(String str, Object obj) {
        yk3 yk3VarA = this.classInfo.a(str);
        if (yk3VarA != null) {
            Object objA = yk3.a(yk3VarA.b, this);
            yk3VarA.e(this, obj);
            return objA;
        }
        if (this.classInfo.a) {
            str = str.toLowerCase(Locale.US);
        }
        return this.unknownFields.put(str, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends String, ?> map) {
        for (Map.Entry<? extends String, ?> entry : map.entrySet()) {
            set(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        if (this.classInfo.a(lowerCase) != null) {
            cp.g();
            return null;
        }
        if (this.classInfo.a) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.unknownFields.remove(lowerCase);
    }

    public c74 set(String str, Object obj) {
        yk3 yk3VarA = this.classInfo.a(str);
        if (yk3VarA != null) {
            yk3VarA.e(this, obj);
            return this;
        }
        if (this.classInfo.a) {
            str = str.toLowerCase(Locale.US);
        }
        this.unknownFields.put(str, obj);
        return this;
    }

    public final void setUnknownKeys(Map<String, Object> map) {
        this.unknownFields = map;
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder("GenericData{classInfo=");
        sb.append(this.classInfo.c);
        sb.append(", ");
        return dv9.l(sb, super.toString(), "}");
    }

    public c74() {
        this(EnumSet.noneOf(GenericData$Flags.class));
    }
}
