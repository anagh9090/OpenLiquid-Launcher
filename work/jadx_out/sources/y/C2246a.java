package y;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2246a extends androidx.constraintlayout.motion.widget.q {

    /* renamed from: a, reason: collision with root package name */
    public final v.n f25077a;

    /* renamed from: b, reason: collision with root package name */
    public v.k f25078b;

    /* renamed from: c, reason: collision with root package name */
    public v.m f25079c;

    /* JADX WARN: Type inference failed for: r0v0, types: [v.m, v.n, java.lang.Object] */
    public C2246a() {
        ?? obj = new Object();
        obj.f24344k = false;
        this.f25077a = obj;
        this.f25079c = obj;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public final float a() {
        return this.f25079c.b();
    }

    public final void b(float f6, float f7, float f8, float f9, float f10, float f11) {
        boolean z5;
        v.n nVar = this.f25077a;
        this.f25079c = nVar;
        nVar.f24345l = f6;
        if (f6 > f7) {
            z5 = true;
        } else {
            z5 = false;
        }
        nVar.f24344k = z5;
        if (z5) {
            nVar.d(-f8, f6 - f7, f10, f11, f9);
        } else {
            nVar.d(f8, f7 - f6, f10, f11, f9);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [v.k, java.lang.Object] */
    public final void c(float f6, float f7, float f8, float f9, float f10, float f11, int i6) {
        if (this.f25078b == null) {
            ?? obj = new Object();
            obj.f24328a = 0.5d;
            obj.f24334i = 0;
            this.f25078b = obj;
        }
        v.k kVar = this.f25078b;
        this.f25079c = kVar;
        kVar.f24330c = f7;
        kVar.f24328a = f10;
        kVar.e = f6;
        kVar.f24329b = f9;
        kVar.g = f8;
        kVar.f24333h = f11;
        kVar.f24334i = i6;
        kVar.f24331d = 0.0f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f6) {
        return this.f25079c.getInterpolation(f6);
    }
}
