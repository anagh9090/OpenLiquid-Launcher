package X2;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes.dex */
public final class i extends e {

    /* renamed from: k, reason: collision with root package name */
    public final Serializable f4053k;

    public i(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f4053k = bool;
    }

    public static boolean e(i iVar) {
        Serializable serializable = iVar.f4053k;
        if (serializable instanceof Number) {
            Number number = (Number) serializable;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Number c() {
        Serializable serializable = this.f4053k;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new Z2.i((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final String d() {
        Serializable serializable = this.f4053k;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return c().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i.class == obj.getClass()) {
                i iVar = (i) obj;
                Serializable serializable = this.f4053k;
                Serializable serializable2 = iVar.f4053k;
                if (serializable == null) {
                    if (serializable2 == null) {
                        return true;
                    }
                    return false;
                }
                if (e(this) && e(iVar)) {
                    if (c().longValue() == iVar.c().longValue()) {
                        return true;
                    }
                    return false;
                }
                if ((serializable instanceof Number) && (serializable2 instanceof Number)) {
                    double doubleValue = c().doubleValue();
                    double doubleValue2 = iVar.c().doubleValue();
                    if (doubleValue != doubleValue2) {
                        if (Double.isNaN(doubleValue) && Double.isNaN(doubleValue2)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return serializable.equals(serializable2);
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f4053k;
        if (serializable == null) {
            return 31;
        }
        if (e(this)) {
            doubleToLongBits = c().longValue();
        } else if (serializable instanceof Number) {
            doubleToLongBits = Double.doubleToLongBits(c().doubleValue());
        } else {
            return serializable.hashCode();
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public i(Number number) {
        Objects.requireNonNull(number);
        this.f4053k = number;
    }

    public i(String str) {
        Objects.requireNonNull(str);
        this.f4053k = str;
    }
}
