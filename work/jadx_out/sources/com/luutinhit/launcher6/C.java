package com.luutinhit.launcher6;

import android.graphics.Bitmap;
import com.google.android.gms.internal.ads.Up;
import java.util.Objects;

/* loaded from: classes.dex */
public final class C extends Up {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f16614a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16615b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16616c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16617d;

    public C(Bitmap bitmap, int i6, int i7, int i8) {
        this.f16614a = bitmap;
        this.f16615b = i6;
        this.f16616c = i7;
        this.f16617d = i8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            C c6 = (C) obj;
            if (this.f16615b == c6.f16615b && this.f16616c == c6.f16616c && this.f16617d == c6.f16617d && Objects.equals(this.f16614a, c6.f16614a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f16614a) + (((((this.f16615b * 31) + this.f16616c) * 31) + this.f16617d) * 31);
    }

    public final String toString() {
        String[] split;
        Object[] objArr = {this.f16614a, Integer.valueOf(this.f16615b), Integer.valueOf(this.f16616c), Integer.valueOf(this.f16617d)};
        if ("a;b;c;d".length() == 0) {
            split = new String[0];
        } else {
            split = "a;b;c;d".split(";");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(C.class.getSimpleName());
        sb.append("[");
        for (int i6 = 0; i6 < split.length; i6++) {
            sb.append(split[i6]);
            sb.append("=");
            sb.append(objArr[i6]);
            if (i6 != split.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
