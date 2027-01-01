package javax.validation;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class ConstraintViolationException extends ValidationException {
    private final Set<Object> constraintViolations;

    public ConstraintViolationException(String str, Set<Object> set) {
        super(str);
        if (set == null) {
            this.constraintViolations = null;
        } else {
            this.constraintViolations = new HashSet(set);
        }
    }

    public Set<Object> getConstraintViolations() {
        return this.constraintViolations;
    }

    public ConstraintViolationException(Set<Object> set) {
        this(null, set);
    }
}
