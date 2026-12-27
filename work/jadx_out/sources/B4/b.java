package B4;

import I4.d;
import com.google.android.gms.internal.ads.Up;
import java.io.Serializable;
import w4.AbstractC2206c;

/* loaded from: classes.dex */
public final class b extends AbstractC2206c implements a, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Enum[] f650k;

    public b(Enum[] enumArr) {
        d.e(enumArr, "entries");
        this.f650k = enumArr;
    }

    @Override // w4.AbstractC2206c
    public final int c() {
        return this.f650k.length;
    }

    @Override // w4.AbstractC2206c, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        Enum r02;
        if (obj instanceof Enum) {
            Enum r42 = (Enum) obj;
            d.e(r42, "element");
            int ordinal = r42.ordinal();
            Enum[] enumArr = this.f650k;
            d.e(enumArr, "<this>");
            if (ordinal >= 0 && ordinal < enumArr.length) {
                r02 = enumArr[ordinal];
            } else {
                r02 = null;
            }
            if (r02 == r42) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Enum[] enumArr = this.f650k;
        int length = enumArr.length;
        if (i6 >= 0 && i6 < length) {
            return enumArr[i6];
        }
        throw new IndexOutOfBoundsException(Up.i(i6, length, "index: ", ", size: "));
    }

    @Override // w4.AbstractC2206c, java.util.List
    public final int indexOf(Object obj) {
        Enum r22;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        d.e(r5, "element");
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f650k;
        d.e(enumArr, "<this>");
        if (ordinal >= 0 && ordinal < enumArr.length) {
            r22 = enumArr[ordinal];
        } else {
            r22 = null;
        }
        if (r22 != r5) {
            return -1;
        }
        return ordinal;
    }

    @Override // w4.AbstractC2206c, java.util.List
    public final int lastIndexOf(Object obj) {
        Enum r22;
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        d.e(r5, "element");
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f650k;
        d.e(enumArr, "<this>");
        if (ordinal >= 0 && ordinal < enumArr.length) {
            r22 = enumArr[ordinal];
        } else {
            r22 = null;
        }
        if (r22 != r5) {
            return -1;
        }
        return ordinal;
    }
}
