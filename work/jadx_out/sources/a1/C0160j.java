package a1;

import android.graphics.Bitmap;
import s1.m;

/* renamed from: a1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0160j implements InterfaceC0158h {

    /* renamed from: a, reason: collision with root package name */
    public final C0155e f4595a;

    /* renamed from: b, reason: collision with root package name */
    public int f4596b;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap.Config f4597c;

    public C0160j(C0155e c0155e) {
        this.f4595a = c0155e;
    }

    @Override // a1.InterfaceC0158h
    public final void a() {
        this.f4595a.c(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0160j) {
            C0160j c0160j = (C0160j) obj;
            if (this.f4596b == c0160j.f4596b && m.b(this.f4597c, c0160j.f4597c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7 = this.f4596b * 31;
        Bitmap.Config config = this.f4597c;
        if (config != null) {
            i6 = config.hashCode();
        } else {
            i6 = 0;
        }
        return i7 + i6;
    }

    public final String toString() {
        return C0161k.c(this.f4596b, this.f4597c);
    }
}
