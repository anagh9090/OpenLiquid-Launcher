package Z2;

import java.math.BigDecimal;

/* loaded from: classes.dex */
public final class i extends Number {

    /* renamed from: k, reason: collision with root package name */
    public final String f4351k;

    public i(String str) {
        this.f4351k = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f4351k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        Object obj2 = ((i) obj).f4351k;
        String str = this.f4351k;
        if (str == obj2 || str.equals(obj2)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f4351k);
    }

    public final int hashCode() {
        return this.f4351k.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f4351k;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return new BigDecimal(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f4351k;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.f4351k;
    }
}
