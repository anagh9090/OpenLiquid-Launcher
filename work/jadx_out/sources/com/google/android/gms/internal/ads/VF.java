package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class VF {

    /* renamed from: d, reason: collision with root package name */
    public static final VF f10611d = new VF(new C1219se[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int f10612a;

    /* renamed from: b, reason: collision with root package name */
    public final Iu f10613b;

    /* renamed from: c, reason: collision with root package name */
    public int f10614c;

    static {
        Integer.toString(0, 36);
    }

    public VF(C1219se... c1219seArr) {
        this.f10613b = AbstractC1191ru.n(c1219seArr);
        this.f10612a = c1219seArr.length;
        int i6 = 0;
        while (i6 < this.f10613b.f8797n) {
            int i7 = i6 + 1;
            int i8 = i7;
            while (true) {
                Iu iu = this.f10613b;
                if (i8 < iu.f8797n) {
                    if (((C1219se) iu.get(i6)).equals(this.f10613b.get(i8))) {
                        AbstractC0821jb.s("", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                    }
                    i8++;
                }
            }
            i6 = i7;
        }
    }

    public final C1219se a(int i6) {
        return (C1219se) this.f10613b.get(i6);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && VF.class == obj.getClass()) {
                VF vf = (VF) obj;
                if (this.f10612a == vf.f10612a && this.f10613b.equals(vf.f10613b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6 = this.f10614c;
        if (i6 == 0) {
            int hashCode = this.f10613b.hashCode();
            this.f10614c = hashCode;
            return hashCode;
        }
        return i6;
    }
}
