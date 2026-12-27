package w4;

import java.util.Arrays;

/* renamed from: w4.g */
/* loaded from: classes.dex */
public abstract class AbstractC2210g extends e5.b {
    public static void Y(int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        I4.d.e(iArr, "<this>");
        I4.d.e(iArr2, "destination");
        System.arraycopy(iArr, i7, iArr2, i6, i8 - i7);
    }

    public static void Z(int i6, int i7, int i8, Object[] objArr, Object[] objArr2) {
        I4.d.e(objArr, "<this>");
        I4.d.e(objArr2, "destination");
        System.arraycopy(objArr, i7, objArr2, i6, i8 - i7);
    }

    public static /* synthetic */ void a0(int i6, int i7, int i8, Object[] objArr, Object[] objArr2) {
        if ((i8 & 4) != 0) {
            i6 = 0;
        }
        Z(0, i6, i7, objArr, objArr2);
    }

    public static Object[] b0(int i6, int i7, Object[] objArr) {
        I4.d.e(objArr, "<this>");
        int length = objArr.length;
        if (i7 <= length) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr, i6, i7);
            I4.d.d(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i7 + ") is greater than size (" + length + ").");
    }

    public static String c0(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i6 = 0;
        for (Object obj : objArr) {
            boolean z5 = true;
            i6++;
            if (i6 > 1) {
                sb.append((CharSequence) ", ");
            }
            if (obj != null) {
                z5 = obj instanceof CharSequence;
            }
            if (z5) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) obj.toString());
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
