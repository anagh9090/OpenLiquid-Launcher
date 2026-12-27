package s3;

import com.luutinhit.launcher6.AbstractC1584i1;

/* renamed from: s3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2114c extends AbstractC1584i1 implements Comparable {

    /* renamed from: B, reason: collision with root package name */
    public float f24035B;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2114c c2114c = (C2114c) obj;
        if (this.f18358l == 4) {
            if (c2114c.f18358l == 4) {
                return (c2114c.f18364r * c2114c.f18363q) - (this.f18363q * this.f18364r);
            }
            return -1;
        }
        if (c2114c.f18358l == 4) {
            return 1;
        }
        return Float.compare(c2114c.f24035B, this.f24035B);
    }
}
